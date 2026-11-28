package com.nexonclient.modules.render;

import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.platform.DepthTestFunction;
import com.mojang.blaze3d.vertex.VertexFormat.DrawMode;
import com.nexonclient.gui.HudStyle;
import com.nexonclient.modules.BooleanSetting;
import com.nexonclient.modules.ColorSetting;
import com.nexonclient.modules.ModeSetting;
import com.nexonclient.modules.Module;
import com.nexonclient.modules.SliderSetting;
import com.nexonclient.render.Esp3D;
import com.nexonclient.render.Fx;
import com.nexonclient.render.Glow;
import com.nexonclient.render.NexonPaint;
import java.awt.Color;
import java.util.ArrayList;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderContext;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderEvents;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.RenderSetup;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.client.render.VertexConsumerProvider.Immediate;
import net.minecraft.client.util.BufferAllocator;
import net.minecraft.util.Arm;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import org.joml.Matrix4f;
import org.joml.Vector3f;

public class HandAuraModule extends Module {
   public final BooleanSetting outline = this.addSetting(new BooleanSetting("Outline", "The glowing rim round your hand in first person.", true));
   public final ModeSetting colorMode = this.addSetting(new ModeSetting("Color mode", new String[]{"Static", "Rainbow", "Theme"}, "Static"));
   public final ColorSetting color = this.addSetting(new ColorSetting("Color", -5214977));
   public final SliderSetting width = this.addSetting(new SliderSetting("Width", 1.0F, 10.0F, 4.0F, 0.5F));
   public final SliderSetting softness = this.addSetting(new SliderSetting("Softness", "How many fading layers the glow has.", 1.0F, 5.0F, 3.0F, 1.0F));
   public final SliderSetting strength = this.addSetting(new SliderSetting("Strength", 0.1F, 1.0F, 0.8F, 0.05F));
   public final BooleanSetting pulse = this.addSetting(new BooleanSetting("Pulse", true));
   public final SliderSetting pulseSpeed = this.addSetting(new SliderSetting("Pulse speed", 0.2F, 3.0F, 1.0F, 0.1F, "x"));
   public final BooleanSetting energy = this.addSetting(new BooleanSetting("Energy particles", "Animated sparks of energy round your hand.", true));
   public final ModeSetting energyStyle = this.addSetting(new ModeSetting("Energy style", new String[]{"Sparks", "Orbit", "Flames"}, "Orbit"));
   public final SliderSetting energyAmount = this.addSetting(new SliderSetting("Energy amount", 2.0F, 40.0F, 14.0F, 1.0F));
   public final SliderSetting energySize = this.addSetting(new SliderSetting("Energy size", 0.3F, 3.0F, 1.0F, 0.05F, "x"));
   public final SliderSetting energySpeed = this.addSetting(new SliderSetting("Energy speed", 0.2F, 3.0F, 1.0F, 0.05F, "x"));
   private static final int MAX_ENERGY = 240;
   private final List<Fx.Mote> motes = new ArrayList<>();
   private final Random random = new Random();
   private final Fx.Clock clock = new Fx.Clock();
   private final Fx.WorldWatch watch = new Fx.WorldWatch();
   private float emitDebt;
   private static HandAuraModule instance;
   private static RenderLayer layer;
   private static boolean failed;
   private static Immediate buffer;
   private static VertexConsumer hull;
   private static boolean capturing;
   private static boolean drawn;
   private static final Map<VertexConsumer, HandAuraModule.Tee> TEES = new IdentityHashMap<>();
   private static float[] push = new float[0];
   private static int[] colors = new int[0];

   public HandAuraModule() {
      super("Hand Aura", "VISUALS", "A glowing outline and animated energy round your hand. Colour, width, softness, pulse and particles are all yours to set.");
      instance = this;
      this.color.visibleWhen(() -> this.colorMode.is("Static"));
      this.pulseSpeed.visibleWhen(this.pulse::get);
      this.width.visibleWhen(this.outline::get);
      this.softness.visibleWhen(this.outline::get);
      this.energyStyle.visibleWhen(this.energy::get);
      this.energyAmount.visibleWhen(this.energy::get);
      this.energySize.visibleWhen(this.energy::get);
      this.energySpeed.visibleWhen(this.energy::get);
      WorldRenderEvents.AFTER_ENTITIES.register(HandAuraModule::renderEnergy);
   }

   @Override
   protected void onDisable() {
      this.motes.clear();
      this.clock.reset();
   }

   private int rgbNow() {
      String var1 = this.colorMode.get();

      return switch (var1) {
         case "Rainbow" -> Color.HSBtoRGB((float)(System.currentTimeMillis() % 4000L) / 4000.0F, 0.7F, 1.0F) & 16777215;
         case "Theme" -> HudStyle.accent() & 16777215;
         default -> this.color.get() & 16777215;
      };
   }

   private static void renderEnergy(WorldRenderContext context) {
      HandAuraModule m = instance;
      MinecraftClient mc = MinecraftClient.getInstance();
      if (m != null && m.isEnabled() && m.energy.get() && mc.world != null && mc.player != null && context.matrices() != null && !mc.options.hudHidden) {
         if (m.watch.changed()) {
            m.motes.clear();
         }

         float dt = m.clock.tick();
         boolean fp = Fx.firstPerson();
         double[] hand = m.handPos(mc, fp);
         double scale = (fp ? 1.0 : 2.2) * m.energySize.getFloat();
         m.emit(hand, dt, scale);
         Fx.step(m.motes, dt);
         Matrix4f mat = Esp3D.matrix(context);
         VertexConsumer glow = Esp3D.glow(context);
         Vector3f[] axes = Glow.billboardAxes();
         float beat = m.pulse.get() ? 0.75F + 0.25F * (float)Math.sin(System.currentTimeMillis() / 1000.0 * Math.PI * m.pulseSpeed.getFloat()) : 1.0F;
         float a = m.strength.getFloat() * beat;
         int rgb = m.rgbNow() | 0xFF000000;
         if (m.energyStyle.is("Orbit")) {
            double t = System.currentTimeMillis() / 1000.0 * m.energySpeed.getFloat();
            int n = Math.max(3, m.energyAmount.getInt() / 2);
            double r = 0.075 * scale;

            for (int i = 0; i < n; i++) {
               double[] prev = null;

               for (int k = 0; k < 6; k++) {
                  double[] p = orbitPoint(hand, i, n, t - k * 0.025, r);
                  if (prev != null) {
                     float f = 1.0F - k / 6.0F;
                     Glow.streak(glow, mat, p[0], p[1], p[2], prev[0], prev[1], prev[2], 0.006 * scale * f, NexonPaint.alpha(rgb, a * 0.7F * f), axes);
                  }

                  prev = p;
               }

               double[] p = orbitPoint(hand, i, n, t, r);
               Fx.dot(glow, mat, p[0], p[1], p[2], 0.009 * scale, rgb, a, axes);
            }

            Fx.dot(glow, mat, hand[0], hand[1], hand[2], 0.03 * scale, rgb, a * 0.35F, axes);
         }

         for (Fx.Mote p : m.motes) {
            float flick = m.energyStyle.is("Flames") ? 0.7F + 0.3F * (float)Math.sin(p.age * 30.0 + p.seed * 10.0) : 1.0F;
            double sz = m.energyStyle.is("Flames") ? p.size * (1.0 - 0.6 * p.age / p.life) : p.size;
            Fx.dot(glow, mat, p.x, p.y, p.z, sz, p.color, p.fade() * a * flick, axes);
         }
      }
   }

   private static double[] orbitPoint(double[] c, int i, int n, double t, double r) {
      int ring = i % 3;
      double a = t * (3.2 + ring * 0.7) + (Math.PI * 2) * i / n;
      double tilt = ring * Math.PI / 3.0;
      double x = Math.cos(a) * r;
      double y = Math.sin(a) * r;
      return new double[]{c[0] + x * Math.cos(tilt), c[1] + y, c[2] + x * Math.sin(tilt)};
   }

   private double[] handPos(MinecraftClient mc, boolean firstPerson) {
      float side = mc.player.getMainArm() == Arm.LEFT ? -1.0F : 1.0F;
      if (firstPerson) {
         Vector3f[] f = Fx.cameraFrame();
         Vec3d cam = Fx.camera();
         double fw = 0.55;
         double rt = 0.33 * side;
         double up = -0.3;
         return new double[]{
            cam.x + f[0].x * fw + f[1].x * rt + f[2].x * up, cam.y + f[0].y * fw + f[1].y * rt + f[2].y * up, cam.z + f[0].z * fw + f[1].z * rt + f[2].z * up
         };
      } else {
         float tick = mc.getRenderTickCounter().getTickProgress(true);
         float yaw = MathHelper.lerp(tick, mc.player.lastBodyYaw, mc.player.bodyYaw);
         Vector3f[] f = Fx.bodyFrame(yaw);
         Vec3d pos = mc.player.getLerpedPos(tick);
         double s = mc.player.getHeight() / 1.8;
         return new double[]{pos.x + f[1].x * 0.38 * side * s + f[0].x * 0.08, pos.y + 0.72 * s, pos.z + f[1].z * 0.38 * side * s + f[0].z * 0.08};
      }
   }

   private void emit(double[] hand, float dt, double scale) {
      String st = this.energyStyle.get();
      float rate = this.energyAmount.getFloat() * (st.equals("Orbit") ? 0.6F : (st.equals("Flames") ? 3.0F : 2.0F)) * this.energySpeed.getFloat();
      this.emitDebt += dt * rate;
      int rgb = this.rgbNow() | 0xFF000000;
      double sp = this.energySpeed.getFloat() * scale;

      while (this.emitDebt >= 1.0F && this.motes.size() < 240) {
         this.emitDebt--;
         double j = 0.05 * scale;
         Fx.Mote p;
         if (st.equals("Flames")) {
            p = new Fx.Mote(
               hand[0] + (this.random.nextDouble() - 0.5) * j,
               hand[1] + (this.random.nextDouble() - 0.5) * j,
               hand[2] + (this.random.nextDouble() - 0.5) * j,
               (this.random.nextDouble() - 0.5) * 0.06 * sp,
               (0.12 + this.random.nextDouble() * 0.12) * sp,
               (this.random.nextDouble() - 0.5) * 0.06 * sp,
               0.35F + this.random.nextFloat() * 0.3F,
               (float)(0.011 * scale),
               NexonPaint.lerp(rgb, -1, this.random.nextFloat() * 0.5F)
            );
         } else {
            double u = this.random.nextDouble() * 2.0 - 1.0;
            double ang = this.random.nextDouble() * Math.PI * 2.0;
            double s = Math.sqrt(1.0 - u * u);
            double v = (0.05 + this.random.nextDouble() * 0.12) * sp;
            p = new Fx.Mote(
               hand[0],
               hand[1],
               hand[2],
               s * Math.cos(ang) * v,
               u * v + 0.03 * sp,
               s * Math.sin(ang) * v,
               0.4F + this.random.nextFloat() * 0.5F,
               (float)((0.004 + this.random.nextDouble() * 0.005) * scale),
               rgb
            );
            p.drag = 0.15F;
         }

         this.motes.add(p);
      }

      if (this.emitDebt > 1.0F) {
         this.emitDebt = 1.0F;
      }
   }

   public static void begin() {
      capturing = false;
      drawn = false;
      HandAuraModule m = instance;
      MinecraftClient mc = MinecraftClient.getInstance();
      if (m != null && m.isEnabled() && m.outline.get() && !failed && mc.player != null && !mc.options.hudHidden && mc.options.getPerspective().isFirstPerson()
         )
       {
         RenderLayer l = layer();
         if (l != null) {
            try {
               if (buffer == null) {
                  buffer = VertexConsumerProvider.immediate(new BufferAllocator(262144));
               }

               hull = buffer.getBuffer(l);
            } catch (Throwable var4) {
               failed = true;
               System.out.println("[Nexon Client] Hand Aura: couldn't start: " + var4);
               return;
            }

            m.prepare();
            TEES.clear();
            capturing = true;
         }
      }
   }

   public static void end() {
      capturing = false;
      TEES.clear();
   }

   public static void drawGlow() {
      if (buffer != null && !drawn) {
         drawn = true;

         try {
            buffer.draw();
         } catch (Throwable var1) {
            failed = true;
            System.out.println("[Nexon Client] Hand Aura: drawing failed, turned off: " + var1);
         }
      }
   }

   public static VertexConsumer wrap(VertexConsumer original, RenderLayer requested, Object provider) {
      if (capturing && provider != buffer && requested != layer && original != null) {
         String name = String.valueOf(requested);
         return !name.contains("line") && !name.contains("glint") ? TEES.computeIfAbsent(original, HandAuraModule.Tee::new) : original;
      } else {
         return original;
      }
   }

   private void prepare() {
      int n = this.softness.getInt();
      float base = this.width.getFloat() * 0.0045F;
      float beat = this.pulse.get() ? 0.75F + 0.25F * (float)Math.sin(System.currentTimeMillis() / 1000.0 * Math.PI * this.pulseSpeed.getFloat()) : 1.0F;
      String selectedColorMode = this.colorMode.get();

      int rgb = switch (selectedColorMode) {
         case "Rainbow" -> Color.HSBtoRGB((float)(System.currentTimeMillis() % 4000L) / 4000.0F, 0.7F, 1.0F) & 16777215;
         case "Theme" -> HudStyle.accent() & 16777215;
         default -> this.color.get() & 16777215;
      };
      push = new float[n];
      colors = new int[n];

      for (int k = 0; k < n; k++) {
         float f = (float)(k + 1) / n;
         push[k] = base * f;
         float a = this.strength.getFloat() * beat * (1.0F - 0.75F * ((float)k / Math.max(1, n))) * (n == 1 ? 0.8F : 0.55F);
         colors[k] = Math.max(0, Math.min(255, Math.round(a * 255.0F))) << 24 | rgb;
      }
   }

   private static RenderLayer layer() {
      if (layer == null && !failed) {
         try {
            RenderPipeline pipeline = RenderPipelines.register(
               RenderPipeline.builder(RenderPipelines.POSITION_COLOR_SNIPPET)
                  .withLocation(Identifier.of("nexonclient", "pipeline/hand_aura"))
                  .withVertexFormat(VertexFormats.POSITION_COLOR, DrawMode.QUADS)
                  .withBlend(BlendFunction.LIGHTNING)
                  .withCull(true)
                  .withDepthWrite(false)
                  .withDepthTestFunction(DepthTestFunction.LEQUAL_DEPTH_TEST)
                  .build()
            );
            layer = RenderLayer.of("nexonclient_hand_aura", RenderSetup.builder(pipeline).translucent().build());
         } catch (Throwable var1) {
            failed = true;
            System.out.println("[Nexon Client] Hand Aura: couldn't set up drawing: " + var1);
         }
      }

      return layer;
   }

   private static final class Tee implements VertexConsumer {
      private final VertexConsumer out;
      private final float[] pos = new float[12];
      private final float[] nrm = new float[12];
      private int n;

      Tee(VertexConsumer out) {
         this.out = out;
      }

      @Override
      public VertexConsumer vertex(float x, float y, float z) {
         this.out.vertex(x, y, z);
         int i = this.n * 3;
         this.pos[i] = x;
         this.pos[i + 1] = y;
         this.pos[i + 2] = z;
         return this;
      }

      @Override
      public VertexConsumer normal(float x, float y, float z) {
         this.out.normal(x, y, z);
         int i = this.n * 3;
         this.nrm[i] = x;
         this.nrm[i + 1] = y;
         this.nrm[i + 2] = z;
         if (++this.n == 4) {
            this.n = 0;
            this.emit();
         }

         return this;
      }

      private void emit() {
         VertexConsumer h = HandAuraModule.hull;
         if (h != null && HandAuraModule.capturing) {
            float[] p = HandAuraModule.push;
            int[] c = HandAuraModule.colors;

            for (int k = 0; k < p.length; k++) {
               float d = p[k];

               for (int v = 3; v >= 0; v--) {
                  int i = v * 3;
                  h.vertex(this.pos[i] + this.nrm[i] * d, this.pos[i + 1] + this.nrm[i + 1] * d, this.pos[i + 2] + this.nrm[i + 2] * d).color(c[k]);
               }
            }
         }
      }

      @Override
      public VertexConsumer color(int red, int green, int blue, int alpha) {
         this.out.color(red, green, blue, alpha);
         return this;
      }

      @Override
      public VertexConsumer color(int argb) {
         this.out.color(argb);
         return this;
      }

      @Override
      public VertexConsumer texture(float u, float v) {
         this.out.texture(u, v);
         return this;
      }

      @Override
      public VertexConsumer overlay(int u, int v) {
         this.out.overlay(u, v);
         return this;
      }

      @Override
      public VertexConsumer light(int u, int v) {
         this.out.light(u, v);
         return this;
      }

      @Override
      public VertexConsumer lineWidth(float width) {
         this.out.lineWidth(width);
         return this;
      }
   }
}
