package dev.nova.client.mixin.paper;

import dev.nova.client.paper.PaperGameClient;
import net.minecraft.client.gui.screen.ingame.HandledScreen;
import net.minecraft.item.ItemStack;
import net.minecraft.screen.ScreenHandler;
import net.minecraft.screen.slot.Slot;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(HandledScreen.class)
public abstract class HandledScreenDrawSlotMixin {
   @Redirect(method = "drawSlot", at = @At(value = "INVOKE", target = "Lnet/minecraft/screen/slot/Slot;getStack()Lnet/minecraft/item/ItemStack;"))
   private ItemStack onDrawSlot(Slot var1) {
      return PaperGameClient.B(var1, var1.getStack());
   }

   @Redirect(method = "drawMouseoverTooltip", at = @At(value = "INVOKE", target = "Lnet/minecraft/screen/slot/Slot;getStack()Lnet/minecraft/item/ItemStack;"))
   private ItemStack onDrawMouseoverTooltip(Slot var1) {
      return PaperGameClient.A(var1);
   }

   @Redirect(
      method = "renderCursorStack",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/screen/ScreenHandler;getCursorStack()Lnet/minecraft/item/ItemStack;")
   )
   private ItemStack onRenderCursorStack(ScreenHandler var1) {
      return PaperGameClient.D(var1.getCursorStack());
   }
}
