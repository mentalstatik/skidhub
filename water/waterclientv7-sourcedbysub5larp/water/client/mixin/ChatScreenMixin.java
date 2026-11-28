package water.client.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.ChatScreen;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import water.client.internal.ChatAnimationConfig;
import water.client.legacy.module.BetterMinecraftModule;

@org.spongepowered.asm.mixin.Mixin(ChatScreen.class)
public abstract class ChatScreenMixin {
  @Unique private boolean waterclient_chatAnimWasOpenedLastFrame = false;
  @Unique private long waterclient_chatAnimLastOpenTime = 0L;
  @Unique private float waterclient_chatAnimDisplacement = 0.0F;

  @Unique
  private float waterclient_chatAnimCalculateDisplacement() {
    ChatAnimationConfig chatAnimationConfig = ChatAnimationConfig.getChatAnimationConfig();
    if (BetterMinecraftModule.canINSTANCE() && chatAnimationConfig.enableTextFieldAnimation) {
      MinecraftClient instance = MinecraftClient.getInstance();
      if (instance.player != null
          && !this.waterclient_chatAnimWasOpenedLastFrame
          && !instance.player.isSleeping()) {
        this.waterclient_chatAnimWasOpenedLastFrame = true;
        this.waterclient_chatAnimLastOpenTime = System.currentTimeMillis();
      }
      float fadeTimeTextField = chatAnimationConfig.fadeTimeTextField;
      float floatValue = instance.getWindow().getFramebufferHeight() / 1080.0F;
      float floatValue2 =
          Math.min(
              (float) (System.currentTimeMillis() - this.waterclient_chatAnimLastOpenTime),
              fadeTimeTextField);
      float floatValue3 = 1.0F - floatValue2 / fadeTimeTextField;
      return (2.70158F * floatValue3 * floatValue3 * floatValue3
              - 1.70158F * floatValue3 * floatValue3)
          * 8.0F
          * floatValue;
    } else {
      return 0.0F;
    }
  }

  @WrapOperation(
      method = "render",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/DrawContext;fill(IIIII)V"),
      require = 0)
  private void waterclient_chatAnimWrapBackgroundFill(
      DrawContext drawContext,
      int intValue,
      int intValue2,
      int intValue3,
      int intValue4,
      int intValue5,
      Operation<Void> operation) {
    this.waterclient_chatAnimDisplacement = this.waterclient_chatAnimCalculateDisplacement();
    if (this.waterclient_chatAnimDisplacement != 0.0F) {
      drawContext.getMatrices().pushMatrix();
      drawContext.getMatrices().translate(0.0F, this.waterclient_chatAnimDisplacement);
      operation.call(drawContext, intValue, intValue2, intValue3, intValue4, intValue5);
      drawContext.getMatrices().popMatrix();
    } else {
      operation.call(drawContext, intValue, intValue2, intValue3, intValue4, intValue5);
    }
  }

  @WrapOperation(
      method = "render",
      at =
          @At(
              value = "INVOKE",
              target =
                  "Lnet/minecraft/client/gui/screen/Screen;render(Lnet/minecraft/client/gui/DrawContext;IIF)V"),
      require = 0)
  private void waterclient_chatAnimWrapSuperAndSuggestions(
      ChatScreen chatScreen,
      DrawContext drawContext,
      int intValue,
      int intValue2,
      float floatValue,
      Operation<Void> operation) {
    if (this.waterclient_chatAnimDisplacement != 0.0F) {
      drawContext.getMatrices().pushMatrix();
      drawContext.getMatrices().translate(0.0F, this.waterclient_chatAnimDisplacement);
      operation.call(chatScreen, drawContext, intValue, intValue2, floatValue);
      drawContext.getMatrices().popMatrix();
    } else {
      operation.call(chatScreen, drawContext, intValue, intValue2, floatValue);
    }
  }

  @Inject(method = "removed", at = @At("HEAD"), require = 0)
  private void waterclient_chatAnimClosed(CallbackInfo callbackInfo) {
    this.waterclient_chatAnimWasOpenedLastFrame = false;
  }
}
