package dev.nova.client.mixin.rigging;

import dev.nova.client.module.stats.MoneyLeaderboard;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.ingame.HandledScreen;
import net.minecraft.item.ItemStack;
import net.minecraft.screen.slot.Slot;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(HandledScreen.class)
public abstract class HandledScreenDrawSlotMixin {
   private ItemStack A;
   @Shadow
   private Slot focusedSlot;

   @Inject(method = "drawSlot(Lnet/minecraft/client/gui/DrawContext;Lnet/minecraft/screen/slot/Slot;II)V", at = @At("HEAD"))
   private void onDrawSlot(DrawContext var1, Slot var2, int var3, int var4, CallbackInfo var5) {
      this.A = MoneyLeaderboard.A(var2);
   }

   @ModifyVariable(method = "drawSlot(Lnet/minecraft/client/gui/DrawContext;Lnet/minecraft/screen/slot/Slot;II)V", at = @At("STORE"), ordinal = 0)
   private ItemStack onDrawSlot(ItemStack var1) {
      return this.A == null ? var1 : this.A;
   }

   @Inject(method = "drawSlot(Lnet/minecraft/client/gui/DrawContext;Lnet/minecraft/screen/slot/Slot;II)V", at = @At("RETURN"))
   private void onDrawSlot2(DrawContext var1, Slot var2, int var3, int var4, CallbackInfo var5) {
      this.A = null;
   }

   @ModifyVariable(method = "getTooltipFromItem(Lnet/minecraft/item/ItemStack;)Ljava/util/List;", at = @At("HEAD"), argsOnly = true, ordinal = 0)
   private ItemStack onGetTooltipFromItem(ItemStack var1) {
      ItemStack var2 = MoneyLeaderboard.A(this.focusedSlot);
      return var2 == null ? var1 : var2;
   }
}
