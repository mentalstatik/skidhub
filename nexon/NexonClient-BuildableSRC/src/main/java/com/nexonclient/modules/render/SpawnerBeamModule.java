package com.nexonclient.modules.render;

import com.nexonclient.modules.BooleanSetting;
import com.nexonclient.modules.ModeSetting;
import com.nexonclient.modules.Module;
import com.nexonclient.modules.SliderSetting;
import com.nexonclient.render.Esp3D;
import com.nexonclient.render.Glow;
import com.nexonclient.render.NexonPaint;
import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderContext;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderEvents;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.block.entity.MobSpawnerBlockEntity;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.chunk.WorldChunk;
import org.joml.Matrix4f;

public class SpawnerBeamModule extends Module {
   public final NexonPaint paint;
   public final BooleanSetting mobColors = this.addSetting(new BooleanSetting("Color by mob", false));
   public final SliderSetting range;
   public final SliderSetting width;
   public final BooleanSetting throughWalls;
   public final ModeSetting baseMark;
   private static SpawnerBeamModule instance;
   private static final Map<BlockPos, Integer> BEAMS = new HashMap<>();
   private int tickCounter;

   public SpawnerBeamModule() {
      super("Spawner Beam", "RENDER", "A beacon-style beam from every loaded spawner up to the sky.");
      this.paint = new NexonPaint(this, -10300533, -10696449);
      this.paint.mode.visibleWhen(() -> !this.mobColors.get());
      this.range = this.addSetting(new SliderSetting("Range", 16.0F, 512.0F, 256.0F, 16.0F, " blocks"));
      this.width = this.addSetting(new SliderSetting("Width", 0.3F, 3.0F, 1.0F, 0.05F, "x"));
      this.throughWalls = this.addSetting(new BooleanSetting("Through walls", true));
      this.baseMark = this.addSetting(new ModeSetting("Base mark", new String[]{"Hexagon", "Ring", "Off"}, "Hexagon"));
      instance = this;
   }

   public static void init() {
      WorldRenderEvents.AFTER_ENTITIES.register(SpawnerBeamModule::render);
   }

   @Override
   protected void onDisable() {
      BEAMS.clear();
   }

   @Override
   public void onTick() {
      MinecraftClient mc = MinecraftClient.getInstance();
      if (mc.world != null && mc.player != null) {
         if (++this.tickCounter % 10 == 0) {
            Map<BlockPos, Integer> found = new HashMap<>();
            int chunks = Math.min(mc.options.getClampedViewDistance(), (int)Math.ceil(this.range.getFloat() / 16.0F));
            int pcx = mc.player.getBlockX() >> 4;
            int pcz = mc.player.getBlockZ() >> 4;
            double rangeSq = this.range.getFloat() * this.range.getFloat();

            for (int cx = pcx - chunks; cx <= pcx + chunks; cx++) {
               for (int cz = pcz - chunks; cz <= pcz + chunks; cz++) {
                  WorldChunk chunk = mc.world.getChunkManager().getWorldChunk(cx, cz, false);
                  if (chunk != null) {
                     for (BlockEntity be : chunk.getBlockEntities().values()) {
                        if (be instanceof MobSpawnerBlockEntity spawner) {
                           BlockPos pos = be.getPos();
                           double dx = pos.getX() + 0.5 - mc.player.getX();
                           double dz = pos.getZ() + 0.5 - mc.player.getZ();
                           if (!(dx * dx + dz * dz > rangeSq)) {
                              found.put(pos.toImmutable(), this.mobColors.get() ? mobColor(spawner, pos) : -1);
                           }
                        }
                     }
                  }
               }
            }

            BEAMS.clear();
            BEAMS.putAll(found);
         }
      } else {
         BEAMS.clear();
      }
   }

   private static int mobColor(MobSpawnerBlockEntity spawner, BlockPos pos) {
      try {
         Entity e = spawner.getLogic().getRenderedEntity(MinecraftClient.getInstance().world, pos);
         if (e == null) {
            return -6643546;
         } else {
            return switch (e.getType().getSpawnGroup()) {
               case MONSTER -> -38037;
               case CREATURE -> -8592501;
               case WATER_CREATURE, WATER_AMBIENT, UNDERGROUND_WATER_CREATURE, AXOLOTLS -> -10696449;
               default -> -3563265;
            };
         }
      } catch (Throwable var3) {
         return -6643546;
      }
   }

   private static void render(WorldRenderContext context) {
      SpawnerBeamModule m = instance;
      if (m != null && m.isEnabled() && !BEAMS.isEmpty()) {
         MinecraftClient mc = MinecraftClient.getInstance();
         if (mc.world == null) {
            BEAMS.clear();
         } else {
            long now = System.currentTimeMillis();
            Matrix4f mat = Esp3D.matrix(context);
            VertexConsumer body = m.throughWalls.get() ? Esp3D.quads(context) : Esp3D.soft(context);
            VertexConsumer glow = Esp3D.glow(context);
            Vec3d cam = mc.gameRenderer.getCamera().getCameraPos();
            float top = mc.world.getBottomY() + mc.world.getHeight() + 64;
            double w = m.width.getFloat();

            for (Entry<BlockPos, Integer> e : BEAMS.entrySet()) {
               BlockPos p = e.getKey();
               double seed = p.getX() * 0.37 + p.getZ() * 0.21;
               boolean painted = e.getValue() == -1;
               int c = (painted ? m.paint.at(seed) : e.getValue()) & 16777215;
               int core = painted ? m.paint.at(seed + 0.5) & 16777215 : c;
               float a = 0.85F + 0.15F * (float)Math.sin(now / 420.0 + seed);
               double x = p.getX() + 0.5;
               double z = p.getZ() + 0.5;
               float y0 = p.getY() + 0.5F;
               double dx = x - cam.x;
               double dz = z - cam.z;
               double len = Math.max(1.0E-4, Math.sqrt(dx * dx + dz * dz));
               float sx = (float)(-dz / len);
               float sz = (float)(dx / len);
               strip(body, mat, x, z, sx, sz, y0, top, 0.55 * w, c, 0.32F * a, 0.0F);
               strip(body, mat, x, z, sx, sz, y0, top, 0.16 * w, c, 0.75F * a, 0.25F * a);
               strip(glow, mat, x, z, sx, sz, y0, top, 0.07 * w, lighten(core), 0.55F * a, 0.15F * a);
               float pulse = (float)((now / 1200.0 + seed) % 1.0);
               if (m.baseMark.is("Ring")) {
                  Glow.groundRing(glow, mat, x, p.getY() + 1.02, z, 0.5 + 1.4 * pulse, 0.12, alpha(c, (1.0F - pulse) * 0.9F), 40);
               } else if (m.baseMark.is("Hexagon")) {
                  Glow.Shade shade = t -> 0xFF000000 | (t < 0.5 ? c : core);
                  Glow.groundPoly(glow, mat, x, p.getY() + 1.02, z, 0.5 + 1.4 * pulse, 0.12, 6, seed + now / 3000.0, shade, (1.0F - pulse) * 0.9F);
                  Glow.groundBrackets(glow, mat, x, p.getY() + 1.01, z, 0.75, 0.05, 6, seed, 0.25, t -> 0xFF000000 | c, 0.7F * a);
               }
            }
         }
      }
   }

   private static void strip(
      VertexConsumer b, Matrix4f m, double x, double z, float sx, float sz, float y0, float y1, double half, int rgb, float aBottom, float aTop
   ) {
      float fx = (float)x;
      float fz = (float)z;
      float h = (float)half;
      int cb = alpha(rgb, aBottom);
      int ct = alpha(rgb, aTop);
      int clear = rgb & 16777215;
      b.vertex(m, fx - sx * h, y0, fz - sz * h).color(clear);
      b.vertex(m, fx, y0, fz).color(cb);
      b.vertex(m, fx, y1, fz).color(ct);
      b.vertex(m, fx - sx * h, y1, fz - sz * h).color(clear);
      b.vertex(m, fx, y0, fz).color(cb);
      b.vertex(m, fx + sx * h, y0, fz + sz * h).color(clear);
      b.vertex(m, fx + sx * h, y1, fz + sz * h).color(clear);
      b.vertex(m, fx, y1, fz).color(ct);
   }

   private static int lighten(int rgb) {
      int r = rgb >> 16 & 0xFF;
      int g = rgb >> 8 & 0xFF;
      int bl = rgb & 0xFF;
      r += (255 - r) / 2;
      g += (255 - g) / 2;
      bl += (255 - bl) / 2;
      return r << 16 | g << 8 | bl;
   }

   private static int alpha(int rgb, float a) {
      return Math.max(0, Math.min(255, Math.round(a * 255.0F))) << 24 | rgb & 16777215;
   }
}
