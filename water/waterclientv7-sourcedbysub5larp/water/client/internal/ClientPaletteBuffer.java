package water.client.internal;

import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.systems.RenderSystem;
import java.nio.ByteBuffer;
import org.lwjgl.system.MemoryStack;
import water.client.legacy.module.InterfaceModule;

public final class ClientPaletteBuffer {
  private static GpuBuffer gpuBuffer;
  private static final int[] COUNT_ARRAY =
      new int[] {16777215, 16777215, 16777215, 16777215, 16777215, 16777215};
  private static final int[] COUNT_ARRAYCountArray = new int[] {16777215};
  private static int count = 1;
  private static float intensity;
  private static long updatedAtMillis;
  private static float intensityAmount;
  private static float primaryIntensity;
  private static float amount = -1.0F;
  private static float secondaryIntensity;
  private static final String elementCodec = "waterclient_client_palette";

  private ClientPaletteBuffer() {}

  public static void computeAmount() {
    int[] amountForSecondaryCountArray = ThemeSettings.computeAmountForSecondaryCountArray();
    if (amountForSecondaryCountArray == null || amountForSecondaryCountArray.length == 0) {
      amountForSecondaryCountArray = COUNT_ARRAYCountArray;
    }
    int[] intValues = COUNT_ARRAY;
    computeCount(amountForSecondaryCountArray, intValues);
    count = 6;
    secondaryIntensity = ThemeSettings.getAmount();
    InterfaceModule instanceForINSTANCE = InterfaceModule.getINSTANCEForINSTANCE();
    long updatedAtMillis2 = System.currentTimeMillis();
    if (updatedAtMillis != 0L
        && instanceForINSTANCE != null
        && instanceForINSTANCE.matchesState()) {
      float intensity2;
      float floatValue =
          intensity2 = (intensity + (float) (updatedAtMillis2 - updatedAtMillis) / 24000.0F) % 1.0F;
      intensity = intensity2;
      if (floatValue < 0.0F) {
        intensity = (intensity + 1.0F);
      }
    }
    updatedAtMillis = updatedAtMillis2;
    intensityAmount = (instanceForINSTANCE == null ? 1.0F : instanceForINSTANCE.is());
    if (amount >= 0.0F && intensityAmount != amount) {
      primaryIntensity = amount;
      PaletteFrameTiming.resetUpdatedAtMillis();
    }
    amount = intensityAmount;
    GpuBuffer gpuBuffer2 = ensureBuffer();
    if (gpuBuffer2 != null) {
      try (MemoryStack memoryStack = MemoryStack.stackPush()) {
        ByteBuffer source = memoryStack.calloc(128);
        source.putFloat(0, count);
        source.putFloat(4, intensity);
        source.putFloat(8, intensityAmount);
        source.putFloat(12, PaletteFrameTiming.getAmount());
        source.putFloat(112, primaryIntensity);
        source.putFloat(116, secondaryIntensity);
        source.putFloat(120, getAmount());
        for (int index = 0; index < count; index++) {
          int intValue = COUNT_ARRAY[index] & 16777215;
          int intValue2 = (1 + index) * 4 * 4;
          source.putFloat(intValue2, (intValue >>> 16 & 0xFF) / 255.0F);
          source.putFloat(intValue2 + 4, (intValue >>> 8 & 0xFF) / 255.0F);
          source.putFloat(intValue2 + 8, (intValue & 0xFF) / 255.0F);
          source.putFloat(intValue2 + 12, 1.0F);
        }
        source.position(0);
        RenderSystem.getDevice()
            .createCommandEncoder()
            .writeToBuffer(gpuBuffer2.slice(0L, 128L), source);
      } catch (RuntimeException failure) {
      }
    }
  }

  public static int getCount() {
    return count;
  }

  public static GpuBuffer ensureBufferForClientPaletteBuffer() {
    return ensureBuffer();
  }

  public static float getSecondaryIntensity() {
    return secondaryIntensity;
  }

  public static float getIntensity() {
    return intensity;
  }

  private static float computeAmount(int[] intValues, int intValue, int intValue2) {
    int intValue3 = intValues[Math.max(0, Math.min(intValues.length - 1, intValue))];
    return (intValue3 >> 16 - intValue2 * 8 & 0xFF) / 255.0F;
  }

  public static float getAmount() {
    return (float) (System.currentTimeMillis() % 2200L) / 2200.0F;
  }

  public static void resetGpuBuffer() {
    if (gpuBuffer != null) {
      gpuBuffer.close();
      Object value = null;
      gpuBuffer = (GpuBuffer) value;
    }
  }

  public static int[] getCOUNT_ARRAY() {
    return COUNT_ARRAY;
  }

  public static int computeAmount(float floatValue) {
    int[] intValues = COUNT_ARRAY;
    int intValue = count;
    if (intValues == null || intValues.length == 0) {
      return 16777215;
    }
    if (intValue <= 1) {
      return intValues[0] & 16777215;
    }
    float floatValue2 = floatValue - (float) Math.floor(floatValue);
    int intValue2 = Math.max(0, Math.min(intValue - 1, (int) Math.floor((floatValue2 * intValue))));
    float floatValue3 = Math.max(0.0F, Math.min(1.0F, (floatValue2 * intValue) - intValue2));
    int intValue3 = intValue2 - 1;
    if (intValue3 < 0) {
      intValue3 += intValue;
    }
    int intValue4;
    if ((intValue4 = intValue2 + 1) >= intValue) {
      intValue4 -= intValue;
    }
    int intValue5;
    if ((intValue5 = intValue2 + 2) >= intValue) {
      intValue5 -= intValue;
    }
    float floatValue4 = 0.5F - 0.5F * (float) Math.cos(6.2831855F * floatValue2);
    float floatValue5 = Math.max(0.0F, Math.min(1.0F, secondaryIntensity));
    int intValue6 = 0;
    for (int index = 0; index < 3; index++) {
      int[] intValues2 = intValues;
      float floatValue6 = computeAmount(intValues, intValue3, index);
      intValues2 = intValues;
      float floatValue7 = computeAmount(intValues, intValue2, index);
      intValues2 = intValues;
      float floatValue8 = computeAmount(intValues, intValue4, index);
      intValues2 = intValues;
      float floatValue9 = computeAmount(intValues, intValue5, index);
      float floatValue10 =
          0.5F
              * (2.0F * floatValue7
                  + (-floatValue6 + floatValue8) * floatValue3
                  + (2.0F * floatValue6 - 5.0F * floatValue7 + 4.0F * floatValue8 - floatValue9)
                      * (floatValue3 * floatValue3)
                  + (-floatValue6 + 3.0F * floatValue7 - 3.0F * floatValue8 + floatValue9)
                      * ((floatValue3 * floatValue3) * floatValue3));
      float floatValue11 = computeAmount(floatValue4, index);
      int intValue15 =
          Math.round(
              Math.max(
                      0.0F,
                      Math.min(1.0F, (floatValue11 + (floatValue10 - floatValue11) * floatValue5)))
                  * 255.0F);
      intValue6 |= intValue15 << 16 - index * 8;
    }
    return intValue6;
  }

  public static boolean canComputeAmount() {
    return ThemeSettings.canComputeAmount();
  }

  public static int[] computeAmountWithAmount(float floatValue) {
    int intValue = Math.round(Math.max(0.0F, Math.min(1.0F, floatValue)) * 255.0F);
    float floatValue2 = intensity;
    return new int[] {
      intValue << 24 | computeAmount(floatValue2),
      intValue << 24 | computeAmount(floatValue2 + 0.25F),
      intValue << 24 | computeAmount(floatValue2 + 0.5F),
      intValue << 24 | computeAmount(floatValue2 + 0.75F)
    };
  }

  public static void getAmount(
      int intValue,
      int[] intValues,
      float intensity2,
      float intensity3,
      float intensity4,
      float intensity5,
      float intensity6) {
    if (intValue > 0 && intValue < 5 && intValues != null && intValues.length != 0) {
      GpuBuffer gpuBuffer2 = ensureBuffer();
      if (gpuBuffer2 != null) {
        try (MemoryStack memoryStack = MemoryStack.stackPush()) {
          ByteBuffer source = memoryStack.calloc(128);
          source.putFloat(0, 6.0F);
          source.putFloat(4, intensity2);
          source.putFloat(8, intensity3);
          source.putFloat(12, intensity5);
          source.putFloat(112, intensity6);
          source.putFloat(116, intensity4);
          source.putFloat(120, getAmount());
          for (int index = 0; index < 6; index++) {
            int intValue2 = intValues[Math.min(index, intValues.length - 1)] & 16777215;
            int intValue3 = (1 + index) * 4 * 4;
            source.putFloat(intValue3, (intValue2 >>> 16 & 0xFF) / 255.0F);
            source.putFloat(intValue3 + 4, (intValue2 >>> 8 & 0xFF) / 255.0F);
            source.putFloat(intValue3 + 8, (intValue2 & 0xFF) / 255.0F);
            source.putFloat(intValue3 + 12, 1.0F);
          }
          source.position(0);
          RenderSystem.getDevice()
              .createCommandEncoder()
              .writeToBuffer(gpuBuffer2.slice(intValue * 128, 128L), source);
        } catch (RuntimeException failure) {
        }
      }
    }
  }

  public static void getAmount(int intValue, int[] intValues, float intensity2, float intensity3) {
    getAmount(intValue, intValues, 0.0F, intensity2, 0.0F, 0.0F, intensity3);
  }

  public static void getAmount(
      int intValue, int[] intValues, float intensity2, float intensity3, float intensity4) {
    getAmount(intValue, intValues, intensity2, intensity3, intensity4, -1.0F, intensity3);
  }

  private static float computeAmount(float floatValue, int intValue) {
    int[] intValues = COUNT_ARRAY;
    int intValue2 = count;
    if (intValue2 <= 1) {
      return computeAmount(intValues, 0, intValue);
    } else {
      float floatValue2 = Math.max(0.0F, Math.min(1.0F, floatValue));
      int intValue3 =
          Math.max(0, Math.min(intValue2 - 1, (int) Math.floor((floatValue2 * (intValue2 - 1)))));
      int intValue4 = Math.min(intValue3 + 1, intValue2 - 1);
      float floatValue3 =
          Math.max(0.0F, Math.min(1.0F, (floatValue2 * (intValue2 - 1)) - intValue3));
      floatValue3 = floatValue3 * floatValue3 * (3.0F - 2.0F * floatValue3);
      int[] intValues2 = intValues;
      float floatValue4 = computeAmount(intValues, intValue3, intValue);
      intValues2 = intValues;
      float floatValue5 = computeAmount(intValues, intValue4, intValue);
      return floatValue4 + (floatValue5 - floatValue4) * floatValue3;
    }
  }

  private static GpuBuffer ensureBuffer() {
    if (gpuBuffer != null && !gpuBuffer.isClosed() && gpuBuffer.size() >= 640L) {
      return gpuBuffer;
    }
    resetGpuBuffer();
    try {
      gpuBuffer = RenderSystem.getDevice().createBuffer(() -> elementCodec, 136, 640L);
      return gpuBuffer;
    } catch (RuntimeException failure) {
      return null;
    }
  }

  public static float getPrimaryIntensity() {
    return primaryIntensity;
  }

  private static int computeCount(int intValue, int intValue2, float floatValue) {
    float floatValue2 = floatValue < 0.0F ? 0.0F : Math.min(floatValue, 1.0F);
    int intValue3 =
        Math.round(
            (intValue >> 16 & 0xFF)
                + ((intValue2 >> 16 & 0xFF) - (intValue >> 16 & 0xFF)) * floatValue2);
    int intValue4 =
        Math.round(
            (intValue >> 8 & 0xFF)
                + ((intValue2 >> 8 & 0xFF) - (intValue >> 8 & 0xFF)) * floatValue2);
    int intValue5 =
        Math.round((intValue & 0xFF) + ((intValue2 & 0xFF) - (intValue & 0xFF)) * floatValue2);
    return intValue3 << 16 | intValue4 << 8 | intValue5;
  }

  private static void computeCount(int[] intValues, int[] intValues2) {
    if (intValues.length != 1) {
      for (int index = 0; index < intValues2.length; index++) {
        float floatValue = intValues2.length <= 1 ? 0.0F : (float) index / (intValues2.length - 1);
        float floatValue2 = floatValue * (intValues.length - 1);
        int index2 = (int) floatValue2;
        if (index2 > intValues.length - 2) {
          index2 = intValues.length - 2;
        }
        int intValue = intValues[index2];
        int intValue2 = intValues[index2 + 1];
        float floatValue3 = floatValue2 - index2;
        intValues2[index] = computeCount(intValue, intValue2, floatValue3);
      }
    } else {
      int intValue3 = intValues[0] & 16777215;
      for (int index3 = 0; index3 < intValues2.length; index3++) {
        intValues2[index3] = intValue3;
      }
    }
  }

  public static float getIntensityAmount() {
    return intensityAmount;
  }
}
