package water.client.mixin;

import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.hud.ChatHud;
import net.minecraft.client.gui.hud.ChatHud.Backend;
import net.minecraft.client.gui.hud.ChatHudLine;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.At.Shift;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import water.client.internal.ChatHeads;

@org.spongepowered.asm.mixin.Mixin(ChatHud.class)
public abstract class ChatHudCaptureGuiGraphicsMixin {
  @Inject(method = "render", at = @At("HEAD"), require = 0)
  private static void chatheads_captureGuiGraphics(
      CallbackInfo callbackInfo, @Local(argsOnly = true) DrawContext drawContext) {
    ChatHeads.drawContext = drawContext;
  }

  @Inject(method = "render", at = @At("HEAD"), require = 0)
  private static void chatheads_noGraphics(CallbackInfo callbackInfo) {
    ChatHeads.drawContext = null;
  }

  @Inject(method = "render", at = @At("HEAD"), require = 0)
  private static void chatheads_captureChatGraphicsAccess(
      CallbackInfo callbackInfo, @Local(argsOnly = true) Backend backend) {
    ChatHeads.backend = backend;
  }

  @ModifyArg(
      method = {"method_75802", "method_75802"},
      at =
          @At(
              value = "INVOKE",
              target = "Lnet/minecraft/client/gui/hud/ChatHud$Backend;fill(IIIII)V"),
      index = 2,
      require = 0)
  private static int chatheads_fixTextOverflow(int intValue) {
    return intValue + ChatHeads.getRenderPosition(ChatHeads.getChatHeadPlayer());
  }

  @Inject(method = "render", at = @At("RETURN"), require = 0)
  private static void chatheads_forgetGraphics(CallbackInfo callbackInfo) {
    ChatHeads.drawContext = null;
    ChatHeads.backend = null;
  }

  @Inject(
      method = "addMessage",
      at =
          @At(
              value = "INVOKE",
              target =
                  "Lnet/minecraft/client/gui/hud/ChatHud;addVisibleMessage(Lnet/minecraft/client/gui/hud/ChatHudLine;)V"),
      require = 0)
  private void chatheads_nonRefreshingPath(CallbackInfo callbackInfo) {
    ChatHeads.enabled = false;
  }

  @ModifyArg(
      method = "refresh",
      at =
          @At(
              value = "INVOKE",
              target =
                  "Lnet/minecraft/client/gui/hud/ChatHud;addVisibleMessage(Lnet/minecraft/client/gui/hud/ChatHudLine;)V"),
      require = 0)
  private ChatHudLine chatheads_transferMessageOwner(ChatHudLine chatHudLine) {
    ChatHeads.enabled = true;
    ChatHeads.INSTANCEChatHeadPlayer = ChatHeads.chatheads_getHeadData(chatHudLine);
    return chatHudLine;
  }

  @Inject(
      method = "refresh",
      at =
          @At(
              value = "INVOKE",
              target =
                  "Lnet/minecraft/client/gui/hud/ChatHud;addVisibleMessage(Lnet/minecraft/client/gui/hud/ChatHudLine;)V",
              shift = Shift.AFTER),
      require = 0)
  private void chatheads_finishedRefreshing(CallbackInfo callbackInfo) {
    ChatHeads.enabled = false;
  }
}
