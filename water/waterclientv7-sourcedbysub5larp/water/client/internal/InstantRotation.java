package water.client.internal;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;

@Environment(EnvType.CLIENT)
public class InstantRotation extends RotationMode {
  public static boolean enabled;
  public static float yaw;
  public static float pitch;

  @AlternateSubscribe
  public void onEvent(MouseLookEvent mouseLookEvent) {
    if (enabled) {
      double primaryDistance = mouseLookEvent.getPrimaryDistance();
      double distance = mouseLookEvent.getDistance();
      this.computeAmount(distance, primaryDistance);
      mouseLookEvent.cancel();
    }
  }

  @AlternateSubscribe
  public void onEvent(CameraRotationEvent cameraRotationEvent) {
    SmoothRotation.ensureInitialized();
    if (enabled) {
      cameraRotationEvent.setWaterclient$originalYaw(yaw);
      cameraRotationEvent.setWaterclient$originalPitch(pitch);
    } else {
      yaw = cameraRotationEvent.getWaterclient$originalYaw();
      pitch = cameraRotationEvent.getWaterclient$originalPitch();
    }
  }

  private void computeAmount(double doubleValue, double doubleValue2) {
    pitch = MathUtils.octonaryComputeAmount((float) (pitch + doubleValue2 * 0.15), -90.0F, 90.0F);
    yaw = (float) (yaw + doubleValue * 0.15);
  }
}
