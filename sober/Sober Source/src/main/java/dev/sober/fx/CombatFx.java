package dev.sober.fx;

import dev.sober.modules.TargetHud;
import dev.sober.render.Color;
import dev.sober.render.Render3D;
import it.unimi.dsi.fastutil.ints.Int2LongOpenHashMap;
import it.unimi.dsi.fastutil.ints.IntIterator;
import it.unimi.dsi.fastutil.ints.IntOpenHashSet;
import it.unimi.dsi.fastutil.ints.Int2LongMap.Entry;
import it.unimi.dsi.fastutil.objects.ObjectIterator;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.entity.state.LivingEntityRenderState;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.network.packet.s2c.play.EntityDamageS2CPacket;
import net.minecraft.network.packet.s2c.play.PlaySoundS2CPacket;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.math.Vec3d;

public final class CombatFx {
   public static final float SHIELD_SECONDS = 5.0F;
   private static final Color WHITE = new Color(255, 255, 255, 255);
   private static final Color VIOLET = new Color(168, 85, 247, 255);
   private static final Color LILAC = new Color(216, 180, 254, 255);
   private static final Color PINK = new Color(245, 168, 255, 255);
   private static final Color ROSE = new Color(244, 114, 182, 255);
   private static final List<CombatFx.Ripple> RIPPLES = new ArrayList<>();
   private static final List<CombatFx.Crack> CRACKS = new ArrayList<>();
   private static final List<CombatFx.Afterglow> AFTERGLOWS = new ArrayList<>();
   private static final List<CombatFx.Spark> SPARKS = new ArrayList<>();
   private static final List<CombatFx.Mote> MOTES = new ArrayList<>();
   private static final Int2LongOpenHashMap SHIELDS = new Int2LongOpenHashMap();
   private static final IntOpenHashSet FALLEN = new IntOpenHashSet();
   private static final Random RANDOM = new Random();
   private static int sweep;

   private CombatFx() {
   }

   private static float seconds(long start, long now) {
      return (float)(now - start) / 1.0E9F;
   }

   private static float clamp(float v) {
      return Math.max(0.0F, Math.min(1.0F, v));
   }

   private static float easeOut(float t) {
      float f = 1.0F - clamp(t);
      return 1.0F - f * f * f;
   }

   public static void onDamage(EntityDamageS2CPacket packet) {
      MinecraftClient mc = MinecraftClient.getInstance();
      if (mc.player != null && mc.world != null) {
         int me = mc.player.getId();
         int attacker = packet.sourceCauseId() >= 0 ? packet.sourceCauseId() : packet.sourceDirectId();
         TargetHud.onDamage(packet.entityId(), attacker);
         if (packet.entityId() != me && (packet.sourceCauseId() == me || packet.sourceDirectId() == me)) {
            if (mc.world.getEntityById(packet.entityId()) instanceof LivingEntity target) {
               ripple(mc, target);
            }
         }
      }
   }

   private static void ripple(MinecraftClient mc, LivingEntity target) {
      long now = System.nanoTime();
      Vec3d center = target.getEntityPos().add(0.0, target.getHeight() * 0.62, 0.0);
      Vec3d eye = mc.player.getEyePos();
      Vec3d toward = eye.subtract(center);
      Vec3d flat = new Vec3d(toward.x, 0.0, toward.z);
      Vec3d facing = flat.lengthSquared() < 1.0E-6 ? Vec3d.ZERO : flat.normalize().multiply(target.getWidth() * 0.55);
      Vec3d hit = center.add(facing).add(0.0, Math.max(-0.25, Math.min(0.25, toward.y * 0.08)), 0.0);
      if (RIPPLES.size() >= 24) {
         RIPPLES.remove(0);
      }

      Vec3d base = target.getEntityPos();
      RIPPLES.add(new CombatFx.Ripple(target.getId(), hit.x - base.x, hit.y - base.y, hit.z - base.z, hit.x, hit.y, hit.z, now));
      Vec3d out = toward.lengthSquared() < 1.0E-6 ? new Vec3d(0.0, 0.0, 1.0) : toward.normalize();

      for (int i = 0; i < 9; i++) {
         if (SPARKS.size() >= 300) {
            SPARKS.remove(0);
         }

         double speed = 1.6 + RANDOM.nextDouble() * 2.2;
         double vx = out.x * 0.9 + RANDOM.nextGaussian() * 0.75;
         double vy = 0.35 + RANDOM.nextDouble() * 1.1;
         double vz = out.z * 0.9 + RANDOM.nextGaussian() * 0.75;
         double length = Math.sqrt(vx * vx + vy * vy + vz * vz);
         SPARKS.add(
            new CombatFx.Spark(
               hit.x,
               hit.y,
               hit.z,
               vx / length * speed,
               vy / length * speed,
               vz / length * speed,
               now,
               0.38F + RANDOM.nextFloat() * 0.3F,
               0.028F + RANDOM.nextFloat() * 0.03F,
               RANDOM.nextFloat()
            )
         );
      }
   }

   public static void onSound(PlaySoundS2CPacket packet) {
      MinecraftClient mc = MinecraftClient.getInstance();
      if (mc.world != null && mc.player != null && packet.getSound().matchesKey(SoundEvents.ITEM_SHIELD_BREAK.registryKey())) {
         PlayerEntity closest = null;
         double best = 6.25;

         for (AbstractClientPlayerEntity player : mc.world.getPlayers()) {
            if (player != mc.player) {
               double d = player.squaredDistanceTo(packet.getX(), packet.getY(), packet.getZ());
               if (d < best) {
                  best = d;
                  closest = player;
               }
            }
         }

         if (closest != null) {
            long now = System.nanoTime();
            SHIELDS.put(closest.getId(), now);
            if (CRACKS.size() >= 8) {
               CRACKS.remove(0);
            }

            CRACKS.add(new CombatFx.Crack(closest.getId(), now, crackLines(new Random(now))));
         }
      }
   }

   private static float[][] crackLines(Random random) {
      List<float[]> lines = new ArrayList<>();
      int branches = 8 + random.nextInt(3);

      for (int b = 0; b < branches; b++) {
         double angle = (b + random.nextDouble() * 0.6) / branches * Math.PI * 2.0;
         float x = 0.0F;
         float y = 0.0F;
         float length = 0.07F + random.nextFloat() * 0.035F;
         int steps = 3 + random.nextInt(2);

         for (int s = 0; s < steps; s++) {
            angle += (random.nextDouble() - 0.5) * 0.9;
            float nx = x + (float)Math.cos(angle) * length;
            float ny = y + (float)Math.sin(angle) * length;
            lines.add(new float[]{x, y, nx, ny, (float)s / steps});
            if (s == 1 && random.nextFloat() < 0.55F) {
               double fork = angle + (random.nextBoolean() ? 0.7 : -0.7);
               lines.add(new float[]{nx, ny, nx + (float)Math.cos(fork) * length * 0.8F, ny + (float)Math.sin(fork) * length * 0.8F, 0.6F});
            }

            x = nx;
            y = ny;
            length *= 0.86F;
         }
      }

      return lines.toArray(new float[0][]);
   }

   public static float shieldRemaining(int entity) {
      return !SHIELDS.containsKey(entity) ? -1.0F : 5.0F - seconds(SHIELDS.get(entity), System.nanoTime());
   }

   public static IntOpenHashSet shieldEntities() {
      return new IntOpenHashSet(SHIELDS.keySet());
   }

   public static void tick(MinecraftClient mc) {
      if (mc.world != null && mc.player != null) {
         long now = System.nanoTime();

         for (AbstractClientPlayerEntity player : mc.world.getPlayers()) {
            if (player != mc.player) {
               boolean dead = player.isDead() || player.getHealth() <= 0.0F;
               if (dead && FALLEN.add(player.getId())) {
                  afterglow(player, now);
               } else if (!dead && player.age > 2) {
                  FALLEN.remove(player.getId());
               }
            }
         }

         if (++sweep % 100 == 0) {
            IntIterator it = FALLEN.iterator();

            while (it.hasNext()) {
               if (mc.world.getEntityById(it.nextInt()) == null) {
                  it.remove();
               }
            }

            ObjectIterator<Entry> itx = SHIELDS.int2LongEntrySet().fastIterator();

            while (itx.hasNext()) {
               Entry entry = (Entry)itx.next();
               if (seconds(entry.getLongValue(), now) > 6.0F || mc.world.getEntityById(entry.getIntKey()) == null) {
                  itx.remove();
               }
            }
         }
      }
   }

   private static void afterglow(PlayerEntity player, long now) {
      if (AFTERGLOWS.size() >= 6) {
         AFTERGLOWS.remove(0);
      }

      float width = player.getWidth();
      float height = Math.max(0.6F, player.getHeight());
      AFTERGLOWS.add(new CombatFx.Afterglow(player.getX(), player.getY(), player.getZ(), width, height, now));

      for (int i = 0; i < 90; i++) {
         if (MOTES.size() >= 600) {
            MOTES.remove(0);
         }

         float level = RANDOM.nextFloat();
         long delay = (long)((1.0F - level) * 4.2E8F);
         double angle = RANDOM.nextDouble() * Math.PI * 2.0;
         double spread = Math.sqrt(RANDOM.nextDouble()) * width * 0.55;
         double x = player.getX() + Math.cos(angle) * spread;
         double z = player.getZ() + Math.sin(angle) * spread;
         double swirl = 0.12 + RANDOM.nextDouble() * 0.25;
         MOTES.add(
            new CombatFx.Mote(
               x,
               player.getY() + level * height,
               z,
               Math.cos(angle + (Math.PI / 2)) * swirl,
               0.45 + RANDOM.nextDouble() * 0.9,
               Math.sin(angle + (Math.PI / 2)) * swirl,
               now + delay,
               1.3F + RANDOM.nextFloat() * 1.1F,
               0.03F + RANDOM.nextFloat() * 0.045F,
               RANDOM.nextFloat(),
               RANDOM.nextFloat() * 6.28F
            )
         );
      }
   }

   public static boolean dissolves(LivingEntityRenderState state) {
      return state.entityType == EntityType.PLAYER && state.deathTime > 0.0F;
   }

   public static void dissolve(LivingEntityRenderState state, MatrixStack matrices) {
      if (dissolves(state)) {
         float p = clamp((state.deathTime - 1.0F) / 9.0F);
         float shrink = 1.0F - p * p * (3.0F - 2.0F * p);
         float middle = state.height * 0.5F;
         matrices.translate(0.0F, middle + p * 0.35F, 0.0F);
         matrices.scale(shrink, shrink, shrink);
         matrices.translate(0.0F, -middle, 0.0F);
      }
   }

   public static void clear() {
      RIPPLES.clear();
      CRACKS.clear();
      AFTERGLOWS.clear();
      SPARKS.clear();
      MOTES.clear();
      SHIELDS.clear();
      FALLEN.clear();
   }

   public static void render(Render3D renderer, float tickDelta) {
      MinecraftClient mc = MinecraftClient.getInstance();
      if (mc.world != null) {
         if (!RIPPLES.isEmpty() || !CRACKS.isEmpty() || !AFTERGLOWS.isEmpty() || !SPARKS.isEmpty() || !MOTES.isEmpty()) {
            long now = System.nanoTime();
            renderer.setDepthTest(true);
            afterglows(renderer, now);
            motes(renderer, now);
            renderer.setDepthTest(false);
            ripples(renderer, mc, now, tickDelta);
            sparks(renderer, now);
            cracks(renderer, mc, now, tickDelta);
            renderer.setLineWidth(2.0F);
            renderer.setDepthTest(false);
         }
      }
   }

   private static void ripples(Render3D renderer, MinecraftClient mc, long now, float tickDelta) {
      Iterator<CombatFx.Ripple> it = RIPPLES.iterator();

      while (it.hasNext()) {
         CombatFx.Ripple ripple = it.next();
         float age = seconds(ripple.start(), now);
         if (age > 0.62F) {
            it.remove();
         } else {
            double x = ripple.x();
            double y = ripple.y();
            double z = ripple.z();
            Entity entity = mc.world.getEntityById(ripple.entity());
            if (entity != null) {
               Vec3d base = entity.getLerpedPos(tickDelta);
               x = base.x + ripple.dx();
               y = base.y + ripple.dy();
               z = base.z + ripple.dz();
            }

            float flash = clamp(1.0F - age / 0.16F);
            if (flash > 0.0F) {
               renderer.billboardGlow(x, y, z, 0.2 + 0.25 * (1.0F - flash), WHITE.withAlpha(Math.round(235.0F * flash)), LILAC.withAlpha(0), 14);
            }

            wave(renderer, x, y, z, age / 0.48F, 1.0F);
            wave(renderer, x, y, z, (age - 0.09F) / 0.5F, 0.55F);
         }
      }
   }

   private static void wave(Render3D renderer, double x, double y, double z, float t, float strength) {
      if (!(t <= 0.0F) && !(t >= 1.0F)) {
         float grow = easeOut(t);
         double radius = 0.1 + 1.05 * grow;
         double thick = 0.035 + 0.13 * (1.0F - t);
         float fade = (float)Math.pow(1.0F - t, 1.4) * strength;
         band(
            renderer,
            x,
            y,
            z,
            Math.max(0.0, radius - thick * 2.2),
            radius - thick * 0.25,
            VIOLET.withAlpha(0).packed(),
            VIOLET.withAlpha(Math.round(120.0F * fade)).packed(),
            48
         );
         band(
            renderer,
            x,
            y,
            z,
            radius - thick * 0.25,
            radius,
            VIOLET.withAlpha(Math.round(120.0F * fade)).packed(),
            WHITE.withAlpha(Math.round(250.0F * fade)).packed(),
            48
         );
         band(renderer, x, y, z, radius, radius + thick * 0.55, WHITE.withAlpha(Math.round(250.0F * fade)).packed(), LILAC.withAlpha(0).packed(), 48);
      }
   }

   private static void band(Render3D renderer, double cx, double cy, double cz, double inner, double outer, int innerColor, int outerColor, int segments) {
      if (!(outer <= inner)) {
         double[] axes = renderer.billboardBasis();
         Vec3d camera = renderer.cameraPos();
         float ox = (float)(cx - camera.x);
         float oy = (float)(cy - camera.y);
         float oz = (float)(cz - camera.z);
         int ci = renderer.tint(innerColor);
         int co = renderer.tint(outerColor);
         if (ci >>> 24 != 0 || co >>> 24 != 0) {
            VertexConsumer buffer = renderer.relativeQuads();
            double step = (Math.PI * 2) / segments;

            for (int i = 0; i < segments; i++) {
               double c0 = Math.cos(i * step);
               double s0 = Math.sin(i * step);
               double c1 = Math.cos((i + 1) * step);
               double s1 = Math.sin((i + 1) * step);
               corner(buffer, ox, oy, oz, axes, c0 * inner, s0 * inner, ci);
               corner(buffer, ox, oy, oz, axes, c0 * outer, s0 * outer, co);
               corner(buffer, ox, oy, oz, axes, c1 * outer, s1 * outer, co);
               corner(buffer, ox, oy, oz, axes, c1 * inner, s1 * inner, ci);
            }
         }
      }
   }

   private static void corner(VertexConsumer buffer, float ox, float oy, float oz, double[] axes, double u, double v, int color) {
      buffer.vertex((float)(ox + axes[0] * u + axes[3] * v), (float)(oy + axes[1] * u + axes[4] * v), (float)(oz + axes[2] * u + axes[5] * v)).color(color);
   }

   private static void sparks(Render3D renderer, long now) {
      Iterator<CombatFx.Spark> it = SPARKS.iterator();

      while (it.hasNext()) {
         CombatFx.Spark spark = it.next();
         float age = seconds(spark.start(), now);
         float t = age / spark.life();
         if (t >= 1.0F) {
            it.remove();
         } else {
            double drag = (1.0 - Math.exp(-5.5 * age)) / 5.5;
            double x = spark.x() + spark.vx() * drag;
            double y = spark.y() + spark.vy() * drag - 0.9 * age * age;
            double z = spark.z() + spark.vz() * drag;
            float fade = (1.0F - t) * (1.0F - t);
            Color core = WHITE.lerp(LILAC, spark.white() * 0.6);
            renderer.billboardGlow(x, y, z, spark.size() * (1.4F - t * 0.6F), core.withAlpha(Math.round(255.0F * fade)), PINK.withAlpha(0), 8);
         }
      }
   }

   private static void cracks(Render3D renderer, MinecraftClient mc, long now, float tickDelta) {
      Iterator<CombatFx.Crack> it = CRACKS.iterator();

      while (it.hasNext()) {
         CombatFx.Crack crack = it.next();
         float age = seconds(crack.start(), now);
         if (!(age > 0.8F) && mc.world.getEntityById(crack.entity()) instanceof LivingEntity target) {
            Vec3d base = target.getLerpedPos(tickDelta);
            Vec3d center = base.add(0.0, target.getHeight() * 0.6, 0.0);
            Vec3d toward = renderer.cameraPos().subtract(center);
            if (toward.lengthSquared() > 1.0E-6) {
               center = center.add(toward.normalize().multiply(target.getWidth() * 0.6 + 0.08));
            }

            double[] axes = renderer.billboardBasis();
            float reveal = easeOut(age / 0.14F);
            float fade = age < 0.3F ? 1.0F : clamp(1.0F - (age - 0.3F) / 0.5F);
            float scale = 2.6F;
            float ring = easeOut(age / 0.34F);
            renderer.setLineWidth(1.4F);
            renderer.billboardRing(center.x, center.y, center.z, 0.26 + 0.2 * ring, WHITE.withAlpha(Math.round(220.0F * (1.0F - ring) * fade)), 48);

            for (int pass = 0; pass < 2; pass++) {
               renderer.setLineWidth(pass == 0 ? 5.0F : 1.5F);
               Color color = pass == 0 ? VIOLET.withAlpha(Math.round(110.0F * fade)) : WHITE.withAlpha(Math.round(245.0F * fade));

               for (float[] line : crack.lines()) {
                  float local = clamp((reveal - line[4] * 0.6F) / 0.4F);
                  if (!(local <= 0.0F)) {
                     float ex = line[0] + (line[2] - line[0]) * local;
                     float ey = line[1] + (line[3] - line[1]) * local;
                     renderer.line(
                        center.x + (axes[0] * line[0] + axes[3] * line[1]) * scale,
                        center.y + (axes[1] * line[0] + axes[4] * line[1]) * scale,
                        center.z + (axes[2] * line[0] + axes[5] * line[1]) * scale,
                        center.x + (axes[0] * ex + axes[3] * ey) * scale,
                        center.y + (axes[1] * ex + axes[4] * ey) * scale,
                        center.z + (axes[2] * ex + axes[5] * ey) * scale,
                        color
                     );
                  }
               }
            }

            renderer.billboardGlow(
               center.x, center.y, center.z, 0.16, WHITE.withAlpha(Math.round(200.0F * fade * (1.0F - reveal * 0.6F))), VIOLET.withAlpha(0), 12
            );
         } else {
            it.remove();
         }
      }
   }

   private static void afterglows(Render3D renderer, long now) {
      Iterator<CombatFx.Afterglow> it = AFTERGLOWS.iterator();

      while (it.hasNext()) {
         CombatFx.Afterglow glow = it.next();
         float age = seconds(glow.start(), now);
         if (age > 2.6F) {
            it.remove();
         } else {
            float beam = age < 0.15F ? age / 0.15F : (age < 0.9F ? 1.0F : clamp(1.0F - (age - 0.9F) / 1.5F));
            double top = glow.y() + 46.0F * easeOut(age / 0.45F);
            renderer.beam(glow.x(), glow.z(), glow.y(), top, 0.16, VIOLET.withAlpha(Math.round(235.0F * beam)), 1.0);
            float t = age / 1.35F;
            if (t < 1.0F) {
               double radius = 0.4 + 3.1 * easeOut(t);
               double width = 0.26 * (1.0F - t) + 0.06;
               int alpha = Math.round(230.0F * (float)Math.pow(1.0F - t, 1.4));
               double y = glow.y() + 0.03;
               renderer.disc(glow.x(), y, glow.z(), Math.max(0.0, radius - width), radius, ROSE.withAlpha(0), ROSE.withAlpha(alpha), 64);
               renderer.disc(glow.x(), y, glow.z(), radius, radius + width * 0.45, ROSE.withAlpha(alpha), PINK.withAlpha(0), 64);
            }

            float burst = clamp(1.0F - age / 0.35F);
            if (burst > 0.0F) {
               renderer.billboardGlow(
                  glow.x(),
                  glow.y() + glow.height() * 0.55,
                  glow.z(),
                  0.9 + 0.5 * (1.0F - burst),
                  PINK.withAlpha(Math.round(150.0F * burst)),
                  VIOLET.withAlpha(0),
                  20
               );
            }
         }
      }
   }

   private static void motes(Render3D renderer, long now) {
      Iterator<CombatFx.Mote> it = MOTES.iterator();

      while (it.hasNext()) {
         CombatFx.Mote mote = it.next();
         float age = seconds(mote.start(), now);
         if (!(age < 0.0F)) {
            float t = age / mote.life();
            if (t >= 1.0F) {
               it.remove();
            } else {
               double sway = Math.sin(age * 2.6 + mote.phase()) * 0.06;
               double x = mote.x() + mote.vx() * age + sway;
               double y = mote.y() + mote.vy() * age + 0.18 * age * age;
               double z = mote.z() + mote.vz() * age - sway;
               float in = clamp(age / 0.12F);
               float twinkle = 0.7F + 0.3F * (float)Math.sin(age * 11.0F + mote.phase() * 3.0F);
               float fade = in * (1.0F - t) * twinkle;
               Color core = PINK.lerp(WHITE, mote.white());
               renderer.billboardGlow(x, y, z, mote.size() * (1.0F + 0.4F * (1.0F - t)), core.withAlpha(Math.round(255.0F * fade)), ROSE.withAlpha(0), 8);
            }
         }
      }
   }

   private record Afterglow(double x, double y, double z, float width, float height, long start) {
   }

   private record Crack(int entity, long start, float[][] lines) {
   }

   private record Mote(double x, double y, double z, double vx, double vy, double vz, long start, float life, float size, float white, float phase) {
   }

   private record Ripple(int entity, double dx, double dy, double dz, double x, double y, double z, long start) {
   }

   private record Spark(double x, double y, double z, double vx, double vy, double vz, long start, float life, float size, float white) {
   }
}
