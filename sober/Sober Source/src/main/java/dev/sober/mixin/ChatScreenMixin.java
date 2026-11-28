package dev.sober.mixin;

import dev.sober.gui.HudRenderer;
import net.minecraft.client.gui.Click;
import net.minecraft.client.gui.screen.ChatScreen;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(ChatScreen.class)
public abstract class ChatScreenMixin {
   @Inject(
      method = "mouseClicked",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/screen/Screen;mouseClicked(Lnet/minecraft/client/gui/Click;Z)Z"),
      cancellable = true
   )
   private void sober$dragHud(Click click, boolean doubled, CallbackInfoReturnable<Boolean> cir) {
      if (HudRenderer.chatPress(click.x(), click.y(), click.button())) {
         cir.setReturnValue(true);
      }
   }

   @Inject(method = "mouseScrolled", at = @At("HEAD"), cancellable = true)
   private void sober$scaleHud(double mouseX, double mouseY, double horizontalAmount, double verticalAmount, CallbackInfoReturnable<Boolean> cir) {
      if (HudRenderer.chatScroll(mouseX, mouseY, verticalAmount)) {
         cir.setReturnValue(true);
      }
   }
}
