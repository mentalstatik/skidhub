package water.client.internal;

import dev.wateroffline.OfflineReflection;
import java.lang.reflect.Method;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.option.GameOptions;
import net.minecraft.client.option.SimpleOption;
import net.minecraft.util.math.MathHelper;

@Environment(EnvType.CLIENT)
public class UnicodeFontCompatibility {
  private final double distance;
  private final double primaryDistance;
  private int width;
  private int height;
  private static int count;

  public UnicodeFontCompatibility(MinecraftClient instance) {
    MathUtils.ensureInitialized();
    super();
    if (instance != null && instance.getWindow() != null) {
      this.width = instance.getWindow().getWidth();
      this.height = instance.getWindow().getHeight();
      count = 1;
      boolean flag = false;
      try {
        GameOptions options = instance.options;
        try {
          Method method = GameOptions.class.getMethod("getForceUnicodeFont");
          SimpleOption simpleOption =
              (SimpleOption) OfflineReflection.invoke(method, options, new Object[0]);
          flag = simpleOption != null && (Boolean) simpleOption.getValue();
        } catch (NoSuchMethodException failure) {
          Method declaredMethod = GameOptions.class.getDeclaredMethod("forceUnicodeFont");
          declaredMethod.setAccessible(true);
          SimpleOption simpleOption2 =
              (SimpleOption) OfflineReflection.invoke(declaredMethod, options, new Object[0]);
          flag = simpleOption2 != null && (Boolean) simpleOption2.getValue();
        }
      } catch (Exception failure2) {
      }
      while (count < 2 && this.width / (count + 1) >= 320 && this.height / (count + 1) >= 240) {
        count++;
      }
      if (flag && count % 2 != 0 && count != 1) {
        count--;
      }
      this.distance = (double) this.width / count;
      this.primaryDistance = (double) this.height / count;
      this.width = MathHelper.ceil(this.distance);
      this.height = MathHelper.ceil(this.primaryDistance);
    } else {
      this.width = 1920;
      this.height = 1080;
      count = 1;
      this.distance = this.width;
      this.primaryDistance = this.height;
    }
  }

  public int getWidth() {
    return this.width;
  }

  public int getHeight() {
    return this.height;
  }

  public double getDistance() {
    return this.distance;
  }

  public double getPrimaryDistance() {
    return this.primaryDistance;
  }

  public static int getCount() {
    return count;
  }
}
