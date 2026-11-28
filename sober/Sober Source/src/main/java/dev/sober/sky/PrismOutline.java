package dev.sober.sky;

import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderPipeline.Snippet;
import com.mojang.blaze3d.platform.DepthTestFunction;
import java.util.List;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.RenderSetup;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.RenderSetup.Builder;
import net.minecraft.client.render.VertexConsumerProvider.Immediate;
import net.minecraft.client.render.state.OutlineRenderState;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.client.util.math.MatrixStack.Entry;
import net.minecraft.util.Identifier;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.HitResult.Type;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.Direction.Axis;
import net.minecraft.util.shape.VoxelShape;

public final class PrismOutline {
   private static final Vec3d X_AXIS = new Vec3d(1.0, 0.0, 0.0);
   private static final Vec3d Y_AXIS = new Vec3d(0.0, 1.0, 0.0);
   private static final Vec3d Z_AXIS = new Vec3d(0.0, 0.0, 1.0);
   private static final double[] SHADE = new double[]{0.72, 0.96, 1.0, 0.84, 0.57, 0.43, 0.5, 0.63};
   private static final double GLOW = 0.55;
   private static final double OPACITY = 0.95;
   private static final double DETAIL = 1.0;
   private static final double SPACING = 0.04;
   private static final RenderLayer MATERIAL = layer("prism_material", false);
   private static final RenderLayer LIGHT = layer("prism_light", true);
   private static PrismOutline.Selection current;
   private static PrismOutline.Selection previous;
   private static Object world;
   private static long lastFrame;
   private static double time;

   private PrismOutline() {
   }

   private static RenderLayer layer(String name, boolean light) {
      RenderPipeline pipeline = RenderPipeline.builder(new Snippet[]{RenderPipelines.POSITION_COLOR_SNIPPET})
         .withLocation(Identifier.of("sober", "pipeline/" + name))
         .withBlend(light ? BlendFunction.LIGHTNING : BlendFunction.TRANSLUCENT)
         .withDepthTestFunction(DepthTestFunction.LEQUAL_DEPTH_TEST)
         .withDepthWrite(false)
         .withCull(false)
         .build();
      Builder setup = RenderSetup.builder(pipeline);
      if (!light) {
         setup.translucent();
      }

      return RenderLayer.of("sober_" + name, setup.build());
   }

   public static void render(
      VertexConsumerProvider consumers, MatrixStack matrices, OutlineRenderState outline, Vec3d camera, int primary, int accent, double thickness, double speed
   ) {
      MinecraftClient mc = MinecraftClient.getInstance();
      BlockHitResult hit = mc.crosshairTarget instanceof BlockHitResult block && block.getType() == Type.BLOCK ? block : null;
      track(outline, hit, mc.world, System.nanoTime(), speed);
      if (current != null || previous != null) {
         int first = 0xFF000000 | primary;
         int second = 0xFF000000 | accent;
         draw(consumers, matrices, camera, MATERIAL, false, first, second, thickness);
         draw(consumers, matrices, camera, LIGHT, true, first, second, thickness);
      }
   }

   private static void track(OutlineRenderState outline, BlockHitResult hit, Object level, long now, double speed) {
      if (world != level) {
         previous = null;
         current = null;
         lastFrame = 0L;
         time = 0.0;
         world = level;
      }

      double dt = lastFrame == 0L ? 0.016666666666666666 : Math.clamp((now - lastFrame) / 1.0E9, 0.0, 0.1);
      lastFrame = now;
      boolean animate = speed > 0.0;
      if (animate) {
         time += dt * speed;
      }

      if (outline != null && !outline.shape().isEmpty()) {
         if (current == null || !current.pos.equals(outline.pos())) {
            PrismOutline.Selection reuse = previous != null && previous.pos.equals(outline.pos()) ? previous : null;
            previous = current;
            current = reuse == null ? new PrismOutline.Selection(outline) : reuse;
         }

         current.update(outline, hit);
         current.progress = animate ? Math.min(1.0, current.progress + dt / 0.2) : 1.0;
      } else if (current != null) {
         previous = current;
         current = null;
      }

      if (previous != null) {
         previous.progress = animate ? Math.max(0.0, previous.progress - dt / 0.16) : 0.0;
         if (previous.progress <= 0.0) {
            previous = null;
         }
      }
   }

   private static void draw(
      VertexConsumerProvider consumers, MatrixStack matrices, Vec3d camera, RenderLayer layer, boolean light, int first, int second, double thickness
   ) {
      VertexConsumer buffer = consumers.getBuffer(layer);
      selection(buffer, matrices, camera, previous, light, first, second, thickness);
      selection(buffer, matrices, camera, current, light, first, second, thickness);
      if (consumers instanceof Immediate immediate) {
         immediate.draw(layer);
      }
   }

   private static void selection(
      VertexConsumer buffer, MatrixStack matrices, Vec3d camera, PrismOutline.Selection selection, boolean light, int first, int second, double thickness
   ) {
      if (selection != null && !(selection.progress <= 0.001)) {
         double eased = selection.eased();
         double spacing = 0.04 + (1.0 - eased) * 0.14;
         float alpha = (float)(eased * 0.95 * 0.96);
         if (light) {
            alpha *= 0.55F;
         }

         matrices.push();

         try {
            BlockPos pos = selection.pos;
            matrices.translate(pos.getX() - camera.x, pos.getY() - camera.y, pos.getZ() - camera.z);
            PrismOutline.Mesh mesh = new PrismOutline.Mesh(buffer, matrices.peek(), light, alpha, camera.subtract(pos.getX(), pos.getY(), pos.getZ()));
            Box box = selection.box;
            double thick = thickness * 0.0075 * 1.0;
            corners(mesh, box, spacing, thick, 1.0, eased, time, first, second);
            rings(mesh, box, spacing, thick, 1.0, time, first, second);
            faceMarker(mesh, selection, spacing, thick, 1.0, eased, time, first, second);
         } finally {
            matrices.pop();
         }
      }
   }

   private static void corners(PrismOutline.Mesh mesh, Box box, double spacing, double thick, double scale, double eased, double time, int first, int second) {
      double size = 0.24;
      double lx = Math.min(box.getLengthX() * 0.32, size * scale) * (0.55 + eased * 0.45);
      double ly = Math.min(box.getLengthY() * 0.32, size * scale) * (0.55 + eased * 0.45);
      double lz = Math.min(box.getLengthZ() * 0.32, size * scale) * (0.55 + eased * 0.45);
      thick = Math.min(thick, (Math.min(box.getLengthX(), Math.min(box.getLengthY(), box.getLengthZ())) + spacing * 2.0) * 0.17);

      for (int i = 0; i < 2; i++) {
         for (int j = 0; j < 2; j++) {
            for (int k = 0; k < 2; k++) {
               int sx = i == 0 ? 1 : -1;
               int sy = j == 0 ? 1 : -1;
               int sz = k == 0 ? 1 : -1;
               Vec3d corner = new Vec3d(
                  i == 0 ? box.minX - spacing : box.maxX + spacing,
                  j == 0 ? box.minY - spacing : box.maxY + spacing,
                  k == 0 ? box.minZ - spacing : box.maxZ + spacing
               );
               int color = lerp(first, second, (i + j + k) / 4.0F);
               Vec3d[] ends = new Vec3d[]{corner.add(sx * lx, 0.0, 0.0), corner.add(0.0, sy * ly, 0.0), corner.add(0.0, 0.0, sz * lz)};

               for (Vec3d end : ends) {
                  mesh.beam(corner, end, thick, color, false);
                  Vec3d offset = new Vec3d(-sx, -sy, -sz).normalize().multiply(thick * 0.9);
                  mesh.beam(corner.lerp(end, 0.18).add(offset), corner.lerp(end, 0.86).add(offset), thick * 0.22, second, true);
                  mesh.beam(corner.lerp(end, 0.88), end, thick * 1.12, lighten(second, 0.3F), true);
               }

               mesh.crystal(corner, Y_AXIS, X_AXIS, Z_AXIS, thick * 1.9, thick * 3.4, Math.PI / 4, second);
            }
         }
      }
   }

   private static void rings(PrismOutline.Mesh mesh, Box box, double spacing, double thick, double scale, double time, int first, int second) {
      double rx = (box.getLengthX() * 0.5 + spacing) * Math.sqrt(2.0);
      double rz = (box.getLengthZ() * 0.5 + spacing) * Math.sqrt(2.0);
      Vec3d center = box.getCenter().add(0.0, 0.21 * box.getLengthY(), 0.0);
      Vec3d a = new Vec3d(1.0, 0.07, 0.0).normalize();
      Vec3d b = a.crossProduct(Y_AXIS).normalize();
      double angle = time * 0.55;

      for (int k = 0; k < 4; k++) {
         double start = angle + k * (Math.PI * 2) / 4.0;
         mesh.arc(center, a, b, rx, rz, thick * 0.7, thick * 0.48, start, 1.1938052083641213, first);
         mesh.arc(center, a, b, rx, rz, thick * 0.23, thick * 0.68, start, 0.2827433388230814, lighten(second, 0.25F));
      }

      for (int k = 0; k < 2; k++) {
         Vec3d spark = ellipse(center, a, b, rx, rz, angle + k * (Math.PI * 2) / 2.0);
         mesh.crystal(spark, Y_AXIS, X_AXIS, Z_AXIS, 0.023 * scale, 0.056 * scale, -time + k, second);
      }
   }

   private static void faceMarker(
      PrismOutline.Mesh mesh, PrismOutline.Selection selection, double spacing, double thick, double scale, double eased, double time, int first, int second
   ) {
      Box face = selection.faceBox;
      Direction side = selection.face;
      Vec3d normal = new Vec3d(side.getOffsetX(), side.getOffsetY(), side.getOffsetZ());
      Vec3d u = side.getAxis() == Axis.Y ? X_AXIS : normal.crossProduct(Y_AXIS).normalize();
      Vec3d v = normal.crossProduct(u).normalize();
      double half = extent(face, normal) * 0.5;
      double width = extent(face, u);
      double height = extent(face, v);
      Vec3d center = face.getCenter().add(normal.multiply(half + 0.012 + spacing * 0.18));
      double radius = Math.min(Math.min(width, height) * 0.32, 0.235 * scale) * (1.12 - 0.12 * eased);
      double tube = Math.min(thick * 0.52, radius * 0.13);
      double spin = time * 0.72;

      for (int k = 0; k < 3; k++) {
         mesh.arc(center, u, v, radius, radius, tube, tube * 0.72, spin + k * (Math.PI * 2) / 3.0, 1.5079644737231006, first);
         mesh.arc(
            center.add(normal.multiply(0.012)),
            u,
            v,
            radius * 0.74,
            radius * 0.74,
            tube * 0.55,
            tube * 0.45,
            -spin * 1.3 + k * (Math.PI * 2) / 3.0,
            1.0681415022205298,
            second
         );
      }

      for (int k = 0; k < 12; k++) {
         double angle = k * (Math.PI * 2) / 12.0;
         Vec3d direction = u.multiply(Math.cos(angle)).add(v.multiply(Math.sin(angle)));
         double length = radius * (k % 3 == 0 ? 1.24 : 1.14);
         mesh.beam(
            center.add(direction.multiply(radius * 1.05)), center.add(direction.multiply(length)), tube * 0.27, k % 3 == 0 ? second : darken(first, 0.2F), true
         );
      }

      double size = radius * 0.14;
      mesh.crystal(center.add(normal.multiply(0.014)), normal, u, v, size, size * 0.65, Math.PI / 4, lighten(second, 0.25F));
   }

   private static double extent(Box box, Vec3d axis) {
      return Math.abs(axis.x) * box.getLengthX() + Math.abs(axis.y) * box.getLengthY() + Math.abs(axis.z) * box.getLengthZ();
   }

   static Vec3d ellipse(Vec3d center, Vec3d a, Vec3d b, double ra, double rb, double angle) {
      return center.add(a.multiply(Math.cos(angle) * ra)).add(b.multiply(Math.sin(angle) * rb));
   }

   private static int withAlpha(int color, float alpha) {
      return color & 16777215 | (int)(Math.clamp(alpha, 0.0F, 1.0F) * 255.0F + 0.5F) << 24;
   }

   private static int lerp(int a, int b, float t) {
      t = Math.clamp(t, 0.0F, 1.0F);
      int aa = a >>> 24;
      int ar = a >> 16 & 0xFF;
      int ag = a >> 8 & 0xFF;
      int ab = a & 0xFF;
      int ba = b >>> 24;
      int br = b >> 16 & 0xFF;
      int bg = b >> 8 & 0xFF;
      int bb = b & 0xFF;
      return ((int)(aa + (ba - aa) * t) & 0xFF) << 24
         | ((int)(ar + (br - ar) * t) & 0xFF) << 16
         | ((int)(ag + (bg - ag) * t) & 0xFF) << 8
         | (int)(ab + (bb - ab) * t) & 0xFF;
   }

   private static int lighten(int color, float amount) {
      return lerp(color, color & 0xFF000000 | 16777215, amount);
   }

   private static int darken(int color, float amount) {
      return lerp(color, color & 0xFF000000, amount);
   }

   private record Mesh(VertexConsumer buffer, Entry entry, boolean light, float alpha, Vec3d camera) {
      private void vertex(Vec3d pos, int color, float a) {
         this.buffer.vertex(this.entry, (float)pos.x, (float)pos.y, (float)pos.z).color(PrismOutline.withAlpha(color, a * this.alpha));
      }

      private void quad(Vec3d a, Vec3d b, Vec3d c, Vec3d d, int color, float alpha) {
         this.vertex(a, color, alpha);
         this.vertex(b, color, alpha);
         this.vertex(c, color, alpha);
         this.vertex(d, color, alpha);
      }

      private void fade(Vec3d a, Vec3d b, Vec3d c, Vec3d d, int color, float inner, float outer) {
         this.vertex(a, color, inner);
         this.vertex(b, color, outer);
         this.vertex(c, color, outer);
         this.vertex(d, color, inner);
      }

      void beam(Vec3d from, Vec3d to, double radius, int color, boolean glows) {
         if (!this.light || glows) {
            Vec3d direction = to.subtract(from);
            if (!(direction.lengthSquared() < 1.0E-10) && !(radius < 1.0E-4)) {
               direction = direction.normalize();
               Vec3d u = direction.crossProduct(Math.abs(direction.y) > 0.9 ? PrismOutline.X_AXIS : PrismOutline.Y_AXIS).normalize();
               Vec3d v = direction.crossProduct(u).normalize();
               if (this.light) {
                  Vec3d side = direction.crossProduct(this.camera.subtract(from.lerp(to, 0.5)));
                  side = (side.lengthSquared() < 1.0E-9 ? u : side.normalize()).multiply(radius * 4.0 + 0.005);
                  this.fade(from, from.add(side), to.add(side), to, color, 0.22F, 0.0F);
                  this.fade(to, to.subtract(side), from.subtract(side), from, color, 0.22F, 0.0F);
               } else {
                  this.tube(from, to, u, v, radius, color, 1.0F, !glows);
               }
            }
         }
      }

      private void tube(Vec3d from, Vec3d to, Vec3d u, Vec3d v, double radius, int color, float alpha, boolean shaded) {
         for (int i = 0; i < 8; i++) {
            Vec3d a = u.multiply(Math.cos(i * (Math.PI * 2) / 8.0) * radius).add(v.multiply(Math.sin(i * (Math.PI * 2) / 8.0) * radius));
            Vec3d b = u.multiply(Math.cos((i + 1) * (Math.PI * 2) / 8.0) * radius).add(v.multiply(Math.sin((i + 1) * (Math.PI * 2) / 8.0) * radius));
            int shade = shaded ? PrismOutline.darken(color, (float)(1.0 - PrismOutline.SHADE[i])) : color;
            this.quad(from.add(a), from.add(b), to.add(b), to.add(a), shade, alpha);
            if (!this.light) {
               this.quad(from, from, from.add(b), from.add(a), shade, alpha);
               this.quad(to, to, to.add(a), to.add(b), shade, alpha);
            }
         }
      }

      void crystal(Vec3d center, Vec3d axis, Vec3d u, Vec3d v, double radius, double height, double angle, int color) {
         if (this.light) {
            for (int i = 0; i < 16; i++) {
               Vec3d a = PrismOutline.ellipse(center, u, v, radius * 3.0, radius * 3.0, i * (Math.PI * 2) / 16.0);
               Vec3d b = PrismOutline.ellipse(center, u, v, radius * 3.0, radius * 3.0, (i + 1) * (Math.PI * 2) / 16.0);
               this.fade(center, a, b, center, color, 0.26F, 0.0F);
            }
         } else {
            Vec3d top = center.add(axis.multiply(height));
            Vec3d bottom = center.subtract(axis.multiply(height));

            for (int i = 0; i < 4; i++) {
               Vec3d a = PrismOutline.ellipse(center, u, v, radius, radius, angle + i * (Math.PI * 2) / 4.0);
               Vec3d b = PrismOutline.ellipse(center, u, v, radius, radius, angle + (i + 1) * (Math.PI * 2) / 4.0);
               this.quad(top, top, a, b, PrismOutline.lighten(PrismOutline.darken(color, i * 0.12F), 0.12F), 1.0F);
               this.quad(bottom, bottom, b, a, PrismOutline.darken(color, 0.2F + i * 0.1F), 1.0F);
            }
         }
      }

      void arc(Vec3d center, Vec3d a, Vec3d b, double ra, double rb, double tubeWidth, double tubeHeight, double start, double span, int color) {
         Vec3d normal = a.crossProduct(b).normalize();
         int segments = Math.max(3, (int)Math.ceil(Math.abs(span) / (Math.PI * 2) * 96.0));

         for (int s = 0; s < segments; s++) {
            double t0 = start + span * s / segments;
            double t1 = start + span * (s + 1) / segments;
            Vec3d p0 = PrismOutline.ellipse(center, a, b, ra, rb, t0);
            Vec3d p1 = PrismOutline.ellipse(center, a, b, ra, rb, t1);
            Vec3d d0 = a.multiply(Math.cos(t0)).add(b.multiply(Math.sin(t0)));
            Vec3d d1 = a.multiply(Math.cos(t1)).add(b.multiply(Math.sin(t1)));
            if (this.light) {
               double w = tubeWidth * 5.0 + 0.008;
               this.fade(p0, p0.add(d0.multiply(w)), p1.add(d1.multiply(w)), p1, color, 0.2F, 0.0F);
               this.fade(p1, p1.subtract(d1.multiply(w)), p0.subtract(d0.multiply(w)), p0, color, 0.2F, 0.0F);
            } else {
               for (int i = 0; i < 8; i++) {
                  double c0 = i * (Math.PI * 2) / 8.0;
                  double c1 = (i + 1) * (Math.PI * 2) / 8.0;
                  Vec3d q0 = p0.add(d0.multiply(Math.cos(c0) * tubeWidth)).add(normal.multiply(Math.sin(c0) * tubeHeight));
                  Vec3d q1 = p0.add(d0.multiply(Math.cos(c1) * tubeWidth)).add(normal.multiply(Math.sin(c1) * tubeHeight));
                  Vec3d q2 = p1.add(d1.multiply(Math.cos(c0) * tubeWidth)).add(normal.multiply(Math.sin(c0) * tubeHeight));
                  Vec3d q3 = p1.add(d1.multiply(Math.cos(c1) * tubeWidth)).add(normal.multiply(Math.sin(c1) * tubeHeight));
                  int shade = PrismOutline.darken(color, (float)(1.0 - PrismOutline.SHADE[i]));
                  this.quad(q0, q1, q3, q2, shade, 1.0F);
                  if (s == 0) {
                     this.quad(p0, p0, q1, q0, shade, 1.0F);
                  }

                  if (s == segments - 1) {
                     this.quad(p1, p1, q2, q3, shade, 1.0F);
                  }
               }
            }
         }
      }
   }

   private static final class Selection {
      final BlockPos pos;
      private VoxelShape shape;
      private List<Box> boxes;
      Box box;
      Box faceBox;
      Direction face = Direction.UP;
      double progress;

      Selection(OutlineRenderState outline) {
         this.pos = outline.pos().toImmutable();
         this.update(outline, null);
      }

      double eased() {
         return 1.0 - Math.pow(1.0 - this.progress, 3.0);
      }

      void update(OutlineRenderState outline, BlockHitResult hit) {
         if (this.shape != outline.shape()) {
            this.shape = outline.shape();
            this.boxes = this.shape.getBoundingBoxes();
            this.box = this.shape.getBoundingBox();
            this.faceBox = this.box;
         }

         if (hit != null && hit.getBlockPos().equals(this.pos)) {
            this.face = hit.getSide();
            Vec3d local = hit.getPos().subtract(this.pos.getX(), this.pos.getY(), this.pos.getZ());
            double best = Double.POSITIVE_INFINITY;

            for (Box part : this.boxes) {
               double x = Math.clamp(local.x, part.minX, part.maxX);
               double y = Math.clamp(local.y, part.minY, part.maxY);
               double z = Math.clamp(local.z, part.minZ, part.maxZ);
               switch (this.face) {
                  case DOWN:
                     y = part.minY;
                     break;
                  case UP:
                     y = part.maxY;
                     break;
                  case NORTH:
                     z = part.minZ;
                     break;
                  case SOUTH:
                     z = part.maxZ;
                     break;
                  case WEST:
                     x = part.minX;
                     break;
                  case EAST:
                     x = part.maxX;
               }

               double distance = local.squaredDistanceTo(x, y, z);
               if (distance < best) {
                  best = distance;
                  this.faceBox = part;
               }
            }
         }
      }
   }
}
