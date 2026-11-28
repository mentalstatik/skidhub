package su.catlean.game;

import net.minecraft.client.resources.sounds.AbstractSoundInstance;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.RandomSource;

public final class wo extends AbstractSoundInstance {
   wo(SoundEvent var1, SoundSource var2, RandomSource var3) {
      super(var1, var2, var3);
   }

   public float getVolume() {
      return super.getVolume() * this.volume;
   }
}
