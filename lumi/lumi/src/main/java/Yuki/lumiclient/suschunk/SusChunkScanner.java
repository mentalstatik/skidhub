package Yuki.lumiclient.suschunk;

import Yuki.lumiclient.settings.SliderSetting;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Deque;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.block.Blocks;
import net.minecraft.block.Block;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.block.BlockState;
import net.minecraft.world.chunk.WorldChunk;
import net.minecraft.world.chunk.ChunkSection;
import net.minecraft.client.MinecraftClient;
import net.minecraft.util.math.ChunkSectionPos;

public class SusChunkScanner {
   public static final int POINTS_PER_SENSITIVITY = 5;
   private static final int GEODE_LINK_DISTANCE = 5;
   private static final int LIGHT_ZERO = 0;
   private static final int LIGHT_AIR_BOUNDARY = 4;
   private static final boolean DEBUG_LOG = Boolean.getBoolean("lumi.sus.debug");
   private final SliderSetting sensitivity;
   private final int fixedThreshold;
   private final Map<Long, ChunkScore> scores = new ConcurrentHashMap();
   private final Deque<Long> queue = new ArrayDeque();
   private final Set<Long> lightRescans = ConcurrentHashMap.newKeySet();
   private final Set<Long> alertedChunks = new HashSet();
   private volatile List<Flag> flags = List.of();
   private volatile List<Zone> zones = List.of();
   private ChunkPos lastQueueCenter;
   private int tickCounter;

   public SusChunkScanner(SliderSetting sensitivity) {
      this.sensitivity = sensitivity;
      this.fixedThreshold = 0;
      ServerLightCache var10000 = ServerLightCache.get();
      Set var10001 = this.lightRescans;
      Objects.requireNonNull(var10001);
      Objects.requireNonNull(var10001);
      var10000.addDirtyListener(var10001::add);
   }

   public SusChunkScanner(int fixedThreshold) {
      this.sensitivity = null;
      this.fixedThreshold = fixedThreshold;
      ServerLightCache var10000 = ServerLightCache.get();
      Set var10001 = this.lightRescans;
      Objects.requireNonNull(var10001);
      Objects.requireNonNull(var10001);
      var10000.addDirtyListener(var10001::add);
   }

   public List<Flag> flags() {
      return this.flags;
   }

   public List<Zone> zones() {
      return this.zones;
   }

   public Set<BlockPos> amethystCells() {
      Set<BlockPos> cells = new HashSet();
      int threshold = this.threshold();

      for(ChunkScore score : this.scores.values()) {
         if (score.score >= (double)threshold) {
            cells.addAll(score.amethystCells);
         }
      }

      return cells;
   }

   public int threshold() {
      return this.sensitivity != null ? this.sensitivity.getInt() * 5 : this.fixedThreshold;
   }

   public void clear() {
      this.scores.clear();
      this.queue.clear();
      this.lightRescans.clear();
      this.alertedChunks.clear();
      this.flags = List.of();
      this.zones = List.of();
      this.lastQueueCenter = null;
   }

   public void tick() {
      MinecraftClient mc = MinecraftClient.getInstance();
      if (mc.world != null && mc.player != null) {
         try {
            this.refillQueueIfNeeded(mc);
            int budget = 10;
            long deadline = System.nanoTime() + 2000000L;
            int scanned = this.scanLightRescans(mc, budget, deadline);
            this.scanQueue(mc, budget - scanned, deadline);
            if (++this.tickCounter % 10 == 0) {
               this.rebuild(mc);
            }
         } catch (Exception var6) {
         }
      }

   }

   private int scanLightRescans(MinecraftClient mc, int budget, long deadline) {
      if (this.lightRescans.isEmpty()) {
         return 0;
      } else {
         int scanned = 0;
         Iterator<Long> iterator = this.lightRescans.iterator();

         while(iterator.hasNext() && scanned < budget && System.nanoTime() < deadline) {
            long key = (Long)iterator.next();
            iterator.remove();
            WorldChunk chunk = mc.world.getChunkManager().getWorldChunk(ChunkPos.getPackedX(key), ChunkPos.getPackedZ(key), false);
            if (chunk != null && this.scores.containsKey(key)) {
               this.scores.put(key, this.scanChunk(mc, chunk));
               ++scanned;
            }
         }

         return scanned;
      }
   }

   private void scanQueue(MinecraftClient mc, int budget, long deadline) {
      int scanned = 0;
      int polled = 0;

      while(scanned < budget && polled < 128 && !this.queue.isEmpty() && System.nanoTime() < deadline) {
         ++polled;
         long key = (Long)this.queue.pollFirst();
         if (!this.scores.containsKey(key)) {
            WorldChunk chunk = mc.world.getChunkManager().getWorldChunk(ChunkPos.getPackedX(key), ChunkPos.getPackedZ(key), false);
            if (chunk != null) {
               this.scores.put(key, this.scanChunk(mc, chunk));
               ++scanned;
            }
         }
      }

   }

   private void refillQueueIfNeeded(MinecraftClient mc) {
      ChunkPos center = mc.player.getChunkPos();
      if (this.queue.isEmpty() || this.lastQueueCenter == null || Math.max(Math.abs(center.x - this.lastQueueCenter.x), Math.abs(center.z - this.lastQueueCenter.z)) >= 3) {
         this.lastQueueCenter = center;
         this.queue.clear();
         int radius = Math.min((Integer)mc.options.getViewDistance().getValue() + 1, 16);
         List<Long> order = new ArrayList();

         for(int dx = -radius; dx <= radius; ++dx) {
            for(int dz = -radius; dz <= radius; ++dz) {
               long key = ChunkPos.toLong(center.x + dx, center.z + dz);
               if (!this.scores.containsKey(key)) {
                  order.add(key);
               }
            }
         }

         order.sort(Comparator.comparingDouble((k) -> Math.hypot((double)(ChunkPos.getPackedX(k) - center.x), (double)(ChunkPos.getPackedZ(k) - center.z))));
         this.queue.addAll(order);
      }

   }

   private static boolean isPlantTarget(BlockState state) {
      Block block = state.getBlock();
      return block == Blocks.KELP || block == Blocks.KELP_PLANT || block == Blocks.BAMBOO || block == Blocks.SWEET_BERRY_BUSH || block == Blocks.VINE || block == Blocks.POINTED_DRIPSTONE;
   }

   private ChunkScore scanChunk(MinecraftClient mc, WorldChunk chunk) {
      ChunkScore result = new ChunkScore(chunk.getPos().toLong());
      this.detectAmethyst(mc, chunk, result);
      result.computeScore();
      if (DEBUG_LOG && result.score > (double)0.0F) {
      }

      return result;
   }

   private void detectAmethyst(MinecraftClient mc, WorldChunk chunk, ChunkScore result) {
      BlockPos center = findGeodeCenter(mc, chunk);
      if (center != null) {
         int minX = center.getX() - 8;
         int maxX = center.getX() + 8;
         int minY = Math.max(-58, center.getY() - 8);
         int maxY = Math.min(30, center.getY() + 8);
         int minZ = center.getZ() - 8;
         int maxZ = center.getZ() + 8;
         BlockPos.Mutable cursor = new BlockPos.Mutable();

         for(int y = minY; y <= maxY; ++y) {
            for(int x = minX; x <= maxX; ++x) {
               for(int z = minZ; z <= maxZ; ++z) {
                  if (x != center.getX() || y != center.getY() || z != center.getZ()) {
                     BlockPos cell = new BlockPos(x, y, z);
                     BlockState state = mc.world.getBlockState(cell);
                     if (state.isOf(Blocks.AMETHYST_CLUSTER) || state.isAir()) {
                        int ownLight = ServerLightCache.get().serverBlockLight(x, y, z);
                        if (ownLight == 0) {
                           int maxLight = 0;
                           boolean hasLight4Air = false;

                           for(Direction dir : Direction.values()) {
                              cursor.set(cell).move(dir);
                              int light = ServerLightCache.get().serverBlockLight(cursor.getX(), cursor.getY(), cursor.getZ());
                              if (light > maxLight) {
                                 maxLight = light;
                              }

                              BlockState nState = mc.world.getBlockState(cursor);
                              if (light == 4 && (nState.isAir() || nState.isOf(Blocks.AMETHYST_CLUSTER))) {
                                 hasLight4Air = true;
                              }
                           }

                           if (maxLight == 4 && hasLight4Air) {
                              result.amethystCells.add(cell);
                              result.add(SusChunkScanner.SignalType.AMETHYST, cell);
                           }
                        }
                     }
                  }
               }
            }
         }

      }
   }

   private static BlockPos findGeodeCenter(MinecraftClient mc, WorldChunk chunk) {
      int minX = chunk.getPos().getStartX();
      int minZ = chunk.getPos().getStartZ();

      for(int y = -58; y <= 30; ++y) {
         for(int x = minX; x < minX + 16; ++x) {
            for(int z = minZ; z < minZ + 16; ++z) {
               BlockPos pos = new BlockPos(x, y, z);
               BlockState state = mc.world.getBlockState(pos);
               if (state.isOf(Blocks.BUDDING_AMETHYST) || state.isOf(Blocks.AMETHYST_BLOCK)) {
                  return pos;
               }
            }
         }
      }

      return null;
   }

   private void detectGrowth(MinecraftClient mc, WorldChunk chunk, ChunkScore result) {
      ChunkSection[] sections = chunk.getSectionArray();
      int minSectionY = chunk.getBottomSectionCoord();
      int loSection = ChunkSectionPos.getSectionCoord(-12);
      int hiSection = ChunkSectionPos.getSectionCoord(80);
      int baseX = chunk.getPos().getStartX();
      int baseZ = chunk.getPos().getStartZ();
      BlockPos.Mutable cursor = new BlockPos.Mutable();

      for(int s = 0; s < sections.length; ++s) {
         int sectionY = minSectionY + s;
         if (sectionY >= loSection && sectionY <= hiSection) {
            ChunkSection section = sections[s];
            if (!section.isEmpty() && section.getBlockStateContainer().hasAny(SusChunkScanner::isPlantTarget)) {
               int baseY = sectionY << 4;

               for(int y = 0; y < 16; ++y) {
                  int worldY = baseY + y;
                  if (worldY >= -12 && worldY <= 80) {
                     for(int z = 0; z < 16; ++z) {
                        for(int x = 0; x < 16; ++x) {
                           BlockState state = section.getBlockState(x, y, z);
                           if (isPlantTarget(state)) {
                              cursor.set(baseX + x, worldY, baseZ + z);
                              this.inspectPlant(mc, state, cursor, result);
                           }
                        }
                     }
                  }
               }
            }
         }
      }

   }

   private void inspectPlant(MinecraftClient mc, BlockState state, BlockPos pos, ChunkScore result) {
      Block block = state.getBlock();
      if (block != Blocks.KELP && block == Blocks.KELP_PLANT) {
      }

      if (block == Blocks.BAMBOO) {
      }

      if (block == Blocks.SWEET_BERRY_BUSH) {
      }

      if (block == Blocks.VINE) {
      }

      if (block == Blocks.POINTED_DRIPSTONE) {
      }

   }

   private static int columnLength(MinecraftClient mc, BlockPos start, Direction dir, Block... blocks) {
      int length = 1;
      BlockPos.Mutable cursor = start.mutableCopy();
      if (length < 40) {
         cursor.move(dir);
         BlockState state = mc.world.getBlockState(cursor);

         for(Block block : blocks) {
            if (state.isOf(block)) {
            }
         }
      }

      return length;
   }

   private void rebuild(MinecraftClient mc) {
      this.scores.keySet().removeIf((key) -> mc.world.getChunkManager().getWorldChunk(ChunkPos.getPackedX(key), ChunkPos.getPackedZ(key), false) == null);
      int threshold = this.threshold();
      Map<Long, FlagAggregate> aggregates = new HashMap();

      for(ChunkScore score : this.scores.values()) {
         if (score.score >= (double)threshold) {
            FlagAggregate agg = (FlagAggregate)aggregates.computeIfAbsent(score.chunkKey, FlagAggregate::new);
            agg.score = Math.max(agg.score, score.score);
            agg.hitWeight += score.hitWeight;
            agg.hitX += score.hitX;
            agg.hitZ += score.hitZ;
         }
      }

      for(Geode geode : this.clusterGeodes()) {
         if (!(geode.score() < (double)threshold)) {
            for(long chunkKey : geode.chunks()) {
               FlagAggregate agg = (FlagAggregate)aggregates.computeIfAbsent(chunkKey, FlagAggregate::new);
               agg.score = Math.max(agg.score, geode.score());
            }

            double weight = SusChunkScanner.SignalType.AMETHYST.weight;

            for(BlockPos cell : geode.cells()) {
               FlagAggregate agg = (FlagAggregate)aggregates.get(ChunkPos.toLong(cell.getX() >> 4, cell.getZ() >> 4));
               if (agg != null) {
                  agg.hitWeight += weight;
                  agg.hitX += ((double)cell.getX() + (double)0.5F) * weight;
                  agg.hitZ += ((double)cell.getZ() + (double)0.5F) * weight;
               }
            }

            if (DEBUG_LOG) {
            }
         }
      }

      List<Flag> flagged = new ArrayList();

      for(FlagAggregate agg : aggregates.values()) {
         flagged.add(new Flag(agg.chunkKey, agg.score));
      }

      this.flags = List.copyOf(flagged);
      this.zones = this.buildZones(flagged, aggregates);
   }

   private List<Geode> clusterGeodes() {
      List<BlockPos> cells = new ArrayList();

      for(ChunkScore score : this.scores.values()) {
         cells.addAll(score.amethystCells);
      }

      int n = cells.size();
      if (n == 0) {
         return List.of();
      } else {
         int[] parent = new int[n];

         for(int i = 0; i < n; parent[i] = i++) {
         }

         for(int i = 0; i < n; ++i) {
            BlockPos a = (BlockPos)cells.get(i);

            for(int j = i + 1; j < n; ++j) {
               BlockPos b = (BlockPos)cells.get(j);
               int chebyshev = Math.max(Math.abs(a.getX() - b.getX()), Math.max(Math.abs(a.getY() - b.getY()), Math.abs(a.getZ() - b.getZ())));
               if (chebyshev <= 5) {
                  parent[find(parent, i)] = find(parent, j);
               }
            }
         }

         Map<Integer, List<BlockPos>> groups = new HashMap();

         for(int i = 0; i < n; ++i) {
            ((List)groups.computeIfAbsent(find(parent, i), (k) -> new ArrayList())).add((BlockPos)cells.get(i));
         }

         List<Geode> geodes = new ArrayList();

         for(List<BlockPos> group : groups.values()) {
            Set<Long> chunks = new HashSet();
            double sx = (double)0.0F;
            double sz = (double)0.0F;

            for(BlockPos c : group) {
               chunks.add(ChunkPos.toLong(c.getX() >> 4, c.getZ() >> 4));
               sx += (double)c.getX() + (double)0.5F;
               sz += (double)c.getZ() + (double)0.5F;
            }

            double score = SusChunkScanner.SignalType.AMETHYST.weight * (double)Math.min(group.size(), SusChunkScanner.SignalType.AMETHYST.cap);
            geodes.add(new Geode(List.copyOf(group), Set.copyOf(chunks), score, sx / (double)group.size(), sz / (double)group.size()));
         }

         return geodes;
      }
   }

   private static int find(int[] parent, int i) {
      while(parent[i] != i) {
         parent[i] = parent[parent[i]];
         i = parent[i];
      }

      return i;
   }

   private List<Zone> buildZones(List<Flag> flagged, Map<Long, FlagAggregate> aggregates) {
      int radius = 3;
      Map<Long, Flag> byKey = new HashMap();

      for(Flag flag : flagged) {
         byKey.put(flag.chunkKey(), flag);
      }

      List<Zone> built = new ArrayList();
      Set<Long> visited = new HashSet();

      for(Flag seed : flagged) {
         if (visited.add(seed.chunkKey())) {
            List<Flag> group = new ArrayList();
            Deque<Flag> frontier = new ArrayDeque(List.of(seed));

            while(!frontier.isEmpty()) {
               Flag current = (Flag)frontier.poll();
               group.add(current);
               int cx = ChunkPos.getPackedX(current.chunkKey());
               int cz = ChunkPos.getPackedZ(current.chunkKey());

               for(int dx = -radius; dx <= radius; ++dx) {
                  for(int dz = -radius; dz <= radius; ++dz) {
                     if (dx != 0 || dz != 0) {
                        Flag neighbour = (Flag)byKey.get(ChunkPos.toLong(cx + dx, cz + dz));
                        if (neighbour != null && visited.add(neighbour.chunkKey())) {
                           frontier.add(neighbour);
                        }
                     }
                  }
               }
            }

            built.add(this.makeZone(group, aggregates));
         }
      }

      built.sort(Comparator.comparingDouble(Zone::totalScore).reversed());
      return built;
   }

   private Zone makeZone(List<Flag> group, Map<Long, FlagAggregate> aggregates) {
      Set<Long> members = new HashSet();
      double totalScore = (double)0.0F;
      double maxScore = (double)0.0F;
      double hitWeight = (double)0.0F;
      double hitX = (double)0.0F;
      double hitZ = (double)0.0F;
      double chunkX = (double)0.0F;
      double chunkZ = (double)0.0F;

      for(Flag flag : group) {
         members.add(flag.chunkKey());
         totalScore += flag.score();
         maxScore = Math.max(maxScore, flag.score());
         FlagAggregate agg = (FlagAggregate)aggregates.get(flag.chunkKey());
         if (agg != null && agg.hitWeight > (double)0.0F) {
            hitWeight += agg.hitWeight;
            hitX += agg.hitX;
            hitZ += agg.hitZ;
         }

         chunkX += (double)(ChunkPos.getPackedX(flag.chunkKey()) * 16 + 8) * flag.score();
         chunkZ += (double)(ChunkPos.getPackedZ(flag.chunkKey()) * 16 + 8) * flag.score();
      }

      double cx = hitWeight > (double)0.0F ? hitX / hitWeight : chunkX / totalScore;
      double cz = hitWeight > (double)0.0F ? hitZ / hitWeight : chunkZ / totalScore;
      return new Zone(Set.copyOf(members), cx, cz, totalScore, maxScore);
   }

   private void fireAlerts(MinecraftClient mc) {
   }

   public static enum SignalType {
      AMETHYST((double)6.0F, 16),
      KELP((double)2.0F, 6),
      BAMBOO((double)2.0F, 6),
      BERRIES((double)2.0F, 5),
      VINES((double)2.0F, 6),
      DRIPSTONE((double)2.0F, 5);

      public final double weight;
      public final int cap;

      private SignalType(double weight, int cap) {
         this.weight = weight;
         this.cap = cap;
      }

      private static SignalType[] $values() {
         return new SignalType[]{AMETHYST, KELP, BAMBOO, BERRIES, VINES, DRIPSTONE};
      }

      // $FF: synthetic method
      private static SignalType[] $values$() {
         return new SignalType[]{AMETHYST, KELP, BAMBOO, BERRIES, VINES, DRIPSTONE};
      }
   }

   public static final class ChunkScore {
      public final long chunkKey;
      public final EnumMap<SignalType, Integer> hits = new EnumMap(SignalType.class);
      public final List<BlockPos> amethystCells = new ArrayList();
      public double score;
      double hitWeight;
      double hitX;
      double hitZ;

      ChunkScore(long chunkKey) {
         this.chunkKey = chunkKey;
      }

      void add(SignalType type, BlockPos pos) {
         this.hits.merge(type, 1, Integer::sum);
         this.hitWeight += type.weight;
         this.hitX += ((double)pos.getX() + (double)0.5F) * type.weight;
         this.hitZ += ((double)pos.getZ() + (double)0.5F) * type.weight;
      }

      void computeScore() {
         double total = (double)0.0F;

         for(Map.Entry<SignalType, Integer> entry : this.hits.entrySet()) {
            total += ((SignalType)entry.getKey()).weight * (double)Math.min((Integer)entry.getValue(), ((SignalType)entry.getKey()).cap);
         }

         this.score = total;
      }
   }

   public static record Geode(List<BlockPos> cells, Set<Long> chunks, double score, double centroidX, double centroidZ) {
   }

   public static record Flag(long chunkKey, double score) {
   }

   public static record Zone(Set<Long> members, double centroidX, double centroidZ, double totalScore, double maxScore) {
   }

   private static final class FlagAggregate {
      final long chunkKey;
      double score;
      double hitWeight;
      double hitX;
      double hitZ;

      FlagAggregate(long chunkKey) {
         this.chunkKey = chunkKey;
      }
   }
}
