package water.client.internal;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.util.math.MathHelper;
import water.client.module.FeatureModule;

@Environment(EnvType.CLIENT)
public class ReverbEffect {
  public float amount = 1.0F;
  public float primaryAmount = 1.0F;
  public float secondaryAmount = 0.32F;
  public float tertiaryAmount = 0.89F;
  public float quaternaryAmount = 1.49F;
  public float quinaryAmount = 0.83F;
  public float senaryAmount = 0.05F;
  public float septenaryAmount = 0.007F;
  public float octonaryAmount = 1.26F;
  public float nonaryAmount = 0.011F;
  public float denaryAmount = 0.994F;
  public float additionalAmountAmount = 0.0F;

  public ReverbEffect() {
    FeatureModule.ensureInitialized();
  }

  public void clamp() {
    this.amount = MathHelper.clamp(this.amount, 0.0F, 1.0F);
    this.primaryAmount = MathHelper.clamp(this.primaryAmount, 0.0F, 1.0F);
    this.secondaryAmount = MathHelper.clamp(this.secondaryAmount, 0.0F, 1.0F);
    this.tertiaryAmount = MathHelper.clamp(this.tertiaryAmount, 0.0F, 1.0F);
    this.quaternaryAmount = MathHelper.clamp(this.quaternaryAmount, 0.1F, 20.0F);
    this.quinaryAmount = MathHelper.clamp(this.quinaryAmount, 0.1F, 2.0F);
    this.senaryAmount = MathHelper.clamp(this.senaryAmount, 0.0F, 3.16F);
    this.septenaryAmount = MathHelper.clamp(this.septenaryAmount, 0.0F, 0.3F);
    this.octonaryAmount = MathHelper.clamp(this.octonaryAmount, 0.0F, 10.0F);
    this.nonaryAmount = MathHelper.clamp(this.nonaryAmount, 0.0F, 0.1F);
    this.denaryAmount = MathHelper.clamp(this.denaryAmount, 0.892F, 1.0F);
    this.additionalAmountAmount = MathHelper.clamp(this.additionalAmountAmount, 0.0F, 10.0F);
  }

  public void resetAmount() {
    this.amount = 1.0F;
    this.primaryAmount = 1.0F;
    this.secondaryAmount = 0.32F;
    this.tertiaryAmount = 0.89F;
    this.quaternaryAmount = 1.49F;
    this.quinaryAmount = 0.83F;
    this.senaryAmount = 0.05F;
    this.septenaryAmount = 0.007F;
    this.octonaryAmount = 1.26F;
    this.nonaryAmount = 0.011F;
    this.denaryAmount = 0.994F;
    this.additionalAmountAmount = 0.0F;
  }
}
