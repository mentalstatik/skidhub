package water.client.internal;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.util.math.Vec3d;

@Environment(EnvType.CLIENT)
public class CameraPositionEvent extends AlternateCancellableEvent {
  private Vec3d vec3D;
  private final float amount;

  public CameraPositionEvent(Vec3d vec3D2, float amount2) {
    this.vec3D = vec3D2;
    this.amount = amount2;
  }

  public Vec3d getVec3D() {
    return this.vec3D;
  }

  public void setVec3D(Vec3d vec3D2) {
    this.vec3D = vec3D2;
  }

  public float getAmount() {
    return this.amount;
  }
}
