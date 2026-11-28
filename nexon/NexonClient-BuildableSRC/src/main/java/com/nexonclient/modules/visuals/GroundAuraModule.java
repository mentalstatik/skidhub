package com.nexonclient.modules.visuals;

import com.nexonclient.modules.BooleanSetting;
import com.nexonclient.modules.ModeSetting;
import com.nexonclient.modules.Module;
import com.nexonclient.modules.SliderSetting;
import com.nexonclient.render.Esp3D;
import com.nexonclient.render.Fx;
import com.nexonclient.render.Glow;
import com.nexonclient.render.NexonPaint;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderContext;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderEvents;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.math.Vec3d;
import org.joml.Matrix4f;

public class GroundAuraModule extends Module {
   public final ModeSetting style = this.addSetting(new ModeSetting("Style", new String[]{"Ring", "Pulse", "Runes", "Halo"}, "Ring"));
   public final NexonPaint paint = new NexonPaint(this, -7350017, -4743937);
   public final SliderSetting radius = this.addSetting(new SliderSetting("Radius", 0.4F, 3.0F, 0.9F, 0.05F, " blocks"));
   public final SliderSetting width = this.addSetting(new SliderSetting("Width", 0.02F, 0.4F, 0.08F, 0.01F, " blocks"));
   public final SliderSetting speed = this.addSetting(new SliderSetting("Animation speed", 0.1F, 3.0F, 1.0F, 0.05F, "x"));
   public final SliderSetting intensity = this.addSetting(new SliderSetting("Intensity", 0.1F, 1.0F, 0.75F, 0.05F));
   public final BooleanSetting followGround = this.addSetting(
      new BooleanSetting("Stay on the ground", "While you jump or fall the aura stays on the blocks under you.", true)
   );
   public final BooleanSetting others = this.addSetting(new BooleanSetting("Other players too", false));
   private static GroundAuraModule instance;

   public GroundAuraModule() {
      super("Ground Aura", "VISUALS", "An animated glowing ring beneath your character.");
      instance = this;
      WorldRenderEvents.AFTER_ENTITIES.register(GroundAuraModule::render);
   }

   private static void render(WorldRenderContext context) {
      GroundAuraModule m = instance;
      MinecraftClient mc = MinecraftClient.getInstance();
      if (m != null && m.isEnabled() && mc.world != null && mc.player != null && context.matrices() != null) {
         float tick = mc.getRenderTickCounter().getTickProgress(true);
         Matrix4f mat = Esp3D.matrix(context);
         VertexConsumer glow = Esp3D.glow(context);
         VertexConsumer soft = Esp3D.soft(context);
         double t = System.currentTimeMillis() / 1000.0 * m.speed.getFloat();

         for (PlayerEntity p : mc.world.getPlayers()) {
            if (p == mc.player || m.others.get() && !p.isInvisible()) {
               Vec3d pos = p.getLerpedPos(tick);
               double y = m.followGround.get() ? Fx.groundBelow(mc.world, pos.x, pos.y, pos.z) : pos.y;
               float lift = Fx.clamp01(1.0F - (float)(pos.y - y) / 4.0F);
               m.draw(glow, soft, mat, pos.x, y + 0.015, pos.z, t, m.intensity.getFloat() * lift);
            }
         }
      }
   }

   private void draw(VertexConsumer glow, VertexConsumer soft, Matrix4f mat, double x, double y, double z, double t, float a) {
      if (!(a <= 0.01F)) {
         double r = this.radius.getFloat();
         double w = this.width.getFloat();
         int c = this.paint.at(0.0);
         Glow.Shade shade = f -> this.paint.at(f);
         String var19 = this.style.get();
         switch (var19) {
            case "Pulse":
               Glow.groundRing(glow, mat, x, y, z, r, w * 0.7, NexonPaint.alpha(c, a * 0.6F), 64);

               for (int i = 0; i < 3; i++) {
                  double p = (t * 0.7 + i / 3.0) % 1.0;
                  float fade = (float)(1.0 - p);
                  int ci = this.paint.at(p);
                  Glow.groundRing(glow, mat, x, y + 0.001 * i, z, r * (0.15 + 0.95 * p), w * (1.4 - p), NexonPaint.alpha(ci, a * fade * fade), 56);
               }

               Glow.groundDisc(soft, mat, x, y - 0.002, z, r * 0.6, NexonPaint.alpha(c, a * 0.12F), 32);
               break;
            case "Runes":
               double spin = t * 0.6;
               Glow.groundPoly(glow, mat, x, y, z, r * 0.82, w, 6, spin, shade, a);
               Glow.groundPoly(glow, mat, x, y + 0.001, z, r * 0.82, w * 0.8, 3, -spin * 1.3, shade, a * 0.7F);
               Glow.groundTicks(glow, mat, x, y + 0.002, z, r * 1.02, r * 1.18, w * 0.7, 24, -spin * 0.5, shade, a * 0.9F);
               Glow.groundRing(glow, mat, x, y, z, r * 1.25, w * 0.6, NexonPaint.alpha(c, a * 0.55F), 64);
               break;
            case "Halo":
               Glow.groundDisc(soft, mat, x, y - 0.002, z, r * 1.1, NexonPaint.alpha(c, a * 0.22F), 40);
               Glow.groundRing(glow, mat, x, y, z, r, w, NexonPaint.alpha(c, a), 64);
               Glow.groundDashes(glow, mat, x, y + 0.001, z, r * 1.18, w * 0.6, NexonPaint.alpha(this.paint.at(0.5), a * 0.8F), 12, 0.5, t * 0.9);
               Glow.groundDashes(glow, mat, x, y + 0.002, z, r * 0.78, w * 0.5, NexonPaint.alpha(this.paint.at(0.25), a * 0.6F), 8, 0.35, -t * 1.3);
               break;
            default:
               double breathe = 1.0 + 0.05 * Math.sin(t * 2.0);
               Glow.groundRing(glow, mat, x, y, z, r * breathe, w, NexonPaint.alpha(c, a), 72);
               Glow.groundRing(glow, mat, x, y + 0.001, z, r * breathe * 0.86, w * 0.45, NexonPaint.alpha(this.paint.at(0.5), a * 0.45F), 64);
               Glow.groundDisc(soft, mat, x, y - 0.002, z, r * breathe, NexonPaint.alpha(c, a * 0.14F), 40);
         }
      }
   }
}
