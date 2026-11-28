package water.client.internal;

import water.client.module.FeatureModule;

public class EmotionPose {
  public float headPitch;
  public float headYaw;
  public float headRoll;
  public float bodyPitch;
  public float bodyYaw;
  public float bodyRoll;
  public float rightArmPitch;
  public float rightArmYaw;
  public float rightArmRoll;
  public float leftArmPitch;
  public float leftArmYaw;
  public float leftArmRoll;
  public float rightLegPitch;
  public float rightLegYaw;
  public float rightLegRoll;
  public float leftLegPitch;
  public float leftLegYaw;
  public float leftLegRoll;

  public void reset() {
    this.headPitch = this.headYaw = this.headRoll = 0.0F;
    this.bodyPitch = this.bodyYaw = this.bodyRoll = 0.0F;
    this.rightArmPitch = this.rightArmYaw = this.rightArmRoll = 0.0F;
    this.leftArmPitch = this.leftArmYaw = this.leftArmRoll = 0.0F;
    this.rightLegPitch = this.rightLegYaw = this.rightLegRoll = 0.0F;
    this.leftLegPitch = this.leftLegYaw = this.leftLegRoll = 0.0F;
    FeatureModule.ensureInitialized();
  }
}
