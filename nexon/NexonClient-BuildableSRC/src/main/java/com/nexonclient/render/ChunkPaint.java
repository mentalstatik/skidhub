package com.nexonclient.render;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.world.Heightmap.Type;
import org.joml.Matrix4f;

public final class ChunkPaint {
   private static final Map<Long, int[]> HEIGHTS = new HashMap<>();
   private static final Map<Long, Long> HEIGHTS_AT = new HashMap<>();

   private ChunkPaint() {
   }

   public static int[] heights(ClientWorld world, long key) {
      long now = System.currentTimeMillis();
      int[] h = HEIGHTS.get(key);
      Long at = HEIGHTS_AT.get(key);
      if (h != null && at != null && now - at < 8000L) {
         return h;
      } else {
         int cx = ChunkPos.getPackedX(key);
         int cz = ChunkPos.getPackedZ(key);
         if (world.getChunkManager().getWorldChunk(cx, cz, false) == null) {
            return h;
         } else {
            h = new int[256];

            for (int z = 0; z < 16; z++) {
               for (int x = 0; x < 16; x++) {
                  h[z << 4 | x] = world.getTopY(Type.MOTION_BLOCKING, (cx << 4) + x, (cz << 4) + z);
               }
            }

            if (HEIGHTS.size() > 4096) {
               HEIGHTS.clear();
               HEIGHTS_AT.clear();
            }

            HEIGHTS.put(key, h);
            HEIGHTS_AT.put(key, now);
            return h;
         }
      }
   }

   public static void fill(VertexConsumer buf, Matrix4f m, ClientWorld world, long key, int color) {
      int[] h = heights(world, key);
      if (h != null) {
         int bx = ChunkPos.getPackedX(key) << 4;
         int bz = ChunkPos.getPackedZ(key) << 4;

         for (int z = 0; z < 16; z++) {
            for (int x = 0; x < 16; x++) {
               float y = h[z << 4 | x] + 0.02F;
               float x0 = bx + x;
               float z0 = bz + z;
               buf.vertex(m, x0, y, z0).color(color);
               buf.vertex(m, x0 + 1.0F, y, z0).color(color);
               buf.vertex(m, x0 + 1.0F, y, z0 + 1.0F).color(color);
               buf.vertex(m, x0, y, z0 + 1.0F).color(color);
            }
         }
      }
   }

   public static void edges(VertexConsumer lines, Matrix4f m, ClientWorld world, Set<Long> keys, long key, int color, float width) {
      int[] h = heights(world, key);
      if (h != null) {
         int cx = ChunkPos.getPackedX(key);
         int cz = ChunkPos.getPackedZ(key);
         int bx = cx << 4;
         int bz = cz << 4;
         if (!keys.contains(ChunkPos.toLong(cx, cz - 1))) {
            for (int x = 0; x < 16; x++) {
               seg(lines, m, bx + x, h[x] + 0.03F, bz, bx + x + 1, h[x] + 0.03F, bz, color, width);
            }
         }

         if (!keys.contains(ChunkPos.toLong(cx, cz + 1))) {
            for (int x = 0; x < 16; x++) {
               seg(lines, m, bx + x, h[240 | x] + 0.03F, bz + 16, bx + x + 1, h[240 | x] + 0.03F, bz + 16, color, width);
            }
         }

         if (!keys.contains(ChunkPos.toLong(cx - 1, cz))) {
            for (int z = 0; z < 16; z++) {
               seg(lines, m, bx, h[z << 4] + 0.03F, bz + z, bx, h[z << 4] + 0.03F, bz + z + 1, color, width);
            }
         }

         if (!keys.contains(ChunkPos.toLong(cx + 1, cz))) {
            for (int z = 0; z < 16; z++) {
               seg(lines, m, bx + 16, h[z << 4 | 15] + 0.03F, bz + z, bx + 16, h[z << 4 | 15] + 0.03F, bz + z + 1, color, width);
            }
         }
      }
   }

   public static List<Set<Long>> groups(Set<Long> keys, int gap) {
      List<Set<Long>> out = new ArrayList<>();
      Set<Long> seen = new HashSet<>();
      int reach = gap + 1;

      for (long start : keys) {
         if (seen.add(start)) {
            Set<Long> group = new HashSet<>();
            ArrayDeque<Long> q = new ArrayDeque<>();
            q.add(start);

            while (!q.isEmpty()) {
               long k = q.poll();
               group.add(k);
               int cx = ChunkPos.getPackedX(k);
               int cz = ChunkPos.getPackedZ(k);

               for (int dx = -reach; dx <= reach; dx++) {
                  for (int dz = -reach; dz <= reach; dz++) {
                     if (gap != 0 || Math.abs(dx) + Math.abs(dz) == 1) {
                        long nb = ChunkPos.toLong(cx + dx, cz + dz);
                        if (keys.contains(nb) && seen.add(nb)) {
                           q.add(nb);
                        }
                     }
                  }
               }
            }

            out.add(group);
         }
      }

      return out;
   }

   public static double level(ClientWorld world, Collection<Long> keys) {
      int top = Integer.MIN_VALUE;

      for (long k : keys) {
         int[] h = heights(world, k);
         if (h != null) {
            for (int v : h) {
               top = Math.max(top, v);
            }
         }
      }

      return top == Integer.MIN_VALUE ? Double.NaN : top + 1.5;
   }

   public static void flatRect(VertexConsumer buf, Matrix4f m, double x1, double z1, double x2, double z2, double y, int color) {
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

   public static void flatOutline(VertexConsumer lines, Matrix4f m, double x1, double z1, double x2, double z2, double y, int color, float width) {
      float ax = (float)x1;
      float az = (float)z1;
      float bx = (float)x2;
      float bz = (float)z2;
      float yy = (float)y;
      seg(lines, m, ax, yy, az, bx, yy, az, color, width);
      seg(lines, m, bx, yy, az, bx, yy, bz, color, width);
      seg(lines, m, bx, yy, bz, ax, yy, bz, color, width);
      seg(lines, m, ax, yy, bz, ax, yy, az, color, width);
   }

   public static void flatChunks(VertexConsumer quads, VertexConsumer lines, Matrix4f m, Set<Long> keys, double y, int fill, int edge, float width) {
      float yy = (float)y;

      for (long k : keys) {
         int cx = ChunkPos.getPackedX(k);
         int cz = ChunkPos.getPackedZ(k);
         float x1 = cx << 4;
         float z1 = cz << 4;
         float x2 = x1 + 16.0F;
         float z2 = z1 + 16.0F;
         flatRect(quads, m, x1, z1, x2, z2, y, fill);
         if (edge != 0) {
            if (!keys.contains(ChunkPos.toLong(cx, cz - 1))) {
               seg(lines, m, x1, yy, z1, x2, yy, z1, edge, width);
            }

            if (!keys.contains(ChunkPos.toLong(cx, cz + 1))) {
               seg(lines, m, x1, yy, z2, x2, yy, z2, edge, width);
            }

            if (!keys.contains(ChunkPos.toLong(cx - 1, cz))) {
               seg(lines, m, x1, yy, z1, x1, yy, z2, edge, width);
            }

            if (!keys.contains(ChunkPos.toLong(cx + 1, cz))) {
               seg(lines, m, x2, yy, z1, x2, yy, z2, edge, width);
            }
         }
      }
   }

   public static List<ChunkPaint.Area> compact(Set<Long> keys, int size) {
      List<ChunkPaint.Area> out = new ArrayList<>();
      if (keys.isEmpty()) {
         return out;
      } else {
         size = Math.max(1, size);
         int minX = Integer.MAX_VALUE;
         int minZ = Integer.MAX_VALUE;
         int maxX = Integer.MIN_VALUE;
         int maxZ = Integer.MIN_VALUE;

         for (long k : keys) {
            minX = Math.min(minX, ChunkPos.getPackedX(k));
            maxX = Math.max(maxX, ChunkPos.getPackedX(k));
            minZ = Math.min(minZ, ChunkPos.getPackedZ(k));
            maxZ = Math.max(maxZ, ChunkPos.getPackedZ(k));
         }

         int w = maxX - minX + 1;
         int h = maxZ - minZ + 1;
         if (w <= 256 && h <= 256) {
            boolean[] grid = new boolean[w * h];
            int left = 0;

            for (long k : keys) {
               grid[(ChunkPos.getPackedZ(k) - minZ) * w + ChunkPos.getPackedX(k) - minX] = true;
               left++;
            }

            int[] sum = new int[(w + 1) * (h + 1)];

            while (left > 0 && out.size() < 64) {
               double mx = 0.0;
               double mz = 0.0;

               for (int z = 0; z < h; z++) {
                  int row = 0;

                  for (int x = 0; x < w; x++) {
                     if (grid[z * w + x]) {
                        row++;
                        mx += x;
                        mz += z;
                     }

                     sum[(z + 1) * (w + 1) + x + 1] = sum[z * (w + 1) + x + 1] + row;
                  }
               }

               mx /= left;
               mz /= left;
               int bestN = 0;
               int bestBox = Integer.MAX_VALUE;
               int bx1 = 0;
               int bz1 = 0;
               int bx2 = 0;
               int bz2 = 0;
               double bestD = Double.MAX_VALUE;

               for (int wz = 1 - size; wz < h; wz++) {
                  for (int wx = 1 - size; wx < w; wx++) {
                     int ax = Math.max(0, wx);
                     int az = Math.max(0, wz);
                     int cx = Math.min(w, wx + size);
                     int cz = Math.min(h, wz + size);
                     int n = sum[cz * (w + 1) + cx] - sum[az * (w + 1) + cx] - sum[cz * (w + 1) + ax] + sum[az * (w + 1) + ax];
                     if (n != 0 && n >= bestN) {
                        int x1 = Integer.MAX_VALUE;
                        int z1 = Integer.MAX_VALUE;
                        int x2 = -1;
                        int z2 = -1;

                        for (int z = az; z < cz; z++) {
                           for (int x = ax; x < cx; x++) {
                              if (grid[z * w + x]) {
                                 x1 = Math.min(x1, x);
                                 x2 = Math.max(x2, x);
                                 z1 = Math.min(z1, z);
                                 z2 = Math.max(z2, z);
                              }
                           }
                        }

                        int box = (x2 - x1 + 1) * (z2 - z1 + 1);
                        double d = Math.hypot((x1 + x2) / 2.0 - mx, (z1 + z2) / 2.0 - mz);
                        if (n > bestN || box < bestBox || box == bestBox && d < bestD) {
                           bestN = n;
                           bestBox = box;
                           bestD = d;
                           bx1 = x1;
                           bz1 = z1;
                           bx2 = x2;
                           bz2 = z2;
                        }
                     }
                  }
               }

               if (bestN == 0) {
                  break;
               }

               Set<Long> in = new HashSet<>();

               for (int z = bz1; z <= bz2; z++) {
                  for (int xx = bx1; xx <= bx2; xx++) {
                     if (grid[z * w + xx]) {
                        grid[z * w + xx] = false;
                        in.add(ChunkPos.toLong(xx + minX, z + minZ));
                        left--;
                     }
                  }
               }

               out.add(new ChunkPaint.Area(bx1 + minX, bz1 + minZ, bx2 + minX, bz2 + minZ, in));
            }

            return out;
         } else {
            return out;
         }
      }
   }

   private static void seg(VertexConsumer lines, Matrix4f m, float x1, float y1, float z1, float x2, float y2, float z2, int color, float width) {
      lines.vertex(m, x1, y1, z1).color(color).lineWidth(width);
      lines.vertex(m, x2, y2, z2).color(color).lineWidth(width);
   }

   public record Area(int x1, int z1, int x2, int z2, Set<Long> chunks) {
      public boolean contains(long k) {
         int x = ChunkPos.getPackedX(k);
         int z = ChunkPos.getPackedZ(k);
         return x >= this.x1 && x <= this.x2 && z >= this.z1 && z <= this.z2;
      }
   }
}
