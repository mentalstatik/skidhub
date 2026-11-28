package dev.nova.client.mixin.rigging;

import dev.nova.client.module.rigging.BlackjackRig;
import dev.nova.client.module.rigging.OffhandStackOverride;
import dev.nova.client.module.rigging.RigInventoryTracker;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.ingame.HandledScreen;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.item.ItemStack;
import net.minecraft.screen.ScreenHandler;
import net.minecraft.screen.slot.Slot;
import net.minecraft.screen.slot.SlotActionType;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(HandledScreen.class)
public class HandledScreenDrawMouseoverTooltipMixin {
   private ItemStack A;
   @Shadow
   @Final
   protected ScreenHandler handler;
   @Shadow
   protected Slot focusedSlot;

   @Inject(method = "drawMouseoverTooltip(Lnet/minecraft/client/gui/DrawContext;II)V", at = @At("HEAD"))
   private void onDrawMouseoverTooltip(DrawContext var1, int var2, int var3, CallbackInfo var4) {
      if (this.focusedSlot != null && this.focusedSlot.inventory instanceof PlayerInventory) {
         OffhandStackOverride.A(this.focusedSlot.getStack());
         BlackjackRig.R().D("inventory[" + this.focusedSlot.getIndex() + "]", this.focusedSlot.getStack());
      }
   }

   @Inject(method = "drawMouseoverTooltip(Lnet/minecraft/client/gui/DrawContext;II)V", at = @At("RETURN"))
   private void onDrawMouseoverTooltip2(DrawContext var1, int var2, int var3, CallbackInfo var4) {
      BlackjackRig.R().I();
      OffhandStackOverride.D();
   }

   @Inject(method = "onMouseClick(Lnet/minecraft/screen/slot/Slot;IILnet/minecraft/screen/slot/SlotActionType;)V", at = @At("HEAD"))
   private void onOnMouseClick(Slot var1, int var2, int var3, SlotActionType var4, CallbackInfo var5) {
      BlackjackRig.R().A(this.handler, var1, var4);
   }

   @Inject(method = "drawSlot(Lnet/minecraft/client/gui/DrawContext;Lnet/minecraft/screen/slot/Slot;II)V", at = @At("HEAD"))
   private void onDrawSlot(DrawContext var1, Slot var2, int var3, int var4, CallbackInfo var5) {
      if (var2 != null && var2.inventory instanceof PlayerInventory) {
         this.A = RigInventoryTracker.A(var2.getStack(), var2.getIndex());
         OffhandStackOverride.A(var2.getStack());
         BlackjackRig.R().D("inventory[" + var2.getIndex() + "]", var2.getStack());
      } else {
         OffhandStackOverride.D();
         this.A = null;
         BlackjackRig.R().A(this.handler, var2);
      }
   }

   @ModifyVariable(method = "drawSlot(Lnet/minecraft/client/gui/DrawContext;Lnet/minecraft/screen/slot/Slot;II)V", at = @At("STORE"), ordinal = 0)
   private ItemStack onDrawSlot(ItemStack var1) {
      return this.A == null ? var1 : this.A;
   }

   @Inject(method = "drawSlot(Lnet/minecraft/client/gui/DrawContext;Lnet/minecraft/screen/slot/Slot;II)V", at = @At("RETURN"))
   private void onDrawSlot2(DrawContext var1, Slot var2, int var3, int var4, CallbackInfo var5) {
      BlackjackRig.R().I();
      BlackjackRig.R().setRenderingDropperSlot();
      OffhandStackOverride.D();
      RigInventoryTracker.D();
      this.A = null;
   }

   @Inject(method = "renderCursorStack(Lnet/minecraft/client/gui/DrawContext;II)V", at = @At("HEAD"))
   private void onRenderCursorStack(DrawContext var1, int var2, int var3, CallbackInfo var4) {
      BlackjackRig.R().E("cursor");
      RigInventoryTracker.B(this.handler.getCursorStack());
      OffhandStackOverride.A(this.handler.getCursorStack());
   }

   @Inject(method = "renderCursorStack(Lnet/minecraft/client/gui/DrawContext;II)V", at = @At("RETURN"))
   private void onRenderCursorStack2(DrawContext var1, int var2, int var3, CallbackInfo var4) {
      BlackjackRig.R().I();
      OffhandStackOverride.D();
      RigInventoryTracker.D();
   }
}
