package com.zenya.utils.schematic.addon;

import java.util.*;
import net.minecraft.client.MinecraftClient;
import net.minecraft.block.BlockState;
import net.minecraft.item.Item;
import net.minecraft.registry.Registries;
import net.minecraft.state.property.Properties;
import net.minecraft.util.math.*;

/** Lowest unfinished layer, targeted dependency polling and stable item grouping. */
public final class BuildScheduler {
    private final MinecraftClient mc=MinecraftClient.getInstance();
    private final SchematicPlan plan;
    private final BlockPos origin;
    private final Map<BlockPos,BuildTask> tasks=new LinkedHashMap<>();
    private final Map<BlockPos,BuildTask> owners=new HashMap<>();
    private final NavigableMap<Integer,List<BuildTask>> layers=new TreeMap<>();
    private final Set<BlockPos> changed=new HashSet<>();
    private long ticks;
    private int completedPositions;
    private int completedTasks;
    private int activeLayer;
    private boolean debug;
    public BuildScheduler(SchematicPlan plan,BlockPos origin){
        this.plan=plan;this.origin=origin;
        for(var cell:plan.automaticCells)if(!plan.linkedSecondary(cell)) {
            var task=new BuildTask(cell,origin);
            task.dependencies.addAll(plan.expectedStates(cell,origin).keySet());
            task.dependencies.addAll(DependencyResolver.supports(cell.state(),task.pos));
            tasks.put(task.pos,task);
            layers.computeIfAbsent(task.pos.getY(),ignored->new ArrayList<>()).add(task);
            plan.expectedStates(cell,origin).keySet().forEach(pos->owners.put(pos,task));
        }
        activeLayer=layers.isEmpty()?origin.getY()+plan.height-1:layers.firstKey();
    }
    public void debug(boolean value){debug=value;}
    public long ticks(){return ticks;}
    public Collection<BuildTask> tasks(){return tasks.values();}
    public BuildTask taskAt(BlockPos position){return tasks.get(position);}
    public static boolean positionalRetryDue(long ticks,long nextCheckTick,boolean positional){return positional&&ticks>=nextCheckTick+60;}
    public boolean complete(){return completedTasks==tasks.size();}
    public int completedPositions(){return completedPositions;}
    public void serverUpdate(BlockPos pos,BlockState state) {
        changed(pos);
        var task=owners.get(pos);
        if(task!=null&&task.conflictingUpdates.containsKey(pos)) {
            if(state.equals(plan.expectedStates(task.cell,origin).get(pos))) {
                task.conflictingUpdates.remove(pos);
                if(task.conflictingUpdates.isEmpty()&&!task.active())state(task,BuildTask.State.READY,"Server corrected previously conflicting state");
            } else task.conflictingUpdates.put(pos,state);
        }
    }
    public void rejectedUpdates(BuildTask task,Map<BlockPos,BlockState> updates) {
        var expected=plan.expectedStates(task.cell,origin);
        updates.forEach((pos,state)->{if(!state.equals(expected.get(pos)))task.conflictingUpdates.put(pos,state);});
    }
    public int layer(){
        Integer candidate=activeLayer;
        while(candidate!=null){
            for(var task:layers.getOrDefault(candidate,List.of()))
                if(task.state!=BuildTask.State.PLACED&&task.state!=BuildTask.State.PERMANENT_FAILURE){
                    activeLayer=candidate;
                    return candidate;
                }
            candidate=layers.higherKey(candidate);
        }
        return origin.getY()+plan.height-1;
    }
    public static <T> Comparator<T> order(java.util.function.ToIntFunction<T> priority,java.util.function.Predicate<T> sameItem,
        java.util.function.ToDoubleFunction<T> distance,java.util.function.ToIntFunction<T> failures){
        // Walking across an entire schematic costs far more than one vanilla
        // hotbar change, but switching for every adjacent block also wastes
        // time. Squared-distance bands keep work inside a four-block local
        // neighbourhood, then group the currently held item inside that band.
        return Comparator.<T>comparingInt(priority)
                .thenComparingInt(t->(int)Math.floor(Math.max(0.0,distance.applyAsDouble(t))/16.0))
                .thenComparingInt(t->sameItem.test(t)?0:1)
                .thenComparingDouble(distance).thenComparingInt(failures);
    }
    public List<BuildTask> ready(boolean dependenciesOnly){
        int y=layer();
        Item selected=mc.player.getMainHandStack().getItem();
        Comparator<BuildTask> ordering=order(t->plan.priority(t.cell),t->t.item==selected,
                t->Vec3d.ofCenter(t.pos).squaredDistanceTo(mc.player.getEntityPos()),t->t.retryCount);
        if(!dependenciesOnly)return LayerQueue.ready(tasks.values(),t->t.state==BuildTask.State.READY,t->t.pos.getY(),y,ordering);
        var roots=tasks.values().stream().filter(t->t.pos.getY()==y&&t.blocked()).toList();
        var required=LayerQueue.prerequisites(roots,t->t.prerequisites.stream().map(owners::get)
                .filter(Objects::nonNull).filter(d->d!=t).toList(),
                t->t.state==BuildTask.State.PLACED,t->t.state==BuildTask.State.READY,t->true);
        return required.stream().sorted(ordering).toList();
    }
    public void changed(BlockPos position) { changed.add(position.toImmutable()); }
    public Map<Item,Integer> readyItems(){var items=new HashMap<Item,Integer>();for(var task:layers.getOrDefault(layer(),List.of()))if(task.state==BuildTask.State.READY)items.merge(task.item,1,Integer::sum);return items;}
    public void tick(boolean force){
        if(!force)ticks++;
        if(!force&&ticks%10!=0&&changed.isEmpty())return;
        var inventory=MaterialRequirementService.snapshot();
        // Building is strictly layer ordered, so evaluating all ~64k cells on
        // every scheduler pass only destroys client TPS without making any
        // higher cell actionable. Higher layers are evaluated when they become
        // the active layer; server updates are retained in the world meanwhile.
        int activeLayer=layer();
        for(var task:layers.getOrDefault(activeLayer,List.of())){
            if(task.active())continue;
            // Once the world has applied the rejecting update it is no longer a ghost;
            // ordinary dependency/range changes can make this task eligible again.
            task.conflictingUpdates.entrySet().removeIf(e->mc.world.isChunkLoaded(e.getKey())&&mc.world.getBlockState(e.getKey()).equals(e.getValue()));
            if(task.conflictingUpdates.isEmpty()&&plan.verified(task.cell,origin)){state(task,BuildTask.State.PLACED,"Verified target and linked parts");continue;}
            if(task.state==BuildTask.State.PLACED){state(task,BuildTask.State.READY,"Previously verified position changed");}
            if(task.blocked()){
                if(force)task.state=BuildTask.State.READY;
                else{
                    if(ticks<task.nextCheckTick&&Collections.disjoint(changed,task.dependencies)&&Collections.disjoint(changed,task.watchedPath))continue;
                    boolean worldChanged=!observe(task).equals(task.observed);
                    boolean moved=task.observedPlayer!=null&&task.observedPlayer.squaredDistanceTo(mc.player.getEntityPos())>.25;
                    boolean items=inventory.count(task.item)!=task.observedInventory||task.failure==BuildTask.Failure.INVENTORY_SYNC&&slotSignature(task.item)!=task.observedSlots;
                    boolean retryPosition=positionalRetryDue(ticks,task.nextCheckTick,task.observesPosition());
                    if(!retryPosition&&!BuildTask.shouldWake(worldChanged,task.observesPosition(),moved,task.state==BuildTask.State.WAITING_ITEM,items))continue;
                    task.state=BuildTask.State.READY;
                }
            }
            if(task.state!=BuildTask.State.READY)continue;
            task.prerequisites.clear();
            if(!task.conflictingUpdates.isEmpty()) {
                block(task,BuildTask.State.WAITING_DEPENDENCY,BuildTask.Failure.SERVER_REJECTED,"Server state conflicts with the local prediction; waiting for a corrected update");continue;
            }
            if(!mc.world.isChunkLoaded(task.pos)){block(task,BuildTask.State.WAITING_DEPENDENCY,BuildTask.Failure.UNLOADED,"Target chunk is unloaded");continue;}
            if(plan.matchesDuringBuild(task.cell,origin,mc.world.getBlockState(task.pos))) {
                var mate=plan.chestPartner(task.cell,origin);
                if(mate!=null)task.prerequisites.add(mate);
                block(task,BuildTask.State.WAITING_DEPENDENCY,BuildTask.Failure.LINKED_PART,"Waiting for the declared chest partner to join");continue;
            }
            if(!mc.player.isCreative()&&inventory.count(task.item)==0&&!BlockStateAdjustment.canAdjust(task.cell.state(),mc.world.getBlockState(task.pos))){block(task,BuildTask.State.WAITING_ITEM,BuildTask.Failure.MISSING_ITEM,"Missing "+Registries.ITEM.getId(task.item)+"; available=0");continue;}
            var actual=mc.world.getBlockState(task.pos);task.lastObservedState=actual;
            if(plan.isLinked(task.cell)&&actual.equals(task.cell.state())){
                block(task,BuildTask.State.WAITING_DEPENDENCY,BuildTask.Failure.LINKED_PART,"Primary block exists; waiting for matching linked part");continue;
            }
            if(!SchematicPlan.openForPlacement(actual)&&!plan.intermediate(task.cell,actual)&&!BlockStateAdjustment.canAdjust(task.cell.state(),actual)){
                block(task,BuildTask.State.WRONG_STATE,BuildTask.Failure.OCCUPIED,"Target occupied: expected="+task.cell.state()+" actual="+actual);continue;
            }
            if(!task.cell.state().canPlaceAt(mc.world,task.pos)){
                task.prerequisites.addAll(DependencyResolver.supports(task.cell.state(),task.pos));
                block(task,BuildTask.State.WAITING_SUPPORT,BuildTask.Failure.MISSING_SUPPORT,"Native block support/dependency is not present");continue;
            }
            boolean support=false;
            for(var d:Direction.values()){
                var pos=task.pos.offset(d);var state=mc.world.getBlockState(pos);
                if(!state.isAir()&&!state.isReplaceable()&&state.getFluidState().isEmpty()&&!state.getOutlineShape(mc.world,pos).isEmpty()){support=true;break;}
            }
            if(!support&&actual.isAir()) {
                // Any one planned neighboring support can supply a click face. Prefer below,
                // then the current layer; do not turn all six neighbors into requirements.
                Arrays.stream(Direction.values()).map(task.pos::offset).filter(owners::containsKey)
                    .filter(pos->owners.get(pos)!=task)
                    .min(Comparator.comparingInt((BlockPos pos)->pos.getY()>task.pos.getY()?2:pos.getY()<task.pos.getY()?0:1))
                    .ifPresent(task.prerequisites::add);
                block(task,BuildTask.State.WAITING_SUPPORT,BuildTask.Failure.MISSING_SUPPORT,"No adjacent native click surface");
            }
        }
        changed.clear();
    }
    private BlockState normalized(BlockState state,boolean target){
        if(target)return state;
        if(state.contains(Properties.POWERED))state=state.with(Properties.POWERED,false);
        if(state.contains(Properties.POWER))state=state.with(Properties.POWER,0);
        if(state.contains(Properties.LIT))state=state.with(Properties.LIT,false);
        if(state.contains(Properties.TRIGGERED))state=state.with(Properties.TRIGGERED,false);
        return state;
    }
    private Map<BlockPos,BlockState> observe(BuildTask task){
        var states=new HashMap<BlockPos,BlockState>();
        var positions=new HashSet<>(task.dependencies);positions.addAll(task.watchedPath);
        for(var pos:positions)if(mc.world.isChunkLoaded(pos))states.put(pos,normalized(mc.world.getBlockState(pos),pos.equals(task.pos)));
        return Map.copyOf(states);
    }
    private int slotSignature(Item item){int hash=1;for(int i=0;i<36;i++){var stack=mc.player.getInventory().getStack(i);if(stack.isOf(item))hash=31*hash+i*131+stack.getCount();}return hash;}
    public void state(BuildTask task,BuildTask.State next,String reason){
        if(debug&&(task.state!=next||!task.reason.equals(reason)))org.slf4j.LoggerFactory.getLogger("Auto Builder Task").info("{} pos={} state={} reason={} retry={} dependencies={}",Registries.ITEM.getId(task.item),task.pos,next,reason,task.retryCount,task.dependencies);
        if(task.state!=next){
            int size=plan.expectedStates(task.cell,origin).size();
            if(task.state==BuildTask.State.PLACED)completedPositions=Math.max(0,completedPositions-size);
            if(next==BuildTask.State.PLACED)completedPositions+=size;
            if(task.state==BuildTask.State.PLACED)completedTasks=Math.max(0,completedTasks-1);
            if(next==BuildTask.State.PLACED)completedTasks++;
        }
        if(next!=BuildTask.State.PLACED&&next!=BuildTask.State.PERMANENT_FAILURE
                &&task.pos.getY()<activeLayer)activeLayer=task.pos.getY();
        task.state=next;task.reason=reason;
        if(next==BuildTask.State.PLACED||next==BuildTask.State.READY)plan.retryReasons.remove(task.cell);
    }
    public void block(BuildTask task,BuildTask.State state,BuildTask.Failure failure,String reason){
        task.failure=failure;state(task,state,reason);task.observed=observe(task);
        task.observedPlayer=mc.player.getEntityPos();task.observedInventory=MaterialRequirementService.snapshot().count(task.item);task.observedSlots=slotSignature(task.item);
        task.lastObservedState=mc.world.getBlockState(task.pos);task.nextCheckTick=ticks+20;
        plan.retryReasons.put(task.cell,state+": "+reason);
    }
    public void attempted(BuildTask task){task.retryCount++;task.lastAttemptTick=ticks;}
    public void confirmed(BuildTask task){
        if(debug)org.slf4j.LoggerFactory.getLogger("Auto Builder Verify").info("{} pos={} expected={} actual={} result=EXACT_MATCH",Registries.ITEM.getId(task.item),task.pos,task.cell.state(),mc.world.getBlockState(task.pos));
        task.conflictingUpdates.clear();state(task,BuildTask.State.PLACED,"Server/world state verified");plan.retryReasons.remove(task.cell);
        plan.expectedStates(task.cell,origin).keySet().forEach(this::changed);
    }
    public String summary(){
        var counts=new EnumMap<BuildTask.State,Integer>(BuildTask.State.class);
        int activeY=layer();
        for(var t:tasks.values())if(t.state!=BuildTask.State.PLACED&&t.pos.getY()==activeY)counts.merge(t.state,1,Integer::sum);
        var parts=new ArrayList<String>();
        counts.forEach((state,count)->parts.add(count+" "+switch(state){case READY->"ready";case WAITING_SUPPORT->"support";case WAITING_ITEM->"item";case OUT_OF_REACH->"out of reach";case WAITING_DEPENDENCY->"dependency";case WRONG_STATE->"wrong state";case PENDING_VERIFY->"verifying";case MOVING_TO_TARGET->"moving";default->state.name().toLowerCase().replace('_',' ');}));
        return parts.isEmpty()?"All physical tasks verified":"Layer Y="+activeY+" · "+String.join(" · ",parts);
    }
    public List<String> details(){var lines=new ArrayList<String>();for(var t:tasks.values())if(t.state!=BuildTask.State.PLACED){lines.add(Registries.ITEM.getId(t.item)+" @ "+t.pos.toShortString()+" state="+t.state+" attempts="+t.retryCount+" lastTick="+t.lastAttemptTick);lines.add(t.reason);lines.add("dependencies="+t.dependencies+" expected="+t.cell.state()+" actual="+t.lastObservedState);}return lines;}
}
