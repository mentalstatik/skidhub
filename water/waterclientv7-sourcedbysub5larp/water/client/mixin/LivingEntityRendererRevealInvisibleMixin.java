package water.client.mixin;

import net.minecraft.client.render.command.OrderedRenderCommandQueue;
import net.minecraft.client.render.entity.LivingEntityRenderer;
import net.minecraft.client.render.entity.state.LivingEntityRenderState;
import net.minecraft.client.render.state.CameraRenderState;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.LivingEntity;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Constant;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyConstant;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import water.client.internal.RevealTintAccess;
import water.client.legacy.module.SeeInvisibleModule;

@org.spongepowered.asm.mixin.Mixin(LivingEntityRenderer.class)
public abstract class LivingEntityRendererRevealInvisibleMixin<
    T extends LivingEntity, S extends LivingEntityRenderState> {
  @Inject(
      method =
          "updateRenderState(Lnet/minecraft/entity/LivingEntity;Lnet/minecraft/client/render/entity/state/LivingEntityRenderState;F)V",
      at = @At("TAIL"),
      require = 0)
  private void waterclient$revealInvisible(
      T value2, S value3, float floatValue, CallbackInfo callbackInfo) {
    if (value3 instanceof RevealTintAccess revealTintAccess) {
      revealTintAccess.waterclient$setRevealTint(-1);
    }
    if (value3.invisible) {
      SeeInvisibleModule instanceForINSTANCE = SeeInvisibleModule.getINSTANCEForINSTANCE();
      if (instanceForINSTANCE != null && instanceForINSTANCE.isEnabledForSeeInvisibleModule()) {
        value3.invisibleToPlayer = false;
        if (instanceForINSTANCE.isSolid()) {
          value3.invisible = false;
        } else {
          if (value3 instanceof RevealTintAccess revealTintAccess2) {
            revealTintAccess2.waterclient$setRevealTint(instanceForINSTANCE.getCount());
          }
        }
      }
    }
  }

  @ModifyConstant(
      method =
          "render(Lnet/minecraft/client/render/entity/state/LivingEntityRenderState;Lnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/command/OrderedRenderCommandQueue;Lnet/minecraft/client/render/state/CameraRenderState;)V",
      constant = @Constant(intValue = 654311423),
      require = 0)
  private int waterclient$revealTint(
      int intValue2,
      S value2,
      MatrixStack matrixStack,
      OrderedRenderCommandQueue orderedRenderCommandQueue,
      CameraRenderState cameraRenderState) {
    int intValue3;
    return value2 instanceof RevealTintAccess revealTintAccess
            && (intValue3 = revealTintAccess.waterclient$getRevealTint()) != -1
        ? intValue3
        : intValue2;
  }
}
