package water.client.mixin;

import net.minecraft.text.TextVisitFactory;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import water.client.internal.ChatMessageEvent;
import water.client.internal.EventBus;

@org.spongepowered.asm.mixin.Mixin(TextVisitFactory.class)
public class TextVisitFactoryMixin {
  @ModifyArg(
      method = "visitFormatted",
      at =
          @At(
              value = "INVOKE",
              target =
                  "Lnet/minecraft/text/TextVisitFactory;visitFormatted(Ljava/lang/String;ILnet/minecraft/text/Style;Lnet/minecraft/text/Style;Lnet/minecraft/text/CharacterVisitor;)Z",
              ordinal = 0),
      index = 0,
      require = 0)
  private static String waterclient_adjustText(String text) {
    EventBus instance = EventBus.getINSTANCE();
    if (!instance.matchesClassValue(ChatMessageEvent.class)) {
      return text;
    }
    ChatMessageEvent enabled = instance.isEnabled(new ChatMessageEvent(text));
    return enabled.getString();
  }
}
