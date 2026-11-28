package water.client.mixin;

import net.minecraft.client.render.entity.EntityRenderer;
import net.minecraft.client.render.entity.state.EntityRenderState;
import net.minecraft.entity.Entity;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import water.client.legacy.module.NoRenderModule;

@org.spongepowered.asm.mixin.Mixin(EntityRenderer.class)
public abstract class EntityRendererNoEntityEffectsMixin {
  @Inject(method = "updateRenderState", at = @At("TAIL"), require = 0)
  private void waterclient_noEntityEffects(
      Entity entity,
      EntityRenderState entityRenderState,
      float floatValue,
      CallbackInfo callbackInfo) {
    if (NoRenderModule.isElements("Огонь на сущностях")) {
      entityRenderState.onFire = false;
    }
    if (NoRenderModule.isElements("Свечение")) {
      entityRenderState.outlineColor = 0;
    }
  }
}
