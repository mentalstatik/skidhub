package water.client.internal;

import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.systems.RenderSystem;
import java.nio.ByteBuffer;
import java.util.Arrays;
import org.lwjgl.system.MemoryStack;

public final class ClientSplitBuffer {
  private static final float[] AMOUNT_ARRAY = new float[192];
  private static int count;
  private static GpuBuffer gpuBuffer;
  private static final String elementCodec = "waterclient_client_splits";

  private ClientSplitBuffer() {}

  public static void resetCount() {
    count = 0;
    Arrays.fill(AMOUNT_ARRAY, 0.0F);
  }

  public static void getDevice() {
    GpuBuffer gpuBuffer2 = ensureBuffer();
    if (gpuBuffer2 != null) {
      try (MemoryStack memoryStack = MemoryStack.stackPush()) {
        ByteBuffer source = memoryStack.calloc(768);
        for (int index = 0; index < 192; index++) {
          source.putFloat(index * 4, AMOUNT_ARRAY[index]);
        }
        source.position(0);
        RenderSystem.getDevice()
            .createCommandEncoder()
            .writeToBuffer(gpuBuffer2.slice(0L, 768L), source);
      } catch (RuntimeException failure) {
      }
    }
  }

  public static int computeCount(
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      float floatValue5,
      float floatValue6,
      float floatValue7,
      float floatValue8,
      float floatValue9,
      float floatValue10) {
    if (count >= 16) {
      return 0;
    }
    int intValue = count;
    count = (count + 1);
    int index = intValue * 3 * 4;
    AMOUNT_ARRAY[index] = floatValue;
    AMOUNT_ARRAY[index + 1] = floatValue2;
    AMOUNT_ARRAY[index + 2] = floatValue3;
    AMOUNT_ARRAY[index + 3] = floatValue4;
    AMOUNT_ARRAY[index + 4] = floatValue5;
    AMOUNT_ARRAY[index + 5] = floatValue6;
    AMOUNT_ARRAY[index + 6] = floatValue7;
    AMOUNT_ARRAY[index + 7] = floatValue8;
    AMOUNT_ARRAY[index + 8] = floatValue9;
    AMOUNT_ARRAY[index + 9] = floatValue10;
    return intValue + 1;
  }

  public static GpuBuffer ensureBufferForClientSplitBuffer() {
    return ensureBuffer();
  }

  public static void resetGpuBuffer() {
    if (gpuBuffer != null) {
      gpuBuffer.close();
      Object value = null;
      gpuBuffer = (GpuBuffer) value;
    }
  }

  private static GpuBuffer ensureBuffer() {
    if (gpuBuffer != null && !gpuBuffer.isClosed() && gpuBuffer.size() >= 768L) {
      return gpuBuffer;
    }
    resetGpuBuffer();
    try {
      gpuBuffer = RenderSystem.getDevice().createBuffer(() -> elementCodec, 136, 768L);
      return gpuBuffer;
    } catch (RuntimeException failure) {
      return null;
    }
  }
}
