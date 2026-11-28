package water.client.internal;

import java.nio.ByteBuffer;
import java.nio.IntBuffer;
import java.util.HashMap;
import java.util.Map;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import org.lwjgl.stb.STBImage;
import org.lwjgl.system.MemoryStack;
import org.lwjgl.system.MemoryUtil;

@Environment(EnvType.CLIENT)
public final class TextureLoader {
  private static GlRenderBackend glRenderBackend;
  private static final Map<String, Integer> INTEGERS_BY_STRING = new HashMap<>();

  private TextureLoader() {}

  public static void setGlRenderBackend(GlRenderBackend glRenderBackend2) {
    glRenderBackend = glRenderBackend2;
  }

  public static int getAddSuppressed(String val$block) {
    if (glRenderBackend == null) {
      throw new IllegalStateException("TextureLoader.initialize() must be called first");
    }
    Integer intValue = INTEGERS_BY_STRING.get(val$block);
    if (intValue != null) {
      return intValue;
    }
    int intValue2 = getAddSuppressedForErr(val$block);
    if (intValue2 > 0) {
      INTEGERS_BY_STRING.put(val$block, intValue2);
    }
    return intValue2;
  }

  private static int getAddSuppressedForErr(String resourcePath) {
    ByteBuffer buffer;
    try {
      buffer = ShaderResources.createByteBuffer(resourcePath);
    } catch (Exception failure) {
      System.err.println("Failed to read texture resource: " + resourcePath);
      failure.printStackTrace();
      return 0;
    }
    try (MemoryStack memoryStack = MemoryStack.stackPush()) {
      IntBuffer x = memoryStack.mallocInt(1);
      IntBuffer y = memoryStack.mallocInt(1);
      IntBuffer channels_in_file = memoryStack.mallocInt(1);
      ByteBuffer retval_from_stbi_load =
          STBImage.stbi_load_from_memory(buffer, x, y, channels_in_file, 4);
      if (retval_from_stbi_load != null) {
        int width = x.get(0);
        int height = y.get(0);
        long longValue = (long) width * height * 4L;
        if (width <= 0 || height <= 0 || longValue <= 0L || longValue > 2147483647L) {
          STBImage.stbi_image_free(retval_from_stbi_load);
          throw new IllegalStateException("Invalid decoded texture size: " + width + "x" + height);
        }
        int size = (int) longValue;
        ByteBuffer pixels = MemoryUtil.memAlloc(size);
        int intValue;
        try {
          ByteBuffer byteBuffer = retval_from_stbi_load.duplicate();
          byteBuffer.position(0);
          byteBuffer.limit(size);
          pixels.put(byteBuffer).flip();
          intValue = glRenderBackend.glGenTextures(width, height, pixels);
        } finally {
          MemoryUtil.memFree(pixels);
          STBImage.stbi_image_free(retval_from_stbi_load);
        }
        System.out.println(
            "[TextureLoader] Loaded: "
                + resourcePath
                + " ("
                + width
                + "x"
                + height
                + ") -> ID "
                + intValue);
        return intValue;
      }
      System.err.println(
          "Failed to decode texture: " + resourcePath + " - " + STBImage.stbi_failure_reason());
    }
    return 0;
  }

  public static void clear() {
    INTEGERS_BY_STRING.clear();
  }
}
