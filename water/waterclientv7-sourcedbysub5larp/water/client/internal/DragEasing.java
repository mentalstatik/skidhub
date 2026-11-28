package water.client.internal;

import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.Vec3d;

public final class DragEasing {
  private static final String elementCodec = "NONE";

  public static float computeAmount(float floatValue, float floatValue2) {
    return floatValue >= floatValue2
        ? floatValue
        : floatValue + ThreadLocalRandom.current().nextFloat() * (floatValue2 - floatValue);
  }

  public static double computeDistance(double doubleValue, double doubleValue2) {
    return doubleValue >= doubleValue2
        ? doubleValue
        : doubleValue + ThreadLocalRandom.current().nextDouble() * (doubleValue2 - doubleValue);
  }

  public static String getString(KeyBind keyBind) {
    return keyBind == null ? elementCodec : keyBind.getString();
  }

  public static Vec3d getEntityPos(Entity entity) {
    return entity == null ? Vec3d.ZERO : entity.getEntityPos();
  }

  public static Vec3d getLerpedPos(Entity entity, float deltaTicks) {
    return entity == null ? Vec3d.ZERO : entity.getLerpedPos(deltaTicks);
  }
}
