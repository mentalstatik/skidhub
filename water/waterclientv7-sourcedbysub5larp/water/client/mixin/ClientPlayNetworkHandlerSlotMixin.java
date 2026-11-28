package water.client.mixin;

import net.minecraft.client.network.ClientPlayNetworkHandler;
import net.minecraft.network.packet.s2c.play.InventoryS2CPacket;
import net.minecraft.network.packet.s2c.play.ScreenHandlerSlotUpdateS2CPacket;
import net.minecraft.network.packet.s2c.play.SetPlayerInventoryS2CPacket;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import water.client.internal.InventoryTotemPrediction;
import water.client.module.features.AutoTotemModule;

@org.spongepowered.asm.mixin.Mixin(ClientPlayNetworkHandler.class)
public class ClientPlayNetworkHandlerSlotMixin {
  @Inject(method = "onScreenHandlerSlotUpdate", at = @At("TAIL"))
  private void water$slot(
      ScreenHandlerSlotUpdateS2CPacket screenHandlerSlotUpdateS2CPacket,
      CallbackInfo callbackInfo) {
    InventoryTotemPrediction.matchesState(
        screenHandlerSlotUpdateS2CPacket.getSyncId(), screenHandlerSlotUpdateS2CPacket.getSlot());
    if (screenHandlerSlotUpdateS2CPacket.getSyncId() == -2) {
      AutoTotemModule.updateSecondaryEnabled(
          screenHandlerSlotUpdateS2CPacket.getSlot(), screenHandlerSlotUpdateS2CPacket.getStack());
    } else if (screenHandlerSlotUpdateS2CPacket.getSyncId() == 0) {
      int slot = screenHandlerSlotUpdateS2CPacket.getSlot();
      if (slot >= 36 && slot <= 44) {
        AutoTotemModule.updateSecondaryEnabled(
            slot - 36, screenHandlerSlotUpdateS2CPacket.getStack());
      } else if (slot >= 9 && slot <= 35) {
        AutoTotemModule.updateSecondaryEnabled(slot, screenHandlerSlotUpdateS2CPacket.getStack());
      } else if (slot == 45) {
        AutoTotemModule.updateSecondaryEnabled(40, screenHandlerSlotUpdateS2CPacket.getStack());
      }
    }
  }

  @Inject(method = "onSetPlayerInventory", at = @At("TAIL"))
  private void water$playerSlot(
      SetPlayerInventoryS2CPacket setPlayerInventoryS2CPacket, CallbackInfo callbackInfo) {
    InventoryTotemPrediction.matchesState(setPlayerInventoryS2CPacket.slot());
    AutoTotemModule.updateSecondaryEnabled(
        setPlayerInventoryS2CPacket.slot(), setPlayerInventoryS2CPacket.contents());
  }

  @Inject(method = "onInventory", at = @At("TAIL"))
  private void water$inventory(InventoryS2CPacket inventoryS2CPacket, CallbackInfo callbackInfo) {
    for (int index = 0; index < inventoryS2CPacket.contents().size(); index++) {
      InventoryTotemPrediction.matchesState(inventoryS2CPacket.syncId(), index);
    }
    if (inventoryS2CPacket.syncId() == 0 && inventoryS2CPacket.contents().size() >= 46) {
      for (int index2 = 9; index2 < 36; index2++) {
        AutoTotemModule.updateSecondaryEnabled(index2, inventoryS2CPacket.contents().get(index2));
      }
      for (int index3 = 0; index3 < 9; index3++) {
        AutoTotemModule.updateSecondaryEnabled(
            index3, inventoryS2CPacket.contents().get(36 + index3));
      }
      AutoTotemModule.updateSecondaryEnabled(40, inventoryS2CPacket.contents().get(45));
    }
  }
}
