package water.client.internal;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec2f;
import net.minecraft.util.math.Vec3d;

@Environment(EnvType.CLIENT)
public class SoundDirection {
  public static Vec2f computeVec2F(Vec3d vec, Vec3d vec3d) {
    Vec3d vec3d2 = vec3d.subtract(vec);
    double x = Math.hypot(vec3d2.x, vec3d2.z);
    float x2 = (float) (MathHelper.atan2(vec3d2.z, vec3d2.x) * 57.29577951308232) - 90.0F;
    float y = (float) (-(MathHelper.atan2(vec3d2.y, x) * 57.29577951308232));
    return new Vec2f(x2, y);
  }

  public static float computeAmount(float floatValue, float floatValue2) {
    AcousticRaytracer.ensureInitialized();
    float floatValue3 = Math.abs(floatValue2 - floatValue) % 360.0F;
    return floatValue3 > 180.0F ? 360.0F - floatValue3 : floatValue3;
  }

  public static double computeDistance(double doubleValue) {
    AcousticRaytracer.ensureInitialized();
    if (doubleValue != 0.0 && doubleValue != 1.0) {
      return doubleValue < 0.5
          ? Math.pow(2.0, 20.0 * doubleValue - 10.0) / 2.0
          : (2.0 - Math.pow(2.0, -20.0 * doubleValue + 10.0)) / 2.0;
    } else {
      return doubleValue;
    }
  }
}
