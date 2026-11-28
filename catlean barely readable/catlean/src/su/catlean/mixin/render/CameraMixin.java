package su.catlean.mixin.render;

import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.client.Camera;
import net.minecraft.client.DeltaTracker;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArgs;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import org.spongepowered.asm.mixin.injection.invoke.arg.Args;
import su.catlean.event.events.player.FreecamStateEvent;
import su.catlean.event.events.render.BasicProjectionMatrixEvent;
import su.catlean.event.events.render.CameraOffsetEvent;
import su.catlean.event.events.render.SetupTerrainEvent;

@Mixin({Camera.class})
public abstract class CameraMixin {
   @Shadow
   private boolean detached;

   public CameraMixin() {
   }

   @Shadow
   protected abstract float getMaxZoom(float var1);

   @Shadow
   public abstract float getFov();

   @ModifyArgs(
      method = {"alignWithEntity"},
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/Camera;move(FFF)V",
         ordinal = 0
      )
   )
   private void modifyCameraDistance(Args var1) {
      if (CameraOffsetEvent.INSTANCE.call()) {
         var1.set(0, -this.getMaxZoom(CameraOffsetEvent.INSTANCE.getOffset()));
      }
   }

   @Inject(
      method = {"getMaxZoom"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void onClipToSpace(float var1, CallbackInfoReturnable<Float> var2) {
      if (CameraOffsetEvent.INSTANCE.call()) {
         var2.setReturnValue(CameraOffsetEvent.INSTANCE.getOffset());
      }
   }

   @Inject(
      method = {"update"},
      at = {@At("RETURN")}
   )
   private void updateHook(DeltaTracker var1, CallbackInfo var2) {
      if (SetupTerrainEvent.INSTANCE.call()) {
         this.detached = true;
      }
   }

   @Inject(
      method = {"extractRenderState"},
      at = {@At("RETURN")}
   )
   private void getBasicProjectionMatrixHook(CameraRenderState var1, float var2, CallbackInfo var3) {
      BasicProjectionMatrixEvent.INSTANCE.setFov(this.getFov());
      if (BasicProjectionMatrixEvent.INSTANCE.call()) {
         float f = BasicProjectionMatrixEvent.INSTANCE.getZoom();
         float f1 = BasicProjectionMatrixEvent.INSTANCE.getZoomX();
         float f2 = BasicProjectionMatrixEvent.INSTANCE.getZoomY();
         float f3 = BasicProjectionMatrixEvent.INSTANCE.getFov();
         var1.projectionMatrix.identity();
         if (f != 1.0F) {
            var1.projectionMatrix.translate(f1, -f2, 0.0F);
            var1.projectionMatrix.scale(f, f, 1.0F);
         }

         var1.projectionMatrix
            .perspective(
               f3 * (float) (Math.PI / 180.0),
               BasicProjectionMatrixEvent.INSTANCE.getRatio(),
               var1.depthFar,
               0.05F,
               RenderSystem.getDevice().getDeviceInfo().isZZeroToOne()
            );
      }
   }

   @ModifyArgs(
      method = {"alignWithEntity"},
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/Camera;setRotation(FF)V"
      )
   )
   private void setRotationHook(Args var1) {
      if (FreecamStateEvent.INSTANCE.call()) {
         var1.setAll(new Object[]{FreecamStateEvent.INSTANCE.getYaw(), FreecamStateEvent.INSTANCE.getPitch()});
      }
   }

   @ModifyArgs(
      method = {"alignWithEntity"},
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/Camera;setPosition(DDD)V"
      )
   )
   private void setPosHook(Args var1) {
      if (FreecamStateEvent.INSTANCE.call()) {
         var1.setAll(new Object[]{FreecamStateEvent.INSTANCE.getX(), FreecamStateEvent.INSTANCE.getY(), FreecamStateEvent.INSTANCE.getZ()});
      }
   }
}
