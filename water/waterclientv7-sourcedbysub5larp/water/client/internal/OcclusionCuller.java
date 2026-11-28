package water.client.internal;

import java.util.HashMap;
import java.util.Map;
import net.minecraft.block.BlockState;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.BlockPos.Mutable;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.MathHelper;
import water.client.module.FeatureModule;

public final class OcclusionCuller {
  private static final int[] COUNT_ARRAY = new int[] {16, 24, 32};
  private static final long[] TIMESTAMP_ARRAY = new long[] {150L, 120L, 90L};
  private static final long[] TIMESTAMP_ARRAYTimestampArray = new long[] {450L, 350L, 250L};
  private static final Map<Integer, OcclusionCuller.CachedVisibility>
      CACHED_VISIBILITYS_BY_INTEGER = new HashMap<>();
  private static final Mutable MUTABLE = new Mutable();
  private static ClientWorld clientWorld;
  private static int count;
  private static long updatedAtMillis;

  private OcclusionCuller() {}

  public static boolean canId(
      Entity entity, double doubleValue, double doubleValue2, double doubleValue3, int value) {
    MinecraftClient instance = MinecraftClient.getInstance();
    ClientWorld world = instance.world;
    if (world != null && entity != instance.player && !entity.isGlowing()) {
      double doubleValue4 = entity.getX() - doubleValue;
      double doubleValue5;
      double doubleValue6;
      if (doubleValue4 * doubleValue4
              + (doubleValue6 = entity.getY() - doubleValue2) * doubleValue6
              + (doubleValue5 = entity.getZ() - doubleValue3) * doubleValue5
          < 64.0) {
        return true;
      }
      Box boundingBox = entity.getBoundingBox();
      if (!(boundingBox.getLengthX() > 6.0)
          && !(boundingBox.getLengthY() > 6.0)
          && !(boundingBox.getLengthZ() > 6.0)) {
        int index = MathHelper.clamp(value, 0, 2);
        long longValue = System.currentTimeMillis();
        OcclusionCuller.CachedVisibility cachedVisibility =
            CACHED_VISIBILITYS_BY_INTEGER.get(entity.getId());
        if (cachedVisibility != null && longValue < cachedVisibility.timestamp) {
          return cachedVisibility.enabled;
        }
        if (count < COUNT_ARRAY[index]) {
          count = (count + 1);
          Box box = boundingBox.expand(0.1);
          boolean enabled2 = canSet(world, doubleValue, doubleValue2, doubleValue3, box);
          if (cachedVisibility == null) {
            cachedVisibility = new OcclusionCuller.CachedVisibility();
            CACHED_VISIBILITYS_BY_INTEGER.put(entity.getId(), cachedVisibility);
          }
          cachedVisibility.enabled = enabled2;
          cachedVisibility.timestamp =
              longValue
                  + (enabled2 ? TIMESTAMP_ARRAYTimestampArray[index] : TIMESTAMP_ARRAY[index])
                  + (entity.getId() * 31 & 63);
          FeatureModule.ensureInitialized();
          return enabled2;
        } else {
          return cachedVisibility == null || cachedVisibility.enabled;
        }
      } else {
        return true;
      }
    } else {
      return true;
    }
  }

  public static void clear() {
    count = 0;
    MinecraftClient instance = MinecraftClient.getInstance();
    if (instance.world != clientWorld) {
      CACHED_VISIBILITYS_BY_INTEGER.clear();
      clientWorld = instance.world;
    }
    long longValue;
    if ((longValue = System.currentTimeMillis()) - updatedAtMillis > 5000L) {
      updatedAtMillis = longValue;
      var iterator = CACHED_VISIBILITYS_BY_INTEGER.values().iterator();
      while (iterator.hasNext()) {
        if (longValue - iterator.next().timestamp > 5000L) {
          iterator.remove();
        }
      }
    }
  }

  private static boolean canSet(
      ClientWorld clientWorld2,
      double value,
      double value2,
      double value3,
      double value4,
      double value5,
      double value6) {
    double doubleValue = value4 - value;
    double doubleValue2 = value5 - value2;
    double doubleValue3 = value6 - value3;
    int x = MathHelper.floor(value);
    int y = MathHelper.floor(value2);
    int z = MathHelper.floor(value3);
    int intValue = MathHelper.floor(value4);
    int intValue2 = MathHelper.floor(value5);
    int intValue3 = MathHelper.floor(value6);
    int intValue4 = doubleValue > 0.0 ? 1 : (doubleValue < 0.0 ? -1 : 0);
    int intValue5 = doubleValue2 > 0.0 ? 1 : (doubleValue2 < 0.0 ? -1 : 0);
    int intValue6 = doubleValue3 > 0.0 ? 1 : (doubleValue3 < 0.0 ? -1 : 0);
    double doubleValue4 = intValue4 == 0 ? Double.MAX_VALUE : Math.abs(1.0 / doubleValue);
    double doubleValue5 = intValue5 == 0 ? Double.MAX_VALUE : Math.abs(1.0 / doubleValue2);
    double doubleValue6 = intValue6 == 0 ? Double.MAX_VALUE : Math.abs(1.0 / doubleValue3);
    double doubleValue7 =
        intValue4 == 0
            ? Double.MAX_VALUE
            : (intValue4 > 0 ? Math.floor(value) + 1.0 - value : value - Math.floor(value))
                * doubleValue4;
    double doubleValue8 =
        intValue5 == 0
            ? Double.MAX_VALUE
            : (intValue5 > 0 ? Math.floor(value2) + 1.0 - value2 : value2 - Math.floor(value2))
                * doubleValue5;
    double doubleValue9 =
        intValue6 == 0
            ? Double.MAX_VALUE
            : (intValue6 > 0 ? Math.floor(value3) + 1.0 - value3 : value3 - Math.floor(value3))
                * doubleValue6;
    for (int index = 0; index < 172; index++) {
      if (Math.min(doubleValue7, Math.min(doubleValue8, doubleValue9)) >= 1.0) {
        return false;
      }
      if (doubleValue7 <= doubleValue8 && doubleValue7 <= doubleValue9) {
        x += intValue4;
        doubleValue7 += doubleValue4;
      } else if (doubleValue8 <= doubleValue9) {
        y += intValue5;
        doubleValue8 += doubleValue5;
      } else {
        z += intValue6;
        doubleValue9 += doubleValue6;
      }
      if (x == intValue && y == intValue2 && z == intValue3) {
        return false;
      }
      BlockState blockState = clientWorld2.getBlockState(MUTABLE.set(x, y, z));
      if (!blockState.isAir() && blockState.isOpaque()) {
        return true;
      }
    }
    return false;
  }

  private static boolean canSet(
      ClientWorld clientWorld2,
      double doubleValue,
      double doubleValue2,
      double doubleValue3,
      Box box) {
    double doubleValue4 = (box.minX + box.maxX) * 0.5;
    double doubleValue5 = (box.minY + box.maxY) * 0.5;
    double doubleValue6 = (box.minZ + box.maxZ) * 0.5;
    ClientWorld clientWorld3 = clientWorld2;
    ClientWorld clientWorld4 = clientWorld2;
    if (!canSet(
        clientWorld4,
        doubleValue,
        doubleValue2,
        doubleValue3,
        doubleValue4,
        doubleValue5,
        doubleValue6)) {
      return true;
    }
    for (int index = 0; index < 8; index++) {
      double doubleValue7 = (index & 1) == 0 ? box.minX : box.maxX;
      double doubleValue8 = (index & 2) == 0 ? box.minY : box.maxY;
      double doubleValue9 = (index & 4) == 0 ? box.minZ : box.maxZ;
      clientWorld3 = clientWorld2;
      ClientWorld clientWorld5 = clientWorld2;
      if (!canSet(
          clientWorld5,
          doubleValue,
          doubleValue2,
          doubleValue3,
          doubleValue7,
          doubleValue8,
          doubleValue9)) {
        return true;
      }
    }
    return false;
  }

  public static class CachedVisibility {
    public boolean enabled;
    public long timestamp;
  }
}
