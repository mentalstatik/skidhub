package water.client.internal;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;

@Environment(EnvType.CLIENT)
public class AcousticEngine {
  private final AcousticEffects acousticEffects;
  private final AcousticRaytracer acousticRaytracer;
  private boolean enabled;

  private AcousticEngine() {
    this.enabled = false;
    this.acousticEffects = AcousticEffects.getAcousticEffects();
    this.acousticRaytracer = AcousticRaytracer.getAcousticRaytracer();
  }

  public static AcousticEngine getAcousticEngine() {
    return new AcousticEngine();
  }

  public void remove() {
    this.resetEnabled();
    AcousticRaytracer.ensureInitialized();
    if (!this.acousticRaytracer.getVec3Ds().isEmpty()) {
      int size = this.acousticRaytracer.getVec3Ds().size();
      for (int index = 0; index < size / 2.0F; index++) {
        if (!this.acousticRaytracer.getVec3Ds().isEmpty()) {
          this.acousticRaytracer.getVec3Ds().remove(0);
        }
      }
    } else {
      this.acousticRaytracer.resetEnabled();
    }
    float floatValue = this.acousticRaytracer.isPrimaryEnabled() ? 0.75F : 1.0F;
    this.acousticEffects.updateAmount(
        (0.0F * floatValue), 0.0F * (this.acousticRaytracer.isPrimaryEnabled() ? 0.4F : 0.8F));
    this.acousticEffects.updateSecondaryAmount(1.0F, 1.0F);
    this.clamp();
  }

  private void clamp() {
    AcousticEffects acousticEffects2 = this.getAcousticEffects();
    ReverbEffect reverbEffect = acousticEffects2.getReverbEffect();
    LowpassFilter lowpassFilter = acousticEffects2.getLowpassFilter();
    float amount = acousticEffects2.getAmount();
    AcousticRaytracer.ensureInitialized();
    float floatValue = amount + acousticEffects2.getPrimaryAmount() * 8.000011F;
    reverbEffect.quaternaryAmount = amount;
    reverbEffect.senaryAmount = floatValue * (0.05F + 0.05F * amount);
    reverbEffect.septenaryAmount = 0.125F * amount;
    reverbEffect.octonaryAmount = floatValue * (1.26F + 0.2F * amount);
    reverbEffect.nonaryAmount = 0.01F * amount;
    reverbEffect.clamp();
    float secondaryAmount = acousticEffects2.getSecondaryAmount();
    float tertiaryAmount = acousticEffects2.getTertiaryAmount();
    float floatValue2 = lowpassFilter.primaryAmount > tertiaryAmount ? 0.05F : 0.1F;
    float amount2 = lowpassFilter.amount;
    lowpassFilter.amount = this.computeAmount(amount2, secondaryAmount, floatValue2);
    float floatValue3 = lowpassFilter.primaryAmount > tertiaryAmount ? 0.3F : 0.12F;
    float primaryAmount = lowpassFilter.primaryAmount;
    lowpassFilter.primaryAmount = this.computeAmount(primaryAmount, tertiaryAmount, floatValue3);
    lowpassFilter.clamp();
  }

  private float computeAmount(float floatValue, float floatValue2, float floatValue3) {
    return floatValue + (floatValue2 - floatValue) * floatValue3;
  }

  public boolean matchesState() {
    return this.acousticEffects != null;
  }

  public void initialize() {}

  public void getMessage() {
    AcousticRaytracer.ensureInitialized();
    if (this.acousticEffects != null) {
      this.acousticEffects.getMessageAndAlDeleteEffects();
    }
  }

  public AcousticEffects getAcousticEffects() {
    return this.acousticEffects;
  }

  public AcousticRaytracer getAcousticRaytracer() {
    return this.acousticRaytracer;
  }

  public boolean isEnabled() {
    return this.enabled;
  }

  public void resetEnabled() {
    this.enabled = false;
  }
}
