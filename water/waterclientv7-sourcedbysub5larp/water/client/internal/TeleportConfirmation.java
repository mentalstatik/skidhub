package water.client.internal;

import java.util.Map;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.dialog.type.Dialog;

@Environment(EnvType.CLIENT)
final class TeleportConfirmation {
  private final CombatNotificationModule combatNotificationModule;
  private Object object;
  private boolean enabled;

  TeleportConfirmation(CombatNotificationModule combatNotificationModule2) {
    this.combatNotificationModule = combatNotificationModule2;
  }

  void resetObject() {
    Object object2 = null;
    this.object = object2;
    this.enabled = false;
  }

  boolean canActionKey(MinecraftClient minecraftClient) {
    TpaHereBotModule.ensureInitialized();
    TeleportRequestTracker.DialogSnapshot dialogSnapshot =
        TeleportRequestTracker.current(minecraftClient);
    if (dialogSnapshot != null && dialogSnapshot.titled("teleport")) {
      Dialog dialog = dialogSnapshot.dialog();
      if (dialog == this.object) {
        return true;
      }
      TeleportRequestTracker.DialogButton dialogButton =
          dialogSnapshot.labelled("confirm", "yes", "accept");
      if (dialogButton == null) {
        return false;
      }
      if (!this.enabled) {
        this.enabled = true;
        DeferredActionQueue.getActionKey().tertiaryGetActionKey().getActionKey();
      }
      this.object = dialogSnapshot.dialog();
      TeleportRequestTracker.press(minecraftClient, dialogSnapshot, dialogButton, Map.of());
      return true;
    } else {
      return false;
    }
  }
}
