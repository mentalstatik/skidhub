package water.client.internal;

import java.util.ArrayList;
import java.util.List;
import net.minecraft.sound.SoundEvent;

public final class EntityPoseStack {
  private final List<EntityPoseStack.ScheduledSound> scheduledSounds = new ArrayList<>();

  public void clear() {
    this.scheduledSounds.clear();
  }

  public void getSoundManager(SoundEvent sound2, float volume2, long longValue) {
    if (sound2 != null) {
      if (longValue <= 0L) {
        ClientSounds.getSoundManagerWithSoundEventAmountAmount(sound2, volume2, 1.0F);
      } else {
        this.scheduledSounds.add(
            new EntityPoseStack.ScheduledSound(
                sound2, volume2, System.currentTimeMillis() + longValue));
      }
    }
  }

  public void remove() {
    var iterator = this.scheduledSounds.iterator();
    long longValue = System.currentTimeMillis();
    while (iterator.hasNext()) {
      EntityPoseStack.ScheduledSound scheduledSound = iterator.next();
      if (longValue >= scheduledSound.playAt) {
        ClientSounds.getSoundManagerWithSoundEventAmountAmount(
            scheduledSound.sound, scheduledSound.volume, 1.0F);
        iterator.remove();
      }
    }
  }

  public static void ensureInitialized() {}

  public record ScheduledSound(SoundEvent sound, float volume, long playAt) {
    public SoundEvent sound() {
      return this.sound;
    }

    public float volume() {
      return this.volume;
    }

    public long playAt() {
      return this.playAt;
    }
  }
}
