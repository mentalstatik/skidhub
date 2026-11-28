package water.client.mixin;

import net.minecraft.client.gui.hud.ChatHud;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import water.client.internal.CommandHistory;

@org.spongepowered.asm.mixin.Mixin(ChatHud.class)
public class ChatHudPersistMixin {
  @Inject(method = "addToMessageHistory", at = @At("HEAD"), require = 0)
  private void waterclient_persist(String text, CallbackInfo callbackInfo) {
    if (!CommandHistory.primaryEnabled) {
      CommandHistory.readAllLines(text);
    }
  }
}
