package water.client.internal;

public interface FreelookCameraAccess {
  void freelook_setCameraPitch(float floatValue);

  void freelook_setCameraYaw(float floatValue);

  float freelook_getCameraPitch();

  float freelook_getCameraYaw();
}
