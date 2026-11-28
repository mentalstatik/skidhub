package com.nexonclient.modules.misc;

import com.nexonclient.gui.Ui;
import com.nexonclient.modules.BooleanSetting;
import com.nexonclient.modules.ColorSetting;
import com.nexonclient.modules.IconListSetting;
import com.nexonclient.modules.ModeSetting;
import com.nexonclient.modules.Module;
import com.nexonclient.modules.SliderSetting;
import com.nexonclient.render.ChunkPaint;
import com.nexonclient.render.Esp3D;
import com.nexonclient.render.EspBoxRenderer;
import com.nexonclient.render.Glow;
import com.nexonclient.render.WorldLabel;
import com.nexonclient.schematic.Pathfinder;
import com.nexonclient.schematic.Schematic;
import com.nexonclient.util.Colors;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Deque;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayConnectionEvents;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderContext;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderEvents;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gl.MappableRingBuffer;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.item.Items;
import net.minecraft.registry.tag.BlockTags;
import net.minecraft.state.property.Properties;
import net.minecraft.text.Text;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.BlockPos.Mutable;
import net.minecraft.world.Heightmap;
import net.minecraft.world.World;
import net.minecraft.world.Heightmap.Type;
import net.minecraft.world.chunk.ChunkSection;
import net.minecraft.world.chunk.WorldChunk;
import org.joml.Matrix4f;
import org.joml.Vector3f;

public class SusChunkFinderModuleWrapper extends Module {
   private static SusChunkFinderModuleWrapper instance;
   public final IconListSetting signals = this.addSetting(new IconListSetting("Signals", "What counts as a sign of a base."));
   public final SliderSetting sensitivity = this.addSetting(new SliderSetting("Sensitivity", 1.0F, 10.0F, 9.0F, 0.5F));
   public final SliderSetting radius = this.addSetting(new SliderSetting("Scan radius", 2.0F, 16.0F, 8.0F, 1.0F, " chunks"));
   public final SliderSetting mergeRadius = this.addSetting(new SliderSetting("Merge distance", 0.0F, 4.0F, 2.0F, 1.0F, " chunks"));
   public final SliderSetting combineDistance = this.addSetting(new SliderSetting("Combine distance", 0.0F, 16.0F, 8.0F, 1.0F, " chunks"));
   public final BooleanSetting highlightBlocks = this.addSetting(new BooleanSetting("Highlight blocks", true));
   public final ModeSetting blockStyle = this.addSetting(new ModeSetting("Block style", new String[]{"Box", "Outline", "Fill"}, "Box"));
   public final BooleanSetting chunkOverlay = this.addSetting(new BooleanSetting("Chunk overlay", true));
   public final ColorSetting chunkColor = this.addSetting(new ColorSetting("Chunk colour", -4883457));
   public final ModeSetting heightMode = this.addSetting(
      new ModeSetting("Overlay height", new String[]{"Underground", "Flat", "Terrain", "Fixed Y"}, "Underground")
   );
   public final ModeSetting mergeAnim = this.addSetting(new ModeSetting("Merge animation", new String[]{"Converge", "Expand", "Trace"}, "Converge"));
   public final SliderSetting fixedY = this.addSetting(new SliderSetting("Fixed Y", -64.0F, 320.0F, 64.0F, 1.0F));
   public final SliderSetting fillOpacity = this.addSetting(new SliderSetting("Fill opacity", 0.0F, 80.0F, 22.0F, 1.0F, "%"));
   public final BooleanSetting outline = this.addSetting(new BooleanSetting("Outline", true));
   public final SliderSetting outlineOpacity = this.addSetting(new SliderSetting("Outline opacity", 10.0F, 100.0F, 90.0F, 5.0F, "%"));
   public final BooleanSetting estimate = this.addSetting(new BooleanSetting("Base estimate", true));
   public final BooleanSetting tracers = this.addSetting(new BooleanSetting("Tracer to estimate", true));
   public final BooleanSetting chatAlerts = this.addSetting(new BooleanSetting("Notify on find", true));
   private Map<Long, SusChunkFinderModuleWrapper.ChunkResult> results = new HashMap<>();
   private final Map<String, Map<Long, SusChunkFinderModuleWrapper.ChunkResult>> worlds = new HashMap<>();
   private String worldKey;
   private static String joinedKey;
   private final Set<Long> forced = new HashSet<>();
   private final Set<Long> settled = new HashSet<>();
   private final List<double[]> shownBoxes = new ArrayList<>();
   private long lastFrame;
   private final Deque<Long> queue = new ArrayDeque<>();
   private final Set<Long> alerted = new HashSet<>();
   private final Map<String, Long> zoneSeenAt = new HashMap<>();
   private final Map<Long, int[]> groundCache = new HashMap<>();
   private long groundRefreshAt;
   private long refilledAt;
   private Map<Long, SusChunkFinderModuleWrapper.ChunkResult> flagged = Map.of();
   private List<SusChunkFinderModuleWrapper.Zone> zones = List.of();
   private ChunkPos queueCenter;
   private int tickCounter;
   private int light5Checked;
   private int hiddenFound;
   private int visibleClusters;
   private final Map<String, Integer> candidateStates = new HashMap<>();
   private String lastStatus = "";
   private static final long RESCAN_MS = 30000L;
   private static final long SCAN_BUDGET_NANOS = 2000000L;
   private static final int GEODE_LINK = 5;
   private static final float POP_MS = 600.0F;
   private static final float GROUP_MS = 2600.0F;
   private static final float SCAN_MS = 2400.0F;
   private static final int AREA_RADIUS = 1;
   private static final double ZONE_WALL = 1.5;
   private static final double AREA_WALL = 2.5;
   private static final MappableRingBuffer[] QUAD_VB = new MappableRingBuffer[1];
   private static final MappableRingBuffer[] LINE_VB = new MappableRingBuffer[1];
   private final Map<String, Long> formedAt = new HashMap<>();
   private static final double LIFT = 0.03;
   private final Map<Long, int[]> budding = new HashMap<>();
   private static Block buddingBlock;
   private volatile List<SusChunkFinderModuleWrapper.GeodeEstimate> geodeEstimates = List.of();
   private final List<double[]> anchors = new ArrayList<>();
   private List<SusChunkFinderModuleWrapper.Cluster> shownClusters = List.of();
   private static final Map<SusChunkFinderModuleWrapper.PathKey, List<double[]>> PATHS = new HashMap<>();

   public SusChunkFinderModuleWrapper() {
      super("Chunk Finder", "RENDER", "Flags chunks with fully grown amethyst and other signs of time passing, and estimates where the base is.");
      instance = this;
      this.signals
         .add(
            SusChunkFinderModuleWrapper.Signal.GEODE.key,
            SusChunkFinderModuleWrapper.Signal.GEODE.label,
            Items.AMETHYST_CLUSTER,
            true,
            SusChunkFinderModuleWrapper.Signal.GEODE.color
         );
      this.signals
         .add(
            SusChunkFinderModuleWrapper.Signal.COCOA.key,
            SusChunkFinderModuleWrapper.Signal.COCOA.label,
            Items.COCOA_BEANS,
            true,
            SusChunkFinderModuleWrapper.Signal.COCOA.color
         );
      this.signals
         .add(
            SusChunkFinderModuleWrapper.Signal.KELP.key,
            SusChunkFinderModuleWrapper.Signal.KELP.label,
            Items.KELP,
            true,
            SusChunkFinderModuleWrapper.Signal.KELP.color
         );
      this.signals
         .add(
            SusChunkFinderModuleWrapper.Signal.DRIPSTONE.key,
            SusChunkFinderModuleWrapper.Signal.DRIPSTONE.label,
            Items.POINTED_DRIPSTONE,
            true,
            SusChunkFinderModuleWrapper.Signal.DRIPSTONE.color
         );
      this.signals
         .add(
            SusChunkFinderModuleWrapper.Signal.VINES.key,
            SusChunkFinderModuleWrapper.Signal.VINES.label,
            Items.VINE,
            false,
            SusChunkFinderModuleWrapper.Signal.VINES.color
         );
      this.signals
         .add(
            SusChunkFinderModuleWrapper.Signal.BAMBOO.key,
            SusChunkFinderModuleWrapper.Signal.BAMBOO.label,
            Items.BAMBOO,
            false,
            SusChunkFinderModuleWrapper.Signal.BAMBOO.color
         );
      this.signals
         .add(
            SusChunkFinderModuleWrapper.Signal.SUGAR_CANE.key,
            SusChunkFinderModuleWrapper.Signal.SUGAR_CANE.label,
            Items.SUGAR_CANE,
            false,
            SusChunkFinderModuleWrapper.Signal.SUGAR_CANE.color
         );
      this.signals
         .add(
            SusChunkFinderModuleWrapper.Signal.CACTUS.key,
            SusChunkFinderModuleWrapper.Signal.CACTUS.label,
            Items.CACTUS,
            false,
            SusChunkFinderModuleWrapper.Signal.CACTUS.color
         );
      this.signals
         .add(
            SusChunkFinderModuleWrapper.Signal.BERRIES.key,
            SusChunkFinderModuleWrapper.Signal.BERRIES.label,
            Items.SWEET_BERRIES,
            false,
            SusChunkFinderModuleWrapper.Signal.BERRIES.color
         );
      this.highlightBlocks.visibleWhen(() -> false);
      this.blockStyle.visibleWhen(() -> false);
      this.chunkOverlay.visibleWhen(() -> false);
      this.chunkColor.visibleWhen(() -> true);
      this.heightMode.visibleWhen(() -> true);
      this.fixedY.visibleWhen(() -> this.heightMode.is("Fixed Y"));
      this.fillOpacity.visibleWhen(() -> true);
      this.outline.visibleWhen(() -> true);
      this.outlineOpacity.visibleWhen(() -> this.outline.get());
      this.tracers.visibleWhen(this.estimate::get);
   }

   public static boolean scanning() {
      SusChunkFinderModuleWrapper m = instance;
      return m != null && (m.isEnabled() || SusChunkFinderModule.active() || ActivitySensorShaftModule.active());
   }

   public static void init() {
      ClientTickEvents.END_CLIENT_TICK.register(client -> {
         SusChunkFinderModuleWrapper m = instance;
         if (scanning()) {
            m.tickScan(client);
         }
      });
      WorldRenderEvents.AFTER_ENTITIES.register(context -> {
         SusChunkFinderModuleWrapper m = instance;
         if (m != null && m.isEnabled()) {
            m.render(context);
         }
      });
      ClientPlayConnectionEvents.JOIN.register((handler, sender, client) -> {
         String server = serverKey(client);
         if (!server.equals(joinedKey)) {
            ServerLightCache.clear();
         }

         joinedKey = server;
      });
   }

   @Override
   protected void onDisable() {
      if (!SusChunkFinderModule.active() && !ActivitySensorShaftModule.active()) {
         this.clear();
         this.worlds.clear();
         this.worldKey = null;
      }
   }

   static void releaseScan() {
      SusChunkFinderModuleWrapper m = instance;
      if (m != null && !m.isEnabled() && !SusChunkFinderModule.active() && !ActivitySensorShaftModule.active()) {
         m.clear();
         m.worlds.clear();
         m.worldKey = null;
      }
   }

   public static Set<Long> geodeChunks() {
      SusChunkFinderModuleWrapper m = instance;
      if (m == null) {
         return Set.of();
      } else {
         Set<Long> out = new HashSet<>();

         for (SusChunkFinderModuleWrapper.ChunkResult r : m.results.values()) {
            if (!r.geode().isEmpty()) {
               out.add(r.key());
            }
         }

         return out;
      }
   }

   public static Set<Long> flaggedFor(float sensitivity, boolean minedClusters) {
      SusChunkFinderModuleWrapper m = instance;
      if (m == null) {
         return Set.of();
      } else {
         double threshold = 11.0F - sensitivity;
         Set<Long> out = new HashSet<>();

         for (SusChunkFinderModuleWrapper.ChunkResult r : m.results.values()) {
            if (!r.geode().isEmpty() || r.score() >= threshold) {
               out.add(r.key());
            } else if (minedClusters) {
               int[] b = m.budding.get(r.key());
               if (b != null && b[0] >= 6 && b[1] >= b[0] * 0.95) {
                  out.add(r.key());
               }
            }
         }

         return out;
      }
   }

   private static boolean isBudding(BlockState state) {
      if (buddingBlock == null) {
         buddingBlock = Schematic.block("minecraft:budding_amethyst");
      }

      return buddingBlock != null && state.getBlock() == buddingBlock;
   }

   private void countBudding(World world, WorldChunk chunk) {
      ChunkSection[] sections = chunk.getSectionArray();
      int bottomY = chunk.getBottomY();
      int startX = chunk.getPos().getStartX();
      int startZ = chunk.getPos().getStartZ();
      int seen = 0;
      int bare = 0;
      Mutable n = new Mutable();

      for (int i = 0; i < sections.length; i++) {
         ChunkSection section = sections[i];
         if (section != null && !section.isEmpty() && section.hasAny(SusChunkFinderModuleWrapper::isBudding)) {
            int sectionY = bottomY + (i << 4);

            for (int y = 0; y < 16; y++) {
               for (int z = 0; z < 16; z++) {
                  for (int x = 0; x < 16; x++) {
                     if (isBudding(section.getBlockState(x, y, z))) {
                        seen++;
                        boolean bud = false;

                        for (Direction d : Direction.values()) {
                           n.set(startX + x + d.getOffsetX(), sectionY + y + d.getOffsetY(), startZ + z + d.getOffsetZ());
                           String id = Pathfinder.id(world.getBlockState(n).getBlock());
                           if (id.endsWith("amethyst_bud") || id.equals("amethyst_cluster")) {
                              bud = true;
                              break;
                           }
                        }

                        if (!bud) {
                           bare++;
                        }
                     }
                  }
               }
            }
         }
      }

      long key = chunk.getPos().toLong();
      if (seen > 0) {
         this.budding.put(key, new int[]{seen, bare});
      } else {
         this.budding.remove(key);
      }
   }

   public static List<SusChunkFinderModuleWrapper.GeodeEstimate> geodeEstimates() {
      SusChunkFinderModuleWrapper m = instance;
      return m == null ? List.of() : m.geodeEstimates;
   }

   public static boolean geodeSignalOn() {
      SusChunkFinderModuleWrapper m = instance;
      return m != null && m.on(SusChunkFinderModuleWrapper.Signal.GEODE);
   }

   public static int radarColor() {
      SusChunkFinderModuleWrapper m = instance;
      return m == null ? -4952833 : m.chunkColor.get() | 0xFF000000;
   }

   public static List<double[]> radarMarkers() {
      SusChunkFinderModuleWrapper m = instance;
      if (m != null && m.isEnabled()) {
         List<double[]> out = new ArrayList<>();

         for (SusChunkFinderModuleWrapper.Cluster c : m.shownClusters) {
            out.add(new double[]{c.x(), c.z()});
         }

         return out;
      } else {
         return List.of();
      }
   }

   private void clear() {
      this.results = new HashMap<>();
      this.queue.clear();
      this.forced.clear();
      this.zoneSeenAt.clear();
      this.groundCache.clear();
      this.shownBoxes.clear();
      this.flagged = Map.of();
      this.zones = List.of();
      this.geodeEstimates = List.of();
      this.queueCenter = null;
   }

   private static String serverKey(MinecraftClient client) {
      return client.getCurrentServerEntry() != null ? client.getCurrentServerEntry().address : "singleplayer";
   }

   private void tickScan(MinecraftClient client) {
      ClientWorld world = client.world;
      if (world != null && client.player != null) {
         String key0 = serverKey(client) + "|" + world.getRegistryKey();
         if (!key0.equals(this.worldKey)) {
            this.clear();
            this.worldKey = key0;
            this.results = this.worlds.computeIfAbsent(key0, k -> new HashMap<>());
         }

         ChunkPos here = client.player.getChunkPos();
         int r = this.radius.getInt();
         boolean moved = this.queueCenter == null || Math.max(Math.abs(here.x - this.queueCenter.x), Math.abs(here.z - this.queueCenter.z)) >= 2;
         long nowRefill = System.currentTimeMillis();
         if (moved || this.queue.isEmpty() && nowRefill - this.refilledAt > 1000L) {
            this.refilledAt = nowRefill;
            this.refillQueue(here, r);
         }

         ServerLightCache.drainDirty(key -> {
            if (Math.max(Math.abs(ChunkPos.getPackedX(key) - here.x), Math.abs(ChunkPos.getPackedZ(key) - here.z)) <= r) {
               this.forced.add(key);
               this.queue.addFirst(key);
            }
         });
         long now = System.currentTimeMillis();
         long deadline = System.nanoTime() + 2000000L;

         while (!this.queue.isEmpty() && System.nanoTime() < deadline) {
            long key = this.queue.poll();
            SusChunkFinderModuleWrapper.ChunkResult old = this.results.get(key);
            if (old == null || now - old.scannedAt() >= 30000L || this.forced.contains(key)) {
               WorldChunk chunk = world.getChunkManager().getWorldChunk(ChunkPos.getPackedX(key), ChunkPos.getPackedZ(key), false);
               if (chunk != null) {
                  this.forced.remove(key);
                  this.results.put(key, keepFound(old, this.scanChunk(world, chunk, now)));
                  if (SusChunkFinderModule.wantsMined()) {
                     this.countBudding(world, chunk);
                  }
               }
            }
         }

         if (++this.tickCounter % 10 == 0) {
            this.results.keySet().removeIf(key -> {
               int dx = ChunkPos.getPackedX(key) - here.x;
               int dz = ChunkPos.getPackedZ(key) - here.z;
               return Math.max(Math.abs(dx), Math.abs(dz)) > r + 2;
            });
            this.rebuildZones(client);
         }

         if (this.tickCounter % 200 == 0) {
            ServerLightCache.prune(here, 64);
            String status = ServerLightCache.stats()
               + ", light-5 cells checked "
               + this.light5Checked
               + ", hidden clusters "
               + this.hiddenFound
               + ", visible clusters "
               + this.visibleClusters
               + ", flagged chunks "
               + this.flagged.size()
               + ", blocks at candidates touching amethyst "
               + this.candidateStates;
            if (!status.equals(this.lastStatus)) {
               System.out.println("[Nexon Client] Sus chunk finder: " + status);
            }

            this.lastStatus = status;
         }
      }
   }

   private static SusChunkFinderModuleWrapper.ChunkResult keepFound(SusChunkFinderModuleWrapper.ChunkResult old, SusChunkFinderModuleWrapper.ChunkResult fresh) {
      if (old != null && (!old.geode().isEmpty() || !old.hits().isEmpty())) {
         LinkedHashSet<BlockPos> geode = new LinkedHashSet<>(fresh.geode());
         geode.addAll(old.geode());
         Map<BlockPos, SusChunkFinderModuleWrapper.Hit> hits = new LinkedHashMap<>();

         for (SusChunkFinderModuleWrapper.Hit h : fresh.hits()) {
            hits.put(h.pos(), h);
         }

         for (SusChunkFinderModuleWrapper.Hit h : old.hits()) {
            hits.putIfAbsent(h.pos(), h);
         }

         List<BlockPos> g = new ArrayList<>(geode);
         List<SusChunkFinderModuleWrapper.Hit> hl = new ArrayList<>(hits.values());
         return new SusChunkFinderModuleWrapper.ChunkResult(
            fresh.key(),
            hl.size() > 600 ? hl.subList(0, 600) : hl,
            g.size() > 600 ? g.subList(0, 600) : g,
            Math.max(old.score(), fresh.score()),
            fresh.scannedAt()
         );
      } else {
         return fresh;
      }
   }

   private void refillQueue(ChunkPos center, int r) {
      this.queueCenter = center;
      this.queue.clear();
      List<Long> keys = new ArrayList<>();

      for (int cx = center.x - r; cx <= center.x + r; cx++) {
         for (int cz = center.z - r; cz <= center.z + r; cz++) {
            keys.add(ChunkPos.toLong(cx, cz));
         }
      }

      keys.sort(Comparator.comparingLong(k -> {
         long dx = ChunkPos.getPackedX(k) - center.x;
         long dz = ChunkPos.getPackedZ(k) - center.z;
         return dx * dx + dz * dz;
      }));
      this.queue.addAll(keys);
   }

   private boolean on(SusChunkFinderModuleWrapper.Signal s) {
      return this.signals.isEnabled(s.key);
   }

   private static boolean isCandidate(BlockState state) {
      Block b = state.getBlock();
      return b == Blocks.AMETHYST_CLUSTER
         || b == Blocks.COCOA
         || b == Blocks.KELP
         || b == Blocks.KELP_PLANT
         || b == Blocks.POINTED_DRIPSTONE
         || b == Blocks.VINE
         || b == Blocks.BAMBOO
         || b == Blocks.SUGAR_CANE
         || b == Blocks.CACTUS
         || b == Blocks.SWEET_BERRY_BUSH;
   }

   private static boolean isAmethystWall(BlockState state) {
      return state.isOf(Blocks.AMETHYST_BLOCK) || state.isOf(Blocks.BUDDING_AMETHYST);
   }

   private SusChunkFinderModuleWrapper.ChunkResult scanChunk(World world, WorldChunk chunk, long now) {
      List<SusChunkFinderModuleWrapper.Hit> hits = new ArrayList<>();
      Set<BlockPos> geode = new LinkedHashSet<>();
      ChunkSection[] sections = chunk.getSectionArray();
      int bottomY = chunk.getBottomY();
      int startX = chunk.getPos().getStartX();
      int startZ = chunk.getPos().getStartZ();

      for (int i = 0; i < sections.length; i++) {
         ChunkSection section = sections[i];
         if (section != null && !section.isEmpty() && section.hasAny(SusChunkFinderModuleWrapper::isCandidate)) {
            int sectionY = bottomY + (i << 4);

            for (int y = 0; y < 16; y++) {
               for (int z = 0; z < 16; z++) {
                  for (int x = 0; x < 16; x++) {
                     BlockState state = section.getBlockState(x, y, z);
                     if (isCandidate(state)) {
                        BlockPos pos = new BlockPos(startX + x, sectionY + y, startZ + z);
                        if (state.getBlock() == Blocks.AMETHYST_CLUSTER) {
                           if (geode.add(pos)) {
                              this.visibleClusters++;
                           }
                        } else {
                           SusChunkFinderModuleWrapper.Signal s = this.classify(world, state, pos);
                           if (s != null && this.on(s)) {
                              hits.add(new SusChunkFinderModuleWrapper.Hit(pos, s));
                           }
                        }
                     }
                  }
               }
            }
         }
      }

      if (this.on(SusChunkFinderModuleWrapper.Signal.GEODE)) {
         this.findHiddenClusters(world, chunk.getPos(), geode);
      } else {
         geode.clear();
      }

      double score = 0.0;
      Map<SusChunkFinderModuleWrapper.Signal, Integer> counts = new HashMap<>();

      for (SusChunkFinderModuleWrapper.Hit h : hits) {
         counts.merge(h.signal(), 1, Integer::sum);
      }

      for (Entry<SusChunkFinderModuleWrapper.Signal, Integer> e : counts.entrySet()) {
         score += e.getKey().weight * Math.min(e.getValue(), 16);
      }

      return new SusChunkFinderModuleWrapper.ChunkResult(chunk.getPos().toLong(), List.copyOf(hits), List.copyOf(geode), score, now);
   }

   private void findHiddenClusters(World world, ChunkPos cp, Set<BlockPos> out) {
      Mutable n = new Mutable();

      for (BlockPos pos : ServerLightCache.light5Positions(cp.x, cp.z)) {
         this.light5Checked++;
         BlockState state = world.getBlockState(pos);
         boolean open = state.isAir() || state.isOf(Blocks.AMETHYST_CLUSTER);
         if (!open && this.candidateStates.size() < 40 && touchesAmethyst(world, pos, n)) {
            this.candidateStates.merge(state.getBlock().toString(), 1, Integer::sum);
         }

         if (open && touchesAmethyst(world, pos, n)) {
            this.candidateStates.merge(state.getBlock().toString(), 1, Integer::sum);
            if (out.add(pos)) {
               this.hiddenFound++;
            }
         }
      }
   }

   private static boolean touchesAmethyst(World world, BlockPos pos, Mutable n) {
      for (int dx = -1; dx <= 1; dx++) {
         for (int dy = -1; dy <= 1; dy++) {
            for (int dz = -1; dz <= 1; dz++) {
               if (dx != 0 || dy != 0 || dz != 0) {
                  n.set(pos.getX() + dx, pos.getY() + dy, pos.getZ() + dz);
                  if (isAmethystWall(world.getBlockState(n))) {
                     return true;
                  }
               }
            }
         }
      }

      return false;
   }

   private SusChunkFinderModuleWrapper.Signal classify(World world, BlockState state, BlockPos pos) {
      Block b = state.getBlock();
      if (b == Blocks.COCOA) {
         return state.contains(Properties.AGE_2) && state.get(Properties.AGE_2) == 2 ? SusChunkFinderModuleWrapper.Signal.COCOA : null;
      } else if (b != Blocks.SWEET_BERRY_BUSH) {
         if (b == Blocks.KELP || b == Blocks.KELP_PLANT) {
            if (isAny(world.getBlockState(pos.down()), Blocks.KELP, Blocks.KELP_PLANT)) {
               return null;
            } else {
               return column(world, pos, 1, Blocks.KELP, Blocks.KELP_PLANT) >= 14 ? SusChunkFinderModuleWrapper.Signal.KELP : null;
            }
         } else if (b == Blocks.BAMBOO) {
            if (world.getBlockState(pos.down()).isOf(Blocks.BAMBOO)) {
               return null;
            } else {
               return column(world, pos, 1, Blocks.BAMBOO) >= 12 ? SusChunkFinderModuleWrapper.Signal.BAMBOO : null;
            }
         } else if (b == Blocks.SUGAR_CANE) {
            if (world.getBlockState(pos.down()).isOf(Blocks.SUGAR_CANE)) {
               return null;
            } else {
               return column(world, pos, 1, Blocks.SUGAR_CANE) >= 3 ? SusChunkFinderModuleWrapper.Signal.SUGAR_CANE : null;
            }
         } else if (b == Blocks.CACTUS) {
            if (world.getBlockState(pos.down()).isOf(Blocks.CACTUS)) {
               return null;
            } else {
               return column(world, pos, 1, Blocks.CACTUS) >= 3 ? SusChunkFinderModuleWrapper.Signal.CACTUS : null;
            }
         } else if (b == Blocks.VINE) {
            if (world.getBlockState(pos.up()).isOf(Blocks.VINE)) {
               return null;
            } else {
               return column(world, pos, -1, Blocks.VINE) >= 8 ? SusChunkFinderModuleWrapper.Signal.VINES : null;
            }
         } else if (b == Blocks.POINTED_DRIPSTONE) {
            BlockState above = world.getBlockState(pos.up());
            if (above.isOf(Blocks.POINTED_DRIPSTONE)) {
               return null;
            } else {
               return column(world, pos, -1, Blocks.POINTED_DRIPSTONE) >= 5 ? SusChunkFinderModuleWrapper.Signal.DRIPSTONE : null;
            }
         } else {
            return null;
         }
      } else {
         return state.contains(Properties.AGE_3) && state.get(Properties.AGE_3) == 3 ? SusChunkFinderModuleWrapper.Signal.BERRIES : null;
      }
   }

   private static boolean isAny(BlockState state, Block... blocks) {
      for (Block b : blocks) {
         if (state.isOf(b)) {
            return true;
         }
      }

      return false;
   }

   private static int column(World world, BlockPos start, int dir, Block... blocks) {
      Mutable p = start.mutableCopy();
      int len = 1;

      for (int i = 0; i < 48; i++) {
         p.move(0, dir, 0);
         if (!isAny(world.getBlockState(p), blocks)) {
            break;
         }

         len++;
      }

      return len;
   }

   private List<List<BlockPos>> geodes() {
      List<BlockPos> cells = new ArrayList<>();

      for (SusChunkFinderModuleWrapper.ChunkResult r : this.results.values()) {
         cells.addAll(r.geode());
      }

      int n = cells.size();
      int[] parent = new int[n];
      int i = 0;

      while (i < n) {
         parent[i] = i++;
      }

      for (int ix = 0; ix < n; ix++) {
         BlockPos a = cells.get(ix);

         for (int j = ix + 1; j < n; j++) {
            BlockPos b = cells.get(j);
            int d = Math.max(Math.abs(a.getX() - b.getX()), Math.max(Math.abs(a.getY() - b.getY()), Math.abs(a.getZ() - b.getZ())));
            if (d <= 5) {
               parent[find(parent, ix)] = find(parent, j);
            }
         }
      }

      Map<Integer, List<BlockPos>> groups = new HashMap<>();

      for (int ix = 0; ix < n; ix++) {
         groups.computeIfAbsent(find(parent, ix), k -> new ArrayList<>()).add(cells.get(ix));
      }

      return new ArrayList<>(groups.values());
   }

   private static int find(int[] parent, int i) {
      while (parent[i] != i) {
         parent[i] = parent[parent[i]];
         i = parent[i];
      }

      return i;
   }

   private void rebuildZones(MinecraftClient client) {
      double threshold = 11.0F - this.sensitivity.getFloat();
      Map<Long, List<SusChunkFinderModuleWrapper.Hit>> geodeHits = new HashMap<>();
      Map<Long, Double> geodeScore = new HashMap<>();
      List<List<BlockPos>> groups = this.on(SusChunkFinderModuleWrapper.Signal.GEODE) ? this.geodes() : List.of();
      List<SusChunkFinderModuleWrapper.GeodeEstimate> estimates = new ArrayList<>();

      for (List<BlockPos> geode : groups) {
         double sx = 0.0;
         double sy = 0.0;
         double sz = 0.0;

         for (BlockPos c : geode) {
            sx += c.getX() + 0.5;
            sy += c.getY() + 0.5;
            sz += c.getZ() + 0.5;
         }

         estimates.add(new SusChunkFinderModuleWrapper.GeodeEstimate(sx / geode.size(), sy / geode.size(), sz / geode.size(), geode.size()));
      }

      this.geodeEstimates = List.copyOf(estimates);

      for (List<BlockPos> geode : groups) {
         double s = SusChunkFinderModuleWrapper.Signal.GEODE.weight * Math.min(geode.size(), 16);

         for (BlockPos c : geode) {
            long k = ChunkPos.toLong(c.getX() >> 4, c.getZ() >> 4);
            geodeHits.computeIfAbsent(k, x -> new ArrayList<>()).add(new SusChunkFinderModuleWrapper.Hit(c, SusChunkFinderModuleWrapper.Signal.GEODE));
            geodeScore.merge(k, s, Math::max);
         }
      }

      Map<Long, SusChunkFinderModuleWrapper.ChunkResult> flagged = new HashMap<>();

      for (SusChunkFinderModuleWrapper.ChunkResult r : this.results.values()) {
         double score = r.score() + geodeScore.getOrDefault(r.key(), 0.0);
         List<SusChunkFinderModuleWrapper.Hit> extra = geodeHits.get(r.key());
         if (!(score < threshold) || extra != null) {
            List<SusChunkFinderModuleWrapper.Hit> hits = r.hits();
            if (extra != null) {
               hits = new ArrayList<>(hits);
               hits.addAll(extra);
            }

            flagged.put(r.key(), new SusChunkFinderModuleWrapper.ChunkResult(r.key(), hits, r.geode(), score, r.scannedAt()));
         }
      }

      this.flagged = flagged;
      ClientWorld world = client.world;
      long nowMs = System.currentTimeMillis();
      if (world == null || this.groundCache.size() > 4096) {
         this.groundCache.clear();
      } else if (nowMs - this.groundRefreshAt > 10000L) {
         this.groundRefreshAt = nowMs;
         this.groundCache.keySet().removeIf(kx -> world.getChunkManager().getWorldChunk(ChunkPos.getPackedX(kx), ChunkPos.getPackedZ(kx), false) != null);
      }

      int merge = this.mergeRadius.getInt();
      List<SusChunkFinderModuleWrapper.Zone> built = new ArrayList<>();
      Set<Long> seen = new HashSet<>();

      for (long start : flagged.keySet()) {
         if (seen.add(start)) {
            Set<Long> group = new HashSet<>();
            Deque<Long> todo = new ArrayDeque<>();
            todo.add(start);

            while (!todo.isEmpty()) {
               long k = todo.poll();
               group.add(k);
               int cx = ChunkPos.getPackedX(k);
               int cz = ChunkPos.getPackedZ(k);

               for (int dx = -merge; dx <= merge; dx++) {
                  for (int dz = -merge; dz <= merge; dz++) {
                     long n = ChunkPos.toLong(cx + dx, cz + dz);
                     if (flagged.containsKey(n) && seen.add(n)) {
                        todo.add(n);
                     }
                  }
               }
            }

            double wx = 0.0;
            double wy = 0.0;
            double wz = 0.0;
            double w = 0.0;
            double score = 0.0;
            int hits = 0;

            for (long k : group) {
               SusChunkFinderModuleWrapper.ChunkResult rx = flagged.get(k);
               score += rx.score();

               for (SusChunkFinderModuleWrapper.Hit h : rx.hits()) {
                  double weight = h.signal().weight;
                  wx += (h.pos().getX() + 0.5) * weight;
                  wy += (h.pos().getY() + 0.5) * weight;
                  wz += (h.pos().getZ() + 0.5) * weight;
                  w += weight;
                  hits++;
               }
            }

            if (!(w <= 0.0)) {
               List<Long> sorted = new ArrayList<>(group);
               Collections.sort(sorted);
               built.add(new SusChunkFinderModuleWrapper.Zone(Set.copyOf(group), wx / w, wy / w, wz / w, score, hits, sorted.toString()));
            }
         }
      }

      built.sort(Comparator.comparingDouble(SusChunkFinderModuleWrapper.Zone::score).reversed());
      this.zones = List.copyOf(built);
      if (this.chatAlerts.get() && client.player != null) {
         for (SusChunkFinderModuleWrapper.Zone z : this.zones) {
            boolean fresh = false;

            for (long k : z.chunks()) {
               fresh |= this.alerted.add(k);
            }

            if (fresh) {
               int dist = (int)Math.round(Math.hypot(z.x() - client.player.getX(), z.z() - client.player.getZ()));
               client.player
                  .sendMessage(
                     Text.literal(
                        "§7[§fNexon§7] §fSus chunk: base estimated at §b"
                           + (int)Math.floor(z.x())
                           + ", "
                           + (int)Math.floor(z.y())
                           + ", "
                           + (int)Math.floor(z.z())
                           + " §7("
                           + dist
                           + "m, "
                           + z.hits()
                           + " signs in "
                           + z.chunks().size()
                           + " chunk"
                           + (z.chunks().size() == 1 ? "" : "s")
                           + ")"
                     ),
                     false
                  );
            }
         }
      }
   }

   private void render(WorldRenderContext context) {
      MinecraftClient client = MinecraftClient.getInstance();
      if (client.world != null && client.player != null) {
         if (!this.results.isEmpty()) {
            Vec3d cam = client.gameRenderer.getCamera().getCameraPos();
            Matrix4f matrix = Esp3D.matrix(context);
            VertexConsumer quads = Esp3D.quads(context);
            VertexConsumer lines = Esp3D.lines(context);
            int chunkC = this.chunkColor.get() | 0xFF000000;
            double t = System.currentTimeMillis() % 100000L / 1000.0;
            double pulse = 0.5 + 0.5 * Math.sin(t * 3.0);
            VertexConsumer glow = Esp3D.glow(context);
            VertexConsumer soft = Esp3D.soft(context);
            ClientWorld world = client.world;
            float fillA = this.fillOpacity.getFloat() / 100.0F;
            if (this.outline.get()) {
               float var10000 = this.outlineOpacity.getFloat() / 100.0F;
            } else {
               float var46 = 0.0F;
            }

            float breathe = 0.75F + 0.25F * (float)pulse;
            long nowMs = System.currentTimeMillis();
            long frame = System.nanoTime();
            if (this.lastFrame == 0L) {
               float var47 = 0.016F;
            } else {
               Math.min(0.1F, (float)(frame - this.lastFrame) / 1.0E9F);
            }

            this.lastFrame = frame;
            List<SusChunkFinderModuleWrapper.Cluster> clusters = this.stabilize(this.clusters(), System.currentTimeMillis());
            this.shownClusters = clusters;
            this.formedAt.keySet().retainAll(clusters.stream().map(SusChunkFinderModuleWrapper.Cluster::sig).toList());
            float[] progress = new float[clusters.size()];
            Map<String, Float> zoneProgress = new HashMap<>();
            Map<String, double[]> zoneInto = new HashMap<>();
            if (this.settled.size() > 20000) {
               this.settled.clear();
            }

            for (int i = 0; i < clusters.size(); i++) {
               SusChunkFinderModuleWrapper.Cluster cl = clusters.get(i);
               boolean known = cl.chunks().stream().anyMatch(this.settled::contains);
               float g = 1.0F;
               progress[i] = g;
               double[] u = area(cl);

               for (SusChunkFinderModuleWrapper.Zone z : cl.zones()) {
                  float zg = g;
                  if (known && z.chunks().stream().noneMatch(this.settled::contains)) {
                     zg = Math.min(1.0F, (float)(nowMs - this.zoneSeenAt.computeIfAbsent(z.sig(), k -> nowMs)) / 2600.0F);
                  }

                  if (zg >= 1.0F) {
                     this.settled.addAll(z.chunks());
                  }

                  zoneProgress.put(z.sig(), zg);
                  zoneInto.put(z.sig(), u);
               }
            }

            this.zoneSeenAt.keySet().retainAll(this.zones.stream().map(SusChunkFinderModuleWrapper.Zone::sig).toList());
            List<double[]> boxes = new ArrayList<>();

            for (int i = 0; i < clusters.size(); i++) {
               SusChunkFinderModuleWrapper.Cluster cl = clusters.get(i);
               float g = progress[i];
               double[] target = area(cl);
               double[] box = (double[])target.clone();
               boxes.add(box);
               double level = this.overlayLevel(world, chunksIn(target));
               SusChunkFinderModuleWrapper.Cluster at = new SusChunkFinderModuleWrapper.Cluster(
                  cl.zones(), cl.chunks(), (box[0] + box[2]) * 0.5, cl.y(), (box[1] + box[3]) * 0.5, cl.score(), cl.sig()
               );
               double cy = this.heightAt(world, at.x(), at.z(), level, at.y());
               this.drawArea(world, lines, soft, quads, matrix, at, box, level, g, nowMs, chunkC, fillA);
               float show = 1.0F;
               if (this.estimate.get()) {
                  this.drawEstimate(context, matrix, lines, glow, client, at, cy + 0.47, chunkC, t, pulse, show);
               } else {
                  centerMarker(quads, lines, matrix, at.x(), cy, at.z(), t, pulse, show, chunkC);
               }
            }

            this.shownBoxes.clear();
            this.shownBoxes.addAll(boxes);
         }
      }
   }

   private double[] glide(double[] target, float dt, List<double[]> taken) {
      double tx = (target[0] + target[2]) * 0.5;
      double tz = (target[1] + target[3]) * 0.5;
      double[] best = null;
      double bestD = 2304.0;

      for (double[] b : this.shownBoxes) {
         if (!taken.contains(b)) {
            double dx = (b[0] + b[2]) * 0.5 - tx;
            double dz = (b[1] + b[3]) * 0.5 - tz;
            if (dx * dx + dz * dz < bestD) {
               bestD = dx * dx + dz * dz;
               best = b;
            }
         }
      }

      if (best == null) {
         double[] fresh = (double[])target.clone();
         taken.add(fresh);
         return fresh;
      } else {
         double k = 1.0 - Math.exp(-dt * 4.0);

         for (int j = 0; j < 4; j++) {
            best[j] += (target[j] - best[j]) * k;
         }

         taken.add(best);
         return best;
      }
   }

   private static double[] area(SusChunkFinderModuleWrapper.Cluster cl) {
      List<ChunkPaint.Area> parts = ChunkPaint.compact(cl.chunks(), 4);
      if (parts.isEmpty()) {
         int cx = (int)Math.floor(cl.x() / 16.0);
         int cz = (int)Math.floor(cl.z() / 16.0);
         return new double[]{cx * 16.0 - 8.0, cz * 16.0 - 8.0, cx * 16.0 + 24.0, cz * 16.0 + 24.0};
      } else {
         ChunkPaint.Area a = parts.get(0);
         double x1 = a.x1() * 16.0;
         double z1 = a.z1() * 16.0;
         double x2 = (a.x2() + 1) * 16.0;
         double z2 = (a.z2() + 1) * 16.0;
         if (x2 - x1 < 32.0) {
            double c = (x1 + x2) / 2.0;
            x1 = c - 16.0;
            x2 = c + 16.0;
         }

         if (z2 - z1 < 32.0) {
            double c = (z1 + z2) / 2.0;
            z1 = c - 16.0;
            z2 = c + 16.0;
         }

         return new double[]{x1, z1, x2, z2};
      }
   }

   private static List<Long> chunksIn(double[] u) {
      List<Long> out = new ArrayList<>();

      for (int cx = (int)Math.floor(u[0] / 16.0); cx < (int)Math.floor(u[2] / 16.0); cx++) {
         for (int cz = (int)Math.floor(u[1] / 16.0); cz < (int)Math.floor(u[3] / 16.0); cz++) {
            out.add(ChunkPos.toLong(cx, cz));
         }
      }

      return out;
   }

   private List<SusChunkFinderModuleWrapper.Cluster> stabilize(List<SusChunkFinderModuleWrapper.Cluster> in, long now) {
      List<SusChunkFinderModuleWrapper.Cluster> out = new ArrayList<>();
      List<double[]> used = new ArrayList<>();

      for (SusChunkFinderModuleWrapper.Cluster c : in) {
         double[] best = null;
         double bd = 4096.0;

         for (double[] a : this.anchors) {
            if (!used.contains(a)) {
               double d = (a[0] - c.x()) * (a[0] - c.x()) + (a[2] - c.z()) * (a[2] - c.z());
               if (d < bd) {
                  bd = d;
                  best = a;
               }
            }
         }

         if (best == null) {
            best = new double[]{c.x(), c.y(), c.z(), c.x(), c.z(), now, now};
            this.anchors.add(best);
         } else if (bd >= 400.0) {
            double pd = (best[3] - c.x()) * (best[3] - c.x()) + (best[4] - c.z()) * (best[4] - c.z());
            if (pd > 64.0) {
               best[3] = c.x();
               best[4] = c.z();
               best[5] = now;
            } else if (now - best[5] > 4000.0) {
               best[0] = c.x();
               best[1] = c.y();
               best[2] = c.z();
            }
         } else {
            best[3] = best[0];
            best[4] = best[2];
            best[5] = now;
         }

         best[6] = now;
         used.add(best);
         out.add(new SusChunkFinderModuleWrapper.Cluster(c.zones(), c.chunks(), best[0], best[1], best[2], c.score(), c.sig()));
      }

      this.anchors.removeIf(ax -> !used.contains(ax) && now - ax[6] > 3000.0);
      return out;
   }

   private void drawArea(
      ClientWorld world,
      VertexConsumer lines,
      VertexConsumer soft,
      VertexConsumer quads,
      Matrix4f m,
      SusChunkFinderModuleWrapper.Cluster cl,
      double[] u,
      double level,
      float g,
      long nowMs,
      int color,
      float fillA
   ) {
      float in = smooth(range(g, 0.35F, 1.0F));
      if (!(in <= 0.0F)) {
         if (in < 1.0F && !Double.isNaN(level)) {
            if (this.mergeAnim.is("Expand")) {
               double s = popScale(in);
               double cx = (u[0] + u[2]) * 0.5;
               double cz = (u[1] + u[3]) * 0.5;
               u = new double[]{cx + (u[0] - cx) * s, cz + (u[1] - cz) * s, cx + (u[2] - cx) * s, cz + (u[3] - cz) * s};
            } else if (this.mergeAnim.is("Trace")) {
               traceRect(lines, m, u, level + 0.05, Colors.withAlpha(Colors.lighten(color, 0.3F), 0.95F), Math.min(1.0F, in / 0.7F));
               if (in < 0.7F) {
                  return;
               }

               in = (in - 0.7F) / 0.3F;
            }
         }

         int fill = fillA > 0.0F && !Double.isNaN(level) ? Colors.withAlpha(color, fillA * 0.25F * in) : 0;
         double breathe = 0.5 + 0.5 * Math.sin(nowMs / 520.0);
         this.drawRounded(
            world,
            lines,
            soft,
            quads,
            m,
            u[0],
            u[1],
            u[2],
            u[3],
            level,
            fill,
            Colors.withAlpha(Colors.lighten(color, 0.25F), 0.95F * in),
            Colors.withAlpha(Colors.lighten(color, 0.15F), (0.55F + 0.2F * (float)breathe) * in),
            Colors.withAlpha(color, 0.32F * in),
            2.5 * in,
            2.6F
         );
         if (g >= 1.0F) {
            this.scanRing(world, lines, soft, m, u, cl.x(), cl.z(), level, nowMs % 2400L / 2400.0, color);
         }
      }
   }

   private static void traceRect(VertexConsumer lines, Matrix4f m, double[] u, double y, int color, float part) {
      double[][] pts = new double[][]{{u[0], u[1]}, {u[2], u[1]}, {u[2], u[3]}, {u[0], u[3]}, {u[0], u[1]}};
      double total = 2.0 * (u[2] - u[0] + (u[3] - u[1]));
      double left = total * part;

      for (int i = 0; i < 4 && left > 0.0; i++) {
         double ax = pts[i][0];
         double az = pts[i][1];
         double bx = pts[i + 1][0];
         double bz = pts[i + 1][1];
         double len = Math.abs(bx - ax) + Math.abs(bz - az);
         double f = Math.min(1.0, left / len);
         EspBoxRenderer.tracer(lines, m, ax, y, az, ax + (bx - ax) * f, y, az + (bz - az) * f, color, 3.0F);
         left -= len;
      }
   }

   private static void brackets(VertexConsumer lines, Matrix4f m, double x1, double z1, double x2, double z2, double y, int color, float width) {
      double len = Math.max(0.6, Math.min(3.0, Math.min(x2 - x1, z2 - z1) * 0.2));
      double[][] corners = new double[][]{{x1, z1, 1.0, 1.0}, {x2, z1, -1.0, 1.0}, {x1, z2, 1.0, -1.0}, {x2, z2, -1.0, -1.0}};

      for (double[] c : corners) {
         EspBoxRenderer.tracer(lines, m, c[0], y, c[1], c[0] + c[2] * len, y, c[1], color, width);
         EspBoxRenderer.tracer(lines, m, c[0], y, c[1], c[0], y, c[1] + c[3] * len, color, width);
      }
   }

   private void scanRing(
      ClientWorld world, VertexConsumer lines, VertexConsumer soft, Matrix4f m, double[] u, double cx, double cz, double level, double phase, int color
   ) {
      double maxR = Math.max(
         Math.max(Math.hypot(u[0] - cx, u[1] - cz), Math.hypot(u[2] - cx, u[1] - cz)),
         Math.max(Math.hypot(u[0] - cx, u[3] - cz), Math.hypot(u[2] - cx, u[3] - cz))
      );
      double r = maxR * (1.0 - (1.0 - phase) * (1.0 - phase));
      double ri = Math.max(0.0, r - Math.max(2.5, maxR * 0.15));
      float a = (float)(1.0 - phase);
      int lead = Colors.withAlpha(color, 0.3F * a);
      int clear = color & 16777215;
      int rim = Colors.withAlpha(color, 0.6F * a);
      int n = 96;
      double pox = 0.0;
      double poz = 0.0;
      double pix = 0.0;
      double piz = 0.0;

      for (int i = 0; i <= n; i++) {
         double ang = i * Math.PI * 2.0 / n;
         double ox = cx + Math.cos(ang) * r;
         double oz = cz + Math.sin(ang) * r;
         double ix = cx + Math.cos(ang) * ri;
         double iz = cz + Math.sin(ang) * ri;
         if (i > 0) {
            double ax = clamp(pix, u[0], u[2]);
            double az = clamp(piz, u[1], u[3]);
            double bx = clamp(pox, u[0], u[2]);
            double bz = clamp(poz, u[1], u[3]);
            double qx = clamp(ox, u[0], u[2]);
            double qz = clamp(oz, u[1], u[3]);
            double px = clamp(ix, u[0], u[2]);
            double pz = clamp(iz, u[1], u[3]);
            double ya = this.ringY(world, ax, az, level);
            double yb = this.ringY(world, bx, bz, level);
            double yq = this.ringY(world, qx, qz, level);
            double yp = this.ringY(world, px, pz, level);
            if (!Double.isNaN(ya + yb + yq + yp)) {
               soft.vertex(m, (float)ax, (float)ya, (float)az).color(clear);
               soft.vertex(m, (float)bx, (float)yb, (float)bz).color(lead);
               soft.vertex(m, (float)qx, (float)yq, (float)qz).color(lead);
               soft.vertex(m, (float)px, (float)yp, (float)pz).color(clear);
            }

            double[] seg = clip(pox, poz, ox, oz, u);
            if (seg != null) {
               double y1 = this.ringY(world, seg[0], seg[1], level);
               double y2 = this.ringY(world, seg[2], seg[3], level);
               if (!Double.isNaN(y1 + y2)) {
                  EspBoxRenderer.tracer(lines, m, seg[0], y1, seg[1], seg[2], y2, seg[3], rim, 2.0F);
               }
            }
         }

         pox = ox;
         poz = oz;
         pix = ix;
         piz = iz;
      }
   }

   private double ringY(ClientWorld world, double x, double z, double level) {
      if (!Double.isNaN(level)) {
         return level + 0.02;
      } else {
         int g = this.groundY(world, (int)Math.floor(x), (int)Math.floor(z));
         return g == Integer.MIN_VALUE ? Double.NaN : g + 0.09;
      }
   }

   private static void centerMarker(
      VertexConsumer quads, VertexConsumer lines, Matrix4f m, double x, double y, double z, double t, double pulse, float show, int color
   ) {
      if (!(show <= 0.02F)) {
         double rad = (1.6 + 0.25 * pulse) * popScale(show);
         double yy = y + 0.06;
         double[] px = new double[4];
         double[] pz = new double[4];

         for (int i = 0; i < 4; i++) {
            double a = t * 0.9 + i * Math.PI / 2.0;
            px[i] = x + Math.cos(a) * rad;
            pz[i] = z + Math.sin(a) * rad;
         }

         int fill = Colors.withAlpha(color, 0.75F * show);
         int rim = Colors.withAlpha(color, 0.95F * show);

         for (int i = 0; i < 4; i++) {
            quads.vertex(m, (float)px[i], (float)yy, (float)pz[i]).color(fill);
         }

         for (int i = 0; i < 4; i++) {
            EspBoxRenderer.tracer(lines, m, px[i], yy, pz[i], px[(i + 1) % 4], yy, pz[(i + 1) % 4], rim, 2.0F);
         }
      }
   }

   private double heightAt(ClientWorld world, double x, double z, double level, double fallback) {
      if (!Double.isNaN(level)) {
         return level;
      } else {
         int g = this.groundY(world, (int)Math.floor(x), (int)Math.floor(z));
         return g == Integer.MIN_VALUE ? fallback : g + 0.03;
      }
   }

   private static double[] clip(double x0, double z0, double x1, double z1, double[] r) {
      double t0 = 0.0;
      double t1 = 1.0;
      double dx = x1 - x0;
      double dz = z1 - z0;
      double[] p = new double[]{-dx, dx, -dz, dz};
      double[] q = new double[]{x0 - r[0], r[2] - x0, z0 - r[1], r[3] - z0};

      for (int i = 0; i < 4; i++) {
         if (p[i] == 0.0) {
            if (q[i] < 0.0) {
               return null;
            }
         } else {
            double t = q[i] / p[i];
            if (p[i] < 0.0) {
               if (t > t1) {
                  return null;
               }

               t0 = Math.max(t0, t);
            } else {
               if (t < t0) {
                  return null;
               }

               t1 = Math.min(t1, t);
            }
         }
      }

      return new double[]{x0 + t0 * dx, z0 + t0 * dz, x0 + t1 * dx, z0 + t1 * dz};
   }

   private static double clamp(double v, double lo, double hi) {
      return Math.max(lo, Math.min(hi, v));
   }

   private static float range(float v, float from, float to) {
      return Math.max(0.0F, Math.min(1.0F, (v - from) / (to - from)));
   }

   private static float smooth(float a) {
      return a * a * (3.0F - 2.0F * a);
   }

   private static double popScale(float a) {
      double t = a - 1.0;
      return 1.0 + 2.2 * t * t * t + 1.2 * t * t;
   }

   private double overlayLevel(ClientWorld world, Collection<Long> chunks) {
      if (this.heightMode.is("Fixed Y")) {
         return this.fixedY.getFloat() + 0.03;
      } else {
         if (this.heightMode.is("Underground")) {
            double sum = 0.0;
            int n = 0;

            for (long k : chunks) {
               SusChunkFinderModuleWrapper.ChunkResult r = this.flagged.get(k);
               if (r != null) {
                  for (SusChunkFinderModuleWrapper.Hit h : r.hits()) {
                     sum += h.pos().getY();
                     n++;
                  }
               }
            }

            if (n > 0) {
               return Math.floor(sum / n) + 0.03;
            }
         } else if (!this.heightMode.is("Flat")) {
            return Double.NaN;
         }

         int top = Integer.MIN_VALUE;

         for (long kx : chunks) {
            int cx = ChunkPos.getPackedX(kx);
            int cz = ChunkPos.getPackedZ(kx);

            for (int z = 0; z < 16; z++) {
               for (int x = 0; x < 16; x++) {
                  top = Math.max(top, this.groundY(world, (cx << 4) + x, (cz << 4) + z));
               }
            }
         }

         return top == Integer.MIN_VALUE ? Double.NaN : top + 0.03;
      }
   }

   private int groundY(ClientWorld world, int x, int z) {
      long key = ChunkPos.toLong(x >> 4, z >> 4);
      int[] heights = this.groundCache.get(key);
      if (heights == null) {
         heights = groundHeights(world, x >> 4, z >> 4);
         if (heights == null) {
            return Integer.MIN_VALUE;
         }

         this.groundCache.put(key, heights);
      }

      return heights[(z & 15) << 4 | x & 15];
   }

   private static int[] groundHeights(ClientWorld world, int cx, int cz) {
      if (world.getChunkManager().getWorldChunk(cx, cz, false) == null) {
         return null;
      } else {
         int[] out = new int[256];
         int bottom = world.getBottomY();
         Mutable p = new Mutable();

         for (int lz = 0; lz < 16; lz++) {
            for (int lx = 0; lx < 16; lx++) {
               int x = (cx << 4) + lx;
               int z = (cz << 4) + lz;
               int y = world.getTopY(Type.MOTION_BLOCKING_NO_LEAVES, x, z);

               for (int i = 0; i < 40 && y > bottom; i++) {
                  BlockState below = world.getBlockState(p.set(x, y - 1, z));
                  if (!below.isIn(BlockTags.LOGS) && !below.isIn(BlockTags.LEAVES)) {
                     break;
                  }

                  y--;
               }

               out[lz << 4 | lx] = y;
            }
         }

         return out;
      }
   }

   private void drapeChunk(ClientWorld world, VertexConsumer quads, Matrix4f m, int cx, int cz, int color) {
      for (int lz = 0; lz < 16; lz++) {
         for (int lx = 0; lx < 16; lx++) {
            int x = (cx << 4) + lx;
            int z = (cz << 4) + lz;
            int g = this.groundY(world, x, z);
            if (g != Integer.MIN_VALUE) {
               quad(quads, m, x, z, x + 1.0, z + 1.0, g + 0.03, color);
            }
         }
      }
   }

   private void edge(
      ClientWorld world,
      VertexConsumer lines,
      VertexConsumer soft,
      Matrix4f m,
      double xa,
      double za,
      double xb,
      double zb,
      double level,
      int color,
      int wallColor,
      double wall,
      float width
   ) {
      if (!Double.isNaN(level)) {
         EspBoxRenderer.tracer(lines, m, xa, level, za, xb, level, zb, color, width);
         wallQuad(soft, m, xa, za, xb, zb, level, wallColor, wall);
      } else {
         boolean alongX = za == zb;
         double from = alongX ? Math.min(xa, xb) : Math.min(za, zb);
         double to = alongX ? Math.max(xa, xb) : Math.max(za, zb);
         double across = alongX ? za : xa;
         int sideA = (int)Math.floor(across - 0.5);
         int sideB = (int)Math.floor(across + 0.5);
         double prevY = Double.NaN;

         for (int b = (int)Math.floor(from); b < to; b++) {
            double s = Math.max(from, (double)b);
            double e = Math.min(to, b + 1.0);
            int g = alongX
               ? Math.max(this.groundY(world, b, sideA), this.groundY(world, b, sideB))
               : Math.max(this.groundY(world, sideA, b), this.groundY(world, sideB, b));
            if (g != Integer.MIN_VALUE && !(e <= s)) {
               double y = g + 0.06;
               if (!Double.isNaN(prevY) && prevY != y) {
                  if (alongX) {
                     EspBoxRenderer.tracer(lines, m, s, prevY, across, s, y, across, color, width);
                  } else {
                     EspBoxRenderer.tracer(lines, m, across, prevY, s, across, y, s, color, width);
                  }
               }

               if (alongX) {
                  EspBoxRenderer.tracer(lines, m, s, y, across, e, y, across, color, width);
                  wallQuad(soft, m, s, across, e, across, y, wallColor, wall);
               } else {
                  EspBoxRenderer.tracer(lines, m, across, y, s, across, y, e, color, width);
                  wallQuad(soft, m, across, s, across, e, y, wallColor, wall);
               }

               prevY = y;
            } else {
               prevY = Double.NaN;
            }
         }
      }
   }

   private static void wallQuad(VertexConsumer soft, Matrix4f m, double xa, double za, double xb, double zb, double y, int color, double h) {
      if (!(h <= 0.05)) {
         int clear = color & 16777215;
         soft.vertex(m, (float)xa, (float)y, (float)za).color(color);
         soft.vertex(m, (float)xb, (float)y, (float)zb).color(color);
         soft.vertex(m, (float)xb, (float)(y + h), (float)zb).color(clear);
         soft.vertex(m, (float)xa, (float)(y + h), (float)za).color(clear);
      }
   }

   private List<SusChunkFinderModuleWrapper.Cluster> clusters() {
      int combine = this.combineDistance.getInt();
      List<SusChunkFinderModuleWrapper.Zone> all = new ArrayList<>(this.zones);
      List<SusChunkFinderModuleWrapper.Cluster> out = new ArrayList<>();
      boolean[] used = new boolean[all.size()];

      for (int i = 0; i < all.size(); i++) {
         if (!used[i]) {
            List<SusChunkFinderModuleWrapper.Zone> group = new ArrayList<>();
            Deque<Integer> todo = new ArrayDeque<>();
            todo.add(i);
            used[i] = true;

            while (!todo.isEmpty()) {
               SusChunkFinderModuleWrapper.Zone z = all.get(todo.poll());
               group.add(z);

               for (int j = 0; j < all.size(); j++) {
                  if (!used[j] && chunkGap(z.chunks(), all.get(j).chunks()) <= combine) {
                     used[j] = true;
                     todo.add(j);
                  }
               }
            }

            double wx = 0.0;
            double wy = 0.0;
            double wz = 0.0;
            double w = 0.0;
            double score = 0.0;
            Set<Long> chunks = new HashSet<>();

            for (SusChunkFinderModuleWrapper.Zone z : group) {
               wx += z.x();
               wy += z.y();
               wz += z.z();
               w++;
               score += z.score();
               chunks.addAll(z.chunks());
            }

            List<Long> sorted = new ArrayList<>(chunks);
            Collections.sort(sorted);
            out.add(new SusChunkFinderModuleWrapper.Cluster(group, chunks, wx / w, wy / w, wz / w, score, sorted.toString()));
         }
      }

      return out;
   }

   private static int chunkGap(Set<Long> a, Set<Long> b) {
      int best = Integer.MAX_VALUE;

      for (long x : a) {
         for (long y : b) {
            int d = Math.max(Math.abs(ChunkPos.getPackedX(x) - ChunkPos.getPackedX(y)), Math.abs(ChunkPos.getPackedZ(x) - ChunkPos.getPackedZ(y)));
            best = Math.min(best, d);
         }
      }

      return best;
   }

   private static double[] rect(Collection<Long> chunks) {
      double x1 = Double.MAX_VALUE;
      double z1 = Double.MAX_VALUE;
      double x2 = -Double.MAX_VALUE;
      double z2 = -Double.MAX_VALUE;

      for (long k : chunks) {
         x1 = Math.min(x1, ChunkPos.getPackedX(k) * 16.0);
         z1 = Math.min(z1, ChunkPos.getPackedZ(k) * 16.0);
         x2 = Math.max(x2, ChunkPos.getPackedX(k) * 16.0 + 16.0);
         z2 = Math.max(z2, ChunkPos.getPackedZ(k) * 16.0 + 16.0);
      }

      return new double[]{x1, z1, x2, z2};
   }

   private static double lerp(double a, double b, float t) {
      return a + (b - a) * t;
   }

   private static double mapTo(double v, double a1, double a2, double b1, double b2) {
      return a2 - a1 < 1.0E-6 ? (b1 + b2) * 0.5 : b1 + (v - a1) / (a2 - a1) * (b2 - b1);
   }

   private void outlineRect(
      ClientWorld world,
      VertexConsumer lines,
      VertexConsumer soft,
      Matrix4f m,
      double x1,
      double z1,
      double x2,
      double z2,
      double level,
      int color,
      int wallColor,
      double wall,
      float width
   ) {
      this.edge(world, lines, soft, m, x1, z1, x2, z1, level, color, wallColor, wall, width);
      this.edge(world, lines, soft, m, x2, z1, x2, z2, level, color, wallColor, wall, width);
      this.edge(world, lines, soft, m, x2, z2, x1, z2, level, color, wallColor, wall, width);
      this.edge(world, lines, soft, m, x1, z2, x1, z1, level, color, wallColor, wall, width);
   }

   private static void wall(VertexConsumer quads, Matrix4f m, double[] r, double y, double h, int color, int clear) {
      if (!(h <= 0.01)) {
         double[][] e = new double[][]{{r[0], r[1], r[2], r[1]}, {r[2], r[1], r[2], r[3]}, {r[2], r[3], r[0], r[3]}, {r[0], r[3], r[0], r[1]}};
         float y0 = (float)y;
         float y1 = (float)(y + h);

         for (double[] s : e) {
            quads.vertex(m, (float)s[0], y0, (float)s[1]).color(color);
            quads.vertex(m, (float)s[2], y0, (float)s[3]).color(color);
            quads.vertex(m, (float)s[2], y1, (float)s[3]).color(clear);
            quads.vertex(m, (float)s[0], y1, (float)s[1]).color(clear);
         }
      }
   }

   private void drawEstimate(
      WorldRenderContext context,
      Matrix4f matrix,
      VertexConsumer lines,
      VertexConsumer glow,
      MinecraftClient client,
      SusChunkFinderModuleWrapper.Cluster cl,
      double y,
      int chunkC,
      double t,
      double pulse,
      float show
   ) {
      if (!(show <= 0.02F)) {
         Vector3f[] axes = Glow.billboardAxes();
         double bob = Math.sin(t * 2.0) * 0.25;
         double x = cl.x();
         double z = cl.z();
         lines.vertex(matrix, (float)x, (float)y, (float)z).color(Colors.withAlpha(chunkC, 0.95F * show)).lineWidth(3.0F);
         lines.vertex(matrix, (float)x, (float)y + 48.0F, (float)z).color(chunkC & 16777215).lineWidth(3.0F);
         Glow.groundRing(glow, matrix, x, y - 0.45, z, 1.2 + 0.25 * pulse, 0.3, Colors.withAlpha(chunkC, 0.8F * show), 40);
         Glow.groundDashes(glow, matrix, x, y - 0.44, z, 2.0, 0.08, Colors.withAlpha(chunkC, 0.7F * show), 8, 0.5, t * 0.8);
         Glow.star(glow, matrix, x, y + 1.2 + bob, z, 0.55, t, Colors.withAlpha(chunkC, 0.95F * show), axes);
         if (this.tracers.get()) {
            EspBoxRenderer.tracerFromEye(lines, matrix, x, y, z, Colors.withAlpha(chunkC, 0.85F * show), 1.4F);
         }

         if (show > 0.5F) {
            int dist = (int)Math.round(Math.sqrt(client.player.squaredDistanceTo(x, y, z)));
            Text big = Ui.bold("Base estimate");
            Text small = Ui.t(
               (int)Math.floor(x)
                  + ", "
                  + (int)Math.floor(y)
                  + ", "
                  + (int)Math.floor(z)
                  + "   ·   "
                  + dist
                  + "m   ·   "
                  + cl.zones().size()
                  + (cl.zones().size() == 1 ? " zone" : " zones")
            );
            WorldLabel.draw(context, x, y + 3.2 + bob, z, big, small, chunkC | 0xFF000000, -4670526, -1206906346, 0.8F, true);
         }
      }
   }

   private static int surfaceY(MinecraftClient client, Collection<Long> chunks) {
      int best = Integer.MIN_VALUE;

      for (long k : chunks) {
         WorldChunk chunk = client.world.getChunkManager().getWorldChunk(ChunkPos.getPackedX(k), ChunkPos.getPackedZ(k));
         if (chunk != null) {
            Heightmap hm = chunk.getHeightmap(Type.WORLD_SURFACE);

            for (int x = 0; x < 16; x++) {
               for (int z = 0; z < 16; z++) {
                  best = Math.max(best, hm.get(x, z));
               }
            }
         }
      }

      return best == Integer.MIN_VALUE ? (int)Math.floor(client.player.getY()) : best;
   }

   private static void bandQuad(
      VertexConsumer buf, Matrix4f m, double ax1, double az1, double ax2, double az2, double bx1, double bz1, double bx2, double bz2, double y, int ca, int cb
   ) {
      float yy = (float)y;
      buf.vertex(m, (float)ax1, yy, (float)az1).color(ca);
      buf.vertex(m, (float)ax2, yy, (float)az2).color(ca);
      buf.vertex(m, (float)bx2, yy, (float)bz2).color(cb);
      buf.vertex(m, (float)bx1, yy, (float)bz1).color(cb);
   }

   private static boolean isRect(Set<Long> chunks, double[] r) {
      long w = Math.round((r[2] - r[0]) / 16.0);
      long h = Math.round((r[3] - r[1]) / 16.0);
      return !chunks.isEmpty() && w * h == chunks.size();
   }

   private void drawRounded(
      ClientWorld world,
      VertexConsumer lines,
      VertexConsumer soft,
      VertexConsumer quads,
      Matrix4f m,
      double x1,
      double z1,
      double x2,
      double z2,
      double level,
      int fill,
      int line,
      int glowC,
      int wallC,
      double wall,
      float width
   ) {
      if (!(x2 - x1 < 0.5) && !(z2 - z1 < 0.5)) {
         double rad = Math.min(3.0, Math.min(x2 - x1, z2 - z1) * 0.2);
         boolean drape = Double.isNaN(level);
         if (fill >>> 24 != 0) {
            if (drape) {
               this.drapeRounded(world, soft, m, x1, z1, x2, z2, rad, fill);
            } else {
               fillRounded(quads, m, x1, z1, x2, z2, rad, level - 0.01, fill);
            }
         }

         List<double[]> path = roundedPath(x1, z1, x2, z2, rad);
         int n = path.size();
         double[] ys = new double[n];

         for (int i = 0; i < n; i++) {
            double[] p = path.get(i);
            ys[i] = drape ? this.groundAt(world, p[0] - p[2] * 0.3, p[1] - p[3] * 0.3, 0.06) : level + 0.02;
         }

         int clear = glowC & 16777215;

         for (int i = 0; i < n; i++) {
            int j = (i + 1) % n;
            double[] a = path.get(i);
            double[] b = path.get(j);
            double ya = ys[i];
            double yb = ys[j];
            if (!Double.isNaN(ya) && !Double.isNaN(yb)) {
               if (glowC >>> 24 != 0) {
                  this.band(world, soft, m, a, b, ya, yb, 0.7, glowC, clear, drape);
                  this.band(world, soft, m, a, b, ya, yb, 2.0, Colors.withAlpha(glowC, (glowC >>> 24) / 255.0F * 0.4F), clear, drape);
                  this.band(world, soft, m, a, b, ya, yb, -1.6, Colors.withAlpha(glowC, (glowC >>> 24) / 255.0F * 0.55F), clear, drape);
               }

               if (wall > 0.05 && wallC >>> 24 != 0) {
                  int wc = wallC & 16777215;
                  soft.vertex(m, (float)a[0], (float)ya, (float)a[1]).color(wallC);
                  soft.vertex(m, (float)b[0], (float)yb, (float)b[1]).color(wallC);
                  soft.vertex(m, (float)b[0], (float)(yb + wall), (float)b[1]).color(wc);
                  soft.vertex(m, (float)a[0], (float)(ya + wall), (float)a[1]).color(wc);
               }

               if (line >>> 24 != 0) {
                  EspBoxRenderer.tracer(lines, m, a[0], ya, a[1], b[0], yb, b[1], line, width);
               }
            }
         }
      }
   }

   private void band(
      ClientWorld world, VertexConsumer soft, Matrix4f m, double[] a, double[] b, double ya, double yb, double width, int c, int clear, boolean drape
   ) {
      double ax = a[0] + a[2] * width;
      double az = a[1] + a[3] * width;
      double bx = b[0] + b[2] * width;
      double bz = b[1] + b[3] * width;
      double yax = ya;
      double ybx = yb;
      if (drape) {
         yax = this.groundAt(world, ax, az, 0.06);
         ybx = this.groundAt(world, bx, bz, 0.06);
         if (Double.isNaN(yax) || Double.isNaN(ybx)) {
            return;
         }
      }

      soft.vertex(m, (float)a[0], (float)ya, (float)a[1]).color(c);
      soft.vertex(m, (float)b[0], (float)yb, (float)b[1]).color(c);
      soft.vertex(m, (float)bx, (float)ybx, (float)bz).color(clear);
      soft.vertex(m, (float)ax, (float)yax, (float)az).color(clear);
   }

   private double groundAt(ClientWorld world, double x, double z, double lift) {
      int g = this.groundY(world, (int)Math.floor(x), (int)Math.floor(z));
      return g == Integer.MIN_VALUE ? Double.NaN : g + lift;
   }

   private static List<double[]> roundedPath(double x1, double z1, double x2, double z2, double rad) {
      SusChunkFinderModuleWrapper.PathKey key = new SusChunkFinderModuleWrapper.PathKey(x1, z1, x2, z2, rad);
      List<double[]> cached = PATHS.get(key);
      if (cached != null) {
         return cached;
      } else {
         if (PATHS.size() > 2048) {
            PATHS.clear();
         }

         List<double[]> path = buildRoundedPath(x1, z1, x2, z2, rad);
         PATHS.put(key, path);
         return path;
      }
   }

   private static List<double[]> buildRoundedPath(double x1, double z1, double x2, double z2, double rad) {
      List<double[]> out = new ArrayList<>();
      double[][] centres = new double[][]{{x2 - rad, z1 + rad}, {x2 - rad, z2 - rad}, {x1 + rad, z2 - rad}, {x1 + rad, z1 + rad}};
      int arc = rad > 0.01 ? 8 : 1;

      for (int c = 0; c < 4; c++) {
         double start = Math.toRadians(-90.0 + 90.0 * c);

         for (int k = 0; k <= arc; k++) {
            double ang = start + (Math.PI / 2) * (arc == 1 ? 0.5 : (double)k / arc);
            double nx = Math.cos(ang);
            double nz = Math.sin(ang);
            out.add(new double[]{centres[c][0] + nx * rad, centres[c][1] + nz * rad, nx, nz});
            if (arc == 1) {
               break;
            }
         }

         double[] from = out.get(out.size() - 1);
         double[] next = centres[(c + 1) % 4];
         double endAng = start + (Math.PI / 2);
         double nx = Math.cos(endAng);
         double nz = Math.sin(endAng);
         double tx = next[0] + Math.cos(endAng) * rad;
         double tz = next[1] + Math.sin(endAng) * rad;
         double len = Math.hypot(tx - from[0], tz - from[1]);
         int steps = (int)Math.floor(len);

         for (int kx = 1; kx < steps; kx++) {
            double f = (double)kx / steps;
            out.add(new double[]{from[0] + (tx - from[0]) * f, from[1] + (tz - from[1]) * f, nx, nz});
         }
      }

      return out;
   }

   private static double roundedSdf(double x, double z, double x1, double z1, double x2, double z2, double rad) {
      double cx = (x1 + x2) * 0.5;
      double cz = (z1 + z2) * 0.5;
      double hx = (x2 - x1) * 0.5;
      double hz = (z2 - z1) * 0.5;
      double qx = Math.abs(x - cx) - hx + rad;
      double qz = Math.abs(z - cz) - hz + rad;
      double ox = Math.max(qx, 0.0);
      double oz = Math.max(qz, 0.0);
      return Math.sqrt(ox * ox + oz * oz) + Math.min(Math.max(qx, qz), 0.0) - rad;
   }

   private static void fillRounded(VertexConsumer buf, Matrix4f m, double x1, double z1, double x2, double z2, double rad, double y, int color) {
      quad(buf, m, x1 + rad, z1, x2 - rad, z2, y, color);
      if (!(rad <= 0.01)) {
         quad(buf, m, x1, z1 + rad, x1 + rad, z2 - rad, y, color);
         quad(buf, m, x2 - rad, z1 + rad, x2, z2 - rad, y, color);
         double[][] centres = new double[][]{{x2 - rad, z1 + rad}, {x2 - rad, z2 - rad}, {x1 + rad, z2 - rad}, {x1 + rad, z1 + rad}};
         float yy = (float)y;

         for (int c = 0; c < 4; c++) {
            double start = Math.toRadians(-90.0 + 90.0 * c);

            for (int k = 0; k < 8; k++) {
               double a0 = start + (Math.PI / 2) * k / 8.0;
               double a1 = start + (Math.PI / 2) * (k + 1) / 8.0;
               float cx = (float)centres[c][0];
               float cz = (float)centres[c][1];
               buf.vertex(m, cx, yy, cz).color(color);
               buf.vertex(m, (float)(cx + Math.cos(a0) * rad), yy, (float)(cz + Math.sin(a0) * rad)).color(color);
               buf.vertex(m, (float)(cx + Math.cos(a1) * rad), yy, (float)(cz + Math.sin(a1) * rad)).color(color);
               buf.vertex(m, (float)(cx + Math.cos(a1) * rad), yy, (float)(cz + Math.sin(a1) * rad)).color(color);
            }
         }
      }
   }

   private void drapeRounded(ClientWorld world, VertexConsumer soft, Matrix4f m, double x1, double z1, double x2, double z2, double rad, int color) {
      float base = (color >>> 24) / 255.0F;

      for (int x = (int)Math.floor(x1); x < (int)Math.ceil(x2); x++) {
         for (int z = (int)Math.floor(z1); z < (int)Math.ceil(z2); z++) {
            double d = roundedSdf(x + 0.5, z + 0.5, x1, z1, x2, z2, rad);
            if (!(d > 0.75)) {
               float cover = 1.0F;
               if (d > -0.75) {
                  int in = 0;

                  for (int i = 0; i < 4; i++) {
                     for (int j = 0; j < 4; j++) {
                        if (roundedSdf(x + (i + 0.5) / 4.0, z + (j + 0.5) / 4.0, x1, z1, x2, z2, rad) <= 0.0) {
                           in++;
                        }
                     }
                  }

                  cover = in / 16.0F;
               }

               if (!(cover <= 0.0F)) {
                  int g = this.groundY(world, x, z);
                  if (g != Integer.MIN_VALUE) {
                     float rim = (float)Math.exp(Math.min(0.0, d) / 1.8);
                     quad(soft, m, x, z, x + 1.0, z + 1.0, g + 0.03, Colors.withAlpha(color, Math.min(1.0F, base * cover * (0.8F + 0.9F * rim))));
                  }
               }
            }
         }
      }
   }

   private static void quad(VertexConsumer buf, Matrix4f m, double x1, double z1, double x2, double z2, double y, int color) {
      float ax = (float)x1;
      float az = (float)z1;
      float bx = (float)x2;
      float bz = (float)z2;
      float yy = (float)y;
      buf.vertex(m, ax, yy, az).color(color);
      buf.vertex(m, bx, yy, az).color(color);
      buf.vertex(m, bx, yy, bz).color(color);
      buf.vertex(m, ax, yy, bz).color(color);
   }

   public static SusChunkFinderModuleWrapper getInstance() {
      return instance;
   }

   private record ChunkResult(long key, List<SusChunkFinderModuleWrapper.Hit> hits, List<BlockPos> geode, double score, long scannedAt) {
   }

   private record Cluster(List<SusChunkFinderModuleWrapper.Zone> zones, Set<Long> chunks, double x, double y, double z, double score, String sig) {
   }

   public record GeodeEstimate(double x, double y, double z, int cells) {
   }

   private record Hit(BlockPos pos, SusChunkFinderModuleWrapper.Signal signal) {
   }

   private record PathKey(double x1, double z1, double x2, double z2, double rad) {
   }

   private static enum Signal {
      GEODE("geode", "Grown amethyst (geodes)", 1.0, -4883457),
      COCOA("cocoa", "Ripe cocoa beans", 0.5, -3573187),
      KELP("kelp", "Tall kelp", 1.0, -12598165),
      DRIPSTONE("dripstone", "Long dripstone", 1.0, -3562882),
      VINES("vines", "Long hanging vines", 0.5, -11625926),
      BAMBOO("bamboo", "Tall bamboo", 0.5, -6564774),
      SUGAR_CANE("sugarcane", "Full-height sugar cane", 0.25, -5709702),
      CACTUS("cactus", "Full-height cactus", 0.25, -13660358),
      BERRIES("berries", "Ripe sweet berries", 0.25, -2080678);

      final String key;
      final String label;
      final double weight;
      final int color;

      private Signal(String key, String label, double weight, int color) {
         this.key = key;
         this.label = label;
         this.weight = weight;
         this.color = color;
      }
   }

   private record Zone(Set<Long> chunks, double x, double y, double z, double score, int hits, String sig) {
   }
}
