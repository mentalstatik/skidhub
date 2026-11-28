package water.client.mixin;

import com.llamalad7.mixinextras.sugar.Share;
import com.llamalad7.mixinextras.sugar.ref.LocalRef;
import com.mojang.brigadier.suggestion.Suggestion;
import java.util.List;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.ChatInputSuggestor;
import net.minecraft.client.network.ClientPlayNetworkHandler;
import net.minecraft.client.network.PlayerListEntry;
import net.minecraft.client.util.math.Rect2i;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import water.client.internal.ChatHeads;

@org.spongepowered.asm.mixin.Mixin(
    targets = "net/minecraft/client/gui/screen/ChatInputSuggestor$SuggestionWindow")
public abstract class ChatInputSuggestorSuggestionWindowMixin {
  @Shadow @Final private Rect2i area;
  @Shadow @Final private List<Suggestion> suggestions;

  @ModifyVariable(method = "render", at = @At("HEAD"), argsOnly = true, require = 0)
  public DrawContext chatheads_captureGuiGraphics(
      DrawContext drawContext, @Share("graphics") LocalRef<DrawContext> localRef) {
    localRef.set(drawContext);
    return drawContext;
  }

  @Inject(method = "<init>", at = @At("RETURN"), require = 0)
  public void chatheads_fixOutOfBoundChatHeads(
      ChatInputSuggestor chatInputSuggestor,
      int intValue,
      int intValue2,
      int intValue3,
      List<Suggestion> list,
      boolean flag,
      CallbackInfo callbackInfo) {
    ClientPlayNetworkHandler networkHandler = MinecraftClient.getInstance().getNetworkHandler();
    if (networkHandler != null) {
      if (this.area != null && this.area.getX() - (ChatHeads.computeCount(false) + 2) < 3) {
        for (Suggestion suggestion : this.suggestions) {
          PlayerListEntry playerListEntry = networkHandler.getPlayerListEntry(suggestion.getText());
          if (playerListEntry != null) {
            this.area.setStartPos(3 + ChatHeads.computeCount(false) + 2, this.area.getY());
            break;
          }
        }
      }
    }
  }

  @ModifyVariable(method = "render", at = @At("STORE"), ordinal = 0, require = 0)
  public Suggestion chatheads_captureSuggestion(
      Suggestion suggestion, @Share("player") LocalRef<PlayerListEntry> localRef) {
    ClientPlayNetworkHandler networkHandler = MinecraftClient.getInstance().getNetworkHandler();
    if (networkHandler == null) {
      return suggestion;
    }
    localRef.set(networkHandler.getPlayerListEntry(suggestion.getText()));
    return suggestion;
  }

  @ModifyArg(
      method = "render",
      at =
          @At(
              value = "INVOKE",
              target = "Lnet/minecraft/client/gui/DrawContext;fill(IIIII)V",
              ordinal = 4),
      index = 0,
      require = 0)
  public int chatheads_enlargeBackground(
      int intValue, @Share("player") LocalRef<PlayerListEntry> localRef) {
    return localRef.get() != null ? intValue - (ChatHeads.computeCount(false) + 2) : intValue;
  }

  @ModifyArg(
      method = "render",
      at =
          @At(
              value = "INVOKE",
              target =
                  "Lnet/minecraft/client/gui/DrawContext;drawTextWithShadow(Lnet/minecraft/client/font/TextRenderer;Ljava/lang/String;III)I",
              ordinal = 0),
      index = 3,
      require = 0)
  public int chatheads_renderChatHead(
      int y,
      @Share("player") LocalRef<PlayerListEntry> localRef,
      @Share("graphics") LocalRef<DrawContext> localRef2) {
    int x = (this.area != null ? this.area.getX() : 0) - ChatHeads.computeCount(false);
    if (localRef.get() != null && localRef2.get() != null) {
      ChatHeads.renderChatHead(localRef2.get(), x, y, localRef.get(), 1.0F, false);
    }
    return y;
  }
}
