package com.zenya.utils.schematic.addon;

import java.util.*;
import java.security.SecureRandom;
import com.zenya.utils.PvpInputManager;
import net.minecraft.block.Block;
import net.minecraft.client.MinecraftClient;
import net.minecraft.block.ShapeContext;
import net.minecraft.item.Item;
import net.minecraft.item.ItemPlacementContext;
import net.minecraft.registry.Registries;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.*;
import net.minecraft.util.math.*;

/** Coordinates one locked task through movement, real inventory selection, placement and verification. */
public final class VanillaSchematicPlacer {
    private final HelperBlocks helpers;
    private java.util.function.BiConsumer<BlockPos,net.minecraft.block.BlockState> temporaryPlacement=(p,s)->{};
    public VanillaSchematicPlacer(){this(true);}
    VanillaSchematicPlacer(boolean allowHelpers){helpers=allowHelpers?new HelperBlocks():null;}
    void onTemporaryPlacement(java.util.function.BiConsumer<BlockPos,net.minecraft.block.BlockState> listener){temporaryPlacement=listener;}
    public void helperMaterial(net.minecraft.item.Item item){if(helpers!=null)helpers.material(item);}
    public net.minecraft.item.Item helperMaterial(){return helpers==null?net.minecraft.item.Items.DIRT:helpers.material();}
    public int helpersRemaining(){return helpers==null?0:helpers.remaining();}
    public enum Result { WORKING, WAITING, LAYER_DONE, NEED_MATERIALS }
    private static final String SNEAK_OWNER="frost-schematic-placement";
    private static final String USE_OWNER="frost-builder-use";
    private static final String EAT_OWNER="frost-builder-eat";
    private static final String CORRECT_OWNER="frost-builder-correct-state";
    private static final String ESCAPE_PREFIX="frost-builder-escape-";
    private final MinecraftClient mc=MinecraftClient.getInstance();
    private final PlacementResolver resolver=new PlacementResolver();
    private final BuilderMovement movement=new BuilderMovement();
    private final BuilderInventory inventory=new BuilderInventory();
    private final SmoothRotation rotation=new SmoothRotation();
    final ShulkerBoxStorage storage=new ShulkerBoxStorage();
    private final SecureRandom random=new SecureRandom();
    private BuildScheduler scheduler;
    private SchematicPlan plan;
    private SchematicPlan requestedPlan;
    private final WaterFinisher water=new WaterFinisher();
    // Pillar/bridge recovery: the walking router only steps ±1 block, so any
    // task across a gap or above reach would be blocked forever. BuilderReach
    // climbs and bridges with vanilla inputs until the task is reachable.
    private final BuilderReach reach=new BuilderReach();
    private BlockPos origin;
    private BuildTask target;
    /** Task currently owned by climb/bridge recovery (separate from a locked click target). */
    private BuildTask reachTask;
    private BlockHitResult placement;
    private Vec3d aim;
    private long lastFrame;
    private int age,settled,delay,moveFailures,resolveMisses,placeMisses;
    private boolean sneakAdjusted;
    private net.minecraft.block.BlockState before;
    private boolean sent,debug,unfocused;
    private boolean humanized=true;
    private double configuredTurnSpeed=180,configuredTurnSoftness=8;
    private PendingVerification<BlockPos,net.minecraft.block.BlockState> verification;
    // Eating between blocks, the way the reference addon does: hotbar food,
    // gaze lifted off the build, use held until the food goes down.
    private int eatSlot=-1,eatTicks,eatStartFood,eatStartCount;
    private BuildTask correction;
    private int correctionAge;
    private BlockPos escapeBrokenFloor;
    public void serverUpdate(BlockPos pos,net.minecraft.block.BlockState state) {
        if(helpers!=null)helpers.observe(pos,state);
        water.update(pos,state);
        if(scheduler!=null)scheduler.serverUpdate(pos,state);
        if(verification!=null)verification.update(pos,state);
    }
    public void configure(boolean debug,int safeDrop,boolean humanized,double turnSpeed,double turnSoftness,double reachTurnSpeed){
        this.debug=debug;this.humanized=humanized;
        this.configuredTurnSpeed=Math.clamp(turnSpeed,60,300);
        this.configuredTurnSoftness=Math.clamp(turnSoftness,2,18);
        // The automatic builder never deliberately steps down from an edge.
        // Vertical changes use an inspected route, pillar, bridge, or explicit
        // recovery action, which prevents a completed layer from becoming a
        // jump-off point even when an old profile stored Safe Drop = 1.
        movement.safeDrop=0;
        reach.configure(humanized,reachTurnSpeed);
        if(scheduler!=null)scheduler.debug(debug);
    }
    /** True while a GUI is open or the window lost focus; placement keeps running regardless. */
    public void setUnfocused(boolean value){this.unfocused=value;}
    public void begin(SchematicPlan plan,BlockPos origin){reset();requestedPlan=plan;this.plan=plan.dryStructure();this.origin=origin;if(helpers!=null)helpers.begin(plan,origin);water.begin(plan,origin);scheduler=new BuildScheduler(this.plan,origin);scheduler.debug(debug);scheduler.tick(true);}
    public int verifiedPositions(){return scheduler==null?-1:scheduler.completedPositions();}
    public int activeLayer(){return scheduler==null?0:scheduler.layer();}
    public String summary(){return helpers!=null&&(helpers.active()||scheduler!=null&&scheduler.complete()&&water.complete())?helpers.summary():scheduler==null?"Waiting for build startup":water.active()||scheduler.complete()?water.summary():scheduler.summary();}
    public List<String> details(){if(scheduler==null)return List.of();var lines=new ArrayList<>(scheduler.details());lines.add(water.summary());return lines;}
    public String activity(){return target==null?summary():target.state.name().toLowerCase().replace('_',' ')+" · "+Registries.ITEM.getId(target.item);}
    /** True while movement, scaffolding, correction or placement is making physical progress. */
    public boolean activelyRecovering(){
        return reach.active()||movement.active()||correction!=null||target!=null||sent
                ||helpers!=null&&helpers.active()||water.active()||storage.active();
    }
    /** One-line status for the heartbeat: recovery mode, task states, and the current aim. */
    public String diagnostic(){
        String reachState=reach.active()?"["+(reach.mode()==BuilderReach.Mode.CLIMB?"pillaring":"bridging")+" "+reach.blocksPlaced()+" blocks] ":"";
        var counts=new LinkedHashMap<String,Integer>();
        int activeY=scheduler==null?Integer.MIN_VALUE:scheduler.layer();
        if(scheduler!=null)for(var task:scheduler.tasks()){
            if(task.pos.getY()!=activeY)continue;
            String key=task.state.name().toLowerCase().replace('_',' ');
            counts.merge(key,1,Integer::sum);
        }
        var parts=new ArrayList<String>();counts.forEach((k,v)->parts.add(k+"="+v));
        return reachState+String.join(" ",parts)+" | "+summary();
    }
    public String traceDetail(){
        String task=target==null?"target=none":"target="+target.pos+" item="+Registries.ITEM.getId(target.item)+" state="+target.state+" age="+age
                +" expected={"+target.cell.state()+"} actual={"+(mc.world==null?"no-world":mc.world.getBlockState(target.pos))+"}";
        String layer=scheduler==null?"layer=none":"layer="+scheduler.layer()+" completed="+scheduler.completedPositions();
        String player=mc.player==null?"player=none":String.format(Locale.ROOT,
                "player={x=%.3f y=%.3f z=%.3f ground=%s flying=%s}",
                mc.player.getX(),mc.player.getY(),mc.player.getZ(),mc.player.isOnGround(),mc.player.getAbilities().flying);
        return layer+" "+task+" movement="+movement.active()+" helpers="+(helpers!=null&&helpers.active())+" sent="+sent+" "+reach.detail()
                +" "+player+" "+inventory.detail()+(helpers!=null&&helpers.active()?" "+helpers.traceDetail():"");
    }
    public void tickRender() {
        if(reach.active())return; // reach aims itself while climbing/bridging
        if(storage.active()){storage.tickRender();return;}
        if(helpers!=null&&helpers.active()){helpers.render();return;}
        if(water.active()){water.render();return;}
        double error=0;
        if(mc.player!=null && aim!=null) {
            var look=PlacementLook.at(mc.player.getEyePos(),aim);
            if(look!=null) error=Math.hypot(MathHelper.wrapDegrees(look.yaw()-mc.player.getYaw()),look.pitch()-mc.player.getPitch());
        }
        // Turn promptly toward distant faces, then settle gently for the native hit test.
        double speed=humanized?Math.min(configuredTurnSpeed,Math.clamp(65+error*1.4,65,configuredTurnSpeed)):configuredTurnSpeed;
        double softness=humanized?Math.clamp(configuredTurnSoftness+error*.025,configuredTurnSoftness,16):2;
        tickRender(speed,softness);
    }
    public void tickRender(double maxSpeed,double softness){
        long now=System.nanoTime();double dt=lastFrame==0?0:(now-lastFrame)/1.0e9;lastFrame=now;
        if(mc.player==null||aim==null||delay>0||sent||inventory.pending())return;
        var look=PlacementLook.at(mc.player.getEyePos(),aim);if(look==null)return;
        var result=rotation.step(mc.player.getYaw(),mc.player.getPitch(),look.yaw(),look.pitch(),dt,maxSpeed,softness);
        mc.player.setYaw((float)result[0]);mc.player.setPitch((float)result[1]);
    }
    public Result tick(SchematicPlan requested,BlockPos origin,int layer,double variation,double pauseChance){
        if(scheduler==null||requestedPlan!=requested||!origin.equals(this.origin))begin(requested,origin);
        var plan=this.plan;
        // Reach recovery first: while a climb/bridge is active it owns the
        // camera and the inputs, so nothing else may tick or rotate.
        if(reach.active()){
            boolean buildingFooting=reach.planBridge()&&reachTask!=null;
            Item recoveryMaterial=buildingFooting?reachTask.item:helperMaterial();
            var outcome=reach.tick(buildingFooting,new net.minecraft.item.ItemStack(recoveryMaterial));
            if(helpers!=null)reach.takeVerifiedHelpers().forEach(helpers::recordTemporary);
            if(outcome==BuilderReach.Outcome.WORKING)return Result.WORKING;
            // Walking, centring and looking never require an inventory swap.
            // Prepare the helper only when recovery has reached a real click
            // and explicitly asks for material. Preflighting here could keep a
            // bridge at phase zero forever while an obsolete slot transfer was
            // pending, which is exactly the visible "stands around" failure.
            if(outcome==BuilderReach.Outcome.NEED_MATERIALS){
                var prepared=inventory.prepare(recoveryMaterial,scheduler==null?Map.of():scheduler.readyItems());
                if(prepared==BuilderInventory.Result.READY)inventory.select(recoveryMaterial);
                return prepared==BuilderInventory.Result.MISSING||prepared==BuilderInventory.Result.TRANSFER_FAILED
                        ?Result.NEED_MATERIALS:Result.WORKING;
            }
            if(outcome==BuilderReach.Outcome.DONE&&buildingFooting&&plan.verified(reachTask.cell,origin))
                scheduler.confirmed(reachTask);
            reach.stop();reachTask=null;
            // A completed bridge changed the world and should be reconsidered
            // immediately. A failed bridge must keep its normal cooldown;
            // force-waking it here starves every other ready cell forever.
            if(outcome==BuilderReach.Outcome.DONE)scheduler.tick(true);
            return Result.WORKING;
        }
        if(correction!=null)return correctWrongState();
        if(helpers!=null){
            helpers.tickClock();
            var reset=helpers.resetStuckAttempt();
            if(reset!=null){
                if(target==reset)clearTarget();
                scheduler.attempted(reset);
                scheduler.state(reset,BuildTask.State.READY,"18-second anti-stuck reset: use a different helper layout, route, side and placement angle");
            }
            if(!sent&&target==null)helpers.afterPlacement();
            if(helpers.building()){
                helpers.tick();
                if(!helpers.building()){
                    // The observer slot returns to air after the temporary lower
                    // block is removed. Even when that matches the old snapshot,
                    // its new overhead support must trigger a fresh placement search.
                    for(var task:scheduler.tasks())if(task.blocked())
                        scheduler.state(task,BuildTask.State.READY,"Helper sequence changed access; recheck native placement");
                    scheduler.tick(true);
                }
                return Result.WORKING;
            }
        }
        scheduler.tick(false);
        if(sent)return verify(pauseChance);
        if(target==null&&scheduler.complete()){
            // Fluid placement is a finishing pass. Starting a source from a
            // higher schematic layer while dry structure remains preempts the
            // active layer forever and makes the builder appear idle.
            var filled=helpers!=null&&helpers.hasFocusedTask()?Result.WAITING:water.tick();
            if(filled==Result.WORKING)return filled;
            return filled==Result.LAYER_DONE?(helpers==null?Result.LAYER_DONE:helpers.cleanup()):Result.WAITING;
        }
        if(delay>0){delay--;movement.release();return Result.WORKING;}
        if(target==null&&feed())return Result.WORKING;
        if(target==null)return choose(variation);
        if(movement.active()){
            scheduler.state(target,BuildTask.State.MOVING_TO_TARGET,"Walking to validated placement position");
            var result=movement.tick();aim=movement.aim();
            if(result==BuilderMovement.Result.BLOCKED){
                target.watchedPath.addAll(movement.exclusions());
                scheduler.attempted(target);
                if(++moveFailures<=2){var attempted=new HashSet<BlockPos>();var alternative=movement.find(plan,origin,target,
                        eye->resolver.resolve(plan,origin,target.cell,eye,target.pos,target.retryCount,variation),attempted);
                    target.watchedPath.addAll(attempted);if(alternative!=null){movement.start(alternative);return Result.WORKING;}}
                return block(BuildTask.State.OUT_OF_REACH,BuildTask.Failure.PATH_BLOCKED,"Walking route changed or stalled; waiting for route/position changes");
            }
            if(result==BuilderMovement.Result.MOVING)return Result.WORKING;
            movement.release();aim=null;rotation.reset();age=settled=0;
            placement=resolver.resolve(plan,origin,target.cell,mc.player.getEyePos(),target.pos,target.retryCount,0);
            if(placement==null){
                // The eye/pose shifted between planning and arrival; retry the
                // resolve over a short window instead of declaring out of reach.
                if(++resolveMisses<12)return Result.WORKING;
                return block(BuildTask.State.OUT_OF_REACH,BuildTask.Failure.NO_VALID_POSITION,"Placement face changed after arriving; re-searching a standing position");
            }
            resolveMisses=0;
            scheduler.state(target,BuildTask.State.READY,"In position; preparing real inventory item");
        }
        movement.release();
        if(!mc.player.isOnGround())return Result.WORKING;
        if(plan.verified(target.cell,origin)){scheduler.confirmed(target);clearTarget();return Result.WORKING;}
        if(++age>200)return block(BuildTask.State.OUT_OF_REACH,BuildTask.Failure.AIM_UNAVAILABLE,"Aim/attachment could not settle; expected="+target.cell.state());
        if(!inventory.pending()){
            // Re-resolve before moving any item. Supports and player position may have changed.
            var hit=resolver.resolve(plan,origin,target.cell,mc.player.getEyePos(),target.pos,target.retryCount,0);
            if(hit==null){
                // One failed resolve is usually a transient eye/support change;
                // wait out a short retry window before giving up the position.
                if(++resolveMisses<12)return Result.WORKING;
                return block(BuildTask.State.OUT_OF_REACH,BuildTask.Failure.AIM_UNAVAILABLE,"Placement plan changed before inventory selection; re-searching");
            }
            resolveMisses=0;placement=hit;
        }
        boolean adjusting=BlockStateAdjustment.canAdjust(target.cell.state(),mc.world.getBlockState(target.pos));
        var equipped=adjusting?BuilderInventory.Result.READY:inventory.prepare(target.item,scheduler.readyItems());
        if(equipped==BuilderInventory.Result.WAITING){aim=null;age=0;scheduler.state(target,BuildTask.State.PENDING_PLACE,"Waiting for real hotbar slot synchronization");return Result.WORKING;}
        if(equipped!=BuilderInventory.Result.READY||!adjusting&&!inventory.select(target.item))
            return block(BuildTask.State.WAITING_ITEM,equipped==BuilderInventory.Result.MISSING?BuildTask.Failure.MISSING_ITEM:BuildTask.Failure.INVENTORY_SYNC,
                "Cannot equip "+Registries.ITEM.getId(target.item)+" available="+MaterialRequirementService.snapshot().count(target.item)+"; no placement attempted");
        aim=placement.getPos();scheduler.state(target,BuildTask.State.PLACEMENT_ROTATING,"Aiming at validated native placement face");
        HitResult ray=mc.player.raycast(mc.player.getBlockInteractionRange(),1.0f,false);
        if(!(ray instanceof BlockHitResult actual)||actual.getType()!=HitResult.Type.BLOCK
            ||!actual.getBlockPos().equals(placement.getBlockPos())||actual.getSide()!=placement.getSide()
            ||!vanillaCrosshairMatches(placement)){
            settled=0;
            // Keep any decided crouch held so the eye height does not oscillate
            // (releasing here was the crouch-spam loop), and rotate to another
            // validated face when the crosshair will not settle on this one.
            if(++placeMisses>12){
                placeMisses=0;target.retryCount++;
                var alternative=resolver.resolve(plan,origin,target.cell,mc.player.getEyePos(),target.pos,target.retryCount,0);
                if(alternative!=null){placement=alternative;aim=placement.getPos();sneakAdjusted=false;PvpInputManager.release(SNEAK_OWNER);}
            }
            return Result.WORKING;
        }
        placeMisses=0;
        boolean sneak=!adjusting&&resolver.sneaks(placement);
        if(sneak){
            PvpInputManager.holdKey(SNEAK_OWNER,mc.options.sneakKey);
            if(!sneakAdjusted){
                // Aim points come from the standing eye, but a crouching player
                // sees from lower down; re-resolve once from the crouched eye so
                // the crosshair keeps matching the validated face while sneaking.
                sneakAdjusted=true;
                var drop=mc.player.getEyeHeight(net.minecraft.entity.EntityPose.CROUCHING)-mc.player.getEyeHeight(mc.player.getPose());
                var fromCrouch=resolver.resolve(plan,origin,target.cell,mc.player.getEyePos().add(0,drop,0),target.pos,target.retryCount,0);
                if(fromCrouch!=null){placement=fromCrouch;aim=placement.getPos();}
            }
            if(!mc.player.isSneaking())return Result.WORKING;
        }
        else PvpInputManager.release(SNEAK_OWNER);
        if(!adjusting&&(!mc.player.getMainHandStack().isOf(target.item)||mc.player.getMainHandStack().isEmpty()))return block(BuildTask.State.WAITING_ITEM,BuildTask.Failure.MISSING_ITEM,"Selected inventory item changed before interaction");
        if(!adjusting) {
        var context=new ItemPlacementContext(mc.player,Hand.MAIN_HAND,mc.player.getMainHandStack(),actual);
        var expected=resolver.nativePlacement(context);
        if(!context.getBlockPos().equals(target.pos)||!plan.predictionMatches(target.cell,origin,expected)
            ||!target.cell.state().canPlaceAt(mc.world,target.pos)||!mc.world.canPlace(target.cell.state(),target.pos,ShapeContext.of(mc.player))){
            settled=0;
            // Native prediction rejected this face; rotate through the other
            // validated faces instead of spinning on one impossible angle.
            if(++placeMisses>12){
                placeMisses=0;target.retryCount++;
                var alternative=resolver.resolve(plan,origin,target.cell,mc.player.getEyePos(),target.pos,target.retryCount,0);
                if(alternative!=null){placement=alternative;aim=placement.getPos();sneakAdjusted=false;PvpInputManager.release(SNEAK_OWNER);}
            }
            return Result.WORKING;
        }
        }
        // The ray, live crosshair, native placement state, collision and item
        // have all been independently validated above. One settled tick is
        // sufficient; three throttled every ordinary block for no extra safety.
        if(++settled<1)return Result.WORKING;
        scheduler.attempted(target);scheduler.state(target,BuildTask.State.PENDING_PLACE,"Native interaction");
        before=mc.world.getBlockState(target.pos);
        verification=new PendingVerification<>(plan.expectedStates(target.cell,origin).keySet());
        PvpInputManager.tapMouse(USE_OWNER,PvpInputManager.MouseButton.USE);
        if(before.isAir())temporaryPlacement.accept(target.pos,target.cell.state());
        sent=true;aim=null;movement.release();
        scheduler.state(target,BuildTask.State.PENDING_VERIFY,"Waiting for server block-state confirmation");
        return Result.WORKING;
    }
    private Result verify(double pauseChance){
        movement.release();PvpInputManager.release(SNEAK_OWNER);
        if(!mc.world.isChunkLoaded(target.pos))return block(BuildTask.State.WAITING_DEPENDENCY,BuildTask.Failure.UNLOADED,"Target unloaded during confirmation; resume after a fresh chunk snapshot");
        var actual=mc.world.getBlockState(target.pos);
        boolean changed=!actual.equals(before);
        boolean matched=plan.verified(target.cell,origin);
        boolean partial=(!plan.isLinked(target.cell)&&(plan.intermediate(target.cell,actual)||plan.matchesDuringBuild(target.cell,origin,actual)))
                ||BlockStateAdjustment.canAdjust(target.cell.state(),actual);
        var updates=verification.updates();
        var expected=plan.expectedStates(target.cell,origin);
        boolean serverMatches=expected.entrySet().stream().allMatch(e->SchematicPlan.placementEquivalent(e.getValue(),updates.get(e.getKey())));
        var primary=updates.get(target.pos);
        boolean serverPartial=primary!=null&&(plan.intermediate(target.cell,primary)||plan.matchesDuringBuild(target.cell,origin,primary)||BlockStateAdjustment.canAdjust(target.cell.state(),primary));
        boolean serverCompatible=updates.entrySet().stream().allMatch(e->SchematicPlan.placementEquivalent(expected.get(e.getKey()),e.getValue()));
        var result=verification.tick(matched,changed,partial,serverMatches,serverPartial,serverCompatible);
        if(result==PendingVerification.Result.WAIT)return Result.WORKING;
        if(result==PendingVerification.Result.VERIFIED||result==PendingVerification.Result.PARTIAL) {
            if(result==PendingVerification.Result.VERIFIED)scheduler.confirmed(target);
            else scheduler.state(target,BuildTask.State.READY,"Partial placement verified; finish quantity or linked partner");
            // The server update is the placement acknowledgement.  Continue
            // immediately on the next client tick instead of inserting an
            // artificial human pause after every verified block.
            clearTarget();delay=0;return Result.WORKING;
        }
        if(helpers!=null&&helpers.recoverWrongObserver(target,actual))
            return block(BuildTask.State.WRONG_STATE,BuildTask.Failure.STATE_MISMATCH,
                "Observer facing mismatch; removing the attempted observer and replanning helpers/position");
        scheduler.rejectedUpdates(target,updates);
        if(debug)org.slf4j.LoggerFactory.getLogger("Auto Builder Verify").info("{} pos={} expected={} actual={} result={}",Registries.ITEM.getId(target.item),target.pos,target.cell.state(),actual,actual.isAir()?"NOT_PLACED":"WRONG_STATE");
        return block(actual.isAir()?BuildTask.State.WAITING_DEPENDENCY:BuildTask.State.WRONG_STATE,BuildTask.Failure.STATE_MISMATCH,
            "Server deadline: expected="+target.cell.state()+" actual="+actual+". Waiting for this task's dependencies or state to change");
    }
    private Result choose(double variation){
        if(scheduler.complete())return Result.LAYER_DONE;
        // Correct schematic flooring is permanent structure and is now part
        // of BuilderMovement's verified walking graph. Never mine it merely to
        // manufacture a dirt access lane.
        int checked=0;
        {
            // Wrong directional machinery cannot become correct by waiting.
            // Remove the rejected state, then let native prediction choose a
            // different standing position, support side and angle.
            final int activeY=scheduler.layer();
            for(var wrong:scheduler.tasks().stream()
                    .filter(task->task.state==BuildTask.State.WRONG_STATE&&task.pos.getY()==activeY)
                    .sorted(Comparator.comparingDouble(task->task.pos.getSquaredDistance(mc.player.getBlockPos()))).toList()){
                var actual=mc.world.getBlockState(wrong.pos);
                if(helpers!=null&&helpers.recoverWrongObserver(wrong,actual))return Result.WORKING;
                if(!actual.isAir()&&!actual.isReplaceable()){
                    correction=wrong;correctionAge=0;escapeBrokenFloor=null;movement.stop();aim=null;
                    scheduler.state(wrong,BuildTask.State.NEEDS_POSITIONING,
                            "Removing wrong block state before a different verified placement angle");
                    return Result.WORKING;
                }
                scheduler.state(wrong,BuildTask.State.READY,"Wrong state disappeared; retry native placement");
                return Result.WORKING;
            }
            var focused=helpers==null?null:helpers.focusedTask();
            if(focused!=null){
                if(plan.verified(focused.cell,origin)){scheduler.confirmed(focused);helpers.afterPlacement();return Result.WORKING;}
                if(focused.state==BuildTask.State.WAITING_ITEM){
                    // Missing the focused observer's item must NOT stall the
                    // whole layer: fall through and place every other ready
                    // task first (build with what we have), while the module's
                    // restock watchdog buys the missing item in parallel.
                    focused=null;
                }
                else if(focused.blocked()){
                    if(focused.state==BuildTask.State.WAITING_DEPENDENCY&&SchematicPlan.openForPlacement(mc.world.getBlockState(focused.pos))){
                        scheduler.state(focused,BuildTask.State.READY,"Focused Observer placement was not accepted; retry another face/position");
                        return Result.WORKING;
                    }
                    // A focused helper strategy may be cooling down or may no
                    // longer have a safe route from the player's new position.
                    // Do not let that one task starve every other ready block.
                    // Start its helper immediately when possible; otherwise
                    // continue through the ordinary candidate set this tick.
                    if(helpers.plan(focused))return Result.WORKING;
                    focused=null;
                }
            }
            var ordered=new LinkedHashSet<BuildTask>();
            ordered.addAll(scheduler.ready(true));
            ordered.addAll(scheduler.ready(false));
            scheduler.tasks().stream().filter(task->task.state==BuildTask.State.READY&&task.pos.getY()==activeY)
                .sorted(Comparator.comparingInt((BuildTask task)->task.pos.getY())
                    .thenComparingInt(task->plan.priority(task.cell))
                    .thenComparingDouble(task->task.pos.getSquaredDistance(mc.player.getBlockPos())))
                .forEach(ordered::add);
            var candidates=ordered.stream().filter(task->{
                if(!water.needsAccessBelow(task.pos))return true;
                var required=water.accessPrerequisites(task.pos);task.dependencies.addAll(required);task.prerequisites.addAll(required);
                scheduler.block(task,BuildTask.State.WAITING_DEPENDENCY,BuildTask.Failure.MISSING_SUPPORT,"Keep water access open: fill the position below before sealing its ceiling");return false;
            }).toList();
            if(focused!=null&&focused.state==BuildTask.State.READY)candidates=List.of(focused);
            else if(helpers!=null){
                var upward=candidates.stream().filter(task->HelperBlocks.upwardObserver(task.cell.state())).findFirst();
                if(upward.isPresent()){helpers.lockObserver(upward.get());candidates=List.of(upward.get());}
            }
            // Finish a double chest the moment its first half exists: place the
            // joining half next so the pair merges instead of waiting a cooldown.
            candidates=candidates.stream().sorted(Comparator.comparingInt((BuildTask t)->completesChestPair(t)?0:1)).toList();
            // First inspect all direct faces before committing to a walking route.
            for(var task:candidates){
                if(new Box(task.pos).intersects(mc.player.getBoundingBox()))continue;
                var hit=resolver.resolve(plan,origin,task.cell,mc.player.getEyePos(),task.pos,task.retryCount,variation);
                if(hit!=null){lock(task,hit);return Result.WORKING;}
            }
            // When standing on a completed full block, extend an adjacent
            // first/current-layer run with its actual schematic material. This
            // candidate outranks distant path recovery so arbitrary schematics
            // grow from their verified frontier instead of overfitting a fixed
            // helper plate used by one training build.
            var frontier=candidates.stream().filter(this::canPlanBridge).findFirst();
            if(frontier.isPresent()){
                scheduler.state(frontier.get(),BuildTask.State.NEEDS_POSITIONING,
                        "Extending connected schematic footing with the real plan block");
                return startPlanBridge(frontier.get())?Result.WORKING:Result.WAITING;
            }
            for(var task:candidates){
                if(checked++>=4)return Result.WORKING; // bounded path searches per client tick
                var inspected=new HashSet<BlockPos>();
                var position=movement.find(plan,origin,task,
                    eye->resolver.resolve(plan,origin,task.cell,eye,task.pos,task.retryCount,variation),inspected);
                task.watchedPath.addAll(inspected);
                if(position!=null){lock(task,position.hit());movement.start(position);aim=movement.aim();scheduler.state(task,BuildTask.State.MOVING_TO_TARGET,"Native state achievable at "+position.standingPosition());return Result.WORKING;}
                scheduler.attempted(task);
                scheduler.block(task,BuildTask.State.OUT_OF_REACH,BuildTask.Failure.NO_VALID_POSITION,"No reachable safe placement position within local search; target="+task.pos.toShortString()+" expected="+task.cell.state());
                // A verified temporary staircase/click face is safer and more
                // deterministic than blind bridging. Only bridge or climb when
                // the helper planner genuinely cannot produce a route.
                // Establish one deterministic route to the active layer before
                // constructing local click-face helpers.  Planning helpers while
                // the player was still far away produced disconnected columns
                // that looked like random placement and never advanced the build.
                if(needsApproach(task)&&reachToward(task))return Result.WORKING;
                if(helpers!=null&&helpers.plan(task))return Result.WORKING;
                if(reachToward(task))return Result.WORKING;
            }
        }
        if(helpers!=null){
            int activeY=scheduler.layer();
            for(var task:scheduler.tasks().stream()
                    .filter(t->t.pos.getY()==activeY)
                    .sorted(Comparator.comparingDouble(t->t.pos.getSquaredDistance(mc.player.getBlockPos()))).toList())
                if(task.blocked()&&task.state!=BuildTask.State.WAITING_ITEM){
                    if(needsApproach(task)&&reachToward(task))return Result.WORKING;
                    if(helpers.plan(task))return Result.WORKING;
                    // A nearby target can still require a different height or
                    // a clean viewing lane. Distance alone is not proof that
                    // recovery is unnecessary; keep constructing a verified
                    // route instead of waking the same blocked set forever.
                    if(reachToward(task))return Result.WORKING;
                }
        }
        movement.release();return Result.WAITING;
    }

    /** True until the player has reached the local work area for this cell. */
    private boolean needsApproach(BuildTask task){
        var feet=mc.player.getBlockPos();
        int dx=Math.abs(task.pos.getX()-feet.getX());
        int dz=Math.abs(task.pos.getZ()-feet.getZ());
        int dy=task.pos.getY()-feet.getY();
        double reach=mc.player.getBlockInteractionRange()-.35;
        return dy>2||dx+dz>5||mc.player.getEyePos().squaredDistanceTo(Vec3d.ofCenter(task.pos))>reach*reach;
    }

    /** Sustained vanilla breaking with path/bridge recovery; never leaves a wrong-facing block parked. */
    private Result correctWrongState(){
        if(correction==null)return Result.WORKING;
        var actual=mc.world.getBlockState(correction.pos);
        if(actual.isAir()||actual.isReplaceable()){
            PvpInputManager.release(CORRECT_OWNER);movement.stop();aim=null;
            // Do not replace an escape opening while the player's body is
            // still hovering in it. Wait for the vanilla fall to finish on the
            // helper block one level below, then requeue the removed cell.
            if(escapeBrokenFloor!=null&&escapeBrokenFloor.equals(correction.pos)
                    &&mc.player.getY()>escapeBrokenFloor.getY()+.15){
                driveIntoEscapeOpening(escapeBrokenFloor);
                return Result.WORKING;
            }
            releaseEscapeMovement();
            scheduler.state(correction,BuildTask.State.READY,
                    "Incorrect state removed; trying another support, position and placement angle");
            scheduler.attempted(correction);correction=null;correctionAge=0;escapeBrokenFloor=null;
            return Result.WORKING;
        }
        if(movement.active()){
            var result=movement.tick();aim=movement.aim();
            if(result==BuilderMovement.Result.MOVING)return Result.WORKING;
            movement.stop();aim=null;
        }
        var hit=breakHit(correction.pos,mc.player.getEyePos());
        if(hit==null){
            var inspected=new HashSet<BlockPos>();
            var route=movement.find(plan,origin,correction,
                    eye->breakHit(correction.pos,eye),inspected);
            correction.watchedPath.addAll(inspected);
            if(route!=null){movement.start(route);aim=movement.aim();return Result.WORKING;}
            reachToward(correction);
            return Result.WORKING;
        }
        Item bestTool=inventory.bestTool(actual);
        if(bestTool!=null){
            var equipped=inventory.prepare(bestTool,scheduler.readyItems());
            if(equipped==BuilderInventory.Result.WAITING)return Result.WORKING;
            if(equipped==BuilderInventory.Result.READY)inventory.select(bestTool);
        }
        aim=hit.getPos();
        var ray=mc.player.raycast(mc.player.getBlockInteractionRange(),1f,false);
        if(ray instanceof BlockHitResult looked&&looked.getType()==HitResult.Type.BLOCK
                &&looked.getBlockPos().equals(correction.pos))
            PvpInputManager.holdMouse(CORRECT_OWNER,PvpInputManager.MouseButton.ATTACK);
        else PvpInputManager.release(CORRECT_OWNER);
        if(++correctionAge>240){
            correctionAge=0;PvpInputManager.release(CORRECT_OWNER);movement.stop();
            scheduler.attempted(correction);
            scheduler.state(correction,BuildTask.State.NEEDS_POSITIONING,
                    "Wrong-state removal timed out; recalculating another route and viewpoint");
        }
        return Result.WORKING;
    }

    /**
     * A player standing near a block edge can remain supported by the adjacent
     * floor after the cell under their feet was mined. Move gently toward the
     * centre of the verified opening with ordinary movement keys until vanilla
     * gravity drops them onto the helper lane below. This avoids both hovering
     * forever and any teleport/packet-position shortcut.
     */
    private void driveIntoEscapeOpening(BlockPos opening){
        if(mc.player==null)return;
        if(mc.player.isCreative()&&mc.player.getAbilities().flying){
            mc.player.getAbilities().flying=false;
            mc.player.sendAbilitiesUpdate();
        }
        Vec3d destination=Vec3d.ofBottomCenter(opening).add(0,.02,0);
        Vec3d delta=destination.subtract(mc.player.getEntityPos());
        double yaw=Math.toDegrees(Math.atan2(-delta.x,delta.z));
        double relative=SmoothRotation.wrap(yaw-mc.player.getYaw());
        driveEscape("forward",mc.options.forwardKey,Math.abs(relative)<45);
        driveEscape("back",mc.options.backKey,Math.abs(relative)>135);
        driveEscape("left",mc.options.leftKey,relative<=-45&&relative>=-135);
        driveEscape("right",mc.options.rightKey,relative>=45&&relative<=135);
        driveEscape("jump",mc.options.jumpKey,false);
        driveEscape("sneak",mc.options.sneakKey,false);
    }

    private void driveEscape(String name,net.minecraft.client.option.KeyBinding key,boolean down){
        if(down)PvpInputManager.holdKey(ESCAPE_PREFIX+name,key);
        else PvpInputManager.release(ESCAPE_PREFIX+name);
    }

    private void releaseEscapeMovement(){
        for(String key:new String[]{"forward","back","left","right","jump","sneak"})
            PvpInputManager.release(ESCAPE_PREFIX+key);
    }
    /** Vanilla consumes this cached hit on the following normal use-key event. */
    private boolean vanillaCrosshairMatches(BlockHitResult expected){
        return mc.crosshairTarget instanceof BlockHitResult live
                &&live.getType()==HitResult.Type.BLOCK
                &&live.getBlockPos().equals(expected.getBlockPos())
                &&live.getSide()==expected.getSide();
    }

    private BlockHitResult breakHit(BlockPos pos,Vec3d eye){
        if(eye.distanceTo(Vec3d.ofCenter(pos))>mc.player.getBlockInteractionRange()-.15)return null;
        var shape=mc.world.getBlockState(pos).getOutlineShape(mc.world,pos);
        if(shape.isEmpty())return null;
        var point=shape.getBoundingBox().offset(pos).getCenter();
        var hit=mc.world.raycast(new net.minecraft.world.RaycastContext(eye,point,
                net.minecraft.world.RaycastContext.ShapeType.OUTLINE,
                net.minecraft.world.RaycastContext.FluidHandling.NONE,mc.player));
        return hit instanceof BlockHitResult block&&block.getType()==HitResult.Type.BLOCK
                &&block.getBlockPos().equals(pos)?block:null;
    }
    /** Starts pillar/bridge recovery toward an unreachable task. */
    private boolean reachToward(BuildTask task){
        var player=mc.player;
        if(reach.active()){reach.updateTarget(task.pos);reachTask=task;return true;}
        if(canPlanBridge(task))return startPlanBridge(task);
        // Navigation recovery owns all movement. Clear leases left by walking,
        // helper, water and correction states before the first reach tick.
        movement.stop();
        // A hotbar transfer started for the placement task can still be
        // pending when that task discovers it needs bridge/climb recovery.
        // BuilderInventory deliberately refuses to prepare a different item
        // while a transfer is pending, so leaving it alive here deadlocks the
        // recovery before its first tick. Cancel the obsolete transfer; reach
        // will immediately prepare its real helper stack through the same
        // vanilla/creative inventory path.
        inventory.cancel();
        PvpInputManager.releasePrefix("frost-builder-");
        if(task.pos.getY()-player.getBlockY()>1){
            reach.startClimb();
            reach.updateTarget(task.pos);
            reachTask=task;
            return true;
        }
        // When the player already stands on the structure's Y plane, a dirt
        // bridge at target.down() would require an impossible one-block drop.
        // Build a temporary approach lane on the current plane beside the
        // target instead. Reserved schematic cells are excluded from the lane,
        // so this works for arbitrary footprints without overwriting them.
        BlockPos standing=player.getBlockPos().down();
        BlockPos approach=standing.getY()==task.pos.getY()?approachCell(task):null;
        if(approach!=null){
            reach.startBridgeToward(approach.up());
            reach.avoidBridgePositions(pos->plan.plannedAt(pos,origin));
            reachTask=task;
            return true;
        }
        // Horizontal gap or unreachable standing spot: bridge toward it.
        reach.startBridgeToward(task.pos);
        reach.avoidBridgePositions(pos->plan.plannedAt(pos,origin));
        reachTask=task;
        return true;
    }

    private BlockPos approachCell(BuildTask task){
        BlockPos standing=mc.player.getBlockPos().down();
        BlockPos best=null;double score=Double.MAX_VALUE;
        for(Direction direction:Direction.Type.HORIZONTAL){
            BlockPos cell=task.pos.offset(direction);
            if(plan.plannedAt(cell,origin)||!mc.world.getBlockState(cell).isReplaceable())continue;
            if(!mc.world.getBlockState(cell.up()).getCollisionShape(mc.world,cell.up()).isEmpty()
                    ||!mc.world.getBlockState(cell.up(2)).getCollisionShape(mc.world,cell.up(2)).isEmpty())continue;
            double candidate=cell.getSquaredDistance(standing);
            if(candidate<score){best=cell.toImmutable();score=candidate;}
        }
        return best;
    }

    private boolean startPlanBridge(BuildTask task){
        if(!canPlanBridge(task))return false;
        movement.stop();inventory.cancel();PvpInputManager.releasePrefix("frost-builder-");
        reachTask=task;reach.startPlanBridgeToward(task.pos);return true;
    }

    /** Safe build-as-you-bridge applies only to a cardinal cell beside the
     * verified schematic block currently underfoot. Complex/redstone/gravity
     * cells still use the normal native placement and helper planners. */
    private boolean canPlanBridge(BuildTask task){
        if(task==null||mc.player==null||mc.world==null||scheduler==null||plan==null)return false;
        if(task.pos.getY()!=scheduler.layer()||!HelperBlocks.usableMaterial(task.item))return false;
        // Directional/full-state blocks (logs, pistons, glazed terracotta,
        // etc.) must still go through native prediction. Direct bridging is
        // deliberately limited to property-free cubes such as end stone,
        // stone, planks and concrete, whose state cannot change with click side.
        if(!task.cell.state().getEntries().isEmpty())return false;
        if(!mc.world.getBlockState(task.pos).isReplaceable())return false;
        if(!mc.world.getBlockState(task.pos.down()).getCollisionShape(mc.world,task.pos.down()).isEmpty())return false;
        BlockPos underfoot=mc.player.getBlockPos().down();
        return BuilderReach.adjacentCardinal(underfoot,task.pos)&&plan.verifiedAt(underfoot,origin);
    }
    /** True when placing this task joins an already-placed single chest into a double. */
    private boolean completesChestPair(BuildTask task){
        var desired=task.cell.state();
        if(!ChestJoinRules.isDouble(desired))return false;
        var partner=task.pos.offset(ChestJoinRules.partnerDirection(desired.get(net.minecraft.block.ChestBlock.FACING),desired.get(net.minecraft.block.ChestBlock.CHEST_TYPE)));
        return ChestJoinRules.isPendingHalf(desired,mc.world.getBlockState(partner));
    }
    private void lock(BuildTask task,BlockHitResult hit){target=task;placement=hit;aim=hit.getPos();age=settled=moveFailures=resolveMisses=placeMisses=0;sneakAdjusted=false;PvpInputManager.release(SNEAK_OWNER);movement.clearExclusions();scheduler.state(task,BuildTask.State.PENDING_PLACE,"Placement plan locked");}
    private Result block(BuildTask.State state,BuildTask.Failure failure,String reason){
        if(helpers!=null)helpers.placementFailed(target);
        scheduler.block(target,state,failure,reason);clearTarget();return Result.WORKING;
    }
    /** True when the builder can feed itself right now (mid-meal or food on the hotbar). */
    public boolean canEat(){return eatSlot>=0||foodSlot()>=0;}
    /**
     * Eats when getting hungry, from the hotbar, between blocks. Looks up off
     * the build first so the click cannot open or flip anything, holds use
     * until the food goes down, then carries on. One-shot per call: returns
     * false again once the meal is over.
     */
    private boolean feed(){
        var player=mc.player;
        if(eatSlot<0){
            if(player.getHungerManager().getFoodLevel()>14)return false;
            int slot=foodSlot();
            if(slot<0)return false;
            eatSlot=slot;eatTicks=0;
            eatStartFood=player.getHungerManager().getFoodLevel();
            eatStartCount=player.getInventory().getStack(slot).getCount();
            var view=player.getRotationVec(1.0f);
            var flat=new Vec3d(view.x,0,view.z);
            flat=flat.lengthSquared()<1.0e-4?new Vec3d(0,0,1):flat.normalize();
            aim=player.getEyePos().add(flat.x*4.0,2.4,flat.z*4.0);
        }
        movement.release();PvpInputManager.release(SNEAK_OWNER);
        var held=player.getInventory().getStack(eatSlot);
        boolean done=player.getHungerManager().getFoodLevel()>eatStartFood
            ||held.getCount()<eatStartCount||!isFood(held);
        if(done||++eatTicks>90){
            PvpInputManager.release(EAT_OWNER);eatSlot=-1;aim=null;
            delay=3+random.nextInt(6);
            return true;
        }
        var inv=player.getInventory();
        if(inv.getSelectedSlot()!=eatSlot)inv.setSelectedSlot(eatSlot);
        if(eatTicks<5){PvpInputManager.release(EAT_OWNER);return true;}
        HitResult ray=player.raycast(player.getBlockInteractionRange(),1.0f,false);
        boolean safe=!(ray instanceof BlockHitResult hit&&hit.getType()==HitResult.Type.BLOCK
            &&mc.world.getBlockState(hit.getBlockPos()).hasBlockEntity());
        if(safe)PvpInputManager.holdMouse(EAT_OWNER,PvpInputManager.MouseButton.USE);
        else PvpInputManager.release(EAT_OWNER);
        return true;
    }
    /** Highest-nutrition safe food on the hotbar, or -1. */
    private int foodSlot(){
        int best=-1,bestNutrition=0;
        for(int i=0;i<9;i++){
            var stack=mc.player.getInventory().getStack(i);
            if(!isFood(stack))continue;
            var food=stack.get(net.minecraft.component.DataComponentTypes.FOOD);
            if(food!=null&&food.nutrition()>bestNutrition){best=i;bestNutrition=food.nutrition();}
        }
        return best;
    }
    private static boolean isFood(net.minecraft.item.ItemStack stack){
        if(!stack.getComponents().contains(net.minecraft.component.DataComponentTypes.FOOD))return false;
        Item item=stack.getItem();
        return item!=net.minecraft.item.Items.ROTTEN_FLESH&&item!=net.minecraft.item.Items.SPIDER_EYE
            &&item!=net.minecraft.item.Items.POISONOUS_POTATO&&item!=net.minecraft.item.Items.PUFFERFISH
            &&item!=net.minecraft.item.Items.CHICKEN;
    }
    private void clearTarget(){PvpInputManager.release(USE_OWNER);PvpInputManager.release(EAT_OWNER);eatSlot=-1;inventory.cancel();movement.stop();PvpInputManager.release(SNEAK_OWNER);target=null;placement=null;aim=null;sent=false;verification=null;age=settled=resolveMisses=placeMisses=0;sneakAdjusted=false;rotation.reset();}
    public void suspend(){PvpInputManager.release(USE_OWNER);PvpInputManager.release(CORRECT_OWNER);releaseEscapeMovement();if(eatSlot>=0){eatSlot=-1;aim=null;}PvpInputManager.release(EAT_OWNER);storage.stop();if(helpers!=null)reach.takeVerifiedHelpers().forEach(helpers::recordTemporary);reach.stop();reachTask=null;if(helpers!=null)helpers.pause();water.suspend();movement.release();PvpInputManager.release(SNEAK_OWNER);rotation.reset();lastFrame=0;}
    public boolean verifyingPlacement(){return sent||water.verifying();}
    public BlockPos target(BlockPos ignored){return water.active()?water.target():target==null?null:target.pos;}
    public void reset(){if(helpers!=null)reach.takeVerifiedHelpers().forEach(helpers::recordTemporary);if(helpers!=null)helpers.resetWork();water.reset();storage.stop();reach.stop();reachTask=null;PvpInputManager.release(CORRECT_OWNER);releaseEscapeMovement();correction=null;correctionAge=0;escapeBrokenFloor=null;clearTarget();scheduler=null;plan=null;requestedPlan=null;origin=null;delay=0;lastFrame=0;eatSlot=-1;}
}
