package com.nexonclient.modules.client;

import com.nexonclient.gui.NexonLogo;
import com.nexonclient.modules.BooleanSetting;
import com.nexonclient.modules.ModeSetting;
import com.nexonclient.modules.Module;
import com.nexonclient.modules.SliderSetting;
import com.nexonclient.render.Esp3D;
import com.nexonclient.render.Glow;
import com.nexonclient.render.NexonPaint;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Iterator;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderContext;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderEvents;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.OverlayTexture;
import net.minecraft.client.render.RenderLayers;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.entity.player.PlayerEntity;
import org.joml.Matrix4f;
import org.joml.Vector3f;

public class JumpCirclesModule extends Module {
   public final ModeSetting style;
   public final SliderSetting size;
   public final SliderSetting lifetime;
   public final SliderSetting brightness;
   public final SliderSetting spin;
   public final NexonPaint paint;
   public final BooleanSetting brackets;
   public final BooleanSetting groundGlow;
   public final BooleanSetting logo;
   private static JumpCirclesModule instance;
   private final Deque<JumpCirclesModule.Circle> circles = new ArrayDeque<>();

   public JumpCirclesModule() {
      super("Jump Circles", "VISUALS", "A Nexon mark spreads under your feet when you jump.");
      this.style = this.addSetting(new ModeSetting("Style", new String[]{"Hexagon", "Pulse", "Ring"}, "Hexagon"));
      this.size = this.addSetting(new SliderSetting("Size", 0.4F, 3.0F, 1.0F, 0.05F, "x"));
      this.lifetime = this.addSetting(new SliderSetting("Lifetime", 0.4F, 3.0F, 1.1F, 0.05F, "s"));
      this.brightness = this.addSetting(new SliderSetting("Brightness", 0.2F, 1.0F, 0.85F, 0.05F));
      this.spin = this.addSetting(new SliderSetting("Spin", 0.0F, 3.0F, 1.0F, 0.1F, "x"));
      this.paint = new NexonPaint(this, -4602113, -9806593);
      this.brackets = this.addSetting(new BooleanSetting("Corner brackets", true));
      this.groundGlow = this.addSetting(new BooleanSetting("Ground glow", true));
      this.logo = this.addSetting(new BooleanSetting("Nexon logo inside", true));
      this.brackets.visibleWhen(() -> !this.style.is("Ring"));
      instance = this;
   }

   public static void init() {
      WorldRenderEvents.AFTER_ENTITIES.register(JumpCirclesModule::render);
   }

   public void onPlayerJump(PlayerEntity player) {
      if (player != null) {
         this.circles.addLast(new JumpCirclesModule.Circle(player.getX(), player.getY() + 0.02, player.getZ(), System.nanoTime(), player.getYaw()));

         while (this.circles.size() > 12) {
            this.circles.removeFirst();
         }
      }
   }

   @Override
   protected void onDisable() {
      this.circles.clear();
   }

   private static void render(WorldRenderContext context) {
      JumpCirclesModule mod = instance;
      if (mod != null && !mod.circles.isEmpty()) {
         if (MinecraftClient.getInstance().world == null) {
            mod.circles.clear();
         } else {
            Matrix4f m = Esp3D.matrix(context);
            VertexConsumer b = Esp3D.glow(context);
            long now = System.nanoTime();
            float life = mod.lifetime.getFloat();
            float scale = mod.size.getFloat();
            float bright = mod.brightness.getFloat();
            NexonPaint paint = mod.paint;
            Glow.Shade shade = paint::at;
            Glow.Shade core = tx -> NexonPaint.lerp(paint.at(tx), -1, 0.55F);
            Iterator<JumpCirclesModule.Circle> it = mod.circles.iterator();

            while (it.hasNext()) {
               JumpCirclesModule.Circle c = it.next();
               double age = (now - c.start()) / 1.0E9;
               float t = (float)(age / life);
               if (t >= 1.0F) {
                  it.remove();
               } else {
                  float grow = ease(t);
                  float fade = (t < 0.08F ? t / 0.08F : 1.0F) * (1.0F - t) * (1.0F - t);
                  double r = (0.25 + 0.9 * grow) * scale;
                  double rot = Math.toRadians(c.yaw() + 90.0F) + age * 0.9 * mod.spin.getFloat();
                  if (mod.groundGlow.get()) {
                     Glow.groundDisc(b, m, c.x(), c.y(), c.z(), r * 1.1, alpha(paint.main(), 0.2F * fade * bright), 24);
                  }

                  String var23 = mod.style.get();
                  switch (var23) {
                     case "Pulse":
                        for (int k = 0; k < 3; k++) {
                           float tk = t - k * 0.14F;
                           if (!(tk <= 0.0F)) {
                              float fk = fade * (1.0F - k * 0.25F);
                              double rk = (0.25 + 0.9 * ease(Math.min(1.0F, tk / (1.0F - k * 0.14F)))) * scale;
                              Glow.groundPoly(b, m, c.x(), c.y() + 0.001 + k * 5.0E-4, c.z(), rk, 0.12 * scale, 6, rot - k * 0.25, shade, 0.9F * fk * bright);
                           }
                        }

                        if (mod.brackets.get()) {
                           Glow.groundBrackets(b, m, c.x(), c.y() + 0.003, c.z(), r * 1.12, 0.035 * scale, 6, rot, 0.18, core, 0.8F * fade * bright);
                        }
                        break;
                     case "Ring":
                        Glow.groundRing(b, m, c.x(), c.y() + 0.001, c.z(), r, 0.22 * scale, alpha(paint.main(), 0.95F * fade * bright), 48);
                        Glow.groundRing(b, m, c.x(), c.y() + 0.002, c.z(), r, 0.05 * scale, alpha(-1, 0.5F * fade * bright), 48);
                        Glow.groundDashes(
                           b,
                           m,
                           c.x(),
                           c.y() + 0.003,
                           c.z(),
                           r * 0.72,
                           0.035 * scale,
                           alpha(paint.at(0.5), 0.8F * fade * bright),
                           6,
                           0.55,
                           age * 2.2 * mod.spin.getFloat()
                        );
                        break;
                     default:
                        Glow.groundPoly(b, m, c.x(), c.y() + 0.001, c.z(), r, 0.2 * scale, 6, rot, shade, 0.95F * fade * bright);
                        Glow.groundPoly(b, m, c.x(), c.y() + 0.002, c.z(), r, 0.045 * scale, 6, rot, core, 0.7F * fade * bright);
                        if (mod.brackets.get()) {
                           Glow.groundBrackets(b, m, c.x(), c.y() + 0.003, c.z(), r * 0.68, 0.04 * scale, 6, -rot * 0.6, 0.22, shade, 0.85F * fade * bright);
                        }

                        float tick = Math.max(0.0F, (grow - 0.35F) / 0.65F);
                        if (tick > 0.0F) {
                           Glow.groundTicks(
                              b, m, c.x(), c.y() + 0.002, c.z(), r * 1.06, r * (1.06 + 0.22 * tick), 0.035 * scale, 6, rot, shade, 0.8F * fade * bright
                           );
                        }
                  }

                  if (mod.logo.get()) {
                     drawLogo(context, m, c, r * 0.9, alpha(paint.main(), fade * bright), grow);
                  }
               }
            }
         }
      }
   }

   private static float ease(float t) {
      return 1.0F - (1.0F - t) * (1.0F - t) * (1.0F - t);
   }

   private static void drawLogo(WorldRenderContext context, Matrix4f m, JumpCirclesModule.Circle c, double half, int color, float grow) {
      try {
         VertexConsumer v = context.consumers().getBuffer(RenderLayers.eyes(NexonLogo.worldTexture()));
         double y = c.y() + 0.004;
         double a = Math.toRadians(-c.yaw()) + Math.PI;
         double cos = Math.cos(a) * half;
         double sin = Math.sin(a) * half;
         double[][] corners = new double[][]{{-1.0, -1.0, 0.0, 0.0}, {1.0, -1.0, 1.0, 0.0}, {1.0, 1.0, 1.0, 1.0}, {-1.0, 1.0, 0.0, 1.0}};
         Vector3f p = new Vector3f();

         for (int pass = 0; pass < 2; pass++) {
            for (int i = 0; i < 4; i++) {
               double[] k = corners[pass == 0 ? i : 3 - i];
               double lx = k[0] * cos - k[1] * sin;
               double lz = k[0] * sin + k[1] * cos;
               m.transformPosition((float)(c.x() + lx), (float)y, (float)(c.z() + lz), p);
               v.vertex(p.x, p.y, p.z, color, (float)k[2], (float)k[3], OverlayTexture.DEFAULT_UV, 15728880, 0.0F, 1.0F, 0.0F);
            }
         }
      } catch (RuntimeException var25) {
      }
   }

   private static int alpha(int color, float a) {
      int na = Math.max(0, Math.min(255, Math.round(255.0F * a)));
      return na << 24 | color & 16777215;
   }

   private record Circle(double x, double y, double z, long start, float yaw) {
   }
}
