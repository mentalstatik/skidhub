package water.client.mixin;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.hud.debug.FpsDebugHudEntry;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;
import water.client.internal.FpsFixModule;

@org.spongepowered.asm.mixin.Mixin(FpsDebugHudEntry.class)
public abstract class FpsDebugHudEntryMixin {
  @Redirect(
      method = "render",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/client/MinecraftClient;getCurrentFps()I"))
  private int water$displayFps(MinecraftClient minecraftClient) {
    return FpsFixModule.isEnabled(minecraftClient.getCurrentFps());
  }
}
