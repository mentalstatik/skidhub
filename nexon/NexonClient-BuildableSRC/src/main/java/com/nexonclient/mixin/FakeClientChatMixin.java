package com.nexonclient.mixin;

import com.nexonclient.modules.misc.FakeScoreboardModule;
import com.nexonclient.modules.misc.SilentHomeSetModule;
import net.minecraft.client.network.message.MessageHandler;
import net.minecraft.text.Text;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({MessageHandler.class})
public class FakeClientChatMixin {
   @Inject(
      method = {"onGameMessage"},
      at = {@At("HEAD")},
      cancellable = true,
      require = 0
   )
   private void nexon$silenceHome(Text message, boolean overlay, CallbackInfo ci) {
      if (SilentHomeSetModule.suppressing()) {
         ci.cancel();
      }
   }

   @ModifyVariable(
      method = {"onGameMessage"},
      at = {@At("HEAD")},
      argsOnly = true,
      ordinal = 0,
      require = 0
   )
   private Text nexon$fakeBalance(Text message) {
      FakeScoreboardModule.observeIncomingPayment(message);
      return FakeScoreboardModule.rewriteBalance(message);
   }
}
