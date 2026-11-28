package water.client.mixin;

import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.client.render.entity.EntityRendererFactory.Context;
import net.minecraft.client.render.entity.LivingEntityRenderer;
import net.minecraft.client.render.entity.PlayerEntityRenderer;
import net.minecraft.client.render.entity.feature.FeatureRendererContext;
import net.minecraft.client.render.entity.model.PlayerEntityModel;
import net.minecraft.client.render.entity.state.PlayerEntityRenderState;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import water.client.internal.CapeFeatureRenderer;

@org.spongepowered.asm.mixin.Mixin(PlayerEntityRenderer.class)
public abstract class PlayerEntityRendererOnCreateMixin
    extends LivingEntityRenderer<
        AbstractClientPlayerEntity, PlayerEntityRenderState, PlayerEntityModel> {
  @Unique private boolean injectedCape = false;

  public PlayerEntityRendererOnCreateMixin(
      Context ctx, PlayerEntityModel model, float shadowRadius) {
    super(ctx, model, shadowRadius);
  }

  @Inject(method = "<init>", at = @At("RETURN"), require = 0)
  public void onCreate(Context context, boolean flag, CallbackInfo callbackInfo) {
    this.injectedCape = true;
    this.addFeature(
        new CapeFeatureRenderer(
            (FeatureRendererContext<PlayerEntityRenderState, PlayerEntityModel>) this));
  }
}
