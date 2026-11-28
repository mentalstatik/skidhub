package water.client.internal;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import org.lwjgl.BufferUtils;

@Environment(EnvType.CLIENT)
public final class ShaderResources {
  private ShaderResources() {}

  public static String getAppend(String resourcePath) {
    GlRenderBackend.ensureInitialized();
    ClassLoader classLoader = ShaderResources.class.getClassLoader();
    try (InputStream inputStream =
        ProtectedResources.decode(classLoader.getResourceAsStream(resourcePath))) {
      if (inputStream == null) {
        throw new IllegalStateException("Resource not found: " + resourcePath);
      }
      try (BufferedReader bufferedReader =
          new BufferedReader(new InputStreamReader(inputStream, StandardCharsets.UTF_8))) {
        StringBuilder builder = new StringBuilder();
        String text;
        while ((text = bufferedReader.readLine()) != null) {
          builder.append(text).append('\n');
        }
        return builder.toString();
      }
    } catch (IOException failure) {
      throw new RuntimeException("Failed to read resource: " + resourcePath, failure);
    }
  }

  public static ByteBuffer createByteBuffer(String resourcePath) {
    GlRenderBackend.ensureInitialized();
    ClassLoader classLoader = ShaderResources.class.getClassLoader();
    try (InputStream inputStream =
        ProtectedResources.decode(classLoader.getResourceAsStream(resourcePath))) {
      if (inputStream == null) {
        throw new IllegalStateException("Resource not found: " + resourcePath);
      }
      byte[] allBytes = inputStream.readAllBytes();
      ByteBuffer byteBuffer = BufferUtils.createByteBuffer(allBytes.length);
      byteBuffer.put(allBytes).flip();
      return byteBuffer;
    } catch (IOException failure) {
      throw new RuntimeException("Failed to read resource: " + resourcePath, failure);
    }
  }
}
