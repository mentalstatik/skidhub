package water.client.mixin;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.TitleScreen;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import water.client.internal.MainMenuScreen;

@org.spongepowered.asm.mixin.Mixin(TitleScreen.class)
public abstract class TitleScreenMixin {
  @Inject(method = "init", at = @At("HEAD"), cancellable = true)
  private void water$openMenu(CallbackInfo callbackInfo) {
    MinecraftClient.getInstance().setScreen(new MainMenuScreen());
    callbackInfo.cancel();
  }
}
