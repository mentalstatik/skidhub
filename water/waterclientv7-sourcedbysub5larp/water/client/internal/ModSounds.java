package water.client.internal;

import net.minecraft.client.MinecraftClient;
import net.minecraft.sound.SoundEvent;
import net.minecraft.util.Identifier;
import water.client.module.features.WaterModule;

public final class ModSounds {
  private static final Identifier uiGuiOpenIdentifier = Identifier.of("water", "ui.gui_open");
  private static final Identifier uiGuiCloseIdentifier = Identifier.of("water", "ui.gui_close");
  private static final Identifier uiModuleOnIdentifier = Identifier.of("water", "ui.module_on");

  private ModSounds() {}

  public static void playSound() {
    Identifier identifier = uiGuiOpenIdentifier;
    playSound(identifier, 0.85F);
  }

  public static void playSoundForModSounds() {
    Identifier identifier = uiGuiCloseIdentifier;
    playSound(identifier, 0.8F);
  }

  public static void primaryPlaySound() {
    Identifier identifier = uiModuleOnIdentifier;
    playSound(identifier, 0.7F);
  }

  private static void playSound(Identifier id, float volume) {
    StorageRenderer.ensureInitialized();
    if (WaterModule.isUiSounds()) {
      MinecraftClient instance = MinecraftClient.getInstance();
      if (instance != null && instance.player != null) {
        try {
          instance.player.playSound(SoundEvent.of(id), volume, 1.0F);
        } catch (Throwable failure) {
        }
      }
    }
  }
}
