package com.nexonclient.mixin;

import com.nexonclient.modules.combat.AntiTrapModule;
import java.util.function.Predicate;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.render.GameRenderer;
import net.minecraft.entity.Entity;
import net.minecraft.entity.decoration.ArmorStandEntity;
import net.minecraft.entity.projectile.ProjectileUtil;
import net.minecraft.predicate.entity.EntityPredicates;
import net.minecraft.util.hit.EntityHitResult;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.hit.HitResult.Type;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({GameRenderer.class})
public class AntiTrapArmorStandMixin {
   @Inject(
      method = {"updateCrosshairTarget(F)V"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void nexon$passthroughArmorStands(float tickProgress, CallbackInfo ci) {
      if (AntiTrapModule.isActive()) {
         MinecraftClient client = MinecraftClient.getInstance();
         if (client.world != null && client.player != null) {
            Entity camera = client.getCameraEntity();
            if (camera != null) {
               HitResult target = client.player.getCrosshairTarget(tickProgress, camera);
               if (isArmorStand(target)) {
                  HitResult replaced = raycastSkippingArmorStands(client.player, camera, tickProgress);
                  if (replaced != null) {
                     target = replaced;
                  }
               }

               client.crosshairTarget = target;
               client.targetedEntity = target instanceof EntityHitResult entityHit ? entityHit.getEntity() : null;
               ci.cancel();
            }
         }
      }
   }

   private static boolean isArmorStand(HitResult hit) {
      return hit instanceof EntityHitResult entityHit && entityHit.getEntity() instanceof ArmorStandEntity;
   }

   private static HitResult raycastSkippingArmorStands(ClientPlayerEntity player, Entity camera, float tickProgress) {
      double blockRange = player.getBlockInteractionRange();
      double entityRange = player.getEntityInteractionRange();
      double maxRange = Math.max(blockRange, entityRange);
      Vec3d start = camera.getCameraPosVec(tickProgress);
      Vec3d rotation = camera.getRotationVec(tickProgress);
      HitResult blockHit = camera.raycast(maxRange, tickProgress, false);
      double blockSq = blockHit.getType() == Type.MISS ? MathHelper.square(maxRange) : blockHit.getPos().squaredDistanceTo(start);
      Vec3d end = start.add(rotation.multiply(maxRange));
      Box box = camera.getBoundingBox().stretch(rotation.multiply(maxRange)).expand(1.0);
      Predicate<Entity> predicate = EntityPredicates.CAN_HIT.and(entity -> !(entity instanceof ArmorStandEntity));
      EntityHitResult entityHit = ProjectileUtil.raycast(camera, start, end, box, predicate, MathHelper.square(maxRange));
      return (HitResult)(entityHit != null && entityHit.getPos().squaredDistanceTo(start) < blockSq ? entityHit : blockHit);
   }
}
