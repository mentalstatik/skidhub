package water.client.mixin;

import net.minecraft.client.gui.hud.ChatHud;
import net.minecraft.text.OrderedText;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArgs;
import org.spongepowered.asm.mixin.injection.invoke.arg.Args;
import water.client.internal.ChatHudAnimation;

@org.spongepowered.asm.mixin.Mixin(ChatHud.class)
public abstract class ChatHudAnimateHeaderMixin {
  @ModifyArgs(
      method = "accept",
      at =
          @At(
              value = "INVOKE",
              target =
                  "Lnet/minecraft/client/gui/hud/ChatHud$Backend;text(IFLnet/minecraft/text/OrderedText;)Z"),
      require = 0)
  private void waterclient_animateHeader(Args args) {
    OrderedText orderedText = args.get(2);
    if (orderedText != null && ChatHudAnimation.hasSentinel(orderedText)) {
      args.set(2, ChatHudAnimation.animate(orderedText));
    }
  }
}
