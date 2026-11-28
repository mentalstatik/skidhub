package com.nexonclient.render;

import com.nexonclient.NexonClient;
import com.nexonclient.modules.BlockListSetting;
import com.nexonclient.modules.Module;
import com.nexonclient.modules.render.BlockEspModule;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderContext;
import net.minecraft.block.Block;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.world.chunk.ChunkSection;
import net.minecraft.world.chunk.WorldChunk;
import org.joml.Matrix4f;

public final class BlockEspRenderer {
   private static final long BUDGET_NANOS = 1500000L;
   private static final int PAUSE_TICKS = 20;
   private static final int MAX_SHOWN = 3000;
   private static final Map<Long, List<BlockPos>> byChunk = new HashMap<>();
   private static final ArrayDeque<Long> queue = new ArrayDeque<>();
   private static final List<BlockPos> results = new ArrayList<>();
   private static Set<Block> wanted = Set.of();
   private static BlockEspModule module;
   private static ClientWorld lastWorld;
   private static int pause;
   private static boolean dirty;

   private BlockEspRenderer() {
   }

   public static void clear() {
      byChunk.clear();
      queue.clear();
      results.clear();
      dirty = false;
   }

   private static BlockEspModule module() {
      if (module == null && NexonClient.moduleManager != null) {
         for (Module m : NexonClient.moduleManager.getModules()) {
            if (m instanceof BlockEspModule b) {
               module = b;
            }
         }
      }

      return module;
   }

   public static void scan(MinecraftClient client) {
      BlockEspModule m = module();
      if (m != null && m.isEnabled() && client.world != null && client.player != null) {
         ClientWorld world = client.world;
         if (world != lastWorld) {
            clear();
            lastWorld = world;
         }

         int range = 16 + m.rangeExtraChunks.getInt() * 16;
         BlockPos player = client.player.getBlockPos();
         int pcx = player.getX() >> 4;
         int pcz = player.getZ() >> 4;
         int chunks = (range >> 4) + 1;
         if (queue.isEmpty()) {
            if (pause > 0) {
               pause--;
            } else {
               HashSet<Block> set = new HashSet<>();

               for (BlockListSetting.Target t : m.targets.targets()) {
                  if (t.enabled.get()) {
                     set.add(t.block());
                  }
               }

               wanted = set;
               List<long[]> order = new ArrayList<>();

               for (int dx = -chunks; dx <= chunks; dx++) {
                  for (int dz = -chunks; dz <= chunks; dz++) {
                     order.add(new long[]{dx * dx + dz * dz, ChunkPos.toLong(pcx + dx, pcz + dz)});
                  }
               }

               order.sort(Comparator.comparingLong(a -> a[0]));

               for (long[] o : order) {
                  queue.add(o[1]);
               }

               if (byChunk.keySet().removeIf(k -> Math.abs(ChunkPos.getPackedX(k) - pcx) > chunks + 1 || Math.abs(ChunkPos.getPackedZ(k) - pcz) > chunks + 1)) {
                  dirty = true;
               }

               pause = 20;
            }
         }

         long deadline = System.nanoTime() + 1500000L;

         while (!queue.isEmpty() && System.nanoTime() < deadline) {
            long key = queue.poll();
            List<BlockPos> found = scanChunk(world, ChunkPos.getPackedX(key), ChunkPos.getPackedZ(key), player, range);
            List<BlockPos> old = found.isEmpty() ? byChunk.remove(key) : byChunk.put(key, found);
            if (old != null || !found.isEmpty()) {
               dirty = true;
            }
         }

         if (dirty) {
            dirty = false;
            results.clear();

            for (List<BlockPos> l : byChunk.values()) {
               results.addAll(l);
            }

            if (results.size() > 3000) {
               results.sort(Comparator.comparingDouble(p -> p.getSquaredDistance(player)));
               results.subList(3000, results.size()).clear();
            }
         }
      } else {
         if (!byChunk.isEmpty() || !results.isEmpty()) {
            clear();
         }

         lastWorld = null;
      }
   }

   private static List<BlockPos> scanChunk(ClientWorld world, int cx, int cz, BlockPos player, int range) {
      List<BlockPos> out = new ArrayList<>();
      Set<Block> want = wanted;
      if (want.isEmpty()) {
         return out;
      } else {
         WorldChunk chunk = world.getChunkManager().getWorldChunk(cx, cz, false);
         if (chunk == null) {
            return out;
         } else {
            ChunkSection[] sections = chunk.getSectionArray();
            int bottom = world.getBottomSectionCoord();
            int minY = Math.max(world.getBottomY(), player.getY() - range);
            int maxY = Math.min(world.getBottomY() + world.getHeight() - 1, player.getY() + range);

            for (int i = 0; i < sections.length; i++) {
               ChunkSection s = sections[i];
               int sy = bottom + i << 4;
               if (s != null && !s.isEmpty() && sy + 15 >= minY && sy <= maxY && s.hasAny(state -> want.contains(state.getBlock()))) {
                  for (int y = 0; y < 16; y++) {
                     int wy = sy + y;
                     if (wy >= minY && wy <= maxY) {
                        for (int z = 0; z < 16; z++) {
                           for (int x = 0; x < 16; x++) {
                              if (want.contains(s.getBlockState(x, y, z).getBlock())) {
                                 int wx = (cx << 4) + x;
                                 int wz = (cz << 4) + z;
                                 if (Math.abs(wx - player.getX()) <= range && Math.abs(wz - player.getZ()) <= range) {
                                    out.add(new BlockPos(wx, wy, wz));
                                 }
                              }
                           }
                        }
                     }
                  }
               }
            }

            return out;
         }
      }
   }

   public static void render(WorldRenderContext context) {
      BlockEspModule m = module();
      if (m != null && m.isEnabled() && !results.isEmpty()) {
         MinecraftClient client = MinecraftClient.getInstance();
         if (client.world != null) {
            Matrix4f matrix = Esp3D.matrix(context);
            VertexConsumer boxBuffer = Esp3D.quads(context);
            VertexConsumer lineBuffer = Esp3D.lines(context);
            String shape = m.shapeMode.get();
            boolean fill = !shape.equals("Outline");
            boolean outline = !shape.equals("Fill");
            boolean tracer = m.tracer.get();
            float alpha = m.highlightAlpha.getFloat() / 255.0F;

            for (BlockPos pos : results) {
               Block block = client.world.getBlockState(pos).getBlock();
               if (wanted.contains(block)) {
                  int solid = m.colorOf(block);
                  int color = Math.round(255.0F * alpha) << 24 | solid & 16777215;
                  int x = pos.getX();
                  int y = pos.getY();
                  int z = pos.getZ();
                  if (fill) {
                     EspBoxRenderer.fillSolid(boxBuffer, matrix, x, y, z, x + 1, y + 1, z + 1, Math.round(110.0F * alpha) << 24 | solid & 16777215);
                  }

                  if (outline) {
                     EspBoxRenderer.outline(lineBuffer, matrix, x, y, z, x + 1, y + 1, z + 1, color, 1.5F);
                  }

                  if (tracer) {
                     EspBoxRenderer.tracerFromEye(lineBuffer, matrix, x + 0.5, y + 0.5, z + 0.5, color, 1.2F);
                  }
               }
            }
         }
      }
   }
}
