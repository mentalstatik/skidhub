package water.client.mixin;

import net.minecraft.client.network.message.MessageHandler;
import net.minecraft.text.Text;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import water.client.legacy.module.StreamerModeModule;

@org.spongepowered.asm.mixin.Mixin(MessageHandler.class)
public abstract class MessageHandlerPlayerChatRankMixin {
  @ModifyArg(
      method = "processChatMessageInternal",
      at =
          @At(
              value = "INVOKE",
              target =
                  "Lnet/minecraft/client/gui/hud/ChatHud;addMessage(Lnet/minecraft/text/Text;Lnet/minecraft/network/message/MessageSignatureData;Lnet/minecraft/client/gui/hud/MessageIndicator;)V",
              ordinal = 0),
      require = 0)
  private Text waterclient_playerChatRank(Text text) {
    return StreamerModeModule.getGameProfile(text);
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
  private Text waterclient_systemChatRank(Text text) {
    return StreamerModeModule.getGameProfile(text);
  }
}
