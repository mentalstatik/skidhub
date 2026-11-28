package water.client.mixin;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.entity.LivingEntityRenderer;
import net.minecraft.client.render.entity.model.EntityModel;
import net.minecraft.client.render.entity.state.LivingEntityRenderState;
import net.minecraft.entity.EntityAttachmentType;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import water.client.internal.KeyBindManager;
import water.client.legacy.module.GlobalsModule;
import water.client.legacy.module.HitColorModule;
import water.client.legacy.module.NameTagsModule;
import water.client.legacy.module.SelfTagModule;
import water.client.legacy.module.StreamerModeModule;

@org.spongepowered.asm.mixin.Mixin(LivingEntityRenderer.class)
public abstract class LivingEntityRendererOnUpdateRenderStateMixin<
    T extends LivingEntity, S extends LivingEntityRenderState, M extends EntityModel<? super S>> {
  @Inject(
      method = {"updateRenderState*", "updateRenderState*"},
      at = @At("RETURN"),
      cancellable = true,
      require = 0)
  private void waterclient_onUpdateRenderState(
      T value2, S val$block, float floatValue, CallbackInfo callbackInfo) {
    boolean flag = NameTagsModule.canX(value2);
    if (flag) {
      val$block.displayName = null;
    }
    if (!flag && SelfTagModule.canINSTANCE()) {
      MinecraftClient instance = MinecraftClient.getInstance();
      if (value2 == instance.player
          && val$block.displayName == null
          && !instance.options.getPerspective().isFirstPerson()) {
        val$block.displayName = value2.getDisplayName();
        val$block.nameLabelPos =
            value2
                .getAttachments()
                .getPointNullable(EntityAttachmentType.NAME_TAG, 0, value2.getYaw());
      }
    }
    MinecraftClient instance2 = MinecraftClient.getInstance();
    if (val$block.displayName != null && value2 == instance2.player) {
      val$block.displayName = StreamerModeModule.isEnabled(val$block.displayName);
    }
    if (val$block.displayName != null
        && value2 instanceof PlayerEntity playerEntity
        && GlobalsModule.isInstanceForInTagsSetting()) {
      KeyBindManager INSTANCE = KeyBindManager.INSTANCE;
      playerEntity.getGameProfile().name();
      INSTANCE.matchesStateForKeyBindManager();
    }
    HitColorModule.isEnabled(val$block, value2);
    if (HitColorModule.isEnabled(value2)) {
      val$block.hurt = false;
    }
  }

  @Inject(method = "getHurtColor", at = @At("RETURN"), cancellable = true, require = 0)
  private void waterclient_customHurtTint(
      S value2, CallbackInfoReturnable<Integer> callbackInfoReturnable) {
    Integer enabled = HitColorModule.isEnabled(value2);
    if (enabled != null) {
      callbackInfoReturnable.setReturnValue(enabled);
    }
  }
}
