package water.client.mixin;

import net.minecraft.client.render.command.OrderedRenderCommandQueue;
import net.minecraft.client.render.item.HeldItemRenderer;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.LivingEntity;
import net.minecraft.item.ItemDisplayContext;
import net.minecraft.item.ItemStack;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import water.client.module.features.FakeSpawnerModule;
import water.client.module.features.FreeLookModule;
import water.client.module.features.TotemGlowModule;

@org.spongepowered.asm.mixin.Mixin(HeldItemRenderer.class)
public class HeldItemRendererDevSpawnerHeldIconMixin {
  @Inject(method = "renderFirstPersonItem", at = @At("HEAD"), cancellable = true)
  private void onRenderFirstPersonItem(CallbackInfo callbackInfo) {
    if (FreeLookModule.INSTANCE != null && FreeLookModule.INSTANCE.isEnabledForFreeLookModule()) {
      callbackInfo.cancel();
    }
  }

  @ModifyVariable(
      method =
          "renderItem(Lnet/minecraft/entity/LivingEntity;Lnet/minecraft/item/ItemStack;Lnet/minecraft/item/ItemDisplayContext;Lnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/command/OrderedRenderCommandQueue;I)V",
      at = @At("HEAD"),
      argsOnly = true,
      ordinal = 0)
  private ItemStack water$devSpawnerHeldIcon(ItemStack itemStack) {
    return FakeSpawnerModule.isEnabledWithItemStack(itemStack);
  }

  @Inject(
      method =
          "renderItem(Lnet/minecraft/entity/LivingEntity;Lnet/minecraft/item/ItemStack;Lnet/minecraft/item/ItemDisplayContext;Lnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/command/OrderedRenderCommandQueue;I)V",
      at = @At("HEAD"))
  private void water$totemGlow(
      LivingEntity entity,
      ItemStack stack,
      ItemDisplayContext displayContext,
      MatrixStack matrixStack,
      OrderedRenderCommandQueue orderedRenderCommandQueue,
      int intValue,
      CallbackInfo callbackInfo) {
    if (displayContext == ItemDisplayContext.FIRST_PERSON_RIGHT_HAND
        || displayContext == ItemDisplayContext.FIRST_PERSON_LEFT_HAND) {
      TotemGlowModule.renderModelGlowPass(
          entity, stack, displayContext, matrixStack, orderedRenderCommandQueue);
    }
  }
}
