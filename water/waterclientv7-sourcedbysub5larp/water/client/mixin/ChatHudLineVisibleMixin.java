package water.client.mixin;

import net.minecraft.client.gui.hud.ChatHudLine.Visible;
import net.minecraft.client.gui.hud.MessageIndicator;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import water.client.internal.ChatAnimationConfig;
import water.client.legacy.module.BetterMinecraftModule;

@org.spongepowered.asm.mixin.Mixin(Visible.class)
public abstract class ChatHudLineVisibleMixin {
  @Inject(method = "indicator", at = @At("HEAD"), cancellable = true, require = 0)
  private void waterclient_chatAnimRemoveIndicator(
      CallbackInfoReturnable<MessageIndicator> callbackInfoReturnable) {
    if (BetterMinecraftModule.canINSTANCE()
        && ChatAnimationConfig.getChatAnimationConfig().removeMessageIndicator) {
      callbackInfoReturnable.setReturnValue(null);
    }
  }
}
