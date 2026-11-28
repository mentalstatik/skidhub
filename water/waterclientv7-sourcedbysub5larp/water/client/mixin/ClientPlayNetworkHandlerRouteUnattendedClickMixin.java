package water.client.mixin;

import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.network.ClientPlayNetworkHandler;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import water.client.internal.CommandManager;

@org.spongepowered.asm.mixin.Mixin(ClientPlayNetworkHandler.class)
public abstract class ClientPlayNetworkHandlerRouteUnattendedClickMixin {
  @Inject(method = "runClickEventCommand", at = @At("HEAD"), cancellable = true, require = 0)
  private void waterclient_routeUnattendedClick(
      String text, Screen screen, CallbackInfo callbackInfo) {
    if (waterclient_dispatchLocal(text)) {
      callbackInfo.cancel();
    }
  }

  @Inject(method = "sendChatCommand", at = @At("HEAD"), cancellable = true, require = 0)
  private void waterclient_routeSendCommand(String text, CallbackInfo callbackInfo) {
    if (waterclient_dispatchLocal(text)) {
      callbackInfo.cancel();
    }
  }

  @Inject(method = "sendChatMessage", at = @At("HEAD"), cancellable = true, require = 0)
  private void waterclient_routeSendChat(String text, CallbackInfo callbackInfo) {
    if (waterclient_dispatchLocal(text)) {
      callbackInfo.cancel();
    }
  }

  private static boolean waterclient_dispatchLocal(String text) {
    if (text == null) {
      return false;
    }
    CommandManager instance = CommandManager.getINSTANCE();
    if (!instance.canStartsWith(text)) {
      return false;
    }
    instance.isBlank(text.substring(instance.getPrefix().length()));
    return true;
  }
}
