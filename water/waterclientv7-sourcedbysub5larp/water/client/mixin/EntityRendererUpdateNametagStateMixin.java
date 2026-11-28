package water.client.mixin;

import net.minecraft.client.render.command.OrderedRenderCommandQueue;
import net.minecraft.client.render.entity.EntityRenderer;
import net.minecraft.client.render.entity.state.EntityRenderState;
import net.minecraft.client.render.state.CameraRenderState;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import water.client.internal.ChatGlyphCache;
import water.client.module.features.FriendsModule;
import water.client.module.features.HitboxModule;
import water.client.module.features.NameTagsModule;

@org.spongepowered.asm.mixin.Mixin(EntityRenderer.class)
public class EntityRendererUpdateNametagStateMixin {
  @Inject(method = "updateRenderState", at = @At("TAIL"))
  private void water$updateNametagState(
      Entity entity,
      EntityRenderState entityRenderState,
      float floatValue,
      CallbackInfo callbackInfo) {
    if (entity instanceof LivingEntity livingEntity
        && (NameTagsModule.isEnabledForINSTANCE()
            || FriendsModule.isEnabled(entity.getName().getString()))) {
      NameTagsModule INSTANCE = NameTagsModule.INSTANCE;
      boolean enabled = FriendsModule.isEnabled(entity.getName().getString());
      if (INSTANCE != null
          && (enabled
              || INSTANCE.matchesState(livingEntity, entityRenderState.squaredDistanceToCamera))
          && !entityRenderState.invisible) {
        ChatGlyphCache.applyChatGlyphCache(entityRenderState);
      } else {
        ChatGlyphCache.remove(entityRenderState);
      }
    } else {
      ChatGlyphCache.remove(entityRenderState);
    }
  }

  @Inject(method = "renderLabelIfPresent", at = @At("HEAD"), cancellable = true)
  private void water$renderCustomNametag(
      EntityRenderState entityRenderState,
      MatrixStack matrixStack,
      OrderedRenderCommandQueue orderedRenderCommandQueue,
      CameraRenderState cameraRenderState,
      CallbackInfo callbackInfo) {
    if (ChatGlyphCache.matchesEntityRenderState(entityRenderState)) {
      callbackInfo.cancel();
    }
  }

  @Inject(method = "getShadowRadius", at = @At("RETURN"), cancellable = true)
  private void water$hitbox(
      EntityRenderState entityRenderState, CallbackInfoReturnable<Float> callbackInfoReturnable) {
    HitboxModule INSTANCE = HitboxModule.INSTANCE;
    if (INSTANCE != null && INSTANCE.isEnabled()) {
      callbackInfoReturnable.setReturnValue(
          callbackInfoReturnable.getReturnValue() + INSTANCE.expandSetting.getValue());
    }
  }
}
