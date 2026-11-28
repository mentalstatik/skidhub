package water.client.mixin;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.item.ItemStack;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import water.client.module.features.CustomGlintModule;

@Environment(EnvType.CLIENT)
@org.spongepowered.asm.mixin.Mixin(ItemStack.class)
public class ItemStackForceCustomGlintMixin {
  @Inject(method = "hasGlint", at = @At("RETURN"), cancellable = true)
  private void water$forceCustomGlint(CallbackInfoReturnable<Boolean> callbackInfoReturnable) {
    if (!callbackInfoReturnable.getReturnValueZ()
        && CustomGlintModule.matchesString(
            ((net.minecraft.item.ItemStack)
                (net.minecraft.item.ItemStack)
                    (net.minecraft.item.ItemStack) (net.minecraft.item.ItemStack) (Object) this))) {
      callbackInfoReturnable.setReturnValue(true);
    }
  }
}
