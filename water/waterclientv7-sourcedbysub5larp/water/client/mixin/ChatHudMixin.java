package water.client.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.hud.ChatHud;
import net.minecraft.client.gui.hud.ChatHud.Backend;
import net.minecraft.text.Text;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import water.client.internal.ChatAnimationConfig;
import water.client.legacy.module.BetterMinecraftModule;

@org.spongepowered.asm.mixin.Mixin(ChatHud.class)
public abstract class ChatHudMixin {
  @Shadow private int scrolledLines;
  @Unique private long waterclient_chatAnimLastMessageTime = 0L;

  @Shadow
  public abstract int getLineHeight();

  @Unique
  private float waterclient_chatAnimCalculateDisplacement() {
    ChatAnimationConfig chatAnimationConfig = ChatAnimationConfig.getChatAnimationConfig();
    if (BetterMinecraftModule.canINSTANCE()
        && chatAnimationConfig.enableMessageAnimation
        && this.scrolledLines == 0) {
      float fadeTimeMessage = chatAnimationConfig.fadeTimeMessage;
      float floatValue = this.getLineHeight() * 0.8F;
      long longValue = System.currentTimeMillis() - this.waterclient_chatAnimLastMessageTime;
      float floatValue2 = Math.min((float) longValue / fadeTimeMessage, 1.0F);
      return floatValue - floatValue2 * floatValue;
    } else {
      return 0.0F;
    }
  }

  @WrapOperation(
      method =
          "render(Lnet/minecraft/client/gui/DrawContext;Lnet/minecraft/client/font/TextRenderer;IIIZZ)V",
      at =
          @At(
              value = "INVOKE",
              target =
                  "Lnet/minecraft/client/gui/hud/ChatHud;render(Lnet/minecraft/client/gui/hud/ChatHud$Backend;IIZ)V"),
      require = 0)
  private void waterclient_chatAnimWrapRender(
      ChatHud chatHud,
      Backend backend,
      int intValue,
      int intValue2,
      boolean flag,
      Operation<Void> operation,
      @Local(argsOnly = true) DrawContext drawContext) {
    float y = this.waterclient_chatAnimCalculateDisplacement();
    if (y != 0.0F) {
      drawContext.getMatrices().pushMatrix();
      drawContext.getMatrices().translate(0.0F, y);
    }
    operation.call(chatHud, backend, intValue, intValue2, flag);
    if (y != 0.0F) {
      drawContext.getMatrices().popMatrix();
    }
  }

  @Inject(method = "addMessage(Lnet/minecraft/text/Text;)V", at = @At("TAIL"), require = 0)
  private void waterclient_chatAnimAddMessage(Text text, CallbackInfo callbackInfo) {
    if (BetterMinecraftModule.canINSTANCE()) {
      this.waterclient_chatAnimLastMessageTime = System.currentTimeMillis();
    }
  }
}
