package water.client.mixin;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.screen.multiplayer.ConnectScreen;
import net.minecraft.client.network.CookieStorage;
import net.minecraft.client.network.ServerAddress;
import net.minecraft.client.network.ServerInfo;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import water.client.internal.FunTimeWarningScreen;
import water.client.internal.ServerDetection;

@org.spongepowered.asm.mixin.Mixin(ConnectScreen.class)
public abstract class ConnectScreenMixin {
  @Inject(
      method =
          "connect(Lnet/minecraft/client/gui/screen/Screen;Lnet/minecraft/client/MinecraftClient;Lnet/minecraft/client/network/ServerAddress;Lnet/minecraft/client/network/ServerInfo;ZLnet/minecraft/client/network/CookieStorage;)V",
      at = @At("HEAD"),
      cancellable = true,
      require = 0)
  private static void waterclient$funTimeWarning(
      Screen screen,
      MinecraftClient minecraftClient,
      ServerAddress serverAddress,
      ServerInfo serverInfo,
      boolean flag,
      CookieStorage cookieStorage,
      CallbackInfo callbackInfo) {
    if (!ServerDetection.enabled) {
      if (!(minecraftClient.currentScreen instanceof ConnectScreen)) {
        if (cookieStorage != null) {
        } else {
        }
        if (ServerDetection.canAddress(serverAddress, serverInfo)) {
          callbackInfo.cancel();
          minecraftClient.setScreen(
              new FunTimeWarningScreen(screen, serverAddress, serverInfo, flag, cookieStorage));
        }
      }
    }
  }
}
