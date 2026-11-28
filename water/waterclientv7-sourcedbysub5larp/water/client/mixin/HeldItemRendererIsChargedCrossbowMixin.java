package water.client.mixin;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.render.command.OrderedRenderCommandQueue;
import net.minecraft.client.render.item.HeldItemRenderer;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.item.CrossbowItem;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.util.Arm;
import net.minecraft.util.Hand;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import water.client.internal.AlternateEventManager;
import water.client.internal.ClientBootstrap;
import water.client.internal.FirstPersonItemEvent;
import water.client.internal.HandSwingRenderEvent;
import water.client.internal.alternate.SwingAnimationModule;
import water.client.module.features.FreecamModule;
import water.client.module.features.HitAnimationModule;

@Environment(EnvType.CLIENT)
@org.spongepowered.asm.mixin.Mixin(HeldItemRenderer.class)
public abstract class HeldItemRendererIsChargedCrossbowMixin {
  @Shadow private ItemStack mainHand;
  @Shadow private ItemStack offHand;
  @Shadow private float equipProgressMainHand;
  @Shadow private float lastEquipProgressMainHand;
  @Shadow private float equipProgressOffHand;
  @Shadow private float lastEquipProgressOffHand;
  @Unique private float waterclient$originalSwingProgress;
  @Unique private float waterclient$currentEquipProgress;
  @Unique private Hand waterclient$currentHand;

  @Shadow
  protected abstract void renderFirstPersonItem(
      AbstractClientPlayerEntity abstractClientPlayerEntity,
      float floatValue,
      float floatValue2,
      Hand hand,
      float floatValue3,
      ItemStack itemStack,
      float floatValue4,
      MatrixStack matrixStack,
      OrderedRenderCommandQueue orderedRenderCommandQueue,
      int intValue);

  @Inject(method = "renderFirstPersonItem", at = @At("HEAD"))
  private void onRenderFirstPersonItem(
      AbstractClientPlayerEntity abstractClientPlayerEntity,
      float floatValue,
      float floatValue2,
      Hand waterclient$currentHand2,
      float floatValue3,
      ItemStack icon,
      float floatValue4,
      MatrixStack matrixStack,
      OrderedRenderCommandQueue orderedRenderCommandQueue,
      int intValue,
      CallbackInfo callbackInfo) {
    this.waterclient$currentHand = waterclient$currentHand2;
    HitAnimationModule.translate(matrixStack, waterclient$currentHand2, icon);
    FirstPersonItemEvent firstPersonItemEvent =
        new FirstPersonItemEvent(matrixStack, waterclient$currentHand2, icon);
    AlternateEventManager.computeGetClass(firstPersonItemEvent);
  }

  @ModifyVariable(method = "renderFirstPersonItem", at = @At("HEAD"), ordinal = 2, argsOnly = true)
  private float modifySwingProgress(
      float waterclient$originalSwingProgress2,
      AbstractClientPlayerEntity abstractClientPlayerEntity,
      float floatValue,
      float floatValue2,
      Hand hand) {
    if (hand == Hand.MAIN_HAND) {
      this.waterclient$originalSwingProgress = waterclient$originalSwingProgress2;
      if (HitAnimationModule.isEnabledForINSTANCE()) {
        return 0.0F;
      }
      SwingAnimationModule swingAnimationModule =
          ClientBootstrap.INSTANCE.manager.get(SwingAnimationModule.class);
      if (swingAnimationModule != null
          && swingAnimationModule.enabled
          && SwingAnimationModule.canMainHandStack()) {
        return 0.0F;
      }
    }
    return waterclient$originalSwingProgress2;
  }

  @ModifyVariable(method = "renderFirstPersonItem", at = @At("HEAD"), ordinal = 3, argsOnly = true)
  private float modifyEquipProgress(
      float waterclient$currentEquipProgress2,
      AbstractClientPlayerEntity abstractClientPlayerEntity,
      float floatValue,
      float floatValue2,
      Hand hand) {
    if (hand == Hand.MAIN_HAND) {
      this.waterclient$currentEquipProgress = waterclient$currentEquipProgress2;
    }
    return waterclient$currentEquipProgress2;
  }

  @Redirect(
      method =
          "renderItem(FLnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/command/OrderedRenderCommandQueue;Lnet/minecraft/client/network/ClientPlayerEntity;I)V",
      at =
          @At(
              value = "INVOKE",
              target = "Lnet/minecraft/client/network/ClientPlayerEntity;getPitch(F)F"))
  private float redirectGetPitch(ClientPlayerEntity clientPlayerEntity, float floatValue) {
    FreecamModule INSTANCE = FreecamModule.INSTANCE;
    return INSTANCE != null && INSTANCE.isEnabled()
        ? INSTANCE.getPitchAmount()
        : MinecraftClient.getInstance().gameRenderer.getCamera().getPitch();
  }

  @Redirect(
      method =
          "renderItem(FLnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/command/OrderedRenderCommandQueue;Lnet/minecraft/client/network/ClientPlayerEntity;I)V",
      at =
          @At(
              value = "INVOKE",
              target = "Lnet/minecraft/client/network/ClientPlayerEntity;getYaw(F)F"))
  private float redirectGetYaw(ClientPlayerEntity clientPlayerEntity, float floatValue) {
    FreecamModule INSTANCE = FreecamModule.INSTANCE;
    return INSTANCE != null && INSTANCE.isEnabled()
        ? INSTANCE.getYawAmount()
        : MinecraftClient.getInstance().gameRenderer.getCamera().getYaw();
  }

  @Inject(method = "applySwingOffset", at = @At("HEAD"), cancellable = true)
  private void handAnimationHook(
      MatrixStack matrices, Arm arm, float floatValue, CallbackInfo callbackInfo) {
    MinecraftClient instance = MinecraftClient.getInstance();
    if (instance.player != null) {
      Hand hand = arm == instance.player.getMainArm() ? Hand.MAIN_HAND : Hand.OFF_HAND;
      if (HitAnimationModule.canTranslate(
          matrices,
          hand,
          this.waterclient$originalSwingProgress,
          this.waterclient$currentEquipProgress)) {
        callbackInfo.cancel();
      } else {
        HandSwingRenderEvent handSwingRenderEvent =
            new HandSwingRenderEvent(
                matrices,
                hand,
                this.waterclient$originalSwingProgress,
                this.waterclient$currentEquipProgress);
        AlternateEventManager.computeGetClass(handSwingRenderEvent);
        if (handSwingRenderEvent.isCancelled()) {
          callbackInfo.cancel();
        }
      }
    }
  }

  @Unique
  private boolean waterclient$isChargedCrossbow(ItemStack stack) {
    return stack.isOf(Items.CROSSBOW) && CrossbowItem.isCharged(stack);
  }
}
