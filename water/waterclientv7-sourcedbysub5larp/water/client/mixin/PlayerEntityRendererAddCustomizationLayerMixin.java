package water.client.mixin;

import net.minecraft.client.render.entity.EntityRendererFactory.Context;
import net.minecraft.client.render.entity.PlayerEntityRenderer;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import water.client.internal.CosmeticFeatureRenderer;

@org.spongepowered.asm.mixin.Mixin(PlayerEntityRenderer.class)
public abstract class PlayerEntityRendererAddCustomizationLayerMixin {
  @org.spongepowered.asm.mixin.Shadow @org.spongepowered.asm.mixin.Final
  protected java.util.List features;

  @Inject(
      method = "<init>(Lnet/minecraft/client/render/entity/EntityRendererFactory$Context;Z)V",
      at = @At("RETURN"))
  private void waterclient_addCustomizationLayer(
      Context context, boolean flag, CallbackInfo callbackInfo) {
    PlayerEntityRenderer playerEntityRenderer =
        ((net.minecraft.client.render.entity.PlayerEntityRenderer)
            (net.minecraft.client.render.entity.PlayerEntityRenderer)
                (net.minecraft.client.render.entity.PlayerEntityRenderer)
                    (net.minecraft.client.render.entity.PlayerEntityRenderer) (Object) this);
    this.features.add(new CosmeticFeatureRenderer<>(playerEntityRenderer));
  }
}
