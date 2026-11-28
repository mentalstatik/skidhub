package su.catlean.mixin.render;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.EndCrystalRenderer;
import net.minecraft.client.renderer.entity.state.EndCrystalRenderState;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import su.catlean.event.events.render.CrystalRenderEvent;
import su.catlean.event.events.render.CrystalYOffsetEvent;
import su.catlean.event.events.render.SetCrystalScaleEvent;

@Mixin({EndCrystalRenderer.class})
public class EndCrystalRendererMixin {
   public EndCrystalRendererMixin() {
   }

   @Inject(
      method = {"submit(Lnet/minecraft/client/renderer/entity/state/EndCrystalRenderState;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;Lnet/minecraft/client/renderer/state/level/CameraRenderState;)V"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void renderHook(EndCrystalRenderState var1, PoseStack var2, SubmitNodeCollector var3, CameraRenderState var4, CallbackInfo var5) {
      if (CrystalRenderEvent.INSTANCE.call()) {
         var5.cancel();
      }
   }

   @Inject(
      method = {"submit(Lnet/minecraft/client/renderer/entity/state/EndCrystalRenderState;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;Lnet/minecraft/client/renderer/state/level/CameraRenderState;)V"},
      at = {@At(
         value = "INVOKE",
         target = "Lcom/mojang/blaze3d/vertex/PoseStack;scale(FFF)V"
      )}
   )
   private void scaleHook(EndCrystalRenderState var1, PoseStack var2, SubmitNodeCollector var3, CameraRenderState var4, CallbackInfo var5) {
      if (SetCrystalScaleEvent.INSTANCE.call(var1.ageInTicks)) {
         float f = SetCrystalScaleEvent.INSTANCE.getScale();
         var2.scale(f, f, f);
      }
   }

   @Inject(
      method = {"getY"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private static void getYOffsetHook(float var0, CallbackInfoReturnable<Float> var1) {
      if (CrystalYOffsetEvent.INSTANCE.call(var0)) {
         var1.setReturnValue(CrystalYOffsetEvent.INSTANCE.getOffset());
      }
   }
}
