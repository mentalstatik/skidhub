package com.zenya.utils.schematic.addon;

import java.util.*;
import net.minecraft.client.MinecraftClient;
import net.minecraft.block.*;
import net.minecraft.util.math.*;
import net.minecraft.util.hit.BlockHitResult;
import com.zenya.utils.PvpInputManager;

/** Conservative local walking graph. No teleporting, flying, world edits, or unsupported landings. */
public final class BuilderMovement {
    public record PositionPlan(List<BlockPos> route,Vec3d standingPosition,BlockHitResult hit,Set<BlockPos> inspected) {}
    public enum Result { MOVING, ARRIVED, BLOCKED }
    private final MinecraftClient mc=MinecraftClient.getInstance();
    private final ArrayDeque<BlockPos> route=new ArrayDeque<>();
    private final Set<BlockPos> excluded=new HashSet<>();
    private Vec3d lastPosition,aim;
    private SchematicPlan activePlan;
    private BlockPos activeOrigin;
    private int protectedLayer=Integer.MIN_VALUE;
    private int stalled,age;
    private static final String PREFIX="frost-builder-motion-";
    public int safeDrop=1;
    public boolean active(){return !route.isEmpty();}
    public Vec3d aim(){return aim;}
    public Set<BlockPos> exclusions(){return Set.copyOf(excluded);}
    public void clearExclusions(){excluded.clear();}
    public List<BlockPos> routeSnapshot(){return List.copyOf(route);}
    public Vec3d routeGoal(){return goal;}
    public Vec3d routePoint(BlockPos pos){return standingAt(pos);}
    public PositionPlan find(SchematicPlan plan,BlockPos origin,BuildTask task,PlacementResolver resolver,Set<BlockPos> inspected){
        return find(plan,origin,task,eye->resolver.resolve(plan,origin,task.cell,eye,task.pos,0,0),inspected);
    }
    public PositionPlan find(SchematicPlan plan,BlockPos origin,BuildTask task,java.util.function.Function<Vec3d,BlockHitResult> resolve,Set<BlockPos> inspected){
        activePlan=plan;activeOrigin=origin;protectedLayer=task.pos.getY();
        var start=mc.player.getBlockPos();
        var occupied=mc.world.getBlockState(start).getCollisionShape(mc.world,start);
        if(!occupied.isEmpty()&&mc.player.getY()>=start.getY()+occupied.getBoundingBox().maxY-.1)start=start.up();
        var parents=new LinkedHashMap<BlockPos,BlockPos>();var queue=new ArrayDeque<BlockPos>();
        parents.put(start,start);queue.add(start);int examined=0;
        while(!queue.isEmpty()&&examined++<4096){
            var node=queue.removeFirst();
            boolean helperLane=activePlan==null||node.down().getY()<protectedLayer
                    ||!activePlan.plannedAt(node.down(),activeOrigin)
                    ||activePlan.verifiedAt(node.down(),activeOrigin);
            // The player's current cell is often already the best placement
            // position. Excluding it forced an unnecessary walk/jump cycle
            // before every otherwise reachable block.
            if(helperLane
                    &&node.getSquaredDistance(task.pos)<Math.pow(mc.player.getBlockInteractionRange()+2,2)){
                // Center plus small standing-region offsets for directional aims and door hinges.
                for(double dx:new double[]{0,-.2,.2})for(double dz:new double[]{0,-.2,.2}){
                    var feet=standingAt(node).add(dx,0,dz);
                    var body=mc.player.getBoundingBox().offset(feet.subtract(mc.player.getEntityPos()));
                    if(body.intersects(new Box(task.pos))||!mc.world.isSpaceEmpty(mc.player,body))continue;
                    var eye=feet.add(0,mc.player.getEyeHeight(mc.player.getPose()),0);
                    var hit=resolve.apply(eye);
                    if(hit!=null){
                        var path=new ArrayList<BlockPos>();var step=node;
                        while(!step.equals(start)){path.add(step);step=parents.get(step);}
                        Collections.reverse(path);
                        return new PositionPlan(List.copyOf(path),feet,hit,Set.copyOf(inspected));
                    }
                }
            }
            for(var d:Direction.Type.HORIZONTAL)for(int dy:new int[]{0,1,-1}){
                if(dy<0&&safeDrop==0)continue;
                var next=node.offset(d).add(0,dy,0);
                if(parents.containsKey(next)||excluded.contains(next)||next.getSquaredDistance(start)>32*32
                    ||next.getX()<origin.getX()-5||next.getX()>origin.getX()+plan.width+4
                    ||next.getZ()<origin.getZ()-5||next.getZ()>origin.getZ()+plan.length+4)continue;
                if(!canStep(node,next,inspected))continue;
                parents.put(next,node);queue.add(next);
            }
        }
        return null;
    }
    /** Finds a safe local walking route to an exact standing block. */
    public PositionPlan findRoute(BlockPos target,int maxRange,Set<BlockPos> inspected){
        if(mc.player==null||mc.world==null||maxRange<1)return null;
        activePlan=null;activeOrigin=null;protectedLayer=Integer.MIN_VALUE;
        var start=mc.player.getBlockPos();
        var occupied=mc.world.getBlockState(start).getCollisionShape(mc.world,start);
        if(!occupied.isEmpty()&&mc.player.getY()>=start.getY()+occupied.getBoundingBox().maxY-.1)start=start.up();
        var parents=new LinkedHashMap<BlockPos,BlockPos>();var queue=new ArrayDeque<BlockPos>();
        parents.put(start,start);queue.add(start);int examined=0;long range=(long)maxRange*maxRange;
        while(!queue.isEmpty()&&examined++<4096){
            var node=queue.removeFirst();
            if(node.equals(target)){
                var path=new ArrayList<BlockPos>();var step=node;
                while(!step.equals(start)){path.add(step);step=parents.get(step);}
                Collections.reverse(path);
                return new PositionPlan(List.copyOf(path),standingAt(node),null,Set.copyOf(inspected));
            }
            for(var direction:Direction.Type.HORIZONTAL)for(int dy:new int[]{0,1,-1}){
                if(dy<0&&safeDrop==0)continue;
                var next=node.offset(direction).add(0,dy,0);
                if(parents.containsKey(next)||excluded.contains(next)||next.getSquaredDistance(start)>range
                        ||Math.abs(next.getY()-start.getY())>2||!canStep(node,next,inspected))continue;
                parents.put(next,node);queue.add(next);
            }
        }
        return null;
    }
    public static boolean allowedHeight(int delta,int safeDrop){return delta<=1&&delta>=-Math.min(1,Math.max(0,safeDrop));}
    private boolean canStep(BlockPos from,BlockPos to,Set<BlockPos> inspected){
        int dy=to.getY()-from.getY();
        if(!allowedHeight(dy,safeDrop)||!standable(to,inspected))return false;
        double rise=standingAt(to).y-standingAt(from).y;
        if(!allowedRise(rise,safeDrop))return false;
        if(dy>0&&!empty(from.up(2),inspected))return false;
        if(dy<0&&!empty(to.up(2),inspected))return false;
        // A one-block descent must also have headroom to jump back up.
        return dy>=0||empty(to.up(2),inspected)&&empty(from.up(),inspected);
    }
    public static boolean allowedRise(double rise,int safeDrop){return rise<=1.05&&rise>=-Math.min(1,Math.max(0,safeDrop))-.01;}
    private Vec3d standingAt(BlockPos pos){
        var shape=mc.world.getBlockState(pos.down()).getCollisionShape(mc.world,pos.down());
        return new Vec3d(pos.getX()+.5,pos.getY()-1+(shape.isEmpty()?1:shape.getBoundingBox().maxY),pos.getZ()+.5);
    }
    private boolean hazard(BlockState state){
        var block=state.getBlock();
        return !state.getFluidState().isEmpty()||block instanceof AbstractFireBlock||block instanceof CampfireBlock
            ||block==Blocks.MAGMA_BLOCK||block==Blocks.CACTUS||block==Blocks.POWDER_SNOW||block==Blocks.SWEET_BERRY_BUSH;
    }
    private boolean empty(BlockPos pos,Set<BlockPos> inspected){
        inspected.add(pos);if(!mc.world.isChunkLoaded(pos)||!mc.world.getWorldBorder().contains(pos))return false;
        var state=mc.world.getBlockState(pos);
        return !hazard(state)&&state.getCollisionShape(mc.world,pos).isEmpty();
    }
    private boolean standable(BlockPos pos,Set<BlockPos> inspected){
        inspected.add(pos.down());
        if(!empty(pos,inspected)||!empty(pos.up(),inspected)||!mc.world.isChunkLoaded(pos.down()))return false;
        var floor=mc.world.getBlockState(pos.down());
        var shape=floor.getCollisionShape(mc.world,pos.down());
        if(hazard(floor)||shape.isEmpty())return false;
        var box=shape.getBoundingBox();
        var feet=standingAt(pos);var body=mc.player.getBoundingBox().offset(feet.subtract(mc.player.getEntityPos()));
        // Slabs and broad platform tops can support a real fractional-height standing position.
        return box.maxY>0&&box.maxY<=1.001&&box.minX<=.2&&box.maxX>=.8&&box.minZ<=.2&&box.maxZ>=.8
                &&mc.world.isSpaceEmpty(mc.player,body);
    }
    private Vec3d goal;
    public void start(PositionPlan plan){stop();route.addAll(plan.route());goal=plan.standingPosition();lastPosition=mc.player.getEntityPos();stalled=age=0;}
    public Result tick(){
        if(route.isEmpty()){release();aim=null;return Result.ARRIVED;}
        var next=route.peek();var examined=new HashSet<BlockPos>();
        // A missed edge or flowing-water push is recoverable with ordinary
        // vanilla swim input. Keep rising and steer toward the next verified
        // dry route cell instead of immediately excluding it as non-standable.
        if(mc.player.isTouchingWater()||mc.player.isSubmergedInWater()){
            var destination=route.size()==1?goal:standingAt(next);
            var delta=destination.subtract(mc.player.getEntityPos());
            drive("edge-sneak",mc.options.sneakKey,false);
            drive("sprint",mc.options.sprintKey,false);
            drive("jump",mc.options.jumpKey,true);
            aim=new Vec3d(destination.x,Math.max(mc.player.getEyeY()+1.0,destination.y+1.6),destination.z);
            double yaw=Math.toDegrees(Math.atan2(-delta.x,delta.z));
            double relative=SmoothRotation.wrap(yaw-mc.player.getYaw());
            drive("forward",mc.options.forwardKey,Math.abs(relative)<55);
            drive("back",mc.options.backKey,Math.abs(relative)>125);
            drive("left",mc.options.leftKey,relative<=-35&&relative>=-145);
            drive("right",mc.options.rightKey,relative>=35&&relative<=145);
            // Swimming can take many ticks vertically; movement is still real
            // progress and must not trip the land-only stall detector.
            lastPosition=mc.player.getEntityPos();stalled=0;
            if(++age>900){excluded.add(next);stop();return Result.BLOCKED;}
            return Result.MOVING;
        }
        if(!standable(next,examined)||++age>600){excluded.add(next);stop();return Result.BLOCKED;}
        var destination=route.size()==1?goal:standingAt(next);
        var delta=destination.subtract(mc.player.getEntityPos());
        // A route is valid only while the player remains on its inspected
        // support plane. If latency, an old hole, or a push drops the player,
        // stop all horizontal input immediately and let BuilderReach perform
        // swim/pillar recovery. Steering toward a high waypoint while falling
        // is the visible spin-and-bob loop.
        if(!mc.player.isOnGround()&&mc.player.getY()<destination.y-.65){
            excluded.add(next);stop();return Result.BLOCKED;
        }
        // Every route node has already passed standable(): it has a broad,
        // server-visible floor and two blocks of headroom.  Sneaking between
        // two such adjacent cells only cuts walking speed and made ordinary
        // layer traversal look like a permanent edge recovery.  Actual gaps
        // never enter this graph; BuilderReach owns those and keeps its own
        // crouch latch held until the new helper block is server-confirmed.
        drive("edge-sneak",mc.options.sneakKey,false);
        if(delta.horizontalLengthSquared()<.0064&&Math.abs(delta.y)<.15){route.removeFirst();release();aim=null;stalled=0;return route.isEmpty()?Result.ARRIVED:Result.MOVING;}
        aim=new Vec3d(destination.x,mc.player.getEyePos().y,destination.z);
        double yaw=Math.toDegrees(Math.atan2(-delta.x,delta.z));
        double relative=SmoothRotation.wrap(yaw-mc.player.getYaw());
        // One axis at a time keeps movement within the checked cardinal corridor while rotating.
        drive("forward",mc.options.forwardKey,Math.abs(relative)<45);
        drive("back",mc.options.backKey,Math.abs(relative)>135);
        drive("left",mc.options.leftKey,relative<=-45&&relative>=-135);
        drive("right",mc.options.rightKey,relative>=45&&relative<=135);
        drive("jump",mc.options.jumpKey,delta.y>.45&&mc.player.isOnGround());
        // Sprint only along a long, flat, already-inspected corridor. Slow to
        // normal walking before the final cell so the placement viewpoint is
        // centred and never overshot.
        drive("sprint",mc.options.sprintKey,safeSprintCorridor(delta,relative));
        if(lastPosition==null||lastPosition.squaredDistanceTo(mc.player.getEntityPos())>.015){lastPosition=mc.player.getEntityPos();stalled=0;}
        else if(++stalled>60){excluded.add(next);stop();return Result.BLOCKED;}
        return Result.MOVING;
    }
    private void drive(String key,net.minecraft.client.option.KeyBinding binding,boolean down){if(down)PvpInputManager.holdKey(PREFIX+key,binding);else PvpInputManager.release(PREFIX+key);}
    private boolean safeSprintCorridor(Vec3d delta,double relative){
        if(route.size()<5||Math.abs(delta.y)>.15||delta.horizontalLengthSquared()<.72||Math.abs(relative)>10)return false;
        var points=new ArrayList<>(route);BlockPos first=points.get(0),second=points.get(1);
        int dx=Integer.signum(second.getX()-first.getX()),dz=Integer.signum(second.getZ()-first.getZ());
        if(Math.abs(dx)+Math.abs(dz)!=1)return false;
        for(int i=0;i<5;i++){
            BlockPos p=points.get(i);
            if(p.getY()!=first.getY()||i>0&&(p.getX()-points.get(i-1).getX()!=dx||p.getZ()-points.get(i-1).getZ()!=dz))return false;
            // Require floor on both sides of the route. Narrow bridges and
            // exposed edges always remain at controlled walking speed.
            BlockPos left=p.add(-dz,-1,dx),right=p.add(dz,-1,-dx);
            if(!broadSupport(left)||!broadSupport(right))return false;
        }
        return true;
    }
    private boolean broadSupport(BlockPos pos){
        if(!mc.world.isChunkLoaded(pos))return false;
        var state=mc.world.getBlockState(pos);var shape=state.getCollisionShape(mc.world,pos);
        if(hazard(state)||shape.isEmpty())return false;
        var box=shape.getBoundingBox();return box.maxY>.75&&box.minX<=.2&&box.maxX>=.8&&box.minZ<=.2&&box.maxZ>=.8;
    }
    public void release(){for(String key:new String[]{"forward","back","left","right","jump","sprint","edge-sneak"})PvpInputManager.release(PREFIX+key);}
    public void stop(){release();route.clear();aim=null;goal=null;stalled=age=0;}
}
