package water.client.mixin;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.Mouse;
import net.minecraft.client.input.MouseInput;
import org.lwjgl.glfw.GLFW;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import water.client.internal.AlternateEventManager;
import water.client.internal.CursorLockEvent;
import water.client.internal.GuiMouseClickEvent;

@Environment(EnvType.CLIENT)
@org.spongepowered.asm.mixin.Mixin(Mouse.class)
public class MouseHandleMenuMouseClickMixin {
  @Inject(method = "onMouseButton", at = @At("HEAD"), cancellable = true)
  private void handleMenuMouseClick(
      long window, MouseInput mouseInput, int intValue, CallbackInfo callbackInfo) {
    double[] xpos = new double[1];
    double[] ypos = new double[1];
    GLFW.glfwGetCursorPos(window, xpos, ypos);
    GuiMouseClickEvent guiMouseClickEvent =
        new GuiMouseClickEvent(
            window, mouseInput.button(), intValue, mouseInput.modifiers(), xpos[0], ypos[0]);
    AlternateEventManager.computeGetClass(guiMouseClickEvent);
    if (guiMouseClickEvent.isCancelled()) {
      callbackInfo.cancel();
    }
  }

  @Inject(method = "lockCursor", at = @At("HEAD"), cancellable = true)
  private void preventCursorLock(CallbackInfo callbackInfo) {
    MinecraftClient instance = MinecraftClient.getInstance();
    long longValue = 0L;
    if (instance != null && instance.getWindow() != null) {
      longValue = instance.getWindow().getHandle();
    }
    CursorLockEvent cursorLockEvent = new CursorLockEvent(instance, longValue);
    AlternateEventManager.computeGetClass(cursorLockEvent);
    if (cursorLockEvent.isCancelled()) {
      callbackInfo.cancel();
    }
  }
}
