package water.client.internal;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.util.math.MathHelper;

@Environment(EnvType.CLIENT)
public class ScaledResolution {
  private final double distance;
  private final double primaryDistance;
  private int width;
  private int height;
  private static int count;

  public ScaledResolution(MinecraftClient instance) {
    this.width = instance.getWindow().getWidth();
    this.height = instance.getWindow().getHeight();
    count = 1;
    while (count < 2) {
      if (this.width / (count + 1) < 320) {
        break;
      }
      if (this.height / (count + 1) < 240) {
        break;
      }
      count = (count + 1);
    }
    this.distance = (double) this.width / count;
    this.primaryDistance = (double) this.height / count;
    this.width = MathHelper.ceil(this.distance);
    this.height = MathHelper.ceil(this.primaryDistance);
  }

  public int getWidth() {
    return this.width;
  }

  public int getHeight() {
    return this.height;
  }

  public int getWidthForWidth() {
    return this.width;
  }

  public int getHeightForHeight() {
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
