package com.zenya.utils.schematic.addon;

import java.util.ArrayList;
import java.security.SecureRandom;
import net.minecraft.client.MinecraftClient;
import net.minecraft.block.*;
import net.minecraft.item.*;
import net.minecraft.entity.Entity;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.*;
import net.minecraft.util.math.*;
import net.minecraft.world.RaycastContext;

/** Native ItemPlacementContext predicts facing, axis, attachment and state at each candidate eye position. */
public final class PlacementResolver {
    private final MinecraftClient mc=MinecraftClient.getInstance();
    private final SecureRandom random=new SecureRandom();
    public BlockState nativePlacement(ItemPlacementContext context){
        if(!(context.getStack().getItem() instanceof BlockItem item))return null;
        return ((com.zenya.mixin.BlockItemPlacementInvoker)(Object)item).frost$getPlacementState(context);
    }
    public boolean sneaks(BlockHitResult hit){return interactive(mc.world.getBlockState(hit.getBlockPos()));}
    public static boolean interactive(BlockState state) {
        var block=state.getBlock();
        return state.hasBlockEntity()||block instanceof CraftingTableBlock||block instanceof DoorBlock
                ||block instanceof TrapdoorBlock||block instanceof FenceGateBlock||block instanceof LeverBlock
                ||block instanceof ButtonBlock||block instanceof NoteBlock||block instanceof RepeaterBlock
                ||block instanceof ComparatorBlock||block instanceof DaylightDetectorBlock||block instanceof ComposterBlock||block instanceof RedstoneWireBlock;
    }
    public BlockHitResult resolve(SchematicPlan plan,BlockPos origin,SchematicPlan.Cell cell,Vec3d eye, BlockPos destination, int variant, double variation) {
        BlockState desired=cell.state();
        if (eye.squaredDistanceTo(Vec3d.ofCenter((Vec3i)destination)) > Math.pow(this.mc.player.getBlockInteractionRange() + 2.0, 2.0)) {
            return null;
        }
        var at=mc.world.getBlockState(destination);
        if(BlockStateAdjustment.canAdjust(desired,at)) {
            var shape=at.getOutlineShape(mc.world,destination);
            if(shape.isEmpty())return null;
            var ray=mc.world.raycast(new RaycastContext(eye,shape.getBoundingBox().offset(destination).getCenter(),
                    RaycastContext.ShapeType.OUTLINE,RaycastContext.FluidHandling.NONE,mc.player));
            return ray.getType()==HitResult.Type.BLOCK&&ray.getBlockPos().equals(destination)
                    &&eye.distanceTo(ray.getPos())<mc.player.getBlockInteractionRange()-.2?ray:null;
        }
        ArrayList<BlockHitResult> hits = new ArrayList<BlockHitResult>();
        // Grass can intercept the support ray: click the replaceable target itself instead.
        var existing = mc.world.getBlockState(destination);
        if (!existing.isAir() && (SchematicPlan.openForPlacement(existing)||plan.intermediate(cell,existing))) {
            var targetShape=existing.getOutlineShape(mc.world,destination);
            var directAim=targetShape.isEmpty()?Vec3d.ofCenter(destination):targetShape.getBoundingBox().offset(destination).getCenter();
            var direct = mc.world.raycast(new RaycastContext(eye, directAim,
                RaycastContext.ShapeType.OUTLINE, RaycastContext.FluidHandling.ANY, mc.player));
            if (direct.getType() == HitResult.Type.BLOCK && direct.getBlockPos().equals(destination)
                    && eye.distanceTo(direct.getPos()) < mc.player.getBlockInteractionRange() - .2
                    && predictPlacement(plan, origin, cell, eye, direct, false)) hits.add(direct);
        }
        for (Direction outward : Direction.values()) {
            BlockPos neighbor = destination.offset(outward);
            Direction face = outward.getOpposite();
            if(!MachineryPlacement.canUseFace(desired,face))continue;
            BlockState state = this.mc.world.getBlockState(neighbor);
            if (state.isAir() || state.isReplaceable() || !state.getFluidState().isEmpty()) continue;
            var shape=state.getOutlineShape(mc.world,neighbor);
            if(shape.isEmpty())continue;
            var bounds=shape.getBoundingBox().offset(neighbor);
            Vec3d base=new Vec3d(face==Direction.WEST?bounds.minX:face==Direction.EAST?bounds.maxX:(bounds.minX+bounds.maxX)/2,
                    face==Direction.DOWN?bounds.minY:face==Direction.UP?bounds.maxY:(bounds.minY+bounds.maxY)/2,
                    face==Direction.NORTH?bounds.minZ:face==Direction.SOUTH?bounds.maxZ:(bounds.minZ+bounds.maxZ)/2);
            for (double u : new double[]{0.0, -0.4, 0.4}) for (double v : new double[]{0.0, -0.4, 0.4}) {
                BlockHitResult ray;
                double jitter = (this.random.nextDouble() * 2.0 - 1.0) * variation;
                Vec3d point = new Vec3d(
                    face.getOffsetX()!=0?base.x:Math.max(bounds.minX+.01,Math.min(bounds.maxX-.01,base.x+u*(bounds.maxX-bounds.minX)+jitter)),
                    face.getOffsetY()!=0?base.y:Math.max(bounds.minY+.01,Math.min(bounds.maxY-.01,base.y+v*(bounds.maxY-bounds.minY))),
                    face.getOffsetZ()!=0?base.z:Math.max(bounds.minZ+.01,Math.min(bounds.maxZ-.01,base.z+(face.getOffsetX()!=0?u:v)*(bounds.maxZ-bounds.minZ)+jitter)));
                if (!MachineryPlacement.canAim(desired,eye,point))continue;
                if (eye.distanceTo(point) > this.mc.player.getBlockInteractionRange() - 0.2 || (ray = this.mc.world.raycast(new RaycastContext(eye, point.add((double)outward.getOffsetX() * 0.002, (double)outward.getOffsetY() * 0.002, (double)outward.getOffsetZ() * 0.002), RaycastContext.ShapeType.OUTLINE, RaycastContext.FluidHandling.ANY, (Entity)this.mc.player))).getType() != HitResult.Type.BLOCK || !ray.getBlockPos().equals((Object)neighbor) || ray.getSide() != face) continue;
                var hit=new BlockHitResult(point,face,neighbor,false);
                boolean sneaking=interactive(state);
                // Account for the lower eye position that will actually be used on interactive supports.
                var placementEye=sneaking?eye.add(0,mc.player.getEyeHeight(net.minecraft.entity.EntityPose.CROUCHING)-mc.player.getEyeHeight(mc.player.getPose()),0):eye;
                if(!predictPlacement(plan,origin,cell,placementEye,hit,sneaking))continue;
                hits.add(hit);
            }
        }
        return hits.isEmpty() ? null : (BlockHitResult)hits.get(Math.floorMod(variant, hits.size()));
    }

    boolean predictPlacement(SchematicPlan plan,BlockPos origin,SchematicPlan.Cell cell,Vec3d eye,BlockHitResult hit,boolean sneak){
        return predictPlacement(plan,origin,cell,eye,hit,sneak,false);
    }

    /** Compact trace for a seemingly ordinary supported cell that resolved to no hit. */
    public String diagnose(SchematicPlan plan,BlockPos origin,SchematicPlan.Cell cell,Vec3d eye,BlockPos destination){
        BlockPos support=destination.down();
        BlockState supportState=mc.world.getBlockState(support);
        var shape=supportState.getOutlineShape(mc.world,support);
        if(shape.isEmpty())return "destination="+destination+" support="+supportState+" shape=empty";
        var bounds=shape.getBoundingBox().offset(support);
        Vec3d point=new Vec3d(
                Math.max(bounds.minX+.01,Math.min(bounds.maxX-.01,eye.x)),
                bounds.maxY,
                Math.max(bounds.minZ+.01,Math.min(bounds.maxZ-.01,eye.z)));
        var ray=mc.world.raycast(new RaycastContext(eye,point.add(0,-.002,0),
                RaycastContext.ShapeType.OUTLINE,RaycastContext.FluidHandling.ANY,mc.player));
        var hit=new BlockHitResult(point,Direction.UP,support,false);
        BlockState predicted=null;
        try{
            var context=new ItemPlacementContext(mc.player,Hand.MAIN_HAND,cell.item().getDefaultStack(),hit);
            predicted=nativePlacement(context);
            if(predicted==null)predicted=cell.state().getBlock().getPlacementState(context);
        }catch(RuntimeException ignored){}
        return "destination="+destination+" desired="+cell.state()+" support="+supportState
                +" eye="+String.format(java.util.Locale.ROOT,"%.3f,%.3f,%.3f",eye.x,eye.y,eye.z)
                +" point="+String.format(java.util.Locale.ROOT,"%.3f,%.3f,%.3f",point.x,point.y,point.z)
                +" ray="+ray.getType()+":"+(ray instanceof BlockHitResult block?block.getBlockPos()+":"+block.getSide():"-")
                +" predicted="+predicted+" matches="+(predicted!=null&&plan.predictionMatches(cell,origin,predicted))
                +" canPlace="+(predicted!=null&&predicted.canPlaceAt(mc.world,destination));
    }
    boolean predictSupportedPlacement(SchematicPlan plan,BlockPos origin,SchematicPlan.Cell cell,Vec3d eye,BlockHitResult hit){
        return predictPlacement(plan,origin,cell,eye,hit,false,true);
    }
    private boolean predictPlacement(SchematicPlan plan,BlockPos origin,SchematicPlan.Cell cell,Vec3d eye,BlockHitResult hit,boolean sneak,boolean plannedSupport){
        var look=PlacementLook.at(eye,hit.getPos());
        if(look==null)return false;
        var context=new ItemPlacementContext(mc.player,Hand.MAIN_HAND,cell.item().getDefaultStack(),hit){
            @Override public BlockPos getBlockPos(){return plannedSupport?hit.getBlockPos().offset(hit.getSide()):super.getBlockPos();}
            @Override public boolean canReplaceExisting(){return !plannedSupport&&super.canReplaceExisting();}
            @Override public Direction getHorizontalPlayerFacing(){return look.horizontal();}
            @Override public float getPlayerYaw(){return look.yaw();}
            @Override public Direction getPlayerLookDirection(){return look.directions()[0];}
            @Override public Direction getVerticalPlayerLookDirection(){return look.pitch()<0?Direction.UP:Direction.DOWN;}
            @Override public boolean shouldCancelInteraction(){return sneak;}
            @Override public Direction[] getPlacementDirections(){
                var directions=look.directions().clone();
                if(!canReplaceExisting()){
                    var first=getSide().getOpposite();int index=0;
                    while(index<directions.length&&directions[index]!=first)index++;
                    if(index<directions.length){System.arraycopy(directions,0,directions,1,index);directions[0]=first;}
                }
                return directions;
            }
        };
        if(!context.getBlockPos().equals(origin.add(cell.offset())))return false;
        var predicted=nativePlacement(context);
        // Virtual standpoints may be rejected solely because the real player is still at the old position.
        // The desired block is tied to this real item; actual item placement is checked again after walking.
        if(predicted==null)predicted=cell.state().getBlock().getPlacementState(context);
        return predicted!=null&&plan.predictionMatches(cell,origin,predicted)&&predicted.canPlaceAt(mc.world,context.getBlockPos());
    }

}
