package dev.sober.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import dev.sober.SoberClient;
import dev.sober.modules.Freecam;
import dev.sober.modules.MotionBlur;
import dev.sober.modules.Zoom;
import dev.sober.render.Render3D;
import dev.sober.sky.ItemAuraRenderer;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.option.Perspective;
import net.minecraft.client.render.Camera;
import net.minecraft.client.render.GameRenderer;
import net.minecraft.client.util.Pool;
import net.minecraft.client.util.math.MatrixStack;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.At.Shift;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(GameRenderer.class)
public abstract class GameRendererMixin {
   @Shadow
   @Final
   private Pool pool;

   @Inject(method = "render", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/render/WorldRenderer;drawEntityOutlinesFramebuffer()V", shift = Shift.AFTER), require = 0)
   private void sober$motionBlur(CallbackInfo ci) {
      MotionBlur.apply(this.pool);
   }

   @Inject(
      method = "renderHand",
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/render/item/HeldItemRenderer;renderItem(FLnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/command/OrderedRenderCommandQueue;Lnet/minecraft/client/network/ClientPlayerEntity;I)V",
         shift = Shift.AFTER
      )
   )
   private void sober$handSubmitted(CallbackInfo ci) {
      ItemAuraRenderer.onHandSubmitted(MinecraftClient.getInstance().player);
   }

   @Inject(method = "getFov", at = @At("RETURN"), cancellable = true, require = 0)
   private void sober$zoom(Camera camera, float tickProgress, boolean changingFov, CallbackInfoReturnable<Float> cir) {
      if (changingFov) {
         Zoom zoom = SoberClient.MODULES.get(Zoom.class);
         if (zoom != null) {
            double divisor = zoom.fovDivisor();
            if (divisor > 1.0001) {
               cir.setReturnValue((float)(cir.getReturnValueF() / divisor));
            }
         }
      }
   }

   @WrapOperation(method = "renderHand", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/option/Perspective;isFirstPerson()Z"), require = 0)
   private boolean sober$freecamHands(Perspective perspective, Operation<Boolean> original) {
      if ((Boolean)original.call(new Object[]{perspective})) {
         return true;
      }

      Freecam freecam = SoberClient.MODULES.get(Freecam.class);
      return freecam != null && freecam.showsHands();
   }

   @WrapOperation(
      method = "renderWorld",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/client/render/GameRenderer;bobView(Lnet/minecraft/client/util/math/MatrixStack;F)V"),
      require = 0
   )
   private void sober$steadyTracers(GameRenderer renderer, MatrixStack matrices, float tickProgress, Operation<Void> original) {
      if (!Render3D.tracersActive()) {
         original.call(new Object[]{renderer, matrices, tickProgress});
      }
   }
}
