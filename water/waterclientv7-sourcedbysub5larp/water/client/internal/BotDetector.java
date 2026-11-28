package water.client.internal;

import java.util.HashSet;
import java.util.Set;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import water.client.internal.alternate.AuraModule;

@Environment(EnvType.CLIENT)
public class BotDetector implements AlternateMinecraftAccess {
  private static final BotDetector INSTANCE = new BotDetector();
  public final Set<String> strings = new HashSet<>();

  private BotDetector() {}

  public static BotDetector getINSTANCE() {
    return INSTANCE;
  }

  public void isAlive(String text) {
    if (instance.player != null && instance.player.isAlive() && instance.world != null) {
      AuraModule.enabled = true;
      this.strings.add(text);
      this.getWindow(false);
    }
  }

  public void isAliveForPlayer(String text) {
    if (instance.player != null && instance.player.isAlive() && instance.world != null) {
      this.strings.remove(text);
      if (this.strings.isEmpty() && instance.currentScreen == null) {
        this.getWindow(true);
        AuraModule.enabled = false;
      }
    }
  }

  public boolean matchesState() {
    return !this.strings.isEmpty();
  }

  private void getWindow(boolean flag) {
    KeyBinding[] keyBindingArray = new KeyBinding[6];
    keyBindingArray[0] = instance.options.forwardKey;
    keyBindingArray[1] = instance.options.backKey;
    keyBindingArray[2] = instance.options.leftKey;
    keyBindingArray[3] = instance.options.rightKey;
    keyBindingArray[4] = instance.options.jumpKey;
    keyBindingArray[5] = instance.options.sprintKey;
    instance.getWindow().getHandle();
    for (KeyBinding keyBinding : keyBindingArray) {
      boolean pressed =
          flag
              && InputUtil.isKeyPressed(
                  MinecraftClient.getInstance().getWindow(), keyBinding.getDefaultKey().getCode());
      keyBinding.setPressed(pressed);
    }
  }
}
