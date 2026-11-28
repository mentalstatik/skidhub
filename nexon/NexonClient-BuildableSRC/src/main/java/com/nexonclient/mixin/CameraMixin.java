package com.nexonclient.mixin;

import com.nexonclient.modules.render.FreecamModule;
import com.nexonclient.modules.render.FreelookModule;
import com.nexonclient.schematic.BuildCamera;
import net.minecraft.client.render.Camera;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.BlockPos.Mutable;
import net.minecraft.world.World;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({Camera.class})
public abstract class CameraMixin {
   @Shadow
   private Mutable blockPos;

   @Shadow
   protected abstract void setPos(double var1, double var3, double var5);

   @Shadow
   protected abstract void setRotation(float var1, float var2);

   @Shadow
   protected abstract void moveBy(float var1, float var2, float var3);

   @Shadow
   protected abstract float clipToSpace(float var1);

   @Shadow
   public abstract Vec3d getCameraPos();

   @Inject(
      method = {"update(Lnet/minecraft/world/World;Lnet/minecraft/entity/Entity;ZZF)V"},
      at = {@At("TAIL")}
   )
   private void legion$applyCamera(World area, Entity focusedEntity, boolean thirdPerson, boolean inverseView, float tickProgress, CallbackInfo ci) {
      if (FreecamModule.isActive()) {
         Vec3d pos = FreecamModule.getRenderCameraPos(tickProgress);
         this.setPos(pos.x, pos.y, pos.z);
         this.blockPos.set(MathHelper.floor(pos.x), MathHelper.floor(pos.y), MathHelper.floor(pos.z));
         this.setRotation(FreecamModule.getYaw(), FreecamModule.getPitch());
      } else if (FreelookModule.isActive() && FreelookModule.isCameraMode()) {
         this.legion$orbit(
            focusedEntity, thirdPerson, inverseView, tickProgress, FreelookModule.getYaw(), FreelookModule.getPitch(), FreelookModule.seeThroughWalls()
         );
      } else if (BuildCamera.isActive() && focusedEntity != null) {
         float[] v = BuildCamera.view(focusedEntity.getYaw(tickProgress), focusedEntity.getPitch(tickProgress), tickProgress);
         this.legion$orbit(focusedEntity, thirdPerson, inverseView, tickProgress, v[0], v[1], false);
         if (!thirdPerson) {
            Vec3d at = this.getCameraPos();
            this.setPos(at.x, BuildCamera.steadyY(at.y), at.z);
         }
      } else if (FreelookModule.seeThroughWalls() && thirdPerson && focusedEntity != null) {
         Vec3d eye = focusedEntity.getCameraPosVec(tickProgress);
         this.setPos(eye.x, eye.y, eye.z);
         this.moveBy(-4.0F, 0.0F, 0.0F);
      }
   }

   @Unique
   private void legion$orbit(Entity focusedEntity, boolean thirdPerson, boolean inverseView, float tickProgress, float yaw, float pitch, boolean throughWalls) {
      if (thirdPerson && focusedEntity != null) {
         if (inverseView) {
            this.setRotation(yaw + 180.0F, -pitch);
         } else {
            this.setRotation(yaw, pitch);
         }

         Vec3d eye = focusedEntity.getCameraPosVec(tickProgress);
         this.setPos(eye.x, eye.y, eye.z);
         this.moveBy(throughWalls ? -4.0F : -this.clipToSpace(4.0F), 0.0F, 0.0F);
      } else {
         this.setRotation(yaw, pitch);
      }
   }
}
