package dev.nova.client.mixin.rigging;

import dev.nova.client.module.rigging.BlackjackRig;
import net.minecraft.client.network.ClientPlayNetworkHandler;
import net.minecraft.network.packet.s2c.play.InventoryS2CPacket;
import net.minecraft.network.packet.s2c.play.ScreenHandlerSlotUpdateS2CPacket;
import net.minecraft.network.packet.s2c.play.SetPlayerInventoryS2CPacket;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ClientPlayNetworkHandler.class)
public class ClientPlayNetworkHandlerOnSetPlayerInventoryMixin {
   @Inject(method = "onSetPlayerInventory(Lnet/minecraft/network/packet/s2c/play/SetPlayerInventoryS2CPacket;)V", at = @At("HEAD"))
   private void onOnSetPlayerInventory(SetPlayerInventoryS2CPacket var1, CallbackInfo var2) {
      BlackjackRig.R().C(var1.slot(), var1.contents());
   }

   @Inject(method = "onSetPlayerInventory(Lnet/minecraft/network/packet/s2c/play/SetPlayerInventoryS2CPacket;)V", at = @At("RETURN"))
   private void onOnSetPlayerInventory2(SetPlayerInventoryS2CPacket var1, CallbackInfo var2) {
      BlackjackRig.R().B(var1.slot(), var1.contents());
   }

   @Inject(method = "onScreenHandlerSlotUpdate(Lnet/minecraft/network/packet/s2c/play/ScreenHandlerSlotUpdateS2CPacket;)V", at = @At("RETURN"))
   private void onOnScreenHandlerSlotUpdate(ScreenHandlerSlotUpdateS2CPacket var1, CallbackInfo var2) {
      BlackjackRig.R().captureCurrentInventoryNow();
      BlackjackRig.R().h();
   }

   @Inject(method = "onInventory(Lnet/minecraft/network/packet/s2c/play/InventoryS2CPacket;)V", at = @At("RETURN"))
   private void onOnInventory(InventoryS2CPacket var1, CallbackInfo var2) {
      BlackjackRig.R().captureCurrentInventoryNow();
      BlackjackRig.R().h();
   }
}
