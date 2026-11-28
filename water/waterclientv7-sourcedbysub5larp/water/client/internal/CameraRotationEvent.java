package water.client.internal;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;

@Environment(EnvType.CLIENT)
public class CameraRotationEvent extends AlternateCancellableEvent {
  public float waterclient$originalYaw;
  public float waterclient$originalPitch;
  public float amount;

  public CameraRotationEvent(
      float waterclient$originalYaw2, float waterclient$originalPitch2, float amount2) {
    this.waterclient$originalYaw = waterclient$originalYaw2;
    this.waterclient$originalPitch = waterclient$originalPitch2;
    this.amount = amount2;
  }

  public float getWaterclient$originalYaw() {
    return this.waterclient$originalYaw;
  }

  public void setWaterclient$originalYaw(float waterclient$originalYaw2) {
    this.waterclient$originalYaw = waterclient$originalYaw2;
  }

  public float getWaterclient$originalPitch() {
    return this.waterclient$originalPitch;
  }

  public void setWaterclient$originalPitch(float waterclient$originalPitch2) {
    this.waterclient$originalPitch = waterclient$originalPitch2;
  }

  public float getAmount() {
    return this.amount;
  }

  public void setAmount(float amount2) {
    this.amount = amount2;
  }

  public static void ensureInitialized() {}
}
