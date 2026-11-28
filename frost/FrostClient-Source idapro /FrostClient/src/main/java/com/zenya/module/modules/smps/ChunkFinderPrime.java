package com.zenya.module.modules.smps;

import com.zenya.ZenyaClient;
import com.zenya.module.Category;
import com.zenya.module.Module;
import com.zenya.utils.RenderUtils;
import com.zenya.utils.water.VanillaWaterPredictor;
import com.zenya.utils.water.WaterChunkSnapshot;
import net.minecraft.block.Block;
import net.minecraft.block.Blocks;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.s2c.play.BlockUpdateS2CPacket;
import net.minecraft.network.packet.s2c.play.ChunkDataS2CPacket;
import net.minecraft.network.packet.s2c.play.ChunkDeltaUpdateS2CPacket;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.world.World;

import java.awt.Color;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.time.Instant;
import java.util.*;
import java.util.concurrent.*;

/** Fixed-seed, exact stone-presence comparison for received Donut chunks. */
public final class ChunkFinderPrime extends Module implements ChunkSearchProvider {
    private static final long DONUT_SEED = 6608149111735331168L;
    private static final int RADIUS = 4;
    private static final int MIN_Y = -31;
    private static final int MAX_Y = 59;
    private static final int SNAPSHOTS_PER_TICK = 2;

    private static final int SCAN_WORKERS=Math.max(4,Math.min(8,
            Runtime.getRuntime().availableProcessors()/2));
    private final ExecutorService worker = Executors.newFixedThreadPool(SCAN_WORKERS,r -> {
        Thread thread = new Thread(r, "frost-chunk-finder-reforged");
        thread.setDaemon(true);
        thread.setPriority(Math.max(Thread.MIN_PRIORITY,Thread.NORM_PRIORITY-1));
        return thread;
    });
    private final ExecutorService logWriter=Executors.newSingleThreadExecutor(r->{
        Thread thread=new Thread(r,"frost-chunk-finder-log");thread.setDaemon(true);return thread;
    });
    private final CompletionService<Result> completed=new ExecutorCompletionService<>(worker);
    private final LinkedHashSet<Long> queue = new LinkedHashSet<>();
    private final Map<Long, Long> packetReady = new LinkedHashMap<>();
    private final Map<Long, Long> scanned = new HashMap<>();
    private final Map<Long, Finding> findings = new LinkedHashMap<>();
    private final Set<Long> notified = new HashSet<>();
    private final Set<Long> witnessedBlockUpdates=ConcurrentHashMap.newKeySet();
    private final Map<Future<Result>,Long> pending=new HashMap<>();
    private final Set<Long> dirtyInFlight=new HashSet<>();
    private final ConcurrentHashMap<Long,List<VanillaWaterPredictor.SimulatedState>> terrainCache=new ConcurrentHashMap<>();
    private final ThreadLocal<VanillaWaterPredictor> predictors=ThreadLocal.withInitial(()->
            new VanillaWaterPredictor(DONUT_SEED,"1.21.11","minecraft:overworld"));
    private Path session;
    private Object world;
    private long ticks, generation;
    private long lastEnqueueCenter = Long.MIN_VALUE;
    private int snapshotsThisTick;
    private long lastAlertMillis;
    // Written by the single analysis worker only.
    private volatile long loggedBlocks, loggedExpectedStone, loggedObservedStone, loggedExactStone;
    private volatile long loggedMissingStone, loggedUnexpectedStone, loggedStrict;

    private record Finding(ChunkPos pos, int replacementBlocks, int components, int score) {}
    private record ShapeResult(int blocks, int components, int bestScore, Map<String, Integer> blocksByType,
                               Map<String,Integer> rejectedByReason) {}
    private record Result(ChunkPos pos, Finding finding, String error, long generation) {}
    public record CalibrationSnapshot(long chunks, long blocks, double observedStoneMatch,
                                      double expectedStoneCoverage, long strictFindings) {}

    /** Read-only live calibration data for Seed Calibrator and diagnostics. */
    public CalibrationSnapshot calibrationSnapshot() {
        double observed = loggedObservedStone == 0 ? 0.0D : loggedExactStone * 100.0D / loggedObservedStone;
        double expected = loggedExpectedStone == 0 ? 0.0D
                : (loggedExpectedStone - loggedMissingStone) * 100.0D / loggedExpectedStone;
        return new CalibrationSnapshot(scanned.size(), loggedBlocks, observed, expected, loggedStrict);
    }

    public ChunkFinderPrime() {
        super("Legacy Chunk Finder", Category.DONUT);
        setDescription("Finds chunks with Probable bases high chance.");
    }

    /** Current validated plate state used by travel automation. */
    @Override public Set<ChunkPos> searchChunks(){Set<ChunkPos> out=new HashSet<>();
        for(Finding f:findings.values())out.add(f.pos());return Set.copyOf(out);}
    public boolean isChunkFlagged(ChunkPos pos) {
        return pos != null && findings.containsKey(pos.toLong());
    }

    @Override public void onEnable() { reset(true); }
    @Override public void onDisable() { reset(true);world=null; }
    @Override public void onWorldChange() { notified.clear();reset(false); }

    private void reset(boolean preserveFindings) {
        generation++;
        pending.keySet().forEach(future->future.cancel(true));
        pending.clear();dirtyInFlight.clear();
        queue.clear();
        packetReady.clear();
        scanned.clear();
        if(!preserveFindings) {findings.clear();witnessedBlockUpdates.clear();}
        // Keep toast history across an off/on toggle. A world change clears it
        // explicitly, so the same discovery is announced only once per world.
        loggedBlocks = loggedExpectedStone = loggedObservedStone = loggedExactStone = 0;
        loggedMissingStone = loggedUnexpectedStone = loggedStrict = 0;
        session = mc.runDirectory.toPath().resolve("frost-reports/chunk-finder-reforged")
                .resolve(Instant.now().toString().replace(':', '-'));
        ticks = 0;
        lastEnqueueCenter = Long.MIN_VALUE;
        snapshotsThisTick = 0;
        world = mc.world;
    }

    @Override public void onPacketReceive(Packet<?> packet) {
        if (!(packet instanceof ChunkDataS2CPacket)
                && !(packet instanceof BlockUpdateS2CPacket)
                && !(packet instanceof ChunkDeltaUpdateS2CPacket)) return;
        Object capturedWorld = mc.world;
        long capturedGeneration = generation;
        mc.execute(() -> {
            if (!isEnabled() || mc.world != capturedWorld || generation != capturedGeneration) return;
            if (packet instanceof ChunkDataS2CPacket data) {
                long key = ChunkPos.toLong(data.getChunkX(), data.getChunkZ());
                dirty(key);
                // This callback is queued behind packet application. Admit the
                // installed chunk immediately instead of waiting for a 20 TPS tick.
                packetReady.put(key, ticks);
                if(snapshotsThisTick<SNAPSHOTS_PER_TICK&&!pending.containsValue(key)&&pending.size()<SCAN_WORKERS&&mc.world.getChunkManager().getWorldChunk(
                        data.getChunkX(),data.getChunkZ(),false)!=null) {
                    if(launch(new ChunkPos(data.getChunkX(),data.getChunkZ()))) {
                        snapshotsThisTick++;
                        packetReady.remove(key);queue.remove(key);
                    }
                }
            } else if (packet instanceof BlockUpdateS2CPacket update) {
                witnessedBlockUpdates.add(update.getPos().asLong());
                long key = new ChunkPos(update.getPos()).toLong();
                dirty(key);

            } else if (packet instanceof ChunkDeltaUpdateS2CPacket delta) {
                Set<Long> changed = new HashSet<>();
                delta.visitUpdates((pos,state)->{witnessedBlockUpdates.add(pos.asLong());changed.add(new ChunkPos(pos).toLong());});
                changed.forEach(this::dirty);
            }
        });
    }

    private void dirty(long key) {
        scanned.remove(key);
        if(pending.containsValue(key))dirtyInFlight.add(key);
        queue.remove(key);
        packetReady.put(key, ticks + 1);
        // A strict finding is session evidence. Keep its plate through later
        // block/delta packets so a notification can never outlive its marker.
    }

    @Override public void onTick() {
        if (world != mc.world) {notified.clear();reset(false);}
        if (mc.world == null || mc.player == null || !mc.world.getRegistryKey().equals(World.OVERWORLD)) return;
        ticks++;
        snapshotsThisTick = 0;

        drainCompleted();

        Iterator<Map.Entry<Long, Long>> ready = packetReady.entrySet().iterator();
        while (ready.hasNext()) {
            var entry = ready.next();
            if (entry.getValue() > ticks) continue;
            queue.add(entry.getKey());
            ready.remove();
        }

        ChunkPos center = mc.player.getChunkPos();
        // Legacy discoveries survive chunk unloads and clean rescans. Forget
        // them only after the player has travelled roughly 200 chunks away.
        findings.entrySet().removeIf(entry -> {
            ChunkPos pos=entry.getValue().pos();
            // Forget the distant visual marker, but retain notification history
            // so returning later cannot toast this same chunk a second time.
            return Math.max(Math.abs(pos.x-center.x),Math.abs(pos.z-center.z))>200;
        });
        if (scanned.size() > 4096) scanned.clear();
        int scanRadius = Math.max(RADIUS, mc.options.getClampedViewDistance() + 2);
        // A flying player can leave expensive simulations behind. Release those
        // workers for chunks still within the current loaded/rendered area.
        Iterator<Map.Entry<Future<Result>,Long>> inFlight=pending.entrySet().iterator();
        while(inFlight.hasNext()) {
            var task=inFlight.next();
            ChunkPos pos=new ChunkPos(task.getValue());
            if(Math.max(Math.abs(pos.x-center.x),Math.abs(pos.z-center.z))>scanRadius+2) {
                task.getKey().cancel(true);
                dirtyInFlight.remove(task.getValue());
                inFlight.remove();
            }
        }
        if(pending.size()>=SCAN_WORKERS)return;

        // Cover every chunk currently held by the client, including the outer
        // server-loaded ring. Packet arrivals also enqueue chunks immediately,
        // so travelling progressively scans the whole visited map.
        if(lastEnqueueCenter != center.toLong() || ticks % 20 == 0) {
        lastEnqueueCenter=center.toLong();
        for (int ring = 0; ring <= scanRadius; ring++) {
            for (int dx = -ring; dx <= ring; dx++) for (int dz = -ring; dz <= ring; dz++) {
                if (Math.max(Math.abs(dx), Math.abs(dz)) != ring) continue;
                int cx = center.x + dx, cz = center.z + dz;
                long key = ChunkPos.toLong(cx, cz);
                if (!packetReady.containsKey(key) && !scanned.containsKey(key) && mc.world.getChunkManager().getWorldChunk(cx, cz, false) != null) queue.add(key);
            }
        }
        }
        while (!queue.isEmpty() && pending.size()<SCAN_WORKERS && snapshotsThisTick<SNAPSHOTS_PER_TICK) {
            long key=Long.MIN_VALUE,bestDistance=Long.MAX_VALUE;
            // One pass avoids sorting the queue for every worker slot.
            for(long candidate:queue) {
                if(packetReady.containsKey(candidate))continue;
                ChunkPos p=new ChunkPos(candidate);
                long dx=p.x-center.x,dz=p.z-center.z,distance=dx*dx+dz*dz;
                if(distance<bestDistance) {bestDistance=distance;key=candidate;}
            }
            if(key==Long.MIN_VALUE) {
                break;
            }
            queue.remove(key);
            ChunkPos selected=new ChunkPos(key);
            if(mc.world.getChunkManager().getWorldChunk(selected.x,selected.z,false)==null)continue;
            if(launch(selected))snapshotsThisTick++;
        }
    }

    /** Applies worker results every rendered frame as well as every game tick. */
    private void drainCompleted() {
        Future<Result> finished;
        while((finished=completed.poll())!=null) {
            Long submittedKey=pending.remove(finished);
            if(submittedKey==null)continue;
            try {
                Result result = finished.get();
                boolean dirty=submittedKey!=null&&dirtyInFlight.remove(submittedKey);
                if (result != null && result.generation() == generation && !dirty) {
                    long key = result.pos().toLong();
                    scanned.put(key, ticks);
                    if (result.error() != null) {
                        ZenyaClient.LOGGER.warn("Legacy Chunk Finder failed for {},{}: {}", result.pos().x, result.pos().z, result.error());
                    } else if (result.finding() != null) {
                        ChunkPos playerChunk=mc.player.getChunkPos();
                        int liveRadius=mc.options.getClampedViewDistance()+2;
                        boolean nearby=Math.max(Math.abs(result.pos().x-playerChunk.x),
                                Math.abs(result.pos().z-playerChunk.z))<=liveRadius;
                        boolean loaded=mc.world.getChunkManager().getWorldChunk(
                                result.pos().x,result.pos().z,false)!=null;
                        if(nearby&&loaded) {
                            findings.put(key,result.finding());
                            // Marker and toast are one atomic detection event.
                            if(notified.add(key)) notifyFinding(result.finding());
                        } else {
                            // Never announce stale work after the player has
                            // unrendered it. Its next chunk packet queues a fresh scan.
                            scanned.remove(key);
                        }
                    }
                }
            } catch (CancellationException ignored) {
            } catch (Exception exception) {
                ZenyaClient.LOGGER.warn("Legacy Chunk Finder worker failed", exception);
            }
        }
    }

    private boolean launch(ChunkPos pos) {
        WaterChunkSnapshot snapshot = WaterChunkSnapshot.capture(mc.world, pos.x, pos.z,MIN_Y-6,MAX_Y+6);
        if (snapshot == null) return false;
        long taskGeneration = generation;
        Path output = session;
        Future<Result> future=completed.submit(() -> {
            try {
                VanillaWaterPredictor predictor=predictors.get();
                int compared = 0, expectedStoneCount = 0, observedStoneCount = 0;
                int exactStone = 0, missing = 0, unexpected = 0;
                Map<Integer,int[]> agreementByY=new TreeMap<>();
                Map<String,Integer> transitions=new TreeMap<>();
                Map<Long, Block> replacementCandidates = new HashMap<>();
                Set<Long> expectedStonePositions = new HashSet<>();
                Map<Long, Block> expectedBlocks = new HashMap<>();
                // Only this underground band participates in detection. Avoid
                // generating and allocating hundreds of irrelevant Y levels.
                long chunkKey=pos.toLong();
                var simulated=terrainCache.get(chunkKey);
                if(simulated==null) {
                    simulated=predictor.simulateChunkStates(pos.x,pos.z,MIN_Y,MAX_Y);
                    if(terrainCache.size()>2048) terrainCache.keySet().stream().findFirst().ifPresent(terrainCache::remove);
                    terrainCache.put(chunkKey,simulated);
                }
                int spoofFloor=detectSpoofedDeepslateFloor(simulated,snapshot);
                for (var generated : simulated) {
                    if (Thread.currentThread().isInterrupted()) throw new InterruptedException();
                    var blockPos = generated.pos();
                    if (blockPos.getY() < MIN_Y || blockPos.getY() > MAX_Y || blockPos.getY()<=spoofFloor) continue;
                    compared++;
                    boolean expectedStone = generated.state().isOf(Blocks.STONE);
                    expectedBlocks.put(blockPos.asLong(), generated.state().getBlock());
                    if (expectedStone) expectedStonePositions.add(blockPos.asLong());
                    var observed = snapshot.getBlockState(blockPos);
                    int[] layer=agreementByY.computeIfAbsent(blockPos.getY(),ignored->new int[3]);
                    layer[0]++;
                    if(observed.getBlock()==generated.state().getBlock()) layer[1]++;
                    else {
                        layer[2]++;
                        String from=net.minecraft.registry.Registries.BLOCK.getId(generated.state().getBlock()).toString();
                        String to=net.minecraft.registry.Registries.BLOCK.getId(observed.getBlock()).toString();
                        transitions.merge(from+">"+to,1,Integer::sum);
                    }
                    boolean observedStone = observed.isOf(Blocks.STONE);
                    if (expectedStone) expectedStoneCount++;
                    if (observedStone) observedStoneCount++;
                    if (expectedStone && observedStone) exactStone++;
                    if (expectedStone && !observedStone) missing++;
                    if(expectedStone&&!observedStone&&!observed.isAir()&&observed.getFluidState().isEmpty())
                        replacementCandidates.put(blockPos.asLong(), observed.getBlock());
                    if (observedStone && !expectedStone) {
                        unexpected++;
                        // The terrain/noise pass is strongest in this direction:
                        // features and carvers remove/replace stone, but do not
                        // normally put a lone stone block into predicted cave air.
                        if (generated.state().isAir() || naturalRock(generated.state().getBlock()))
                            replacementCandidates.put(blockPos.asLong(), Blocks.STONE);
                    }
                }
                boolean reliableStoneBaseline = observedStoneCount >= 256
                        && exactStone >= observedStoneCount - Math.max(1, observedStoneCount / 2000);
                ShapeResult shapes = analyseReplacementShapes(replacementCandidates, expectedStonePositions,
                        expectedBlocks,snapshot,missing,unexpected,reliableStoneBaseline,
                        Set.copyOf(witnessedBlockUpdates));
                int strict = shapes.blocks();
                synchronized(ChunkFinderPrime.this) {
                    loggedBlocks+=compared;loggedExpectedStone+=expectedStoneCount;
                    loggedObservedStone+=observedStoneCount;loggedExactStone+=exactStone;
                    loggedMissingStone+=missing;loggedUnexpectedStone+=unexpected;loggedStrict+=strict;
                }
                int logCompared=compared,logExpected=expectedStoneCount,logObserved=observedStoneCount,
                        logExact=exactStone,logMissing=missing,logUnexpected=unexpected;
                Map<Integer,int[]> logAgreement=new TreeMap<>(agreementByY);
                Map<String,Integer> logTransitions=Map.copyOf(transitions);
                logWriter.execute(()->{
                    try {appendCalibration(output,pos,logCompared,logExpected,logObserved,logExact,
                            logMissing,logUnexpected,shapes,spoofFloor,logAgreement,logTransitions);}
                    catch(IOException exception){ZenyaClient.LOGGER.warn("Legacy Chunk Finder log failed",exception);}
                });
                Finding finding = strict == 0 ? null
                        : new Finding(pos, strict, shapes.components(), shapes.bestScore());
                ZenyaClient.LOGGER.debug("Legacy Chunk Finder {},{}: broadMissing={}, ignoredReverse={}, replacementCandidates={}, acceptedBlocks={}, components={}, bestScore={}, runningObservedStoneAccuracy={}%",
                        pos.x, pos.z, missing, unexpected, replacementCandidates.size(), strict, shapes.components(),
                        shapes.bestScore(), percent(loggedExactStone, loggedObservedStone));
                return new Result(pos, finding, null, taskGeneration);
            } catch (InterruptedException exception) {
                Thread.currentThread().interrupt();
                return null;
            } catch (Exception exception) {
                return new Result(pos, null, exception.getMessage(), taskGeneration);
            }
        });
        pending.put(future,pos.toLong());
        return true;
    }

    /** Highest dense layer where unexpected deepslate indicates server AntiESP spoofing. */
    private static int detectSpoofedDeepslateFloor(List<VanillaWaterPredictor.SimulatedState> simulated,
                                                    WaterChunkSnapshot snapshot) {
        Map<Integer,int[]> layers=new HashMap<>();
        for(var generated:simulated) {
            int y=generated.pos().getY();
            int[] counts=layers.computeIfAbsent(y,ignored->new int[2]);
            if(snapshot.getBlockState(generated.pos()).isOf(Blocks.DEEPSLATE)) counts[0]++;
            if(generated.state().isOf(Blocks.DEEPSLATE)) counts[1]++;
        }
        int floor=MIN_Y-1;
        for(var entry:layers.entrySet()) {
            int y=entry.getKey(),observed=entry.getValue()[0],expected=entry.getValue()[1];
            // Natural deepslate is present in both columns. AntiESP is a nearly
            // solid observed layer that the seeded terrain does not predict.
            if(observed>=208&&observed-expected>=128) floor=Math.max(floor,y);
        }
        return floor;
    }

    private static boolean candidateReplacement(Block block) {
        // Native noise columns do not include the later vanilla ore/rock
        // feature pass. Granite, diorite, andesite and gravel therefore cannot
        // be classified as player edits without false positives.
        return craftedReplacement(block);
    }

    private static boolean craftedReplacement(Block block) {
        // Respawn anchors are deliberately excluded: crystal-PvP arenas below
        // Y63 otherwise look like bases. These blocks do not generate inside
        // ordinary Overworld stone and may qualify as a single observation.
        return block == Blocks.ENDER_CHEST || block == Blocks.BEACON
                || block == Blocks.CONDUIT || block == Blocks.ENCHANTING_TABLE
                || block == Blocks.NETHERITE_BLOCK || block == Blocks.CHEST
                || block == Blocks.TRAPPED_CHEST || block == Blocks.BARREL
                || block == Blocks.CRAFTING_TABLE || block == Blocks.FURNACE
                || block == Blocks.BLAST_FURNACE || block == Blocks.SMOKER
                || block == Blocks.HOPPER || block == Blocks.ANVIL
                || block instanceof net.minecraft.block.ShulkerBoxBlock;
    }

    private static boolean naturalRock(Block block) {
        return block == Blocks.GRANITE || block == Blocks.DIORITE
                || block == Blocks.ANDESITE || block == Blocks.GRAVEL;
    }

    /** Pure evidence gate kept package-visible for regression checks. */
    static boolean acceptReplacementEvidence(Block type,int componentSize,int stoneFaces,
                                             int stoneShell,boolean witnessed) {
        return acceptReplacementEvidence(type!=null&&type!=Blocks.AIR&&type!=Blocks.STONE,
                type!=null&&craftedReplacement(type),componentSize,stoneFaces,stoneShell,witnessed);
    }

    /** Registry-free form used by the standalone regression runner. */
    static boolean acceptReplacementEvidence(boolean viableType,boolean crafted,int componentSize,
                                             int stoneFaces,int stoneShell,boolean witnessed) {
        if(!viableType||componentSize!=1||stoneFaces!=6)return false;
        // A live block update is direct session evidence and only needs a clean
        // immediate enclosure. Pre-existing crafted blocks receive the stricter
        // two-deep shell because they were not observed being placed.
        return witnessed?stoneShell>=12:crafted&&stoneShell>=18;
    }

    private static int observedStoneFaces(BlockPos center,WaterChunkSnapshot snapshot) {
        int faces=0;
        for(var direction:net.minecraft.util.math.Direction.values())
            if(snapshot.getBlockState(center.offset(direction)).isOf(Blocks.STONE))faces++;
        return faces;
    }

    private static int observedStoneShell(BlockPos center,WaterChunkSnapshot snapshot) {
        int stone=0;
        for(int dx=-2;dx<=2;dx++)for(int dy=-2;dy<=2;dy++)for(int dz=-2;dz<=2;dz++){
            int distance=Math.abs(dx)+Math.abs(dy)+Math.abs(dz);
            if(distance==0||distance>2)continue;
            if(snapshot.getBlockState(center.add(dx,dy,dz)).isOf(Blocks.STONE))stone++;
        }
        return stone;
    }

    /** Counts diagonal and short-gap fragments belonging to the same vanilla feature. */
    private static int nearbySameType(BlockPos center, Block type, WaterChunkSnapshot snapshot, int radius) {
        int count=0;
        for(int dx=-radius;dx<=radius;dx++)for(int dy=-radius;dy<=radius;dy++)for(int dz=-radius;dz<=radius;dz++){
            if(dx==0&&dy==0&&dz==0)continue;
            if(snapshot.getBlockState(center.add(dx,dy,dz)).isOf(type))count++;
        }
        return count;
    }

    private static ShapeResult analyseReplacementShapes(Map<Long, Block> candidates,
                                                        Set<Long> expectedStone,
                                                        Map<Long, Block> expectedBlocks,
                                                        WaterChunkSnapshot snapshot,
                                                        int broadMissing,
                                                        int reverseCount,
                                                        boolean reliableStoneBaseline,
                                                        Set<Long> witnessedUpdates) {
        if (candidates.isEmpty()) return new ShapeResult(0, 0, 0, Map.of(),Map.of());
        Set<Long> remaining = new HashSet<>(candidates.keySet());
        Map<String, Integer> acceptedTypes = new TreeMap<>();
        Map<String,Integer> rejectedReasons=new TreeMap<>();
        int acceptedBlocks = 0, acceptedComponents = 0, bestScore = 0;
        while (!remaining.isEmpty()) {
            long first = remaining.iterator().next();
            Block type = candidates.get(first);
            ArrayDeque<Long> open = new ArrayDeque<>();
            List<BlockPos> component = new ArrayList<>();
            open.add(first);
            remaining.remove(first);
            while (!open.isEmpty()) {
                BlockPos pos = BlockPos.fromLong(open.removeFirst());
                component.add(pos);
                for (var direction : net.minecraft.util.math.Direction.values()) {
                    long neighbor = pos.offset(direction).asLong();
                    if (remaining.contains(neighbor) && candidates.get(neighbor) == type) {
                        remaining.remove(neighbor);
                        open.addLast(neighbor);
                    }
                }
            }
            boolean witnessed=component.size()==1&&witnessedUpdates.contains(component.getFirst().asLong());
            int observedFaces=component.size()==1?observedStoneFaces(component.getFirst(),snapshot):0;
            int observedShell=component.size()==1?observedStoneShell(component.getFirst(),snapshot):0;
            // Pre-existing placements are the primary signal. Natural rock is
            // accepted only when it is a one-block island inside a much larger
            // observed and seed-predicted stone envelope. Seed Forcer showed
            // that the old two-deep (24 block) shell admits vanilla feature
            // singletons, especially granite, so granite receives the widest
            // envelope. A live update may improve the score, but is never
            // required for detection.
            boolean crafted = craftedReplacement(type);
            int nearbySameType = component.size()==1 && naturalRock(type)
                    ? nearbySameType(component.getFirst(),type,snapshot,4) : Integer.MAX_VALUE;
            boolean historicalNatural = naturalRock(type)
                    && component.size()==1
                    && observedFaces>=5 && observedShell>=20
                    // Vanilla rock blobs often leave diagonal singleton
                    // fragments. Treat every nearby same-type fragment as part
                    // of that feature even when no face directly connects it.
                    && nearbySameType==0
                    && cleanExtendedStoneEnvelope(component.getFirst(),expectedBlocks,snapshot,
                    type==Blocks.GRANITE?4:3);
            boolean accepted = type!=Blocks.AIR&&type!=Blocks.STONE
                    && ((crafted&&acceptReplacementEvidence(type,component.size(),observedFaces,
                    observedShell,witnessed))||historicalNatural);
            int score = 0;
            if(type==Blocks.STONE&&component.size()==1) {
                BlockPos pos = component.getFirst();
                int stone = 0, expectedNeighbors = 0, caveFaces = 0, other = 0;
                int faceMatches = 0, fluidFaces = 0;
                for (var direction : net.minecraft.util.math.Direction.values()) {
                    BlockPos neighborPos = pos.offset(direction);
                    if (expectedStone.contains(neighborPos.asLong())) expectedNeighbors++;
                    var neighbor = snapshot.getBlockState(neighborPos);
                    Block expectedNeighbor = expectedBlocks.get(neighborPos.asLong());
                    if (expectedNeighbor != null && neighbor.getBlock() == expectedNeighbor) faceMatches++;
                    if (!neighbor.getFluidState().isEmpty() || expectedNeighbor == Blocks.WATER || expectedNeighbor == Blocks.LAVA) fluidFaces++;
                    if (neighbor.isOf(Blocks.STONE)) stone++;
                    else if (neighbor.isAir()) caveFaces++;
                    else other++;
                }
                int localExpected = 0, localExact = 0, localMismatch = 0, exactStateMatches = 0, knownStates = 0;
                for (int dx = -2; dx <= 2; dx++) for (int dy = -2; dy <= 2; dy++) for (int dz = -2; dz <= 2; dz++) {
                    if (Math.abs(dx) + Math.abs(dy) + Math.abs(dz) > 3) continue;
                    BlockPos nearby = pos.add(dx, dy, dz);
                    Block expectedBlock = expectedBlocks.get(nearby.asLong());
                    if (expectedBlock != null) {
                        knownStates++;
                        if (snapshot.getBlockState(nearby).getBlock() == expectedBlock) exactStateMatches++;
                    }
                    if (!expectedStone.contains(nearby.asLong())) continue;
                    localExpected++;
                    if (snapshot.getBlockState(nearby).isOf(Blocks.STONE)) localExact++; else localMismatch++;
                }
                score = localExact * 100 / Math.max(1, localExpected) + expectedNeighbors * 8 + stone * 5;
                // Require a locally trustworthy simulation. Natural-rock evidence must be
                // a lone block almost enclosed by both simulated and observed stone.
                // Missing-air evidence is stricter: fully sealed and from an otherwise
                // almost untouched chunk, which rejects caves, mining and PvP explosions.
                // Reverse mismatch: one witnessed stone placement occupying a
                // seed-predicted non-stone voxel. Every surrounding face must
                // exactly match the seed, so cave boundaries cannot qualify.
                // A pre-existing reverse mismatch is valid when the local seed
                // result is exact around it. Chunk-wide accuracy is deliberately
                // not used here: ordinary ores elsewhere in the chunk used to
                // suppress every real isolated placement.
                accepted=faceMatches==6&&fluidFaces==0&&knownStates>=24
                        &&exactStateMatches>=knownStates-1
                        &&cleanSeedNeighborhood(pos,expectedBlocks,snapshot);
            }
            if (accepted) score = crafted ? 220 : type==Blocks.STONE ? 215
                    : 180 + observedFaces * 4 + Math.min(12, observedShell / 2);
            if (!accepted) {
                String id=net.minecraft.registry.Registries.BLOCK.getId(type).toString();
                String reason;
                if(type==Blocks.STONE) reason="reverse_stone_seed_envelope_failed";
                else if(component.size()!=1) reason="connected_component_"+component.size();
                else if(observedFaces<5) reason="not_observed_stone_isolated";
                else if(observedShell<20) reason="dirty_observed_stone_shell";
                else if(naturalRock(type)&&nearbySameType>0) reason="nearby_same_feature_"+nearbySameType;
                else if(naturalRock(type)) reason="natural_feature_envelope_failed";
                else reason="unsupported_without_live_update";
                rejectedReasons.merge(id+":"+reason,component.size(),Integer::sum);
                continue;
            }
            acceptedBlocks += component.size();
            acceptedComponents++;
            String id = net.minecraft.registry.Registries.BLOCK.getId(type).toString();
            acceptedTypes.merge(id, component.size(), Integer::sum);
            bestScore = Math.max(bestScore, score);
        }
        return new ShapeResult(acceptedBlocks, acceptedComponents,bestScore,Map.copyOf(acceptedTypes),
                Map.copyOf(rejectedReasons));
    }

    /** All Manhattan-distance 1-2 neighbours must match the seed exactly. */
    private static int seedShellMatches(BlockPos center,Map<Long,Block> expectedBlocks,
                                        WaterChunkSnapshot snapshot){
        int matches=0;
        for(int dx=-2;dx<=2;dx++)for(int dy=-2;dy<=2;dy++)for(int dz=-2;dz<=2;dz++){
            int distance=Math.abs(dx)+Math.abs(dy)+Math.abs(dz);
            if(distance==0||distance>2)continue;
            BlockPos pos=center.add(dx,dy,dz);Block expected=expectedBlocks.get(pos.asLong());
            if(expected!=null&&snapshot.getBlockState(pos).getBlock()==expected)matches++;
        }
        return matches;
    }

    /**
     * Accept a missing-stone edit only when it forms a tiny vertical dig shaft
     * through seed-predicted stone. Natural caves and blast/mining rooms spread
     * sideways and have a broken stone shell, so they fail both shape checks.
     */
    private static int missingStoneScore(List<BlockPos> component,
                                         Map<Long,Block> expectedBlocks,
                                         WaterChunkSnapshot snapshot,
                                         boolean reliableStoneBaseline,
                                         Set<Long> witnessedUpdates) {
        if(!reliableStoneBaseline||component.isEmpty()||component.size()>48) return 0;
        Set<Long> members=new HashSet<>();
        Set<Long> columns=new HashSet<>();
        int minY=Integer.MAX_VALUE,maxY=Integer.MIN_VALUE;
        for(BlockPos pos:component) {
            members.add(pos.asLong());
            columns.add((((long)pos.getX())<<32)^(pos.getZ()&0xffffffffL));
            minY=Math.min(minY,pos.getY());maxY=Math.max(maxY,pos.getY());
        }
        // One-block shafts are normal; tolerate one side-step from digging or
        // packet boundaries, but never accept rooms or cave-shaped components.
        if(columns.size()>2) return 0;
        int height=maxY-minY+1;
        if(component.size()<height||component.size()>height*2) return 0;
        boolean witnessed=component.stream().anyMatch(pos->witnessedUpdates.contains(pos.asLong()));
        if(component.size()<3&&!witnessed)return 0;
        int shell=0,stoneShell=0,fluid=0;
        for(BlockPos pos:component) for(var direction:new net.minecraft.util.math.Direction[]{
                net.minecraft.util.math.Direction.NORTH,net.minecraft.util.math.Direction.SOUTH,
                net.minecraft.util.math.Direction.EAST,net.minecraft.util.math.Direction.WEST}) {
            BlockPos neighbor=pos.offset(direction);
            if(members.contains(neighbor.asLong())) continue;
            shell++;
            Block expected=expectedBlocks.get(neighbor.asLong());
            var observed=snapshot.getBlockState(neighbor);
            if(expected==Blocks.STONE&&observed.isOf(Blocks.STONE)) stoneShell++;
            if(!observed.getFluidState().isEmpty()) fluid++;
        }
        if(shell==0||fluid>0||stoneShell!=shell) return 0;
        // A singleton needs complete enclosure; a real shaft earns confidence
        // from its repeated straight stone-lined shape.
        if(component.size()==1&&stoneShell!=shell) return 0;
        return 130+Math.min(40,component.size()*4);
    }

    /** A replacement must occupy one seed-stone voxel enclosed by stone on all six faces. */
    private static boolean fullyIsolatedInStone(BlockPos center,Map<Long,Block> expectedBlocks,
                                                WaterChunkSnapshot snapshot) {
        for(var direction:net.minecraft.util.math.Direction.values()) {
            BlockPos neighbor=center.offset(direction);
            if(expectedBlocks.get(neighbor.asLong())!=Blocks.STONE
                    ||!snapshot.getBlockState(neighbor).isOf(Blocks.STONE)) return false;
        }
        return true;
    }

    /**
     * A genuine isolated replacement must have an intact two-deep stone shell,
     * not merely six matching faces. This rejects the common singleton edges
     * produced by vanilla granite/diorite/andesite/gravel feature boundaries.
     */
    private static boolean cleanStoneShell(BlockPos center,Map<Long,Block> expectedBlocks,
                                           WaterChunkSnapshot snapshot) {
        int checked=0;
        for(int dx=-2;dx<=2;dx++)for(int dy=-2;dy<=2;dy++)for(int dz=-2;dz<=2;dz++) {
            int distance=Math.abs(dx)+Math.abs(dy)+Math.abs(dz);
            if(distance==0||distance>2)continue;
            BlockPos pos=center.add(dx,dy,dz);
            if(expectedBlocks.get(pos.asLong())!=Blocks.STONE
                    ||!snapshot.getBlockState(pos).isOf(Blocks.STONE))return false;
            checked++;
        }
        return checked==24;
    }

    /**
     * Confidence envelope for an already-existing natural-rock replacement.
     * Inner voxels carry more weight than distant voxels because a vanilla
     * feature boundary first becomes visible close to its singleton. Missing
     * seed samples at a chunk edge are ignored, but a minimum evidence mass is
     * required so an edge candidate cannot pass from only its six faces.
     */
    private static boolean cleanExtendedStoneEnvelope(BlockPos center,
                                                       Map<Long,Block> expectedBlocks,
                                                       WaterChunkSnapshot snapshot,
                                                       int radius) {
        long exactWeight=0L, evidenceWeight=0L;
        int known=0, exact=0, wrongExpected=0, wrongObserved=0;
        for(int dx=-radius;dx<=radius;dx++)
            for(int dy=-radius;dy<=radius;dy++)
                for(int dz=-radius;dz<=radius;dz++) {
                    int distance=Math.abs(dx)+Math.abs(dy)+Math.abs(dz);
                    if(distance==0||distance>radius)continue;
                    BlockPos pos=center.add(dx,dy,dz);
                    Block expected=expectedBlocks.get(pos.asLong());
                    if(expected==null)continue;
                    int weight=radius-distance+1;
                    known++;
                    evidenceWeight+=weight;
                    boolean seedStone=expected==Blocks.STONE;
                    boolean observedStone=snapshot.getBlockState(pos).isOf(Blocks.STONE);
                    if(seedStone&&observedStone) {
                        exact++;
                        exactWeight+=weight;
                    } else {
                        if(!seedStone)wrongExpected++;
                        if(!observedStone)wrongObserved++;
                    }
                }
        int minimumKnown=radius>=5?88:radius==4?54:34;
        if(known<minimumKnown||evidenceWeight==0L)return false;
        // Inner distance 1-2 is already required to be perfectly stone. In the
        // outer rings tolerate a small ore/feature crossing: rejecting on one
        // distant ore made clean human replacements practically invisible.
        // Seed-predicted cave boundaries remain heavily bounded because they
        // are the strongest source of natural reverse mismatches.
        int allowedObserved=radius>=5?6:radius==4?10:8;
        int allowedExpected=radius>=5?2:radius==4?4:3;
        if(wrongExpected>allowedExpected||wrongObserved>allowedObserved)return false;
        double confidence=exactWeight/(double)evidenceWeight;
        double threshold=radius>=5?0.965D:radius==4?0.930D:0.900D;
        return exact>=known-(allowedObserved+allowedExpected)&&confidence>=threshold;
    }

    /**
     * Rejects a high-signal block when it sits inside a base, structure, mined
     * room or PvP hole. One isolated edit may disagree with the seed; a built
     * area produces many disagreements in this compact neighborhood.
     */
    private static boolean cleanSeedNeighborhood(BlockPos center,
                                                 Map<Long, Block> expectedBlocks,
                                                 WaterChunkSnapshot snapshot) {
        int known = 0, mismatches = 0, closeMismatches = 0;
        for (int dx = -3; dx <= 3; dx++) for (int dy = -3; dy <= 3; dy++) for (int dz = -3; dz <= 3; dz++) {
            int manhattan = Math.abs(dx) + Math.abs(dy) + Math.abs(dz);
            if (manhattan > 4) continue;
            BlockPos pos = center.add(dx, dy, dz);
            Block expected = expectedBlocks.get(pos.asLong());
            if (expected == null) continue;
            known++;
            if (snapshot.getBlockState(pos).getBlock() != expected) {
                mismatches++;
                if (manhattan <= 2) closeMismatches++;
            }
        }
        // The candidate itself consumes one mismatch. A few feature/carver
        // differences are tolerated farther away; constructed surroundings are not.
        // Exactly isolated means the surrounding simulation is nearly exact.
        // The candidate consumes one mismatch; permit only two distant feature
        // differences and no second close mismatch.
        return known >= 58 && mismatches <= 3 && closeMismatches <= 1;
    }
    private void appendCalibration(Path output, ChunkPos pos, int compared, int expectedStone, int observedStone,
                                   int exactStone,int missing,int unexpected,ShapeResult shapes,int spoofFloor,
                                   Map<Integer,int[]> agreementByY,Map<String,Integer> transitions) throws IOException {
        Files.createDirectories(output);
        Path file = output.resolve("stone-calibration.tsv");
        boolean header = !Files.exists(file);
        try (var writer = Files.newBufferedWriter(file, StandardCharsets.UTF_8,
                StandardOpenOption.CREATE, StandardOpenOption.APPEND)) {
            if (header) writer.write("time\tchunk_x\tchunk_z\tcompared_blocks\tanti_esp_floor\texpected_stone\tobserved_stone\texact_stone\tbroad_replacements\tignored_reverse\taccepted_replacement_blocks\taccepted_components\tbest_shape_score\taccepted_types\trejected_candidates\tagreement_by_y(total/exact/mismatch)\texpected_to_observed_mismatches\trunning_observed_stone_accuracy\trunning_replacement_rate\trunning_reverse_rate\n");
            Map<Integer,String> layerLog=new TreeMap<>();
            agreementByY.forEach((y,value)->layerLog.put(y,value[0]+"/"+value[1]+"/"+value[2]));
            writer.write(Instant.now() + "\t" + pos.x + "\t" + pos.z + "\t" + compared + "\t"
                    + spoofFloor+"\t"+ expectedStone + "\t" + observedStone + "\t" + exactStone + "\t" + missing + "\t"
                    + unexpected + "\t" + shapes.blocks() + "\t" + shapes.components() + "\t" + shapes.bestScore() + "\t" + shapes.blocksByType() + "\t"+shapes.rejectedByReason()+"\t"
                    +layerLog+"\t"+transitions+"\t"
                    + percent(loggedExactStone, loggedObservedStone) + "\t"
                    + percent(loggedMissingStone, loggedExpectedStone) + "\t"
                    + percent(loggedUnexpectedStone, loggedObservedStone) + "\n");
        }
        Path metadata=output.resolve("README.txt");
        if(!Files.exists(metadata)) Files.writeString(metadata,
                "Legacy Chunk Finder calibration\nSeed: "+DONUT_SEED+"\nMinecraft: 1.21.11\nCompared Y: "+MIN_Y+".."+MAX_Y+" (stops below detected unexpected dense deepslate AntiESP)\n"
                        +"Baseline: vanilla native terrain/noise columns. It excludes final structures, surface features, terrain blending and server datapacks.\n"
                        +"stone-calibration.tsv records every received chunk, accepted anomalies, rejected candidate reasons and running agreement.\n",
                StandardCharsets.UTF_8,StandardOpenOption.CREATE_NEW);
    }

    private static String percent(long part, long total) {
        return String.format(Locale.ROOT, "%.5f", total == 0 ? 0.0 : part * 100.0 / total);
    }

    private void notifyFinding(Finding finding) {
        int x = finding.pos().getStartX() + 8;
        int y = 63;
        int z = finding.pos().getStartZ() + 8;
        com.zenya.utils.VanillaAdvancementToasts.chunkFinder(
                new net.minecraft.item.ItemStack(Blocks.CHEST),
                Text.literal(x+" "+y+" "+z).formatted(Formatting.LIGHT_PURPLE));
        if (mc.player != null) mc.player.playSound(
                net.minecraft.sound.SoundEvents.BLOCK_NOTE_BLOCK_BELL.value(), .72f, 2.0f);
    }

    @Override public void onRender(MatrixStack matrices, float delta) {
        drainCompleted();
        if (mc.world == null || mc.player == null || findings.isEmpty()) return;
        var camera = RenderUtils.getCamera();
        if (camera == null) return;
        var cam = RenderUtils.getCameraPos(camera);
        var batch = RenderUtils.beginVisualBatch(matrices);
        double maxRender = 200.0 * 16.0;
        double maxRenderSq = maxRender * maxRender;
        for (Finding finding : findings.values()) {
            double chunkX = finding.pos().getStartX() - cam.x;
            double chunkZ = finding.pos().getStartZ() - cam.z;
            if ((chunkX + 8) * (chunkX + 8) + (chunkZ + 8) * (chunkZ + 8) > maxRenderSq) continue;
            double plateY = 63.02 - cam.y;
            batch.renderFilledBox(chunkX, plateY, chunkZ, chunkX + 16.0, plateY + .09, chunkZ + 16.0,
                    new Color(55,255,45,108));
        }
        batch.flush();
    }
}
