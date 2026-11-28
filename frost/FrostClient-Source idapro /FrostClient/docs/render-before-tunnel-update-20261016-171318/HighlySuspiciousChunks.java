package com.zenya.module.modules.smps;

import com.zenya.module.Category;
import com.zenya.module.Module;
import com.zenya.module.ModuleManager;
import com.zenya.setting.*;
import com.zenya.utils.RenderUtils;
import com.zenya.utils.base.*;
import com.zenya.utils.base.BaseEvidence.*;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.Entity;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.entity.mob.EndermanEntity;
import net.minecraft.entity.SpawnGroup;
import net.minecraft.entity.EntityType;
import net.minecraft.registry.tag.FluidTags;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.Heightmap;
import net.minecraft.world.chunk.WorldChunk;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.s2c.play.BlockUpdateS2CPacket;
import net.minecraft.network.packet.s2c.play.ChunkDeltaUpdateS2CPacket;
import java.awt.Color;
import java.util.*;

/**
 * Aggressive base finder with cleaner plates and better calculation.
 * Fills holes in chunks for cleaner visualization.
 */
public final class HighlySuspiciousChunks extends Module {
    private static final double PLATE_Y = 63.0;
    
    private final Setting<Integer> confidence = new Setting<>("Confidence", 35, 0, 100);
    private final Setting<Double> growthThickness = new Setting<>("Growth Thickness", 0.22, 0.05, 2.0);
    private final Setting<Double> confirmedThickness = new Setting<>("Confirmed Thickness", 0.42, 0.05, 2.0);
    
    private final InfoSetting distanceInfo = new InfoSetting("Simulation Distance", "Waiting for world");
    private final InfoSetting areaInfo = new InfoSetting("Best Search Location", "Scanning");
    private final InfoSetting extentInfo = new InfoSetting("Search Coverage", "Scanning");
    private enum EvidenceKind {
        CONFIRMED(new Color(255, 54, 74), 0.48, 2.35f, 100),
        KELP(new Color(255, 245, 0), 0.48, 1.85f, 70),
        AMETHYST(new Color(255, 35, 235), 0.28, 1.75f, 75),
        VINES(new Color(0, 255, 235), 0.36, 2.10f, 80),
        DRIPSTONE(new Color(255, 185, 65), 0.34, 2.00f, 72),
        CULTIVATION(new Color(65, 255, 85), 0.24, 1.65f, 68),
        STEMS(new Color(175, 65, 255), 0.31, 1.90f, 64),
        SPREAD(new Color(145, 245, 175), 0.22, 1.55f, 45),
        RAIDED(new Color(255, 139, 48), 0.19, 1.55f, 90),
        ACTIVITY(new Color(232, 45, 62), 0.22, 1.60f, 40);

        final Color color; final double thickness; final float lineWidth; final int priority;
        EvidenceKind(Color color, double thickness, float lineWidth, int priority) {
            this.color=color; this.thickness=thickness; this.lineWidth=lineWidth; this.priority=priority;
        }
    }
    private record KindSignal(EvidenceKind kind, int weight, long tick) {}
    private static final class SiteHistory {
        int peak, supportedCycles, quietCycles, editBurst;
        long lastSeen, lastEdit, raidedUntil;
    }
    /** North, south, west, east — the four chunk edges a plate cell can share. */
    private static final int[][] EDGES = {{0, -1}, {0, 1}, {-1, 0}, {1, 0}};
    private record PlateEdge(boolean horizontal,int fixed,Color colour,float width) {}
    
    private final InfoSetting agreementInfo = new InfoSetting("Group Overlap", "Waiting for supported leads");
    
    private final Setting<Integer> plateAlpha = new Setting<>("Plate Alpha", 90, 0, 255);
    private final Setting<Integer> outlineAlpha = new Setting<>("Outline Alpha", 255, 0, 255);
    private final Setting<Integer> strongAlpha = new Setting<>("Strong Evidence Alpha", 112, 0, 255);
    private record GrowthGroup(Setting<Boolean> enabled,Setting<Color> colour,OptionMultiSelectSetting detections) {}
    private final EnumMap<EvidenceKind,GrowthGroup> groups=new EnumMap<>(EvidenceKind.class);
    private final StableChunkAreas stableAreas=new StableChunkAreas();
    private String lastGroupConfiguration="";
    private static final class GrowthObservation {
        final Cell cell;final String detector;final long first;long last,lastPass;int passes=1;
        final Set<Long> positions=new HashSet<>();
        GrowthObservation(Cell cell,String detector,long tick,long position){this.cell=cell;this.detector=detector;first=last=lastPass=tick;positions.add(position);}
        void record(long tick,long position){last=tick;if(positions.size()<64)positions.add(position);if(tick-lastPass>=20){passes=Math.min(100,passes+1);lastPass=tick;}}
    }
    private final Map<String,GrowthObservation> growthObservations=new HashMap<>();
    private final Map<Long,BlockState> growthStates=new LinkedHashMap<>();
    private final GrowthSnapshotScanner growthCensus=new GrowthSnapshotScanner();
    private final EnumMap<EvidenceKind,StableChunkAreas> groupStability=new EnumMap<>(EvidenceKind.class);
    private final EnumMap<EvidenceKind,List<Candidate>> groupAreas=new EnumMap<>(EvidenceKind.class);
    private final EnumMap<EvidenceKind,List<Candidate>> simulationAreas=new EnumMap<>(EvidenceKind.class);

    private int scanRadius = 12;
    private int lastConfidence = -1;
    private final HighlySuspiciousGeodeScanner sus = new HighlySuspiciousGeodeScanner(true);
    private final ChunkBandScanner band = new ChunkBandScanner((p,s) -> observe("band", p, s));
    private final PacketEvidence packets = new PacketEvidence();
    private final BaseEvidence evidence = new BaseEvidence();
    private final AdaptiveBaseline baseline = new AdaptiveBaseline();
    
    private List<Candidate> candidates = List.of();
    private final Map<Cell, Candidate> retainedCandidates = new LinkedHashMap<>();
    private List<BaseEvidence.Area> rankedAreas = List.of();
    private record Confirmation(String reason, int weight, long lastSeen) {}
    private final Map<Cell, Confirmation> directConfirmations = new HashMap<>();
    private final Map<Cell, MobClusterMemory> mobClusterMemory = new HashMap<>();
    private final Map<Cell, EnumMap<EvidenceKind, KindSignal>> kindSignals = new HashMap<>();
    private final Map<Cell, SiteHistory> siteHistory = new HashMap<>();
    private final Map<Long, BlockState> copperStates = new HashMap<>();

    private static final class MobCounts {
        int hostile;
        int passive;
        int concealed;
        final Set<EntityType<?>> types = new HashSet<>();

        int total() { return hostile + passive; }
    }

    private static final class MobClusterMemory {
        int streak;
        long lastSeen;
    }
    
    private long ticks;
    private long generation;
    private Object world;
    private int effectiveDistance;
    private AdaptiveBaseline.Profile profile;
    private Cell stableCore;
    private Cell challengerCore;
    private int challengerCycles;

    public HighlySuspiciousChunks() {
        super("Highly Suspicious Chunks", Category.DONUT);
        setDescription("Highlights possible base areas from persistent growth and calculated amethyst regions.");
        addSetting(confidence);
        addSetting(growthThickness);
        addSetting(confirmedThickness);
        addSetting(plateAlpha);
        addSetting(outlineAlpha);
        addSetting(strongAlpha);
        addSetting(new InfoSetting("Search Areas","Possible base locations - not proof of a base"));
        addSetting(new InfoSetting("Plate Guide","Full plates = search range; smaller areas stay visible"));
        addSetting(areaInfo);addSetting(extentInfo);addSetting(agreementInfo);addSetting(distanceInfo);
        addGroup(EvidenceKind.KELP,"Water Columns","kelp");
        addGroup(EvidenceKind.AMETHYST,"Amethyst Growth","amethyst");
        addGroup(EvidenceKind.VINES,"Hanging Vines","cave_vines","vines");
        addGroup(EvidenceKind.DRIPSTONE,"Slow Dripstone","dripstone");
        addGroup(EvidenceKind.CULTIVATION,"Mature Crops","crops","cocoa","berries");
        addGroup(EvidenceKind.STEMS,"Vertical Stalks","bamboo","sugar_cane","cactus");
        addGroup(EvidenceKind.SPREAD,"Ambient Spread",false,"glow_lichen","fungi","seagrass","saplings");
    }

    private static OptionEntry[] detectorOptions(){
        String[][] entries={
            {"kelp","Kelp","kelp"},{"seagrass","Seagrass","seagrass"},
            {"amethyst","Amethyst growth","amethyst_cluster"},{"cave_vines","Cave vines and glow berries","glow_berries"},
            {"glow_lichen","Glow lichen","glow_lichen"},{"vines","Vines","vine"},{"berries","Sweet berries","sweet_berries"},
            {"cocoa","Cocoa beans","cocoa_beans"},{"bamboo","Bamboo","bamboo"},{"crops","Crops, stems and nether wart","wheat"},
            {"sugar_cane","Sugar cane","sugar_cane"},{"cactus","Cactus","cactus"},{"saplings","Saplings and azalea","oak_sapling"},
            {"fungi","Mushrooms and fungi","red_mushroom"}
            ,{"dripstone","Pointed dripstone","pointed_dripstone"}
        };
        return Arrays.stream(entries).map(e->new OptionEntry(e[0],e[1],new net.minecraft.item.ItemStack(
            net.minecraft.registry.Registries.ITEM.get(net.minecraft.util.Identifier.ofVanilla(e[2]))))).toArray(OptionEntry[]::new);
    }

    private void addGroup(EvidenceKind kind,String name,String... defaults){
        addGroup(kind,name,true,defaults);
    }

    private void addGroup(EvidenceKind kind,String name,boolean enabledByDefault,String... defaults){
        GrowthGroup g=new GrowthGroup(new Setting<>(name+" Enabled",enabledByDefault),new Setting<>(name+" Colour",kind.color),
            new OptionMultiSelectSetting(name+" Detections",new LinkedHashSet<>(List.of(defaults)),detectorOptions()));
        groups.put(kind,g);addSetting(new SectionSetting(name));addSetting(g.enabled());addSetting(g.colour().visibleWhen(()->g.enabled().getValue()));addSetting(g.detections().visibleWhen(()->g.enabled().getValue()));
    }

    private boolean detectorEnabled(String detector){
        return groups.values().stream().anyMatch(g->g.enabled().getValue()&&g.detections().contains(detector));
    }
    private void markDetector(Cell cell,String detector,int weight){
        groups.forEach((kind,g)->{if(g.enabled().getValue()&&g.detections().contains(detector))markKind(cell,kind,weight);});
    }
    private void observe(String source,ChunkPos pos,List<Signal> signals){
        if(source.equals("band"))return;
        if(!detectorEnabled(source))return;
        Cell cell=new Cell(pos.x,pos.z);
        baseline.observe(source,cell,signals,ticks);evidence.observe(source,cell,baseline.adjust(signals),ticks);
        markDetector(cell,source,signals.stream().mapToInt(Signal::weight).max().orElse(1));
    }

    private void markKind(Cell cell, EvidenceKind kind, int weight) {
        var map = kindSignals.computeIfAbsent(cell, ignored -> new EnumMap<>(EvidenceKind.class));
        KindSignal old = map.get(kind);
        map.put(kind, new KindSignal(kind, old == null ? weight : Math.max(weight, old.weight()), ticks));
    }

    private void reset() {
        generation++;
        sus.onWorldChange();
        band.clear();
        packets.clear();
        evidence.clear();
        baseline.clear();
        candidates = List.of();
        stableAreas.clear();
        growthObservations.clear();growthStates.clear();groupStability.clear();groupAreas.clear();
        growthCensus.clear();
        simulationAreas.clear();
        retainedCandidates.clear();
        rankedAreas = List.of();
        directConfirmations.clear();
        mobClusterMemory.clear();
        kindSignals.clear();
        siteHistory.clear();
        copperStates.clear();
        ticks = 0;
        effectiveDistance = 0;
        world = mc.world;
        profile = null;
        stableCore = null;
        challengerCore = null;
        challengerCycles = 0;
        distanceInfo.setValue("Waiting for world");
        areaInfo.setValue("Scanning");
        extentInfo.setValue("Scanning");
        agreementInfo.setValue("Waiting for supported leads");
    }

    @Override public void onEnable() { reset(); }
    @Override public void onDisable() { reset(); world = null; }
    @Override public void onWorldChange() { reset(); }

    public void onChunkLoaded(WorldChunk chunk) {
        if (!isEnabled()) return;
        sus.onChunkLoaded(chunk);
    }

    public void onChunkUnloaded(WorldChunk chunk) {
        if (!isEnabled()) return;
        sus.onChunkUnloaded(chunk);
        band.chunkUnloaded(chunk.getPos());
        packets.onChunkUnloaded(chunk.getPos());
    }

    @Override public void onPacketReceive(Packet<?> packet) {
        packets.onPacket(packet, mc);
        if (!(packet instanceof BlockUpdateS2CPacket) && !(packet instanceof ChunkDeltaUpdateS2CPacket)) return;
        long epoch = generation;
        Object captured = mc.world;
        mc.execute(() -> {
            if (!isEnabled() || epoch != generation || mc.world != captured || world != captured) return;
            if (packet instanceof BlockUpdateS2CPacket update) blockUpdate(update.getPos(), update.getState());
            else if (packet instanceof ChunkDeltaUpdateS2CPacket delta) delta.visitUpdates(this::blockUpdate);
        });
    }

    private void blockUpdate(BlockPos pos, BlockState state) {

        String detector=growthDetector(state.getBlock());
        BlockState oldGrowth = growthStates.put(pos.asLong(),state);
        if(growthStates.size()>16384)growthStates.remove(growthStates.keySet().iterator().next());
        if(detector!=null&&(oldGrowth==null||!oldGrowth.equals(state))&&detectorEnabled(detector)){
            Cell cell=new Cell(pos.getX()>>4,pos.getZ()>>4);
            String key=detector+":"+cell.key();
            GrowthObservation observation=growthObservations.get(key);
            if(observation==null)growthObservations.put(key,new GrowthObservation(cell,detector,ticks,pos.asLong()));
            else observation.record(ticks,pos.asLong());
            packets.growthUpdateAt(pos);
            observe(detector,new ChunkPos(pos),List.of(new Signal(Family.GROWTH,detector.equals("amethyst")?20:14,
                "Observed "+detector+" update",false)));
        }
    }

    private boolean isOcean(BlockPos pos) {
        if (mc.world == null) return false;
        return mc.world.getBiome(pos).getKey().map(key -> key.getValue().getPath().contains("ocean")).orElse(false);
    }

    private void addConfirmation(Cell cell, String reason, int weight) {
        directConfirmations.merge(cell, new Confirmation(reason, weight, ticks), (oldValue, newValue) ->
                oldValue.reason().contains(newValue.reason())
                        ? new Confirmation(oldValue.reason(), Math.max(oldValue.weight(), newValue.weight()), ticks)
                        : new Confirmation(oldValue.reason() + "; " + newValue.reason(),
                                Math.min(48, Math.max(oldValue.weight(), newValue.weight())
                                        + Math.min(oldValue.weight(), newValue.weight())), ticks));
    }

    private void observeEntityMismatches() {
        if (mc.world == null) return;
        Set<Cell> seen = new HashSet<>();
        Map<Cell, Integer> undergroundMobs = new HashMap<>();
        Map<Cell, Integer> undergroundEndermen = new HashMap<>();
        Map<Cell, MobCounts> mobCounts = new HashMap<>();
        
        for (Entity entity : mc.world.getEntities()) {
            if (!(entity instanceof MobEntity) || entity == mc.player) continue;
            Cell cell = new Cell(entity.getChunkPos().x, entity.getChunkPos().z);
            SpawnGroup group = entity.getType().getSpawnGroup();
            if (group == SpawnGroup.MONSTER || group == SpawnGroup.CREATURE) {
                MobCounts counts = mobCounts.computeIfAbsent(cell, ignored -> new MobCounts());
                if (group == SpawnGroup.MONSTER) counts.hostile++;
                else counts.passive++;
                counts.types.add(entity.getType());
                int surface = mc.world.getTopY(Heightmap.Type.MOTION_BLOCKING_NO_LEAVES,
                        entity.getBlockX(), entity.getBlockZ());
                if (entity.getY() < 0 || entity.getY() <= surface - 12) counts.concealed++;
            }
            if (entity.getY() < 0) {
                undergroundMobs.merge(cell, 1, Integer::sum);
                if (entity instanceof EndermanEntity) undergroundEndermen.merge(cell, 1, Integer::sum);
            }
            if (!isOcean(entity.getBlockPos())) continue;
            if (entity.getType() == net.minecraft.entity.EntityType.BEE) continue;
            if (group != SpawnGroup.CREATURE) continue;
            if (!seen.add(cell)) continue;
            boolean rabbit = entity.getType() == net.minecraft.entity.EntityType.RABBIT;
            String reason = (rabbit ? "Rabbit" : "Land creature") + " present in an ocean biome";
            if(detectorEnabled("ocean-mob"))addConfirmation(cell, reason, rabbit ? 32 : 22);
            observe("ocean-mob", new ChunkPos(cell.x(), cell.z()), List.of(new Signal(Family.GROWTH,
                    rabbit ? 28 : 20, reason, true)));
        }
        
        undergroundEndermen.forEach((cell, count) -> {
            String reason = count + " " + (count == 1 ? "Enderman" : "Endermen") + " below Y0";
            if(detectorEnabled("underground-endermen"))addConfirmation(cell, reason, Math.min(20, 8 + count * 4));
            observe("underground-endermen", new ChunkPos(cell.x(), cell.z()), List.of(
                    new Signal(Family.GROWTH, Math.min(15, 6 + count * 3), reason, false)));
        });
        
        undergroundMobs.forEach((cell, count) -> {
            if (count < 5) return;
            String reason = count + " mobs concentrated below Y0";
            if(detectorEnabled("underground-density"))addConfirmation(cell, reason, Math.min(30, 15 + (count - 5) * 3));
            observe("underground-density", new ChunkPos(cell.x(), cell.z()), List.of(
                    new Signal(Family.GROWTH, Math.min(25, 12 + (count - 5) * 2), reason, count >= 12)));
        });

        // The supplied detector used two hostiles or four passive mobs anywhere
        // in render distance as a global flag.  Preserve those useful raw floors,
        // but localise them to a compact 3x3 cluster and require persistence plus
        // concealment before they can confirm an existing terrain/growth result.
        Set<Cell> sampled = new HashSet<>();
        for (Cell source : mobCounts.keySet()) {
            for (int dx = -1; dx <= 1; dx++) for (int dz = -1; dz <= 1; dz++)
                sampled.add(new Cell(source.x() + dx, source.z() + dz));
        }
        for (Cell cell : sampled) {
            int hostile = 0, passive = 0, concealed = 0, own = 0;
            Set<EntityType<?>> types = new HashSet<>();
            for (int dx = -1; dx <= 1; dx++) for (int dz = -1; dz <= 1; dz++) {
                MobCounts counts = mobCounts.get(new Cell(cell.x() + dx, cell.z() + dz));
                if (counts == null) continue;
                hostile += counts.hostile;
                passive += counts.passive;
                concealed += counts.concealed;
                types.addAll(counts.types);
                if (dx == 0 && dz == 0) own = counts.total();
            }
            int total = hostile + passive;
            boolean rawFloor = hostile >= 2 || passive >= 4;
            boolean compact = own >= 2;
            boolean contextual = concealed >= 4 || (total >= 10 && types.size() >= 2);
            MobClusterMemory memory = mobClusterMemory.computeIfAbsent(cell, ignored -> new MobClusterMemory());
            if (rawFloor && compact && contextual) {
                memory.streak = Math.min(12, memory.streak + 1);
                memory.lastSeen = ticks;
            } else {
                memory.streak = Math.max(0, memory.streak - 1);
                continue;
            }
            if (memory.streak < 2) continue;
            String reason = total + " persistent mobs in a compact local cluster ("
                    + concealed + " concealed, " + types.size() + " types)";
            int signalWeight = Math.min(24, 8 + concealed + Math.min(8, total / 2));
            observe("mob-cluster", new ChunkPos(cell.x(), cell.z()), List.of(
                    new Signal(Family.GROWTH, signalWeight, reason, memory.streak >= 4 && concealed >= 6)));
            if (memory.streak >= 3 && detectorEnabled("mob-cluster")) {
                int confirmationWeight = Math.min(34, 12 + concealed * 2
                        + Math.min(8, types.size() * 2));
                addConfirmation(cell, reason, confirmationWeight);
            }
        }
        mobClusterMemory.entrySet().removeIf(entry -> ticks - entry.getValue().lastSeen > 80);
    }

    private static String growthDetector(Block block){
        String p=net.minecraft.registry.Registries.BLOCK.getId(block).getPath();
        if(p.equals("kelp")||p.equals("kelp_plant"))return "kelp";
        if(p.contains("seagrass"))return "seagrass";
        if(p.contains("amethyst"))return "amethyst";
        if(p.contains("cave_vines"))return "cave_vines";
        if(p.equals("glow_lichen"))return "glow_lichen";
        if(p.equals("pointed_dripstone"))return "dripstone";
        if(p.equals("vine")||p.contains("weeping_vines")||p.contains("twisting_vines"))return "vines";
        if(p.contains("sweet_berry"))return "berries";
        if(p.equals("cocoa"))return "cocoa";
        if(p.equals("bamboo")||p.equals("bamboo_sapling"))return "bamboo";
        if(p.equals("sugar_cane"))return "sugar_cane";
        if(p.equals("cactus"))return "cactus";
        if(p.contains("sapling")||p.contains("propagule")||p.contains("azalea"))return "saplings";
        if(p.equals("red_mushroom")||p.equals("brown_mushroom")||p.endsWith("_fungus"))return "fungi";
        if(block==Blocks.WHEAT||block==Blocks.CARROTS||block==Blocks.POTATOES||block==Blocks.BEETROOTS
            ||block==Blocks.NETHER_WART||block==Blocks.MELON_STEM||block==Blocks.PUMPKIN_STEM
            ||p.contains("torchflower")||p.contains("pitcher_crop"))return "crops";
        return null;
    }

    @Override public void onTick() {
        if (mc.world == null || mc.player == null) { if (world != null) reset(); return; }
        if (world != mc.world) reset();
        String configuration=groups.values().stream().map(g->g.enabled().getValue()+":"+new TreeSet<>(g.detections().getValue()))
            .collect(java.util.stream.Collectors.joining("|"));
        if(!configuration.equals(lastGroupConfiguration)){reset();lastGroupConfiguration=configuration;}
        ticks++;
        
        scanRadius = 12;
        ChunkPos current = mc.player.getChunkPos();
        Cell center = new Cell(current.x, current.z);
        
        // Triangulate with maximum simulation distance
        int reported = mc.world.getSimulationDistance();
        int packetMax = packets.reportedSimDistance();
        int spreadFloor = packets.growthSpreadFloor();
        int packetCapped = Math.min(packetMax, reported * 2);
        int distance = Math.max(Math.max(reported, packetCapped), spreadFloor);
        distance = Math.max(2, Math.min(PacketEvidence.MAX_SIM_DISTANCE, distance));
        
        if (distance != effectiveDistance) {
            effectiveDistance = distance;
        }
        
        distanceInfo.setValue("Growth search reach " + Math.max(2,Math.min(12,reported)) + " chunks; full-strength range plates");
        
        if (ticks % 10 == 1) {
            List<BlockPos> players = new ArrayList<>();
            for (PlayerEntity player : mc.world.getPlayers()) players.add(player.getBlockPos());
            if (players.isEmpty()) packets.clearPlayers();
            else packets.notePlayers(players);

        }
        
        if (profile == null || lastConfidence != confidence.getValue() || ticks % 60 == 1) {
            boolean confidenceChanged = lastConfidence != -1 && lastConfidence != confidence.getValue();
            lastConfidence = confidence.getValue();
            baseline.update(center, scanRadius, ticks);
            profile = baseline.profile(confidence.getValue(), true);
            if (confidenceChanged) {retainedCandidates.clear();stableAreas.clear();groupStability.clear();groupAreas.clear();}
            sus.configureEvidenceScan(profile.sensitivity(), scanRadius);
            band.setClusterMinimum(Math.max(4, profile.sensitivity()));
        }
        
        sus.configureEvidenceDistance(effectiveDistance);
        sus.onTick();
        growthCensus.tick(scanRadius,HighlySuspiciousChunks::growthDetector);
        // Loaded-growth census supplies non-cluster leads; packet frequency is not evidence.
        // Neither static vegetation nor repeated growth proves a hidden player.
        
        if (ticks % 10 != 0) return;

        // Habitat-relative anomalies supply tentative inspection regions;
        // ordinary vegetation cannot become a confirmed base on its own.
        List<Candidate> ranked=calculateGrowthAreas(center);
        candidates=ranked;

        for (Candidate candidate : candidates) {
            retainedCandidates.merge(candidate.cell(), candidate,
                    (oldValue, newValue) -> newValue.score() >= oldValue.score() ? newValue : oldValue);
        }
        pruneRetained(center);
        rankedAreas = BaseEvidence.areas(candidates);
        
        var areas = rankedAreas;
        Map<Cell,Integer> coverage=new HashMap<>();
        for(EvidenceKind kind:groups.keySet())if(kindEnabled(kind)) {
            Set<Cell> displayed=new HashSet<>();
            for(Candidate c:groupAreas.getOrDefault(kind,List.of()))displayed.add(c.cell());
            for(Candidate c:simulationAreas.getOrDefault(kind,List.of()))displayed.add(c.cell());
            for(Cell cell:displayed)coverage.merge(cell,1,Integer::sum);
        }
        long shared=coverage.values().stream().filter(count->count>=2).count();
        agreementInfo.setValue(shared==0?"No shared search range yet":shared+" search chunks shared by 2+ groups");
        if (areas.isEmpty()) {
            areaInfo.setValue(coverage.isEmpty()?"Scanning - no supported area yet":"Broad search range only - no narrowed target yet");
            extentInfo.setValue("Scanned " + growthCensus.scannedChunks() + " loaded chunks; " + coverage.size() + " full range plates");
        } else {
            var area = areas.getFirst();
            var core = area.core();
            int digX = core.cell().x() * 16 + 8, digZ = core.cell().z() * 16 + 8;
            int w = area.maxX() - area.minX() + 1, h = area.maxZ() - area.minZ() + 1;
            String size = w + "x" + h + " chunks" + (area.cells().size() < w * h ? " (" + area.cells().size() + " cells)" : "");
            areaInfo.setValue("Inspect X " + digX + ", Z " + digZ + " first (not confirmed)");
            extentInfo.setValue(areas.size() + " probable area" + (areas.size() == 1 ? "" : "s") + "; best " + size + "; " + coverage.size() + " filled chunks");
        }
    }

    private List<Candidate> calculateGrowthAreas(Cell center) {
        Map<Cell,Candidate> union=new LinkedHashMap<>();
        Map<Cell,EnumSet<EvidenceKind>> agreement=new HashMap<>();
        List<GrowthSearchAreas.Snapshot> census=growthCensus.snapshots();
        growthObservations.entrySet().removeIf(e->ticks-e.getValue().last>1200
            ||Math.max(Math.abs(e.getValue().cell.x()-center.x()),Math.abs(e.getValue().cell.z()-center.z()))>scanRadius+2);
        for(var entry:groups.entrySet()) {
            EvidenceKind kind=entry.getKey();GrowthGroup group=entry.getValue();
            if(!group.enabled().getValue()||group.detections().getValue().isEmpty()) {
                groupAreas.remove(kind);groupStability.remove(kind);simulationAreas.remove(kind);continue;
            }
            Map<Cell,Candidate> area=new LinkedHashMap<>();
            // Every group owns its result. A stronger result from another group
            // must not suppress this group's evidence at the same coordinates.
            if(group.detections().contains("amethyst")) {
                Set<Cell> amethyst=new HashSet<>();
                for(long key:sus.evidenceRegionCells()) {
                    Cell c=new Cell((int)(key>>32),(int)key);
                    amethyst.add(c);
                }
                List<Cell> grown=sus.geodeEvidence().stream().filter(HighlySuspiciousGeodeScanner.GeodeEvidence::grown)
                        .map(g->new Cell((g.minX()+g.maxX())/2,(g.minZ()+g.maxZ())/2)).distinct().toList();
                // Two nearby geodes can yield an overlap almost as large as
                // one whole simulation square. Require spatial separation
                // before displaying it as a localized inspection area.
                for(Candidate c:GrowthSearchAreas.amethystAreas(amethyst,grown,effectiveDistance,confidence.getValue()))
                    if(Math.max(Math.abs(c.cell().x()-center.x()),Math.abs(c.cell().z()-center.z()))<=scanRadius)area.put(c.cell(),c);
            }
            // Non-cluster evidence is loaded growth, never packet frequency.
            var selected=new HashSet<>(group.detections().getValue());selected.remove("amethyst");
            int growthReach=GrowthSearchAreas.simulationReach(mc.world.getSimulationDistance());
            var rangeLeads=GrowthSearchAreas.snapshotAreas(census,selected,confidence.getValue());
            for(Candidate c:GrowthSearchAreas.snapshotSearchAreas(census,selected,center,scanRadius,
                    growthReach,confidence.getValue()))
                area.merge(c.cell(),c,(old,next)->next.score()>old.score()?next:old);
            // Isolated leads retain their broad simulation-range search area.
            // Nearby leads replace that range with the compact calculated
            // overlap above; rescanning cannot create extra source leads.
            simulationAreas.put(kind,GrowthSearchAreas.simulationFootprints(
                    GrowthSearchAreas.isolatedLeads(rangeLeads,growthReach),center,scanRadius,growthReach));
            List<Candidate> stable=groupStability.computeIfAbsent(kind,ignored->new StableChunkAreas())
                .update(GrowthSearchAreas.compactRegions(area.values()),center,scanRadius+2);
            stable=GrowthSearchAreas.compactRegions(stable);
            groupAreas.put(kind,stable);
            for(Candidate c:stable){
                union.merge(c.cell(),c,(old,next)->next.score()>old.score()?next:old);
                agreement.computeIfAbsent(c.cell(),ignored->EnumSet.noneOf(EvidenceKind.class)).add(kind);
            }
        }
        // Different growth mechanisms agreeing at one position improve its
        // inspection rank. They remain possible locations, never confirmations.
        union.replaceAll((cell,c)->{
            int groups=agreement.getOrDefault(cell,EnumSet.noneOf(EvidenceKind.class)).size();
            if(groups<2)return c;
            List<String> reasons=new ArrayList<>(c.reasons());
            reasons.add(groups+" independent growth groups overlap here");
            return new Candidate(cell,Math.min(79,c.score()+Math.min(18,(groups-1)*7)),
                    c.geodes(),c.high(),List.copyOf(reasons));
        });
        return List.copyOf(union.values());
    }

    private List<Candidate> applyLocationPrior(List<Candidate> ranked, Cell scanCenter) {
        if (ranked.isEmpty() || mc.world == null) return ranked;
        ArrayList<Candidate> adjusted = new ArrayList<>(ranked.size());
        for (Candidate candidate : ranked) {
            int worldX = candidate.cell().x() * 16 + 8, worldZ = candidate.cell().z() * 16 + 8;
            int[][] offsets = {{0,0},{-8,-8},{8,-8},{-8,8},{8,8},{-24,0},{24,0},{0,-24},{0,24}};
            int[] heights = new int[offsets.length];
            Set<String> biomes = new HashSet<>();
            int waterSurfaces = 0;
            for (int i = 0; i < offsets.length; i++) {
                int x = worldX + offsets[i][0], z = worldZ + offsets[i][1];
                int y = mc.world.getTopY(Heightmap.Type.MOTION_BLOCKING_NO_LEAVES, x, z);
                heights[i] = y;
                BlockPos surface = new BlockPos(x, Math.max(mc.world.getBottomY(), y - 1), z);
                if (!mc.world.getFluidState(surface).isEmpty()) waterSurfaces++;
                mc.world.getBiome(surface).getKey().ifPresent(key -> biomes.add(key.getValue().toString()));
            }
            int min = Arrays.stream(heights).min().orElse(63), max = Arrays.stream(heights).max().orElse(63);
            double average = Arrays.stream(heights).average().orElse(63);
            int relief = max - min;
            double variance = 0;
            for (int height : heights) variance += (height - average) * (height - average);
            double roughness = Math.sqrt(variance / heights.length);

            // Use terrain only as a bounded prior.  Moderate relief supplies a
            // mix of outlook and concealment; nearby water and biome edges are
            // useful access/context cues.  None of these can create a candidate
            // or mark it confirmed without real scanner evidence.
            int refugeProspect = relief >= 5 && relief <= 28 ? 6
                    : relief >= 2 && relief <= 40 ? 2 : relief <= 1 ? -4 : -3;
            int elevation = average >= 70 && average <= 105 ? 2 : average < 54 ? -2 : 0;
            int waterAccess = waterSurfaces >= 3 ? 3 : waterSurfaces > 0 ? 1 : 0;
            int edgeContext = biomes.size() >= 2 && biomes.size() <= 4 ? 2 : 0;
            int complexity = roughness >= 2.0 && roughness <= 13.0 ? 2 : roughness > 22 ? -2 : 0;
            int edgeDistance = Math.max(Math.abs(candidate.cell().x() - scanCenter.x()),
                    Math.abs(candidate.cell().z() - scanCenter.z()));
            int incompleteEdge = edgeDistance >= scanRadius - 1 ? -4 : 0;
            int prior = Math.max(-8, Math.min(10,
                    refugeProspect + elevation + waterAccess + edgeContext + complexity + incompleteEdge));
            int score = Math.max(0, Math.min(candidate.high() ? 99 : 79, candidate.score() + prior));
            List<String> reasons = new ArrayList<>(candidate.reasons());
            reasons.add("Terrain siting context " + (prior >= 0 ? "+" : "") + prior);
            adjusted.add(new Candidate(candidate.cell(), score, candidate.geodes(), candidate.high(), List.copyOf(reasons)));
        }
        return adjusted.stream().sorted(Comparator.comparing(Candidate::high).reversed()
                .thenComparing(Comparator.comparingInt(Candidate::score).reversed())).toList();
    }

    private List<Candidate> focusTrails(List<Candidate> ranked) {
        if (ranked.isEmpty()) {
            challengerCore = null; challengerCycles = 0;
            return List.of();
        }
        List<BaseEvidence.Area> areas = new ArrayList<>(BaseEvidence.areas(ranked));
        areas.sort(Comparator.comparingInt((BaseEvidence.Area a) -> focusValue(a.core())).reversed());

        // A new maximum must remain decisively better for three scoring passes.
        // This prevents a mob entering one chunk or a single packet burst from
        // making the calculated base location bounce across the screen.
        Candidate incumbent = stableCore == null ? null : ranked.stream()
                .filter(c -> c.cell().equals(stableCore)).findFirst().orElse(null);
        Candidate leader = areas.getFirst().core();
        if (incumbent != null && !leader.cell().equals(stableCore)) {
            int margin = focusValue(leader) - focusValue(incumbent);
            if (margin < 22) {
                BaseEvidence.Area anchoredArea = areas.stream().filter(a -> a.cells().stream()
                        .anyMatch(c -> c.cell().equals(stableCore))).findFirst().orElse(null);
                if (anchoredArea != null) { areas.remove(anchoredArea); areas.addFirst(anchoredArea); }
                challengerCore = null; challengerCycles = 0;
            } else {
                if (leader.cell().equals(challengerCore)) challengerCycles++; else {
                    challengerCore = leader.cell(); challengerCycles = 1;
                }
                if (challengerCycles < 3) {
                    BaseEvidence.Area anchoredArea = areas.stream().filter(a -> a.cells().stream()
                            .anyMatch(c -> c.cell().equals(stableCore))).findFirst().orElse(null);
                    if (anchoredArea != null) { areas.remove(anchoredArea); areas.addFirst(anchoredArea); }
                } else { stableCore = leader.cell(); challengerCore = null; challengerCycles = 0; }
            }
        } else if (incumbent == null) {
            stableCore = leader.cell(); challengerCore = null; challengerCycles = 0;
        }

        if (stableCore != null && !areas.isEmpty()) {
            BaseEvidence.Area anchored = null;
            Candidate anchor = null;
            for (BaseEvidence.Area area : areas) {
                for (Candidate candidate : area.cells()) {
                    if (candidate.cell().equals(stableCore)) {
                        anchored = area;
                        anchor = candidate;
                        break;
                    }
                }
            }
            if (anchored != null && anchor != null && focusValue(anchor) >= focusValue(areas.getFirst().core()) - 22) {
                areas.remove(anchored);
                areas.addFirst(anchored);
            }
        }
        
        ArrayList<Candidate> focused = new ArrayList<>();
        Cell selectedCore = null;
        int areaLimit = Math.min(7, areas.size());
        
        for (int index = 0; index < areaLimit; index++) {
            BaseEvidence.Area area = areas.get(index);
            Candidate core = area.core();
            
            if (index == 0 && stableCore != null) {
                Candidate anchored = area.cells().stream().filter(c -> c.cell().equals(stableCore)).findFirst().orElse(null);
                if (anchored != null && focusValue(anchored) >= focusValue(core) - 22) core = anchored;
            }
            
            if (confidence.getValue() >= 85 && (!core.high() || core.geodes() < 2)) continue;
            if (!core.high() && core.score() < profile.minScore() + 3) continue;
            
            Map<Cell, Candidate> pool = new HashMap<>();
            int contourFloor = Math.max(profile.minScore(), core.score() - (confidence.getValue() >= 85 ? 8 : 12));
            
            for (Candidate candidate : area.cells()) {
                if ((candidate.score() >= contourFloor && candidate.geodes() >= Math.max(1, core.geodes() - 1))
                        || candidate.high()) pool.put(candidate.cell(), candidate);
            }
            if (!pool.containsKey(core.cell())) pool.put(core.cell(), core);
            if (selectedCore == null) selectedCore = core.cell();
            
            // Fill holes by requiring fewer neighbors for inclusion
            Set<Cell> dense = new HashSet<>();
            for (Candidate candidate : pool.values()) {
                int neighbors = 0;
                for (int dx = -1; dx <= 1; dx++) {
                    for (int dz = -1; dz <= 1; dz++) {
                        if (dx == 0 && dz == 0) continue;
                        if (pool.containsKey(new Cell(candidate.cell().x() + dx, candidate.cell().z() + dz))) neighbors++;
                    }
                }
                // Lower threshold to fill holes
                if (candidate.cell().equals(core.cell()) || candidate.high() || neighbors >= 2) dense.add(candidate.cell());
            }
            
            ArrayList<Candidate> contour = new ArrayList<>();
            Set<Cell> used = new HashSet<>();
            ArrayDeque<Cell> open = new ArrayDeque<>();
            open.add(core.cell());
            // Follow the entire connected calculated contour instead of
            // clipping every strong trail to an arbitrary small plate.
            int limit = Math.min(512, Math.max(96, area.cells().size()));
            
            while (!open.isEmpty() && contour.size() < limit) {
                Cell cell = open.removeFirst();
                if (!used.add(cell) || !dense.contains(cell)) continue;
                Candidate current = pool.get(cell);
                if (current == null) continue;
                contour.add(current);
                for (int dx = -1; dx <= 1; dx++) {
                    for (int dz = -1; dz <= 1; dz++) {
                        if (dx == 0 && dz == 0) continue;
                        Cell next = new Cell(cell.x() + dx, cell.z() + dz);
                        if (dense.contains(next) && !used.contains(next)) open.addLast(next);
                    }
                }
            }
            focused.addAll(contour);
        }
        
        focused.sort(Comparator.comparing(Candidate::high).reversed()
                .thenComparing(Comparator.comparingInt(Candidate::score).reversed()));
        if (focused.isEmpty()) stableCore = null;
        else if (stableCore == null) stableCore = selectedCore;
        return List.copyOf(focused);
    }

    private void updateSiteHistory(List<Candidate> current, Cell center) {
        Map<Cell, Candidate> present = new HashMap<>();
        for (Candidate candidate : current) {
            present.put(candidate.cell(), candidate);
            SiteHistory h = siteHistory.computeIfAbsent(candidate.cell(), ignored -> new SiteHistory());
            h.peak = Math.max(h.peak, candidate.score());
            if (candidate.high() || candidate.score() >= (profile == null ? 72 : profile.highScore() - 6))
                h.supportedCycles = Math.min(20, h.supportedCycles + 1);
            h.quietCycles = 0; h.lastSeen = ticks;

        }
        for (var entry : siteHistory.entrySet()) {
            Cell cell = entry.getKey(); SiteHistory h = entry.getValue();
            if (!present.containsKey(cell) && ticks - h.lastSeen <= 120) h.quietCycles++;
            // "Possibly raided" is deliberately conservative: the site first
            // had to be strongly and repeatedly supported, then suffer a burst
            // of block changes while its former evidence disappeared.
            if (h.supportedCycles >= 4 && h.quietCycles >= 3 && h.editBurst >= 8
                    && ticks - h.lastEdit <= 240) {
                h.raidedUntil = ticks + 1200;
                markDetector(cell,"disruption",35);
            }
            if (ticks - h.lastEdit > 240) h.editBurst = Math.max(0, h.editBurst - 1);
        }
        siteHistory.entrySet().removeIf(e -> ticks - Math.max(e.getValue().lastSeen, e.getValue().lastEdit) > 2400
                || Math.max(Math.abs(e.getKey().x()-center.x()), Math.abs(e.getKey().z()-center.z())) > scanRadius + 8);
        kindSignals.entrySet().removeIf(e -> {
            e.getValue().entrySet().removeIf(k -> ticks-k.getValue().tick() > (k.getKey()==EvidenceKind.RAIDED ? 1200 : 600));
            return e.getValue().isEmpty();
        });
    }

    private EvidenceKind kindFor(Cell cell, Candidate candidate) {

        EvidenceKind best=groups.keySet().stream().filter(this::kindEnabled).findFirst().orElse(EvidenceKind.ACTIVITY);
        double bestVote=0;
        if(candidate.geodes()>0)for(var e:groups.entrySet())if(kindEnabled(e.getKey())&&e.getValue().detections().contains("amethyst")){best=e.getKey();bestVote=8;break;}
        for (var entry : kindSignals.entrySet()) {
            int distance = Math.max(Math.abs(cell.x()-entry.getKey().x()), Math.abs(cell.z()-entry.getKey().z()));
            if (distance > 4) continue;
            for (KindSignal signal : entry.getValue().values()) {
                if(!kindEnabled(signal.kind()))continue;
                double vote = signal.weight() * (5.0-distance) / 5.0 + signal.kind().priority * .08;
                if (vote > bestVote || (vote == bestVote && signal.kind().priority > best.priority)) {
                    bestVote=vote; best=signal.kind();
                }
            }
        }
        SiteHistory h=siteHistory.get(cell);
        if(h!=null&&h.raidedUntil>ticks)for(var e:groups.entrySet())if(kindEnabled(e.getKey())&&e.getValue().detections().contains("disruption"))return e.getKey();
        return best;
    }

    private boolean kindEnabled(EvidenceKind kind){
        GrowthGroup g=groups.get(kind);return g!=null&&g.enabled().getValue()&&!g.detections().getValue().isEmpty();
    }

    private static int focusValue(Candidate candidate) {
        return candidate.score() + candidate.geodes() * 14 + candidate.reasons().size() * 5 + (candidate.high() ? 60 : 0);
    }

    private List<Candidate> applyConfirmationScores(List<Candidate> ranked) {
        directConfirmations.entrySet().removeIf(entry -> ticks - entry.getValue().lastSeen() > 300);
        List<Map.Entry<Cell, Confirmation>> confirms = new ArrayList<>(directConfirmations.entrySet());
        
        for (Cell cell : detectorEnabled("cross-veins")?band.lineCells():Set.<Cell>of()) {
            confirms.add(Map.entry(cell, new Confirmation(
                    "Sealed 7+ stone/diorite/andesite/granite cross-vein", 30, ticks)));
        }
        // A static copper palette can occur in generated structures. It only
        // colours an existing result; confirmation requires an observed stage
        // transition, recorded in blockUpdate above.

        if (confirms.isEmpty() || ranked.isEmpty()) return ranked;
        ArrayList<Candidate> out = new ArrayList<>(ranked.size());
        int highThreshold = profile == null ? 82 : profile.highScore();
        
        for (Candidate candidate : ranked) {
            int strongest = 0, secondary = 0, nearest = 99;
            String strongestReason = null;
            
            for (var entry : confirms) {
                int distance = Math.max(Math.abs(candidate.cell().x() - entry.getKey().x()),
                        Math.abs(candidate.cell().z() - entry.getKey().z()));
                if (distance > 4) continue;
                double spatial = (5.0 - distance) / 5.0;
                double overlap = Math.min(1.5, 0.85 + candidate.geodes() * 0.18);
                int vote = (int) Math.round(entry.getValue().weight() * spatial * overlap);
                if (vote > strongest) {
                    secondary = strongest;
                    strongest = vote;
                    strongestReason = entry.getValue().reason();
                    nearest = distance;
                } else if (vote > secondary) {
                    secondary = vote;
                }
            }
            
            if (strongest == 0) {
                out.add(candidate);
                continue;
            }
            
            int bonus = Math.min(45, strongest + secondary / 2);
            int adjusted = Math.min(99, candidate.score() + bonus);
            
            boolean confirmed = candidate.high() || (candidate.geodes() > 0
                    && candidate.score() >= (profile == null ? 42 : profile.minScore())
                    && adjusted >= highThreshold - 4);
            
            List<String> reasons = new ArrayList<>(candidate.reasons());
            reasons.add("Confirmation +" + bonus + " near calculated growth core (" + nearest + " chunk"
                    + (nearest == 1 ? "" : "s") + "): " + strongestReason);
            out.add(new Candidate(candidate.cell(), adjusted, candidate.geodes(), confirmed, List.copyOf(reasons)));
        }
        
        return out.stream().sorted(Comparator.comparing(Candidate::high).reversed()
                .thenComparing(Comparator.comparingInt(Candidate::score).reversed())).toList();
    }

    private void pruneRetained(Cell center) {
        Set<Cell> active = new HashSet<>();
        candidates.forEach(c -> active.add(c.cell()));
        retainedCandidates.entrySet().removeIf(entry -> !active.contains(entry.getKey())
                && Math.abs(entry.getKey().x() - center.x()) <= scanRadius
                && Math.abs(entry.getKey().z() - center.z()) <= scanRadius);
        if (retainedCandidates.size() <= 512) return;
        List<Map.Entry<Cell, Candidate>> weakest = new ArrayList<>(retainedCandidates.entrySet());
        weakest.sort(Comparator.comparingInt(entry -> focusValue(entry.getValue())));
        for (int i = 0; i < weakest.size() - 512; i++) retainedCandidates.remove(weakest.get(i).getKey());
    }

    public static HighlySuspiciousChunks getInstance() {
        return ModuleManager.INSTANCE.getModuleByName("Highly Suspicious Chunks") instanceof HighlySuspiciousChunks
            ? (HighlySuspiciousChunks) ModuleManager.INSTANCE.getModuleByName("Highly Suspicious Chunks")
            : null;
    }

    public boolean isChunkSuspicious(ChunkPos pos) {
        if (candidates.isEmpty()) return false;
        for (Candidate candidate : candidates) {
            if (candidate.cell().x() == pos.x && candidate.cell().z() == pos.z) {
                return candidate.high();
            }
        }
        return false;
    }

    public boolean isChunkFlagged(ChunkPos pos) {
        Cell cell = new Cell(pos.x, pos.z);
        return candidates.stream().anyMatch(candidate -> candidate.cell().equals(cell));
    }

    public ChunkPos getNearestFlaggedChunk(ChunkPos center, int radius, java.util.function.Predicate<ChunkPos> eligible) {
        return candidates.stream().map(c -> new ChunkPos(c.cell().x(), c.cell().z()))
            .filter(p -> Math.hypot(p.x - center.x, p.z - center.z) <= radius && eligible.test(p))
            .min(java.util.Comparator.comparingDouble(p -> Math.hypot(p.x - center.x, p.z - center.z)))
            .orElse(null);
    }

    public ChunkPos getNearestSuspiciousChunk(ChunkPos center, int radius) {
        return getNearestSuspiciousChunk(center, radius, p -> true);
    }

    public ChunkPos getNearestSuspiciousChunk(ChunkPos center, int radius, java.util.function.Predicate<ChunkPos> eligible) {
        if (candidates.isEmpty()) return null;
        ChunkPos nearest = null;
        double minDist = Double.MAX_VALUE;
        for (Candidate candidate : candidates) {
            if (!candidate.high()) continue;
            ChunkPos candidatePos = new ChunkPos(candidate.cell().x(), candidate.cell().z());
            if (!eligible.test(candidatePos)) continue;
            double dist = Math.sqrt(Math.pow(candidatePos.x - center.x, 2) + Math.pow(candidatePos.z - center.z, 2));
            if (dist <= radius && dist < minDist) {
                minDist = dist;
                nearest = candidatePos;
            }
        }
        return nearest;
    }

    @Override public void onRender(MatrixStack matrices, float delta) {
        if (mc.world == null || mc.player == null || (candidates.isEmpty()&&simulationAreas.values().stream().allMatch(List::isEmpty))) return;
        if (plateAlpha.getValue() == 0 && strongAlpha.getValue() == 0 && outlineAlpha.getValue()==0) return;
        var camera = RenderUtils.getCamera();
        if (camera == null) return;
        var cam = RenderUtils.getCameraPos(camera);
        var batch = RenderUtils.beginVisualBatch(matrices);
        
        double renderDistance = Math.max(96, mc.options.getClampedViewDistance() * 16.0);
        record DisplayPlate(Candidate candidate,EvidenceKind kind,GrowthSearchAreas.PlateLayer layer) {}
        Map<Cell,DisplayPlate> visible=new LinkedHashMap<>();
        for(EvidenceKind kind:groups.keySet()) {
            if(!kindEnabled(kind))continue;
            Map<Cell,Candidate> plateCells=new LinkedHashMap<>();
            for(Candidate candidate:simulationAreas.getOrDefault(kind,List.of()))plateCells.put(candidate.cell(),candidate);
            for(Candidate candidate:groupAreas.getOrDefault(kind,List.of()))plateCells.put(candidate.cell(),candidate);
            Set<Cell> core=new HashSet<>();
            for(Candidate candidate:groupAreas.getOrDefault(kind,List.of()))core.add(candidate.cell());
            // Size belongs to the connected core/range independently. A small
            // interior core should not inherit the size of its broad footprint.
            for(boolean isCore:new boolean[]{false,true}) {
                Set<Cell> subset=new HashSet<>(plateCells.keySet());
                if(isCore)subset.retainAll(core);else subset.removeAll(core);
                for(Set<Cell> component:plateComponents(subset))for(Cell cell:component) {
                    var layer=new GrowthSearchAreas.PlateLayer(kind.ordinal(),component.size(),isCore,kind.priority);
                    DisplayPlate next=new DisplayPlate(plateCells.get(cell),kind,layer);
                    visible.merge(cell,next,(old,value)->GrowthSearchAreas.preferPlate(value.layer(),old.layer())?value:old);
                }
            }
        }
        // Composite once per cell at EXACTLY one Y. Smaller/core areas supply
        // the visible color instead of stacking coplanar translucent faces.
        double surface=PLATE_Y-cam.y;
        Map<Cell,Double> renderedVisibility=new HashMap<>();
        for (Set<Cell> area : plateComponents(visible.keySet())) {
            double distance=distanceToArea(cam,area);
            double visibility=areaVisibility(distance,renderDistance);
            if(visibility<=0.0)continue;
            for(Cell cell:area){
                boolean strong=visible.get(cell).candidate().high();
                int opacity=strong?strongAlpha.getValue():plateAlpha.getValue();
                if(Math.round(opacity*visibility)>0||Math.round(outlineAlpha.getValue()*visibility)>0)
                    renderedVisibility.put(cell,visibility);
            }
        }
        Map<PlateEdge,TreeSet<Integer>> edgeRuns=new LinkedHashMap<>();
        for (var rendered : renderedVisibility.entrySet()) {
            Cell cell=rendered.getKey();
            DisplayPlate plate=visible.get(cell);
            Candidate candidate=plate.candidate();EvidenceKind kind=plate.kind();
            boolean confirmed = candidate.high();
            double x = cell.x() * 16.0 - cam.x, z = cell.z() * 16.0 - cam.z;
            Color colour = groups.get(kind).colour().getValue();

            int alpha = (int)Math.round((confirmed ? strongAlpha.getValue() : plateAlpha.getValue())*rendered.getValue());
            Color fill = new Color(colour.getRed(), colour.getGreen(), colour.getBlue(), alpha);
            Color border = new Color(colour.getRed(), colour.getGreen(), colour.getBlue(),
                    Math.min(255, (int)Math.round(outlineAlpha.getValue()*rendered.getValue())));
            
            // Use configured thickness for growth vs confirmed
            double plateThickness = confirmed ? confirmedThickness.getValue() : growthThickness.getValue();
            float lineWidth = kind.lineWidth;
            // Flat plates: no walls, bottom face or downward corner beams.
            if(alpha>0)batch.renderQuad(new Vec3d(x, surface, z), new Vec3d(x, surface, z + 16),
                    new Vec3d(x + 16, surface, z + 16), new Vec3d(x + 16, surface, z), fill);

            for (int[] edge : EDGES) {
                int neighbourX = cell.x() + edge[0], neighbourZ = cell.z() + edge[1];
                Cell neighbourCell=new Cell(neighbourX,neighbourZ);
                DisplayPlate neighbour = renderedVisibility.containsKey(neighbourCell)
                        ? visible.get(neighbourCell) : null;

                boolean ownsEdge=neighbour==null||GrowthSearchAreas.preferPlate(plate.layer(),neighbour.layer());
                if(neighbour!=null&&plate.layer().equals(neighbour.layer()))
                    ownsEdge=cell.x()<neighbourX||(cell.x()==neighbourX&&cell.z()<neighbourZ);
                if (ownsEdge && border.getAlpha()>0) {
                    float scaledLineWidth = lineWidth * (float)(plateThickness / (confirmed ? 0.42 : 0.22));
                    boolean horizontal=edge[1]!=0;
                    Vec3d middle=horizontal
                            ?new Vec3d(x+8,surface,z+(edge[1]>0?16:0))
                            :new Vec3d(x+(edge[0]>0?16:0),surface,z+8);
                    Vec3d across=horizontal?new Vec3d(0,0,16):new Vec3d(16,0,0);
                    double gap=Math.min(batch.projectedPixelGap(middle,middle.add(across)),
                            batch.projectedPixelGap(middle,middle.subtract(across)));
                    if(neighbour!=null&&gap<1.5)continue;
                    scaledLineWidth=gridLineWidth(scaledLineWidth,gap);
                    int fixed=horizontal?cell.z()+(edge[1]>0?1:0):cell.x()+(edge[0]>0?1:0);
                    int segment=horizontal?cell.x():cell.z();
                    edgeRuns.computeIfAbsent(new PlateEdge(horizontal,fixed,border,scaledLineWidth),
                            ignored->new TreeSet<>()).add(segment);
                }
            }
        }
        // Merge neighboring edges of the same group into one continuous beam.
        // A shared seam is owned once, with no four overlapping end caps at a
        // corner. Its configured width is measured in screen pixels.
        for(var entry:edgeRuns.entrySet())renderPlateRuns(batch,entry.getKey(),entry.getValue(),cam,surface);
        batch.flush();
    }

    private static void renderPlateRuns(RenderUtils.WorldBatch batch,PlateEdge edge,
                                        SortedSet<Integer> segments,Vec3d camera,double y){
        Integer first=null,last=null;
        for(int segment:segments){
            if(first!=null&&segment!=last+1){
                renderPlateRun(batch,edge,first,last,camera,y);
                first=null;
            }
            if(first==null)first=segment;
            last=segment;
        }
        if(first!=null)renderPlateRun(batch,edge,first,last,camera,y);
    }

    private static void renderPlateRun(RenderUtils.WorldBatch batch,PlateEdge edge,
                                       int first,int last,Vec3d camera,double y){
        double fixed=(double)edge.fixed()*16.0;
        double from=(double)first*16.0,to=((double)last+1.0)*16.0;
        Vec3d a=edge.horizontal()?new Vec3d(from-camera.x,y,fixed-camera.z)
                :new Vec3d(fixed-camera.x,y,from-camera.z);
        Vec3d b=edge.horizontal()?new Vec3d(to-camera.x,y,fixed-camera.z)
                :new Vec3d(fixed-camera.x,y,to-camera.z);
        batch.renderCrispScreenLine(edge.colour(),a,b,edge.width());
    }

    /** Quantized screen-pixel width keeps adjacent segments mergeable. */
    public static float gridLineWidth(float requested,double projectedChunkGap){
        if(!Double.isFinite(projectedChunkGap))return Math.max(.75f,requested);
        double limited=Math.max(.75D,Math.min(requested,projectedChunkGap*.34D));
        return (float)(Math.max(.75D,Math.round(limited*4.0D)/4.0D));
    }

    /** Full opacity through the configured view distance, followed by a short
     * 24-block fade outside it. */
    public static double areaVisibility(double distance,double renderDistance){
        if(distance<=renderDistance)return 1.0;
        return Math.max(0.0,Math.min(1.0,1.0-(distance-renderDistance)/24.0));
    }

    private static double distanceToArea(Vec3d camera,Set<Cell> area){
        int minX=Integer.MAX_VALUE,minZ=Integer.MAX_VALUE,maxX=Integer.MIN_VALUE,maxZ=Integer.MIN_VALUE;
        for(Cell cell:area){
            minX=Math.min(minX,cell.x());minZ=Math.min(minZ,cell.z());
            maxX=Math.max(maxX,cell.x());maxZ=Math.max(maxZ,cell.z());
        }
        double worldMinX=minX*16.0,worldMinZ=minZ*16.0;
        double worldMaxX=(maxX+1)*16.0,worldMaxZ=(maxZ+1)*16.0;
        double dx=camera.x<worldMinX?worldMinX-camera.x:camera.x>worldMaxX?camera.x-worldMaxX:0.0;
        double dz=camera.z<worldMinZ?worldMinZ-camera.z:camera.z>worldMaxZ?camera.z-worldMaxZ:0.0;
        return Math.hypot(dx,dz);
    }

    private static List<Set<Cell>> plateComponents(Set<Cell> cells){
        Set<Cell> remaining=new HashSet<>(cells);
        List<Set<Cell>> areas=new ArrayList<>();
        while(!remaining.isEmpty()){
            Cell first=remaining.iterator().next();
            LinkedHashSet<Cell> area=new LinkedHashSet<>();
            ArrayDeque<Cell> open=new ArrayDeque<>();open.add(first);
            while(!open.isEmpty()){
                Cell cell=open.removeFirst();
                if(!remaining.remove(cell))continue;
                area.add(cell);
                for(int dx=-1;dx<=1;dx++)for(int dz=-1;dz<=1;dz++){
                    if(dx==0&&dz==0)continue;
                    Cell neighbour=new Cell(cell.x()+dx,cell.z()+dz);
                    if(remaining.contains(neighbour))open.addLast(neighbour);
                }
            }
            areas.add(area);
        }
        return areas;
    }

    /**
     * Fills only genuine enclosed cavities in a connected rendered contour.
     * A flood from just outside the component marks every cell that belongs to
     * the exterior, so concave edges and separate findings keep their shape.
     */
    private static Map<Cell, Candidate> fillEnclosedPlateHoles(Map<Cell, Candidate> source) {
        if (source.size() < 4) return source;
        LinkedHashMap<Cell, Candidate> result = new LinkedHashMap<>(source);
        Set<Cell> remaining = new HashSet<>(source.keySet());
        int[][] around = {{1,0},{-1,0},{0,1},{0,-1},{1,1},{1,-1},{-1,1},{-1,-1}};
        int[][] cardinal = {{1,0},{-1,0},{0,1},{0,-1}};

        while (!remaining.isEmpty()) {
            Cell first = remaining.iterator().next();
            Set<Cell> component = new HashSet<>();
            ArrayDeque<Cell> componentOpen = new ArrayDeque<>();
            componentOpen.add(first);
            while (!componentOpen.isEmpty()) {
                Cell cell = componentOpen.removeFirst();
                if (!remaining.remove(cell)) continue;
                component.add(cell);
                for (int[] d : around) {
                    Cell next = new Cell(cell.x() + d[0], cell.z() + d[1]);
                    if (remaining.contains(next)) componentOpen.addLast(next);
                }
            }
            if (component.size() < 4) continue;

            int minX = component.stream().mapToInt(Cell::x).min().orElse(0) - 1;
            int maxX = component.stream().mapToInt(Cell::x).max().orElse(0) + 1;
            int minZ = component.stream().mapToInt(Cell::z).min().orElse(0) - 1;
            int maxZ = component.stream().mapToInt(Cell::z).max().orElse(0) + 1;
            Set<Cell> exterior = new HashSet<>();
            ArrayDeque<Cell> exteriorOpen = new ArrayDeque<>();
            exteriorOpen.add(new Cell(minX, minZ));
            while (!exteriorOpen.isEmpty()) {
                Cell cell = exteriorOpen.removeFirst();
                if (cell.x() < minX || cell.x() > maxX || cell.z() < minZ || cell.z() > maxZ
                        || component.contains(cell) || !exterior.add(cell)) continue;
                for (int[] d : cardinal) exteriorOpen.addLast(new Cell(cell.x() + d[0], cell.z() + d[1]));
            }

            Candidate strongest = component.stream().map(source::get)
                    .max(Comparator.comparingInt(HighlySuspiciousChunks::focusValue)).orElse(null);
            if (strongest == null) continue;
            for (int x = minX + 1; x < maxX; x++) for (int z = minZ + 1; z < maxZ; z++) {
                Cell hole = new Cell(x, z);
                if (component.contains(hole) || exterior.contains(hole)) continue;
                Candidate donor = null;
                for (int[] d : around) {
                    Candidate neighbor = source.get(new Cell(x + d[0], z + d[1]));
                    if (neighbor != null && (donor == null || focusValue(neighbor) > focusValue(donor))) donor = neighbor;
                }
                if (donor == null) donor = strongest;
                result.put(hole, new Candidate(hole, donor.score(), donor.geodes(), donor.high(), donor.reasons()));
            }
        }
        return result;
    }
}
