package com.nexonclient.modules.render;

import com.nexonclient.modules.BooleanSetting;
import com.nexonclient.modules.ColorSetting;
import com.nexonclient.modules.Module;
import com.nexonclient.modules.SliderSetting;
import com.nexonclient.render.Esp3D;
import com.nexonclient.render.Glow;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderContext;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderEvents;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.inventory.Inventory;
import net.minecraft.text.Text;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.chunk.WorldChunk;
import org.joml.Matrix4f;

public class StashNotifierModule extends Module {
   public final SliderSetting threshold = this.addSetting(new SliderSetting("Chests to alert", 8.0F, 60.0F, 24.0F, 1.0F));
   public final SliderSetting radius = this.addSetting(new SliderSetting("Scan radius (chunks)", 2.0F, 12.0F, 8.0F, 1.0F));
   public final BooleanSetting beacon = this.addSetting(new BooleanSetting("Beam", true));
   public final ColorSetting beamColor = this.addSetting(new ColorSetting("Beam color", -20178));
   public final SliderSetting beamWidth = this.addSetting(new SliderSetting("Beam width", 0.5F, 3.0F, 1.0F, 0.05F, "x"));
   public final BooleanSetting chat = this.addSetting(new BooleanSetting("Chat alert", true));
   private int tick;
   private final Map<Long, Long> notified = new HashMap<>();
   private volatile List<StashNotifierModule.Stash> stashes = List.of();
   private final Map<Long, Long> seenAt = new HashMap<>();

   public StashNotifierModule() {
      super("Stash Notifier", "DONUT", "Alerts and puts a big beam over the spot when lots of chests cluster together (a base).");
      this.beamColor.visibleWhen(this.beacon::get);
      this.beamWidth.visibleWhen(this.beacon::get);
      ClientTickEvents.END_CLIENT_TICK.register(this::tick);
      WorldRenderEvents.AFTER_ENTITIES.register(this::render);
   }

   @Override
   protected void onDisable() {
      this.stashes = List.of();
      this.seenAt.clear();
   }

   private void tick(MinecraftClient mc) {
      long now = System.currentTimeMillis();
      this.notified.values().removeIf(e -> e < now);
      if (this.isEnabled() && mc.world != null && mc.player != null) {
         if (++this.tick % 20 == 0) {
            this.scan(mc, now);
         }
      } else {
         this.stashes = List.of();
      }
   }

   private void scan(MinecraftClient mc, long now) {
      ClientWorld world = mc.world;
      int r = this.radius.getInt();
      int pcx = (int)Math.floor(mc.player.getX()) >> 4;
      int pcz = (int)Math.floor(mc.player.getZ()) >> 4;
      Map<Long, long[]> cells = new HashMap<>();

      for (int cx = pcx - r; cx <= pcx + r; cx++) {
         for (int cz = pcz - r; cz <= pcz + r; cz++) {
            WorldChunk chunk = world.getChunkManager().getWorldChunk(cx, cz, false);
            if (chunk != null) {
               for (Entry<BlockPos, BlockEntity> e : chunk.getBlockEntities().entrySet()) {
                  if (e.getValue() instanceof Inventory inv && inv.size() >= 27) {
                     BlockPos bp = e.getKey();
                     long key = (cx >> 1 & 4294967295L) << 32 | cz >> 1 & 4294967295L;
                     long[] a = cells.computeIfAbsent(key, k -> new long[4]);
                     a[0]++;
                     a[1] += bp.getX();
                     a[2] += bp.getY();
                     a[3] += bp.getZ();
                  }
               }
            }
         }
      }

      int need = this.threshold.getInt();
      List<StashNotifierModule.Stash> found = new ArrayList<>();

      for (Entry<Long, long[]> ce : cells.entrySet()) {
         long[] a = ce.getValue();
         if (a[0] >= need) {
            double x = (double)a[1] / a[0] + 0.5;
            double y = (double)a[2] / a[0];
            double z = (double)a[3] / a[0] + 0.5;
            found.add(new StashNotifierModule.Stash(ce.getKey(), x, y, z, (int)a[0]));
            this.seenAt.putIfAbsent(ce.getKey(), now);
            if (!this.notified.containsKey(ce.getKey())) {
               this.notified.put(ce.getKey(), now + 120000L);
               if (this.chat.get()) {
                  mc.player.sendMessage(Text.literal("§8[§fNexon§8] §6Stash found! §e" + a[0] + " chests §7near §f" + (int)x + " " + (int)z), false);
               }
            }
         }
      }

      this.seenAt.keySet().retainAll(found.stream().map(StashNotifierModule.Stash::key).toList());
      this.stashes = found;
   }

   private void render(WorldRenderContext context) {
      List<StashNotifierModule.Stash> list = this.stashes;
      if (this.isEnabled() && this.beacon.get() && !list.isEmpty()) {
         MinecraftClient mc = MinecraftClient.getInstance();
         if (mc.world != null) {
            Matrix4f m = Esp3D.matrix(context);
            VertexConsumer body = Esp3D.quads(context);
            VertexConsumer glow = Esp3D.glow(context);
            Vec3d cam = mc.gameRenderer.getCamera().getCameraPos();
            long now = System.currentTimeMillis();
            float top = mc.world.getBottomY() + mc.world.getHeight() + 64;
            int c = this.beamColor.get() & 16777215;
            int core = lighten(c);
            double w = this.beamWidth.getFloat();

            for (StashNotifierModule.Stash s : list) {
               double seed = s.x() * 0.37 + s.z() * 0.21;
               float rise = Math.min(1.0F, (float)(now - this.seenAt.getOrDefault(s.key(), now)) / 1000.0F);
               rise = 1.0F - (1.0F - rise) * (1.0F - rise) * (1.0F - rise);
               float a = (0.85F + 0.15F * (float)Math.sin(now / 420.0 + seed)) * rise;
               double x = s.x();
               double z = s.z();
               float y0 = (float)s.y() + 0.5F;
               float y1 = y0 + (top - y0) * rise;
               double dx = x - cam.x;
               double dz = z - cam.z;
               double len = Math.max(1.0E-4, Math.sqrt(dx * dx + dz * dz));
               float sx = (float)(-dz / len);
               float sz = (float)(dx / len);
               strip(body, m, x, z, sx, sz, y0, y1, 1.6 * w, c, 0.22F * a, 0.0F);
               strip(body, m, x, z, sx, sz, y0, y1, 0.55 * w, c, 0.62F * a, 0.18F * a);
               strip(glow, m, x, z, sx, sz, y0, y1, 0.2 * w, core, 0.75F * a, 0.2F * a);
               float pulse = (float)((now / 1400.0 + seed) % 1.0);
               double gy = s.y() + 1.02;
               Glow.Shade shade = t -> 0xFF000000 | (t < 0.5 ? c : core);
               Glow.groundPoly(glow, m, x, gy, z, (1.0 + 2.6 * pulse) * w, 0.16, 6, seed + now / 3000.0, shade, (1.0F - pulse) * 0.9F * rise);
               Glow.groundRing(glow, m, x, gy, z, 1.25 * w, 0.1, alpha(c, 0.75F * a), 48);
               Glow.groundBrackets(glow, m, x, gy - 0.01, z, 1.6 * w, 0.06, 6, seed, 0.25, t -> 0xFF000000 | c, 0.7F * a);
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
      return r + (255 - r) / 2 << 16 | g + (255 - g) / 2 << 8 | bl + (255 - bl) / 2;
   }

   private static int alpha(int rgb, float a) {
      return Math.max(0, Math.min(255, Math.round(a * 255.0F))) << 24 | rgb & 16777215;
   }

   private record Stash(long key, double x, double y, double z, int chests) {
   }
}
