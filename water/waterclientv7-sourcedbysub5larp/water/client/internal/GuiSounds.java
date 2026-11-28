package water.client.internal;

import java.util.LinkedHashMap;
import java.util.Map;
import net.minecraft.sound.SoundEvent;
import water.client.legacy.module.ClientSoundsModule;

public final class GuiSounds {
  private static final Map<String, GuiSounds.Sound> SOUNDS_BY_STRING = new LinkedHashMap<>();
  private static final Map<String, Long> LONG_VALUES_BY_STRING =
      Map.of("slider", 40L, "search_typing", 40L);
  private static final Map<String, Long> LONG_VALUES_BY_STRINGMap = new LinkedHashMap<>();

  private GuiSounds() {}

  public static void applyGuiSounds(
      String val$block, SoundEvent soundEvent2, float floatValue, float pitch2) {
    SOUNDS_BY_STRING.put(val$block, new GuiSounds.Sound(soundEvent2, floatValue, pitch2));
  }

  public static void getSoundManager(String val$block) {
    if (ClientSoundsModule.isEnabled(val$block)) {
      GuiSounds.Sound sound = SOUNDS_BY_STRING.get(val$block);
      if (sound != null) {
        Long longValue = LONG_VALUES_BY_STRING.get(val$block);
        if (longValue != null) {
          long longValue2 = System.currentTimeMillis();
          Long longValue3 = LONG_VALUES_BY_STRINGMap.get(val$block);
          if (longValue3 != null && longValue2 - longValue3 < longValue) {
            return;
          }
          LONG_VALUES_BY_STRINGMap.put(val$block, longValue2);
        }
        ClientSoundsModule clientSoundsModule;
        float floatValue =
            (clientSoundsModule = ClientSoundsModule.getINSTANCEForINSTANCE()) != null
                ? clientSoundsModule.computeHashCode(val$block)
                : 1.0F;
        ClientSounds.getSoundManagerWithSoundEventAmountAmount(
            sound.soundEvent, sound.amount * floatValue, sound.pitch);
      }
    }
  }

  static {
    applyGuiSounds("command_error", ClientSounds.commandErrorSoundEvent, 1.0F, 1.0F);
    applyGuiSounds("slider", ClientSounds.settingsSliderSoundEvent, 1.0F, 1.0F);
    applyGuiSounds("gui_open", ClientSounds.openGuiSoundEvent, 1.0F, 1.0F);
    applyGuiSounds("gui_close", ClientSounds.closeGuiSoundEvent, 1.0F, 1.0F);
    applyGuiSounds("settings_open", ClientSounds.primarySettingsOpenSoundEvent, 1.0F, 1.0F);
    applyGuiSounds("settings_close", ClientSounds.primarySettingsCloseSoundEvent, 1.0F, 1.0F);
    applyGuiSounds("module_settings_open", ClientSounds.moduleSettingsOpenSoundEvent, 0.1F, 1.0F);
    applyGuiSounds("module_settings_close", ClientSounds.moduleSettingsCloseSoundEvent, 0.1F, 1.0F);
    applyGuiSounds("search_typing", ClientSounds.searchtypingSoundEvent, 0.5F, 1.1F);
    applyGuiSounds("select_category", ClientSounds.selectCategorySoundEvent, 1.0F, 1.0F);
  }

  public static void ensureInitialized() {}

  public static final class Sound {
    final SoundEvent soundEvent;
    final float amount;
    final float pitch;

    Sound(SoundEvent soundEvent2, float amount2, float pitch2) {
      this.soundEvent = soundEvent2;
      this.amount = amount2;
      this.pitch = pitch2;
    }
  }
}
