package dev.nova.client.mixin.visual;

import dev.nova.client.config.NovaSettings;
import dev.nova.client.module.auction.AuctionHistoryTracker;
import dev.nova.client.module.balance.BalanceUpdater;
import dev.nova.client.render.NovaHud;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.hud.InGameHud;
import net.minecraft.client.render.RenderTickCounter;
import net.minecraft.text.Text;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Environment(EnvType.CLIENT)
@Mixin(InGameHud.class)
public abstract class InGameHudSetOverlayMessageMixin {
   @Inject(method = "render", at = @At("TAIL"))
   private void onRender(DrawContext var1, RenderTickCounter var2, CallbackInfo var3) {
      NovaHud.A(var1);
   }

   @ModifyVariable(method = "setOverlayMessage", at = @At("HEAD"), argsOnly = true, ordinal = 0)
   private Text onSetOverlayMessage(Text var1) {
      Text var2 = BalanceUpdater.B(var1, true);
      var2 = NovaSettings.A(var2, true);
      var2 = AuctionHistoryTracker.A(var2, true);
      return AuctionHistoryTracker.A(var2);
   }

   @ModifyVariable(method = "setTitle", at = @At("HEAD"), argsOnly = true, ordinal = 0)
   private Text onSetTitle(Text var1) {
      return AuctionHistoryTracker.A(AuctionHistoryTracker.A(var1, true));
   }

   @ModifyVariable(method = "setSubtitle", at = @At("HEAD"), argsOnly = true, ordinal = 0)
   private Text onSetSubtitle(Text var1) {
      return AuctionHistoryTracker.A(AuctionHistoryTracker.A(var1, true));
   }
}
