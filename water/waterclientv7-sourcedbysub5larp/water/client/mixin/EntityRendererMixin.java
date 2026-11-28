package water.client.mixin;

import net.minecraft.client.render.Frustum;
import net.minecraft.client.render.entity.EntityRenderer;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerEntity;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import water.client.legacy.module.NameTagsModule;

@org.spongepowered.asm.mixin.Mixin(EntityRenderer.class)
public abstract class EntityRendererMixin {
  @Inject(method = "shouldRender", at = @At("HEAD"), cancellable = true, require = 0)
  private void waterclient_hideHologram(
      Entity entity,
      Frustum frustum,
      double doubleValue,
      double doubleValue2,
      double doubleValue3,
      CallbackInfoReturnable<Boolean> callbackInfoReturnable) {
    if (!(entity instanceof PlayerEntity) && NameTagsModule.canX(entity)) {
      callbackInfoReturnable.setReturnValue(false);
    }
  }
}
