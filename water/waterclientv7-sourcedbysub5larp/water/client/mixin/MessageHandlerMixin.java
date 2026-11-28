package water.client.mixin;

import net.minecraft.client.network.message.MessageHandler;
import net.minecraft.text.Text;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import water.client.internal.ChatHeads;

@org.spongepowered.asm.mixin.Mixin(MessageHandler.class)
public abstract class MessageHandlerMixin {
  @ModifyArg(
      method = "method_45745",
      at =
          @At(
              value = "INVOKE",
              target =
                  "Lnet/minecraft/client/gui/hud/ChatHud;addMessage(Lnet/minecraft/text/Text;)V",
              ordinal = 0),
      require = 0)
  public Text chatheads_handleAddedDisguisedMessage(Text text) {
    return ChatHeads.getSenderDetection(text, null);
  }
}
