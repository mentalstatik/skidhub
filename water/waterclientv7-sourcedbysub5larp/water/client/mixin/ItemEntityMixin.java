package water.client.mixin;

import net.minecraft.entity.ItemEntity;
import net.minecraft.item.ItemStack;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import water.client.module.features.FakeSpawnerModule;

@org.spongepowered.asm.mixin.Mixin(ItemEntity.class)
public class ItemEntityMixin {
  @Inject(method = "getStack", at = @At("RETURN"), cancellable = true)
  private void water$devSpawnerDroppedStack(
      CallbackInfoReturnable<ItemStack> callbackInfoReturnable) {
    ItemStack itemStack = callbackInfoReturnable.getReturnValue();
    ItemStack enabledWithItemStack = FakeSpawnerModule.isEnabledWithItemStack(itemStack);
    if (enabledWithItemStack != itemStack) {
      callbackInfoReturnable.setReturnValue(enabledWithItemStack);
    }
  }
}
