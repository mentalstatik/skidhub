package water.client.internal;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.sound.SoundInstance;
import org.lwjgl.openal.AL;
import org.lwjgl.openal.AL10;
import org.lwjgl.openal.AL11;
import org.lwjgl.openal.ALCapabilities;
import org.lwjgl.openal.EXTEfx;
import water.client.module.FeatureModule;

@Environment(EnvType.CLIENT)
public class AcousticEffects {
  private final ReverbEffect reverbEffect = new ReverbEffect();
  private final LowpassFilter lowpassFilter = new LowpassFilter();
  private float amount;
  private float primaryAmount;
  private float secondaryAmount;
  private float tertiaryAmount;
  private int effectSlot;
  private int effect;
  private int filter;
  private boolean enabled;
  private boolean primaryEnabled;

  public AcousticEffects() {
    this.amount = 0.0F;
    this.primaryAmount = 0.0F;
    this.secondaryAmount = 1.0F;
    this.tertiaryAmount = 1.0F;
    this.effectSlot = -1;
    this.effect = -1;
    AcousticRaytracer.ensureInitialized();
    this.filter = -1;
    this.enabled = false;
    this.primaryEnabled = false;
    FeatureModule.ensureInitialized();
  }

  public static AcousticEffects getAcousticEffects() {
    return new AcousticEffects();
  }

  public void updateAmount(float amount2, float primaryAmount2) {
    this.amount = amount2;
    this.primaryAmount = primaryAmount2;
  }

  public void updateSecondaryAmount(float secondaryAmount2, float tertiaryAmount2) {
    this.secondaryAmount = secondaryAmount2;
    this.tertiaryAmount = tertiaryAmount2;
  }

  public float getAmount() {
    return this.amount;
  }

  public float getPrimaryAmount() {
    return this.primaryAmount;
  }

  public float getSecondaryAmount() {
    return this.secondaryAmount;
  }

  public float getTertiaryAmount() {
    return this.tertiaryAmount;
  }

  public void getCapabilities() {
    AcousticRaytracer.ensureInitialized();
    try {
      ALCapabilities capabilities = AL.getCapabilities();
      if (capabilities == null || !capabilities.ALC_EXT_EFX) {
        System.out.println("[RTX Sounds] EFX extension not supported, audio effects disabled");
        this.primaryEnabled = false;
        return;
      }
      this.primaryEnabled = true;
      System.out.println("[RTX Sounds] EFX extension supported, initializing audio effects...");
      this.effect = EXTEfx.alGenEffects();
      if (AL10.alGetError() != 0) {
        System.err.println("[RTX Sounds] Failed to create reverb effect");
        this.primaryEnabled = false;
        return;
      }
      EXTEfx.alEffecti(this.effect, 32769, 1);
      this.effectSlot = EXTEfx.alGenAuxiliaryEffectSlots();
      if (AL10.alGetError() != 0) {
        System.err.println("[RTX Sounds] Failed to create effect slot");
        this.primaryEnabled = false;
        return;
      }
      this.filter = EXTEfx.alGenFilters();
      if (AL10.alGetError() != 0) {
        System.err.println("[RTX Sounds] Failed to create lowpass filter");
        this.primaryEnabled = false;
        return;
      }
      EXTEfx.alFilteri(this.filter, 32769, 1);
      System.out.println("[RTX Sounds] Audio effects initialized successfully");
    } catch (Exception failure) {
      System.err.println(
          "[RTX Sounds] Failed to initialize OpenAL effects: " + failure.getMessage());
      this.primaryEnabled = false;
    }
  }

  public void getCapabilities(SoundInstance soundInstance, int source) {
    AcousticRaytracer.ensureInitialized();
    if (source > 0) {
      if (!this.enabled) {
        this.getCapabilities();
        this.enabled = true;
      }
      if (this.primaryEnabled) {
        try {
          if (this.effect != -1) {
            if (this.effectSlot != -1) {
              this.getMessage();
              EXTEfx.alAuxiliaryEffectSloti(this.effectSlot, 1, this.effect);
              if (AL10.alGetError() == 0) {
                AL11.alSource3i(source, 131078, this.effectSlot, 0, 0);
              }
            }
          }
          if (this.filter != -1) {
            this.getMessageForErr();
            AL10.alSourcei(source, 131077, this.filter);
          }
        } catch (Exception failure) {
        }
      }
    }
  }

  private void getMessage() {
    AcousticRaytracer.ensureInitialized();
    if (this.effect != -1) {
      try {
        EXTEfx.alEffectf(this.effect, 1, this.reverbEffect.amount);
        EXTEfx.alEffectf(this.effect, 2, this.reverbEffect.primaryAmount);
        EXTEfx.alEffectf(this.effect, 3, this.reverbEffect.secondaryAmount);
        EXTEfx.alEffectf(this.effect, 4, this.reverbEffect.tertiaryAmount);
        EXTEfx.alEffectf(this.effect, 5, this.reverbEffect.quaternaryAmount);
        EXTEfx.alEffectf(this.effect, 6, this.reverbEffect.quinaryAmount);
        EXTEfx.alEffectf(this.effect, 7, this.reverbEffect.senaryAmount);
        EXTEfx.alEffectf(this.effect, 8, this.reverbEffect.septenaryAmount);
        EXTEfx.alEffectf(this.effect, 9, this.reverbEffect.octonaryAmount);
        EXTEfx.alEffectf(this.effect, 10, this.reverbEffect.nonaryAmount);
        EXTEfx.alEffectf(this.effect, 11, this.reverbEffect.denaryAmount);
        EXTEfx.alEffectf(this.effect, 12, this.reverbEffect.additionalAmountAmount);
      } catch (Exception failure) {
        System.err.println(
            "[RTX Sounds] Failed to apply reverb parameters: " + failure.getMessage());
      }
    }
  }

  private void getMessageForErr() {
    AcousticRaytracer.ensureInitialized();
    if (this.filter != -1) {
      try {
        EXTEfx.alFilterf(this.filter, 1, this.lowpassFilter.amount);
        EXTEfx.alFilterf(this.filter, 2, this.lowpassFilter.primaryAmount);
      } catch (Exception failure) {
        System.err.println(
            "[RTX Sounds] Failed to apply lowpass parameters: " + failure.getMessage());
      }
    }
  }

  public void getMessageAndAlDeleteEffects() {
    AcousticRaytracer.ensureInitialized();
    try {
      if (this.effect != -1) {
        EXTEfx.alDeleteEffects(this.effect);
        this.effect = -1;
      }
      if (this.effectSlot != -1) {
        EXTEfx.alDeleteAuxiliaryEffectSlots(this.effectSlot);
        this.effectSlot = -1;
      }
      if (this.filter != -1) {
        EXTEfx.alDeleteFilters(this.filter);
        this.filter = -1;
      }
    } catch (Exception failure) {
      System.err.println("[RTX Sounds] Failed to cleanup OpenAL effects: " + failure.getMessage());
    }
  }

  public LowpassFilter getLowpassFilter() {
    return this.lowpassFilter;
  }

  public ReverbEffect getReverbEffect() {
    return this.reverbEffect;
  }
}
