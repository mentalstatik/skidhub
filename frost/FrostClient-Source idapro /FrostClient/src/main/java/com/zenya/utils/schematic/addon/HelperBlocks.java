package com.zenya.utils.schematic.addon;

import java.util.*;
import net.minecraft.block.*;
import net.minecraft.client.MinecraftClient;
import net.minecraft.item.*;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.*;
import net.minecraft.util.math.*;
import net.minecraft.world.RaycastContext;
import net.minecraft.world.EmptyBlockView;

/** Temporary air-only stairs and click supports, with a separate ownership ledger. */
public final class HelperBlocks {
    public static final List<Item> MATERIALS=List.of(Items.DIRT,Items.COBBLESTONE,Items.NETHERRACK);
    public static final int STUCK_RESET_TICKS=18*20;
    private final MinecraftClient mc=MinecraftClient.getInstance();
    private final Map<BlockPos,BlockState> owned=new LinkedHashMap<>(),pending=new HashMap<>();
    /** Server-confirmed bridge/pillar route retained until the layer ends. */
    private final Map<BlockPos,BlockState> transit=new LinkedHashMap<>();
    private final Set<BlockPos> protectedPositions=new HashSet<>();
    private final Map<BlockPos,Integer> pendingAt=new HashMap<>();
    private final BuilderMovement movement=new BuilderMovement();
    private final SmoothRotation rotation=new SmoothRotation();
    private final PlacementResolver resolver=new PlacementResolver();
    private VanillaSchematicPlacer worker;
    private SchematicPlan auxiliary,main;
    private BlockPos origin,breaking;
    private BlockPos pillar;
    private enum ObserverStage { SUPPORTS, OPEN_TARGET, POSITION, PLACE, RECOVER_WRONG, REMOVE_TOP }
    private BlockPos observerSlot;
    private ObserverStage observerStage;
    private BuildTask observerTask;
    private BuildTask lockedObserver;
    private final Set<BlockPos> observerHelpers=new LinkedHashSet<>();
    private final Set<BlockPos> observerConstruction=new LinkedHashSet<>();
    private BlockState observerHelperState;
    private boolean observerRetryAfterCleanup;
    private int observerPositionTicks;
    private int focusedTicks;
    private BuildTask assisted;
    private boolean clearing;
    private int clearCount;
    private final Set<BlockPos> clearedFor=new HashSet<>();
    private boolean pillarSent;
    private final BuilderInventory inventory=new BuilderInventory();
    private static final String JUMP_OWNER="frost-builder-helper-jump";
    private Object world;
    private Item material=Items.DIRT;
    private Vec3d aim;
    private long frame;
    private int age,settled,clock;
    private int lastSearchClock=-1;
    private String status="Helper blocks ready";
    private final Map<BlockPos,Integer> attempted=new HashMap<>();
    private final Set<BlockPos> supplied=new HashSet<>();
    public void material(Item item){if(!active()&&usableMaterial(item))material=item;}
    public Item material(){return material;}
    /** Safe, ordinary full blocks only: never scaffold with containers, gravity blocks or explosives. */
    public static boolean usableMaterial(Item item){
        if(!(item instanceof BlockItem blockItem))return false;
        Block block=blockItem.getBlock();
        if(block instanceof BlockWithEntity||block instanceof FallingBlock||block instanceof TntBlock
                ||block instanceof ShulkerBoxBlock||block instanceof FluidBlock)return false;
        BlockState state=block.getDefaultState();
        return state.getFluidState().isEmpty()
                &&Block.isShapeFullCube(state.getCollisionShape(EmptyBlockView.INSTANCE,BlockPos.ORIGIN));
    }
    private int localRemaining(){return owned.size()+pending.size();}
    public int remaining(){return world!=mc.world?0:localRemaining()+transit.size();}
    public boolean active(){return building()||breaking!=null||movement.active();}
    public boolean building(){return clearing||auxiliary!=null||pillar!=null||observerStage==ObserverStage.SUPPORTS||observerStage==ObserverStage.OPEN_TARGET||observerStage==ObserverStage.POSITION||observerStage==ObserverStage.RECOVER_WRONG||observerStage==ObserverStage.REMOVE_TOP;}
    public String summary(){return status+(assisted==null?"":" | Help for "+assisted.item.getName().getString()+" at "+assisted.pos.toShortString())+" | "+remaining()+" helpers to remove";}
    /** Internal trace only: exposes the temporary-plan worker so live tests
     * distinguish navigation, inventory, aiming and verification stalls. */
    public String traceDetail(){
        return "helperStatus="+status+" auxiliary="+(auxiliary!=null)
                +" clearing="+clearing+" remaining="+remaining()
                +(worker!=null&&auxiliary!=null?" worker={"+worker.traceDetail()+"}":"");
    }
    public void begin(SchematicPlan plan,BlockPos origin){
        if(main!=plan||world!=mc.world){
            lockedObserver=null;assisted=null;observerStage=null;observerSlot=null;observerTask=null;
            observerHelpers.clear();observerConstruction.clear();observerHelperState=null;
            observerRetryAfterCleanup=false;observerPositionTicks=focusedTicks=0;
        }
        pause();if(main!=plan||world!=mc.world)supplied.clear();if(world!=mc.world){owned.clear();transit.clear();pending.clear();pendingAt.clear();attempted.clear();clearedFor.clear();}world=mc.world;main=plan;this.origin=origin;
        protectedPositions.clear();main.cells.forEach(c->protectedPositions.add(origin.add(c.offset())));
    }
    public void observe(BlockPos pos,BlockState state){
        if(worker!=null)worker.serverUpdate(pos,state);
        var expected=pending.get(pos);
        if(expected!=null){if(expected.equals(state))owned.put(pos,expected);pending.remove(pos);pendingAt.remove(pos);}
        if(owned.containsKey(pos)&&!owned.get(pos).equals(state))owned.remove(pos);
        if(transit.containsKey(pos)&&!transit.get(pos).equals(state))transit.remove(pos);
    }
    /** Registers a server-verified bridge/pillar block created by BuilderReach
     * so it follows the same protected, state-checked cleanup as other helpers. */
    public void recordTemporary(BlockPos pos,BlockState state){
        if(pos==null||state==null||state.isAir()||protectedPosition(pos))return;
        transit.put(pos.toImmutable(),state);
    }
    private boolean protectedPosition(BlockPos pos){return protectedPositions.contains(pos);}
    private boolean clear(BlockPos pos){return mc.world.isChunkLoaded(pos)&&mc.world.getWorldBorder().contains(pos)&&mc.world.getBlockState(pos).isAir()&&!protectedPosition(pos);}
    private record Node(BlockPos feet,List<BlockPos> helpers,int steps) {}
    public boolean plan(BuildTask target){
        if(active()||observerStage!=null||main==null||mc.player==null||supplied.contains(target.pos))return false;
        if(target.state!=BuildTask.State.OUT_OF_REACH&&target.state!=BuildTask.State.WAITING_SUPPORT)return false;
        if(clock-attempted.getOrDefault(target.pos,-1000)<100||!mc.player.isOnGround())return false;
        if(lastSearchClock==clock)return false;lastSearchClock=clock;
        attempted.put(target.pos,clock);
        assisted=target;
        // Protect what the task's current layer still consumes. Reserving the
        // material for every future layer made a bought 64-block helper stack
        // unusable, so an air build could remain at 0% forever.
        int relativeLayer=target.pos.getY()-origin.getY();
        int available=MaterialRequirementService.snapshot().count(material)
                -main.remaining(origin,relativeLayer).getOrDefault(material,0);
        if(available<=0){status="Need a spare stack of "+material.getName().getString();return false;}
        var block=((BlockItem)material).getBlock().getDefaultState();
        int observerHelpers=upwardObserver(target.cell.state())?3:2;
        if(observerStage==null&&target.cell.state().isOf(Blocks.OBSERVER)&&available>=observerHelpers&&planObserver(target,block))return true;
        if(target.state==BuildTask.State.WAITING_SUPPORT){
            Direction[] order={Direction.DOWN,Direction.NORTH,Direction.SOUTH,Direction.WEST,Direction.EAST,Direction.UP};
            for(Direction direction:order){
                var adjacent=target.pos.offset(direction);
                var column=helperColumn(adjacent,Math.min(available,6));
                if(!column.isEmpty()){
                    status="Building a temporary click/support face for "+target.item.getName().getString();
                    return start(column,block);
                }
            }
            status="Searching for a safe temporary support for "+target.pos.toShortString();
            return false;
        }
        if(target.state!=BuildTask.State.OUT_OF_REACH)return false;
        // Search virtual stairs. Every rise adds both the bottom attachment and its step.
        var start=mc.player.getBlockPos();var queue=new PriorityQueue<Node>(Comparator.comparingInt((Node n)->n.helpers.size()).thenComparingInt(Node::steps).thenComparingDouble(n->n.feet.getSquaredDistance(target.pos)));queue.add(new Node(start,List.of(),0));
        Set<BlockPos> visited=new HashSet<>();int examined=0,faceChecks=0;
        while(!queue.isEmpty()&&examined++<1200){
            var node=queue.remove();if(!visited.add(node.feet))continue;
            if(!node.helpers.isEmpty()&&node.feet.getSquaredDistance(target.pos)<25&&faceChecks++<80){
                var eye=Vec3d.ofBottomCenter(node.feet).add(0,mc.player.getEyeHeight(mc.player.getPose()),0);
                var hit=resolver.resolve(main,origin,target.cell,eye,target.pos,0,0);
                if(hit!=null&&clearSight(node.helpers,eye,hit.getPos()))return start(node.helpers,block);
            }
            if(node.steps>=10)continue;
            for(var direction:Direction.Type.HORIZONTAL)for(int rise:new int[]{0,1}){
                var feet=node.feet.offset(direction).up(rise);
                if(node.helpers.contains(feet)||node.helpers.contains(feet.up()))continue;
                if(visited.contains(feet)||feet.getSquaredDistance(start)>144||!clear(feet)||!clear(feet.up())||feet.equals(target.pos))continue;
                var additions=new ArrayList<>(node.helpers);boolean valid=true;
                for(var support:stepSupports(feet,rise)){
                    if(additions.contains(support)||owned.containsKey(support))continue;
                    var state=mc.world.getBlockState(support);
                    if(state.isSideSolidFullSquare(mc.world,support,Direction.UP))continue;
                    if(!clear(support)){valid=false;break;}additions.add(support);
                }
                if(valid&&additions.size()<=Math.min(available,8))queue.add(new Node(feet,List.copyOf(additions),node.steps+1));
            }
        }
        status="No safe helper route yet for "+target.pos.toShortString();return false;
    }
    /** Bottom-up temporary column ending next to a block that lacks a usable click/support face. */
    private List<BlockPos> helperColumn(BlockPos top,int available){
        if(available<=0||!clear(top)||new Box(top).intersects(mc.player.getBoundingBox()))return List.of();
        var result=new ArrayList<BlockPos>();
        BlockPos cursor=top;
        for(int depth=0;depth<Math.min(6,available);depth++){
            if(!clear(cursor)||new Box(cursor).intersects(mc.player.getBoundingBox()))return List.of();
            result.add(cursor);
            BlockPos below=cursor.down();
            var belowState=mc.world.getBlockState(below);
            if(!belowState.isAir()&&!belowState.isReplaceable()
                    &&belowState.getFluidState().isEmpty()
                    &&belowState.isSideSolidFullSquare(mc.world,below,Direction.UP)){
                Collections.reverse(result);
                return List.copyOf(result);
            }
            cursor=below;
        }
        return List.of();
    }
    public static List<BlockPos> stepSupports(BlockPos feet,int rise){return rise==1?List.of(feet.down(2),feet.down()):List.of(feet.down());}
    public static boolean upwardObserver(BlockState state){return state.isOf(Blocks.OBSERVER)&&state.get(net.minecraft.state.property.Properties.FACING)==Direction.UP;}
    public void lockObserver(BuildTask task){
        if(task!=null&&upwardObserver(task.cell.state())){
            if(lockedObserver!=task)focusedTicks=0;
            lockedObserver=task;
        }
    }
    public BuildTask focusedObserver(){return lockedObserver;}
    public BuildTask focusedTask(){return lockedObserver!=null?lockedObserver:assisted;}
    public boolean hasFocusedTask(){return focusedTask()!=null;}
    public static boolean observerFacingMatches(BlockState expected,BlockState actual){
        return expected.isOf(Blocks.OBSERVER)&&actual.isOf(Blocks.OBSERVER)
                &&expected.get(net.minecraft.state.property.Properties.FACING)==actual.get(net.minecraft.state.property.Properties.FACING);
    }
    public static boolean stuckResetDue(int focusedTicks){return focusedTicks>=STUCK_RESET_TICKS;}
    public static List<BlockPos> upwardObserverSupports(BlockPos observer){return List.of(observer,observer.up(),observer.up(2));}
    private boolean planObserver(BuildTask task,BlockState helper){
        var pos=task.pos;var desired=task.cell.state().get(net.minecraft.state.property.Properties.FACING);
        if(!mc.world.isChunkLoaded(pos)||!mc.world.getBlockState(pos).isAir()||new Box(pos).intersects(mc.player.getBoundingBox()))return false;
        var bottom=new SchematicPlan.Cell(pos.subtract(origin),helper);
        var temporary=new SchematicPlan(List.of(bottom),main.width,main.height,main.length);
        if(resolver.resolve(temporary,origin,bottom,mc.player.getEyePos(),pos,0,0)==null
                &&movement.find(temporary,origin,new BuildTask(bottom,origin),resolver,new HashSet<>())==null)return false;
        var directions=new ArrayList<>(List.of(Direction.values()));
        directions.sort(Comparator.comparingInt(d->d.getAxis()==Direction.Axis.Y?1:0));
        Collections.rotate(directions,-Math.floorMod(task.retryCount,directions.size()));
        for(var supportDirection:directions){
            if(desired==Direction.UP&&supportDirection==Direction.UP)continue; // reserved for the three-block fallback
            var support=pos.offset(supportDirection);
            if(!clear(support)||new Box(support).intersects(mc.player.getBoundingBox()))continue;
            var face=supportDirection.getOpposite();
            var hit=new BlockHitResult(Vec3d.ofCenter(support).add(Vec3d.of(face.getVector()).multiply(.5)),face,support,false);
            java.util.function.Function<Vec3d,BlockHitResult> exact=eye->{
                if(eye.distanceTo(hit.getPos())>mc.player.getBlockInteractionRange()-.2
                        ||MachineryPlacement.observerFacing(eye,hit.getPos())!=desired)return null;
                return resolver.predictSupportedPlacement(main,origin,task.cell,eye,hit)?hit:null;
            };
            if(exact.apply(mc.player.getEyePos())==null&&movement.find(main,origin,task,exact,new HashSet<>())==null)continue;
            return beginObserverSupports(task,helper,List.of(pos,support),desired,false);
        }
        // UP fallback: build the full column even when no current side viewpoint
        // exists. After opening the bottom cell, POSITION keeps routing downward
        // until the underside placement ray is valid.
        if(desired==Direction.UP&&clear(pos.up())&&clear(pos.up(2)))
            return beginObserverSupports(task,helper,upwardObserverSupports(pos),desired,true);
        return false;
    }
    private boolean beginObserverSupports(BuildTask task,BlockState helper,List<BlockPos> supports,Direction desired,boolean fallback){
        observerSlot=task.pos;observerTask=task;observerStage=ObserverStage.SUPPORTS;observerHelperState=helper;
        lockedObserver=task;observerPositionTicks=0;focusedTicks=0;
        observerConstruction.clear();observerConstruction.addAll(supports);
        observerHelpers.clear();supports.stream().filter(p->!p.equals(task.pos)).forEach(observerHelpers::add);
        start(supports,helper);
        status="Observer "+desired.asString()+": "+(fallback?"three-block vertical fallback":"validated side helper")+" at "+task.pos.toShortString();
        return true;
    }
    public static boolean clearSight(List<BlockPos> supports,Vec3d eye,Vec3d hit){
        return supports.stream().noneMatch(pos->new Box(pos).contract(.001).raycast(eye,hit).isPresent());
    }
    public void placementFailed(BuildTask task){
        if(task!=null&&task==lockedObserver&&observerStage==ObserverStage.PLACE){
            observerStage=ObserverStage.POSITION;observerPositionTicks++;movement.stop();aim=null;
            status="Observer placement angle changed; recalculating without leaving the target";
        }
    }
    public boolean recoverWrongObserver(BuildTask task,BlockState actual){
        if(!task.cell.state().isOf(Blocks.OBSERVER)||!actual.isOf(Blocks.OBSERVER)
                ||observerFacingMatches(task.cell.state(),actual))return false;
        observerSlot=task.pos;observerTask=task;assisted=task;observerStage=ObserverStage.RECOVER_WRONG;
        observerRetryAfterCleanup=true;
        age=settled=0;breaking=null;movement.stop();
        status="Wrong observer facing at "+task.pos.toShortString()+"; removing it before a different verified retry";
        return true;
    }
    public static boolean removable(boolean owned,boolean sameState,boolean schematic,boolean supportsBuild,boolean supportsPlayer){
        return owned&&sameState&&!schematic&&!supportsBuild&&!supportsPlayer;
    }
    private boolean start(List<BlockPos> positions,BlockState state){
        supplied.add(assisted.pos);
        if(observerStage==null)focusedTicks=0;
        // Support routing is routine progress. Keep it in the builder's sleek
        // status HUD instead of flooding Minecraft chat for every bridge cell.
        var cells=positions.stream().distinct().map(p->new SchematicPlan.Cell(p.subtract(origin),state)).toList();
        auxiliary=new SchematicPlan(cells,main.width,main.height,main.length);
        if(worker==null){worker=new VanillaSchematicPlacer(false);worker.onTemporaryPlacement((pos,placed)->{pending.put(pos,placed);pendingAt.put(pos,clock);});}
        worker.begin(auxiliary,origin);age=0;status="Building "+cells.size()+" temporary step/support blocks";return true;
    }
    public void render(){
        if(auxiliary!=null){worker.tickRender();return;}
        long now=System.nanoTime();double dt=frame==0?0:(now-frame)/1e9;frame=now;
        if(aim==null||mc.player==null||mc.currentScreen!=null||!mc.isWindowFocused())return;
        var look=PlacementLook.at(mc.player.getEyePos(),aim);if(look==null)return;
        var turn=rotation.step(mc.player.getYaw(),mc.player.getPitch(),look.yaw(),look.pitch(),dt,110,9);
        mc.player.setYaw((float)turn[0]);mc.player.setPitch((float)turn[1]);
    }
    public void tickClock(){
        clock++;
        // Cleanup and recovery are part of the same pending-block workflow, so
        // they are watched too; a blocked breaking route cannot idle forever.
        if(focusedTask()!=null)focusedTicks++;
        pending.entrySet().removeIf(e->{
            if(clock-pendingAt.getOrDefault(e.getKey(),clock)<80||!mc.world.isChunkLoaded(e.getKey()))return false;
            if(mc.world.getBlockState(e.getKey()).equals(e.getValue()))owned.put(e.getKey(),e.getValue());
            pendingAt.remove(e.getKey());return true;
        });
    }
    /** Resets a whole pending-block strategy after roughly 18 seconds, including movement and aiming time. */
    public BuildTask resetStuckAttempt(){
        var task=focusedTask();
        if(task==null||!stuckResetDue(focusedTicks)||main.verified(task.cell,origin))return null;
        focusedTicks=0;pause();
        if(worker!=null)worker.reset();auxiliary=null;
        supplied.remove(task.pos);attempted.remove(task.pos);
        if(task==lockedObserver){
            observerRetryAfterCleanup=true;
            for(var pos:observerConstruction)if(mc.world.isChunkLoaded(pos)&&Objects.equals(mc.world.getBlockState(pos),observerHelperState))owned.put(pos,observerHelperState);
            var actual=mc.world.isChunkLoaded(task.pos)?mc.world.getBlockState(task.pos):Blocks.AIR.getDefaultState();
            if(actual.isOf(Blocks.OBSERVER)&&!observerFacingMatches(task.cell.state(),actual))observerStage=ObserverStage.RECOVER_WRONG;
            else if(owned.containsKey(task.pos)||pending.containsKey(task.pos))observerStage=ObserverStage.OPEN_TARGET;
            else if(!observerHelpers.isEmpty()||observerHelpers.stream().anyMatch(p->owned.containsKey(p)||pending.containsKey(p)))observerStage=ObserverStage.REMOVE_TOP;
            else{
                observerStage=null;observerSlot=null;observerTask=null;observerHelpers.clear();observerConstruction.clear();observerHelperState=null;observerRetryAfterCleanup=false;
                assisted=task;lockedObserver=task;
            }
            status="18-second Observer reset: changing helper side, route, position and placement angle";
        }else{
            clearing=localRemaining()>0;clearCount=localRemaining();
            status="18-second placement reset: cleaning helpers before a different route and angle";
        }
        return task;
    }
    public VanillaSchematicPlacer.Result tick(){
        if(observerStage==ObserverStage.RECOVER_WRONG)return tickWrongObserver();
        if(observerStage==ObserverStage.POSITION)return tickObserverPosition();
        if(observerStage==ObserverStage.OPEN_TARGET||observerStage==ObserverStage.REMOVE_TOP){
            var pos=observerStage==ObserverStage.OPEN_TARGET?observerSlot:observerSlot.up();
            boolean cleared=observerStage==ObserverStage.OPEN_TARGET
                    ?mc.world.isChunkLoaded(pos)&&mc.world.getBlockState(pos).isAir()&&!pending.containsKey(pos)&&!owned.containsKey(pos)
                    :observerHelpers.stream().allMatch(p->mc.world.isChunkLoaded(p)&&mc.world.getBlockState(p).isAir()&&!pending.containsKey(p)&&!owned.containsKey(p));
            if(cleared){
                pause();
                if(observerStage==ObserverStage.OPEN_TARGET){
                    if(observerRetryAfterCleanup){observerStage=ObserverStage.REMOVE_TOP;status="Timed-out Observer slot opened; cleaning the old helper setup";}
                    else{
                        observerStage=ObserverStage.POSITION;
                        var facing=observerTask.cell.state().get(net.minecraft.state.property.Properties.FACING);
                        status="Observer slot clear: continuously repositioning for detecting face "+facing.asString();
                    }
                }
                else finishObserverCleanup();
                return VanillaSchematicPlacer.Result.WORKING;
            }
            var result=cleanup();
            status="Observer helper sequence: "+(observerStage==ObserverStage.OPEN_TARGET?"remove the temporary target block, then move to the exact placement viewpoint":"remove every owned helper after observer verification");
            return result==VanillaSchematicPlacer.Result.LAYER_DONE?VanillaSchematicPlacer.Result.WAITING:result;
        }
        if(clearing){
            var result=cleanup();
            if(result==VanillaSchematicPlacer.Result.LAYER_DONE||remaining()<clearCount||result==VanillaSchematicPlacer.Result.WAITING){
                pause();clearing=false;status="Helper cleared or inaccessible; rechecking the machine placement";
            }
            return VanillaSchematicPlacer.Result.WORKING;
        }

        // A helper route is a means to provide one native click face.  Its
        // lower planned cells become unnecessary when bridging has already
        // produced an adjacent verified block. Continuing the auxiliary plan
        // in that case made the worker walk around above the target trying to
        // place a foundation underneath itself. Hand control back immediately
        // and let the main worker place the schematic block.
        if(auxiliary!=null&&observerStage==null&&assisted!=null&&hasSupportFace(assisted.pos)){
            worker.reset();auxiliary=null;age=0;
            status="Temporary click face ready; placing the schematic block";
            return VanillaSchematicPlacer.Result.WORKING;
        }
        if(auxiliary==null&&observerStage==ObserverStage.SUPPORTS){
            if(observerSupportsConfirmed()){observerStage=ObserverStage.OPEN_TARGET;age=0;status="All Observer helpers verified; opening the target slot";}
            else if(pending.keySet().stream().anyMatch(observerConstruction::contains))status="Waiting for Observer helper server confirmation";
            else restartObserverSupports();
            return VanillaSchematicPlacer.Result.WORKING;
        }
        if(auxiliary==null)return VanillaSchematicPlacer.Result.WAITING;
        var result=worker.tick(auxiliary,origin,worker.activeLayer(),0,0);age++;
        if(observerStage==ObserverStage.SUPPORTS){
            if(observerSupportsConfirmed()){worker.reset();auxiliary=null;observerStage=ObserverStage.OPEN_TARGET;age=0;status="All Observer helpers verified; opening the target slot";return VanillaSchematicPlacer.Result.WORKING;}
            if(result==VanillaSchematicPlacer.Result.LAYER_DONE||age>1200){restartObserverSupports();return VanillaSchematicPlacer.Result.WORKING;}
        }else if(result==VanillaSchematicPlacer.Result.LAYER_DONE||age>1200){worker.reset();auxiliary=null;status="Helper route ready; rechecking placement";}
        return VanillaSchematicPlacer.Result.WORKING;
    }
    private boolean hasSupportFace(BlockPos target){
        for(Direction direction:Direction.values()){
            BlockPos support=target.offset(direction);
            var state=mc.world.getBlockState(support);
            if(state.isAir()||state.isReplaceable()||!state.getFluidState().isEmpty())continue;
            if(!state.getOutlineShape(mc.world,support).isEmpty())return true;
        }
        return false;
    }
    private boolean observerSupportsConfirmed(){
        return !observerConstruction.isEmpty()&&observerConstruction.stream()
                .allMatch(p->owned.containsKey(p)&&Objects.equals(owned.get(p),mc.world.getBlockState(p)));
    }
    private void restartObserverSupports(){
        worker.reset();auxiliary=null;age=0;
        var missing=observerConstruction.stream().filter(p->!owned.containsKey(p)&&!pending.containsKey(p)).toList();
        if(missing.isEmpty()){status="Waiting for all three Observer helpers to be server-confirmed";return;}
        var cells=missing.stream().map(p->new SchematicPlan.Cell(p.subtract(origin),observerHelperState)).toList();
        auxiliary=new SchematicPlan(cells,main.width,main.height,main.length);
        worker.begin(auxiliary,origin);
        status="Observer fallback continuing: "+missing.size()+" helper block(s) still required";
    }
    private VanillaSchematicPlacer.Result tickObserverPosition(){
        if(observerTask==null||observerSlot==null){finishObserverCleanup();return VanillaSchematicPlacer.Result.WORKING;}
        if(movement.active()){
            var result=movement.tick();aim=movement.aim();
            if(result==BuilderMovement.Result.MOVING){status="Moving downward/around for exact Observer "+observerTask.cell.state().get(net.minecraft.state.property.Properties.FACING).asString()+" angle";return VanillaSchematicPlacer.Result.WORKING;}
            movement.stop();aim=null;
            observerPositionTicks+=30;
        }
        var direct=resolver.resolve(main,origin,observerTask.cell,mc.player.getEyePos(),observerSlot,observerTask.retryCount,0);
        if(direct!=null){observerStage=ObserverStage.PLACE;observerPositionTicks=0;status="Exact Observer angle reached; placing now";return VanillaSchematicPlacer.Result.WORKING;}
        var inspected=new HashSet<BlockPos>();
        var path=movement.find(main,origin,observerTask,
                eye->resolver.resolve(main,origin,observerTask.cell,eye,observerSlot,observerTask.retryCount,0),inspected);
        observerTask.watchedPath.addAll(inspected);
        if(path!=null){movement.start(path);aim=movement.aim();observerPositionTicks++;status="Continuing reposition for Observer; build remains active";}
        else{observerPositionTicks++;status="Searching continuously for a safe lower Observer placement position";}
        if(observerPositionTicks>STUCK_RESET_TICKS){
            observerRetryAfterCleanup=true;observerStage=ObserverStage.REMOVE_TOP;observerPositionTicks=0;
            status="Observer position remained blocked; cleaning helpers and trying another calculated setup";
        }
        return VanillaSchematicPlacer.Result.WORKING;
    }
    private VanillaSchematicPlacer.Result tickWrongObserver(){
        if(observerSlot==null||observerTask==null){finishObserverCleanup();return VanillaSchematicPlacer.Result.WORKING;}
        if(!mc.world.isChunkLoaded(observerSlot)){status="Wrong observer cleanup waits for its chunk";return VanillaSchematicPlacer.Result.WAITING;}
        var state=mc.world.getBlockState(observerSlot);
        if(SchematicPlan.placementEquivalent(observerTask.cell.state(),state)){
            observerRetryAfterCleanup=false;observerStage=ObserverStage.REMOVE_TOP;return VanillaSchematicPlacer.Result.WORKING;
        }
        if(state.isAir()){
            com.zenya.utils.PvpInputManager.release("frost-helper-break");movement.stop();aim=null;age=0;
            if(observerHelpers.isEmpty())finishObserverCleanup();else observerStage=ObserverStage.REMOVE_TOP;
            return VanillaSchematicPlacer.Result.WORKING;
        }
        if(!state.isOf(Blocks.OBSERVER)){
            status="Observer retry stopped: target changed to "+state.getBlock().getName().getString();
            return VanillaSchematicPlacer.Result.WAITING;
        }
        if(movement.active()){
            var result=movement.tick();aim=movement.aim();
            if(result==BuilderMovement.Result.MOVING)return VanillaSchematicPlacer.Result.WORKING;
            movement.stop();
        }
        var hit=ray(observerSlot,mc.player.getEyePos());
        if(hit==null){
            var path=movement.find(main,origin,observerTask,eye->ray(observerSlot,eye),new HashSet<>());
            if(path!=null){movement.start(path);return VanillaSchematicPlacer.Result.WORKING;}
            status="Wrong observer waits for a safe breaking position at "+observerSlot.toShortString();
            return VanillaSchematicPlacer.Result.WAITING;
        }
        aim=hit.getPos();var actual=mc.player.raycast(mc.player.getBlockInteractionRange(),1,false);
        if(actual instanceof BlockHitResult look&&look.getType()==HitResult.Type.BLOCK&&look.getBlockPos().equals(observerSlot))
            com.zenya.utils.PvpInputManager.holdMouse("frost-helper-break",com.zenya.utils.PvpInputManager.MouseButton.ATTACK);
        else com.zenya.utils.PvpInputManager.release("frost-helper-break");
        status="Removing incorrectly faced observer at "+observerSlot.toShortString();
        return VanillaSchematicPlacer.Result.WORKING;
    }
    private void finishObserverCleanup(){
        var retry=observerRetryAfterCleanup;var retryPos=observerSlot;var retryTask=observerTask!=null?observerTask:lockedObserver;
        observerStage=null;observerSlot=null;observerTask=null;assisted=null;observerHelpers.clear();observerConstruction.clear();observerHelperState=null;observerRetryAfterCleanup=false;
        if(retry&&retryTask!=null){
            if(retryPos!=null){supplied.remove(retryPos);attempted.remove(retryPos);}
            assisted=retryTask;lockedObserver=retryTask;focusedTicks=0;
            status="Observer helpers cleared; trying another support side, path and angle";
        }else{lockedObserver=null;focusedTicks=0;status="Observer facing and helper cleanup verified";}
    }
    public void afterPlacement(){
        if(observerStage==ObserverStage.PLACE){
            if(observerTask!=null&&main.verified(observerTask.cell,origin)){focusedTicks=0;observerStage=ObserverStage.REMOVE_TOP;}
            return;
        }
        if(lockedObserver!=null&&main.verified(lockedObserver.cell,origin)&&observerStage==null){lockedObserver=null;focusedTicks=0;status="Upward Observer verified without helpers";return;}
        if(assisted!=null&&main.verified(assisted.cell,origin)){
            focusedTicks=0;
            if(localRemaining()>0){clearing=true;clearCount=localRemaining();}
            assisted=null;
        }
    }
    private BlockHitResult ray(BlockPos pos,Vec3d eye){
        if(eye.distanceTo(Vec3d.ofCenter(pos))>mc.player.getBlockInteractionRange()-.2)return null;
        var hit=mc.world.raycast(new RaycastContext(eye,Vec3d.ofCenter(pos),RaycastContext.ShapeType.OUTLINE,RaycastContext.FluidHandling.NONE,mc.player));
        return hit.getType()==HitResult.Type.BLOCK&&hit.getBlockPos().equals(pos)?hit:null;
    }
    private boolean structuralRemoval(BlockPos pos){
        boolean temporarySlot=pos.equals(observerSlot)&&observerStage==ObserverStage.OPEN_TARGET;
        if(protectedPosition(pos)&&!temporarySlot||!mc.world.isChunkLoaded(pos)||!Objects.equals(owned.get(pos),mc.world.getBlockState(pos)))return false;
        for(var cell:main.cells)if(DependencyResolver.supports(cell.state(),origin.add(cell.offset())).contains(pos))return false;
        // Do not open a water container or drop a gravity block while removing a temporary wall.
        for(var d:Direction.values()){
            var neighbor=pos.offset(d);if(!mc.world.isChunkLoaded(neighbor))return false;
            var state=mc.world.getBlockState(neighbor);
            if(d!=Direction.DOWN&&state.getBlock() instanceof FluidBlock)return false;
            if(d==Direction.UP&&state.getBlock() instanceof FallingBlock)return false;
        }
        return true;
    }
    private boolean safeToRemove(BlockPos pos){
        if(!structuralRemoval(pos))return false;
        var floor=BlockPos.ofFloored(mc.player.getX(),mc.player.getY()-.05,mc.player.getZ());
        return removable(owned.containsKey(pos),Objects.equals(owned.get(pos),mc.world.getBlockState(pos)),protectedPosition(pos)&&!(pos.equals(observerSlot)&&observerStage==ObserverStage.OPEN_TARGET),false,
                floor.equals(pos)||new Box(pos).intersects(mc.player.getBoundingBox()));
    }
    public VanillaSchematicPlacer.Result cleanup(){
        status="Removing temporary helpers";
        // A completed layer no longer needs its travel route. Merge it into
        // the ordinary protected/state-checked cleanup ledger only now; doing
        // this after one placement stranded the player mid-layer.
        if(!transit.isEmpty()){owned.putAll(transit);transit.clear();}
        if(breaking!=null){
            if(mc.world.isChunkLoaded(breaking)&&mc.world.getBlockState(breaking).isAir()){com.zenya.utils.PvpInputManager.release("frost-helper-break");
                if(++settled>=10){owned.remove(breaking);breaking=null;com.zenya.utils.PvpInputManager.release("frost-helper-break");age=settled=0;}return VanillaSchematicPlacer.Result.WORKING;
            }
            if(!safeToRemove(breaking)||++age>240){breaking=null;com.zenya.utils.PvpInputManager.release("frost-helper-break");return VanillaSchematicPlacer.Result.WAITING;}
            var hit=ray(breaking,mc.player.getEyePos());
            if(hit==null){com.zenya.utils.PvpInputManager.release("frost-helper-break");breaking=null;return VanillaSchematicPlacer.Result.WAITING;}
            aim=hit.getPos();var actual=mc.player.raycast(mc.player.getBlockInteractionRange(),1,false);
            if(actual instanceof BlockHitResult look&&look.getType()==HitResult.Type.BLOCK&&look.getBlockPos().equals(breaking)){
                com.zenya.utils.PvpInputManager.holdMouse("frost-helper-break",com.zenya.utils.PvpInputManager.MouseButton.ATTACK);
            }else com.zenya.utils.PvpInputManager.release("frost-helper-break");
            return VanillaSchematicPlacer.Result.WORKING;
        }
        if(movement.active()){var result=movement.tick();aim=movement.aim();if(result==BuilderMovement.Result.MOVING)return VanillaSchematicPlacer.Result.WORKING;movement.stop();}
        if(remaining()==0)return VanillaSchematicPlacer.Result.LAYER_DONE;
        var order=new ArrayList<>(owned.keySet());order.sort(Comparator.comparingInt(BlockPos::getY).reversed());
        if(observerStage==ObserverStage.OPEN_TARGET)order.removeIf(p->!p.equals(observerSlot));
        if(observerStage==ObserverStage.REMOVE_TOP)order.removeIf(p->!observerHelpers.contains(p));
        if(clearing&&assisted!=null)order.sort(Comparator.comparingDouble(p->p.getSquaredDistance(assisted.pos)));
        for(var pos:order){
            if(!mc.world.isChunkLoaded(pos))continue;
            if(!owned.get(pos).equals(mc.world.getBlockState(pos))){owned.remove(pos);continue;}
            if(!structuralRemoval(pos))continue;
            var hit=ray(pos,mc.player.getEyePos());if(safeToRemove(pos)&&hit!=null){breaking=pos;aim=hit.getPos();age=settled=0;return VanillaSchematicPlacer.Result.WORKING;}
            var cell=new SchematicPlan.Cell(pos.subtract(origin),owned.get(pos));
            var path=movement.find(main,origin,new BuildTask(cell,origin),eye->{
                var floor=BlockPos.ofFloored(eye.x,eye.y-mc.player.getEyeHeight(mc.player.getPose())-.05,eye.z);
                return floor.equals(pos)?null:ray(pos,eye);
            },new HashSet<>());
            if(path!=null){movement.start(path);return VanillaSchematicPlacer.Result.WORKING;}
        }
        status="Helper cleanup waits for safe access; build remains active";return VanillaSchematicPlacer.Result.WAITING;
    }
    public void pause(){com.zenya.utils.PvpInputManager.release(JUMP_OWNER);if(worker!=null)worker.suspend();movement.stop();if(mc.interactionManager!=null)com.zenya.utils.PvpInputManager.release("frost-helper-break");breaking=null;aim=null;}
    public void resetWork(){pause();inventory.cancel();pillar=null;clearing=false;assisted=observerTask;if(observerStage==ObserverStage.SUPPORTS)observerStage=ObserverStage.OPEN_TARGET;if(worker!=null)worker.reset();auxiliary=null;}
}
