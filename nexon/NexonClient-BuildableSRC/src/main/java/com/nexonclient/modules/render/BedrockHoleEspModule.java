package com.nexonclient.modules.render;

import com.nexonclient.modules.BooleanSetting;
import com.nexonclient.modules.ColorSetting;
import com.nexonclient.modules.Module;
import com.nexonclient.render.Esp3D;
import com.nexonclient.render.EspBoxRenderer;
import com.nexonclient.util.Colors;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderContext;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderEvents;
import net.minecraft.block.Blocks;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.util.math.BlockPos.Mutable;
import net.minecraft.world.World;
import net.minecraft.world.chunk.WorldChunk;
import org.joml.Matrix4f;

public class BedrockHoleEspModule extends Module {
   public final ColorSetting color = this.addSetting(new ColorSetting("Hole color", -13246342));
   public final BooleanSetting fitPlayer = this.addSetting(new BooleanSetting("Only ones you fit in", false));
   public final BooleanSetting mined = this.addSetting(new BooleanSetting("Mined spots in bedrock", true));
   public final ColorSetting minedColor = this.addSetting(new ColorSetting("Mined color", -15811));
   public final BooleanSetting fill = this.addSetting(new BooleanSetting("Fill", true));
   public final BooleanSetting tracers = this.addSetting(new BooleanSetting("Tracers", false));
   private final Map<Long, List<BedrockHoleEspModule.Spot>> byChunk = new HashMap<>();
   private List<BedrockHoleEspModule.Spot> spots = List.of();
   private final ArrayDeque<Long> queue = new ArrayDeque<>();
   private int pause;
   private World lastWorld;

   public BedrockHoleEspModule() {
      super("Bedrock Hole ESP", "RENDER", "Shows empty holes in the bedrock that nobody has put anything in.");
      this.minedColor.visibleWhen(this.mined::get);
      ClientTickEvents.END_CLIENT_TICK.register(this::scan);
      WorldRenderEvents.AFTER_ENTITIES.register(this::render);
   }

   @Override
   protected void onDisable() {
      this.byChunk.clear();
      this.queue.clear();
      this.spots = List.of();
   }

   private void scan(MinecraftClient client) {
      if (this.isEnabled() && client.world != null && client.player != null) {
         ClientWorld world = client.world;
         if (world != this.lastWorld) {
            this.onDisable();
            this.lastWorld = world;
         }

         int radius = client.options.getClampedViewDistance();
         int pcx = client.player.getChunkPos().x;
         int pcz = client.player.getChunkPos().z;
         if (this.queue.isEmpty() && this.pause > 0) {
            this.pause--;
         } else if (this.queue.isEmpty()) {
            this.pause = 40;
            List<long[]> order = new ArrayList<>();

            for (int dx = -radius; dx <= radius; dx++) {
               for (int dz = -radius; dz <= radius; dz++) {
                  order.add(new long[]{dx * dx + dz * dz, ChunkPos.toLong(pcx + dx, pcz + dz)});
               }
            }

            order.sort(Comparator.comparingLong(a -> a[0]));

            for (long[] o : order) {
               this.queue.add(o[1]);
            }

            this.byChunk
               .keySet()
               .removeIf(key -> Math.abs(ChunkPos.getPackedX(key) - pcx) > radius + 1 || Math.abs(ChunkPos.getPackedZ(key) - pcz) > radius + 1);
         }

         long deadline = System.nanoTime() + 1500000L;
         boolean changed = false;

         while (!this.queue.isEmpty() && System.nanoTime() < deadline) {
            long key = this.queue.poll();
            WorldChunk chunk = world.getChunkManager().getWorldChunk(ChunkPos.getPackedX(key), ChunkPos.getPackedZ(key), false);
            List<BedrockHoleEspModule.Spot> found = chunk == null ? null : this.scanChunk(world, chunk);
            List<BedrockHoleEspModule.Spot> old = found != null && !found.isEmpty() ? this.byChunk.put(key, found) : this.byChunk.remove(key);
            if (old != null || found != null && !found.isEmpty()) {
               changed = true;
            }
         }

         if (changed) {
            List<BedrockHoleEspModule.Spot> all = new ArrayList<>();

            for (List<BedrockHoleEspModule.Spot> list : this.byChunk.values()) {
               all.addAll(list);
            }

            this.spots = all;
         }
      }
   }

   private List<BedrockHoleEspModule.Spot> scanChunk(ClientWorld world, WorldChunk chunk) {
      List<BedrockHoleEspModule.Spot> found = new ArrayList<>();
      Mutable m = new Mutable();
      int baseX = chunk.getPos().getStartX();
      int baseZ = chunk.getPos().getStartZ();
      int bottom = world.getBottomY();
      boolean overworld = world.getRegistryKey() == World.OVERWORLD;
      List<int[]> bands = new ArrayList<>();
      bands.add(new int[]{bottom + 1, bottom + 6});
      if (world.getRegistryKey() == World.NETHER) {
         bands.add(new int[]{120, 127});
      }

      for (int[] band : bands) {
         for (int y = band[0]; y <= band[1]; y++) {
            for (int lx = 0; lx < 16; lx++) {
               for (int lz = 0; lz < 16; lz++) {
                  int x = baseX + lx;
                  int z = baseZ + lz;
                  if (chunk.getBlockState(m.set(x, y, z)).isAir()) {
                     boolean hole = bedrock(chunk, world, m, x, y - 1, z)
                        && bedrock(chunk, world, m, x + 1, y, z)
                        && bedrock(chunk, world, m, x - 1, y, z)
                        && bedrock(chunk, world, m, x, y, z + 1)
                        && bedrock(chunk, world, m, x, y, z - 1);
                     if (hole && this.fitPlayer.get() && !world.getBlockState(m.set(x, y + 1, z)).isAir()) {
                        hole = false;
                     }

                     boolean dug = !hole && overworld && this.mined.get() && band[0] == bottom + 1 && y <= bottom + 3 && bedrock(chunk, world, m, x, y - 1, z);
                     if (hole || dug) {
                        found.add(new BedrockHoleEspModule.Spot(x, y, z, hole));
                     }
                  }
               }
            }
         }
      }

      return found;
   }

   private static boolean bedrock(WorldChunk chunk, ClientWorld world, Mutable m, int x, int y, int z) {
      m.set(x, y, z);
      boolean inside = x >> 4 == chunk.getPos().x && z >> 4 == chunk.getPos().z;
      return (inside ? chunk.getBlockState(m) : world.getBlockState(m)).getBlock() == Blocks.BEDROCK;
   }

   private void render(WorldRenderContext context) {
      if (this.isEnabled() && !this.spots.isEmpty()) {
         Matrix4f m = Esp3D.matrix(context);
         VertexConsumer quads = Esp3D.quads(context);
         VertexConsumer lines = Esp3D.lines(context);
         int hole = this.color.get() | 0xFF000000;
         int dug = this.minedColor.get() | 0xFF000000;
         int drawn = 0;

         for (BedrockHoleEspModule.Spot s : this.spots) {
            if (++drawn > 4000) {
               break;
            }

            int c = s.hole() ? hole : dug;
            double x = s.x();
            double y = s.y();
            double z = s.z();
            double h = s.hole() ? 1.0 : 0.98;
            if (this.fill.get()) {
               EspBoxRenderer.fill(quads, m, x + 0.04, y + 0.02, z + 0.04, x + 0.96, y + h, z + 0.96, Colors.withAlpha(c, s.hole() ? 0.28F : 0.18F));
            }

            EspBoxRenderer.outline(lines, m, x + 0.04, y + 0.02, z + 0.04, x + 0.96, y + h, z + 0.96, Colors.withAlpha(c, 0.9F), s.hole() ? 1.8F : 1.2F);
            if (this.tracers.get() && s.hole()) {
               EspBoxRenderer.tracerFromEye(lines, m, x + 0.5, y + 0.5, z + 0.5, Colors.withAlpha(c, 0.7F), 1.2F);
            }
         }
      }
   }

   private record Spot(int x, int y, int z, boolean hole) {
   }
}
