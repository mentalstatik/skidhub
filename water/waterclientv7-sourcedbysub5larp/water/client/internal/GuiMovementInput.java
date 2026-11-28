package water.client.internal;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.ChatScreen;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import net.minecraft.client.util.InputUtil.Key;
import org.lwjgl.glfw.GLFW;

public final class GuiMovementInput {
  private static final GuiMovementInput INSTANCE = new GuiMovementInput();
  private final MinecraftClient instance = MinecraftClient.getInstance();
  private boolean enabled;

  private GuiMovementInput() {}

  public static void getINSTANCE() {
    EventBus.getINSTANCE().subscribe(INSTANCE);
  }

  private boolean canCode(KeyBinding keyBinding) {
    if (keyBinding != null && !keyBinding.isUnbound()) {
      Key key = InputUtil.fromTranslationKey(keyBinding.getBoundKeyTranslationKey());
      long handle = this.instance.getWindow().getHandle();
      boolean flag;
      switch (key.getCategory()) {
        case KEYSYM:
          if (key.getCode() >= 0) {
            if (InputUtil.isKeyPressed(this.instance.getWindow(), key.getCode())) {
              flag = true;
              break;
            }
          }
          flag = false;
          break;
        case MOUSE:
          flag = GLFW.glfwGetMouseButton(handle, key.getCode()) == 1;
          break;
        default:
          flag = false;
      }
      return flag;
    } else {
      return false;
    }
  }

  private static void setPressed(KeyBinding keyBinding, boolean pressed) {
    if (keyBinding != null) {
      keyBinding.setPressed(pressed);
    }
  }

  @Subscribe
  private void onTick(PlayerUpdateEvent playerUpdateEvent) {
    if (playerUpdateEvent.matchesStateForPlayerUpdateEvent()) {
      if (this.instance.currentScreen instanceof ClickGuiScreen clickGuiScreen
          && !clickGuiScreen.allowsGameInput()) {
        this.setPressed();
        this.enabled = true;
      } else if (!this.canWindow()) {
        this.canCodeAndCanWindow();
      } else {
        this.enabled = true;
        this.canCode();
      }
    }
  }

  private void canCode() {
    KeyBinding forwardKey = this.instance.options.forwardKey;
    KeyBinding forwardKey2 = this.instance.options.forwardKey;
    GuiMovementInput guiMovementInput = this;
    boolean pressed = this.canCode(forwardKey2);
    setPressed(forwardKey, pressed);
    forwardKey = this.instance.options.backKey;
    KeyBinding backKey = this.instance.options.backKey;
    guiMovementInput = this;
    boolean pressed2 = this.canCode(backKey);
    setPressed(forwardKey, pressed2);
    forwardKey = this.instance.options.leftKey;
    KeyBinding leftKey = this.instance.options.leftKey;
    guiMovementInput = this;
    boolean pressed3 = this.canCode(leftKey);
    setPressed(forwardKey, pressed3);
    forwardKey = this.instance.options.rightKey;
    KeyBinding rightKey = this.instance.options.rightKey;
    guiMovementInput = this;
    boolean pressed4 = this.canCode(rightKey);
    setPressed(forwardKey, pressed4);
    forwardKey = this.instance.options.jumpKey;
    KeyBinding jumpKey = this.instance.options.jumpKey;
    guiMovementInput = this;
    boolean pressed5 = this.canCode(jumpKey);
    setPressed(forwardKey, pressed5);
    forwardKey = this.instance.options.sprintKey;
    KeyBinding sprintKey = this.instance.options.sprintKey;
    guiMovementInput = this;
    boolean pressed6 = this.canCode(sprintKey);
    setPressed(forwardKey, pressed6);
    forwardKey = this.instance.options.sneakKey;
    KeyBinding sneakKey = this.instance.options.sneakKey;
    guiMovementInput = this;
    boolean pressed7 = this.canCode(sneakKey);
    setPressed(forwardKey, pressed7);
  }

  private void setPressed() {
    if (this.instance.options != null) {
      KeyBinding forwardKey = this.instance.options.forwardKey;
      setPressed(forwardKey, false);
      KeyBinding backKey = this.instance.options.backKey;
      setPressed(backKey, false);
      KeyBinding leftKey = this.instance.options.leftKey;
      setPressed(leftKey, false);
      KeyBinding rightKey = this.instance.options.rightKey;
      setPressed(rightKey, false);
      KeyBinding jumpKey = this.instance.options.jumpKey;
      setPressed(jumpKey, false);
      KeyBinding sprintKey = this.instance.options.sprintKey;
      setPressed(sprintKey, false);
      KeyBinding sneakKey = this.instance.options.sneakKey;
      setPressed(sneakKey, false);
    }
  }

  private boolean canWindow() {
    if (this.instance.player != null) {
      if (this.instance.world != null) {
        if (this.instance.options != null) {
          if (this.instance.getWindow() != null) {
            if (this.instance.currentScreen != null) {
              if (!(this.instance.currentScreen instanceof ChatScreen)) {
                if (!(this.instance.currentScreen instanceof ClickGuiScreen clickGuiScreen)
                    || !clickGuiScreen.isTyping()) {
                  return true;
                }
              }
            }
          }
        }
      }
    }
    return false;
  }

  private void canCodeAndCanWindow() {
    if (!this.enabled) {
      this.enabled = false;
    } else {
      if (this.canWindowForInstance()) {
        this.canCode();
      } else {
        this.setPressed();
      }
      this.enabled = false;
    }
  }

  private boolean canWindowForInstance() {
    if (this.instance.player != null) {
      if (this.instance.world != null) {
        if (this.instance.options != null) {
          if (this.instance.getWindow() != null) {
            if (this.instance.currentScreen == null) {
              return true;
            }
          }
        }
      }
    }
    return false;
  }
}
