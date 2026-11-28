package water.client.mixin;

import net.minecraft.client.gui.hud.ChatHud;
import net.minecraft.client.gui.hud.ChatHudLine;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import water.client.internal.ChatHeadPlayer;
import water.client.internal.ChatHeads;

@org.spongepowered.asm.mixin.Mixin(ChatHud.class)
public abstract class ChatHudTransferMessageOwnerMixin {
  @Inject(method = "addVisibleMessage", at = @At("HEAD"), require = 0)
  private void chatheads_transferMessageOwner(ChatHudLine chatHudLine, CallbackInfo callbackInfo) {
    ChatHeads.INSTANCE = ChatHeads.second;
  }

  @ModifyArg(
      method = "addMessage",
      at =
          @At(
              value = "INVOKE",
              target =
                  "Lnet/minecraft/client/gui/hud/ChatHud;addVisibleMessage(Lnet/minecraft/client/gui/hud/ChatHudLine;)V"),
      require = 0)
  private ChatHudLine chatheads_setOwner(ChatHudLine chatHudLine) {
    ChatHeads.applyChatHeads(chatHudLine, ChatHeads.second);
    return chatHudLine;
  }

  @ModifyArg(
      method = "addMessage",
      at =
          @At(
              value = "INVOKE",
              target =
                  "Lnet/minecraft/client/gui/hud/ChatHud;addMessage(Lnet/minecraft/client/gui/hud/ChatHudLine;)V"),
      require = 0)
  private ChatHudLine chatheads_setOwner2(ChatHudLine chatHudLine) {
    ChatHeads.applyChatHeads(chatHudLine, ChatHeads.second);
    return chatHudLine;
  }

  @Inject(method = "addMessage", at = @At("RETURN"), require = 0)
  private void chatheads_forgetSender(CallbackInfo callbackInfo) {
    ChatHeads.second = ChatHeadPlayer.INSTANCE;
  }
}
