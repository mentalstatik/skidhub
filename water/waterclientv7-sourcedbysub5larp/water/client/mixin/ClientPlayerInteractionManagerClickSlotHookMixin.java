package water.client.mixin;

import net.minecraft.client.network.ClientPlayerInteractionManager;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.EntityHitResult;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import water.client.internal.AttackEntityEvent;
import water.client.internal.EntityRenderEvent;
import water.client.internal.EventBus;
import water.client.internal.SlotClickEvent;

@org.spongepowered.asm.mixin.Mixin(ClientPlayerInteractionManager.class)
public abstract class ClientPlayerInteractionManagerClickSlotHookMixin {
  @Inject(method = "clickSlot", at = @At("HEAD"), cancellable = true, require = 0)
  private void waterclient_clickSlotHook(
      int intValue,
      int intValue2,
      int intValue3,
      SlotActionType slotActionType,
      PlayerEntity playerEntity,
      CallbackInfo callbackInfo) {
    SlotClickEvent enabled =
        EventBus.getINSTANCE()
            .isEnabled(new SlotClickEvent(intValue, intValue2, intValue3, slotActionType));
    if (enabled.isEnabled()) {
      callbackInfo.cancel();
    }
  }

  @Inject(method = "attackEntity", at = @At("HEAD"), cancellable = true, require = 0)
  private void waterclient_onAttack(
      PlayerEntity playerEntity, Entity entity, CallbackInfo callbackInfo) {
    EntityRenderEvent enabled = EventBus.getINSTANCE().isEnabled(new EntityRenderEvent(entity));
    AttackEntityEvent enabled2 = EventBus.getINSTANCE().isEnabled(new AttackEntityEvent(entity));
    if (enabled.isEnabled() || enabled2.isEnabled()) {
      callbackInfo.cancel();
    }
  }

  @Inject(method = "interactEntity", at = @At("HEAD"), cancellable = true, require = 0)
  private void waterclient_cancelInteract(
      PlayerEntity playerEntity,
      Entity entity,
      Hand hand,
      CallbackInfoReturnable<ActionResult> callbackInfoReturnable) {
    this.waterclient_cancelEntityInteraction(entity, callbackInfoReturnable);
  }

  @Inject(method = "interactEntityAtLocation", at = @At("HEAD"), cancellable = true, require = 0)
  private void waterclient_cancelInteractAt(
      PlayerEntity playerEntity,
      Entity entity,
      EntityHitResult entityHitResult,
      Hand hand,
      CallbackInfoReturnable<ActionResult> callbackInfoReturnable) {
    this.waterclient_cancelEntityInteraction(entity, callbackInfoReturnable);
  }

  private void waterclient_cancelEntityInteraction(
      Entity entity, CallbackInfoReturnable<ActionResult> callbackInfoReturnable) {
    AttackEntityEvent enabled = EventBus.getINSTANCE().isEnabled(new AttackEntityEvent(entity));
    if (enabled.isEnabled()) {
      callbackInfoReturnable.setReturnValue(ActionResult.PASS);
    }
  }
}
