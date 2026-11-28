package water.client.mixin;

import com.llamalad7.mixinextras.sugar.Local;
import com.llamalad7.mixinextras.sugar.Share;
import com.llamalad7.mixinextras.sugar.ref.LocalIntRef;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.hud.ChatHudLine.Visible;
import net.minecraft.client.network.PlayerListEntry;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.At.Shift;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArgs;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.invoke.arg.Args;
import water.client.internal.ChatHeadPlayer;
import water.client.internal.ChatHeadPosition;
import water.client.internal.ChatHeads;

@org.spongepowered.asm.mixin.Mixin(targets = "net/minecraft/client/gui/hud/ChatHud$ChatState")
public abstract class ChatHudChatStateMixin {
  @ModifyArgs(
      method = "accept",
      at =
          @At(
              value = "INVOKE",
              target =
                  "Lnet/minecraft/client/gui/hud/ChatHud$Backend;text(IFLnet/minecraft/text/OrderedText;)Z"),
      require = 0)
  private void chatheads_renderChatHeadAndOffsetChatMessage(
      Args args,
      @Local(argsOnly = true) Visible visible,
      @Share("chatOffset") LocalIntRef localIntRef) {
    if (ChatHeads.chatHeadsOptions.renderPosition() == ChatHeadPosition.BEFORE_LINE) {
      int y = args.<Integer>get(0);
      float alpha = args.<Float>get(1);
      ChatHeadPlayer chatHeadPlayer = ChatHeads.chatheads_getHeadData(visible);
      localIntRef.set(ChatHeads.canRenderPositionWithChatHeadPlayer(chatHeadPlayer));
      if (ChatHeads.drawContext != null && chatHeadPlayer != ChatHeadPlayer.INSTANCE) {
        PlayerListEntry playerListEntry = chatHeadPlayer.playerListEntry;
        DrawContext drawContext = ChatHeads.drawContext;
        ChatHeads.drawShadow(drawContext, y, playerListEntry, alpha);
      }
      ChatHeads.backend.updatePose(matrix3x2f -> matrix3x2f.translate(localIntRef.get(), 0.0F));
    }
  }

  @Inject(
      method = "accept",
      at =
          @At(
              value = "INVOKE",
              target =
                  "Lnet/minecraft/client/gui/hud/ChatHud$Backend;text(IFLnet/minecraft/text/OrderedText;)Z",
              shift = Shift.AFTER),
      require = 0)
  private void chatheads_undoChatMessageOffset(
      CallbackInfo callbackInfo, @Share("chatOffset") LocalIntRef localIntRef) {
    if (ChatHeads.chatHeadsOptions.renderPosition() == ChatHeadPosition.BEFORE_LINE) {
      ChatHeads.backend.updatePose(matrix3x2f -> matrix3x2f.translate(-localIntRef.get(), 0.0F));
    }
  }

  @Inject(
      method = "accept",
      at =
          @At(
              value = "INVOKE",
              target =
                  "Lnet/minecraft/client/gui/hud/ChatHud$Backend;indicatorIcon(IIZLnet/minecraft/client/gui/hud/MessageIndicator;Lnet/minecraft/client/gui/hud/MessageIndicator$Icon;)V"),
      require = 0)
  private void chatheads_offsetTagIcon(
      CallbackInfo callbackInfo, @Share("chatOffset") LocalIntRef localIntRef) {
    if (ChatHeads.chatHeadsOptions.renderPosition() == ChatHeadPosition.BEFORE_LINE) {
      ChatHeads.backend.updatePose(matrix3x2f -> matrix3x2f.translate(localIntRef.get(), 0.0F));
    }
  }

  @Inject(
      method = "accept",
      at =
          @At(
              value = "INVOKE",
              target =
                  "Lnet/minecraft/client/gui/hud/ChatHud$Backend;indicatorIcon(IIZLnet/minecraft/client/gui/hud/MessageIndicator;Lnet/minecraft/client/gui/hud/MessageIndicator$Icon;)V",
              shift = Shift.AFTER),
      require = 0)
  private void chatheads_undoTagIconOffset(
      CallbackInfo callbackInfo, @Share("chatOffset") LocalIntRef localIntRef) {
    if (ChatHeads.chatHeadsOptions.renderPosition() == ChatHeadPosition.BEFORE_LINE) {
      ChatHeads.backend.updatePose(matrix3x2f -> matrix3x2f.translate(-localIntRef.get(), 0.0F));
    }
  }
}
