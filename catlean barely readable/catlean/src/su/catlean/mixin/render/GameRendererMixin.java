package su.catlean.mixin.render;

import com.llamalad7.mixinextras.sugar.Local;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.DeltaTracker;
import net.minecraft.client.renderer.GameRenderer;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.minecraft.world.item.ItemStack;
import org.joml.Matrix4f;
import org.joml.Matrix4fc;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At.Shift;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import su.catlean.event.events.render.HurtTiltEvent;
import su.catlean.event.events.render.PostRenderHandEvent;
import su.catlean.event.events.render.Render3DEvent;
import su.catlean.event.events.render.RenderHandEvent;
import su.catlean.event.events.render.ShowFloatingItemEvent;

@Mixin({GameRenderer.class})
public abstract class GameRendererMixin {
   public GameRendererMixin() {
   }

   @Inject(
      method = {"renderLevel"},
      at = {@At(
         value = "INVOKE_STRING",
         target = "Lnet/minecraft/util/profiling/ProfilerFiller;popPush(Ljava/lang/String;)V",
         args = {"ldc=hand"}
      )}
   )
   private void render3dHook(
      DeltaTracker var1,
      CallbackInfo var2,
      @Local(name = {"projectionMatrix"}) Matrix4f var3,
      @Local(name = {"modelViewMatrix"}) Matrix4fc var4,
      @Local(name = {"bobStack"}) PoseStack var5
   ) {
      PoseStack posestack = new PoseStack();
      posestack.last().pose().set(var4);
      Render3DEvent.INSTANCE.call(posestack, var3);
   }

   @Inject(
      method = {"renderItemInHand"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void renderHand(CameraRenderState var1, float var2, Matrix4fc var3, CallbackInfo var4) {
      if (RenderHandEvent.INSTANCE.call()) {
         var4.cancel();
      }
   }

   @Inject(
      method = {"renderLevel"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/GameRenderer;renderItemInHand(Lnet/minecraft/client/renderer/state/level/CameraRenderState;FLorg/joml/Matrix4fc;)V",
         shift = Shift.AFTER
      )}
   )
   private void catlean$postRenderHand(DeltaTracker var1, CallbackInfo var2) {
      PostRenderHandEvent.INSTANCE.call();
   }

   @Inject(
      method = {"displayItemActivation"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void showFloatingItemHook(ItemStack var1, CallbackInfo var2) {
      if (ShowFloatingItemEvent.INSTANCE.call(var1)) {
         var2.cancel();
      }
   }

   @Inject(
      method = {"bobHurt"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void tiltViewWhenHurtHook(CameraRenderState var1, PoseStack var2, CallbackInfo var3) {
      if (HurtTiltEvent.INSTANCE.call()) {
         var3.cancel();
      }
   }
}
