package water.client.mixin;

import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.client.network.message.MessageHandler;
import net.minecraft.network.message.SignedMessage;
import net.minecraft.text.Text;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import water.client.internal.ChatHeads;

@org.spongepowered.asm.mixin.Mixin(MessageHandler.class)
public abstract class MessageHandlerHandleAddedPlayerMessageMixin {
  @ModifyArg(
      method = "processChatMessageInternal",
      at =
          @At(
              value = "INVOKE",
              target =
                  "Lnet/minecraft/client/gui/hud/ChatHud;addMessage(Lnet/minecraft/text/Text;Lnet/minecraft/network/message/MessageSignatureData;Lnet/minecraft/client/gui/hud/MessageIndicator;)V",
              ordinal = 0),
      require = 0)
  public Text chatheads_handleAddedPlayerMessage(
      Text text, @Local(argsOnly = true) SignedMessage signedMessage) {
    return ChatHeads.getSenderDetection(text, ChatHeads.chatheads_getOwner(signedMessage));
  }

  @ModifyArg(
      method = "onGameMessage",
      at =
          @At(
              value = "INVOKE",
              target =
                  "Lnet/minecraft/client/gui/hud/ChatHud;addMessage(Lnet/minecraft/text/Text;)V",
              ordinal = 0),
      require = 0)
  public Text chatheads_handleAddedSystemMessage(Text text) {
    ChatHeads.chatHeadsOptions.handleSystemMessages();
    return ChatHeads.getSenderDetection(text, null);
  }
}
