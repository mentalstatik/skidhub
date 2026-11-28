package com.zenya.utils.schematic.addon;

import com.zenya.utils.PvpInputManager;
import net.minecraft.client.MinecraftClient;
import net.minecraft.item.BlockItem;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import java.util.HashSet;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Comparator;
import java.util.PriorityQueue;
import java.util.Set;
import java.util.function.Predicate;

/**
 * Ports the 67client reach recovery so the builder is never stuck behind
 * missing footing or height:
 *
 * - Pillar up: look straight down, jump, place into the space just vacated.
 *   Where the schematic itself wants that block, the schematic's block is used
 *   so the climb doubles as real progress.
 * - Bridge forward: crouch-hang over the edge, look back and down at the face
 *   of the block underfoot, place beneath the body, step onto what was placed,
 *   repeat. Crouch is held for every tick, so stepping off is never possible.
 *
 * Limits mirror the reference: only blocks that can be clicked against, no
 * spanning open air with nothing adjacent, bounded height (48) and duration.
 */
public final class BuilderReach {
    public enum Outcome { WORKING, DONE, NEED_MATERIALS, FAILED }

    private static final int MAX_BLOCKS = 256;
    private static final int MAX_AGE = 1800;         // bounded, but enough for large airborne layers
    // Player centre must pass the block face before a downward ray can see its
    // outside wall. Vanilla sneak remains safe while part of the 0.6-wide
    // bounding box still overlaps the support, stopping near 0.79 from centre.
    private static final double BRIDGE_LEAN = 0.58;
    private static final double MAX_BRIDGE_SLOPE = 8.0;

    private final MinecraftClient mc = MinecraftClient.getInstance();

    public enum Mode { NONE, CLIMB, BRIDGE }

    private Mode mode = Mode.NONE;
    private int phase, wait, placed, age;
    private boolean airborne;
    private Direction bridgeDir = Direction.NORTH;
    private BlockPos target;
    private BlockPos bridgePlacedAt;
    private BlockPos bridgeBase;
    private BlockPos bridgeAhead;
    /** A one-cell bridge whose new footing is the real schematic block. */
    private boolean planBridge;
    /** Cells reserved by the schematic must not be filled with temporary dirt. */
    private Predicate<BlockPos> bridgeForbidden=p->false;
    /** Last server-verified bridge footing. Water recovery swims back to this
     * cell instead of descending to the ocean floor and creating a huge tower. */
    private BlockPos waterRecoveryAnchor;
    /** True after open-water recovery deliberately returned to the seabed.
     * From there the normal vanilla pillar routine owns the ascent. */
    private boolean waterPillarRecovery;
    private boolean bridgeAirborne;
    /** Fixed cell for one pillar jump; never recomputed from airborne feet. */
    private BlockPos climbPlaceAt;
    private BlockPos climbSupport;
    private BlockPos descentFloor;
    private BlockPos escapeFloor;
    /** Safe same-height floor cells leading to an edge where the player can
     * step down onto the helper plate. */
    private final ArrayDeque<BlockPos> descentPath=new ArrayDeque<>();
    private Vec3d aim;
    private String lastDecision="start";
    private long totalTicks;
    private final Set<BlockPos> bridgeVisited=new HashSet<>();
    private final LinkedHashMap<BlockPos,net.minecraft.block.BlockState> verifiedHelpers=new LinkedHashMap<>();
    private boolean humanized=true;
    private float turnStep=9.0f;

    /** Configure deliberate, bounded vanilla camera movement for recovery. */
    public void configure(boolean humanized,double degreesPerSecond){
        this.humanized=humanized;
        this.turnStep=(float)MathHelper.clamp(degreesPerSecond/20.0,4.0,16.0);
    }

    public Mode mode() { return mode; }
    public boolean active() { return mode != Mode.NONE; }
    public boolean planBridge() { return mode == Mode.BRIDGE && planBridge; }
    public Vec3d aim() { return aim; }
    public int blocksPlaced() { return placed; }
    public int age() { return age; }
    /** Server-visible recovery blocks placed by this reach session. The main
     * helper ledger owns and later removes them once their target is built. */
    public Map<BlockPos,net.minecraft.block.BlockState> takeVerifiedHelpers(){
        var result=Map.copyOf(verifiedHelpers);verifiedHelpers.clear();return result;
    }
    public String detail(){
        if(mode==Mode.NONE)return "reach=none";
        var p=mc.player;
        String player=p==null?"no-player":String.format(java.util.Locale.ROOT,
                "pos=%.3f,%.3f,%.3f ground=%s water=%s yaw=%.1f pitch=%.1f held=%s",
                p.getX(),p.getY(),p.getZ(),p.isOnGround(),p.isTouchingWater(),p.getYaw(),p.getPitch(),p.getMainHandStack());
        String hit;
        if(mc.crosshairTarget instanceof BlockHitResult blockHit){
            hit=blockHit.getType()+":"+blockHit.getBlockPos()+":"+blockHit.getSide()
                    +String.format(java.util.Locale.ROOT,"@%.2f,%.2f,%.2f",blockHit.getPos().x,blockHit.getPos().y,blockHit.getPos().z);
        }else hit=mc.crosshairTarget==null?"null":mc.crosshairTarget.getType().toString();
        String targetWorld=target==null||mc.world==null?"":
                " targetState="+net.minecraft.registry.Registries.BLOCK.getId(mc.world.getBlockState(target).getBlock())
                +" targetBelow="+net.minecraft.registry.Registries.BLOCK.getId(mc.world.getBlockState(target.down()).getBlock())
                +" targetIntersects="+(p!=null&&p.getBoundingBox().intersects(new net.minecraft.util.math.Box(target)));
        return "reach="+mode+" phase="+phase+" age="+age+" placed="+placed+" target="+target+targetWorld
                +" bridgeBase="+bridgeBase+" bridgeAhead="+bridgeAhead+" placedAt="+bridgePlacedAt
                +" climbAt="+climbPlaceAt+" support="+climbSupport+" airborne="+(airborne||bridgeAirborne)
                +" inputs={f="+PvpInputManager.owners(mc.options.forwardKey)+",b="+PvpInputManager.owners(mc.options.backKey)
                +",jump="+PvpInputManager.owners(mc.options.jumpKey)+",sneak="+PvpInputManager.owners(mc.options.sneakKey)+"}"
                +" ticks="+totalTicks+" decision="+lastDecision+" "+player+" crosshair="+hit;
    }

    public void stop() {
        PvpInputManager.release("frost-reach-use");
        PvpInputManager.release("frost-reach-jump");
        PvpInputManager.release("frost-reach-sneak");
        PvpInputManager.release("frost-reach-forward");
        PvpInputManager.release("frost-reach-back");
        PvpInputManager.release("frost-reach-left");
        PvpInputManager.release("frost-reach-right");
        PvpInputManager.release("frost-reach-no-jump");
        mode = Mode.NONE; phase = 0; wait = 0; placed = 0; age = 0; airborne = false; aim = null; target = null; bridgePlacedAt = null; bridgeBase = null; bridgeAhead = null; planBridge=false; bridgeForbidden=p->false; waterRecoveryAnchor=null; waterPillarRecovery=false; bridgeAirborne = false; climbPlaceAt = null; climbSupport = null; descentFloor = null; escapeFloor=null; descentPath.clear(); bridgeVisited.clear();
    }

    public void startClimb() {
        stop();
        mode = Mode.CLIMB; phase = 0; wait = 0; age = 0;
    }

    public void startBridge(BlockPos base) {
        stop();
        mode = Mode.BRIDGE; phase = 0; wait = 0; age = 0; placed = 0;
        // Bridge the way the player is facing; chooseBridgeDirection can refine.
        bridgeDir = Direction.fromHorizontalDegrees(mc.player.getYaw());
    }

    /** Bridges toward a target position until it is within interaction range. */
    public void startBridgeToward(BlockPos target) {
        stop();
        this.target = target;
        mode = Mode.BRIDGE; phase = 0; wait = 0; age = 0; placed = 0;
        bridgeDir = toward(target);
    }

    /** Places one adjacent, ordinary full schematic block as the next footing.
     * This is how a first-layer line is built over air: the structure extends
     * itself, without manufacturing a second dirt line underneath it. */
    public void startPlanBridgeToward(BlockPos target) {
        startBridgeToward(target);
        planBridge=true;
    }

    public void avoidBridgePositions(Predicate<BlockPos> predicate){
        bridgeForbidden=predicate==null?p->false:predicate;
    }

    /** Keeps the current flow but re-aims it at a new target. */
    public void updateTarget(BlockPos target) {
        if (target == null) return;
        this.target = target;
        if (mode == Mode.BRIDGE && phase <= 1) bridgeDir = toward(target);
    }

    private Direction toward(BlockPos target) {
        var player = mc.player;
        // Navigation decisions are made from real Vec3d centres, not rounded
        // block coordinates. This keeps direction stable at cell boundaries.
        Vec3d delta = Vec3d.ofCenter(target).subtract(player.getEntityPos());
        double dx = delta.x;
        double dz = delta.z;
        return Math.abs(dx) >= Math.abs(dz)
                ? (dx >= 0 ? Direction.EAST : Direction.WEST)
                : (dz >= 0 ? Direction.SOUTH : Direction.NORTH);
    }

    /**
     * Picks the direction with the most open air ahead of the edge.
     */
    public void chooseBridgeDirection(BlockPos base) {
        Direction best = bridgeDir; int bestOpen = -1;
        for (Direction d : Direction.Type.HORIZONTAL) {
            BlockPos ahead = base.offset(d);
            int open = 0;
            for (int i = 1; i <= 3; i++) {
                var state = mc.world.getBlockState(ahead.offset(d, i - 1));
                if (!state.isAir()) break;
                open++;
            }
            if (open > bestOpen) { bestOpen = open; best = d; }
        }
        bridgeDir = best;
    }

    public Outcome tick(boolean wantsPlanBlockAt, ItemStack preferred) {
        totalTicks++;
        if (mode == Mode.NONE) return Outcome.DONE;
        if (mc.player == null || mc.world == null) { stop(); return Outcome.FAILED; }
        // A missed bridge stride may land in water below the build. Return to
        // the last verified footing while swimming upward. Descending to the
        // seabed made a single missed edge produce 30-60 block helper towers.
        if (mc.player.isTouchingWater() || mc.player.isSubmergedInWater()) {
            if(++age>MAX_AGE){stop();return Outcome.FAILED;}
            // Open water has no face against which a floating block can be
            // placed. Once we deliberately reached the seabed, keep the
            // ordinary pillar state alive even though every early jump is
            // still underwater. Re-entering the generic swim branch here used
            // to cancel the pillar on every tick and bob forever at Y=1.
            if(mode==Mode.CLIMB&&waterPillarRecovery){
                Outcome result=tickClimb(wantsPlanBlockAt,preferred);
                if(!mc.player.isTouchingWater()&&!mc.player.isSubmergedInWater())waterPillarRecovery=false;
                return result;
            }
            if(waterRecoveryAnchor==null)waterRecoveryAnchor=safeRecoveryAnchor();
            PvpInputManager.release("frost-reach-sneak");
            PvpInputManager.holdKey("frost-reach-jump",mc.options.jumpKey);
            BlockPos anchor=waterRecoveryAnchor;
            if(anchor!=null){
                Vec3d centre=Vec3d.ofCenter(anchor.up());
                double dx=centre.x-mc.player.getX(),dz=centre.z-mc.player.getZ();
                if(Math.hypot(dx,dz)>.12)driveWorld(dx,dz);else haltHorizontal();
                turnToward(new Vec3d(centre.x,Math.max(mc.player.getEyeY(),anchor.getY()+1.8),centre.z),
                        humanized?Math.max(5.0f,turnStep*.72f):18.0f,
                        humanized?Math.max(4.0f,turnStep*.55f):14.0f);
                BlockPos standing=supportUnderPlayer();
                if(anchor.equals(standing)&&mc.player.isOnGround()){
                    PvpInputManager.release("frost-reach-jump");haltHorizontal();
                    mode=Mode.BRIDGE;phase=0;wait=0;bridgeBase=anchor;bridgeAhead=null;
                    waterRecoveryAnchor=null;
                    if(target!=null)bridgeDir=toward(target);
                }
                return Outcome.WORKING;
            }
            // No previous helper survived the fall. Vanilla cannot place a
            // block in open water, so centre over the nearest seabed cell,
            // descend to it, then pillar from that real support. This is the
            // deterministic escape route for ocean builds and avoids surface
            // bobbing with an empty hand forever.
            BlockPos seabed=seabedBelow();
            if(seabed==null){
                if(target!=null){
                    Vec3d destination=Vec3d.ofCenter(target);
                    driveWorld(destination.x-mc.player.getX(),destination.z-mc.player.getZ());
                }else haltHorizontal();
                if(age>240){stop();return Outcome.FAILED;}
                return Outcome.WORKING;
            }
            Vec3d centre=Vec3d.ofCenter(seabed.up());
            double dx=centre.x-mc.player.getX(),dz=centre.z-mc.player.getZ();
            if(Math.hypot(dx,dz)>.10)driveWorld(dx,dz);else haltHorizontal();
            PvpInputManager.release("frost-reach-jump");
            PvpInputManager.holdKey("frost-reach-sneak",mc.options.sneakKey);
            turnToward(new Vec3d(centre.x,seabed.getY()+.5,centre.z),
                    humanized?Math.max(5.0f,turnStep*.72f):18.0f,
                    humanized?Math.max(4.0f,turnStep*.55f):14.0f);
            double floorY=seabed.getY()+mc.world.getBlockState(seabed)
                    .getCollisionShape(mc.world,seabed).getMax(Direction.Axis.Y);
            if(mc.player.isOnGround()||mc.player.getY()<=floorY+0.16){
                haltHorizontal();
                PvpInputManager.release("frost-reach-sneak");
                mode=Mode.CLIMB;phase=0;wait=0;airborne=false;
                climbPlaceAt=null;climbSupport=null;waterPillarRecovery=true;
                return tickClimb(wantsPlanBlockAt,preferred);
            }
            return Outcome.WORKING;
        }
        if (target != null) {
            // Do not end navigation merely because the target is near the
            // outer edge of vanilla reach. The placer still needs room to
            // acquire a real support face. The old wide threshold made reach
            // start and finish on alternating ticks, which looked like idle
            // spinning and could never begin the first schematic layer.
            if (hasTargetFooting() && adjacentToTargetFooting()) {
                stop();
                return Outcome.DONE;
            }
            // Climbing is only a way to reach the target layer.  Previously it
            // kept going until the entire 3D distance was within reach, so a
            // horizontally distant target produced a tower dozens of blocks
            // above the schematic.  At working height, change to a crouch
            // bridge and never place another vertical helper.
            BlockPos standingSupport=supportUnderPlayer();
            if(mode==Mode.CLIMB&&mc.player.isOnGround()&&standingSupport!=null
                    &&standingSupport.getY()>=target.getY()-1){
                haltHorizontal();
                PvpInputManager.release("frost-reach-jump");
                PvpInputManager.release("frost-reach-use");
                climbPlaceAt=null;climbSupport=null;airborne=false;
                mode=Mode.BRIDGE;phase=0;wait=0;bridgeBase=null;bridgeAhead=null;
                bridgeVisited.clear();bridgeDir=toward(target);
                return Outcome.WORKING;
            }
        }
        if (++age > MAX_AGE) { stop(); return Outcome.FAILED; }
        if (placed > MAX_BLOCKS) { stop(); return Outcome.FAILED; }
        return mode == Mode.CLIMB ? tickClimb(wantsPlanBlockAt, preferred) : tickBridge(wantsPlanBlockAt, preferred);
    }

    // ------------------------------------------------------------------
    // Pillar up
    // ------------------------------------------------------------------
    private Outcome tickClimb(boolean wantsPlanBlock, ItemStack preferred) {
        var player = mc.player;
        PvpInputManager.release("frost-reach-no-jump");
        // A bridge-to-pillar transition must never inherit horizontal input.
        haltHorizontal();
        PvpInputManager.release("frost-reach-sneak");
        BlockPos feet = player.getBlockPos();
        if (player.isOnGround() && phase == 0) {
            // Arrived at working height? The caller decides when to stop; we
            // stop when the caller's condition (reachable again) is met.
            // Caller checks reach each tick and calls stop() itself.
        }
        if (phase == 2) {
            // Wait for the exact cell selected before the jump. Recomputing
            // feet.down() while airborne points at different cells and caused
            // the permanent "pillaring 0 blocks" loop.
            if (climbPlaceAt != null && isSolid(climbPlaceAt)) {
                verifiedHelpers.putIfAbsent(climbPlaceAt.toImmutable(),mc.world.getBlockState(climbPlaceAt));
                PvpInputManager.release("frost-reach-use");
                // Water removes the normal falling/landing step after a pillar
                // click.  Deliberately descend the last fraction of a block
                // onto the server-verified footing; otherwise phase 2 waits for
                // isOnGround forever while the player floats at swim height.
                if ((player.isTouchingWater() || player.isSubmergedInWater())
                        && !player.isOnGround()) {
                    PvpInputManager.holdKey("frost-reach-sneak", mc.options.sneakKey);
                    return Outcome.WORKING;
                }
                PvpInputManager.release("frost-reach-sneak");
                if (player.isOnGround()) {
                    // The block is server-verified. Wind or an edge landing can
                    // put the player on an adjacent solid cell; that is still
                    // valid recovery footing. Re-plan the next pillar from the
                    // block actually under the player instead of waiting
                    // forever for feet.down() to equal the old destination.
                    placed++;
                    phase = 0; wait = 0; airborne = false;
                    climbPlaceAt = null; climbSupport = null;
                }
                return Outcome.WORKING;
            }
            // A right click can be lost to latency. While still airborne, retry
            // the same fixed Vec3/face rather than landing and starting a new,
            // unrelated pillar attempt.
            if (++wait >= 3 && !player.isOnGround()) { phase = 1; wait = 0; }
            else if (player.isOnGround() || wait > 35) {
                PvpInputManager.release("frost-reach-use");
                phase = 0; wait = 0; airborne = false; climbPlaceAt = null; climbSupport = null;
            }
            return Outcome.WORKING;
        }
        if (phase == 1) {
            // Airborne: place into the vacated cell once high enough.
            if (player.isOnGround()) {
                if (airborne) { PvpInputManager.release("frost-reach-jump"); phase = 0; wait = 0; airborne = false; }
                else { PvpInputManager.holdKey("frost-reach-jump", mc.options.jumpKey); if (++wait > 12) { PvpInputManager.release("frost-reach-jump"); phase = 0; wait = 0; } }
                return Outcome.WORKING;
            }
            airborne = true;
            // Place once the body has cleared the fixed destination cell. The
            // previous `playerY - floor(playerY)+1 >= 2` test was impossible.
            if (climbPlaceAt == null || climbSupport == null) { phase=0; return Outcome.WORKING; }
            if (player.getY() < climbPlaceAt.getY() + 1.02) {
                // A one-tick jump pulse is enough on land, but in water it only
                // produces the small surface bob visible in the builder trace.
                // Keep the vanilla jump input held until the player's complete
                // collision box has cleared the destination cell, then release
                // it before the normal right-click placement.
                if (player.isTouchingWater() || player.isSubmergedInWater())
                    PvpInputManager.holdKey("frost-reach-jump", mc.options.jumpKey);
                else
                    PvpInputManager.release("frost-reach-jump");
                return Outcome.WORKING;
            }
            PvpInputManager.release("frost-reach-jump");
            aim = Vec3d.ofCenter(climbSupport).add(0, 0.5, 0);
            turnToward(aim, humanized?turnStep:24.0f, humanized?turnStep*.78f:20.0f);
            HitResult ray = player.raycast(player.getBlockInteractionRange(), 1.0f, false);
            if (ray instanceof BlockHitResult hit && hit.getType() == HitResult.Type.BLOCK
                    && hit.getBlockPos().equals(climbSupport) && hit.getSide() == Direction.UP
                    && mc.crosshairTarget instanceof BlockHitResult live
                    && live.getType()==HitResult.Type.BLOCK&&live.getBlockPos().equals(hit.getBlockPos())
                    && live.getSide()==hit.getSide()) {
                if (!selectBlock(preferred)) return Outcome.NEED_MATERIALS;
                PvpInputManager.tapMouse("frost-reach-use", PvpInputManager.MouseButton.USE);
                phase = 2; wait = 0;
            }
            return Outcome.WORKING;
        }
        // Phase 0: prepare and jump.
        if (!player.isOnGround()) return Outcome.WORKING;
        if(climbSupport==null||climbPlaceAt==null){
            BlockPos support = supportUnderPlayer();
            if (support==null) support=nearestSupport();
            if (support==null) { lastDecision="climb-no-support";stop(); return Outcome.FAILED; }
            BlockPos destination=support.up();
            // Headroom check for the next two cells.
            for (int h = 1; h <= 2; h++) {
                BlockPos over = destination.up(h);
                if (mc.world.getBlockState(over).getCollisionShape(mc.world, over).isEmpty()) continue;
                stop(); // caller decides: blocked overhead means climb from elsewhere
                lastDecision="climb-limit";return Outcome.FAILED;
            }
            climbPlaceAt = destination.toImmutable();
            climbSupport = support.toImmutable();
        }
        if (!selectBlock(preferred)) return Outcome.NEED_MATERIALS;
        // Pre-aim at the exact top face before jumping. This removes the short
        // airborne race that previously produced jumps with no block beneath.
        aim=Vec3d.ofCenter(climbSupport).add(0,.5,0);
        turnToward(aim,humanized?turnStep:24.0f,humanized?turnStep*.78f:20.0f);
        HitResult ready=player.raycast(player.getBlockInteractionRange(),1.0f,false);
        if(!(ready instanceof BlockHitResult hit)||hit.getType()!=HitResult.Type.BLOCK
                ||!hit.getBlockPos().equals(climbSupport)||hit.getSide()!=Direction.UP){
            if(++wait>50){climbPlaceAt=null;climbSupport=null;wait=0;}
            return Outcome.WORKING;
        }
        phase = 1; wait = 0; airborne = false;
        PvpInputManager.holdKey("frost-reach-jump", mc.options.jumpKey);
        return Outcome.WORKING;
    }

    // ------------------------------------------------------------------
    // Reference crouch bridge: keep sneak held, edge backwards while looking
    // at the outside face of the current support, stop, click once, verify the
    // new footing, then back onto it. There is deliberately no bridge jump.
    // ------------------------------------------------------------------
    private Outcome tickBridge(boolean wantsPlanBlock, ItemStack preferred) {
        var player = mc.player;
        // A plan bridge must never silently continue with helper material.
        if(planBridge&&!wantsPlanBlock){lastDecision="plan-material-lost";stop();return Outcome.FAILED;}
        PvpInputManager.holdKey("frost-reach-sneak", mc.options.sneakKey);
        PvpInputManager.release("frost-reach-jump");
        PvpInputManager.suppressKey("frost-reach-no-jump",mc.options.jumpKey,2);
        if(escapeFloor!=null){
            BlockPos standing=supportUnderPlayer();
            if(escapeFloor.equals(standing)){
                haltHorizontal();PvpInputManager.release("frost-reach-jump");escapeFloor=null;stop();return Outcome.DONE;
            }
            PvpInputManager.release("frost-reach-sneak");
            PvpInputManager.release("frost-reach-no-jump");
            PvpInputManager.holdKey("frost-reach-jump",mc.options.jumpKey);
            driveWorld(escapeFloor.getX()+.5-player.getX(),escapeFloor.getZ()+.5-player.getZ());
            return Outcome.WORKING;
        }
        if (target != null) {
            if (!planBridge && hasTargetFooting() && adjacentToTargetFooting()) {
                stop(); return Outcome.DONE;
            }
            if (target.getY() - player.getBlockY() > 1) {
                haltHorizontal();
                mode = Mode.CLIMB; phase = 0; wait = 0; airborne = false;
                return Outcome.WORKING;
            }
        }
        if (!player.isOnGround()) { haltHorizontal(); return Outcome.WORKING; }

        if(!descentPath.isEmpty()){
            BlockPos standing=supportUnderPlayer();
            while(!descentPath.isEmpty()&&descentPath.peekFirst().equals(standing))descentPath.removeFirst();
            if(!descentPath.isEmpty()){
                BlockPos waypoint=descentPath.peekFirst();
                PvpInputManager.release("frost-reach-sneak");
                driveWorld(waypoint.getX()+.5-player.getX(),waypoint.getZ()+.5-player.getZ());
                return Outcome.WORKING;
            }
            haltHorizontal();
        }
        if(descentFloor!=null){
            BlockPos standing=supportUnderPlayer();
            if(descentFloor.equals(standing)){
                haltHorizontal();descentFloor=null;bridgeBase=null;bridgeAhead=null;phase=0;wait=0;
            }else{
                PvpInputManager.release("frost-reach-sneak");
                driveWorld(descentFloor.getX()+.5-player.getX(),descentFloor.getZ()+.5-player.getZ());
                return Outcome.WORKING;
            }
        }

        if (bridgeBase == null) {
            bridgeBase = supportUnderPlayer();
            if (bridgeBase == null) bridgeBase = nearestSupport();
            if (bridgeBase == null) { haltHorizontal(); mode=Mode.CLIMB; phase=0; return Outcome.WORKING; }
            // Player block Y is one above the supporting block. Comparing the
            // target to player.getBlockY() hid this one-block height deficit:
            // recovery tried to bridge on Y-1, chooseBridgeStep rejected the
            // mismatched plane, and the placer restarted forever. Pillar until
            // the support plane matches target.down(), then bridge locally.
            int bridgePlane=bridgeGoal()==null?bridgeBase.getY():bridgeGoal().getY();
            if(target!=null&&bridgeBase.getY()<bridgePlane){
                haltHorizontal();mode=Mode.CLIMB;phase=0;wait=0;
                bridgeBase=null;bridgeAhead=null;return Outcome.WORKING;
            }
            // A bridge built at or above the destination's Y can never create
            // the required footing at destination.down(). It only produces a
            // long platform on top of the schematic layer. Yield immediately
            // so the movement/helper planner can descend to an existing lower
            // route or construct a proper staircase.
            if(planBridge){
                if(!adjacentCardinal(bridgeBase,target)){
                    lastDecision="plan-bridge-not-adjacent";haltHorizontal();stop();return Outcome.FAILED;
                }
                bridgeDir=directionFrom(bridgeBase,target,bridgeDir);
                bridgeAhead=target.toImmutable();
                phase=isSolid(bridgeAhead)?2:0;wait=0;
                lastDecision="plan-bridge:"+bridgeDir;
            }else if(target!=null&&bridgeBase.getY()>=target.getY()&&!hasTargetFooting()){
                BlockPos required=target.down();
                Vec3d face=visiblePlacementFace(required);
                if(face!=null){
                    haltHorizontal();
                    PvpInputManager.holdKey("frost-reach-sneak",mc.options.sneakKey);
                    aim=face;
                    turnToward(aim,humanized?Math.max(5.0f,turnStep*.72f):18.0f,
                            humanized?Math.max(4.0f,turnStep*.55f):14.0f);
                    if(selectBlock(preferred)&&mc.crosshairTarget instanceof BlockHitResult live&&placesAt(live,required))
                        PvpInputManager.tapMouse("frost-reach-use",PvpInputManager.MouseButton.USE);
                    bridgeBase=null;bridgeAhead=null;phase=0;
                    return Outcome.WORKING;
                }
                Descent descent=findDescent();
                if(descent!=null){
                    // Step off the completed schematic block onto the existing
                    // support plate one level below. Sneak would pin us to the
                    // upper ledge, so release it only for this verified drop.
                    PvpInputManager.release("frost-reach-sneak");
                    descentPath.addAll(descent.path());
                    descentFloor=descent.lower().toImmutable();
                    driveWorld(descentFloor.getX()+.5-player.getX(),descentFloor.getZ()+.5-player.getZ());
                    bridgeBase=null;bridgeAhead=null;phase=0;wait=0;
                    return Outcome.WORKING;
                }
                lastDecision="no-lower-route";stop();
                return Outcome.FAILED;
            }
            bridgeVisited.add(bridgeBase.toImmutable());
            // One block away is often too close to see the top/side face that
            // places into the destination: the player's eye ray hits their
            // own footing first. Move one further cell away from an existing
            // target footing so the normal resolver gets a clean vanilla
            // angle instead of completing/restarting recovery every tick.
            if(!planBridge&&target!=null&&hasTargetFooting()){
                BlockPos goal=target.down();
                int distance=Math.abs(bridgeBase.getX()-goal.getX())+Math.abs(bridgeBase.getZ()-goal.getZ());
                if(bridgeBase.getY()==goal.getY()&&distance==1){
                    Direction away=directionFrom(goal,bridgeBase,bridgeDir.getOpposite());
                    bridgeDir=away;bridgeAhead=bridgeBase.offset(away).toImmutable();
                    phase=isSolid(bridgeAhead)?2:0;wait=0;lastDecision="view-lane:"+away;
                    return Outcome.WORKING;
                }
            }
            // The footing may already exist while the player is standing in
            // the target block's future cell. Placement is impossible from
            // inside that cell, so step onto a verified cardinal neighbour
            // before declaring recovery complete.
            if(!planBridge&&target!=null&&bridgeBase.equals(target.down())){
                Direction exit=exitTargetCell(bridgeBase);
                if(exit==null){
                    BlockPos elevated=exitTargetCellAbove(bridgeBase);
                    if(elevated!=null){escapeFloor=elevated;return Outcome.WORKING;}
                    // The target footing can be an isolated first-layer
                    // support. In that common case there is nowhere existing
                    // to step, but failing simply starts the identical reach
                    // again forever. Build exactly one ordinary adjacent
                    // helper, cross onto it, and the top-of-tick adjacency
                    // check will finish recovery with the target cell clear.
                    exit=emptyExitDirection(bridgeBase);
                    if(exit==null){lastDecision="trapped:"+neighborSummary(bridgeBase);haltHorizontal();stop();return Outcome.FAILED;}
                }
                lastDecision="exit:"+exit;
                bridgeDir=exit;bridgeAhead=bridgeBase.offset(exit).toImmutable();phase=2;wait=0;
                if(!isSolid(bridgeAhead))phase=0;
                return Outcome.WORKING;
            }
            if(!planBridge){
                Direction chosen=chooseBridgeStep(bridgeBase);
                if(chosen==null){lastDecision="bridge-no-path:"+neighborSummary(bridgeBase);haltHorizontal();stop();return Outcome.FAILED;}
                bridgeDir=chosen;
                bridgeAhead = bridgeBase.offset(bridgeDir).toImmutable();
                phase=0;wait=0;
            }
        }

        if (!isSolid(bridgeBase)) {
            haltHorizontal(); bridgeBase=null;bridgeAhead=null;phase=0;
            return Outcome.WORKING;
        }
        if (bridgeAhead == null) bridgeAhead=bridgeBase.offset(bridgeDir).toImmutable();

        // Phase 2 walks backward onto the verified new footing while keeping
        // the exact same backwards-looking camera and crouch latch.
        if (phase == 2) {
            if (!isSolid(bridgeAhead)) {
                haltHorizontal();
                if (++wait > 60) { phase=0;wait=0;bridgePlacedAt=null; }
                return Outcome.WORKING;
            }
            if(!planBridge&&bridgePlacedAt!=null&&bridgePlacedAt.equals(bridgeAhead))
                verifiedHelpers.putIfAbsent(bridgeAhead.toImmutable(),mc.world.getBlockState(bridgeAhead));
            // For a schematic block floating over air, the last helper belongs
            // directly below the destination.  Do not walk onto that helper:
            // doing so puts the player's body inside the destination and makes
            // the real block impossible to place.  Stay on the previous bridge
            // cell and hand control back to the placer as soon as the support
            // below the target is verified in the world.
            if (!planBridge && target != null && bridgeAhead.equals(target.down())) {
                haltHorizontal();
                stop();
                return Outcome.DONE;
            }
            if(!hasStandingRoom(bridgeAhead)){
                haltHorizontal();
                Direction detour=chooseBridgeStep(bridgeBase);
                if(detour==null){lastDecision="bridge-no-detour:"+neighborSummary(bridgeBase);stop();return Outcome.FAILED;}
                bridgeDir=detour;bridgeAhead=bridgeBase.offset(detour).toImmutable();
                bridgePlacedAt=null;phase=0;wait=0;
                return Outcome.WORKING;
            }
            double perpendicular = bridgeDir.getAxis()==Direction.Axis.X
                    ? bridgeBase.getZ()+.5-player.getZ()
                    : bridgeBase.getX()+.5-player.getX();
            if(Math.abs(perpendicular)>.10){
                // Centre within the current safe block before crossing. This
                // prevents a diagonal corner approach from missing the one
                // block-wide verified destination when sneak is released.
                if(bridgeDir.getAxis()==Direction.Axis.X)driveWorld(0,perpendicular);
                else driveWorld(perpendicular,0);
                return Outcome.WORKING;
            }
            // The next footing is server-visible and solid. Keep edge
            // protection latched during the crossing; vanilla sneak permits
            // movement onto solid floor and prevents a latency hiccup from
            // turning this step into a fall.
            aim=bridgeFaceForPlayer(bridgeBase,bridgeDir);
            turnToward(aim,humanized?Math.max(5.0f,turnStep*.72f):18.0f,humanized?Math.max(4.0f,turnStep*.55f):14.0f);
            // Cross toward the centre of the verified footing, including the
            // perpendicular correction. A purely cardinal key vector can pin
            // the player against the corner of a neighbouring support when
            // the previous backward bridge left them off-centre.
            driveWorld(bridgeAhead.getX()+.5-player.getX(),bridgeAhead.getZ()+.5-player.getZ());
            BlockPos support=supportUnderPlayer();
            boolean crossed=bridgeAhead.equals(support)
                    ||(player.getBlockX()==bridgeAhead.getX()&&player.getBlockZ()==bridgeAhead.getZ());
            if(crossed){
                haltHorizontal();placed++;
                bridgeBase=bridgeAhead;
                bridgeVisited.add(bridgeBase.toImmutable());
                if(planBridge&&bridgeBase.equals(target)){
                    lastDecision="plan-bridge-complete";stop();return Outcome.DONE;
                }
                Direction next=chooseBridgeStep(bridgeBase);
                if(next==null){lastDecision="bridge-ended:"+neighborSummary(bridgeBase);stop();return Outcome.FAILED;}
                bridgeDir=next;
                bridgeAhead=bridgeBase.offset(bridgeDir).toImmutable();
                bridgePlacedAt=null;phase=0;wait=0;
            }else if(++wait>80){haltHorizontal();bridgeBase=null;bridgeAhead=null;phase=0;wait=0;}
            return Outcome.WORKING;
        }

        var occupying=mc.world.getBlockState(bridgeAhead);
        if(isSolid(bridgeAhead)){bridgePlacedAt=bridgeAhead;phase=2;wait=0;return Outcome.WORKING;}
        if(!occupying.isReplaceable()
                ||!mc.world.getBlockState(bridgeAhead.up()).getCollisionShape(mc.world,bridgeAhead.up()).isEmpty()
                ||!mc.world.getBlockState(bridgeAhead.up(2)).getCollisionShape(mc.world,bridgeAhead.up(2)).isEmpty()){
            haltHorizontal();bridgeBase=null;bridgeAhead=null;phase=0;return Outcome.WORKING;
        }

        // Face away from travel from the beginning. World-vector movement now
        // resolves to vanilla's backward key and no 180-degree edge snap is
        // needed. Once safely overhanging, the same yaw aims down at the face.
        // Keep one stable down-and-back placement face throughout the edge
        // sequence. Switching from a horizon point to the block face every
        // step caused the visible up/down camera bob while bridging.
        aim=bridgeFaceForPlayer(bridgeBase,bridgeDir);
        turnToward(aim,humanized?Math.max(5.0f,turnStep*.72f):18.0f,humanized?Math.max(4.0f,turnStep*.55f):14.0f);
        if(phase==0){
            double perpendicular=bridgeDir.getAxis()==Direction.Axis.X
                    ? bridgeBase.getZ()+.5-player.getZ()
                    : bridgeBase.getX()+.5-player.getX();
            if(Math.abs(perpendicular)>.10){
                // Enter the edge sequence through the middle of the support.
                // Otherwise the camera can only see its top/corner and an
                // exact side-face raycast can never become valid.
                // This vector points inward across verified footing. Sneak can
                // remain held because the complete path is supported.
                if(bridgeDir.getAxis()==Direction.Axis.X)driveWorld(0,perpendicular);
                else driveWorld(perpendicular,0);
                return Outcome.WORKING;
            }
        }
        double lean=overhang(bridgeBase,bridgeDir);
        double top=bridgeBase.getY()+mc.world.getBlockState(bridgeBase)
                .getCollisionShape(mc.world,bridgeBase).getMax(Direction.Axis.Y);
        if(phase==0&&(lean<BRIDGE_LEAN||!faceInView(lean,player.getEyeY()-top))){
            driveWorld(bridgeDir.getOffsetX(),bridgeDir.getOffsetZ());
            return Outcome.WORKING;
        }

        haltHorizontal();phase=1;aim=bridgeFaceForPlayer(bridgeBase,bridgeDir);turnToward(aim,humanized?Math.max(5.0f,turnStep*.72f):18.0f,humanized?Math.max(4.0f,turnStep*.55f):14.0f);
        if(!selectBlock(preferred))return Outcome.NEED_MATERIALS;
        HitResult ray=player.raycast(player.getBlockInteractionRange(),1.0f,false);
        if(!(ray instanceof BlockHitResult hit)||!placesAt(hit,bridgeAhead)
                ||!(mc.crosshairTarget instanceof BlockHitResult live)||!placesAt(live,bridgeAhead)){
            // Re-approach and re-centre quickly instead of staring at an
            // unreachable corner for six seconds.
            if(++wait>24){phase=0;wait=0;}
            return Outcome.WORKING;
        }
        PvpInputManager.tapMouse("frost-reach-use",PvpInputManager.MouseButton.USE);
        bridgePlacedAt=bridgeAhead;phase=2;wait=0;
        return Outcome.WORKING;
    }

    /** Picks the closest safe cardinal step in Vec3d space and remembers used
     * footing so a blocked bridge cannot oscillate between two cells. */
    private Direction chooseBridgeStep(BlockPos base){
        if(target==null)return bridgeDir;
        BlockPos goal=bridgeGoal();
        if(base.getY()!=goal.getY())return null;
        record Step(BlockPos pos,Direction first,int length){}
        var open=new PriorityQueue<Step>(Comparator
                .comparingInt((Step s)->s.length+Math.abs(s.pos.getX()-goal.getX())+Math.abs(s.pos.getZ()-goal.getZ()))
                .thenComparingInt(Step::length));
        var seen=new HashSet<BlockPos>();
        seen.add(base);open.add(new Step(base,null,0));
        int direct=Math.abs(base.getX()-goal.getX())+Math.abs(base.getZ()-goal.getZ());
        // Finished blocks in the current layer can form a short wall between
        // the player and the next target. Allow a real detour around that wall;
        // the old direct+4 budget repeatedly reported no path while standing
        // only a few blocks from the destination.
        int maxLength=Math.min(32,direct+14);
        Step frontier=null;
        int frontierDistance=Integer.MAX_VALUE;
        int examined=0;
        while(!open.isEmpty()&&examined++<2048){
            Step step=open.remove();
            if(step.pos.equals(goal))return step.first;
            int remaining=Math.abs(step.pos.getX()-goal.getX())+Math.abs(step.pos.getZ()-goal.getZ());
            if(step.first!=null&&(remaining<frontierDistance
                    ||remaining==frontierDistance&&(frontier==null||step.length<frontier.length))){
                frontier=step;frontierDistance=remaining;
            }
            if(step.length>=maxLength)continue;
            for(Direction direction:Direction.Type.HORIZONTAL){
                BlockPos next=step.pos.offset(direction);
                // A partial route must keep making spatial progress. Without
                // this guard the frontier fallback can alternate forever over
                // two already-solid cells and count each crossing as another
                // bridge block while never approaching the target.
                if(!next.equals(goal)&&bridgeVisited.contains(next))continue;
                if(!seen.add(next)||next.getSquaredDistance(base)>48L*48L)continue;
                var floor=mc.world.getBlockState(next);
                if(!next.equals(goal)&&!isSolid(next)&&bridgeForbidden.test(next))continue;
                if((!isSolid(next)&&!floor.isReplaceable())||!hasStandingRoom(next))continue;
                open.add(new Step(next,step.first==null?direction:step.first,step.length+1));
            }
        }
        // Long crossings are deliberately split into short verified legs. The
        // next recovery begins from that frontier and computes the remaining
        // route, so a safety cap can never turn into a permanent no-path loop.
        return frontier==null?null:frontier.first;
    }

    private BlockPos bridgeGoal(){return target==null?null:(planBridge?target:target.down());}
    public static boolean adjacentCardinal(BlockPos a,BlockPos b){
        return a!=null&&b!=null&&a.getY()==b.getY()
                &&Math.abs(a.getX()-b.getX())+Math.abs(a.getZ()-b.getZ())==1;
    }

    /** Returns only a nearby, already verified footing at build height. */
    private BlockPos safeRecoveryAnchor(){
        if(isSolid(bridgeBase)&&reachableFromWater(bridgeBase))return bridgeBase.toImmutable();
        if(isSolid(bridgePlacedAt)&&reachableFromWater(bridgePlacedAt))return bridgePlacedAt.toImmutable();
        if(target!=null&&isSolid(target.down())&&reachableFromWater(target.down()))return target.down().toImmutable();
        if(target==null)return null;
        int floorY=target.getY()-1;
        BlockPos playerPos=mc.player.getBlockPos();
        BlockPos best=null;double bestDistance=Double.MAX_VALUE;
        for(int radius=1;radius<=8;radius++){
            for(int dx=-radius;dx<=radius;dx++)for(int dz=-radius;dz<=radius;dz++){
                if(Math.max(Math.abs(dx),Math.abs(dz))!=radius)continue;
                BlockPos probe=new BlockPos(playerPos.getX()+dx,floorY,playerPos.getZ()+dz);
                if(!isSolid(probe)||!hasStandingRoom(probe)||!reachableFromWater(probe))continue;
                double distance=probe.getSquaredDistance(playerPos);
                if(distance<bestDistance){best=probe;bestDistance=distance;}
            }
            if(best!=null)break;
        }
        return best==null?null:best.toImmutable();
    }

    /** Swimming can mount a footing at or just above the water surface. A
     * platform several blocks overhead is not a recovery anchor; targeting it
     * merely holds jump at the surface forever. */
    private boolean reachableFromWater(BlockPos floor){
        return floor!=null&&mc.player!=null&&floor.getY()+1.0<=mc.player.getY()+1.35;
    }

    private boolean hasStandingRoom(BlockPos floor){
        return mc.world.getBlockState(floor.up()).getCollisionShape(mc.world,floor.up()).isEmpty()
                &&mc.world.getBlockState(floor.up(2)).getCollisionShape(mc.world,floor.up(2)).isEmpty();
    }

    /** Returns an adjacent support-floor cell exactly one level below the
     * player's current footing. This is the normal way back onto the temporary
     * plate after walking over a completed first-layer block. */
    private BlockPos adjacentLowerFooting(){
        BlockPos feet=mc.player.getBlockPos();
        for(Direction direction:Direction.Type.HORIZONTAL){
            BlockPos lowerFloor=feet.offset(direction).down(2);
            if(!isSolid(lowerFloor))continue;
            BlockPos lowerFeet=lowerFloor.up();
            if(mc.world.getBlockState(lowerFeet).getCollisionShape(mc.world,lowerFeet).isEmpty()
                    &&mc.world.getBlockState(lowerFeet.up()).getCollisionShape(mc.world,lowerFeet.up()).isEmpty())
                return lowerFloor;
        }
        return null;
    }

    private record Descent(java.util.List<BlockPos> path,BlockPos lower){}

    /** Search the connected top of the already-built layer for its nearest
     * safe edge down to the helper plate. Restricting this to verified solid
     * floor cells prevents the old behaviour that built another huge plate or
     * walked directly across holes. */
    private Descent findDescent(){
        BlockPos start=supportUnderPlayer();
        if(start==null)return null;
        var queue=new ArrayDeque<BlockPos>();
        var parent=new HashMap<BlockPos,BlockPos>();
        queue.add(start);parent.put(start,null);
        int examined=0;
        while(!queue.isEmpty()&&examined++<512){
            BlockPos current=queue.removeFirst();
            for(Direction direction:Direction.Type.HORIZONTAL){
                BlockPos lower=current.offset(direction).down();
                if(isSolid(lower)&&hasStandingRoom(lower)){
                    var route=new java.util.ArrayList<BlockPos>();
                    for(BlockPos p=current;p!=null&&!p.equals(start);p=parent.get(p))route.add(p);
                    java.util.Collections.reverse(route);
                    return new Descent(route,lower);
                }
            }
            for(Direction direction:Direction.Type.HORIZONTAL){
                BlockPos next=current.offset(direction);
                if(parent.containsKey(next)||!isSolid(next)||!hasStandingRoom(next))continue;
                parent.put(next,current);queue.addLast(next);
            }
        }
        return null;
    }

    /** A stable click face below the destination. A merely adjacent block is
     * insufficient when the player's eye is above it: the top face occludes
     * the requested side and the placement resolver correctly rejects it.
     * Bridging the final footing gives both a reachable top face and somewhere
     * safe to continue the layer from. */
    private boolean hasTargetFooting(){
        if(target==null||mc.world==null)return true;
        BlockPos support=target.down();
        var state=mc.world.getBlockState(support);
        return !state.isAir()&&!state.isReplaceable()&&state.getFluidState().isEmpty()
                &&!state.getOutlineShape(mc.world,support).isEmpty();
    }

    /**
     * End on a centred block directly beside the target footing. Stopping two
     * blocks away leaves the intermediate bridge cell between the eye and the
     * top face, so the normal placer cannot acquire the face and immediately
     * starts the same recovery again. From the adjacent centred cell the body
     * is clear of the destination and the top face is visible to vanilla's
     * ordinary raycast.
     */
    private boolean adjacentToTargetFooting(){
        if(target==null)return true;
        BlockPos standing=supportUnderPlayer();
        if(standing==null)return false;
        BlockPos goal=target.down();
        if(standing.getY()!=goal.getY()
                ||Math.abs(standing.getX()-goal.getX())+Math.abs(standing.getZ()-goal.getZ())!=1)
            return false;
        // Crossing the coordinate boundary is not the same as reaching a usable
        // placement viewpoint.  At the near edge of this block the eye ray still
        // clips the intervening footing, so recovery would finish and immediately
        // restart forever.  Finish only after normal movement has carried the
        // player close to the verified support's centre.
        return Math.abs(mc.player.getX()-(standing.getX()+.5))<=.16
                &&Math.abs(mc.player.getZ()-(standing.getZ()+.5))<=.16;
    }

    private Direction exitTargetCell(BlockPos floor){
        Direction best=null;double bestDistance=Double.MAX_VALUE;
        for(Direction direction:Direction.Type.HORIZONTAL){
            BlockPos next=floor.offset(direction);
            if(!isSolid(next)||!hasStandingRoom(next))continue;
            double distance=mc.player.getEntityPos().squaredDistanceTo(Vec3d.ofCenter(next.up()));
            if(distance<bestDistance){bestDistance=distance;best=direction;}
        }
        return best;
    }

    private BlockPos exitTargetCellAbove(BlockPos floor){
        BlockPos best=null;double bestDistance=Double.MAX_VALUE;
        for(Direction direction:Direction.Type.HORIZONTAL){
            BlockPos next=floor.offset(direction).up();
            if(!isSolid(next)||!hasStandingRoom(next))continue;
            double distance=mc.player.getEntityPos().squaredDistanceTo(Vec3d.ofCenter(next.up()));
            if(distance<bestDistance){bestDistance=distance;best=next;}
        }
        return best;
    }

    /** Chooses a clear adjacent floor cell for the one helper needed to leave
     * an isolated target footing. Prefer the direction with most open space so
     * the player's body and camera do not collide with nearby schematic work. */
    private Direction emptyExitDirection(BlockPos floor){
        Direction best=null;int bestOpen=-1;
        for(Direction direction:Direction.Type.HORIZONTAL){
            BlockPos next=floor.offset(direction);
            var state=mc.world.getBlockState(next);
            if(!state.isAir()&&!state.isReplaceable())continue;
            if(!hasStandingRoom(next))continue;
            int open=0;
            for(int distance=1;distance<=3;distance++){
                BlockPos probe=floor.offset(direction,distance);
                if(!mc.world.getBlockState(probe).isReplaceable()
                        ||!hasStandingRoom(probe))break;
                open++;
            }
            if(open>bestOpen){bestOpen=open;best=direction;}
        }
        return best;
    }

    private String neighborSummary(BlockPos floor){
        var text=new StringBuilder();
        for(Direction direction:Direction.Type.HORIZONTAL){
            BlockPos p=floor.offset(direction);
            if(!text.isEmpty())text.append(',');
            text.append(direction).append('=')
                    .append(net.minecraft.registry.Registries.BLOCK.getId(mc.world.getBlockState(p).getBlock()))
                    .append('/')
                    .append(net.minecraft.registry.Registries.BLOCK.getId(mc.world.getBlockState(p.up()).getBlock()))
                    .append('/')
                    .append(net.minecraft.registry.Registries.BLOCK.getId(mc.world.getBlockState(p.up(2)).getBlock()));
        }
        return text.toString();
    }

    /** Finds a currently visible ordinary block face whose vanilla placement
     * result is exactly destination. Used to add only the one required support
     * cell while standing on the completed layer above it. */
    private Vec3d visiblePlacementFace(BlockPos destination){
        Vec3d eye=mc.player.getEyePos();
        if(eye.distanceTo(Vec3d.ofCenter(destination))>mc.player.getBlockInteractionRange()-.1)return null;
        for(Direction outward:Direction.values()){
            BlockPos neighbor=destination.offset(outward);
            var state=mc.world.getBlockState(neighbor);
            if(state.isAir()||state.isReplaceable()||!state.getFluidState().isEmpty())continue;
            var shape=state.getOutlineShape(mc.world,neighbor);
            if(shape.isEmpty())continue;
            Direction face=outward.getOpposite();
            var bounds=shape.getBoundingBox().offset(neighbor);
            Vec3d point=new Vec3d(face==Direction.WEST?bounds.minX:face==Direction.EAST?bounds.maxX:(bounds.minX+bounds.maxX)/2,
                    face==Direction.DOWN?bounds.minY:face==Direction.UP?bounds.maxY:(bounds.minY+bounds.maxY)/2,
                    face==Direction.NORTH?bounds.minZ:face==Direction.SOUTH?bounds.maxZ:(bounds.minZ+bounds.maxZ)/2);
            var ray=mc.world.raycast(new net.minecraft.world.RaycastContext(eye,
                    point.add(outward.getOffsetX()*.002,outward.getOffsetY()*.002,outward.getOffsetZ()*.002),
                    net.minecraft.world.RaycastContext.ShapeType.OUTLINE,
                    net.minecraft.world.RaycastContext.FluidHandling.NONE,mc.player));
            if(ray instanceof BlockHitResult hit&&hit.getType()==HitResult.Type.BLOCK
                    &&hit.getBlockPos().equals(neighbor)&&hit.getSide()==face)return point;
        }
        return null;
    }

    private static Vec3d bridgeFace(BlockPos base,Direction direction){
        return Vec3d.ofCenter(base).add(direction.getOffsetX()*.5,0,direction.getOffsetZ()*.5);
    }

    /** True when an ordinary right click on this visible face produces the
     * exact bridge cell. This also accepts the top of lower terrain, avoiding
     * pointless side-face retries where the world already supplies a better
     * vanilla support face. */
    private static boolean placesAt(BlockHitResult hit,BlockPos destination){
        return hit.getType()==HitResult.Type.BLOCK
                &&hit.getBlockPos().offset(hit.getSide()).equals(destination);
    }

    /** Aim inside the visible side at the player's perpendicular coordinate.
     * This tolerates normal sub-pixel movement while remaining a real vanilla
     * block-face interaction rather than a packet placement. */
    private Vec3d bridgeFaceForPlayer(BlockPos base,Direction direction){
        // Look a short distance through the plane. A target exactly on the
        // block corner is numerically ambiguous and Minecraft commonly
        // resolves it as the top face, which cannot place the bridge block.
        // Move the aim point just *inside* the supporting block.  Moving it in
        // the travel direction puts it in the empty destination cell; from an
        // overhanging eye position the ray then ends before ever crossing the
        // support face and Minecraft reports MISS forever.
        Vec3d center=bridgeFace(base,direction).add(
                -direction.getOffsetX()*.04,0,-direction.getOffsetZ()*.04);
        if(mc.player==null)return center;
        if(direction.getAxis()==Direction.Axis.X){
            double z=Math.max(base.getZ()+.20,Math.min(base.getZ()+.80,mc.player.getZ()));
            return new Vec3d(center.x,base.getY()+.46,z);
        }
        double x=Math.max(base.getX()+.20,Math.min(base.getX()+.80,mc.player.getX()));
        return new Vec3d(x,base.getY()+.46,center.z);
    }

    /** Drives toward a world-space Vec3 direction. Looking back therefore uses
     * vanilla's backward key, exactly like a normal crouch bridge. */
    private void driveWorld(double dx,double dz){
        double length=Math.max(1.0e-4,Math.hypot(dx,dz));
        double nx=dx/length,nz=dz/length,yaw=Math.toRadians(mc.player.getYaw());
        double ahead=nx*-Math.sin(yaw)+nz*Math.cos(yaw);
        double left=nx*Math.cos(yaw)+nz*Math.sin(yaw);
        setMove("frost-reach-forward",mc.options.forwardKey,ahead>.36);
        setMove("frost-reach-back",mc.options.backKey,ahead<-.36);
        setMove("frost-reach-left",mc.options.leftKey,left>.36);
        setMove("frost-reach-right",mc.options.rightKey,left<-.36);
    }

    private void setMove(String owner,net.minecraft.client.option.KeyBinding key,boolean down){
        if(down)PvpInputManager.holdKey(owner,key);else PvpInputManager.release(owner);
    }

    private void haltHorizontal(){
        PvpInputManager.release("frost-reach-forward");
        PvpInputManager.release("frost-reach-back");
        PvpInputManager.release("frost-reach-left");
        PvpInputManager.release("frost-reach-right");
    }

    /** Fast, bounded camera motion: purposeful enough to start immediately,
     * while avoiding the impossible single-tick snaps that caused spinning. */
    private void turnToward(Vec3d point, float maxYaw, float maxPitch) {
        turnToward(point, maxYaw, maxPitch, null);
    }

    private void turnToward(Vec3d point, float maxYaw, float maxPitch, Float forcedPitch) {
        var player = mc.player;
        if (player == null || point == null) return;
        var look = PlacementLook.at(player.getEyePos(), point);
        if (look == null) return;
        float desiredYaw = (float) look.yaw();
        float desiredPitch = forcedPitch == null ? (float) look.pitch() : forcedPitch;
        float yawStep = MathHelper.clamp(MathHelper.wrapDegrees(desiredYaw - player.getYaw()), -maxYaw, maxYaw);
        float pitchStep = MathHelper.clamp(desiredPitch - player.getPitch(), -maxPitch, maxPitch);
        player.setYaw(MathHelper.wrapDegrees(player.getYaw() + yawStep));
        player.setPitch(MathHelper.clamp(player.getPitch() + pitchStep, -90.0f, 90.0f));
    }

    private static Direction directionFrom(BlockPos from, BlockPos to, Direction fallback) {
        int dx=to.getX()-from.getX(), dz=to.getZ()-from.getZ();
        if(Math.abs(dx)>=Math.abs(dz)&&dx!=0)return dx>0?Direction.EAST:Direction.WEST;
        if(dz!=0)return dz>0?Direction.SOUTH:Direction.NORTH;
        return fallback;
    }

    /** The horizontal direction with the most open air ahead, or null when walled in. */
    private Direction mostOpen(BlockPos base) {
        Direction best = null; int bestOpen = 0;
        for (Direction d : Direction.Type.HORIZONTAL) {
            if (d == bridgeDir) continue;
            BlockPos cell = base.offset(d);
            int open = 0;
            for (int i = 0; i < 3; i++) {
                if (!mc.world.getBlockState(cell.offset(d, i)).isAir()) break;
                open++;
            }
            if (open > bestOpen) { bestOpen = open; best = d; }
        }
        return best;
    }

    /** How far past the face of the support block the body hangs. */
    private double overhang(BlockPos base, Direction dir) {
        double at = dir.getAxis() == Direction.Axis.X ? mc.player.getX() : mc.player.getZ();
        boolean positive = dir.getOffsetX() + dir.getOffsetZ() > 0;
        // Measure the body's centre from the block centre toward the selected
        // edge. The previous face-plane measurement could only become positive
        // after the centre had left the block, something vanilla sneak prevents.
        // That made a stationary crouching player hold backwards forever.
        double center = (dir.getOffsetX() != 0 ? base.getX() : base.getZ()) + .5;
        return (at - center) * (positive ? 1 : -1);
    }

    /** True when some pitch can put the crosshair on the support block's side face. */
    private static boolean faceInView(double overhang, double eyeAboveTop) {
        if (overhang <= 0.0) return false;
        return overhang * MAX_BRIDGE_SLOPE > eyeAboveTop;
    }

    /** Selects the hotbar slot holding the preferred stack, else any full-cube block. */
    private boolean selectBlock(ItemStack preferred) {
        var inv = mc.player.getInventory();
        if (preferred != null && !preferred.isEmpty()) {
            for (int i = 0; i < 9; i++) {
                var s = inv.getStack(i);
                if (s.isOf(preferred.getItem())) { if (inv.getSelectedSlot() != i) inv.setSelectedSlot(i); return true; }
            }
            // A requested helper is intentional: production buys dirt and the
            // creative acceptance run supplies dirt. Falling through to an
            // arbitrary schematic block silently consumed build materials as
            // scaffolding and made the support lane look like random building.
            if(mc.player.isCreative()&&mc.interactionManager!=null){
                ItemStack supplied=preferred.copy();
                supplied.setCount(supplied.getMaxCount());
                int slot=mc.player.getInventory().getSelectedSlot();
                mc.interactionManager.clickCreativeStack(supplied,36+slot);
                mc.player.getInventory().setStack(slot,supplied.copy());
                return true;
            }
            return false;
        }
        for (int i = 0; i < 9; i++) {
            var s = inv.getStack(i);
            if (s.getItem() instanceof BlockItem bi && !isShulker(bi)) {
                var block = bi.getBlock();
                var shape = block.getDefaultState().getCollisionShape(mc.world, BlockPos.ORIGIN);
                if (!shape.isEmpty() && shape.getMax(net.minecraft.util.math.Direction.Axis.Y) >= 0.99) {
                    if (inv.getSelectedSlot() != i) inv.setSelectedSlot(i);
                    return true;
                }
            }
        }
        if(mc.player.isCreative()&&mc.interactionManager!=null){
            ItemStack supplied=preferred!=null&&!preferred.isEmpty()?preferred.copy():new ItemStack(Items.DIRT);
            supplied.setCount(supplied.getMaxCount());
            int slot=mc.player.getInventory().getSelectedSlot();
            mc.interactionManager.clickCreativeStack(supplied,36+slot);
            mc.player.getInventory().setStack(slot,supplied.copy());
            return true;
        }
        return false;
    }

    private static boolean isShulker(BlockItem item) {
        return item.getBlock() instanceof net.minecraft.block.ShulkerBoxBlock;
    }

    private boolean isSolid(BlockPos pos) {
        if(pos==null)return false;
        var state = mc.world.getBlockState(pos);
        var shape = state.getCollisionShape(mc.world, pos);
        return !shape.isEmpty() && shape.getMax(Direction.Axis.Y) >= 0.99;
    }

    /** Actual collision surface carrying the player's feet, including slabs. */
    private BlockPos supportUnderPlayer(){
        if(mc.player==null||mc.world==null)return null;
        int fx=MathHelper.floor(mc.player.getX()),fz=MathHelper.floor(mc.player.getZ());
        int top=MathHelper.floor(mc.player.getY()+.05);
        for(int y=top;y>=top-3;y--){
            BlockPos pos=new BlockPos(fx,y,fz);
            var shape=mc.world.getBlockState(pos).getCollisionShape(mc.world,pos);
            if(shape.isEmpty())continue;
            double surface=y+shape.getMax(Direction.Axis.Y);
            if(Math.abs(mc.player.getY()-surface)<=.16)return pos;
        }
        return null;
    }

    /** Finds footing under any part of the player box for edge/slab positions. */
    private BlockPos nearestSupport(){
        var box=mc.player.getBoundingBox();
        int y=MathHelper.floor(mc.player.getY());
        BlockPos best=null;double bestDistance=Double.MAX_VALUE;
        for(int x=MathHelper.floor(box.minX-.05);x<=MathHelper.floor(box.maxX+.05);x++)
            for(int z=MathHelper.floor(box.minZ-.05);z<=MathHelper.floor(box.maxZ+.05);z++)
                for(int sy=y;sy>=y-3;sy--){
                    BlockPos pos=new BlockPos(x,sy,z);var shape=mc.world.getBlockState(pos).getCollisionShape(mc.world,pos);
                    if(shape.isEmpty())continue;double surface=sy+shape.getMax(Direction.Axis.Y);
                    if(Math.abs(mc.player.getY()-surface)>.18)continue;
                    double distance=pos.getSquaredDistance(mc.player.getBlockPos());
                    if(distance<bestDistance){best=pos;bestDistance=distance;}
                }
        return best;
    }

    /** Finds the first load-bearing block below the player's current water
     * column. The small horizontal search tolerates currents moving the body
     * across a block boundary while descending. */
    private BlockPos seabedBelow(){
        if(mc.player==null||mc.world==null)return null;
        int px=MathHelper.floor(mc.player.getX()),pz=MathHelper.floor(mc.player.getZ());
        int start=MathHelper.floor(mc.player.getY());
        int bottom=mc.world.getBottomY();
        BlockPos best=null;double bestDistance=Double.MAX_VALUE;
        for(int radius=0;radius<=2;radius++){
            for(int x=px-radius;x<=px+radius;x++)for(int z=pz-radius;z<=pz+radius;z++){
                if(radius>0&&Math.abs(x-px)<radius&&Math.abs(z-pz)<radius)continue;
                for(int y=start;y>=bottom;y--){
                    BlockPos pos=new BlockPos(x,y,z);
                    if(!isSolid(pos))continue;
                    var above=mc.world.getBlockState(pos.up());
                    if(!above.getCollisionShape(mc.world,pos.up()).isEmpty())break;
                    double distance=pos.getSquaredDistance(mc.player.getBlockPos());
                    if(distance<bestDistance){best=pos.toImmutable();bestDistance=distance;}
                    break;
                }
            }
            if(best!=null)return best;
        }
        return null;
    }

    /** Preferred climb/bridge stack: the plan's own block for this spot, else dirt. */
    public static ItemStack preferredStack(boolean planWantsHere) {
        return planWantsHere ? ItemStack.EMPTY : new ItemStack(Items.DIRT);
    }
}
