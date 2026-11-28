package water.client.internal;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.sound.PositionedSoundInstance;
import net.minecraft.sound.SoundEvents;

public final class ScannerAlertSounds {
  private ScannerAlertSounds() {}

  public static void getSoundManager(float floatValue) {
    if (!(floatValue <= 0.0F)) {
      MinecraftClient.getInstance()
          .getSoundManager()
          .play(
              PositionedSoundInstance.ui(
                  SoundEvents.ENTITY_EXPERIENCE_ORB_PICKUP,
                  1.2F,
                  Math.clamp(floatValue, 0.0F, 1.0F)));
    }
  }
}
