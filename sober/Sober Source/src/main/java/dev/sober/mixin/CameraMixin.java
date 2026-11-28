package dev.sober.mixin;

import dev.sober.SoberClient;
import dev.sober.modules.Freecam;
import dev.sober.modules.Freelook;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.Camera;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Camera.class)
public abstract class CameraMixin {
   @Shadow
   private float lastCameraY;
   @Shadow
   private float cameraY;

   @Shadow
   protected abstract void setRotation(float var1, float var2);

   @Shadow
   protected abstract void setPos(Vec3d var1);

   @Shadow
   protected abstract void moveBy(float var1, float var2, float var3);

   @Shadow
   private float clipToSpace(float distance) {
      throw new AssertionError();
   }

   @Inject(method = "update", at = @At("TAIL"))
   private void sober$moveCamera(World area, Entity focusedEntity, boolean thirdPerson, boolean inverseView, float tickProgress, CallbackInfo ci) {
      if (focusedEntity == MinecraftClient.getInstance().player) {
         Freecam freecam = SoberClient.MODULES.get(Freecam.class);
         if (freecam.isActive()) {
            this.setRotation(freecam.yaw(), freecam.pitch());
            this.setPos(freecam.update());
         } else {
            Freelook freelook = SoberClient.MODULES.get(Freelook.class);
            if (freelook.isActive() || freelook.exiting()) {
               this.setRotation(freelook.yaw(), freelook.pitch());
               this.setPos(
                  new Vec3d(
                     MathHelper.lerp(tickProgress, focusedEntity.lastX, focusedEntity.getX()),
                     MathHelper.lerp(tickProgress, focusedEntity.lastY, focusedEntity.getY())
                        + MathHelper.lerp(tickProgress, this.lastCameraY, this.cameraY),
                     MathHelper.lerp(tickProgress, focusedEntity.lastZ, focusedEntity.getZ())
                  )
               );
               float distance = (float)freelook.distance();
               this.moveBy(-(freelook.throughWalls() ? distance : this.clipToSpace(distance)), 0.0F, 0.0F);
            }
         }
      }
   }
}
