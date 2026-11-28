package dev.nova.client.mixin.visual;

import dev.nova.client.module.auction.AuctionHistoryTracker;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.screen.dialog.DialogNetworkAccess;
import net.minecraft.client.gui.screen.dialog.DialogScreen;
import net.minecraft.dialog.type.Dialog;
import net.minecraft.dialog.type.MultiActionDialog;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(DialogScreen.class)
public abstract class DialogScreenHooksMixin {
   @Shadow
   @Final
   @Mutable
   private Dialog dialog;

   @Inject(method = "<init>", at = @At("RETURN"))
   private void A(Screen var1, Dialog var2, DialogNetworkAccess var3, CallbackInfo var4) {
      if (var2 instanceof MultiActionDialog var5) {
         this.dialog = AuctionHistoryTracker.A(var5);
      }
   }
}
