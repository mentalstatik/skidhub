package water.client.mixin;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.Mouse;
import net.minecraft.client.gui.screen.ChatScreen;
import net.minecraft.client.input.MouseInput;
import org.lwjgl.glfw.GLFW;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import water.client.internal.MusicScreens;
import water.client.internal.SpotifyQueuePanel;
import water.client.module.features.FreecamModule;
import water.client.module.features.MusicHUDModule;

@org.spongepowered.asm.mixin.Mixin(Mouse.class)
public class MouseHudEditorMouseButtonClickMixin {
  private static double toScaledX(MinecraftClient minecraftClient, double doubleValue) {
    if (minecraftClient != null && minecraftClient.getWindow() != null) {
      double width = minecraftClient.getWindow().getWidth();
      return width <= 0.0
          ? doubleValue
          : doubleValue * (minecraftClient.getWindow().getScaledWidth() / width);
    } else {
      return doubleValue;
    }
  }

  private static double toScaledY(MinecraftClient minecraftClient, double doubleValue) {
    if (minecraftClient != null && minecraftClient.getWindow() != null) {
      double height = minecraftClient.getWindow().getHeight();
      return height <= 0.0
          ? doubleValue
          : doubleValue * (minecraftClient.getWindow().getScaledHeight() / height);
    } else {
      return doubleValue;
    }
  }

  @Inject(method = "onMouseButton", at = @At("HEAD"), cancellable = true, require = 0)
  private void water$hudEditorMouseButtonClick(
      long longValue, MouseInput mouseInput, int intValue, CallbackInfo callbackInfo) {
    MinecraftClient instance = MinecraftClient.getInstance();
    if (instance != null && instance.currentScreen instanceof ChatScreen) {
      if (intValue == 1) {
        double doubleValue = toScaledX(instance, instance.mouse.getX());
        double doubleValue2 = toScaledY(instance, instance.mouse.getY());
        int intValue2 = mouseInput.button();
        if (MusicHUDModule.isEnabled(doubleValue, doubleValue2, intValue2)) {
          callbackInfo.cancel();
          return;
        }
        if (SpotifyQueuePanel.canUpdateUpdatedAtMillis(doubleValue, doubleValue2, intValue2)) {
          callbackInfo.cancel();
          return;
        }
        if (MusicScreens.INSTANCE.canScreen(doubleValue, doubleValue2, intValue2)) {
          callbackInfo.cancel();
        }
      } else if (intValue == 0) {
        SpotifyQueuePanel.resetPrimaryEnabled();
        MusicScreens.INSTANCE.resetString();
      }
    }
  }

  @Inject(method = "onCursorPos", at = @At("HEAD"), require = 0)
  private void water$hudEditorCursorPos(
      long window, double doubleValue, double doubleValue2, CallbackInfo callbackInfo) {
    MinecraftClient instance = MinecraftClient.getInstance();
    if (instance != null && instance.player != null) {
      if (instance.currentScreen instanceof ChatScreen) {
        boolean primaryEnabled = SpotifyQueuePanel.isPrimaryEnabled();
        boolean flag = MusicScreens.INSTANCE.canFeatureModuleArray();
        if (primaryEnabled || flag) {
          if (GLFW.glfwGetMouseButton(window, 0) != 1) {
            SpotifyQueuePanel.resetPrimaryEnabled();
            MusicScreens.INSTANCE.resetString();
          } else {
            if (primaryEnabled) {
              SpotifyQueuePanel.canWindow(
                  toScaledX(instance, doubleValue), toScaledY(instance, doubleValue2));
            } else {
              MusicScreens.INSTANCE.getWindow(
                  toScaledX(instance, doubleValue), toScaledY(instance, doubleValue2));
            }
          }
        }
      }
    }
  }

  @Inject(method = "onMouseScroll", at = @At("HEAD"), cancellable = true)
  private void water$useScrollForFreecamSpeed(
      long longValue, double doubleValue, double doubleValue2, CallbackInfo callbackInfo) {
    MinecraftClient instance = MinecraftClient.getInstance();
    if (FreecamModule.INSTANCE != null && FreecamModule.INSTANCE.isEnabled()) {
      if (instance.currentScreen == null
          && instance.player != null
          && instance.world != null
          && instance.isWindowFocused()) {
        if (longValue == instance.getWindow().getHandle()
            && Double.isFinite(doubleValue2)
            && doubleValue2 != 0.0) {
          FreecamModule.INSTANCE.clampForPlayer(doubleValue2);
          callbackInfo.cancel();
        }
      }
    }
  }

  @Inject(method = "onMouseScroll", at = @At("HEAD"), cancellable = true)
  private void water$hudEditorMouseScroll(
      long longValue, double doubleValue, double doubleValue2, CallbackInfo callbackInfo) {
    MinecraftClient instance = MinecraftClient.getInstance();
    if (instance != null && instance.currentScreen instanceof ChatScreen) {
      double doubleValue3 = doubleValue2 != 0.0 ? doubleValue2 : doubleValue;
      if (doubleValue3 != 0.0) {
        double doubleValue4 = toScaledX(instance, instance.mouse.getX());
        double doubleValue5 = toScaledY(instance, instance.mouse.getY());
        if (MusicHUDModule.isEnabled(doubleValue3)) {
          callbackInfo.cancel();
        } else if (SpotifyQueuePanel.matchesDistance(doubleValue4, doubleValue5, doubleValue3)) {
          callbackInfo.cancel();
        } else {
          if (MusicScreens.INSTANCE.isFinite(doubleValue4, doubleValue5, doubleValue3)) {
            callbackInfo.cancel();
          }
        }
      }
    }
  }
}
