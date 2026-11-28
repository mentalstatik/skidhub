package com.nexonclient.render;

import com.nexonclient.modules.render.HoleESPModule;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderContext;
import net.minecraft.block.BlockState;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.util.math.BlockPos.Mutable;
import net.minecraft.world.World;
import net.minecraft.world.Heightmap.Type;
import net.minecraft.world.chunk.WorldChunk;
import org.joml.Matrix4f;

public final class HoleEspRenderer {
   private static final Map<Long, List<HoleEspRenderer.Hole>> byChunk = new HashMap<>();
   private static List<HoleEspRenderer.Hole> holes = new ArrayList<>();
   private static final ArrayDeque<Long> queue = new ArrayDeque<>();
   private static int pause;
   private static World lastWorld;
   private static final long BUDGET_NANOS = 2500000L;

   public static void clear() {
      byChunk.clear();
      queue.clear();
      holes = new ArrayList<>();
   }

   public static void scan(MinecraftClient client) {
      HoleESPModule module = HoleESPModule.getActive();
      if (module != null && client.world != null && client.player != null) {
         ClientWorld world = client.world;
         if (world != lastWorld) {
            clear();
            lastWorld = world;
         }

         int radius = client.options.getClampedViewDistance();
         int pcx = client.player.getChunkPos().x;
         int pcz = client.player.getChunkPos().z;
         if (queue.isEmpty() && pause > 0) {
            pause--;
         } else if (queue.isEmpty()) {
            pause = 40;
            List<long[]> order = new ArrayList<>();

            for (int dx = -radius; dx <= radius; dx++) {
               for (int dz = -radius; dz <= radius; dz++) {
                  order.add(new long[]{dx * dx + dz * dz, ChunkPos.toLong(pcx + dx, pcz + dz)});
               }
            }

            order.sort(Comparator.comparingLong(a -> a[0]));

            for (long[] o : order) {
               queue.add(o[1]);
            }

            byChunk.keySet().removeIf(key -> Math.abs(ChunkPos.getPackedX(key) - pcx) > radius + 1 || Math.abs(ChunkPos.getPackedZ(key) - pcz) > radius + 1);
         }

         int minDepth = module.minDepth.getInt();
         long deadline = System.nanoTime() + 2500000L;
         boolean changed = false;

         while (!queue.isEmpty() && System.nanoTime() < deadline) {
            long key = queue.poll();
            int cx = ChunkPos.getPackedX(key);
            int cz = ChunkPos.getPackedZ(key);
            WorldChunk chunk = world.getChunkManager().getWorldChunk(cx, cz, false);
            List<HoleEspRenderer.Hole> found = chunk == null ? null : scanChunk(world, chunk, minDepth);
            List<HoleEspRenderer.Hole> old = found != null && !found.isEmpty() ? byChunk.put(key, found) : byChunk.remove(key);
            if (old != null || found != null && !found.isEmpty()) {
               changed = true;
            }
         }

         if (changed) {
            List<HoleEspRenderer.Hole> all = new ArrayList<>();

            for (List<HoleEspRenderer.Hole> list : byChunk.values()) {
               all.addAll(list);
            }

            holes = all;
         }
      } else {
         if (!byChunk.isEmpty() || !holes.isEmpty()) {
            clear();
         }

         lastWorld = null;
      }
   }

   private static List<HoleEspRenderer.Hole> scanChunk(ClientWorld world, WorldChunk chunk, int minDepth) {
      List<HoleEspRenderer.Hole> found = new ArrayList<>();
      Mutable m = new Mutable();
      int baseX = chunk.getPos().getStartX();
      int baseZ = chunk.getPos().getStartZ();
      int bottom = world.getBottomY() + 1;

      for (int lx = 0; lx < 16; lx++) {
         for (int lz = 0; lz < 16; lz++) {
            int x = baseX + lx;
            int z = baseZ + lz;
            int top = Math.max(Math.max(height(world, x + 1, z), height(world, x - 1, z)), Math.max(height(world, x, z + 1), height(world, x, z - 1)));
            if (top > bottom) {
               int run = 0;
               int runTop = 0;

               for (int y = top; y >= bottom; y--) {
                  boolean shaft = chunk.getBlockState(m.set(x, y, z)).isAir() && walled(world, m, x, y, z);
                  if (shaft) {
                     if (run == 0) {
                        runTop = y;
                     }

                     run++;
                  } else {
                     if (run >= minDepth && isAir(world, m.set(x, runTop + 1, z))) {
                        found.add(new HoleEspRenderer.Hole(x, z, runTop, y + 1));
                     }

                     run = 0;
                  }
               }
            }
         }
      }

      return found;
   }

   private static int height(ClientWorld world, int x, int z) {
      return world.getTopY(Type.WORLD_SURFACE, x, z);
   }

   private static boolean isAir(ClientWorld w, BlockPos pos) {
      return w.getBlockState(pos).isAir();
   }

   private static boolean walled(ClientWorld w, Mutable m, int x, int y, int z) {
      return solid(w, m.set(x + 1, y, z)) && solid(w, m.set(x - 1, y, z)) && solid(w, m.set(x, y, z + 1)) && solid(w, m.set(x, y, z - 1));
   }

   private static boolean solid(ClientWorld w, BlockPos pos) {
      BlockState s = w.getBlockState(pos);
      return !s.isAir() && s.isSolidBlock(w, pos);
   }

   public static void render(WorldRenderContext context) {
      HoleESPModule module = HoleESPModule.getActive();
      if (module != null && !holes.isEmpty()) {
         MinecraftClient client = MinecraftClient.getInstance();
         if (client.world != null && client.player != null) {
            Matrix4f matrix = Esp3D.matrix(context);
            VertexConsumer quads = Esp3D.quads(context);
            VertexConsumer lines = Esp3D.lines(context);
            VertexConsumer glow = Esp3D.glow(context);
            int color = module.color.get() | 0xFF000000;
            double pulse = 0.5 + 0.5 * Math.sin(System.currentTimeMillis() / 300.0);

            for (HoleEspRenderer.Hole h : holes) {
               double x1 = h.x() + 0.02;
               double x2 = h.x() + 0.98;
               double z1 = h.z() + 0.02;
               double z2 = h.z() + 0.98;
               double yb = h.bottom();
               double yt = h.top() + 1;
               if (module.fill.get()) {
                  EspBoxRenderer.fill(quads, matrix, x1, yb, z1, x2, yt, z2, 805306368 | color & 16777215);
               }

               EspBoxRenderer.outline(lines, matrix, x1, yb, z1, x2, yt, z2, color, 1.4F);
               Glow.groundRing(glow, matrix, h.x() + 0.5, yt + 0.02, h.z() + 0.5, 0.55 + 0.06 * pulse, 0.18, -1073741824 | color & 16777215, 32);
               if (module.tracers.get()) {
                  EspBoxRenderer.tracerFromEye(lines, matrix, h.x() + 0.5, yt, h.z() + 0.5, color, 1.2F);
               }
            }
         }
      }
   }

   private record Hole(int x, int z, int top, int bottom) {
   }
}
