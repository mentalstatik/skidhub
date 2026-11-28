package water.client.mixin;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.Mouse;
import org.lwjgl.glfw.GLFW;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import water.client.internal.AlternateDragManager;
import water.client.internal.AlternateEventManager;
import water.client.internal.GuiMouseScrollEvent;

@Environment(EnvType.CLIENT)
@org.spongepowered.asm.mixin.Mixin(Mouse.class)
public class MouseHandleMenuMouseScrollMixin {
  @Inject(method = "onMouseScroll", at = @At("HEAD"), cancellable = true)
  private void handleMenuMouseScroll(
      long window, double doubleValue, double doubleValue2, CallbackInfo callbackInfo) {
    double[] xpos = new double[1];
    double[] ypos = new double[1];
    GLFW.glfwGetCursorPos(window, xpos, ypos);
    MinecraftClient instance = MinecraftClient.getInstance();
    double doubleValue3 = xpos[0];
    double doubleValue4 = ypos[0];
    if (instance != null && instance.currentScreen != null) {
      AlternateDragManager instance2 = AlternateDragManager.getINSTANCE();
      if (instance2.isFinite(
          doubleValue3, doubleValue4, (doubleValue2 != 0.0 ? doubleValue2 : doubleValue))) {
        callbackInfo.cancel();
        return;
      }
    }
    GuiMouseScrollEvent guiMouseScrollEvent =
        new GuiMouseScrollEvent(window, doubleValue, doubleValue2, doubleValue3, doubleValue4);
    AlternateEventManager.computeGetClass(guiMouseScrollEvent);
    if (guiMouseScrollEvent.isCancelled()) {
      callbackInfo.cancel();
    }
  }
}
