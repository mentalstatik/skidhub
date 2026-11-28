package com.nexonclient.modules.misc;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.LongConsumer;
import net.minecraft.block.Blocks;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.network.packet.s2c.play.LightData;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.util.math.ChunkSectionPos;
import net.minecraft.world.chunk.ChunkSection;
import net.minecraft.world.chunk.WorldChunk;

public final class ServerLightCache {
   public static final int MIN_Y = -64;
   public static final int MAX_Y = 80;
   private static final int MIN_SECTION = -4;
   private static final int MAX_SECTION = 5;
   private static final Map<Long, short[]> light5 = new ConcurrentHashMap<>();
   private static final Set<Long> dirty = ConcurrentHashMap.newKeySet();
   private static ClientWorld world;
   private static int lightPackets;
   private static int chunkPackets;
   private static int blockSections;
   private static int blockEmpty;
   private static int skySections;
   private static final long[] blockLevels = new long[16];

   private ServerLightCache() {
   }

   public static void ingest(int cx, int cz, LightData data, boolean fromLightUpdate) {
      if (SusChunkFinderModuleWrapper.scanning()) {
         ClientWorld w = MinecraftClient.getInstance().world;
         if (w != null && data != null) {
            if (w != world) {
               clear();
               world = w;
            }

            if (fromLightUpdate) {
               lightPackets++;
            } else {
               chunkPackets++;
            }

            int firstSection = w.getBottomSectionCoord() - 1;
            BitSet present = data.getInitedBlock();
            List<byte[]> arrays = data.getBlockNibbles();
            blockSections = blockSections + present.cardinality();
            blockEmpty = blockEmpty + data.getUninitedBlock().cardinality();
            skySections = skySections + data.getInitedSky().cardinality();
            boolean changed = false;
            int i = 0;

            for (int bit = present.nextSetBit(0); bit >= 0; bit = present.nextSetBit(bit + 1)) {
               byte[] nibbles = i < arrays.size() ? arrays.get(i) : null;
               i++;
               int sy = firstSection + bit;
               if (sy >= -4 && sy <= 5 && nibbles != null && nibbles.length == 2048) {
                  for (byte b : nibbles) {
                     blockLevels[b & 15]++;
                     blockLevels[b >> 4 & 15]++;
                  }

                  long key = ChunkSectionPos.asLong(cx, sy, cz);
                  if (fromLightUpdate || !light5.containsKey(key)) {
                     short[] cells = candidates(nibbles, nearAmethyst(w, cx, cz, sy));
                     if (fromLightUpdate || cells.length != 0) {
                        short[] old = light5.put(key, cells);
                        changed |= old == null ? cells.length > 0 : !Arrays.equals(old, cells);
                     }
                  }
               }
            }

            SusChunkFinderModuleWrapper m = SusChunkFinderModuleWrapper.getInstance();
            if (changed && m != null && m.isEnabled()) {
               dirty.add(ChunkPos.toLong(cx, cz));
            }
         }
      }
   }

   private static short[] candidates(byte[] nibbles, boolean holes) {
      short[] out = new short[16];
      int n = 0;

      for (int idx = 0; idx < 4096; idx++) {
         int v = level(nibbles, idx);
         if (v == 5 || holes && v == 0 && brightestNeighbour(nibbles, idx) == 4) {
            if (n == out.length) {
               out = Arrays.copyOf(out, n * 2);
            }

            out[n++] = (short)idx;
         }
      }

      return Arrays.copyOf(out, n);
   }

   private static int level(byte[] nibbles, int idx) {
      int b = nibbles[idx >> 1];
      return (idx & 1) == 0 ? b & 15 : b >> 4 & 15;
   }

   private static int brightestNeighbour(byte[] nibbles, int idx) {
      int x = idx & 15;
      int z = idx >> 4 & 15;
      int y = idx >> 8;
      int max = 0;
      if (x > 0) {
         max = Math.max(max, level(nibbles, idx - 1));
      }

      if (x < 15) {
         max = Math.max(max, level(nibbles, idx + 1));
      }

      if (z > 0) {
         max = Math.max(max, level(nibbles, idx - 16));
      }

      if (z < 15) {
         max = Math.max(max, level(nibbles, idx + 16));
      }

      if (y > 0) {
         max = Math.max(max, level(nibbles, idx - 256));
      }

      if (y < 15) {
         max = Math.max(max, level(nibbles, idx + 256));
      }

      return max;
   }

   private static boolean nearAmethyst(ClientWorld w, int cx, int cz, int sy) {
      WorldChunk chunk = w.getChunkManager().getWorldChunk(cx, cz, false);
      if (chunk == null) {
         return false;
      } else {
         ChunkSection[] sections = chunk.getSectionArray();

         for (int i = sy - 1 - w.getBottomSectionCoord(); i <= sy + 1 - w.getBottomSectionCoord(); i++) {
            if (i >= 0
               && i < sections.length
               && sections[i] != null
               && !sections[i].isEmpty()
               && sections[i].hasAny(s -> s.isOf(Blocks.AMETHYST_BLOCK) || s.isOf(Blocks.BUDDING_AMETHYST))) {
               return true;
            }
         }

         return false;
      }
   }

   public static List<BlockPos> light5Positions(int cx, int cz) {
      List<BlockPos> out = null;

      for (int sy = -4; sy <= 5; sy++) {
         short[] cells = light5.get(ChunkSectionPos.asLong(cx, sy, cz));
         if (cells != null) {
            for (short c : cells) {
               int y = (sy << 4) + (c >> 8);
               if (y >= -64 && y <= 80) {
                  if (out == null) {
                     out = new ArrayList<>();
                  }

                  out.add(new BlockPos((cx << 4) + (c & 15), y, (cz << 4) + (c >> 4 & 15)));
               }
            }
         }
      }

      return out == null ? List.of() : out;
   }

   public static void drainDirty(LongConsumer sink) {
      Iterator<Long> it = dirty.iterator();

      while (it.hasNext()) {
         long key = it.next();
         it.remove();
         sink.accept(key);
      }
   }

   public static void prune(ChunkPos center, int range) {
      light5.keySet().removeIf(k -> Math.max(Math.abs(ChunkSectionPos.unpackX(k) - center.x), Math.abs(ChunkSectionPos.unpackZ(k) - center.z)) > range);
   }

   public static String stats() {
      int cells = 0;

      for (short[] c : light5.values()) {
         cells += c.length;
      }

      return "light updates "
         + lightPackets
         + ", chunk packets "
         + chunkPackets
         + ", block light sections "
         + blockSections
         + " (empty "
         + blockEmpty
         + "), sky light sections "
         + skySections
         + ", block light levels 0-15 "
         + Arrays.toString(blockLevels)
         + ", light-5 sections "
         + light5.size()
         + ", light-5 cells "
         + cells;
   }

   public static void clear() {
      light5.clear();
      dirty.clear();
      world = null;
      lightPackets = 0;
      chunkPackets = 0;
      blockSections = 0;
      blockEmpty = 0;
      skySections = 0;
      Arrays.fill(blockLevels, 0L);
   }
}
