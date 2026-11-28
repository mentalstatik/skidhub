package com.nexonclient.modules.visuals;

import com.nexonclient.modules.ModeSetting;
import com.nexonclient.modules.Module;
import com.nexonclient.modules.SliderSetting;
import com.nexonclient.render.Esp3D;
import com.nexonclient.render.Glow;
import com.nexonclient.render.NexonPaint;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderContext;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderEvents;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;
import org.joml.Matrix4f;
import org.joml.Vector3f;

public class HitBubblesModule extends Module {
   public final ModeSetting design = this.addSetting(new ModeSetting("Design", new String[]{"Hex", "Portal", "Bubble", "Ripple", "Halo", "Burst"}, "Hex"));
   public final NexonPaint paint = new NexonPaint(this, -1512193, -9806593);
   public final SliderSetting size = this.addSetting(new SliderSetting("Size", 0.4F, 2.5F, 1.0F, 0.05F, "x"));
   public final SliderSetting duration = this.addSetting(new SliderSetting("Duration", 0.3F, 2.0F, 0.7F, 0.05F, "s"));
   private static HitBubblesModule instance;
   private static final List<HitBubblesModule.Bubble> BUBBLES = new ArrayList<>();

   public HitBubblesModule() {
      super("Hit Bubbles", "VISUALS", "A bubble of light where you hit something. Pick from 5 designs.");
      instance = this;
   }

   public static void init() {
      WorldRenderEvents.AFTER_ENTITIES.register(HitBubblesModule::render);
   }

   @Override
   protected void onDisable() {
      BUBBLES.clear();
   }

   public static void onHit(Entity target) {
      HitBubblesModule m = instance;
      MinecraftClient mc = MinecraftClient.getInstance();
      if (m != null && m.isEnabled() && target != null && mc.player != null) {
         Vec3d eye = mc.player.getCameraPosVec(1.0F);
         Vec3d look = mc.player.getRotationVec(1.0F);
         Box box = target.getBoundingBox();
         Vec3d hit = box.raycast(eye, eye.add(look.multiply(8.0))).orElse(box.getCenter());
         Vec3d toEye = eye.subtract(hit);
         if (toEye.lengthSquared() > 1.0E-6) {
            hit = hit.add(toEye.normalize().multiply(0.25));
         }

         BUBBLES.add(
            new HitBubblesModule.Bubble(
               hit.x,
               hit.y,
               hit.z,
               System.nanoTime(),
               m.paint.at(0.0),
               m.paint.at(0.5),
               m.design.get(),
               m.size.getFloat(),
               m.duration.getFloat(),
               Math.random() * Math.PI * 2.0
            )
         );

         while (BUBBLES.size() > 24) {
            BUBBLES.remove(0);
         }
      }
   }

   private static void render(WorldRenderContext context) {
      if (!BUBBLES.isEmpty()) {
         if (MinecraftClient.getInstance().world == null) {
            BUBBLES.clear();
         } else {
            Matrix4f m = Esp3D.matrix(context);
            VertexConsumer glow = Esp3D.glow(context);
            VertexConsumer soft = Esp3D.soft(context);
            Vector3f[] ax = Glow.billboardAxes();
            long now = System.nanoTime();
            Iterator<HitBubblesModule.Bubble> it = BUBBLES.iterator();

            while (it.hasNext()) {
               HitBubblesModule.Bubble b = it.next();
               float t = (float)(now - b.start()) / 1.0E9F / b.life();
               if (t >= 1.0F) {
                  it.remove();
               } else {
                  float s = b.size();
                  float grow = 1.0F - (1.0F - t) * (1.0F - t) * (1.0F - t);
                  float fade = (t < 0.1F ? t / 0.1F : 1.0F) * (1.0F - t * t);
                  double spin = b.spin() + t * 5.0;
                  int c = b.color();
                  String var16 = b.design();
                  switch (var16) {
                     case "Bubble":
                        {
                           float pop = t < 0.75F ? 0.0F : (t - 0.75F) / 0.25F;
                           double r = (0.18 + 0.32 * Math.min(1.0F, t / 0.75F)) * s;
                           if (pop <= 0.0F) {
                              disc(soft, m, b, ax, r, alpha(c, 0.1F * fade), alpha(c, 0.0F));
                              arc(glow, m, b, ax, r, 0.035 * s, 0.0, Math.PI * 2, alpha(c, 0.9F * fade), 36);
                              arc(glow, m, b, ax, r * 0.72, 0.03 * s, 1.7278759594743864, 2.9845130209103035, alpha(16777215, 0.85F * fade), 10);
                              dot(
                                 glow,
                                 m,
                                 b,
                                 ax,
                                 Math.cos(Math.PI * 3.0 / 5.0) * r * 0.45,
                                 Math.sin(Math.PI * 3.0 / 5.0) * r * 0.45,
                                 0.035 * s,
                                 alpha(16777215, 0.9F * fade)
                              );
                           } else {
                              for (int i = 0; i < 10; i++) {
                                 double a = b.spin() + (Math.PI * 2) * i / 10.0;
                                 double d = r * (1.0 + pop * 0.9);
                                 dot(glow, m, b, ax, Math.cos(a) * d, Math.sin(a) * d - pop * pop * 0.15 * s, 0.03 * s, alpha(c, 1.0F - pop));
                              }
                           }
                           break;
                        }
                     case "Ripple":
                        {
                           int k = 0;
   
                           for (; k < 3; k++) {
                              float tk = (t - k * 0.18F) / 0.64F;
                              if (!(tk <= 0.0F) && !(tk >= 1.0F)) {
                                 float g = 1.0F - (1.0F - tk) * (1.0F - tk);
                                 arc(glow, m, b, ax, (0.12 + 0.55 * g) * s, (0.05 - 0.03 * g) * s, 0.0, Math.PI * 2, alpha(c, (1.0F - tk) * 0.95F), 40);
                              }
                           }
   
                           dot(glow, m, b, ax, 0.0, 0.0, 0.12 * s * (1.0F - t), alpha(c, 0.8F * fade));
                           break;
                        }
                     case "Halo":
                        {
                           double r = (0.22 + 0.2 * grow) * s;
                           arc(glow, m, b, ax, r, 0.03 * s, 0.0, Math.PI * 2, alpha(c, 0.85F * fade), 40);
                           arc(glow, m, b, ax, r * 1.25, 0.015 * s, spin, spin + (Math.PI * 6.0 / 5.0), alpha(c, 0.5F * fade), 24);
   
                           for (int i = 0; i < 6; i++) {
                              double a = spin * 1.6 + (Math.PI * 2) * i / 6.0;
                              dot(glow, m, b, ax, Math.cos(a) * r, Math.sin(a) * r, 0.045 * s, alpha(c, fade));
                           }
                           break;
                        }
                     case "Burst":
                        {
                           double r = (0.15 + 0.35 * grow) * s;
                           arc(glow, m, b, ax, r, 0.03 * s * (1.0F - t), 0.0, Math.PI * 2, alpha(c, 0.8F * fade), 32);
   
                           for (int i = 0; i < 12; i++) {
                              double a = b.spin() + (Math.PI * 2) * i / 12.0;
                              double r0 = r * 1.15;
                              double r1 = r0 + (0.12 + 0.18 * (i % 2)) * s * (1.0F - t * 0.5F);
                              spike(glow, m, b, ax, a, r0, r1, 0.022 * s, alpha(c, fade));
                           }
                           break;
                        }
                     case "Hex":
                        {
                           int c2 = b.color2();
                           double rx = (0.2 + 0.3 * grow) * s;
                           disc(soft, m, b, ax, rx * 0.9, alpha(c2, 0.12F * fade), alpha(c2, 0.0F));
                           arc(glow, m, b, ax, rx, 0.045 * s, spin * 0.5, spin * 0.5 + (Math.PI * 2), alpha(c, 0.95F * fade), 6);
                           arc(glow, m, b, ax, rx * 0.58, 0.03 * s, -spin * 0.8, -spin * 0.8 + (Math.PI * 2), alpha(c2, 0.85F * fade), 6);
                           float out = Math.max(0.0F, (grow - 0.3F) / 0.7F);
   
                           for (int i = 0; i < 6; i++) {
                              double a = spin * 0.5 + (Math.PI * 2) * i / 6.0;
                              spike(glow, m, b, ax, a, rx * 1.08, rx * (1.08 + 0.35 * out), 0.02 * s, alpha(i % 2 == 0 ? c : c2, fade * out));
                           }
   
                           dot(glow, m, b, ax, 0.0, 0.0, 0.05 * s * (1.0F - t), alpha(16777215, 0.9F * fade));
                           break;
                        }
                     default:
                        {
                           double rx = (0.2 + 0.32 * grow) * s;
                           disc(soft, m, b, ax, rx * 0.95, alpha(329226, 0.55F * fade), alpha(329226, 0.0F));
                           arc(glow, m, b, ax, rx, 0.05 * s, 0.0, Math.PI * 2, alpha(c, 0.75F * fade), 44);
                           arc(glow, m, b, ax, rx * 0.78, 0.02 * s, spin, spin + (Math.PI * 7.0 / 5.0), alpha(c, 0.7F * fade), 28);
                           arc(glow, m, b, ax, rx * 0.55, 0.018 * s, -spin * 1.4, -spin * 1.4 + (Math.PI * 11.0 / 10.0), alpha(c, 0.6F * fade), 22);
                           arc(glow, m, b, ax, rx * 1.22, 0.012 * s, -spin * 0.7, -spin * 0.7 + (Math.PI * 4.0 / 5.0), alpha(c, 0.45F * fade), 18);
   
                           for (int i = 0; i < 5; i++) {
                              double a = spin * (1.2 + i * 0.15) + i * 1.3;
                              double d = rx * (0.7 + 0.12 * i);
                              dot(glow, m, b, ax, Math.cos(a) * d, Math.sin(a) * d, 0.02 * s, alpha(16777215, 0.8F * fade));
                           }
                        }
                  }
               }
            }
         }
      }
   }

   private static void put(VertexConsumer v, Matrix4f m, HitBubblesModule.Bubble b, Vector3f[] ax, double px, double py, int color) {
      Vector3f r = ax[0];
      Vector3f u = ax[1];
      v.vertex(m, (float)(b.x() + r.x * px + u.x * py), (float)(b.y() + r.y * px + u.y * py), (float)(b.z() + r.z * px + u.z * py)).color(color);
   }

   private static void arc(
      VertexConsumer v, Matrix4f m, HitBubblesModule.Bubble b, Vector3f[] ax, double radius, double width, double a0, double a1, int color, int seg
   ) {
      int clear = color & 16777215;
      double in = Math.max(0.0, radius - width);
      double out = radius + width;

      for (int i = 0; i < seg; i++) {
         double t0 = a0 + (a1 - a0) * i / seg;
         double t1 = a0 + (a1 - a0) * (i + 1) / seg;
         boolean full = Math.abs(a1 - a0) >= 6.282185307179586;
         int c0 = full ? color : taper(color, (float)i / seg);
         int c1 = full ? color : taper(color, (float)(i + 1) / seg);
         double c0s = Math.cos(t0);
         double s0 = Math.sin(t0);
         double c1s = Math.cos(t1);
         double s1 = Math.sin(t1);
         put(v, m, b, ax, c0s * in, s0 * in, clear);
         put(v, m, b, ax, c1s * in, s1 * in, clear);
         put(v, m, b, ax, c1s * radius, s1 * radius, c1);
         put(v, m, b, ax, c0s * radius, s0 * radius, c0);
         put(v, m, b, ax, c0s * radius, s0 * radius, c0);
         put(v, m, b, ax, c1s * radius, s1 * radius, c1);
         put(v, m, b, ax, c1s * out, s1 * out, clear);
         put(v, m, b, ax, c0s * out, s0 * out, clear);
      }
   }

   private static int taper(int color, float f) {
      float k = (float)Math.sin(Math.PI * f);
      return alpha(color & 16777215, (color >>> 24) / 255.0F * k);
   }

   private static void disc(VertexConsumer v, Matrix4f m, HitBubblesModule.Bubble b, Vector3f[] ax, double radius, int center, int edge) {
      int seg = 28;

      for (int i = 0; i < seg; i++) {
         double t0 = (Math.PI * 2) * i / seg;
         double t1 = (Math.PI * 2) * (i + 1) / seg;
         put(v, m, b, ax, 0.0, 0.0, center);
         put(v, m, b, ax, Math.cos(t0) * radius, Math.sin(t0) * radius, edge);
         put(v, m, b, ax, Math.cos(t1) * radius, Math.sin(t1) * radius, edge);
         put(v, m, b, ax, 0.0, 0.0, center);
      }
   }

   private static void dot(VertexConsumer v, Matrix4f m, HitBubblesModule.Bubble b, Vector3f[] ax, double px, double py, double r, int color) {
      int clear = color & 16777215;
      int seg = 10;

      for (int i = 0; i < seg; i++) {
         double t0 = (Math.PI * 2) * i / seg;
         double t1 = (Math.PI * 2) * (i + 1) / seg;
         put(v, m, b, ax, px, py, color);
         put(v, m, b, ax, px + Math.cos(t0) * r, py + Math.sin(t0) * r, clear);
         put(v, m, b, ax, px + Math.cos(t1) * r, py + Math.sin(t1) * r, clear);
         put(v, m, b, ax, px, py, color);
      }
   }

   private static void spike(VertexConsumer v, Matrix4f m, HitBubblesModule.Bubble b, Vector3f[] ax, double a, double r0, double r1, double w, int color) {
      double cx = Math.cos(a);
      double cy = Math.sin(a);
      double nx = -cy;
      int clear = color & 16777215;
      put(v, m, b, ax, cx * r0 + nx * w, cy * r0 + cx * w, clear);
      put(v, m, b, ax, cx * r0 - nx * w, cy * r0 - cx * w, clear);
      put(v, m, b, ax, cx * r1, cy * r1, color);
      put(v, m, b, ax, cx * r1, cy * r1, color);
      put(v, m, b, ax, cx * r1 - nx * w * 0.6, cy * r1 - cx * w * 0.6, color);
      put(v, m, b, ax, cx * (r1 + w * 3.0), cy * (r1 + w * 3.0), clear);
      put(v, m, b, ax, cx * (r1 + w * 3.0), cy * (r1 + w * 3.0), clear);
      put(v, m, b, ax, cx * r1 + nx * w * 0.6, cy * r1 + cx * w * 0.6, color);
   }

   private static int alpha(int rgb, float a) {
      return Math.max(0, Math.min(255, Math.round(a * 255.0F))) << 24 | rgb & 16777215;
   }

   private record Bubble(double x, double y, double z, long start, int color, int color2, String design, float size, float life, double spin) {
   }
}
