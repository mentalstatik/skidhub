package water.client.mixin;

import net.minecraft.client.WindowEventHandler;
import net.minecraft.client.WindowSettings;
import net.minecraft.client.util.MonitorTracker;
import net.minecraft.client.util.Window;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import water.client.internal.WindowAppearance;

@org.spongepowered.asm.mixin.Mixin(Window.class)
public abstract class WindowMixin {
  @Shadow @Final private long handle;

  @ModifyVariable(method = "<init>", at = @At("HEAD"), argsOnly = true, ordinal = 0, require = 0)
  private static String waterclient_forceInitialTitle(String text) {
    return WindowAppearance.getString();
  }

  @ModifyVariable(method = "setTitle", at = @At("HEAD"), argsOnly = true, require = 0)
  private String waterclient_forceTitle(String text) {
    return WindowAppearance.getString();
  }

  @Inject(method = "<init>", at = @At("TAIL"), require = 0)
  private void waterclient_applyDarkTitleBar(
      WindowEventHandler windowEventHandler,
      MonitorTracker monitorTracker,
      WindowSettings windowSettings,
      String text,
      String text2,
      CallbackInfo callbackInfo) {
    WindowAppearance.canProperty(this.handle);
  }
}
