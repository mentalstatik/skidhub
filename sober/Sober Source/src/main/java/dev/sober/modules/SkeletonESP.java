package dev.sober.modules;

import dev.sober.SoberClient;
import dev.sober.module.Category;
import dev.sober.module.Module;
import dev.sober.render.BoneMesh;
import dev.sober.render.Color;
import dev.sober.render.Render3D;
import dev.sober.setting.BoolSetting;
import dev.sober.setting.ColorSetting;
import dev.sober.setting.EnumSetting;
import dev.sober.setting.IntSetting;
import dev.sober.setting.Setting;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.model.ModelPart;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.entity.model.PlayerEntityModel;
import net.minecraft.client.render.entity.state.PlayerEntityRenderState;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import org.joml.Matrix4f;

public class SkeletonESP extends Module {
   private static final double PIXEL = 0.05859375;
   private final Setting<SkeletonESP.Mode> mode = this.add(
      new EnumSetting<>(
         "Mode",
         "X-Ray shows a glowing 3D skeleton inside every player, on top of their normal skin. Bones draws simple bone lines through walls. Both shows both.",
         SkeletonESP.Mode.Skin
      )
   );
   private final Setting<Color> color = this.add(new ColorSetting("Color", "Color of the bones and the X-ray body.", new Color(170, 140, 255, 255)));
   private final Setting<Boolean> distanceColor = this.add(new BoolSetting("Distance Color", "Close players turn red, far ones stay in your color.", false));
   private final Setting<Integer> width = this.add(new IntSetting("Line Width", "Thickness of the bones in pixels.", 2, 1, 6));
   private final Setting<Boolean> body = this.add(new BoolSetting("X-Ray Body", "A see-through blue body around the bones, like an X-ray picture.", true));
   private final Setting<Boolean> glow = this.add(new BoolSetting("Glow", "Soft light around the bones and joints.", true));
   private final Setting<Boolean> joints = this.add(new BoolSetting("Joints", "Small dots on shoulders, hips, hands and feet.", true));
   private final Setting<Boolean> self = this.add(
      new BoolSetting("Self", "Also shows your own skeleton when you see yourself in third person (F5) or with Freecam.", true)
   );
   private final Setting<Boolean> throughWalls = this.add(new BoolSetting("Through Walls", "Bones are visible through blocks.", true));
   private final Setting<Boolean> invisible = this.add(
      new BoolSetting("Invisible Players", "Also shows the bones of players with an invisibility effect or potion.", true)
   );
   private static final Map<Integer, SkeletonESP.Capture> CAPTURES = new HashMap<>();
   private static BoneMesh[] meshes;

   public static void capture(PlayerEntityModel model, PlayerEntityRenderState state, MatrixStack matrices) {
      SkeletonESP module = SoberClient.MODULES.get(SkeletonESP.class);
      if (module != null && module.isActive() && module.mode.get() != SkeletonESP.Mode.Bones) {
         MinecraftClient client = MinecraftClient.getInstance();
         if (client.player == null || state.id != client.player.getId() || module.self.get()) {
            ModelPart[] parts = new ModelPart[]{model.head, model.body, model.rightArm, model.leftArm, model.rightLeg, model.leftLeg};
            Matrix4f[] out = new Matrix4f[parts.length];

            for (int i = 0; i < parts.length; i++) {
               if (parts[i].visible) {
                  matrices.push();
                  parts[i].applyTransform(matrices);
                  matrices.scale(0.0625F, 0.0625F, 0.0625F);
                  out[i] = new Matrix4f(matrices.peek().getPositionMatrix());
                  matrices.pop();
               }
            }

            CAPTURES.put(state.id, new SkeletonESP.Capture(out));
         }
      }
   }

   @Override
   public void onDisable() {
      CAPTURES.clear();
   }

   private static int mixColor(int a, int b, float t) {
      t = Math.max(0.0F, Math.min(1.0F, t));
      int r = Math.round((a >> 16 & 0xFF) + ((b >> 16 & 0xFF) - (a >> 16 & 0xFF)) * t);
      int g = Math.round((a >> 8 & 0xFF) + ((b >> 8 & 0xFF) - (a >> 8 & 0xFF)) * t);
      int bl = Math.round((a & 0xFF) + ((b & 0xFF) - (a & 0xFF)) * t);
      return r << 16 | g << 8 | bl;
   }

   private void drawXray(Render3D renderer) {
      if (!CAPTURES.isEmpty()) {
         if (meshes == null) {
            meshes = BoneMesh.skeleton();
         }

         int base = this.color.get().packed() & 16777215;
         int core = mixColor(base, 16777215, 0.9F);
         int edge = mixColor(base, 16777215, 0.35F);
         int dark = 1709606;
         float fade = (renderer.tint(-1) >>> 24) / 255.0F;
         renderer.setDepthTest(false);
         Vec3d camera = renderer.cameraPos();

         for (SkeletonESP.Capture capture : CAPTURES.values()) {
            float[][] glows = new float[][]{{0.0F, -4.6F}, {1.0F, 3.5F}, {1.0F, 10.2F}};

            for (float[] spot : glows) {
               Matrix4f m = capture.parts()[(int)spot[0]];
               if (m != null) {
                  float x = m.m10() * spot[1] + m.m30();
                  float y = m.m11() * spot[1] + m.m31();
                  float z = m.m12() * spot[1] + m.m32();
                  Color center = Color.fromPacked(0xFF000000 | base);
                  renderer.billboardGlow(
                     camera.x + x,
                     camera.y + y,
                     camera.z + z,
                     spot[0] == 0.0F ? 0.55 : 0.62,
                     center.withAlpha(Math.round(70.0F * fade)),
                     center.withAlpha(0),
                     20
                  );
               }
            }

            Matrix4f root = capture.parts()[1] != null ? capture.parts()[1] : capture.parts()[0];
            if (root == null || !(root.m30() * root.m30() + root.m31() * root.m31() + root.m32() * root.m32() > 9216.0F)) {
               drawCapture(renderer.relativeQuads(), capture, core, edge, dark, base, fade);
            }
         }
      }
   }

   private static void drawCapture(VertexConsumer buffer, SkeletonESP.Capture capture, int core, int edge, int dark, int base, float fade) {
      int total = 0;

      for (int i = 0; i < meshes.length; i++) {
         if (capture.parts()[i] != null) {
            total += meshes[i].quads;
         }
      }

      if (total != 0) {
         float[] pos = new float[total * 12];
         float[] nor = new float[total * 12];
         byte[] kind = new byte[total];
         float[] scale = new float[total];
         int q = 0;

         for (int i = 0; i < meshes.length; i++) {
            Matrix4f m = capture.parts()[i];
            if (m != null) {
               BoneMesh mesh = meshes[i];
               float s = (float)Math.sqrt(m.m00() * m.m00() + m.m01() * m.m01() + m.m02() * m.m02());

               for (int k = 0; k < mesh.quads; q++) {
                  kind[q] = mesh.kinds[k];
                  scale[q] = s;

                  for (int v = 0; v < 4; v++) {
                     int o = k * 12 + v * 3;
                     int d = q * 12 + v * 3;
                     float x = mesh.positions[o];
                     float y = mesh.positions[o + 1];
                     float z = mesh.positions[o + 2];
                     pos[d] = m.m00() * x + m.m10() * y + m.m20() * z + m.m30();
                     pos[d + 1] = m.m01() * x + m.m11() * y + m.m21() * z + m.m31();
                     pos[d + 2] = m.m02() * x + m.m12() * y + m.m22() * z + m.m32();
                     float nx = mesh.normals[o];
                     float ny = mesh.normals[o + 1];
                     float nz = mesh.normals[o + 2];
                     float tx = m.m00() * nx + m.m10() * ny + m.m20() * nz;
                     float ty = m.m01() * nx + m.m11() * ny + m.m21() * nz;
                     float tz = m.m02() * nx + m.m12() * ny + m.m22() * nz;
                     float l = (float)Math.sqrt(tx * tx + ty * ty + tz * tz);
                     if (l < 1.0E-6F) {
                        l = 1.0F;
                     }

                     nor[d] = tx / l;
                     nor[d + 1] = ty / l;
                     nor[d + 2] = tz / l;
                  }

                  k++;
               }
            }
         }

         int[] passes = new int[]{Math.round(18.0F * fade), Math.round(34.0F * fade)};
         float[] grow = new float[]{1.35F, 0.6F};

         for (int pass = 0; pass < 2; pass++) {
            int glowColor = passes[pass] << 24 | base;

            for (int i = 0; i < total; i++) {
               if (kind[i] == 0) {
                  float g = grow[pass] * scale[i];

                  for (int v = 0; v < 4; v++) {
                     int d = i * 12 + v * 3;
                     buffer.vertex(pos[d] + nor[d] * g, pos[d + 1] + nor[d + 1] * g, pos[d + 2] + nor[d + 2] * g).color(glowColor);
                  }
               }
            }
         }

         long[] order = new long[total];

         for (int i = 0; i < total; i++) {
            int d = i * 12;
            float cx = (pos[d] + pos[d + 3] + pos[d + 6] + pos[d + 9]) * 0.25F;
            float cy = (pos[d + 1] + pos[d + 4] + pos[d + 7] + pos[d + 10]) * 0.25F;
            float cz = (pos[d + 2] + pos[d + 5] + pos[d + 8] + pos[d + 11]) * 0.25F;
            long depth = Math.min(34359738367L, (long)((cx * cx + cy * cy + cz * cz) * 4096.0F));
            order[i] = depth << 22 | i;
         }

         Arrays.sort(order);
         int alpha = Math.round(255.0F * fade) << 24;

         for (int o = total - 1; o >= 0; o--) {
            int i = (int)(order[o] & 4194303L);

            for (int v = 0; v < 4; v++) {
               int d = i * 12 + v * 3;
               float px = pos[d];
               float py = pos[d + 1];
               float pz = pos[d + 2];
               float l = (float)Math.sqrt(px * px + py * py + pz * pz);
               float facing = l < 1.0E-5F ? 1.0F : Math.abs(nor[d] * px + nor[d + 1] * py + nor[d + 2] * pz) / l;
               int rgb = kind[i] == 1
                  ? mixColor(dark, mixColor(dark, base, 0.3F), facing * 0.6F)
                  : mixColor(edge, core, (float)(Math.sqrt(facing) * Math.sqrt(Math.sqrt(facing))));
               buffer.vertex(px, py, pz).color(alpha | rgb);
            }
         }
      }
   }

   private boolean lines() {
      return this.mode.get() != SkeletonESP.Mode.Skin;
   }

   public SkeletonESP() {
      super("Player Xray", "Shows the glowing skeleton inside every player like an X-ray, through their skin and through walls.", Category.BASE_FINDING);
      this.distanceColor.visible(this::lines);
      this.width.visible(this::lines);
      this.body.visible(this::lines);
      this.glow.visible(this::lines);
      this.joints.visible(this::lines);
      this.throughWalls.visible(this::lines);
   }

   private static double[] pitchX(double x, double y, double z, double angle, double py, double pz) {
      double dy = y - py;
      double dz = z - pz;
      double c = Math.cos(angle);
      double s = Math.sin(angle);
      return new double[]{x, py + dy * c - dz * s, pz + dy * s + dz * c};
   }

   @Override
   public void onRender(Render3D renderer) {
      if (this.mode.get() != SkeletonESP.Mode.Bones) {
         this.drawXray(renderer);
      }

      CAPTURES.clear();
      if (mc.world != null && mc.player != null && this.lines()) {
         float delta = mc.getRenderTickCounter().getTickProgress(true);
         renderer.setDepthTest(!this.throughWalls.get());
         boolean selfVisible = this.self.get() && (!mc.options.getPerspective().isFirstPerson() || mc.getCameraEntity() != mc.player);

         for (PlayerEntity player : mc.world.getPlayers()) {
            if (player == mc.player ? selfVisible : !player.isInvisible() || player.isGlowing() || this.invisible.get()) {
               Color c = this.color.get();
               if (this.distanceColor.get()) {
                  double t = Math.min(1.0, Math.sqrt(player.squaredDistanceTo(mc.player)) / 48.0);
                  c = new Color(255, 70, 90, c.a()).lerp(c, t);
               }

               this.drawSkeleton(renderer, player, delta, c);
            }
         }

         renderer.setLineWidth(1.0F);
         renderer.setDepthTest(false);
      }
   }

   private void drawSkeleton(Render3D renderer, PlayerEntity player, float delta, Color c) {
      float bodyYaw = MathHelper.lerpAngleDegrees(delta, player.lastBodyYaw, player.bodyYaw);
      float headYaw = MathHelper.lerpAngleDegrees(delta, player.lastHeadYaw, player.headYaw);
      float pitch = player.getLerpedPitch(delta);
      double yaw = Math.toRadians(bodyYaw);
      Vec3d origin = player.getLerpedPos(delta);
      SkeletonESP.Frame frame = new SkeletonESP.Frame(origin, -Math.cos(yaw), -Math.sin(yaw), -Math.sin(yaw), Math.cos(yaw));
      float progress = player.limbAnimator.getAnimationProgress(delta);
      float amplitude = Math.min(1.0F, player.limbAnimator.getAmplitude(delta));
      double rightLeg = MathHelper.cos(progress * 0.6662F) * 1.4F * amplitude;
      double leftLeg = MathHelper.cos(progress * 0.6662F + (float) Math.PI) * 1.4F * amplitude;
      double rightArm = MathHelper.cos(progress * 0.6662F + (float) Math.PI) * amplitude;
      double leftArm = MathHelper.cos(progress * 0.6662F) * amplitude;
      float swing = player.getHandSwingProgress(delta);
      if (swing > 0.0F) {
         rightArm -= MathHelper.sin(swing * (float) Math.PI) * 1.3;
      }

      boolean sneaking = player.isInSneakingPose();
      double lean = sneaking ? 0.5 : 0.0;
      double hipY = sneaking ? 9.6 : 12.0;
      double hipZ = sneaking ? -3.2 : 0.0;
      if (sneaking) {
         rightArm += 0.4;
         leftArm += 0.4;
      }

      boolean flat = player.isGliding() || player.isInSwimmingPose();
      double tilt = flat ? Math.toRadians(90.0F + pitch) : 0.0;
      double[][] p = new double[14][];
      double ls = Math.sin(lean);
      double lc = Math.cos(lean);
      double neckY = hipY + 12.0 * lc;
      double neckZ = hipZ + 12.0 * ls;
      p[0] = new double[]{0.0, hipY, hipZ};
      p[1] = new double[]{0.0, neckY, neckZ};
      p[2] = new double[]{5.0, hipY + 10.0 * lc, hipZ + 10.0 * ls};
      p[3] = new double[]{-5.0, hipY + 10.0 * lc, hipZ + 10.0 * ls};
      p[4] = new double[]{6.0, p[2][1] - 10.0 * Math.cos(rightArm), p[2][2] - 10.0 * Math.sin(rightArm)};
      p[5] = new double[]{-6.0, p[3][1] - 10.0 * Math.cos(leftArm), p[3][2] - 10.0 * Math.sin(leftArm)};
      p[6] = new double[]{1.9, hipY, hipZ};
      p[7] = new double[]{-1.9, hipY, hipZ};
      p[8] = new double[]{1.9, hipY - 12.0 * Math.cos(rightLeg), hipZ - 12.0 * Math.sin(rightLeg)};
      p[9] = new double[]{-1.9, hipY - 12.0 * Math.cos(leftLeg), hipZ - 12.0 * Math.sin(leftLeg)};
      if (sneaking) {
         p[8][1] = Math.max(0.0, p[8][1] - 2.4);
         p[9][1] = Math.max(0.0, p[9][1] - 2.4);
      }

      double headTurn = Math.toRadians(MathHelper.wrapDegrees(headYaw - bodyYaw));
      double headPitch = Math.toRadians(pitch);
      double hx = Math.sin(headTurn) * Math.cos(headPitch);
      double hy = -Math.sin(headPitch);
      double hz = Math.cos(headTurn) * Math.cos(headPitch);
      double[] headCenter = new double[]{p[1][0], p[1][1] + 4.4, p[1][2]};
      p[10] = headCenter;
      p[11] = new double[]{headCenter[0] + hx * 5.5, headCenter[1] + hy * 5.5, headCenter[2] + hz * 5.5};
      if (tilt != 0.0) {
         for (int i = 0; i < 12; i++) {
            p[i] = pitchX(p[i][0], p[i][1], p[i][2], tilt, 6.0, 0.0);
         }
      }

      Vec3d[] w = new Vec3d[12];

      for (int i = 0; i < 12; i++) {
         w[i] = frame.at(p[i][0], p[i][1], p[i][2]);
      }

      if (flat) {
         Vec3d shift = new Vec3d(0.0, -0.05156250000000001, 0.0);

         for (int i = 0; i < 12; i++) {
            w[i] = w[i].add(shift);
         }
      }

      int[][] bones = new int[][]{{0, 1}, {2, 3}, {2, 4}, {3, 5}, {6, 7}, {6, 8}, {7, 9}, {1, 10}};
      if (this.body.get()) {
         Vec3d camera = renderer.cameraPos();
         double perPixel = Render3D.pixelScale() * Math.max(0.5, camera.distanceTo(w[0].add(w[1]).multiply(0.5)));
         int flesh = 48;
         renderer.setLineWidth((float)Math.min(90.0, Math.max(3.0, 0.46875 / perPixel)));
         line(renderer, w[0], w[1], c.withAlpha(flesh), c.withAlpha(flesh));
         renderer.setLineWidth((float)Math.min(60.0, Math.max(2.0, 0.234375 / perPixel)));

         for (int[] limb : new int[][]{{2, 4}, {3, 5}, {6, 8}, {7, 9}}) {
            line(renderer, w[limb[0]], w[limb[1]], c.withAlpha(flesh), c.withAlpha(flesh));
         }

         renderer.billboardGlow(w[10].x, w[10].y, w[10].z, 0.3046875, c.withAlpha(flesh + 10), c.withAlpha(flesh - 10), 24);
      }

      Color core = c.withAlpha(255);
      Color soft = c.lerp(Color.WHITE, 0.55).withAlpha(255);
      if (this.glow.get()) {
         renderer.setLineWidth(this.width.get().intValue() + 7.0F);

         for (int[] bone : bones) {
            line(renderer, w[bone[0]], w[bone[1]], c.withAlpha(46), c.withAlpha(46));
         }
      }

      renderer.setLineWidth(this.width.get().intValue());

      for (int[] bone : bones) {
         line(renderer, w[bone[0]], w[bone[1]], soft, core);
      }

      double headRadius = 0.26953125;
      if (this.glow.get()) {
         renderer.billboardGlow(w[10].x, w[10].y, w[10].z, headRadius * 2.1, c.withAlpha(70), c.withAlpha(0), 20);
      }

      renderer.billboardRing(w[10].x, w[10].y, w[10].z, headRadius, soft, 20);
      renderer.setLineWidth(Math.max(1.0F, this.width.get().intValue() - 0.5F));
      line(renderer, w[10], w[11], soft, c.withAlpha(0));
      if (this.joints.get()) {
         int[] dots = new int[]{2, 3, 4, 5, 6, 7, 8, 9};

         for (int i : dots) {
            if (this.glow.get()) {
               renderer.billboardGlow(w[i].x, w[i].y, w[i].z, 0.1875, c.withAlpha(110), c.withAlpha(0), 12);
            }

            renderer.billboardGlow(w[i].x, w[i].y, w[i].z, 0.064453125, Color.WHITE, soft.withAlpha(200), 10);
         }
      }
   }

   private static void line(Render3D renderer, Vec3d a, Vec3d b, Color from, Color to) {
      renderer.lineGradient(a.x, a.y, a.z, b.x, b.y, b.z, from, to);
   }

   private record Capture(Matrix4f[] parts) {
   }

   private record Frame(Vec3d origin, double rx, double rz, double fx, double fz) {
      Vec3d at(double x, double y, double z) {
         return new Vec3d(
            this.origin.x + (this.rx * x + this.fx * z) * 0.05859375, this.origin.y + y * 0.05859375, this.origin.z + (this.rz * x + this.fz * z) * 0.05859375
         );
      }
   }

   public enum Mode {
      Skin("X-Ray"),
      Bones("Bones"),
      Both("Both");

      private final String title;

      Mode(String title) {
         this.title = title;
      }

      @Override
      public String toString() {
         return this.title;
      }
   }
}
