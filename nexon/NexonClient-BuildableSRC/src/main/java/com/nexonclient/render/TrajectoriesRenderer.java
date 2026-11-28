package com.nexonclient.render;

import com.nexonclient.NexonClient;
import com.nexonclient.gui.Ui;
import com.nexonclient.modules.Module;
import com.nexonclient.modules.render.TrajectoriesModule;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderContext;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.projectile.ProjectileEntity;
import net.minecraft.item.Items;
import net.minecraft.registry.tag.FluidTags;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.EntityHitResult;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.hit.HitResult.Type;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.RaycastContext;
import net.minecraft.world.RaycastContext.FluidHandling;
import net.minecraft.world.RaycastContext.ShapeType;
import org.joml.Matrix4f;
import org.joml.Vector3f;

public final class TrajectoriesRenderer {
   public static void render(WorldRenderContext context) {
      TrajectoriesModule module = (TrajectoriesModule)NexonClient.moduleManager.find("Trajectories").orElse((Module)null);
      if (module != null && module.isEnabled()) {
         MinecraftClient client = MinecraftClient.getInstance();
         if (client.world != null && client.player != null) {
            ClientPlayerEntity p = client.player;
            boolean pearl = p.getMainHandStack().isOf(Items.ENDER_PEARL) || module.offhand.get() && p.getOffHandStack().isOf(Items.ENDER_PEARL);
            if (pearl) {
               float tick = client.getRenderTickCounter().getTickProgress(true);
               float yaw = p.getYaw(tick);
               float pitch = p.getPitch(tick);
               double rp = Math.toRadians(pitch);
               double ry = Math.toRadians(yaw);
               Vec3d vel = new Vec3d(-Math.sin(ry) * Math.cos(rp), -Math.sin(rp), Math.cos(ry) * Math.cos(rp)).normalize().multiply(1.5);
               Vec3d pv = p.getVelocity();
               vel = vel.add(pv.x, p.isOnGround() ? 0.0 : pv.y, pv.z);
               Vec3d feet = p.getLerpedPos(tick);
               Vec3d pos = new Vec3d(feet.x, feet.y + p.getStandingEyeHeight() - 0.1, feet.z);
               List<Vec3d> path = new ArrayList<>();
               path.add(pos);
               HitResult landing = null;

               for (int step = 0; step < 400; step++) {
                  boolean water = client.world.getFluidState(BlockPos.ofFloored(pos)).isIn(FluidTags.WATER);
                  vel = vel.add(0.0, -0.03, 0.0).multiply(water ? 0.8 : 0.99);
                  Vec3d next = pos.add(vel);
                  HitResult hit = null;
                  BlockHitResult block = client.world.raycast(new RaycastContext(pos, next, ShapeType.COLLIDER, FluidHandling.NONE, p));
                  if (block.getType() == Type.BLOCK) {
                     next = block.getPos();
                     hit = block;
                  }

                  HitResult entityHit = hitEntity(client, p, pos, next);
                  if (entityHit != null) {
                     hit = entityHit;
                  }

                  if (hit != null) {
                     landing = hit;
                     path.add(hit.getPos());
                     break;
                  }

                  pos = next;
                  path.add(next);
                  if (next.y < client.world.getBottomY() - 16) {
                     break;
                  }
               }

               if (path.size() >= 2) {
                  int color = (module.themeColor.get() ? Ui.ACCENT : module.color.get()) | 0xFF000000;
                  Matrix4f m = Esp3D.matrix(context);
                  VertexConsumer lines = Esp3D.lines(context);
                  VertexConsumer glow = Esp3D.glow(context);
                  Vector3f[] axes = Glow.billboardAxes();
                  double travelled = 0.0;

                  for (int i = 0; i < path.size() - 1; i++) {
                     Vec3d a = path.get(i);
                     Vec3d b = path.get(i + 1);
                     double len = a.distanceTo(b);
                     float fa = (float)Math.min(1.0, Math.max(0.0, travelled - 0.6) / 2.5);
                     float fb = (float)Math.min(1.0, Math.max(0.0, travelled + len - 0.6) / 2.5);
                     travelled += len;
                     if (!(fa <= 0.0F) || !(fb <= 0.0F)) {
                        EspBoxRenderer.tracer(lines, m, a.x, a.y, a.z, b.x, b.y, b.z, alpha(color, 0.9F * (fa + fb) * 0.5F), 1.6F);
                     }
                  }

                  if (landing != null && module.landingMarker.get()) {
                     Vec3d hp = landing.getPos();
                     if (landing instanceof BlockHitResult bh && bh.getSide() == Direction.UP) {
                        Glow.groundDisc(glow, m, hp.x, hp.y + 0.02, hp.z, 0.7, alpha(color, 0.35F), 24);
                        Glow.groundRing(glow, m, hp.x, hp.y + 0.03, hp.z, 0.49, 0.14, alpha(color, 0.95F), 40);
                        Glow.groundRing(glow, m, hp.x, hp.y + 0.031, hp.z, 0.49, 0.03, alpha(-1, 0.7F), 40);
                        return;
                     }

                     Glow.ring(glow, m, hp.x, hp.y, hp.z, 0.38, 0.07, alpha(color, 0.95F), axes);
                     Glow.orb(glow, m, hp.x, hp.y, hp.z, 0.25, alpha(color, 0.5F), axes);
                  }
               }
            }
         }
      }
   }

   private static HitResult hitEntity(MinecraftClient client, PlayerEntity owner, Vec3d a, Vec3d b) {
      Box sweep = new Box(a, b).expand(1.0);
      Entity best = null;
      Vec3d bestPos = null;
      double bestDist = Double.MAX_VALUE;

      for (Entity e : client.world.getOtherEntities(owner, sweep, ex -> !ex.isSpectator() && ex.canHit() && !(ex instanceof ProjectileEntity))) {
         Optional<Vec3d> hit = e.getBoundingBox().expand(0.3).raycast(a, b);
         if (!hit.isEmpty()) {
            double d = a.squaredDistanceTo(hit.get());
            if (d < bestDist) {
               bestDist = d;
               best = e;
               bestPos = hit.get();
            }
         }
      }

      return best == null ? null : new EntityHitResult(best, bestPos);
   }

   private static int alpha(int color, float a) {
      return Math.max(0, Math.min(255, Math.round(a * 255.0F))) << 24 | color & 16777215;
   }
}
