package water.client.internal;

import java.nio.IntBuffer;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import org.lwjgl.opengl.GL20;
import org.lwjgl.system.MemoryStack;

@Environment(EnvType.CLIENT)
public final class ShaderProgram {
  private final int program;

  public ShaderProgram(String string, String string2) {
    int shader = glCreateShader(35633, string);
    int shader2 = glCreateShader(35632, string2);
    this.program = GL20.glCreateProgram();
    GlRenderBackend.ensureInitialized();
    GL20.glAttachShader(this.program, shader);
    GL20.glAttachShader(this.program, shader2);
    GL20.glLinkProgram(this.program);
    try (MemoryStack memoryStack = MemoryStack.stackPush()) {
      IntBuffer params = memoryStack.mallocInt(1);
      GL20.glGetProgramiv(this.program, 35714, params);
      if (params.get(0) == 0) {
        String text = GL20.glGetProgramInfoLog(this.program);
        GL20.glDeleteShader(shader);
        GL20.glDeleteShader(shader2);
        GL20.glDeleteProgram(this.program);
        throw new IllegalStateException("Program link failed: " + text);
      }
    }
    GL20.glDetachShader(this.program, shader);
    GL20.glDetachShader(this.program, shader2);
    GL20.glDeleteShader(shader);
    GL20.glDeleteShader(shader2);
  }

  public static ShaderProgram getAppend(String resourcePath, String resourcePath2) {
    String append = ShaderResources.getAppend(resourcePath);
    String append2 = ShaderResources.getAppend(resourcePath2);
    return new ShaderProgram(append, append2);
  }

  private static int glCreateShader(int type, String string) {
    int shader = GL20.glCreateShader(type);
    GlRenderBackend.ensureInitialized();
    GL20.glShaderSource(shader, string);
    GL20.glCompileShader(shader);
    try (MemoryStack memoryStack = MemoryStack.stackPush()) {
      IntBuffer params = memoryStack.mallocInt(1);
      GL20.glGetShaderiv(shader, 35713, params);
      if (params.get(0) == 0) {
        String text = GL20.glGetShaderInfoLog(shader);
        GL20.glDeleteShader(shader);
        throw new IllegalStateException("Shader compile failed: " + text);
      }
    }
    return shader;
  }

  public void applyShaderProgram() {
    GL20.glUseProgram(this.program);
  }

  public void applyShaderProgramAndGlDeleteProgram() {
    GL20.glDeleteProgram(this.program);
  }

  public int getProgram() {
    return this.program;
  }

  public int glGetUniformLocation(String name) {
    return GL20.glGetUniformLocation(this.program, name);
  }
}
