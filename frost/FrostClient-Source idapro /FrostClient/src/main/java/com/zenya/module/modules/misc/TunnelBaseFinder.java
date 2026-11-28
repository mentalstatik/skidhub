package com.zenya.module.modules.misc;

import com.zenya.module.Category;
import com.zenya.module.ModuleManager;
import com.zenya.module.modules.smps.ChunkSearchProvider;
import com.zenya.setting.OptionMultiSelectSetting;
import com.zenya.setting.OptionEntry;
import com.zenya.module.Module;
import com.zenya.module.modules.common.ClientModuleTools;
import com.zenya.setting.Setting;
import com.zenya.utils.RenderUtils;
import com.zenya.utils.InventoryUtils;
import com.zenya.utils.PvpInputManager;
import com.zenya.utils.schematic.AuctionSession;
import java.awt.Color;
import java.util.HashSet;
import java.util.HashMap;
import java.util.Map;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.block.entity.MobSpawnerBlockEntity;
import java.util.Random;
import java.util.Set;
import net.minecraft.util.Hand;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.text.Text;
import net.minecraft.entity.Entity;
import net.minecraft.world.World;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.block.Blocks;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3d;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.s2c.play.EntityStatusS2CPacket;
import net.minecraft.world.chunk.WorldChunk;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.HitResult;
import net.minecraft.client.render.Camera;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.registry.Registries;
import net.minecraft.world.RaycastContext;

/** Center-only 3x3 mining with held vanilla input and bounded lateral route planning. */
public final class TunnelBaseFinder extends Module {
    private static final String MINING_INPUT_OWNER="tunnel-base-finder";
    private static final String MOVE_INPUT_OWNER="tunnel-base-finder-move";
    private final com.zenya.setting.ModeSetting miningMode=new com.zenya.setting.ModeSetting("Mining Mode","3x3 Drill","3x3 Drill","1x1 Crawl");
    private boolean activeCrawlMode;
    private final com.zenya.setting.ModeSetting serverMode=new com.zenya.setting.ModeSetting("Server Mode","Any Server","Any Server","Donut");
    private final com.zenya.utils.TunnelSeedPreview seedPreview=new com.zenya.utils.TunnelSeedPreview();
    private boolean seedActive;
    private final Setting<Integer> minY=new Setting<>("Min Y",-60,-64,319);
    private final Setting<Integer> maxY=new Setting<>("Max Y",0,-64,319);
    private final Setting<Boolean> onlyUnderYZero=new Setting<>("Only Detect Under Y Level 0",false);
    private final Setting<Integer> storageThreshold=new Setting<>("Storage Threshold",8,1,500);
    private final Setting<Integer> baseBlockThreshold=new Setting<>("Base Block Threshold",32,3,500);
    private final com.zenya.utils.TunnelLeadScanner leadScanner=new com.zenya.utils.TunnelLeadScanner();
    private BlockPos investigationTarget;
    private int investigationUntil;
    private final Map<com.zenya.utils.TunnelBaseSignals.Cell,Integer> investigated=new HashMap<>();
    private final Map<com.zenya.utils.TunnelBaseSignals.Cell,Integer> rejectedRaids=new HashMap<>();
    private List<BlockPos> planningPreview=List.of();
    private final Setting<Integer> maxRaidChance=new Setting<>("Max Raid Chance",30,0,100);
    private final Setting<Integer> hazardRange=new Setting<>("Hazard Scan",12,6,24);
    private final Setting<Boolean> autoPickaxe=new Setting<>("Auto Pickaxe",true);
    private final Setting<Boolean> autoMend=new Setting<>("Auto Mend Pickaxe",true);
    private final Setting<Boolean> routeLine=new Setting<>("Route Line",true);
    private final Setting<Boolean> dangerZones=new Setting<>("Danger Areas",true);
    private final Setting<Boolean> disconnectOnTotem=new Setting<>("Disconnect On Last Totem",true);
    private final Setting<Boolean> disconnectOnPlayer=new Setting<>("Disconnect On Player In Chunk",true);
    private final Setting<Boolean> autoRestock=new Setting<>("Auto Buy Supplies",true);
    private final Setting<Boolean> mineFinderAreas=new Setting<>("Mine Through Sus Areas",false);
    private boolean routingFinderAreas;
    private final Set<Module> startedFinders=new HashSet<>();
    private ChunkPos finderTarget;
    private final Set<ChunkPos> finderAreas=new HashSet<>();
    private final Set<ChunkPos> visitedFinderChunks=new HashSet<>();
    private final Map<ChunkPos,Integer> deferredFinderChunks=new HashMap<>();
    private final AuctionSession supplyAuction=new AuctionSession(message->status("Restock: "+message));
    private final Set<ChunkPos> scannedChunks=new HashSet<>();
    private final Random random=new Random();
    private int direction,initialDirection,routeOriginX,routeOriginZ;
    private int sessionTicks,storageScanCooldown,restockCooldown,lastKnownTotems,totemEquipCooldown,statusCooldown;
    private int actionDelay,mendTicks;
    private int savedPickaxeSlot=-1,savedXpSlot=-1,savedFoodSlot=-1,foodInventorySlot=-1;
    private boolean mending,eating,found;
    private int eatingTicks,eatRetryCooldown;
    private List<BlockPos> projectedRoute=List.of();
    private List<DangerCell> dangerCells=List.of();
    private List<com.zenya.utils.HazardAreaOutline.Edge> dangerOutline=List.of();
    private int steeringSide, turnDirection=-1;
    private final com.zenya.utils.TunnelTurnProfile turnProfile=new com.zenya.utils.TunnelTurnProfile(random);
    private final com.zenya.utils.TunnelHeadMotion headMotion=new com.zenya.utils.TunnelHeadMotion(random);
    private int traveledBlocks, nextSidePassage;
    private BlockPos sidePassageTarget;
    private final Map<BlockPos,Integer> footObstacles=new HashMap<>();
    private int hopTicks,walkHabitTicks,nextWalkHabit;
    private BlockPos hopLanding;
    private int toolDiagnosticTick=-1000;
    private record DangerCell(int x,int z,int severity) {}
    private static final int[][] DIRS={{0,1},{-1,0},{0,-1},{1,0}};
    private static TunnelBaseFinder frameInstance;
    private final com.zenya.utils.FrameTurn frameTurn=new com.zenya.utils.FrameTurn();
    public static void updateFrameTurn() {
        if(frameInstance!=null) frameInstance.frameTurn.frame(frameInstance.isEnabled() && !frameInstance.found && !frameInstance.mending);
    }

    private com.zenya.utils.TunnelRoutePlanner search;
    private int routeY, replanTicks;
    private boolean attackHeld;
    private String lastState = "";

    public TunnelBaseFinder() {
        super("Tunnel Base Finder", Category.SMPS);
        frameInstance=this;
        setDescription("Mines with a 3x3 drill or a regular pickaxe in a 1x1 crawl tunnel. Crawl mode requires entering the tunnel in crawling pose and avoids larger openings.");
        addSetting(miningMode); addSetting(serverMode); addSetting(minY); addSetting(maxY); addSetting(onlyUnderYZero);
        addSetting(storageThreshold); addSetting(baseBlockThreshold); addSetting(maxRaidChance); addSetting(hazardRange);
        addSetting(autoPickaxe); addSetting(autoMend); addSetting(autoRestock);
        addSetting(routeLine); addSetting(dangerZones); addSetting(disconnectOnTotem);
        addSetting(disconnectOnPlayer); addSetting(mineFinderAreas);
    }

    @Override public void onEnable() {
        headMotion.reset(0);
        seedPreview.clear();seedActive=false;
        leadScanner.clear(); investigated.clear(); rejectedRaids.clear(); investigationTarget=null; planningPreview=List.of();
        activeCrawlMode=crawlMode();
        releaseKeys(); found=false; sessionTicks=0; storageScanCooldown=0; turnDirection=-1; steeringSide=0; dangerOutline=List.of();
        finderAreas.clear(); footObstacles.clear(); hopTicks=walkHabitTicks=0; hopLanding=null; nextWalkHabit=200+random.nextInt(400);
        traveledBlocks=0; nextSidePassage=60+random.nextInt(81); sidePassageTarget=null;
        direction=directionForYaw(mc.player==null?0:mc.player.getYaw()); initialDirection=direction;
        routeY=mc.player==null?0:mc.player.getBlockY();
        routeOriginX=mc.player==null?0:mc.player.getBlockX();
        routeOriginZ=mc.player==null?0:mc.player.getBlockZ();
        search=null; projectedRoute=List.of(); replanTicks=0; finderTarget=null;
        scannedChunks.clear(); deferredFinderChunks.clear(); dangerCells=List.of(); lastState="";
        restockCooldown=0; totemEquipCooldown=0; eatRetryCooldown=0;
        mending=false; eating=false; savedPickaxeSlot=savedXpSlot=savedFoodSlot=foodInventorySlot=-1;
        supplyAuction.cancel(); lastKnownTotems=mc.player==null?0:totemCount();
        status(crawlMode()?"Started: 1x1 crawl strip mine; preserving the roof and avoiding larger openings.":"Started: continuous center mining; lateral hazard avoidance.");
    }
    @Override public void onDisable() {
        stopOwnedFinders();
        seedPreview.clear();seedActive=false;
        leadScanner.clear(); investigationTarget=null; planningPreview=List.of();
        restoreHeldItems(); restoreFood(); supplyAuction.cancel(); releaseKeys();
        projectedRoute=List.of(); dangerCells=List.of(); search=null; scannedChunks.clear();
    }
    @Override public void onWorldChange() { onDisable(); supplyAuction.clearOwed(); visitedFinderChunks.clear(); found=false; }

    @Override public void onTick() {
        if(mc.player==null || mc.world==null || mc.interactionManager==null || found) { releaseKeys(); return; }
        if(activeCrawlMode!=crawlMode()) {
            releaseKeys(); search=null; projectedRoute=List.of(); footObstacles.clear();
            hopTicks=0; hopLanding=null; sidePassageTarget=null; replanTicks=0;
            routeY=mc.player.getBlockY(); activeCrawlMode=crawlMode();
        }
        ++sessionTicks;
        if(sessionTicks%20==1 || routingFinderAreas!=mineFinderAreas.getValue()) updateFinderTarget();
        boolean wantSeed=serverMode.is("Donut")&&mc.world.getRegistryKey().equals(World.OVERWORLD);
        if(wantSeed!=seedActive){seedPreview.clear();seedActive=wantSeed;
            if(seedActive)status("Donut seed preview: dashed purple is unverified terrain; solid cyan follows loaded blocks only.");}
        if(seedActive)seedPreview.tick(mc.player.getBlockX(),mc.player.getBlockY(),mc.player.getBlockZ(),initialDirection);
        if(sessionTicks%100==1) com.zenya.ZenyaClient.LOGGER.info(
                "[Tunnel] state={} pos={} direction={} attack={} routeSteps={} planning={} screen={}",
                lastState,mc.player.getBlockPos(),direction,attackHeld,projectedRoute.size(),search!=null,
                mc.currentScreen==null?"none":mc.currentScreen.getClass().getSimpleName());
        if(statusCooldown>0) --statusCooldown;
        if(restockCooldown>0) --restockCooldown;
        if(totemEquipCooldown>0) --totemEquipCooldown;
        if(eatRetryCooldown>0) --eatRetryCooldown;
        if(emergencyDisconnect()) return;
        lastKnownTotems=totemCount();
        if(supplyAuction.state()!=AuctionSession.State.IDLE) {
            releaseKeys(); supplyAuction.tick();
            if(supplyAuction.state()==AuctionSession.State.DONE || supplyAuction.state()==AuctionSession.State.FAILED) {
                restockCooldown=supplyAuction.state()==AuctionSession.State.FAILED?300:200;
                supplyAuction.cancel();
            }
            return;
        }
        if(mc.currentScreen!=null) { releaseKeys(); return; }
        if(disconnectOnPlayer.getValue() && hasPlayerInCurrentChunk()) {
            releaseKeys(); found=true; ClientModuleTools.disconnect("Tunnel Base Finder: player in your chunk"); return;
        }
        leadScanner.tick(ClientModuleTools.viewDistanceChunks(),onlyUnderYZero.getValue());
        scanStorage(); if(found) return;
        if(sessionTicks%20==1) updateDangerZones();
        if(mending) { tickMending(); return; }
        if(!eating && equipTotem()) return;
        if(handleHunger()) return;
        if(autoPickaxe.getValue() && !ensurePickaxe()) { logToolInventory(); stopWithReason("No usable pickaxe in inventory or offhand."); return; }
        if(autoMend.getValue() && shouldMend()) {
            if(!hasMending(mc.player.getMainHandStack())) { stopWithReason("Pickaxe nearly broken and has no Mending; equip a repaired pickaxe."); return; }
            if(beginMending()) return;
            if(autoRestock.getValue() && beginSupplyRestock()) return;
            stopWithReason("Pickaxe nearly broken; waiting for XP or another pickaxe."); return;
        }
        if(autoRestock.getValue() && sessionTicks>200 && beginSupplyRestock()) return;
        int y=mc.player.getBlockY();
        if(y<Math.min(minY.getValue(),maxY.getValue()) || y>Math.max(minY.getValue(),maxY.getValue())) {
            stopWithReason("Outside configured Y range."); return;
        }
        if(crawlMode() && !crawlReady()) {
            stopWithReason("1x1 Crawl: enter a one-block-high tunnel in crawling pose before mining."); return;
        }
        if(hopTicks>0) {
            --hopTicks;
            if(mc.player.isOnGround() && mc.player.getBlockY()==routeY && hopLanding!=null
                    && mc.player.getBlockPos().getSquaredDistance(hopLanding)<=1) { hopTicks=0; hopLanding=null; }
        }
        if(y!=routeY && hopTicks==0 && mc.player.isOnGround()) { routeY=y; projectedRoute=List.of(); search=null; }
        footObstacles.entrySet().removeIf(e->e.getValue()<sessionTicks || mc.world.getBlockState(e.getKey()).isAir());
        if(!crawlMode() && projectedRoute.size()>1 && hopTicks==0) {
            BlockPos step=projectedRoute.get(1);
            int stepDirection=directionTo(projectedRoute.getFirst(),step);
            if(stepDirection>=0 && !mc.world.getBlockState(step).isAir() && mc.world.getBlockState(step.up()).isAir()) {
                BlockPos takeoff=step.add(-DIRS[stepDirection][0],0,-DIRS[stepDirection][1]);
                boolean alignedHop=Math.abs(wrapDegrees(stepDirection*90f-mc.player.getYaw()))<5f;
                BlockPos landing=step.add(DIRS[stepDirection][0],0,DIRS[stepDirection][1]);
                boolean clearHop=com.zenya.utils.TunnelMiningSafety.canHop(this::terrainBlock,
                        takeoff.getX(),routeY,takeoff.getZ(),stepDirection)
                        && projectedRoute.size()>2 && projectedRoute.get(2).equals(landing);
                double lateral=Math.abs((mc.player.getX()-takeoff.getX()-.5)*DIRS[stepDirection][1]
                        -(mc.player.getZ()-takeoff.getZ()-.5)*DIRS[stepDirection][0]);
                if(clearHop) {
                    // Being mid-turn does not make a valid hop impossible. Align and approach first.
                    if(alignedHop && lateral<.2 && mc.player.isOnGround()
                            && new Vec3d(mc.player.getX(),mc.player.getY(),mc.player.getZ()).squaredDistanceTo(Vec3d.ofCenter(takeoff).add(0,-.5,0))<.5) {
                        hopTicks=30; hopLanding=landing;
                        PvpInputManager.tapKey(MOVE_INPUT_OWNER+"-hop",mc.options.jumpKey,1);
                    }
                } else {
                    footObstacles.put(step,sessionTicks+160); projectedRoute=List.of(); search=null; replanTicks=0; sidePassageTarget=null;
                }
            }
        }
        tickRoute();
        if(projectedRoute.size()<2) { stopWithReason("No safe loaded lateral passage; searching without disconnecting."); return; }
        BlockPos next=projectedRoute.get(1);
        int d=directionTo(projectedRoute.getFirst(),next);
        if(d<0 || terrainCost(next,d,false)<0) {
            projectedRoute=List.of(); search=null; replanTicks=0; releaseKeys(); return;
        }
        direction=d;
        // Keep a level center hit. Smooth acceleration is frame-based, without random look-away actions.
        if(turnDirection!=d) {
            // Sample a new smooth profile for this turn, including acceleration and settling.
            float angle=Math.abs(wrapDegrees(d*90f-mc.player.getYaw()));
            turnProfile.begin(angle,crawlMode());
            turnDirection=d;
        }
        double centerError=(next.getX()+.5-mc.player.getX())*DIRS[d][1]
                -(next.getZ()+.5-mc.player.getZ())*DIRS[d][0];
        float correction=(float)Math.max(-1.2,Math.min(1.2,-Math.toDegrees(Math.atan2(centerError,5.0))));
        var motion=turnProfile.sample(Math.abs(wrapDegrees(d*90f+correction-mc.player.getYaw())));
        var micro=headMotion.sample(sessionTicks,crawlMode(),hopTicks==0&&mc.player.isOnGround()
                &&Math.abs(wrapDegrees(d*90f-mc.player.getYaw()))<2.5f&&safeCrosshair(next,d));
        frameTurn.target(d*90f+correction+micro.yaw(),hopTicks>0?-2.5f:motion.pitch()+micro.pitch(),motion.limit(),motion.response(),motion.acceleration());
        boolean aligned=Math.abs(wrapDegrees(d*90f-mc.player.getYaw()))<4f && Math.abs(mc.player.getPitch())<4f;
        boolean blockUnderCrosshair=mc.crosshairTarget instanceof BlockHitResult hit && hit.getType()==HitResult.Type.BLOCK;
        // Keep the physical attack binding held through a turn or a temporary ray miss.
        // Only an unsafe hit, entity, hop or an actual task interruption releases it.
        setAttack(hopTicks==0 && safeCrosshair(next,d));
        if(!aligned) {
            // Keep moving through an open, verified turn, using the actual camera yaw.
            // Never push diagonally through an unmined corner just to imitate motion.
            steeringSide=0;
            PvpInputManager.release(MOVE_INPUT_OWNER+"-left");
            PvpInputManager.release(MOVE_INPUT_OWNER+"-right");
            PvpInputManager.release(MOVE_INPUT_OWNER+"-sprint");
            double yaw=Math.toRadians(mc.player.getYaw());
            double mx=-Math.sin(yaw)*.24,mz=Math.cos(yaw)*.24;
            BlockPos destination=BlockPos.ofFloored(mc.player.getX()+mx,routeY,mc.player.getZ()+mz);
            boolean onRoute=destination.equals(projectedRoute.getFirst())||destination.equals(next);
            boolean toward=mx*(next.getX()+.5-mc.player.getX())+mz*(next.getZ()+.5-mc.player.getZ())>.01;
            // Vanilla collision stops forward motion at the block being mined. In crawl mode
            // a solid, safe route block need not already be air before we hold forward.
            if(onRoute&&toward&&safeMovement(mx,mz))
                PvpInputManager.holdKey(MOVE_INPUT_OWNER,mc.options.forwardKey);
            else PvpInputManager.release(MOVE_INPUT_OWNER);
            return;
        }
        // Use normal key bindings; do not force movement in KeyboardInputMixin.
        double dx=next.getX()+.5-mc.player.getX(), dz=next.getZ()+.5-mc.player.getZ();
        double ahead=dx*DIRS[d][0]+dz*DIRS[d][1];
        double lateral=dx*DIRS[d][1]-dz*DIRS[d][0];
        // Hysteresis keeps one gentle correction held until centered, instead of tapping every tick.
        int desiredSide=steeringSide;
        if(Math.abs(lateral)<.07 || steeringSide*Math.signum(lateral)<0) desiredSide=0;
        if(Math.abs(lateral)>.18) desiredSide=lateral>0?1:-1;
        if(desiredSide!=0 && !safeMovement(DIRS[d][1]*desiredSide*.35,-DIRS[d][0]*desiredSide*.35)) desiredSide=0;
        if(desiredSide!=steeringSide) {
            PvpInputManager.release(MOVE_INPUT_OWNER+"-left");
            PvpInputManager.release(MOVE_INPUT_OWNER+"-right");
            steeringSide=desiredSide;
        }
        if(steeringSide!=0) PvpInputManager.holdKey(MOVE_INPUT_OWNER+(steeringSide>0?"-left":"-right"),
                steeringSide>0?mc.options.leftKey:mc.options.rightKey);
        if(--nextWalkHabit<=0 && hopTicks==0 && attackHeld && blockUnderCrosshair) {
            walkHabitTicks=2+random.nextInt(4); nextWalkHabit=160+random.nextInt(441);
        }
        boolean plantFeet=false; // No artificial pauses during an otherwise safe continuous mine.
        if(walkHabitTicks>0) --walkHabitTicks;
        if(!plantFeet && ahead>.10 && safeMovement(DIRS[d][0]*.45,DIRS[d][1]*.45)) PvpInputManager.holdKey(MOVE_INPUT_OWNER,mc.options.forwardKey);
        else PvpInputManager.release(MOVE_INPUT_OWNER);
        // Sprint only in an already open corridor, away from a turn or hazard boundary.
        boolean open=mc.world.getBlockState(next).isAir() && mc.world.getBlockState(next.up()).isAir();
        if(!crawlMode() && !plantFeet && hopTicks==0 && open && projectedRoute.size()>4 && directionTo(next,projectedRoute.get(2))==d)
            PvpInputManager.holdKey(MOVE_INPUT_OWNER+"-sprint",mc.options.sprintKey);
        else PvpInputManager.release(MOVE_INPUT_OWNER+"-sprint");
        lastState="Mining";
    }

    private boolean crawlMode() { return miningMode.is("1x1 Crawl"); }
    private boolean openBodySweep(double dx,double dz) {
        for(double fraction:new double[]{.5,1})for(double x:new double[]{-.29,.29})for(double z:new double[]{-.29,.29})
            for(int h=0;h<=(crawlMode()?0:1);h++){
                BlockPos p=BlockPos.ofFloored(mc.player.getX()+dx*fraction+x,routeY+h,mc.player.getZ()+dz*fraction+z);
                if(!mc.world.getBlockState(p).isAir())return false;
            }
        return true;
    }
    private boolean crawlReady() {
        return mc.player!=null && mc.player.getBoundingBox().getLengthY()<.9
                && com.zenya.utils.TunnelMiningSafety.crawlEnvelope(this::crawlTerrainBlock,
                        mc.player.getX(),routeY,mc.player.getZ());
    }
    private boolean safeMovement(double dx,double dz) {
        if(crawlMode()) return crawlReady() && com.zenya.utils.TunnelMiningSafety.crawlEnvelope(
                this::crawlTerrainBlock,mc.player.getX()+dx,routeY,mc.player.getZ()+dz);
        // Check the player's full width, not only the destination block's center.
        for(double cx:new double[]{-.29,.29}) for(double cz:new double[]{-.29,.29}) {
            int x=(int)Math.floor(mc.player.getX()+dx+cx), z=(int)Math.floor(mc.player.getZ()+dz+cz);
            var floor=terrainBlock(x,routeY-1,z);
            if(floor!=com.zenya.utils.TunnelMiningSafety.Block.SOLID
                    && floor!=com.zenya.utils.TunnelMiningSafety.Block.UNBREAKABLE
                    && floor!=com.zenya.utils.TunnelMiningSafety.Block.FALLING) return false;
            for(int y=routeY;y<=routeY+1;y++) {
                var block=terrainBlock(x,y,z);
                if(block==com.zenya.utils.TunnelMiningSafety.Block.FLUID || block==com.zenya.utils.TunnelMiningSafety.Block.UNKNOWN) return false;
            }
        }
        return true;
    }
    private boolean safeCrosshair(BlockPos next,int d) {
        if(mc.crosshairTarget instanceof net.minecraft.util.hit.EntityHitResult) return false;
        if(!(mc.crosshairTarget instanceof BlockHitResult hit) || hit.getType()!=HitResult.Type.BLOCK) return true;
        BlockPos block=hit.getBlockPos();
        if(crawlMode()) {
            // A corner block can be approached from either horizontal face while yaw changes.
            if(block.getY()!=routeY || hit.getSide().getAxis()==Direction.Axis.Y)return false;
            for(int i=1;i<Math.min(projectedRoute.size(),4);i++) {
                if(!projectedRoute.get(i).equals(block))continue;
                int step=directionTo(projectedRoute.get(i-1),block);
                return step>=0&&terrainCost(block,step,true)>=0;
            }
            return false;
        }
        Direction face=switch(d) { case 0->Direction.NORTH; case 1->Direction.EAST; case 2->Direction.SOUTH; default->Direction.WEST; };
        int centerHeight=crawlMode()?0:1;
        if(hit.getSide()!=face || block.getY()!=routeY+centerHeight) return false;
        boolean planned=false;
        for(int i=1;i<projectedRoute.size();i++) {
            if(directionTo(projectedRoute.get(i-1),projectedRoute.get(i))!=d) break;
            if(projectedRoute.get(i).equals(block.down(centerHeight))) { planned=true; break; }
        }
        return planned && terrainCost(block.down(centerHeight),d,true)>=0;
    }
    /** Revalidate immediately before vanilla consumes the held mouse/key state. */
    public static void guardVanillaInput() {
        TunnelBaseFinder f=frameInstance;
        if(f==null || !f.isEnabled() || mc.player==null || mc.world==null) return;
        if(mc.currentScreen!=null || f.found || f.projectedRoute.size()<2) { f.releaseKeys(); return; }
        if(f.activeCrawlMode!=f.crawlMode() || f.crawlMode() && !f.crawlReady()) { f.releaseKeys(); return; }
        BlockPos next=f.projectedRoute.get(1);
        int d=directionTo(f.projectedRoute.getFirst(),next);
        if(d<0 || f.terrainCost(next,d,false)<0) { f.releaseKeys(); f.projectedRoute=List.of(); f.search=null; return; }
        if(f.attackHeld && !f.safeCrosshair(next,d)) f.setAttack(false);
    }
    private void setAttack(boolean held) {
        if(held) PvpInputManager.holdMouse(MINING_INPUT_OWNER,PvpInputManager.MouseButton.ATTACK);
        else if(attackHeld) {
            PvpInputManager.release(MINING_INPUT_OWNER);
            if(mc.interactionManager!=null) mc.interactionManager.cancelBlockBreaking();
        }
        attackHeld=held;
    }
    public static boolean isHoldingMiningInput() {
        return frameInstance!=null && frameInstance.isEnabled() && frameInstance.attackHeld;
    }
    public static boolean shouldForceForwardInput() { return false; }
    private void stopWithReason(String reason) {
        releaseKeys();
        if(!reason.equals(lastState)) { status(reason); lastState=reason; }
    }
    private com.zenya.utils.TunnelRoutePlanner.Cell cell(BlockPos pos) {
        return new com.zenya.utils.TunnelRoutePlanner.Cell(pos.getX(),pos.getZ());
    }
    private static int directionTo(BlockPos from,BlockPos to) {
        for(int d=0;d<4;d++) if(to.equals(from.add(DIRS[d][0],0,DIRS[d][1]))) return d;
        return -1;
    }
    private void tickRoute() {
        BlockPos here=mc.player.getBlockPos();
        if(mineFinderAreas.getValue()){
            ChunkPos cp=mc.player.getChunkPos();
            if(finderAreas.contains(cp)&&com.zenya.utils.TunnelFinderNavigation.reachedChunkInterior(
                    mc.player.getX(),mc.player.getZ(),cp.x,cp.z)&&visitedFinderChunks.add(cp))updateFinderTarget();
        }
        // Consume waypoints at their center, so turning cannot cut across an unmined corner.
        while(projectedRoute.size()>1) {
            BlockPos next=projectedRoute.get(1);
            int stepDirection=directionTo(projectedRoute.getFirst(),next);
            if(stepDirection<0 || !com.zenya.utils.TunnelLocomotion.reached(mc.player.getX(),mc.player.getZ(),
                    next.getX(),next.getZ(),stepDirection)) break;
            projectedRoute=List.copyOf(projectedRoute.subList(1,projectedRoute.size()));
            traveledBlocks++;
        }
        if(!projectedRoute.isEmpty() && projectedRoute.getFirst().getSquaredDistance(here)>4) {
            projectedRoute=List.of(); search=null;
        }
        if(sidePassageTarget!=null && here.getSquaredDistance(sidePassageTarget)<=1) {
            sidePassageTarget=null; search=null; replanTicks=0;
        }
        // Bootstrap immediately in safe straight terrain. Searches then run alongside mining.
        if(projectedRoute.size()<2 && sidePassageTarget==null && finderTarget==null && investigationTarget==null) {
            ArrayList<BlockPos> straight=new ArrayList<>(); straight.add(here);
            BlockPos pos=here;
            for(int n=0;n<Math.max(12,hazardRange.getValue());n++) {
                pos=pos.add(DIRS[initialDirection][0],0,DIRS[initialDirection][1]);
                if(terrainCost(pos,initialDirection,false)<0) break;
                straight.add(pos);
            }
            projectedRoute=List.copyOf(straight);
        }
        if(search==null && --replanTicks<=0) {
            BlockPos origin=projectedRoute.size()>1?projectedRoute.getFirst():here;
            int gx=origin.getX()+DIRS[initialDirection][0]*160, gz=origin.getZ()+DIRS[initialDirection][1]*160;
            if(sidePassageTarget!=null) { gx=sidePassageTarget.getX(); gz=sidePassageTarget.getZ(); }
            if(finderTarget!=null) {
                gx=finderTarget.getCenterX();
                gz=finderTarget.getCenterZ();
            }
            if(investigationTarget!=null){gx=investigationTarget.getX();gz=investigationTarget.getZ();}
            int searchDirection=initialDirection;
            if(finderTarget!=null||investigationTarget!=null){
                var goal=com.zenya.utils.TunnelFinderNavigation.toward(origin.getX(),origin.getZ(),gx,gz);
                gx=goal.x();gz=goal.z();searchDirection=goal.direction();
            }
            final int planningY=routeY;
            search=new com.zenya.utils.TunnelRoutePlanner(cell(origin),new com.zenya.utils.TunnelRoutePlanner.Cell(gx,gz),searchDirection,
                    (p,d)->terrainCost(new BlockPos(p.x(),planningY,p.z()),d,false));
        }
        if(search==null) return;
        search.advance(96,2_000_000L);
        planningPreview=search.bestPath().stream().map(p->new BlockPos(p.x(),routeY,p.z())).toList();
        boolean completed=search.finished();
        if(!completed && projectedRoute.size()>=4) return;
        List<com.zenya.utils.TunnelRoutePlanner.Cell> result=completed?search.result():search.bestPath();
        BlockPos anchor=projectedRoute.size()>1?projectedRoute.getFirst():here;
        int index=result.indexOf(cell(anchor));
        if(index>=0 && index+1<result.size()) {
            List<BlockPos> route=result.subList(index,result.size()).stream().map(p->new BlockPos(p.x(),routeY,p.z())).toList();
            // A still-valid route owns the turn; do not flip directions on every new search.
            if(projectedRoute.size()<4 || projectedRoute.get(1).equals(route.get(1))
                    || completed&&finderTarget!=null&&investigationTarget==null) projectedRoute=route;
        }
        if(completed) {
            if(result.size()<2){
                sidePassageTarget=null;
                if(finderTarget!=null&&investigationTarget==null){
                    deferredFinderChunks.put(finderTarget,sessionTicks+200);finderTarget=null;updateFinderTarget();
                }
            }
            search=null; replanTicks=20;
        }
    }
    private int terrainCost(BlockPos pos,int d,boolean mining) {
        if(crawlMode()) return com.zenya.utils.TunnelMiningSafety.crawlCost(this::crawlTerrainBlock,pos.getX(),pos.getY(),pos.getZ(),d);
        if(footObstacles.containsKey(pos)) return -1;
        return com.zenya.utils.TunnelMiningSafety.cost(this::terrainBlock,pos.getX(),pos.getY(),pos.getZ(),d,mining);
    }
    private com.zenya.utils.TunnelMiningSafety.Block crawlTerrainBlock(int x,int y,int z) {
        var kind=terrainBlock(x,y,z);
        if(kind==com.zenya.utils.TunnelMiningSafety.Block.SOLID || kind==com.zenya.utils.TunnelMiningSafety.Block.UNBREAKABLE) {
            BlockPos p=new BlockPos(x,y,z); var state=mc.world.getBlockState(p);
            // A slab's top face alone does not guarantee a ceiling that keeps the player crawling.
            if(!state.isSideSolidFullSquare(mc.world,p,Direction.DOWN)
                    || !state.isSideSolidFullSquare(mc.world,p,Direction.UP))
                return com.zenya.utils.TunnelMiningSafety.Block.UNSUPPORTED;
        }
        return kind;
    }
    private com.zenya.utils.TunnelMiningSafety.Block terrainBlock(int x,int y,int z) {
        var unknown=com.zenya.utils.TunnelMiningSafety.Block.UNKNOWN;
        if(mc.world==null || y<mc.world.getBottomY() || y>=mc.world.getTopYInclusive()+1
                || !mc.world.getChunkManager().isChunkLoaded(x>>4,z>>4)) return unknown;
        BlockPos p=new BlockPos(x,y,z); var state=mc.world.getBlockState(p);
        // Do not destroy the farm/storage we are investigating, including the 3x3 footprint.
        if(leadScanner.family(state.getBlock())!=0 || state.hasBlockEntity())
            return com.zenya.utils.TunnelMiningSafety.Block.UNBREAKABLE;
        if(!state.getFluidState().isEmpty()) return com.zenya.utils.TunnelMiningSafety.Block.FLUID;
        if(state.isAir()) return com.zenya.utils.TunnelMiningSafety.Block.AIR;
        if(state.getBlock() instanceof net.minecraft.block.FallingBlock) return com.zenya.utils.TunnelMiningSafety.Block.FALLING;
        if(state.getHardness(mc.world,p)<0) return com.zenya.utils.TunnelMiningSafety.Block.UNBREAKABLE;
        if(!state.isSideSolidFullSquare(mc.world,p,Direction.UP)) return com.zenya.utils.TunnelMiningSafety.Block.UNSUPPORTED;
        return com.zenya.utils.TunnelMiningSafety.Block.SOLID;
    }
    private void updateDangerZones() {
        if(!dangerZones.getValue()) { dangerCells=List.of(); return; }
        ArrayList<DangerCell> cells=new ArrayList<>(); BlockPos here=mc.player.getBlockPos();
        // Small cells represent raw hazards; route safety additionally checks the full 3x3 footprint.
        for(int ahead=-3;ahead<=24;ahead++) for(int side=-12;side<=12;side++) {
            int x=here.getX()+DIRS[direction][0]*ahead+DIRS[direction][1]*side;
            int z=here.getZ()+DIRS[direction][1]*ahead-DIRS[direction][0]*side;
            if(!mc.world.getChunkManager().isChunkLoaded(x>>4,z>>4)) continue;
            int severity=0;
            for(int dy=-1;dy<=3;dy++) {
                var b=terrainBlock(x,routeY+dy,z);
                if(b==com.zenya.utils.TunnelMiningSafety.Block.FLUID) severity=3;
                else if(b==com.zenya.utils.TunnelMiningSafety.Block.FALLING) severity=Math.max(severity,1);
                else if(dy==-1 && b==com.zenya.utils.TunnelMiningSafety.Block.AIR) severity=Math.max(severity,2);
            }
            if(crawlMode() && terrainBlock(x,routeY+1,z)==com.zenya.utils.TunnelMiningSafety.Block.AIR) severity=Math.max(severity,2);
            if(severity>0) cells.add(new DangerCell(x,z,severity));
        }
        dangerCells=List.copyOf(cells);
        Map<com.zenya.utils.HazardAreaOutline.Cell,Integer> marked=new HashMap<>();
        for(DangerCell c:dangerCells) marked.put(new com.zenya.utils.HazardAreaOutline.Cell(c.x,c.z),c.severity);
        dangerOutline=com.zenya.utils.HazardAreaOutline.build(marked);
    }
    private void releaseKeys() {
        setAttack(false); frameTurn.reset(); releaseMovement();
        PvpInputManager.release(MOVE_INPUT_OWNER+"-hop");
    }
    private void releaseMovement() {
        steeringSide=0;
        PvpInputManager.release(MOVE_INPUT_OWNER);
        PvpInputManager.release(MOVE_INPUT_OWNER+"-left");
        PvpInputManager.release(MOVE_INPUT_OWNER+"-right");
        PvpInputManager.release(MOVE_INPUT_OWNER+"-sprint");
    }
    private boolean ensurePickaxe() {
        if(isPickaxe(mc.player.getMainHandStack())) return true;
        if(mc.player.currentScreenHandler!=mc.player.playerScreenHandler) return false;
        int selected=mc.player.getInventory().getSelectedSlot();
        if(isPickaxe(mc.player.getOffHandStack())) {
            releaseKeys(); swapWithOffhand(selected);
            return isPickaxe(mc.player.getMainHandStack());
        }
        for(int i=0;i<36;i++) if(isPickaxe(mc.player.getInventory().getStack(i))) {
            releaseKeys();
            if(i>=9) swapInventoryWithHotbar(i,selected); else InventoryUtils.setSelectedSlot(i);
            return isPickaxe(mc.player.getMainHandStack());
        }
        return false;
    }
    private void logToolInventory() {
        if(sessionTicks-toolDiagnosticTick<200) return;
        toolDiagnosticTick=sessionTicks;
        StringBuilder contents=new StringBuilder();
        for(int i=0;i<36;i++) {
            ItemStack stack=mc.player.getInventory().getStack(i);
            if(!stack.isEmpty()) contents.append(i).append(':').append(Registries.ITEM.getId(stack.getItem()))
                    .append(" x").append(stack.getCount()).append(';');
        }
        com.zenya.ZenyaClient.LOGGER.info("[Tunnel] tool selection failed selected={} offhand={} slots={}",
                mc.player.getInventory().getSelectedSlot(),Registries.ITEM.getId(mc.player.getOffHandStack().getItem()),contents);
    }
    private boolean hasMending(ItemStack stack) {
        return stack.getEnchantments().getEnchantments().stream()
                .anyMatch(e->e.matchesKey(net.minecraft.enchantment.Enchantments.MENDING));
    }
    private boolean beginSupplyRestock() {
        if(restockCooldown>0)return false;
        int food = supplyAuction.count(Items.GOLDEN_CARROT);
        int xp = supplyAuction.count(Items.EXPERIENCE_BOTTLE);

        int totems = totemCount();
        java.util.LinkedHashMap<net.minecraft.item.Item,Integer> needs = new java.util.LinkedHashMap<>();
        if (food < 16) needs.put(Items.GOLDEN_CARROT, 64 - food);
        if (autoMend.getValue() && xp < 16) needs.put(Items.EXPERIENCE_BOTTLE, 64 - xp);

        if (totems < 3) needs.put(Items.TOTEM_OF_UNDYING, 8 - totems);
        if (needs.isEmpty()) return false;
        releaseKeys();
        supplyAuction.beginAutomatic(needs, 40, 30);
        // Rank listings by the number of still-useful units they cover. This
        // makes a reasonably priced stack beat an apparently cheap singleton,
        // while AuctionSession keeps any surplus for the rest of the run.
        supplyAuction.valueAgainstPlan(needs);
        status("Restocking food, totems, and enabled route supplies.");
        return true;
    }

    private int totemCount(){
        if(mc.player==null)return 0;
        int total=mc.player.getOffHandStack().isOf(Items.TOTEM_OF_UNDYING)
                ?mc.player.getOffHandStack().getCount():0;
        for(int slot=0;slot<36;slot++){
            ItemStack stack=mc.player.getInventory().getStack(slot);
            if(stack.isOf(Items.TOTEM_OF_UNDYING))total+=stack.getCount();
        }
        return total;
    }

    private boolean equipTotem(){
        if(mc.player.getOffHandStack().isOf(Items.TOTEM_OF_UNDYING))return false;
        if(totemEquipCooldown>0)return false;
        for(int slot=0;slot<36;slot++){
            if(!mc.player.getInventory().getStack(slot).isOf(Items.TOTEM_OF_UNDYING))continue;
            releaseKeys();
            int handlerSlot=slot<9?slot+36:slot;
            mc.interactionManager.clickSlot(mc.player.playerScreenHandler.syncId,handlerSlot,40,
                    SlotActionType.SWAP,(PlayerEntity)mc.player);
            totemEquipCooldown=8;
            return true;
        }
        return false;
    }

    private boolean emergencyDisconnect(){
        float effectiveHealth=mc.player.getHealth()+mc.player.getAbsorptionAmount();
        boolean noTotem=totemCount()==0;
        boolean trapped=mc.player.isSubmergedInWater() && mc.player.getAir()<60;
        if(effectiveHealth>8.0f&&(!noTotem||effectiveHealth>12.0f)
                &&!mc.player.isInLava()&&!trapped)return false;
        releaseKeys();found=true;
        String reason=trapped?"low air":mc.player.isInLava()?"lava hazard":"critical health";
        BlockPos p=mc.player.getBlockPos();
        ClientModuleTools.disconnect("Tunnel Base Finder: "+reason+" at X: "+p.getX()+" Y: "+p.getY()+" Z: "+p.getZ());
        return true;
    }

    private boolean handleHunger() {
        if (mc.player.getHungerManager().getFoodLevel() >= 14) {
            if (eating) restoreFood();
            return false;
        }
        if(eatRetryCooldown>0)return false;
        if (!eating) {
            int slot = findFood();
            if (slot < 0) return false;
            savedFoodSlot = mc.player.getInventory().getSelectedSlot();
            foodInventorySlot = slot;
            if (slot >= 9) swapInventoryWithHotbar(slot, savedFoodSlot);
            else InventoryUtils.setSelectedSlot(slot);
            if (slot >= 9) InventoryUtils.setSelectedSlot(savedFoodSlot);
            eating = true;
            eatingTicks=0;
        }
        if(++eatingTicks>80){restoreFood();eatRetryCooldown=100;return false;}
        releaseKeys();
        PvpInputManager.holdMouse(MINING_INPUT_OWNER + "-food", PvpInputManager.MouseButton.USE);
        return true;
    }

    private int findFood() {
        for (int i=0;i<36;i++) {
            ItemStack stack=mc.player.getInventory().getStack(i);
            if (!stack.isEmpty() && stack.getComponents().contains(DataComponentTypes.FOOD)) return i;
        }
        return -1;
    }

    private void restoreFood() {
        PvpInputManager.release(MINING_INPUT_OWNER + "-food");
        if (!eating || mc.player == null || mc.interactionManager == null) { eating=false; return; }
        if (foodInventorySlot >= 9 && savedFoodSlot >= 0) swapInventoryWithHotbar(foodInventorySlot, savedFoodSlot);
        if (savedFoodSlot >= 0) InventoryUtils.setSelectedSlot(savedFoodSlot);
        savedFoodSlot=foodInventorySlot=-1; eating=false;eatingTicks=0;
    }

    public static void onAuctionMessage(Text text, boolean overlay) {
        if (overlay || frameInstance == null || !frameInstance.isEnabled()) return;
        frameInstance.supplyAuction.serverMessage(text.getString());
    }

    private boolean shouldMend() {
        ItemStack pick = mc.player.getMainHandStack();
        if (!isPickaxe(pick) || pick.getMaxDamage() <= 0) return false;
        int remainingDurability = pick.getMaxDamage() - pick.getDamage();
        return remainingDurability <= Math.max(1, (int) Math.ceil(pick.getMaxDamage() * 0.01));
    }

    private boolean beginMending() {
        int xp = findInventoryItem("experience_bottle");
        if (xp < 0) return false;
        releaseKeys();
        savedPickaxeSlot = mc.player.getInventory().getSelectedSlot();
        savedXpSlot = xp;
        swapWithOffhand(savedPickaxeSlot);
        if (xp >= 9) swapInventoryWithHotbar(xp, savedPickaxeSlot);
        else InventoryUtils.setSelectedSlot(xp);
        if (xp >= 9) InventoryUtils.setSelectedSlot(savedPickaxeSlot);
        mending = true; mendTicks=0;
        actionDelay = 2 + random.nextInt(8);
        return true;
    }

    private void tickMending() {
        releaseKeys();
        if(++mendTicks>600) { restoreHeldItems(); stopWithReason("Mending did not finish; check XP and Mending enchantment."); setEnabled(false); return; }
        ItemStack pick = mc.player.getOffHandStack();
        if (!isPickaxe(pick) || pick.getDamage() <= 0 || findInventoryItem("experience_bottle") < 0) {
            restoreHeldItems();
            return;
        }
        if (actionDelay-- > 0) return;
        mc.player.setPitch(82.0f + (random.nextFloat() - 0.5f) * 7.0f);
        PvpInputManager.tapMouse(MINING_INPUT_OWNER+"-mend", PvpInputManager.MouseButton.USE);
        mc.player.swingHand(Hand.MAIN_HAND);
        actionDelay = 2;
    }

    private void restoreHeldItems() {
        PvpInputManager.release(MINING_INPUT_OWNER+"-mend");
        if(mending && mc.player!=null && mc.interactionManager!=null) {
            if(savedXpSlot>=9) swapInventoryWithHotbar(savedXpSlot,savedPickaxeSlot);
            InventoryUtils.setSelectedSlot(savedPickaxeSlot);
            swapWithOffhand(savedPickaxeSlot);
        }
        mending=false; savedPickaxeSlot=savedXpSlot=-1;
    }
    private void swapWithOffhand(int hotbarSlot) {
        mc.interactionManager.clickSlot(mc.player.playerScreenHandler.syncId, 36 + hotbarSlot, 40, SlotActionType.SWAP, (PlayerEntity)mc.player);
    }

    private void swapInventoryWithHotbar(int inventorySlot, int hotbarSlot) {
        int handlerSlot = inventorySlot < 9 ? inventorySlot + 36 : inventorySlot;
        mc.interactionManager.clickSlot(mc.player.playerScreenHandler.syncId, handlerSlot, hotbarSlot, SlotActionType.SWAP, (PlayerEntity)mc.player);
    }

    private int findInventoryItem(String path) {
        for (int i = 0; i < 36; i++) {
            ItemStack stack = mc.player.getInventory().getStack(i);
            if (!stack.isEmpty() && String.valueOf(Registries.ITEM.getId(stack.getItem())).endsWith(path)) return i;
        }
        return -1;
    }

    private int findHotbarItem(String path) {
        for (int i = 0; i < 9; i++) {
            ItemStack stack = mc.player.getInventory().getStack(i);
            if (!stack.isEmpty() && String.valueOf(Registries.ITEM.getId(stack.getItem())).endsWith(path)) return i;
        }
        return -1;
    }

    private boolean isPickaxe(ItemStack stack) {
        return stack != null && !stack.isEmpty() && (stack.isIn(net.minecraft.registry.tag.ItemTags.PICKAXES)
                || Registries.ITEM.getId(stack.getItem()).getPath().endsWith("_pickaxe"));
    }

    private void updateFinderTarget(){
        finderAreas.clear();
        routingFinderAreas=mineFinderAreas.getValue();
        if(!routingFinderAreas||mc.player==null){
            stopOwnedFinders();
            if(finderTarget!=null){search=null;replanTicks=0;projectedRoute=List.of();}
            finderTarget=null;return;
        }
        for(String name:List.of("Legacy Chunk Finder","Highly Sus Chunks")){
            Module source=ModuleManager.INSTANCE.getModuleByName(name);
            if(source!=null&&!source.isEnabled()){source.setEnabled(true);startedFinders.add(source);}
        }
        deferredFinderChunks.entrySet().removeIf(e->e.getValue()<=sessionTicks);
        ChunkPos best=null;int bestPriority=Integer.MAX_VALUE;double bestDistance=Double.MAX_VALUE;
        for(var module:ModuleManager.INSTANCE.getModules()){
            if(!(module instanceof ChunkSearchProvider provider)||!module.isEnabled()
                    || !(module.getName().equals("Legacy Chunk Finder")||module.getName().equals("Highly Sus Chunks")))continue;
            int priority=com.zenya.utils.TunnelBaseSignals.sourcePriority(module.getName());
            for(ChunkPos pos:provider.searchChunks()){
                finderAreas.add(pos);
                int dx=pos.getCenterX()-mc.player.getBlockX(),dz=pos.getCenterZ()-mc.player.getBlockZ();
                if(visitedFinderChunks.contains(pos)||deferredFinderChunks.containsKey(pos))continue;
                // Finish the chosen chunk before considering another lead of the same priority.
                double distance=pos.equals(finderTarget)?-1:Math.abs(dx)+Math.abs(dz);
                if(priority<bestPriority||priority==bestPriority&&distance<bestDistance){best=pos;bestPriority=priority;bestDistance=distance;}
            }
        }
        if(!java.util.Objects.equals(finderTarget,best)){
            finderTarget=best;sidePassageTarget=null;search=null;replanTicks=0;
            if(projectedRoute.size()>2)projectedRoute=List.copyOf(projectedRoute.subList(0,2));
        }
        if(sessionTicks%100==1)com.zenya.ZenyaClient.LOGGER.info("[Tunnel] Sus routing: areas={} visited={} target={} height={}",
                finderAreas.size(),visitedFinderChunks.size(),finderTarget,routeY);
    }
    private void stopOwnedFinders(){
        for(Module source:startedFinders)if(source.isEnabled())source.setEnabled(false);
        startedFinders.clear();
    }
    private void foundBase(BlockPos pos,int raid){
        if(!com.zenya.utils.TunnelBaseSignals.acceptsRaidScore(raid,maxRaidChance.getValue()))return;
        com.zenya.ZenyaClient.LOGGER.info("[Tunnel] Base disconnect: pos={} siteRaidScore={} maximum={}",pos,raid,maxRaidChance.getValue());
        found=true;releaseKeys();supplyAuction.cancel();
        ClientModuleTools.disconnect("Tunnel Base Finder found base at X: "+pos.getX()+" Y: "+pos.getY()+" Z: "+pos.getZ());
    }

    private void scanStorage() {
        if(storageScanCooldown-->0)return;
        storageScanCooldown=20;
        var cells=new HashMap<com.zenya.utils.TunnelBaseSignals.Cell,com.zenya.utils.TunnelBaseSignals.Count>();
        leadScanner.mergeInto(cells);
        List<BlockPos> spawners=new ArrayList<>();
        ChunkPos center=mc.player.getChunkPos();int view=ClientModuleTools.viewDistanceChunks();
        for(int cx=center.x-view;cx<=center.x+view;cx++)for(int cz=center.z-view;cz<=center.z+view;cz++){
            WorldChunk chunk=mc.world.getChunkManager().getWorldChunk(cx,cz,false);if(chunk==null)continue;
            for(BlockEntity be:chunk.getBlockEntities().values()){
                BlockPos p=be.getPos();if(onlyUnderYZero.getValue()&&p.getY()>=0)continue;
                if(be instanceof MobSpawnerBlockEntity){
                    spawners.add(p.toImmutable());
                }
                if(ClientModuleTools.isStorage(be))com.zenya.utils.TunnelBaseSignals.add(cells,p.getX(),p.getY(),p.getZ(),true,0);
            }
        }
        investigated.entrySet().removeIf(e->e.getValue()<sessionTicks);
        rejectedRaids.entrySet().removeIf(e->e.getValue()<sessionTicks);
        var leads=com.zenya.utils.TunnelBaseSignals.leads(cells);
        // Assess every qualifying part before accepting any one part of the same wrecked site.
        Map<BlockPos,com.zenya.utils.TunnelBaseSignals.RaidObservation> assessments=new HashMap<>();
        for(var lead:leads){var count=lead.count();
            if(count.storage()<storageThreshold.getValue()&&count.blocks()<baseBlockThreshold.getValue())continue;
            BlockPos p=new BlockPos(count.cx(),count.cy(),count.cz());
            assessments.computeIfAbsent(p,key->new com.zenya.utils.TunnelBaseSignals.RaidObservation(key.getX(),key.getY(),key.getZ(),estimateRaidChance(key)));
        }
        for(BlockPos p:spawners)assessments.computeIfAbsent(p,key->new com.zenya.utils.TunnelBaseSignals.RaidObservation(key.getX(),key.getY(),key.getZ(),estimateRaidChance(key)));
        var observations=List.copyOf(assessments.values());
        for(BlockPos p:spawners){int raid=com.zenya.utils.TunnelBaseSignals.siteRaidScore(assessments.get(p),observations);
            if(com.zenya.utils.TunnelBaseSignals.acceptsRaidScore(raid,maxRaidChance.getValue())){foundBase(p,raid);return;}}
        for(var lead:leads){
            var count=lead.count();
            if(count.storage()<storageThreshold.getValue()&&count.blocks()<baseBlockThreshold.getValue())continue;
            if(rejectedRaids.containsKey(lead.key()))continue;
            BlockPos p=new BlockPos(count.cx(),count.cy(),count.cz());
            int raid=com.zenya.utils.TunnelBaseSignals.siteRaidScore(assessments.get(p),observations);
            status("Cluster at "+p.getX()+", "+p.getY()+", "+p.getZ()+": "+count.storage()+" storage, "+count.blocks()
                    +" base blocks; site raid score "+(raid<0?"unknown":raid+"/100")+"; limit "+maxRaidChance.getValue()+" (heuristic, not proof).");
            if(raid<0 || raid>maxRaidChance.getValue()){
                for(var other:leads)if(Math.abs(other.count().cx()-p.getX())<=24&&Math.abs(other.count().cz()-p.getZ())<=24
                        &&Math.abs(other.count().cy()-p.getY())<=16){rejectedRaids.put(other.key(),sessionTicks+1200);investigated.put(other.key(),sessionTicks+1200);}
                investigationTarget=null;continue;
            }
            foundBase(p,raid);return;
        }
        if(investigationTarget!=null){
            double dx=mc.player.getX()-investigationTarget.getX()-.5,dz=mc.player.getZ()-investigationTarget.getZ()-.5;
            if(dx*dx+dz*dz>4&&sessionTicks<investigationUntil)return;
            investigationTarget=null; search=null;replanTicks=0;
        }
        // Investigate one stable small lead at a time; re-evaluate counts on every scan, even after visiting.
        for(var lead:leads){
            if(investigated.containsKey(lead.key()))continue;
            var c=lead.count();int px=mc.player.getBlockX(),pz=mc.player.getBlockZ();
            int progress=(c.cx()-px)*DIRS[initialDirection][0]+(c.cz()-pz)*DIRS[initialDirection][1];
            int lateral=Math.abs((c.cx()-px)*DIRS[initialDirection][1]-(c.cz()-pz)*DIRS[initialDirection][0]);
            if(progress<0||progress>140||lateral>28)continue;
            BlockPos approach=null;double best=Double.MAX_VALUE;
            for(int d=0;d<4;d++)for(int radius=4;radius<=8;radius+=2){
                BlockPos p=new BlockPos(c.cx()+DIRS[d][0]*radius,routeY,c.cz()+DIRS[d][1]*radius);
                int facing=directionForYaw((float)Math.toDegrees(Math.atan2(-(p.getX()-px),p.getZ()-pz)));
                if(terrainCost(p,facing,false)<0)continue;
                double distance=p.getSquaredDistance(mc.player.getBlockPos());
                if(distance<best){best=distance;approach=p;}
            }
            if(approach==null){investigated.put(lead.key(),sessionTicks+200);continue;}
            investigated.put(lead.key(),sessionTicks+1200);
            investigationTarget=approach;investigationUntil=sessionTicks+600;
            sidePassageTarget=null;search=null;replanTicks=0;
            if(projectedRoute.size()>2)projectedRoute=List.copyOf(projectedRoute.subList(0,2));
            status("Investigating small cluster at "+c.cx()+", "+c.cy()+", "+c.cz()+": "+c.storage()+" storage, "+c.blocks()+" base blocks.");
            break;
        }
    }
    private int estimateRaidChance(BlockPos center){
        int core=0,coreOpen=0,ring=0,ringOpen=0,flowing=0,exposedStorage=0;
        for(int dx=-20;dx<=20;dx+=2)for(int dz=-20;dz<=20;dz+=2)for(int dy=-6;dy<=6;dy+=2){
            BlockPos p=center.add(dx,dy,dz);
            if(!mc.world.getChunkManager().isChunkLoaded(p.getX()>>4,p.getZ()>>4))continue;
            var state=mc.world.getBlockState(p);
            boolean near=Math.max(Math.abs(dx),Math.abs(dz))<=10;
            boolean open=state.isAir()||!state.getFluidState().isEmpty();
            if(near){core++;if(open)coreOpen++;if(!state.getFluidState().isEmpty()&&!state.getFluidState().isStill())flowing++;}
            else{ring++;if(open)ringOpen++;}
        }
        if(core<60||ring<60)return -1;
        double excess=coreOpen/(double)core-ringOpen/(double)ring;
        int built=0,brokenSupports=0,floating=0;
        for(int dx=-8;dx<=8;dx++)for(int dz=-8;dz<=8;dz++)for(int dy=-4;dy<=4;dy++){
            BlockPos p=center.add(dx,dy,dz);
            if(!mc.world.getChunkManager().isChunkLoaded(p.getX()>>4,p.getZ()>>4))continue;
            var state=mc.world.getBlockState(p);int family=leadScanner.family(state.getBlock());
            boolean storage=state.hasBlockEntity() && ClientModuleTools.isStorage(mc.world.getBlockEntity(p));
            if(family==0&&!storage)continue;built++;
            String id=Registries.BLOCK.getId(state.getBlock()).getPath();
            boolean supportedItem=id.equals("redstone_wire")||id.equals("repeater")||id.equals("comparator")
                    ||id.equals("rail")||id.endsWith("_rail");
            if(supportedItem&&mc.world.getBlockState(p.down()).isAir())brokenSupports++;
            int air=0;for(Direction side:Direction.values())if(mc.world.getBlockState(p.offset(side)).isAir())air++;
            if((family==com.zenya.utils.TunnelBaseSignals.BUILDING||storage)&&air>=5)floating++;
        }
        return com.zenya.utils.TunnelBaseSignals.damageScore(excess,flowing,brokenSupports,floating,built,Math.min(core,ring));
    }
    private void status(String message) {
        com.zenya.ZenyaClient.LOGGER.info("[Tunnel] {}",message);
        ClientModuleTools.chat("Tunnel Base Finder", message);
        statusCooldown = 20;
    }

    private boolean hasPlayerInCurrentChunk() {
        ChunkPos mine = mc.player.getChunkPos();
        for (PlayerEntity player : mc.world.getPlayers()) {
            if (player == mc.player) continue;
            ChunkPos other = player.getChunkPos();
            if (other.x == mine.x && other.z == mine.z) return true;
        }
        return false;
    }

    @Override public void onPacketReceive(Packet<?> packet) {
        if (!disconnectOnTotem.getValue() || mc.world == null || mc.player == null || !(packet instanceof EntityStatusS2CPacket status) || status.getStatus() != 35) return;
        Entity entity = status.getEntity((World)mc.world);
        if (entity != mc.player) return;
        int beforePop=Math.max(lastKnownTotems,totemCount());
        lastKnownTotems=Math.max(0,beforePop-1);
        if(beforePop>1)return;
        int x = mc.player.getBlockX(), y = mc.player.getBlockY(), z = mc.player.getBlockZ();
        releaseKeys();found=true;
        ClientModuleTools.disconnect("Tunnel Base Finder: last totem popped at X: " + x + " Y: " + y + " Z: " + z);
    }

    @Override public void onRender(MatrixStack matrices, float tickDelta) {
        if(mc.player==null||found)return;
        Camera camera=RenderUtils.getCamera();if(camera==null)return;
        Vec3d cam=RenderUtils.getCameraPos(camera);
        Color line=new Color(70,220,255,255);
        var batch=RenderUtils.beginVisualBatch(matrices);
        if(seedActive){
            // Seed-only hazards outside received terrain: deliberately distinct from live danger areas.
            if(dangerZones.getValue())for(var entry:seedPreview.hazards().entrySet()){
                var p=entry.getKey();if(entry.getValue()==0||mc.world.getChunkManager().isChunkLoaded(p.x()>>4,p.z()>>4))continue;
                double x=p.x()-cam.x,z=p.z()-cam.z,y=routeY+.03-cam.y;
                batch.renderQuad(new Vec3d(x,y,z),new Vec3d(x+1,y,z),new Vec3d(x+1,y,z+1),new Vec3d(x,y,z+1),new Color(175,110,255,35));
            }
            if(routeLine.getValue())for(int i=1;i<seedPreview.route().size();i+=2){
                var a=seedPreview.route().get(i-1);var b=seedPreview.route().get(i);
                batch.renderCrispScreenLine(new Color(195,130,255,180),new Vec3d(a.x()+.5-cam.x,routeY+.24-cam.y,a.z()+.5-cam.z),
                        new Vec3d(b.x()+.5-cam.x,routeY+.24-cam.y,b.z()+.5-cam.z),1.2f);
            }
        }
        if(mineFinderAreas.getValue() && mc.world!=null) {
            double y=mc.player.getY()+.035-cam.y;
            Set<ChunkPos> remaining=new HashSet<>(finderAreas);remaining.removeAll(visitedFinderChunks);
            for(ChunkPos area:finderAreas) {
                if(!remaining.contains(area))continue;
                Color areaColor=area.equals(finderTarget)?new Color(255,65,85,80):new Color(245,45,65,46);
                double x=area.getStartX()-cam.x,z=area.getStartZ()-cam.z;
                batch.renderQuad(new Vec3d(x,y,z),new Vec3d(x+16,y,z),
                        new Vec3d(x+16,y,z+16),new Vec3d(x,y,z+16),areaColor);
                Color edge=area.equals(finderTarget)?new Color(255,110,125,220):new Color(255,65,85,145);
                // A four-block interior grid stays legible from inside a low crawl tunnel.
                Color inner=new Color(255,75,95,area.equals(finderTarget)?125:85);
                for(int offset=4;offset<16;offset+=4){
                    batch.renderCrispScreenLine(inner,new Vec3d(x+offset,y,z),new Vec3d(x+offset,y,z+16),.85f);
                    batch.renderCrispScreenLine(inner,new Vec3d(x,y,z+offset),new Vec3d(x+16,y,z+offset),.85f);
                }
                // Every shared grid edge is emitted once.
                batch.renderCrispScreenLine(edge,new Vec3d(x,y,z),new Vec3d(x+16,y,z),1f);
                batch.renderCrispScreenLine(edge,new Vec3d(x,y,z),new Vec3d(x,y,z+16),1f);
                if(!remaining.contains(new ChunkPos(area.x+1,area.z)))
                    batch.renderCrispScreenLine(edge,new Vec3d(x+16,y,z),new Vec3d(x+16,y,z+16),1f);
                if(!remaining.contains(new ChunkPos(area.x,area.z+1)))
                    batch.renderCrispScreenLine(edge,new Vec3d(x,y,z+16),new Vec3d(x+16,y,z+16),1f);
            }
        }
        if(dangerZones.getValue()){
            // Draw at the actual tunnel floor; a grid at Min Y could be dozens
            // of blocks below the player and invisible during normal mining.
            double y=mc.player.getBlockY()+.02-cam.y;
            for(DangerCell cell:dangerCells){
                double x=cell.x-cam.x,z=cell.z-cam.z;
                Color fill=cell.severity>=3?new Color(255,65,55,65)
                        :cell.severity==2?new Color(255,155,40,48):new Color(255,215,65,42);
                batch.renderQuad(new Vec3d(x,y,z),new Vec3d(x+1,y,z),
                        new Vec3d(x+1,y,z+1),new Vec3d(x,y,z+1),fill);
            }
            for(var edge:dangerOutline){
                Color color=edge.severity()>=3?new Color(255,85,75,230)
                        :edge.severity()==2?new Color(255,175,55,210):new Color(255,225,85,210);
                batch.renderCrispScreenLine(color,new Vec3d(edge.x1()-cam.x,y,edge.z1()-cam.z),
                        new Vec3d(edge.x2()-cam.x,y,edge.z2()-cam.z),1.35f);
            }
        }
        if(routeLine.getValue()&&search!=null){
            // Dashed amber is an explored candidate, never presented as the committed route.
            for(int i=1;i<planningPreview.size();i+=2){
                BlockPos a=planningPreview.get(i-1),b=planningPreview.get(i);
                batch.renderCrispScreenLine(new Color(255,190,70,170),Vec3d.ofCenter(a).add(0,-.28,0).subtract(cam),
                        Vec3d.ofCenter(b).add(0,-.28,0).subtract(cam),1.15f);
            }
        }
        if(!routeLine.getValue()||projectedRoute.size()<2
                ){batch.flush();return;}
        int start=0;
        for(int i=2;i<=projectedRoute.size();i++){
            boolean end=i==projectedRoute.size();
            if(!end){BlockPos a=projectedRoute.get(i-2),b=projectedRoute.get(i-1),c=projectedRoute.get(i);
                if(b.getX()-a.getX()==c.getX()-b.getX()
                        &&b.getY()-a.getY()==c.getY()-b.getY()
                        &&b.getZ()-a.getZ()==c.getZ()-b.getZ())continue;
            }
            BlockPos a=projectedRoute.get(start),b=projectedRoute.get(i-1);
            batch.renderCrispScreenLine(line,
                    new Vec3d(a.getX()+.5-cam.x,a.getY()+.18-cam.y,a.getZ()+.5-cam.z),
                    new Vec3d(b.getX()+.5-cam.x,b.getY()+.18-cam.y,b.getZ()+.5-cam.z),1.6f);
            start=i-1;
        }
        batch.flush();
    }

    private static int directionForYaw(float yaw) { return Math.floorMod(Math.round(yaw / 90.0f), 4); }
    private static float wrapDegrees(float d) { d %= 360.0f; if (d >= 180.0f) d -= 360.0f; if (d < -180.0f) d += 360.0f; return d; }
}















