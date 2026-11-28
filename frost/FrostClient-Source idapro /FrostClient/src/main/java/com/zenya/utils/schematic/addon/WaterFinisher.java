package com.zenya.utils.schematic.addon;

import java.util.*;
import net.minecraft.block.*;
import net.minecraft.client.MinecraftClient;
import net.minecraft.item.Items;
import net.minecraft.fluid.Fluids;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.*;
import net.minecraft.util.math.*;
import net.minecraft.world.RaycastContext;

/** Plans real bucket interactions; never mutates client world blocks directly. */
public final class WaterFinisher {
    private final MinecraftClient mc=MinecraftClient.getInstance();
    private final BuilderMovement movement=new BuilderMovement();
    private final BuilderInventory inventory=new BuilderInventory();
    private final SmoothRotation rotation=new SmoothRotation();
    private SchematicPlan plan;
    private BlockPos origin;
    private List<SchematicPlan.Cell> tasks=List.of();
    private final Set<BlockPos> sourcePositions=new HashSet<>();
    private final Map<BlockPos,WaterContainment.Region> waterRegions=new HashMap<>();
    private final Map<BlockPos,SchematicPlan.Cell> waterTasks=new HashMap<>();
    private final Map<BlockPos,Long> cooldown=new HashMap<>();
    private SchematicPlan.Cell target;
    private PendingVerification<BlockPos,BlockState> verification;
    private BlockState before;
    private Vec3d aim;
    private int settled,age,cursor;
    private long ticks,lastFrame;
    private String status="No fluid tasks";
    public void begin(SchematicPlan plan,BlockPos origin){
        reset();this.plan=plan;this.origin=origin;
        tasks=plan.automaticCells.stream().filter(c->WaterPlacement.needsFluid(c.state()))
                .sorted(Comparator.comparingInt(c->c.offset().getY())).toList();
        tasks.forEach(c->waterTasks.put(origin.add(c.offset()),c));
        plan.cells.stream().filter(c->WaterPlacement.source(c.state())).forEach(c->sourcePositions.add(origin.add(c.offset())));
        for(var region:WaterContainment.regions(sourcePositions))for(var pos:region.cells())waterRegions.put(pos,region);
    }
    public boolean active(){return target!=null;}
    public boolean needsAccessBelow(BlockPos ceiling){var cell=waterTasks.get(ceiling.down());return cell!=null&&!plan.verified(cell,origin);}
    public Set<BlockPos> accessPrerequisites(BlockPos ceiling){
        var below=ceiling.down();Set<BlockPos> required=new HashSet<>();required.add(below);
        var region=waterRegions.get(below);if(region!=null)region.boundary().forEach(f->required.add(f.position()));
        required.remove(ceiling);return required;
    }
    public boolean verifying(){return verification!=null;}
    public String summary(){return status;}
    public BlockPos target(){return target==null?null:origin.add(target.offset());}
    public void update(BlockPos pos,BlockState state){if(verification!=null)verification.update(pos,state);cooldown.remove(pos);}
    public boolean complete(){return tasks.stream().allMatch(c->plan.verified(c,origin));}
    public void reset(){release();tasks=List.of();sourcePositions.clear();waterRegions.clear();waterTasks.clear();cooldown.clear();plan=null;origin=null;cursor=0;ticks=0;status="No fluid tasks";}
    private void release(){com.zenya.utils.PvpInputManager.release("frost-builder-water");movement.stop();inventory.cancel();rotation.reset();target=null;verification=null;aim=null;settled=age=0;lastFrame=0;}
    public void suspend(){com.zenya.utils.PvpInputManager.release("frost-builder-water");movement.release();rotation.reset();lastFrame=0;}
    public void render(){
        long now=System.nanoTime();double dt=lastFrame==0?0:(now-lastFrame)/1e9;lastFrame=now;
        if(aim==null||mc.player==null||mc.currentScreen!=null||!mc.isWindowFocused())return;
        var look=PlacementLook.at(mc.player.getEyePos(),aim);if(look==null)return;
        var result=rotation.step(mc.player.getYaw(),mc.player.getPitch(),look.yaw(),look.pitch(),dt,110,9);
        mc.player.setYaw((float)result[0]);mc.player.setPitch((float)result[1]);
    }
    public VanillaSchematicPlacer.Result tick(){
        ticks++;
        if(target==null){
            if(complete()){status="All fluid tasks verified";return VanillaSchematicPlacer.Result.LAYER_DONE;}
            // Round-robin and at most one path search per tick: blocked cells cannot starve later ones.
            for(int checked=0;checked<Math.min(16,tasks.size());checked++){
                var cell=tasks.get(Math.floorMod(cursor++,tasks.size()));var pos=origin.add(cell.offset());
                if(plan.verified(cell,origin)||ticks<cooldown.getOrDefault(pos,0L))continue;
                if(!ready(cell)){cooldown.put(pos,ticks+20);continue;}
                var hit=resolve(cell,mc.player.getEyePos());
                if(hit!=null){target=cell;aim=hit.getPos();break;}
                var path=movement.find(plan,origin,new BuildTask(cell,origin),eye->resolve(cell,eye),new HashSet<>());
                if(path!=null){target=cell;movement.start(path);break;}
                status="Water waits for access at "+pos.toShortString();cooldown.put(pos,ticks+60);break;
            }
            if(target==null)return VanillaSchematicPlacer.Result.WAITING;
        }
        var pos=target();
        if(verification!=null){
            movement.release();
            if(!mc.world.isChunkLoaded(pos))return defer("Water target unloaded");
            var actual=mc.world.getBlockState(pos);var updates=verification.updates();
            boolean server=target.state().equals(updates.get(pos));
            var result=verification.tick(target.state().equals(actual),!actual.equals(before),false,server,false,server);
            if(result==PendingVerification.Result.WAIT)return VanillaSchematicPlacer.Result.WORKING;
            if(result==PendingVerification.Result.VERIFIED){status="Fluid verified at "+pos.toShortString();release();return VanillaSchematicPlacer.Result.WORKING;}
            return defer("Fluid was not confirmed at "+pos.toShortString()+"; checking before retry");
        }
        if(++age>700)return defer("Water access took too long at "+pos.toShortString());
        if(!ready(target))return defer(status);
        if(movement.active()){
            var result=movement.tick();aim=movement.aim();
            if(result==BuilderMovement.Result.BLOCKED)return defer("Water route blocked at "+pos.toShortString());
            if(result==BuilderMovement.Result.MOVING)return VanillaSchematicPlacer.Result.WORKING;
        }
        movement.release();
        var bucket=WaterPlacement.bucket(target.state());
        var equipped=inventory.prepare(bucket,Map.of(bucket,1));
        if(equipped==BuilderInventory.Result.WAITING){aim=null;return VanillaSchematicPlacer.Result.WORKING;}
        if(equipped!=BuilderInventory.Result.READY||!inventory.select(bucket))return defer("Need "+bucket.getName().getString()+" for "+pos.toShortString());
        var hit=resolve(target,mc.player.getEyePos());if(hit==null)return defer("Water face became obstructed at "+pos.toShortString());
        aim=hit.getPos();status="Fill "+pos.toShortString()+" using "+bucket.getName().getString()+", then verify";
        var ray=mc.player.raycast(mc.player.getBlockInteractionRange(),1,false);
        if(!mc.player.isOnGround()||!(ray instanceof BlockHitResult actual)||actual.getType()!=HitResult.Type.BLOCK
                ||!actual.getBlockPos().equals(hit.getBlockPos())||actual.getSide()!=hit.getSide()
                ||!(mc.crosshairTarget instanceof BlockHitResult live)||live.getType()!=HitResult.Type.BLOCK
                ||!live.getBlockPos().equals(hit.getBlockPos())||live.getSide()!=hit.getSide()
                ||!validHit(target,actual)){
            settled=0;return VanillaSchematicPlacer.Result.WORKING;
        }
        if(++settled<3)return VanillaSchematicPlacer.Result.WORKING;
        before=mc.world.getBlockState(pos);verification=new PendingVerification<>(List.of(pos));
        com.zenya.utils.PvpInputManager.tapMouse("frost-builder-water",com.zenya.utils.PvpInputManager.MouseButton.USE);
        aim=null;return VanillaSchematicPlacer.Result.WORKING;
    }
    private VanillaSchematicPlacer.Result defer(String message){
        if(target!=null)cooldown.put(target(),ticks+80);status=message;release();return VanillaSchematicPlacer.Result.WAITING;
    }
    private boolean ready(SchematicPlan.Cell cell){
        var pos=origin.add(cell.offset());
        if(!mc.world.isChunkLoaded(pos)){status="Water waits for loaded chunks";return false;}
        if(mc.world.getEnvironmentAttributes().getAttributeValue(net.minecraft.world.attribute.EnvironmentAttributes.WATER_EVAPORATES_GAMEPLAY,pos)
                &&!WaterPlacement.cauldron(cell.state())){status="Water evaporates at this position";return false;}
        var actual=mc.world.getBlockState(pos);
        if(!WaterPlacement.source(cell.state())){
            if(!WaterPlacement.dryMatches(cell.state(),actual)){status="Water waits for its correctly placed dry block at "+pos.toShortString();return false;}
            return true;
        }
        if(!actual.isAir()&&!actual.isOf(Blocks.WATER)){status="Water target is occupied at "+pos.toShortString();return false;}
        // Validate the boundary of the entire connected planned source volume. Internal sources
        // may be empty, but every external side and bottom needs an already built barrier.
        for(var face:waterRegions.get(pos).boundary()){
            var next=face.position();
            if(!mc.world.isChunkLoaded(next)||!mc.world.getBlockState(next).isSideSolidFullSquare(mc.world,next,face.inward())){
                status="Build water containment first near "+next.toShortString();return false;
            }
        }
        return true;
    }
    private boolean validHit(SchematicPlan.Cell cell,BlockHitResult hit){
        var pos=origin.add(cell.offset());var at=mc.world.getBlockState(hit.getBlockPos());
        if(WaterPlacement.cauldron(cell.state()))return hit.getBlockPos().equals(pos);
        boolean fills=at.getBlock() instanceof FluidFillable f&&f.canFillWithFluid(mc.player,mc.world,hit.getBlockPos(),at,Fluids.WATER);
        return (fills?hit.getBlockPos():hit.getBlockPos().offset(hit.getSide())).equals(pos);
    }
    private BlockHitResult resolve(SchematicPlan.Cell cell,Vec3d eye){
        var pos=origin.add(cell.offset());
        if(eye.squaredDistanceTo(Vec3d.ofCenter(pos))>49)return null;
        List<BlockPos> surfaces=WaterPlacement.source(cell.state())?Arrays.stream(Direction.values()).map(pos::offset).toList():List.of(pos);
        for(var surface:surfaces){
            if(!mc.world.isChunkLoaded(surface))continue;
            var shape=mc.world.getBlockState(surface).getOutlineShape(mc.world,surface);if(shape.isEmpty())continue;
            for(var box:shape.getBoundingBoxes())for(var face:Direction.values()){
                var b=box.offset(surface);var center=b.getCenter();
                var point=new Vec3d(face==Direction.WEST?b.minX:face==Direction.EAST?b.maxX:center.x,
                        face==Direction.DOWN?b.minY:face==Direction.UP?b.maxY:center.y,
                        face==Direction.NORTH?b.minZ:face==Direction.SOUTH?b.maxZ:center.z);
                if(eye.distanceTo(point)>mc.player.getBlockInteractionRange()-.2)continue;
                var ray=mc.world.raycast(new RaycastContext(eye,point.subtract(Vec3d.of(face.getVector()).multiply(.002)),RaycastContext.ShapeType.OUTLINE,RaycastContext.FluidHandling.NONE,mc.player));
                if(ray.getType()==HitResult.Type.BLOCK&&validHit(cell,ray))return ray;
            }
        }
        return null;
    }
}
