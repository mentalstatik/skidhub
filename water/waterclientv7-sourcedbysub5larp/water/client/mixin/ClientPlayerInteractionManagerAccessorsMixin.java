package water.client.mixin;

import net.minecraft.client.network.ClientPlayerInteractionManager;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.ActionResult;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import water.client.internal.InputSuppression;
import water.client.module.features.CrystalMacroModule;

@org.spongepowered.asm.mixin.Mixin(ClientPlayerInteractionManager.class)
public class ClientPlayerInteractionManagerAccessorsMixin {
  @Inject(method = "attackEntity", at = @At("HEAD"))
  private void attack(PlayerEntity playerEntity, Entity entity, CallbackInfo callbackInfo) {
    InputSuppression.resetPlayerEntity();
    CrystalMacroModule.isEnabled(entity);
  }

  @Inject(
      method = {"interactBlock", "interactItem"},
      at = @At("HEAD"))
  private void use(CallbackInfoReturnable<ActionResult> callbackInfoReturnable) {
    InputSuppression.resetPlayerEntity();
  }
}
