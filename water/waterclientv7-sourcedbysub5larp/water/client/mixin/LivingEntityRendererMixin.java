package water.client.mixin;

import net.minecraft.client.render.entity.LivingEntityRenderer;
import net.minecraft.client.render.entity.feature.CapeFeatureRenderer;
import net.minecraft.client.render.entity.feature.FeatureRenderer;
import net.minecraft.client.render.entity.model.EntityModel;
import net.minecraft.client.render.entity.state.LivingEntityRenderState;
import net.minecraft.entity.LivingEntity;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import water.client.internal.CapeExtensionRegistry;
import water.client.internal.CapePlayerExtension;

@org.spongepowered.asm.mixin.Mixin(LivingEntityRenderer.class)
public class LivingEntityRendererMixin<
    S extends LivingEntity, T extends LivingEntityRenderState, M extends EntityModel<? super T>> {
  @Inject(method = "addFeature", at = @At("HEAD"), cancellable = true, require = 0)
  private void addLayer(
      FeatureRenderer<T, M> featureRenderer,
      CallbackInfoReturnable<Boolean> callbackInfoReturnable) {
    if (featureRenderer instanceof CapeFeatureRenderer) {
      callbackInfoReturnable.cancel();
    } else {
      for (CapePlayerExtension capePlayerExtension :
          CapeExtensionRegistry.getCapePlayerExtensions()) {
        capePlayerExtension.matchesStateForCapePlayerExtension();
      }
    }
  }
}
