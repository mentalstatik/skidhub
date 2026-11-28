package water.client.mixin;

import net.minecraft.client.gui.screen.ingame.BookScreen;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import water.client.internal.ChatHeads;

@org.spongepowered.asm.mixin.Mixin(BookScreen.class)
public abstract class BookScreenMixin {
  @Inject(method = "render", at = @At("HEAD"), require = 0)
  public void chatheads_isInsideBook(CallbackInfo callbackInfo) {
    ChatHeads.tertiaryEnabled = true;
  }

  @Inject(method = "render", at = @At("RETURN"), require = 0)
  public void chatheads_isOutsideBook(CallbackInfo callbackInfo) {
    ChatHeads.tertiaryEnabled = false;
  }
}
