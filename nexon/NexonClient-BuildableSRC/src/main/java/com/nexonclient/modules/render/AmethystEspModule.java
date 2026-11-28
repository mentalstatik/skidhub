package com.nexonclient.modules.render;

import com.nexonclient.modules.BooleanSetting;
import com.nexonclient.modules.ColorSetting;
import com.nexonclient.modules.Module;
import com.nexonclient.render.Esp3D;
import com.nexonclient.render.EspBoxRenderer;
import com.nexonclient.render.Glow;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderContext;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderEvents;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.world.World;
import net.minecraft.world.chunk.ChunkSection;
import net.minecraft.world.chunk.WorldChunk;
import org.joml.Matrix4f;

public class AmethystEspModule extends Module {
   public final BooleanSetting budding = this.addSetting(new BooleanSetting("Budding amethyst", true));
   public final BooleanSetting clusters = this.addSetting(new BooleanSetting("Amethyst clusters", true));
   public final BooleanSetting geodeMarker = this.addSetting(new BooleanSetting("Geode marker", true));
   public final BooleanSetting tracers = this.addSetting(new BooleanSetting("Tracers", false));
   public final ColorSetting color = this.addSetting(new ColorSetting("Color", -5214977));
   private static AmethystEspModule instance;
   private static final Map<Long, List<BlockPos>> byChunk = new HashMap<>();
   private static final ArrayDeque<Long> queue = new ArrayDeque<>();
   private static List<BlockPos> found = new ArrayList<>();
   private static List<AmethystEspModule.Geode> geodes = new ArrayList<>();
   private static World lastWorld;
   private static final long BUDGET_NANOS = 2000000L;

   public AmethystEspModule() {
      super("Amethyst ESP", "RENDER", "Highlights amethyst geodes (budding amethyst and clusters).");
      instance = this;
   }

   public static void init() {
      ClientTickEvents.END_CLIENT_TICK.register(AmethystEspModule::scan);
      WorldRenderEvents.AFTER_ENTITIES.register(AmethystEspModule::render);
   }

   @Override
   protected void onDisable() {
      byChunk.clear();
      queue.clear();
      found = new ArrayList<>();
      geodes = new ArrayList<>();
   }

   private boolean wanted(Block b) {
      return this.budding.get() && b == Blocks.BUDDING_AMETHYST || this.clusters.get() && b == Blocks.AMETHYST_CLUSTER;
   }

   private static void scan(MinecraftClient client) {
      AmethystEspModule m = instance;
      if (m != null && m.isEnabled() && client.world != null && client.player != null) {
         if (client.world != lastWorld) {
            m.onDisable();
            lastWorld = client.world;
         }

         int radius = client.options.getClampedViewDistance();
         ChunkPos pc = client.player.getChunkPos();
         if (queue.isEmpty()) {
            for (int r = 0; r <= radius; r++) {
               for (int dx = -r; dx <= r; dx++) {
                  for (int dz = -r; dz <= r; dz++) {
                     if (Math.max(Math.abs(dx), Math.abs(dz)) == r) {
                        queue.add(ChunkPos.toLong(pc.x + dx, pc.z + dz));
                     }
                  }
               }
            }

            byChunk.keySet().removeIf(k -> Math.abs(ChunkPos.getPackedX(k) - pc.x) > radius + 1 || Math.abs(ChunkPos.getPackedZ(k) - pc.z) > radius + 1);
         }

         long deadline = System.nanoTime() + 2000000L;
         boolean changed = false;

         while (!queue.isEmpty() && System.nanoTime() < deadline) {
            long key = queue.poll();
            WorldChunk chunk = client.world.getChunkManager().getWorldChunk(ChunkPos.getPackedX(key), ChunkPos.getPackedZ(key));
            List<BlockPos> list = chunk == null ? List.of() : m.scanChunk(client.world, chunk);
            List<BlockPos> old = list.isEmpty() ? byChunk.remove(key) : byChunk.put(key, list);
            if (old != null || !list.isEmpty()) {
               changed = true;
            }
         }

         if (changed) {
            rebuild();
         }
      }
   }

   private List<BlockPos> scanChunk(World world, WorldChunk chunk) {
      List<BlockPos> list = new ArrayList<>();
      ChunkSection[] sections = chunk.getSectionArray();
      int baseX = chunk.getPos().getStartX();
      int baseZ = chunk.getPos().getStartZ();

      for (int i = 0; i < sections.length; i++) {
         ChunkSection section = sections[i];
         if (section != null && !section.isEmpty() && section.hasAny(stx -> this.wanted(stx.getBlock()))) {
            int baseY = world.sectionIndexToCoord(i) << 4;

            for (int y = 0; y < 16; y++) {
               for (int z = 0; z < 16; z++) {
                  for (int x = 0; x < 16; x++) {
                     BlockState st = section.getBlockState(x, y, z);
                     if (this.wanted(st.getBlock())) {
                        list.add(new BlockPos(baseX + x, baseY + y, baseZ + z));
                     }
                  }
               }
            }
         }
      }

      return list;
   }

   private static void rebuild() {
      List<BlockPos> all = new ArrayList<>();

      for (List<BlockPos> l : byChunk.values()) {
         all.addAll(l);
      }

      found = all;
      List<double[]> groups = new ArrayList<>();

      for (BlockPos p : all) {
         double[] hit = null;

         for (double[] g : groups) {
            double gx = g[0] / g[3];
            double gy = g[1] / g[3];
            double gz = g[2] / g[3];
            if (Math.abs(gx - p.getX()) < 12.0 && Math.abs(gy - p.getY()) < 12.0 && Math.abs(gz - p.getZ()) < 12.0) {
               hit = g;
               break;
            }
         }

         if (hit == null) {
            groups.add(new double[]{p.getX() + 0.5, p.getY() + 0.5, p.getZ() + 0.5, 1.0});
         } else {
            hit[0] += p.getX() + 0.5;
            hit[1] += p.getY() + 0.5;
            hit[2] += p.getZ() + 0.5;
            hit[3]++;
         }
      }

      List<AmethystEspModule.Geode> out = new ArrayList<>();

      for (double[] gx : groups) {
         out.add(new AmethystEspModule.Geode(gx[0] / gx[3], gx[1] / gx[3], gx[2] / gx[3], (int)gx[3]));
      }

      geodes = out;
   }

   private static void render(WorldRenderContext context) {
      AmethystEspModule m = instance;
      if (m != null && m.isEnabled() && !found.isEmpty()) {
         MinecraftClient client = MinecraftClient.getInstance();
         if (client.world != null) {
            Matrix4f matrix = Esp3D.matrix(context);
            VertexConsumer quads = Esp3D.quads(context);
            VertexConsumer lines = Esp3D.lines(context);
            VertexConsumer glow = Esp3D.glow(context);
            int c = m.color.get() | 0xFF000000;
            int drawn = 0;

            for (BlockPos p : found) {
               if (++drawn > 4000) {
                  break;
               }

               BlockState st = client.world.getBlockState(p);
               boolean bud = st.isOf(Blocks.BUDDING_AMETHYST);
               if (bud || st.isOf(Blocks.AMETHYST_CLUSTER)) {
                  double in = bud ? 0.0 : 0.2;
                  double x1 = p.getX() + in;
                  double y1 = p.getY() + in;
                  double z1 = p.getZ() + in;
                  double x2 = p.getX() + 1 - in;
                  double y2 = p.getY() + 1 - in;
                  double z2 = p.getZ() + 1 - in;
                  if (bud) {
                     EspBoxRenderer.fillSolid(quads, matrix, x1, y1, z1, x2, y2, z2, 1342177280 | c & 16777215);
                  }

                  EspBoxRenderer.outline(lines, matrix, x1, y1, z1, x2, y2, z2, bud ? c : -1073741824 | c & 16777215, bud ? 1.5F : 1.1F);
               }
            }

            double t = System.currentTimeMillis() % 100000L / 1000.0;

            for (AmethystEspModule.Geode g : geodes) {
               if (m.geodeMarker.get()) {
                  double pulse = 0.5 + 0.5 * Math.sin(t * 2.2 + g.x() * 0.1);
                  Glow.groundRing(glow, matrix, g.x(), g.y() + 0.5, g.z(), 1.6 + 0.2 * pulse, 0.25, -1342177280 | c & 16777215, 40);
               }

               if (m.tracers.get()) {
                  EspBoxRenderer.tracerFromEye(lines, matrix, g.x(), g.y(), g.z(), c, 1.2F);
               }
            }
         }
      }
   }

   private record Geode(double x, double y, double z, int count) {
   }
}
