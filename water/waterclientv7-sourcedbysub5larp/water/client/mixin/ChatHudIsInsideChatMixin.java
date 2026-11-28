package water.client.mixin;

import net.minecraft.client.gui.hud.ChatHud;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import water.client.internal.ChatHeads;

@org.spongepowered.asm.mixin.Mixin(ChatHud.class)
public abstract class ChatHudIsInsideChatMixin {
  @Inject(method = "render", at = @At("HEAD"), require = 0)
  public void chatheads_isInsideChat(CallbackInfo callbackInfo) {
    ChatHeads.tertiaryEnabled = true;
  }

  @Inject(method = "render", at = @At("RETURN"), require = 0)
  public void chatheads_isOutsideChat(CallbackInfo callbackInfo) {
    ChatHeads.tertiaryEnabled = false;
  }
}
