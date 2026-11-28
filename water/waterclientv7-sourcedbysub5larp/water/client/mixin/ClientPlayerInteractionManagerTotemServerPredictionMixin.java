package water.client.mixin;

import net.minecraft.client.network.ClientPlayerInteractionManager;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.screen.ScreenHandler;
import net.minecraft.screen.slot.SlotActionType;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;
import water.client.internal.InventoryTotemPrediction;
import water.client.module.features.AutoTotemModule;

@org.spongepowered.asm.mixin.Mixin(ClientPlayerInteractionManager.class)
public class ClientPlayerInteractionManagerTotemServerPredictionMixin {
  @Redirect(
      method = "clickSlot",
      at =
          @At(
              value = "INVOKE",
              target =
                  "Lnet/minecraft/screen/ScreenHandler;onSlotClick(IILnet/minecraft/screen/slot/SlotActionType;Lnet/minecraft/entity/player/PlayerEntity;)V"))
  private void water$totemServerPrediction(
      ScreenHandler screenHandler,
      int slotIndex,
      int button,
      SlotActionType actionType,
      PlayerEntity player) {
    if (!InventoryTotemPrediction.matchesScreenHandler(screenHandler)
        && !AutoTotemModule.matchesScreenHandler(screenHandler)) {
      screenHandler.onSlotClick(slotIndex, button, actionType, player);
    }
  }
}
