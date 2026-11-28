package com.nexonclient.combat;

import com.nexonclient.mixin.ClientPlayerAccessor;
import com.nexonclient.modules.misc.SchematicBuilderModule;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.HitResult.Type;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.RaycastContext;
import net.minecraft.world.RaycastContext.FluidHandling;
import net.minecraft.world.RaycastContext.ShapeType;

public final class LegitAim {
   private static final Direction[] FACES = new Direction[]{Direction.UP, Direction.NORTH, Direction.SOUTH, Direction.EAST, Direction.WEST};

   private LegitAim() {
   }

   public static boolean serverSees(ClientPlayerEntity p) {
      ClientPlayerAccessor a = (ClientPlayerAccessor)p;
      return Math.abs(MathHelper.wrapDegrees(p.getYaw() - a.legion$sentYaw())) < 0.5F && Math.abs(p.getPitch() - a.legion$sentPitch()) < 0.5F;
   }

   public static boolean busy(MinecraftClient mc, ClientPlayerEntity p) {
      return Rotations.cameraBusy() || SchematicBuilderModule.drivingPlayer() || mc.currentScreen != null;
   }

   public static BlockHitResult crosshairOn(MinecraftClient mc, BlockPos pos) {
      return mc.crosshairTarget instanceof BlockHitResult b && b.getType() == Type.BLOCK && b.getBlockPos().equals(pos) ? b : null;
   }

   public static Vec3d visibleFacePoint(MinecraftClient mc, ClientPlayerEntity p, BlockPos pos, double reach, float fovDeg) {
      Vec3d eye = p.getEyePos();
      Vec3d best = null;
      float bestAngle = Float.MAX_VALUE;

      for (Direction d : FACES) {
         double nx = d.getOffsetX();
         double ny = d.getOffsetY();
         double nz = d.getOffsetZ();
         double cx = pos.getX() + 0.5 + nx * 0.5;
         double cy = pos.getY() + 0.5 + ny * 0.5;
         double cz = pos.getZ() + 0.5 + nz * 0.5;
         if (!((eye.x - cx) * nx + (eye.y - cy) * ny + (eye.z - cz) * nz <= 0.05)) {
            for (int i = -1; i <= 1; i++) {
               for (int j = -1; j <= 1; j++) {
                  double u = i * 0.3;
                  double v = j * 0.3;
                  double qx = cx + (nx == 0.0 ? u : 0.0);
                  double qy = cy + (ny == 0.0 ? (nx == 0.0 ? v : u) : 0.0);
                  double qz = cz + (nz == 0.0 ? v : 0.0);
                  Vec3d q = new Vec3d(qx, qy, qz);
                  if (!(eye.distanceTo(q) > reach)) {
                     float angle = Rotations.lookAngle(q);
                     if (!(angle > fovDeg / 2.0F) && !(angle >= bestAngle) && hitsBlock(mc, p, eye, q, pos)) {
                        best = q;
                        bestAngle = angle;
                     }
                  }
               }
            }
         }
      }

      return best;
   }

   public static boolean hitsBlock(MinecraftClient mc, ClientPlayerEntity p, Vec3d eye, Vec3d q, BlockPos pos) {
      Vec3d dir = q.subtract(eye);
      double len = Math.sqrt(dir.lengthSquared());
      if (len < 1.0E-6) {
         return false;
      } else {
         Vec3d end = q.add(dir.multiply(0.05 / len));
         BlockHitResult hit = mc.world.raycast(new RaycastContext(eye, end, ShapeType.OUTLINE, FluidHandling.NONE, p));
         return hit.getType() == Type.BLOCK && hit.getBlockPos().equals(pos);
      }
   }

   public static Vec3d nearestOnBox(ClientPlayerEntity p, Box box) {
      Vec3d eye = p.getEyePos();
      Vec3d look = p.getRotationVec(1.0F);
      Vec3d c = box.getCenter();
      double t = Math.max(0.0, Math.min(6.0, c.subtract(eye).dotProduct(look)));
      Vec3d q = eye.add(look.multiply(t));
      double in = 0.2;
      return new Vec3d(
         MathHelper.clamp(q.x, box.minX + in, box.maxX - in),
         MathHelper.clamp(q.y, box.minY + in, box.maxY - in),
         MathHelper.clamp(q.z, box.minZ + in, box.maxZ - in)
      );
   }
}
