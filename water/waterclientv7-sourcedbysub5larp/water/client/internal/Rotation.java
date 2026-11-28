package water.client.internal;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.entity.Entity;
import org.joml.Vector2f;
import water.client.module.FeatureModule;

@Environment(EnvType.CLIENT)
public class Rotation implements AlternateMinecraftAccess {
  public float yaw;
  public float pitch;

  public Rotation(Entity entity) {
    this.yaw = entity.getYaw();
    this.pitch = entity.getPitch();
  }

  public Rotation(float yaw2, float pitch2) {
    this.yaw = yaw2;
    this.pitch = pitch2;
  }

  public float computeAmount(Rotation rotation) {
    float floatValue = MathUtils.primaryComputeAmount(rotation.yaw - this.yaw);
    SmoothRotation.ensureInitialized();
    float floatValue2 = rotation.pitch - this.pitch;
    float floatValue3 = (float) Math.hypot(Math.abs(floatValue), Math.abs(floatValue2));
    FeatureModule.ensureInitialized();
    return floatValue3;
  }

  public double hypot(Rotation rotation) {
    double doubleValue = MathUtils.primaryComputeAmount(rotation.yaw - this.yaw);
    double doubleValue2 = MathUtils.primaryComputeAmount(rotation.pitch - this.pitch);
    return Math.hypot(doubleValue, doubleValue2);
  }

  public static Vector2f computeAmountAndCamera() {
    return new Vector2f(computeAmount(), getCamera());
  }

  public static float computeAmount() {
    SmoothRotation.ensureInitialized();
    return MathUtils.primaryComputeAmount(
        instance.gameRenderer.getCamera().getYaw()
            + (instance.gameRenderer.getCamera().isThirdPerson() ? 180 : 0));
  }

  public static float getCamera() {
    SmoothRotation.ensureInitialized();
    return (instance.gameRenderer.getCamera().isThirdPerson() ? -1 : 1)
        * instance.gameRenderer.getCamera().getPitch();
  }
}
