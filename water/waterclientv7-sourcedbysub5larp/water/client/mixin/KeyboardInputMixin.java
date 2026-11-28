package water.client.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.input.KeyboardInput;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import net.minecraft.client.util.InputUtil.Key;
import net.minecraft.util.PlayerInput;
import org.lwjgl.glfw.GLFW;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import water.client.internal.ClickGuiInput;
import water.client.internal.ClickGuiScreen;
import water.client.internal.CrosshairEditorScreen;
import water.client.internal.EmotionScreen;
import water.client.internal.EventBus;
import water.client.internal.PlayerInputEvent;

@org.spongepowered.asm.mixin.Mixin(KeyboardInput.class)
public abstract class KeyboardInputMixin {
  @ModifyExpressionValue(
      method = "tick",
      at = @At(value = "NEW", target = "(ZZZZZZZ)Lnet/minecraft/util/PlayerInput;"),
      require = 0)
  private PlayerInput waterclient_tickHook(PlayerInput playerInput) {
    MinecraftClient instance = MinecraftClient.getInstance();
    if (ClickGuiInput.canCapturesOverlayInput()) {
      playerInput = new PlayerInput(false, false, false, false, false, false, false);
    }
    if (instance != null && instance.currentScreen != null) {
      playerInput =
          !ClickGuiInput.isWindowFocused()
                  && !(instance.currentScreen instanceof ClickGuiScreen clickGuiScreen
                      && clickGuiScreen.allowsGameInput())
                  && !(instance.currentScreen instanceof CrosshairEditorScreen)
                  && !(instance.currentScreen instanceof EmotionScreen)
              ? new PlayerInput(false, false, false, false, false, false, false)
              : this.waterclient_readRawMovement();
    }
    EventBus eventBus;
    if (!(eventBus = EventBus.getINSTANCE()).matchesClassValue(PlayerInputEvent.class)) {
      return playerInput;
    }
    PlayerInputEvent enabled = eventBus.isEnabled(new PlayerInputEvent(playerInput));
    return enabled.getPlayerInput();
  }

  @Unique
  private PlayerInput waterclient_readRawMovement() {
    MinecraftClient instance = MinecraftClient.getInstance();
    return instance != null && instance.getWindow() != null
        ? new PlayerInput(
            this.waterclient_isRawKeyDown(instance, instance.options.forwardKey),
            this.waterclient_isRawKeyDown(instance, instance.options.backKey),
            this.waterclient_isRawKeyDown(instance, instance.options.leftKey),
            this.waterclient_isRawKeyDown(instance, instance.options.rightKey),
            this.waterclient_isRawKeyDown(instance, instance.options.jumpKey),
            this.waterclient_isRawKeyDown(instance, instance.options.sneakKey),
            this.waterclient_isRawKeyDown(instance, instance.options.sprintKey))
        : new PlayerInput(false, false, false, false, false, false, false);
  }

  @Unique
  private boolean waterclient_isRawKeyDown(MinecraftClient minecraftClient, KeyBinding keyBinding) {
    if (keyBinding != null && !keyBinding.isUnbound()) {
      Key key = InputUtil.fromTranslationKey(keyBinding.getBoundKeyTranslationKey());
      boolean flag;
      switch (key.getCategory()) {
        case KEYSYM:
          flag = InputUtil.isKeyPressed(minecraftClient.getWindow(), key.getCode());
          break;
        case MOUSE:
          flag =
              GLFW.glfwGetMouseButton(minecraftClient.getWindow().getHandle(), key.getCode()) == 1;
          break;
        default:
          flag = false;
      }
      return flag;
    } else {
      return false;
    }
  }
}
