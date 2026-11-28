package com.nexonclient.mixin;

import com.nexonclient.modules.misc.FakeScoreboardModule;
import com.nexonclient.modules.misc.SilentHomeSetModule;
import net.minecraft.client.gui.hud.InGameHud;
import net.minecraft.text.Text;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({InGameHud.class})
public class FakeClientOverlayMixin {
   @Inject(
      method = {"setOverlayMessage"},
      at = {@At("HEAD")},
      cancellable = true,
      require = 0
   )
   private void nexon$silenceHomeOverlay(Text message, boolean animate, CallbackInfo ci) {
      if (SilentHomeSetModule.suppressing()) {
         ci.cancel();
      }
   }

   @ModifyVariable(
      method = {"setOverlayMessage"},
      at = {@At("HEAD")},
      argsOnly = true,
      ordinal = 0,
      require = 0
   )
   private Text nexon$fakeBalanceOverlay(Text message) {
      return FakeScoreboardModule.rewriteBalance(message);
   }
}
