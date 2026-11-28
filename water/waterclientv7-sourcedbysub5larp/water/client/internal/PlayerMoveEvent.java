package water.client.internal;

import net.minecraft.util.math.Vec3d;

public final class PlayerMoveEvent extends Event {
  private Vec3d vec3D;
  private final Vec3d primaryVec3D;
  private final float amount;

  public PlayerMoveEvent(Vec3d vec3D2, Vec3d primaryVec3D2, float amount2) {
    this.vec3D = vec3D2;
    this.primaryVec3D = primaryVec3D2;
    this.amount = amount2;
  }

  public float getAmount() {
    return this.amount;
  }

  public Vec3d getPrimaryVec3D() {
    return this.primaryVec3D;
  }

  public void setVec3D(Vec3d vec3D2) {
    EntityRenderEvent.ensureInitialized();
    this.vec3D = vec3D2;
  }

  public Vec3d getVec3D() {
    return this.vec3D;
  }
}
