package water.client.internal;

import java.nio.ByteBuffer;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL13;
import org.lwjgl.opengl.GL15;
import org.lwjgl.opengl.GL20;
import org.lwjgl.opengl.GL30;
import water.client.module.FeatureModule;

@Environment(EnvType.CLIENT)
public final class BlurRenderer {
  private final ShaderProgram assetsWaterclientShadersBlurBlurDownsampleShaderProgram;
  private final ShaderProgram assetsWaterclientShadersBlurBlurUpsampleShaderProgram;
  private final ShaderProgram assetsWaterclientShadersBlurBlurSmallHorizontalShaderProgram;
  private final ShaderProgram assetsWaterclientShadersBlurBlurSmallVerticalShaderProgram;
  private final int internalformat;
  private final int type;
  private final int location;
  private final int locationCount;
  private final int primaryLocation;
  private final int secondaryLocation;
  private final int tertiaryLocation;
  private final int quaternaryLocation;
  private final int quinaryLocation;
  private final int senaryLocation;
  private final int septenaryLocation;
  private final int octonaryLocation;
  private final int nonaryLocation;
  private final int denaryLocation;
  private int array;
  private int buffer;
  private final BlurRenderer.Framebuffer[] framebufferArray = new BlurRenderer.Framebuffer[6];
  private final BlurRenderer.Framebuffer framebuffer = new BlurRenderer.Framebuffer();
  private final BlurRenderer.Framebuffer primaryFramebuffer = new BlurRenderer.Framebuffer();

  public float getAmount() {
    return 0.5F;
  }

  public float getAmountForBlurRenderer() {
    return 30.0F;
  }

  public BlurRenderer() {
    this(34842, 5126);
  }

  public BlurRenderer(int internalformat2, int type2) {
    if (internalformat2 == 0) {
      throw new IllegalArgumentException(
          "intermediateInternalFormat must be a valid OpenGL format constant");
    }
    if (type2 == 0) {
      throw new IllegalArgumentException(
          "intermediatePixelType must be a valid OpenGL pixel type constant");
    }
    this.assetsWaterclientShadersBlurBlurDownsampleShaderProgram =
        ShaderProgram.getAppend(
            "assets/waterclient/shaders/blur/blur_fullscreen.vert",
            "assets/waterclient/shaders/blur/blur_downsample.frag");
    this.assetsWaterclientShadersBlurBlurUpsampleShaderProgram =
        ShaderProgram.getAppend(
            "assets/waterclient/shaders/blur/blur_fullscreen.vert",
            "assets/waterclient/shaders/blur/blur_upsample.frag");
    this.assetsWaterclientShadersBlurBlurSmallHorizontalShaderProgram =
        ShaderProgram.getAppend(
            "assets/waterclient/shaders/blur/blur_fullscreen.vert",
            "assets/waterclient/shaders/blur/blur_small_horizontal.frag");
    this.assetsWaterclientShadersBlurBlurSmallVerticalShaderProgram =
        ShaderProgram.getAppend(
            "assets/waterclient/shaders/blur/blur_fullscreen.vert",
            "assets/waterclient/shaders/blur/blur_small_vertical.frag");
    this.internalformat = internalformat2;
    this.type = type2;
    this.location =
        this.assetsWaterclientShadersBlurBlurDownsampleShaderProgram.glGetUniformLocation(
            "uSource");
    this.locationCount =
        this.assetsWaterclientShadersBlurBlurDownsampleShaderProgram.glGetUniformLocation(
            "uTexelSize");
    this.primaryLocation =
        this.assetsWaterclientShadersBlurBlurDownsampleShaderProgram.glGetUniformLocation(
            "uOffset");
    this.secondaryLocation =
        this.assetsWaterclientShadersBlurBlurUpsampleShaderProgram.glGetUniformLocation("uSource");
    this.tertiaryLocation =
        this.assetsWaterclientShadersBlurBlurUpsampleShaderProgram.glGetUniformLocation(
            "uTexelSize");
    this.quaternaryLocation =
        this.assetsWaterclientShadersBlurBlurUpsampleShaderProgram.glGetUniformLocation("uOffset");
    this.quinaryLocation =
        this.assetsWaterclientShadersBlurBlurSmallHorizontalShaderProgram.glGetUniformLocation(
            "uSource");
    this.senaryLocation =
        this.assetsWaterclientShadersBlurBlurSmallHorizontalShaderProgram.glGetUniformLocation(
            "uTexelSize");
    this.septenaryLocation =
        this.assetsWaterclientShadersBlurBlurSmallHorizontalShaderProgram.glGetUniformLocation(
            "uRadius");
    this.octonaryLocation =
        this.assetsWaterclientShadersBlurBlurSmallVerticalShaderProgram.glGetUniformLocation(
            "uSource");
    this.nonaryLocation =
        this.assetsWaterclientShadersBlurBlurSmallVerticalShaderProgram.glGetUniformLocation(
            "uTexelSize");
    this.denaryLocation =
        this.assetsWaterclientShadersBlurBlurSmallVerticalShaderProgram.glGetUniformLocation(
            "uRadius");
    for (int index = 0; index < this.framebufferArray.length; index++) {
      this.framebufferArray[index] = new BlurRenderer.Framebuffer();
    }
    this.array = GL30.glGenVertexArrays();
    this.buffer = GL15.glGenBuffers();
    GL30.glBindVertexArray(this.array);
    GL15.glBindBuffer(34962, this.buffer);
    float[] data =
        new float[] {
          -1.0F, -1.0F, 0.0F, 0.0F, 1.0F, -1.0F, 1.0F, 0.0F, -1.0F, 1.0F, 0.0F, 1.0F, 1.0F, 1.0F,
          1.0F, 1.0F
        };
    GL15.glBufferData(34962, data, 35044);
    GL20.glEnableVertexAttribArray(0);
    GL20.glVertexAttribPointer(0, 2, 5126, false, 16, 0L);
    GL20.glEnableVertexAttribArray(1);
    GL20.glVertexAttribPointer(1, 2, 5126, false, 16, 8L);
    GL30.glBindVertexArray(0);
    GL15.glBindBuffer(34962, 0);
  }

  public void applyShaderProgram() {
    for (BlurRenderer.Framebuffer framebuffer2 : this.framebufferArray) {
      this.updateTexture(framebuffer2);
    }
    BlurRenderer.Framebuffer framebuffer3 = this.framebuffer;
    this.updateTexture(framebuffer3);
    BlurRenderer.Framebuffer primaryFramebuffer2 = this.primaryFramebuffer;
    this.updateTexture(primaryFramebuffer2);
    if (this.array != 0) {
      GL30.glDeleteVertexArrays(this.array);
      this.array = 0;
    }
    if (this.buffer != 0) {
      GL15.glDeleteBuffers(this.buffer);
      this.buffer = 0;
    }
    this.assetsWaterclientShadersBlurBlurDownsampleShaderProgram
        .applyShaderProgramAndGlDeleteProgram();
    this.assetsWaterclientShadersBlurBlurUpsampleShaderProgram
        .applyShaderProgramAndGlDeleteProgram();
    this.assetsWaterclientShadersBlurBlurSmallHorizontalShaderProgram
        .applyShaderProgramAndGlDeleteProgram();
    this.assetsWaterclientShadersBlurBlurSmallVerticalShaderProgram
        .applyShaderProgramAndGlDeleteProgram();
    FeatureModule.ensureInitialized();
  }

  public int getDisable(int texture2, int width, int height, float rainGradient) {
    return this.getDisableForTexture(texture2, width, height, rainGradient);
  }

  public int getDisableForTexture(
      int texture2, int viewportWidth, int viewportHeight, float rainGradient) {
    if (texture2 != 0 && viewportWidth > 0 && viewportHeight > 0) {
      GlStateTracker.Snapshot integer = GlStateTracker.getInteger();
      try {
        float floatValue = Math.max(rainGradient, 0.5F);
        int intValue = 0;
        float[] floatValues = null;
        if ((floatValue <= 30.0F)) {
          BlurRenderer.Framebuffer framebuffer2 = this.framebuffer;
          this.updateTexture(framebuffer2, viewportWidth, viewportHeight);
          BlurRenderer.Framebuffer primaryFramebuffer2 = this.primaryFramebuffer;
          this.updateTexture(primaryFramebuffer2, viewportWidth, viewportHeight);
        } else {
          intValue = this.min(floatValue, viewportWidth, viewportHeight);
          if (intValue <= 0) {
            return texture2;
          }
          floatValues = this.computeAmountArray(intValue, floatValue);
          this.updateTexture(viewportWidth, viewportHeight, intValue);
          BlurRenderer.Framebuffer framebuffer3 = this.framebuffer;
          this.updateTexture(framebuffer3, viewportWidth, viewportHeight);
        }
        try {
          int[] intValues = new int[] {3553};
          try (GpuBufferResource integer2 = GpuBufferResource.getInteger(intValues)) {
            GL11.glDisable(3089);
            GL11.glDisable(2929);
            GL11.glDisable(2884);
            GL11.glDisable(3042);
            GL11.glDisable(36281);
            GL11.glColorMask(true, true, true, true);
            GL11.glDepthMask(true);
            GL13.glActiveTexture(33984);
            GL30.glBindVertexArray(this.array);
            GL15.glBindBuffer(34962, this.buffer);
            GL20.glEnableVertexAttribArray(0);
            GL20.glVertexAttribPointer(0, 2, 5126, false, 16, 0L);
            GL20.glEnableVertexAttribArray(1);
            GL20.glVertexAttribPointer(1, 2, 5126, false, 16, 8L);
            if ((floatValue <= 30.0F)) {
              this.applyShaderProgram(texture2, viewportWidth, viewportHeight, floatValue);
            } else {
              this.bindTexture(texture2, viewportWidth, viewportHeight, intValue, floatValues);
            }
            return this.framebuffer.texture;
          }
        } finally {
          GL30.glBindVertexArray(0);
          GL20.glUseProgram(0);
          GL30.glBindFramebuffer(36160, 0);
          GL13.glActiveTexture(33984);
          GL11.glBindTexture(3553, 0);
        }
      } finally {
        GlStateTracker.bindBuffer(integer);
      }
    } else {
      return 0;
    }
  }

  private void applyShaderProgram(int texture2, int intValue, int intValue2, float v0) {
    this.assetsWaterclientShadersBlurBlurSmallHorizontalShaderProgram.applyShaderProgram();
    if (this.quinaryLocation >= 0) {
      GL20.glUniform1i(this.quinaryLocation, 0);
    }
    if (this.senaryLocation >= 0) {
      GL20.glUniform2f(
          this.senaryLocation, 1.0F / Math.max(1, intValue), 1.0F / Math.max(1, intValue2));
    }
    if (this.septenaryLocation >= 0) {
      GL20.glUniform1f(this.septenaryLocation, v0);
    }
    BlurRenderer.Framebuffer primaryFramebuffer2 = this.primaryFramebuffer;
    this.bindFramebuffer(primaryFramebuffer2);
    GL11.glBindTexture(3553, texture2);
    this.getINSTANCE();
    this.assetsWaterclientShadersBlurBlurSmallVerticalShaderProgram.applyShaderProgram();
    if (this.octonaryLocation >= 0) {
      GL20.glUniform1i(this.octonaryLocation, 0);
    }
    if (this.nonaryLocation >= 0) {
      GL20.glUniform2f(
          this.nonaryLocation, 1.0F / Math.max(1, intValue), 1.0F / Math.max(1, intValue2));
    }
    if (this.denaryLocation >= 0) {
      GL20.glUniform1f(this.denaryLocation, v0);
    }
    BlurRenderer.Framebuffer framebuffer2 = this.framebuffer;
    this.bindFramebuffer(framebuffer2);
    GL11.glBindTexture(3553, this.primaryFramebuffer.texture);
    this.getINSTANCE();
  }

  private void bindTexture(
      int texture2, int intValue, int intValue2, int intValue3, float[] floatValues) {
    if (floatValues != null && floatValues.length == intValue3) {
      int texture3 = texture2;
      int intValue4 = intValue;
      int intValue5 = intValue2;
      this.assetsWaterclientShadersBlurBlurDownsampleShaderProgram.applyShaderProgram();
      if (this.location >= 0) {
        GL20.glUniform1i(this.location, 0);
      }
      for (int index = 0; index < intValue3; index++) {
        BlurRenderer.Framebuffer framebuffer2 = this.framebufferArray[index];
        this.bindFramebuffer(framebuffer2);
        if (this.locationCount >= 0) {
          GL20.glUniform2f(
              this.locationCount, 1.0F / Math.max(1, intValue4), 1.0F / Math.max(1, intValue5));
        }
        if (this.primaryLocation >= 0) {
          GL20.glUniform1f(this.primaryLocation, floatValues[index]);
        }
        GL11.glBindTexture(3553, texture3);
        this.getINSTANCE();
        texture3 = framebuffer2.texture;
        intValue4 = framebuffer2.w;
        intValue5 = framebuffer2.h;
      }
      this.assetsWaterclientShadersBlurBlurUpsampleShaderProgram.applyShaderProgram();
      if (this.secondaryLocation >= 0) {
        GL20.glUniform1i(this.secondaryLocation, 0);
      }
      for (int index2 = intValue3 - 2; index2 >= 0; index2--) {
        BlurRenderer.Framebuffer framebuffer3 = this.framebufferArray[index2];
        this.bindFramebuffer(framebuffer3);
        if (this.tertiaryLocation >= 0) {
          GL20.glUniform2f(
              this.tertiaryLocation, 1.0F / Math.max(1, intValue4), 1.0F / Math.max(1, intValue5));
        }
        if (this.quaternaryLocation >= 0) {
          GL20.glUniform1f(this.quaternaryLocation, floatValues[index2]);
        }
        GL11.glBindTexture(3553, texture3);
        this.getINSTANCE();
        texture3 = framebuffer3.texture;
        intValue4 = framebuffer3.w;
        intValue5 = framebuffer3.h;
      }
      BlurRenderer.Framebuffer framebuffer4 = this.framebuffer;
      this.bindFramebuffer(framebuffer4);
      if (this.tertiaryLocation >= 0) {
        GL20.glUniform2f(
            this.tertiaryLocation, 1.0F / Math.max(1, intValue4), 1.0F / Math.max(1, intValue5));
      }
      if (this.quaternaryLocation >= 0) {
        GL20.glUniform1f(this.quaternaryLocation, floatValues.length > 0 ? floatValues[0] : 0.5F);
      }
      GL11.glBindTexture(3553, texture3);
      this.getINSTANCE();
    } else {
      throw new IllegalArgumentException("offsets length must match passCount");
    }
  }

  private void getINSTANCE() {
    RenderProfiler.getINSTANCE().updateCount(2);
    GL11.glDrawArrays(5, 0, 4);
  }

  private void bindFramebuffer(BlurRenderer.Framebuffer framebuffer2) {
    GL30.glBindFramebuffer(36160, framebuffer2.framebuffer);
    GL11.glViewport(0, 0, framebuffer2.w, framebuffer2.h);
    GL11.glDrawBuffer(36064);
  }

  private void updateTexture(int intValue, int intValue2, int intValue3) {
    for (int index = 0; index < intValue3; index++) {
      int intValue4 = 1 << index + 1;
      int viewportWidth = Math.max(1, intValue / intValue4);
      int viewportHeight = Math.max(1, intValue2 / intValue4);
      BlurRenderer.Framebuffer framebuffer2 = this.framebufferArray[index];
      this.updateTexture(framebuffer2, viewportWidth, viewportHeight);
    }
  }

  private void updateTexture(
      BlurRenderer.Framebuffer framebuffer2, int viewportWidth, int viewportHeight) {
    if (framebuffer2.texture != 0
        && (framebuffer2.w != viewportWidth || framebuffer2.h != viewportHeight)) {
      GL11.glDeleteTextures(framebuffer2.texture);
      GL30.glDeleteFramebuffers(framebuffer2.framebuffer);
      framebuffer2.texture = 0;
      framebuffer2.framebuffer = 0;
    }
    if (framebuffer2.texture == 0) {
      framebuffer2.texture = this.glGenTextures(viewportWidth, viewportHeight);
      int texture2 = framebuffer2.texture;
      framebuffer2.framebuffer = this.glGenFramebuffers(texture2);
    }
    framebuffer2.w = viewportWidth;
    framebuffer2.h = viewportHeight;
  }

  private void updateTexture(BlurRenderer.Framebuffer framebuffer2) {
    if (framebuffer2 != null) {
      if (framebuffer2.texture != 0) {
        GL11.glDeleteTextures(framebuffer2.texture);
        framebuffer2.texture = 0;
      }
      if (framebuffer2.framebuffer != 0) {
        GL30.glDeleteFramebuffers(framebuffer2.framebuffer);
        framebuffer2.framebuffer = 0;
      }
      framebuffer2.w = 0;
      framebuffer2.h = 0;
    }
  }

  private int glGenTextures(int width, int height) {
    int texture2 = GL11.glGenTextures();
    GL11.glBindTexture(3553, texture2);
    GL11.glTexParameteri(3553, 10241, 9729);
    GL11.glTexParameteri(3553, 10240, 9729);
    GL11.glTexParameteri(3553, 10242, 33071);
    GL11.glTexParameteri(3553, 10243, 33071);
    GL11.glTexParameteri(3553, 33084, 0);
    GL11.glTexParameteri(3553, 33085, 0);
    GL11.glTexImage2D(
        3553, 0, this.internalformat, width, height, 0, 6408, this.type, (ByteBuffer) null);
    GL11.glBindTexture(3553, 0);
    return texture2;
  }

  private int glGenFramebuffers(int texture2) {
    int framebuffer2 = GL30.glGenFramebuffers();
    GL30.glBindFramebuffer(36160, framebuffer2);
    GL30.glFramebufferTexture2D(36160, 36064, 3553, texture2, 0);
    int intValue = GL30.glCheckFramebufferStatus(36160);
    GL30.glBindFramebuffer(36160, 0);
    if (intValue != 36053) {
      GL30.glDeleteFramebuffers(framebuffer2);
      GL11.glDeleteTextures(texture2);
      throw new IllegalStateException("Blur framebuffer incomplete: status=" + intValue);
    } else {
      return framebuffer2;
    }
  }

  private int min(float floatValue, int intValue, int intValue2) {
    int index = 0;
    int intValue3 = intValue;
    int intValue4 = intValue2;
    while (index < 6 && (intValue3 > 1 || intValue4 > 1)) {
      intValue3 = Math.max(1, intValue3 / 2);
      intValue4 = Math.max(1, intValue4 / 2);
      index++;
      if (intValue3 == 1 && intValue4 == 1) {
        break;
      }
    }
    if (index == 0) {
      index = 1;
    }
    int intValue5 = Math.max(1, (int) Math.ceil(Math.sqrt(floatValue / 2.0F)));
    return Math.min(index, intValue5);
  }

  private float[] computeAmountArray(int intValue, float floatValue) {
    float[] floatValues = new float[intValue];
    for (int index = 0; index < intValue; index++) {
      float floatValue2 = 1.0F / (1 << index);
      float floatValue3 = floatValue / intValue;
      floatValues[index] = Math.max(0.5F, floatValue3 * floatValue2 * 2.0F + 0.5F);
    }
    return floatValues;
  }

  @Environment(EnvType.CLIENT)
  private static final class Framebuffer {
    int framebuffer;
    int texture;
    int w;
    int h;
  }
}
