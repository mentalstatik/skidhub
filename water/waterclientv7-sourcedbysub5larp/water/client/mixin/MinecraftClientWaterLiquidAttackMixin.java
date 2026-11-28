package water.client.mixin;

import net.minecraft.client.MinecraftClient;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import water.client.internal.CombatAssistModule;
import water.client.internal.CombatAttackEvent;
import water.client.internal.CombatItemUseEvent;

@org.spongepowered.asm.mixin.Mixin(MinecraftClient.class)
public abstract class MinecraftClientWaterLiquidAttackMixin {
  @Shadow private int itemUseCooldown;

  @Inject(method = "doAttack", at = @At("HEAD"), cancellable = true)
  private void waterLiquidAttack(CallbackInfoReturnable<Boolean> callbackInfoReturnable) {
    CombatAttackEvent combatAttackEvent = new CombatAttackEvent();
    CombatAssistModule.applyCombatAssistModule(combatAttackEvent);
    if (combatAttackEvent.isCancelled()) {
      callbackInfoReturnable.setReturnValue(false);
    }
  }

  @Inject(method = "doItemUse", at = @At("HEAD"), cancellable = true)
  private void waterLiquidUse(CallbackInfo callbackInfo) {
    CombatItemUseEvent combatItemUseEvent = new CombatItemUseEvent(this.itemUseCooldown);
    CombatAssistModule.applyCombatAssistModule(combatItemUseEvent);
    this.itemUseCooldown = combatItemUseEvent.itemUseCooldown;
    if (combatItemUseEvent.isCancelled()) {
      callbackInfo.cancel();
    }
  }
}
