package com.nexonclient.combat;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.decoration.ArmorStandEntity;
import net.minecraft.entity.mob.Monster;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.hit.HitResult.Type;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.RaycastContext;
import net.minecraft.world.RaycastContext.FluidHandling;
import net.minecraft.world.RaycastContext.ShapeType;

public final class Targets {
   private Targets() {
   }

   public static List<LivingEntity> find(Targets.Filter f, String sortBy) {
      MinecraftClient mc = MinecraftClient.getInstance();
      ClientPlayerEntity me = mc.player;
      List<LivingEntity> out = new ArrayList<>();
      if (me != null && mc.world != null) {
         Vec3d eye = me.getEyePos();

         for (Entity e : mc.world.getEntities()) {
            if (e instanceof LivingEntity l
               && e != me
               && l.isAlive()
               && !(l.getHealth() <= 0.0F)
               && !(e instanceof ArmorStandEntity)
               && (f.invisibles() || !e.isInvisible())
               && !(e instanceof PlayerEntity p ? !f.players() || p.isSpectator() || p.isCreative() : (e instanceof Monster ? !f.hostiles() : !f.passives()))) {
               Vec3d point = aimPoint(l);
               if (!(eye.distanceTo(point) > f.range())
                  && (!(f.fov() < 360.0F) || !(Rotations.angleTo(point) > f.fov() / 2.0F))
                  && (f.throughWalls() || canSee(eye, point))) {
                  out.add(l);
               }
            }
         }
         Comparator<LivingEntity> order = switch (sortBy) {
            case "Health" -> Comparator.comparingDouble(LivingEntity::getHealth);
            case "Angle" -> Comparator.comparingDouble(lx -> Rotations.angleTo(aimPoint(lx)));
            default -> Comparator.comparingDouble(lx -> eye.squaredDistanceTo(aimPoint(lx)));
         };
         out.sort(order);
         return out;
      } else {
         return out;
      }
   }

   public static Vec3d aimPoint(LivingEntity e) {
      ClientPlayerEntity me = MinecraftClient.getInstance().player;
      Box b = e.getBoundingBox();
      if (me == null) {
         return b.getCenter();
      } else {
         Vec3d eye = me.getEyePos();
         double inset = 0.1;
         double x = MathHelper.clamp(eye.x, b.minX + inset, b.maxX - inset);
         double y = MathHelper.clamp(eye.y, b.minY + b.getLengthY() * 0.25, b.maxY - 0.15);
         double z = MathHelper.clamp(eye.z, b.minZ + inset, b.maxZ - inset);
         return new Vec3d(x, y, z);
      }
   }

   public static boolean canSee(Vec3d from, Vec3d to) {
      MinecraftClient mc = MinecraftClient.getInstance();
      if (mc.world != null && mc.player != null) {
         HitResult hit = mc.world.raycast(new RaycastContext(from, to, ShapeType.COLLIDER, FluidHandling.NONE, mc.player));
         return hit.getType() == Type.MISS;
      } else {
         return false;
      }
   }

   public static boolean cooldownReady(float threshold) {
      ClientPlayerEntity me = MinecraftClient.getInstance().player;
      return me != null && me.getAttackCooldownProgress(0.5F) >= threshold;
   }

   public record Filter(double range, boolean players, boolean hostiles, boolean passives, boolean throughWalls, float fov, boolean invisibles) {
   }
}
