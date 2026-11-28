package water.client.internal;

import java.util.Arrays;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL13;

@Environment(EnvType.CLIENT)
final class GpuBufferResource implements AutoCloseable {
  private final int count = 0;
  private final int primaryCount;
  private final int[] countArray;
  private final int[] primaryCountArray;
  private boolean enabled;

  private GpuBufferResource(int primaryCount2, int[] countArray2, int[] primaryCountArray2) {
    this.primaryCount = primaryCount2;
    this.countArray = countArray2;
    this.primaryCountArray = primaryCountArray2;
  }

  static GpuBufferResource getInteger(int... intValues) {
    int intValue = Math.max(0, GL11.glGetInteger(34016) - 33984);
    int[] intValues2 = copyOf(intValues);
    int[] intValues3 = new int[intValues2.length];
    if (intValues2.length > 0) {
      GL13.glActiveTexture(33984);
      for (int index = 0; index < intValues2.length; index++) {
        int intValue2 = intValues2[index];
        intValues3[index] = GL11.glGetInteger(computeCount(intValue2));
      }
      GL13.glActiveTexture(33984 + intValue);
    }
    return new GpuBufferResource(intValue, intValues2, intValues3);
  }

  @Override
  public void close() {
    if (!this.enabled) {
      this.enabled = true;
      if (this.countArray.length > 0) {
        GL13.glActiveTexture(33984 + this.count);
        for (int index = 0; index < this.countArray.length; index++) {
          GL11.glBindTexture(this.countArray[index], this.primaryCountArray[index]);
        }
      }
      GL13.glActiveTexture(33984 + this.primaryCount);
    }
  }

  private static int[] copyOf(int[] intValues) {
    if (intValues.length == 0) {
      return new int[0];
    }
    int[] intValues2 = Arrays.copyOf(intValues, intValues.length);
    int index = 0;
    for (int intValue : intValues2) {
      if (intValue > 0) {
        boolean flag = false;
        for (int index2 = 0; index2 < index; index2++) {
          if (intValues2[index2] == intValue) {
            flag = true;
            break;
          }
        }
        if (!flag) {
          intValues2[index++] = intValue;
        }
      }
    }
    return Arrays.copyOf(intValues2, index);
  }

  private static int computeCount(int intValue) {
    switch (intValue) {
      case 3552:
        return 32872;
      case 3553:
        return 32873;
      case 32879:
        return 32874;
      case 34037:
        return 34038;
      case 34067:
        return 34068;
      case 35864:
        return 35868;
      case 35866:
        return 35869;
      case 35882:
        return 35884;
      case 36873:
        return 36874;
      default:
        return 32873;
    }
  }
}
