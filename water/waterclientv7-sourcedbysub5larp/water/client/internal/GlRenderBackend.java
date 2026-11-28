package water.client.internal;

import com.mojang.blaze3d.systems.CommandEncoder;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.GpuTexture;
import com.mojang.blaze3d.textures.TextureFormat;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gl.Framebuffer;
import net.minecraft.client.texture.GlTexture;
import org.lwjgl.opengl.GL;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL12;
import org.lwjgl.opengl.GL13;
import org.lwjgl.opengl.GL14;
import org.lwjgl.opengl.GL15;
import org.lwjgl.opengl.GL20;
import org.lwjgl.opengl.GL30;
import org.lwjgl.opengl.GL31;
import org.lwjgl.opengl.GL33;
import org.lwjgl.opengl.GL43;
import org.lwjgl.opengl.GLCapabilities;
import org.lwjgl.opengl.GLDebugMessageCallback;
import org.lwjgl.opengl.KHRDebug;

@Environment(EnvType.CLIENT)
public final class GlRenderBackend {
  private static final float[] AMOUNT_ARRAY;
  private final boolean enabled;
  private final boolean primaryEnabled;
  private final ShaderProgram assetsWaterclientShadersShapeShaderProgram;
  private final int array;
  private final int buffer;
  private final int bufferCount;
  private final ByteBuffer byteBuffer;
  private int primcount = 0;
  private GlStateTracker.Snapshot snapshot;
  private int w;
  private int h;
  private boolean secondaryEnabled = false;
  private int count = 0;
  private int primaryCount = 0;
  private int secondaryCount = Integer.MAX_VALUE;
  private int tertiaryCount = Integer.MAX_VALUE;
  private float amount = 0.0F;
  private float primaryAmount = 0.0F;
  private float secondaryAmount = 0.0F;
  private float tertiaryAmount = 0.0F;
  private final Map<Integer, Integer> integersByInteger = new HashMap<>();
  private final List<Integer> integers = new ArrayList<>(16);
  private int location = -1;
  private boolean tertiaryEnabled = false;
  private int texture = 0;
  private int widthCount = 0;
  private int heightCount = 0;
  private int framebuffer = 0;
  private int textureCount = 0;
  private int quaternaryCount = 0;
  private int quinaryCount = 0;
  private int framebufferCount = 0;
  private float quaternaryAmount = 0.5F;
  private float quinaryAmount = 0.5F;
  private int primaryTexture = 0;
  private int primaryWidth = 0;
  private int primaryHeight = 0;
  private int primaryFramebuffer = 0;
  private final DepthRenderTarget depthRenderTarget = new DepthRenderTarget();
  private int secondaryFramebuffer = 0;
  private int arrayCount = 0;
  private int primaryBuffer = 0;
  private ShaderProgram shaderProgram;
  private int locationCount = -1;
  private GLDebugMessageCallback callback;
  private final BlurRenderer blurRenderer = new BlurRenderer(32856, 5121);
  private final BlurRenderer primaryBlurRenderer = new BlurRenderer(32856, 5121);
  private GpuTexture waterclientBlurCaptureGpuTexture = null;
  private int width = 0;
  private int height = 0;
  private int glId = 0;
  private int senaryCount = 0;
  private int septenaryCount = 0;
  private int octonaryCount = 0;
  private float senaryAmount = 1.0F;
  private float septenaryAmount = 1.0F;
  private int blurRegionTexture = 0;
  private int blurRegionX = 0;
  private int blurRegionY = 0;
  private int blurRegionWidth = 0;
  private int blurRegionHeight = 0;
  private boolean quaternaryEnabled = false;

  private static int computeCount(int intValue) {
    return (intValue >>> 24 & 0xFF) << 24
        | (intValue & 0xFF) << 16
        | (intValue >> 8 & 0xFF) << 8
        | (intValue >> 16 & 0xFF);
  }

  private void clear() {
    this.clearForByteBuffer();
  }

  private void clearForByteBuffer() {
    if (this.primcount + 1 > 4096) {
      this.bindBuffer();
      this.primcount = 0;
      this.byteBuffer.clear();
      this.integersByInteger.clear();
      this.integers.clear();
    }
  }

  public GlRenderBackend() {
    GLCapabilities capabilities = GL.getCapabilities();
    this.enabled = capabilities.OpenGL43 || capabilities.GL_ARB_shader_storage_buffer_object;
    this.primaryEnabled = capabilities.OpenGL43 || capabilities.GL_KHR_debug;
    boolean flag = capabilities.OpenGL33 || capabilities.GL_ARB_instanced_arrays;
    boolean flag2 = capabilities.OpenGL31 || capabilities.GL_ARB_draw_instanced;
    if (this.enabled || flag && flag2) {
      String resourcePath =
          this.enabled
              ? "assets/waterclient/shaders/shape.vert"
              : "assets/waterclient/shaders/shape_compat.vert";
      this.assetsWaterclientShadersShapeShaderProgram =
          ShaderProgram.getAppend(resourcePath, "assets/waterclient/shaders/shape.frag");
      this.array = GL30.glGenVertexArrays();
      int buffer2 = GL15.glGenBuffers();
      GL30.glBindVertexArray(this.array);
      GL15.glBindBuffer(34962, buffer2);
      float[] data =
          new float[] {0.0F, 0.0F, 1.0F, 0.0F, 1.0F, 1.0F, 0.0F, 0.0F, 1.0F, 1.0F, 0.0F, 1.0F};
      GL15.glBufferData(34962, data, 35044);
      GL20.glEnableVertexAttribArray(0);
      GL20.glVertexAttribPointer(0, 2, 5126, false, 0, 0L);
      int buffer3 = 0;
      if (!this.enabled) {
        buffer3 = GL15.glGenBuffers();
        GL15.glBindBuffer(34962, buffer3);
        GL20.glEnableVertexAttribArray(1);
        GL20.glVertexAttribPointer(1, 4, 5126, false, 144, 0L);
        GL33.glVertexAttribDivisor(1, 1);
        GL20.glEnableVertexAttribArray(2);
        GL20.glVertexAttribPointer(2, 4, 5126, false, 144, 16L);
        GL33.glVertexAttribDivisor(2, 1);
        GL20.glEnableVertexAttribArray(3);
        GL30.glVertexAttribIPointer(3, 4, 5124, 144, 32L);
        GL33.glVertexAttribDivisor(3, 1);
        GL20.glEnableVertexAttribArray(4);
        GL20.glVertexAttribPointer(4, 4, 5126, false, 144, 48L);
        GL33.glVertexAttribDivisor(4, 1);
        GL20.glEnableVertexAttribArray(5);
        GL20.glVertexAttribPointer(5, 4, 5126, false, 144, 64L);
        GL33.glVertexAttribDivisor(5, 1);
        GL20.glEnableVertexAttribArray(6);
        GL30.glVertexAttribIPointer(6, 4, 5124, 144, 80L);
        GL33.glVertexAttribDivisor(6, 1);
        GL20.glEnableVertexAttribArray(7);
        GL20.glVertexAttribPointer(7, 4, 5126, false, 144, 96L);
        GL33.glVertexAttribDivisor(7, 1);
        GL20.glEnableVertexAttribArray(8);
        GL20.glVertexAttribPointer(8, 4, 5126, false, 144, 112L);
        GL33.glVertexAttribDivisor(8, 1);
        GL20.glEnableVertexAttribArray(9);
        GL30.glVertexAttribIPointer(9, 1, 5124, 144, 128L);
        GL33.glVertexAttribDivisor(9, 1);
        GL20.glEnableVertexAttribArray(10);
        GL30.glVertexAttribIPointer(10, 1, 5124, 144, 132L);
        GL33.glVertexAttribDivisor(10, 1);
        GL15.glBindBuffer(34962, 0);
      }
      GL15.glBindBuffer(34962, 0);
      GL30.glBindVertexArray(0);
      this.buffer = this.enabled ? GL15.glGenBuffers() : 0;
      this.bufferCount = buffer3;
      this.byteBuffer = ByteBuffer.allocateDirect(589824).order(ByteOrder.nativeOrder());
      if (this.primaryEnabled) {
        this.installDebugCallback(capabilities);
      }
    } else {
      throw new IllegalStateException(
          "OpenGL instanced rendering is required when shader storage buffers are unavailable");
    }
  }

  private void bindVertexArray() {
    if (this.arrayCount == 0) {
      this.arrayCount = GL30.glGenVertexArrays();
      this.primaryBuffer = GL15.glGenBuffers();
      GL30.glBindVertexArray(this.arrayCount);
      GL15.glBindBuffer(34962, this.primaryBuffer);
      float[] data =
          new float[] {
            -1.0F, -1.0F, 0.0F, 0.0F, 1.0F, -1.0F, 1.0F, 0.0F, 1.0F, 1.0F, 1.0F, 1.0F, -1.0F, -1.0F,
            0.0F, 0.0F, 1.0F, 1.0F, 1.0F, 1.0F, -1.0F, 1.0F, 0.0F, 1.0F
          };
      GL15.glBufferData(34962, data, 35044);
      GL20.glEnableVertexAttribArray(0);
      GL20.glVertexAttribPointer(0, 2, 5126, false, 16, 0L);
      GL20.glEnableVertexAttribArray(1);
      GL20.glVertexAttribPointer(1, 2, 5126, false, 16, 8L);
      GL15.glBindBuffer(34962, 0);
      GL30.glBindVertexArray(0);
    }
  }

  private ShaderProgram getUniformLocation() {
    if (this.shaderProgram != null) {
      return this.shaderProgram;
    }
    String append =
        ShaderResources.getAppend("assets/waterclient/shaders/blur/blur_fullscreen.vert");
    String string =
        "#version 330 core\n"
            + "layout(location = 0) out vec4 fragColor;\n"
            + "in vec2 vUv;\n"
            + "uniform sampler2D uSource;\n"
            + "void main() {\n"
            + "    fragColor = texture(uSource, vUv);\n"
            + "}";
    this.shaderProgram = new ShaderProgram(append, string);
    this.locationCount = this.shaderProgram.glGetUniformLocation("uSource");
    return this.shaderProgram;
  }

  public void clear(int w2, int h2) {
    this.snapshot = GlStateTracker.getInteger();
    this.w = w2;
    this.h = h2;
    GL11.glViewport(0, 0, w2, h2);
    this.primcount = 0;
    this.byteBuffer.clear();
    this.integersByInteger.clear();
    this.integers.clear();
    this.assetsWaterclientShadersShapeShaderProgram.applyShaderProgram();
    if (this.location == -1) {
      this.location =
          this.assetsWaterclientShadersShapeShaderProgram.glGetUniformLocation("uViewport");
    }
    GL30.glBindVertexArray(this.array);
    GL20.glUniform2f(this.location, w2, h2);
    this.blurRegionTexture = 0;
    this.blurRegionWidth = 0;
    this.blurRegionHeight = 0;
    this.blurRegionX = 0;
    this.blurRegionY = 0;
    GL11.glDisable(2929);
    GL11.glDisable(2884);
    GL11.glDisable(3089);
    GL11.glEnable(3042);
    GL14.glBlendFuncSeparate(1, 771, 1, 771);
    GL11.glColorMask(true, true, true, true);
    if (!this.tertiaryEnabled) {
      for (int index = 0; index < 16; index++) {
        int location2 =
            this.assetsWaterclientShadersShapeShaderProgram.glGetUniformLocation(
                "uTextures[" + index + "]");
        if (location2 != -1) {
          GL20.glUniform1i(location2, index);
        }
      }
      this.tertiaryEnabled = true;
    }
  }

  public void clearAndBindBuffer() {
    try {
      this.bindBuffer();
    } finally {
      try {
        GlStateTracker.bindBuffer(this.snapshot);
      } finally {
        this.snapshot = null;
        this.primcount = 0;
        this.byteBuffer.clear();
      }
    }
  }

  public void bindBuffer() {
    if (this.primcount > 0) {
      this.byteBuffer.limit(this.primcount * 144);
      this.byteBuffer.position(0);
      if (this.enabled) {
        GL15.glBindBuffer(37074, this.buffer);
        GL15.glBufferData(37074, this.byteBuffer, 35040);
        GL43.glBindBufferBase(37074, 0, this.buffer);
      } else {
        GL15.glBindBuffer(34962, this.bufferCount);
        GL15.glBufferData(34962, this.byteBuffer, 35040);
        GL15.glBindBuffer(34962, 0);
      }
      int texture2 = GL11.glGetInteger(34016);
      int size = this.integers.size();
      int[] intValues = new int[size];
      for (int index = 0; index < size; index++) {
        GL13.glActiveTexture(33984 + index);
        intValues[index] = GL11.glGetInteger(32873);
        int texture3 = this.integers.get(index);
        GL11.glBindTexture(3553, texture3);
      }
      int intValue = Math.max(0, this.primcount) * 2;
      if (intValue > 0) {
        RenderProfiler.getINSTANCE().updateCount(intValue);
      }
      if (this.enabled) {
        GL11.glDrawArrays(4, 0, this.primcount * 6);
      } else {
        GL31.glDrawArraysInstanced(4, 0, 6, this.primcount);
      }
      for (int index2 = 0; index2 < size; index2++) {
        GL13.glActiveTexture(33984 + index2);
        GL11.glBindTexture(3553, intValues[index2]);
      }
      GL13.glActiveTexture(texture2);
      this.primcount = 0;
      this.byteBuffer.clear();
      this.integersByInteger.clear();
      this.integers.clear();
    }
  }

  public void updateSecondaryEnabled(boolean secondaryEnabled2) {
    this.secondaryEnabled = secondaryEnabled2;
    if (!secondaryEnabled2) {
      this.amount = 0.0F;
      this.primaryAmount = 0.0F;
      this.secondaryAmount = 0.0F;
      this.tertiaryAmount = 0.0F;
    }
  }

  public void updateCount(
      int count2,
      int primaryCount2,
      int secondaryCount2,
      int tertiaryCount2,
      float amount2,
      float primaryAmount2,
      float secondaryAmount2,
      float tertiaryAmount2) {
    this.count = count2;
    this.primaryCount = primaryCount2;
    this.secondaryCount = secondaryCount2;
    this.tertiaryCount = tertiaryCount2;
    this.amount = amount2;
    this.primaryAmount = primaryAmount2;
    this.secondaryAmount = secondaryAmount2;
    this.tertiaryAmount = tertiaryAmount2;
  }

  public void acceptAmountArray(float[] floatValues) {}

  public void isFinite(float quaternaryAmount2, float quinaryAmount2) {
    if (!Float.isFinite(quaternaryAmount2) || !Float.isFinite(quinaryAmount2)) {
      throw new IllegalArgumentException("Blur capture scale must be finite");
    }
    if (!(quaternaryAmount2 <= 0.0F) && !(quinaryAmount2 <= 0.0F)) {
      this.quaternaryAmount = quaternaryAmount2;
      this.quinaryAmount = quinaryAmount2;
    } else {
      throw new IllegalArgumentException("Blur capture scale must be positive");
    }
  }

  private void computeCount(
      int intValue,
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      int intValue2,
      int intValue3,
      int intValue4,
      int intValue5,
      float floatValue5,
      float floatValue6,
      float floatValue7,
      float floatValue8,
      float floatValue9,
      float[] floatValues,
      float floatValue10,
      float floatValue11,
      float floatValue12,
      float floatValue13,
      int intValue6,
      int intValue7) {
    if (this.primcount >= 4096) {
      throw new IllegalStateException(
          "Instance capacity exceeded without prior ensureInstanceCapacity call");
    }
    int intValue8 = this.primcount * 144;
    this.byteBuffer.position(intValue8);
    ByteBuffer byteBuffer2 = this.byteBuffer;
    applyGlRenderBackend(
        byteBuffer2, floatValues, floatValue, floatValue2, floatValue3, floatValue4);
    int intValue9 = this.secondaryEnabled ? this.count : 0;
    int intValue10 = this.secondaryEnabled ? this.primaryCount : 0;
    int intValue11 = this.secondaryEnabled ? this.secondaryCount : this.w;
    int intValue12 = this.secondaryEnabled ? this.tertiaryCount : this.h;
    float floatValue14 = this.secondaryEnabled ? this.amount : 0.0F;
    float floatValue15 = this.secondaryEnabled ? this.primaryAmount : 0.0F;
    float floatValue16 = this.secondaryEnabled ? this.secondaryAmount : 0.0F;
    float floatValue17 = this.secondaryEnabled ? this.tertiaryAmount : 0.0F;
    this.byteBuffer.putInt(intValue9);
    this.byteBuffer.putInt(intValue10);
    this.byteBuffer.putInt(intValue11);
    this.byteBuffer.putInt(intValue12);
    this.byteBuffer.putFloat(floatValue14);
    this.byteBuffer.putFloat(floatValue15);
    this.byteBuffer.putFloat(floatValue16);
    this.byteBuffer.putFloat(floatValue17);
    this.byteBuffer.putFloat(floatValue);
    this.byteBuffer.putFloat(floatValue2);
    this.byteBuffer.putFloat(floatValue3);
    this.byteBuffer.putFloat(floatValue4);
    this.byteBuffer.putInt(computeCount(intValue2));
    this.byteBuffer.putInt(computeCount(intValue3));
    this.byteBuffer.putInt(computeCount(intValue4));
    this.byteBuffer.putInt(computeCount(intValue5));
    float floatValue18 = isFinite(floatValue5);
    float floatValue19 = isFinite(floatValue6);
    float floatValue20 = isFinite(floatValue7);
    float floatValue21 = isFinite(floatValue8);
    this.byteBuffer.putFloat(floatValue18);
    this.byteBuffer.putFloat(floatValue19);
    this.byteBuffer.putFloat(floatValue20);
    this.byteBuffer.putFloat(floatValue21);
    this.byteBuffer.putFloat(floatValue10);
    this.byteBuffer.putFloat(floatValue11);
    this.byteBuffer.putFloat(floatValue12);
    this.byteBuffer.putFloat(floatValue13);
    int intValue13 = intValue;
    if (intValue == 1) {
      int intValue14 = Math.max(0, Math.min(255, Math.round(floatValue9)));
      intValue13 = intValue | intValue14 << 2;
    }
    if (intValue == 2) {
      float floatValue22 = 0.0F;
      if (false) {
        floatValue22 = 360.0F;
      }
      int intValue15 = Math.max(0, Math.min(255, Math.round(floatValue22 / 360.0F * 255.0F)));
      float floatValue23 = Math.max(0.0F, Math.min(1.0F, 1.0F));
      int intValue16 = Math.max(0, Math.min(255, Math.round(floatValue23 * 255.0F)));
      intValue13 |= intValue15 << 10;
      intValue13 |= intValue16 << 18;
    }
    if (intValue == 3 && floatValue9 > 0.0F) {
      intValue13 |= 4;
    }
    intValue13 |= intValue7;
    this.byteBuffer.putInt(intValue13);
    this.byteBuffer.putInt(intValue6);
    this.byteBuffer.putInt(0);
    this.byteBuffer.putInt(0);
    this.primcount++;
  }

  private static void applyGlRenderBackend(
      ByteBuffer byteBuffer2,
      float[] floatValues,
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4) {
    float[] floatValues2 =
        floatValues != null && floatValues.length >= 6 ? floatValues : AMOUNT_ARRAY;
    applyGlRenderBackend(byteBuffer2, floatValues2, floatValue, floatValue2);
    applyGlRenderBackend(byteBuffer2, floatValues2, (floatValue + floatValue3), floatValue2);
    applyGlRenderBackend(
        byteBuffer2, floatValues2, (floatValue + floatValue3), (floatValue2 + floatValue4));
    applyGlRenderBackend(byteBuffer2, floatValues2, floatValue, (floatValue2 + floatValue4));
  }

  private static void applyGlRenderBackend(
      ByteBuffer byteBuffer2, float[] floatValues, float floatValue, float floatValue2) {
    float floatValue3 = floatValues[0] * floatValue + floatValues[1] * floatValue2 + floatValues[2];
    float floatValue4 = floatValues[3] * floatValue + floatValues[4] * floatValue2 + floatValues[5];
    byteBuffer2.putFloat(floatValue3);
    byteBuffer2.putFloat(floatValue4);
  }

  private static float isFinite(float floatValue) {
    if (!Float.isFinite(floatValue)) {
      return 0.0F;
    } else {
      return floatValue <= 0.0F ? 0.0F : floatValue;
    }
  }

  private void computeCount(
      int intValue,
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      int intValue2,
      float floatValue5,
      float[] floatValues,
      float floatValue6,
      float floatValue7,
      float floatValue8,
      float floatValue9,
      int intValue3) {
    this.computeCount(
        intValue,
        floatValue,
        floatValue2,
        floatValue3,
        floatValue4,
        intValue2,
        intValue2,
        intValue2,
        intValue2,
        floatValue5,
        floatValue5,
        floatValue5,
        floatValue5,
        0.0F,
        floatValues,
        floatValue6,
        floatValue7,
        floatValue8,
        floatValue9,
        intValue3,
        0);
  }

  public void applyGlRenderBackend(
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      float floatValue5,
      float floatValue6,
      float floatValue7,
      float floatValue8,
      int intValue,
      float[] floatValues) {
    this.clear();
    this.computeCount(
        0,
        floatValue,
        floatValue2,
        floatValue3,
        floatValue4,
        intValue,
        intValue,
        intValue,
        intValue,
        floatValue5,
        floatValue6,
        floatValue7,
        floatValue8,
        0.0F,
        floatValues,
        0.0F,
        0.0F,
        1.0F,
        1.0F,
        -1,
        0);
  }

  public void applyGlRenderBackend(
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      float floatValue5,
      float floatValue6,
      float floatValue7,
      float floatValue8,
      int intValue,
      float floatValue9,
      float[] floatValues) {
    this.clear();
    this.computeCount(
        1,
        floatValue,
        floatValue2,
        floatValue3,
        floatValue4,
        intValue,
        intValue,
        intValue,
        intValue,
        floatValue5,
        floatValue6,
        floatValue7,
        floatValue8,
        floatValue9,
        floatValues,
        0.0F,
        0.0F,
        1.0F,
        1.0F,
        -1,
        0);
  }

  public void applyGlRenderBackend(
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      float floatValue5,
      float floatValue6,
      float floatValue7,
      float floatValue8,
      int intValue,
      int intValue2,
      int intValue3,
      int intValue4,
      float[] floatValues) {
    this.clear();
    this.computeCount(
        0,
        floatValue,
        floatValue2,
        floatValue3,
        floatValue4,
        intValue,
        intValue2,
        intValue3,
        intValue4,
        floatValue5,
        floatValue6,
        floatValue7,
        floatValue8,
        0.0F,
        floatValues,
        0.0F,
        0.0F,
        1.0F,
        1.0F,
        -1,
        0);
  }

  public void applyGlRenderBackend(
      float floatValue, float floatValue2, float floatValue3, int intValue, float[] floatValues) {
    this.clear();
    this.computeCount(
        2,
        (floatValue - floatValue3),
        (floatValue2 - floatValue3),
        (floatValue3 * 2.0F),
        (floatValue3 * 2.0F),
        intValue,
        0.0F,
        floatValues,
        0.0F,
        0.0F,
        1.0F,
        1.0F,
        -1);
  }

  public void applyGlRenderBackend(
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      float floatValue5,
      float floatValue6,
      float floatValue7,
      float floatValue8,
      float rainGradient,
      float floatValue9,
      int intValue,
      float[] floatValues) {
    if (!(floatValue3 <= 0.0F) && !(floatValue4 <= 0.0F)) {
      float floatValue10 =
          (floatValue9 > 0.0F ? floatValue9 : 0.0F)
              + (rainGradient > 0.0F ? rainGradient : 0.0F) * 3.0F;
      if (!((floatValue3 + floatValue10 * 2.0F) <= 0.0F)
          && !((floatValue4 + floatValue10 * 2.0F) <= 0.0F)) {
        this.clear();
        float floatValue11 = Math.max((rainGradient > 0.0F ? rainGradient : 0.0F), 0.001F);
        this.computeCount(
            0,
            (floatValue - floatValue10),
            (floatValue2 - floatValue10),
            (floatValue3 + floatValue10 * 2.0F),
            (floatValue4 + floatValue10 * 2.0F),
            intValue,
            intValue,
            intValue,
            intValue,
            floatValue5,
            floatValue6,
            floatValue7,
            floatValue8,
            0.0F,
            floatValues,
            floatValue3,
            floatValue4,
            floatValue11,
            (floatValue9 > 0.0F ? floatValue9 : 0.0F),
            0,
            67108864);
      }
    }
  }

  public void applyGlRenderBackend(
      int intValue,
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      float floatValue5,
      float floatValue6,
      float floatValue7,
      float floatValue8,
      int intValue2,
      float[] floatValues) {
    this.clear();
    int clear2 = this.getClear(intValue);
    this.computeCount(
        3,
        floatValue,
        floatValue2,
        floatValue3,
        floatValue4,
        intValue2,
        0.0F,
        floatValues,
        floatValue5,
        floatValue6,
        floatValue7,
        floatValue8,
        clear2);
  }

  public void applyGlRenderBackend(
      int intValue,
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      float floatValue5,
      float floatValue6,
      float floatValue7,
      float floatValue8,
      float floatValue9,
      int intValue2,
      float[] floatValues) {
    this.clear();
    int clear2 = this.getClear(intValue);
    this.computeCount(
        3,
        floatValue,
        floatValue2,
        floatValue3,
        floatValue4,
        intValue2,
        floatValue9,
        floatValues,
        floatValue5,
        floatValue6,
        floatValue7,
        floatValue8,
        clear2);
  }

  public void applyGlRenderBackendWithCountAmountAmount(
      int intValue,
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      float floatValue5,
      float floatValue6,
      float floatValue7,
      float floatValue8,
      int intValue2,
      float[] floatValues) {
    this.applyGlRenderBackend(
        intValue,
        floatValue,
        floatValue2,
        floatValue3,
        floatValue4,
        floatValue5,
        floatValue6,
        floatValue7,
        floatValue8,
        intValue2,
        floatValues,
        false);
  }

  public void applyGlRenderBackend(
      int intValue,
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      float floatValue5,
      float floatValue6,
      float floatValue7,
      float floatValue8,
      int intValue2,
      float[] floatValues,
      boolean flag) {
    this.clear();
    int clear2 = this.getClear(intValue);
    this.computeCount(
        3,
        floatValue,
        floatValue2,
        floatValue3,
        floatValue4,
        intValue2,
        intValue2,
        intValue2,
        intValue2,
        0.0F,
        0.0F,
        0.0F,
        0.0F,
        1.0F,
        floatValues,
        floatValue5,
        floatValue6,
        floatValue7,
        floatValue8,
        clear2,
        (flag ? 64 : 0));
  }

  public void applyGlRenderBackendWithCountAmountAmount(
      int intValue,
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      float floatValue5,
      float floatValue6,
      float floatValue7,
      float floatValue8,
      float floatValue9,
      int intValue2,
      float[] floatValues) {
    this.applyGlRenderBackendAndClear(
        intValue,
        floatValue,
        floatValue2,
        floatValue3,
        floatValue4,
        floatValue5,
        floatValue6,
        floatValue7,
        floatValue8,
        floatValue9,
        intValue2,
        floatValues);
  }

  public void applyGlRenderBackendAndClear(
      int intValue,
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      float floatValue5,
      float floatValue6,
      float floatValue7,
      float floatValue8,
      float floatValue9,
      int intValue2,
      float[] floatValues) {
    this.clear();
    int clear2 = this.getClear(intValue);
    this.computeCount(
        3,
        floatValue,
        floatValue2,
        floatValue3,
        floatValue4,
        intValue2,
        intValue2,
        intValue2,
        intValue2,
        floatValue9,
        floatValue9,
        floatValue9,
        floatValue9,
        1.0F,
        floatValues,
        floatValue5,
        floatValue6,
        floatValue7,
        floatValue8,
        clear2,
        0);
  }

  public void applyGlRenderBackendForGlRenderBackend(
      int intValue,
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      float floatValue5,
      float floatValue6,
      float floatValue7,
      float floatValue8,
      float floatValue9,
      int intValue2,
      float[] floatValues) {
    this.clear();
    this.applyGlRenderBackend(
        intValue,
        floatValue,
        floatValue2,
        floatValue3,
        floatValue4,
        floatValue5,
        floatValue6,
        floatValue7,
        floatValue8,
        floatValue9,
        intValue2,
        floatValues,
        false);
  }

  public void applyGlRenderBackend(
      int intValue,
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      float floatValue5,
      float floatValue6,
      float floatValue7,
      float floatValue8,
      float floatValue9,
      int intValue2,
      float[] floatValues,
      boolean flag) {
    this.clear();
    int clear2 = this.getClear(intValue);
    byte byteValue = 8;
    if (flag) {
      byteValue = 40;
    }
    this.computeCount(
        3,
        floatValue,
        floatValue2,
        floatValue3,
        floatValue4,
        intValue2,
        intValue2,
        intValue2,
        intValue2,
        floatValue9,
        floatValue9,
        floatValue9,
        floatValue9,
        1.0F,
        floatValues,
        floatValue5,
        floatValue6,
        floatValue7,
        floatValue8,
        clear2,
        byteValue);
  }

  public void applyGlRenderBackendAndClear(
      int intValue,
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      float floatValue5,
      float floatValue6,
      float floatValue7,
      float floatValue8,
      int intValue2,
      float[] floatValues) {
    this.clear();
    int clear2 = this.getClear(intValue);
    this.computeCount(
        3,
        floatValue,
        floatValue2,
        floatValue3,
        floatValue4,
        intValue2,
        intValue2,
        intValue2,
        intValue2,
        0.0F,
        0.0F,
        0.0F,
        0.0F,
        1.0F,
        floatValues,
        floatValue5,
        floatValue6,
        floatValue7,
        floatValue8,
        clear2,
        8);
  }

  public void applyGlRenderBackendAndComputeCount(
      int intValue,
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      float floatValue5,
      float floatValue6,
      float floatValue7,
      float floatValue8,
      float floatValue9,
      int intValue2,
      float[] floatValues) {
    if (intValue > 0) {
      this.clear();
      int clear2 = this.getClear(intValue);
      float floatValue10 = floatValue > 0.0F ? floatValue : 0.001F;
      this.computeCount(
          3,
          floatValue2,
          floatValue3,
          floatValue4,
          floatValue5,
          intValue2,
          intValue2,
          intValue2,
          intValue2,
          floatValue10,
          floatValue10,
          floatValue10,
          floatValue10,
          0.0F,
          floatValues,
          floatValue6,
          floatValue7,
          floatValue8,
          floatValue9,
          clear2,
          16);
    }
  }

  private int getClear(int intValue) {
    Integer intValue2 = this.integersByInteger.get(intValue);
    if (intValue2 != null) {
      return intValue2;
    }
    if (this.integers.size() >= 16) {
      this.bindBuffer();
      this.integersByInteger.clear();
      this.integers.clear();
    }
    int size = this.integers.size();
    this.integers.add(intValue);
    this.integersByInteger.put(intValue, size);
    return size;
  }

  public void acceptByteBuffer(ByteBuffer byteBuffer2, int intValue) {}

  public int glGenTextures(int width2, int height2, ByteBuffer pixels) {
    if (width2 <= 0 || height2 <= 0) {
      throw new IllegalArgumentException(
          "Invalid MSDF texture dimensions: " + width2 + "x" + height2);
    }
    if (pixels == null) {
      throw new IllegalArgumentException("data");
    }
    long longValue = (long) width2 * height2 * 4L;
    if (longValue > pixels.remaining()) {
      int intValue = pixels.remaining();
      throw new IllegalArgumentException(
          "Texture buffer is too small: needs " + longValue + " bytes, has " + intValue);
    }
    int texture2 = GL11.glGetInteger(34016);
    GL13.glActiveTexture(33984);
    int texture3 = GL11.glGetInteger(32873);
    int param = GL11.glGetInteger(3317);
    int param2 = GL11.glGetInteger(3314);
    int texture4 = GL11.glGenTextures();
    try {
      GL11.glBindTexture(3553, texture4);
      GL11.glTexParameteri(3553, 10241, 9729);
      GL11.glTexParameteri(3553, 10240, 9729);
      GL12.glTexParameteri(3553, 33084, 0);
      GL12.glTexParameteri(3553, 33085, 0);
      GL11.glTexParameteri(3553, 10242, 33071);
      GL11.glTexParameteri(3553, 10243, 33071);
      GL11.glPixelStorei(3317, 1);
      GL12.glPixelStorei(3314, 0);
      GL11.glTexImage2D(3553, 0, 32856, width2, height2, 0, 6408, 5121, pixels);
      return texture4;
    } catch (Throwable failure) {
      GL11.glDeleteTextures(texture4);
      throw failure;
    } finally {
      GL11.glPixelStorei(3317, param);
      GL12.glPixelStorei(3314, param2);
      GL11.glBindTexture(3553, texture3);
      GL13.glActiveTexture(texture2);
    }
  }

  public int glGenTextures(int width2, int height2) {
    int texture2 = GL11.glGenTextures();
    GL11.glBindTexture(3553, texture2);
    GL11.glTexParameteri(3553, 10241, 9729);
    GL11.glTexParameteri(3553, 10240, 9729);
    GL12.glTexParameteri(3553, 33084, 0);
    GL12.glTexParameteri(3553, 33085, 0);
    GL11.glTexParameteri(3553, 10242, 33071);
    GL11.glTexParameteri(3553, 10243, 33071);
    GL11.glTexParameteri(3553, 36418, 6403);
    GL11.glTexParameteri(3553, 36419, 6403);
    GL11.glTexParameteri(3553, 36420, 6403);
    GL11.glTexParameteri(3553, 36421, 6403);
    GL11.glPixelStorei(3317, 1);
    GL12.glPixelStorei(3314, 0);
    GL11.glTexImage2D(3553, 0, 33321, width2, height2, 0, 6403, 5121, (ByteBuffer) null);
    GL11.glBindTexture(3553, 0);
    return texture2;
  }

  public void getInteger(
      int texture2, int xoffset, int yoffset, int width2, int height2, ByteBuffer pixels) {
    int param = GL11.glGetInteger(3317);
    int param2 = GL11.glGetInteger(3314);
    pixels.order(ByteOrder.nativeOrder());
    GL11.glBindTexture(3553, texture2);
    GL11.glPixelStorei(3317, 1);
    GL12.glPixelStorei(3314, 0);
    GL11.glTexSubImage2D(3553, 0, xoffset, yoffset, width2, height2, 6403, 5121, pixels);
    GL12.glPixelStorei(3314, param2);
    GL11.glPixelStorei(3317, param);
    GL11.glBindTexture(3553, 0);
  }

  public void getInteger(
      int texture2,
      int xoffset,
      int yoffset,
      int width2,
      int height2,
      ByteBuffer pixels,
      int param) {
    int param2 = GL11.glGetInteger(3317);
    int param3 = GL11.glGetInteger(3314);
    pixels.order(ByteOrder.nativeOrder());
    GL11.glBindTexture(3553, texture2);
    GL11.glPixelStorei(3317, 1);
    GL12.glPixelStorei(3314, param);
    GL11.glTexSubImage2D(3553, 0, xoffset, yoffset, width2, height2, 6403, 5121, pixels);
    GL12.glPixelStorei(3314, param3);
    GL11.glPixelStorei(3317, param2);
    GL11.glBindTexture(3553, 0);
  }

  private void bindTexture(int width2, int height2, boolean flag) {
    if (width2 > 0 && height2 > 0) {
      int texture2 = flag ? this.texture : this.primaryTexture;
      int framebuffer2 = flag ? this.framebuffer : this.primaryFramebuffer;
      int intValue = flag ? this.widthCount : this.primaryWidth;
      int intValue2 = flag ? this.heightCount : this.primaryHeight;
      if (texture2 == 0 || width2 != intValue || height2 != intValue2) {
        if (texture2 != 0) {
          GL11.glDeleteTextures(texture2);
        }
        if (framebuffer2 != 0) {
          GL30.glDeleteFramebuffers(framebuffer2);
        }
        texture2 = GL11.glGenTextures();
        GL11.glBindTexture(3553, texture2);
        GL11.glTexParameteri(3553, 10241, 9729);
        GL11.glTexParameteri(3553, 10240, 9729);
        GL11.glTexParameteri(3553, 10242, 33071);
        GL11.glTexParameteri(3553, 10243, 33071);
        GL11.glTexImage2D(3553, 0, 32856, width2, height2, 0, 6408, 5121, (ByteBuffer) null);
        GL11.glBindTexture(3553, 0);
        framebuffer2 = GL30.glGenFramebuffers();
        GL30.glBindFramebuffer(36160, framebuffer2);
        GL30.glFramebufferTexture2D(36160, 36064, 3553, texture2, 0);
        GL11.glDrawBuffer(36064);
        int intValue3 = GL30.glCheckFramebufferStatus(36160);
        GL30.glBindFramebuffer(36160, 0);
        if (intValue3 != 36053) {
          GL30.glDeleteFramebuffers(framebuffer2);
          GL11.glDeleteTextures(texture2);
          throw new IllegalStateException("Capture FBO incomplete: status=" + intValue3);
        }
        if (flag) {
          this.texture = texture2;
          this.framebuffer = framebuffer2;
          this.widthCount = width2;
          this.heightCount = height2;
        } else {
          this.primaryTexture = texture2;
          this.primaryFramebuffer = framebuffer2;
          this.primaryWidth = width2;
          this.primaryHeight = height2;
        }
      }
    }
  }

  public int isEnabled(int intValue, int intValue2, int dst1, int dst12) {
    return this.isEnabled(intValue, intValue2, dst1, dst12, true);
  }

  public int isEnabled(int intValue, int intValue2, int dst1, int dst12, boolean flag) {
    this.bindTexture(dst1, dst12, flag);
    int framebuffer2 = flag ? this.framebuffer : this.primaryFramebuffer;
    int intValue3 = flag ? this.texture : this.primaryTexture;
    int srcX0 = Math.max(0, Math.min(intValue, this.w));
    int srcY0 = Math.max(0, this.h - intValue2 - dst12);
    int intValue4 = Math.min(dst1, this.w - srcX0);
    int intValue5 = Math.min(dst12, this.h - Math.max(0, this.h - intValue2 - dst12));
    GlStateTracker.Snapshot integer = GlStateTracker.getInteger();
    try {
      boolean flag2 = GL11.glIsEnabled(3089);
      boolean flag3 = GL11.glIsEnabled(36281);
      if (flag2) {
        GL11.glDisable(3089);
      }
      if (flag3) {
        GL11.glDisable(36281);
      }
      GL30.glBindFramebuffer(36008, 0);
      GL11.glReadBuffer(1029);
      GL30.glBindFramebuffer(36009, framebuffer2);
      GL11.glDrawBuffer(36064);
      GL11.glClearColor(0.0F, 0.0F, 0.0F, 0.0F);
      GL11.glClear(16384);
      GL30.glBlitFramebuffer(
          srcX0, srcY0, srcX0 + intValue4, srcY0 + intValue5, 0, 0, dst1, dst12, 16384, 9729);
      if (flag2) {
        GL11.glEnable(3089);
      }
      if (flag3) {
        GL11.glEnable(36281);
      }
    } finally {
      GlStateTracker.bindBuffer(integer);
    }
    return intValue3;
  }

  public void getAmount(int intValue, int intValue2, float rainGradient) {
    if (intValue > 0 && intValue2 > 0) {
      float floatValue = 1.0F;
      float floatValue2 = 1.0F;
      float quaternaryAmount2 = this.quaternaryAmount;
      float quinaryAmount2 = this.quinaryAmount;
      this.blurRenderer.getAmountForBlurRenderer();
      if (rainGradient > 30.0F) {
        this.blurRenderer.getAmount();
        float floatValue3 = Math.max(rainGradient, 0.5F);
        float floatValue4 = 30.0F / floatValue3;
        floatValue4 = Math.max(floatValue4, 0.2F);
        floatValue = Math.min(1.0F, floatValue4);
        floatValue2 = Math.min(1.0F, floatValue4);
      }
      Math.max(floatValue, quaternaryAmount2);
      Math.max(floatValue2, quinaryAmount2);
      int device = this.getDevice();
      if (device != 0) {
        int disable2 =
            this.blurRenderer.getDisable(
                device, this.width, this.height, Math.max(0.0F, rainGradient));
        if (disable2 == 0) {
          this.senaryCount = 0;
          this.septenaryCount = 0;
          this.octonaryCount = 0;
          this.senaryAmount = 1.0F;
          this.septenaryAmount = 1.0F;
        } else {
          this.senaryCount = disable2;
          this.septenaryCount = this.width;
          this.octonaryCount = this.height;
          this.senaryAmount = (float) this.width / Math.max(1, intValue);
          this.septenaryAmount = (float) this.height / Math.max(1, intValue2);
        }
      } else {
        this.senaryCount = 0;
        this.septenaryCount = 0;
        this.octonaryCount = 0;
        this.senaryAmount = 1.0F;
        this.septenaryAmount = 1.0F;
      }
    } else {
      this.senaryCount = 0;
      this.septenaryCount = 0;
      this.octonaryCount = 0;
      this.senaryAmount = 1.0F;
      this.septenaryAmount = 1.0F;
    }
  }

  private int getDevice() {
    MinecraftClient instance = MinecraftClient.getInstance();
    if (instance == null) {
      return 0;
    }
    Framebuffer framebuffer2 = instance.getFramebuffer();
    if (framebuffer2 == null) {
      return 0;
    }
    GpuTexture colorAttachment = framebuffer2.getColorAttachment();
    if (colorAttachment == null) {
      return 0;
    }
    int width2 = colorAttachment.getWidth(0);
    int height2 = colorAttachment.getHeight(0);
    if (width2 > 0 && height2 > 0) {
      try {
        if (this.waterclientBlurCaptureGpuTexture == null
            || this.width != width2
            || this.height != height2) {
          if (this.waterclientBlurCaptureGpuTexture != null) {
            this.waterclientBlurCaptureGpuTexture.close();
            this.waterclientBlurCaptureGpuTexture = null;
          }
          this.waterclientBlurCaptureGpuTexture =
              RenderSystem.getDevice()
                  .createTexture(
                      "waterclient-blur-capture", 7, TextureFormat.RGBA8, width2, height2, 1, 1);
          this.width = width2;
          this.height = height2;
        }
        CommandEncoder commandEncoder = RenderSystem.getDevice().createCommandEncoder();
        commandEncoder.copyTextureToTexture(
            colorAttachment, this.waterclientBlurCaptureGpuTexture, 0, 0, 0, 0, 0, width2, height2);
        if (this.waterclientBlurCaptureGpuTexture instanceof GlTexture glTexture) {
          this.glId = glTexture.getGlId();
          return this.glId;
        }
      } catch (Exception failure) {
        System.err.println("[WaterClient-Blur] Capture failed: " + failure);
      }
      return 0;
    } else {
      return 0;
    }
  }

  public boolean isEnabled(
      int blurRegionX2, int blurRegionY2, int dst1, int dst12, float rainGradient) {
    if (dst1 > 0 && dst12 > 0) {
      int enabled2 = this.isEnabled(blurRegionX2, blurRegionY2, dst1, dst12, false);
      int disable2 = this.primaryBlurRenderer.getDisable(enabled2, dst1, dst12, rainGradient);
      this.blurRegionTexture = disable2;
      this.blurRegionWidth = dst1;
      this.blurRegionHeight = dst12;
      this.blurRegionX = blurRegionX2;
      this.blurRegionY = blurRegionY2;
      return disable2 != 0;
    } else {
      this.blurRegionTexture = 0;
      this.blurRegionWidth = 0;
      this.blurRegionHeight = 0;
      this.blurRegionX = 0;
      this.blurRegionY = 0;
      return false;
    }
  }

  public void applyGlRenderBackend(
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      float floatValue5,
      float floatValue6,
      float[] floatValues) {
    if (this.senaryCount != 0) {
      this.clear();
      int intValue = (int) (Math.max(0.0F, Math.min(1.0F, floatValue6)) * 255.0F) << 24 | 16777215;
      float floatValue7 = this.septenaryCount > 0 ? this.senaryAmount / this.septenaryCount : 0.0F;
      float floatValue8 =
          this.octonaryCount > 0 ? -this.septenaryAmount / this.octonaryCount : 0.0F;
      float floatValue9 = this.octonaryCount > 0 ? 1.0F : 0.0F;
      this.applyGlRenderBackend(
          this.senaryCount,
          floatValue,
          floatValue2,
          floatValue3,
          floatValue4,
          floatValue7,
          floatValue8,
          0.0F,
          floatValue9,
          floatValue5,
          intValue,
          floatValues,
          true);
    }
  }

  public void applyGlRenderBackend(
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      float floatValue5,
      float floatValue6,
      float floatValue7,
      float floatValue8,
      float floatValue9,
      float[] floatValues) {
    if (this.senaryCount != 0) {
      this.clear();
      int intValue = (int) (Math.max(0.0F, Math.min(1.0F, floatValue9)) * 255.0F) << 24 | 16777215;
      float floatValue10 = this.septenaryCount > 0 ? this.senaryAmount / this.septenaryCount : 0.0F;
      float floatValue11 =
          this.octonaryCount > 0 ? -this.septenaryAmount / this.octonaryCount : 0.0F;
      float floatValue12 = this.octonaryCount > 0 ? 1.0F : 0.0F;
      int senaryCount2 = this.senaryCount;
      int clear2 = this.getClear(senaryCount2);
      this.computeCount(
          3,
          floatValue,
          floatValue2,
          floatValue3,
          floatValue4,
          intValue,
          intValue,
          intValue,
          intValue,
          floatValue5,
          floatValue6,
          floatValue7,
          floatValue8,
          1.0F,
          floatValues,
          floatValue10,
          floatValue11,
          0.0F,
          floatValue12,
          clear2,
          40);
    }
  }

  public void applyGlRenderBackend(
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      float floatValue5,
      float floatValue6,
      float[] floatValues,
      int intValue,
      int intValue2,
      int intValue3,
      int intValue4) {
    if (this.blurRegionTexture != 0
        && intValue3 > 0
        && intValue4 > 0
        && this.blurRegionWidth == intValue3
        && this.blurRegionHeight == intValue4
        && this.blurRegionX == intValue
        && this.blurRegionY == intValue2) {
      this.clear();
      int intValue5 = (int) (Math.max(0.0F, Math.min(1.0F, floatValue6)) * 255.0F) << 24 | 16777215;
      this.applyGlRenderBackend(
          this.blurRegionTexture,
          floatValue,
          floatValue2,
          floatValue3,
          floatValue4,
          0.0F,
          1.0F,
          1.0F,
          0.0F,
          floatValue5,
          intValue5,
          floatValues,
          false);
    }
  }

  public GlRenderBackend.FramebufferView getDisable() {
    MinecraftClient instance = MinecraftClient.getInstance();
    if (instance == null) {
      return new GlRenderBackend.FramebufferView(0, 0, 0, 0);
    } else {
      Framebuffer framebuffer2 = instance.getFramebuffer();
      if (framebuffer2 == null) {
        return new GlRenderBackend.FramebufferView(0, 0, 0, 0);
      } else if (!(framebuffer2.getColorAttachment() instanceof GlTexture glTexture)) {
        return new GlRenderBackend.FramebufferView(0, 0, 0, 0);
      } else {
        int glId2 = glTexture.getGlId();
        int texture2 = 0;
        if (framebuffer2.getDepthAttachment() instanceof GlTexture glTexture2) {
          texture2 = glTexture2.getGlId();
        }
        int width2 = Math.max(1, framebuffer2.textureWidth);
        int height2 = Math.max(1, framebuffer2.textureHeight);
        GlStateTracker.Snapshot integer = GlStateTracker.getInteger();
        try {
          this.depthRenderTarget.bindTexture(width2, height2);
          GL11.glDisable(3089);
          GL11.glDisable(2884);
          GL11.glDisable(3042);
          GL11.glDisable(2929);
          GL11.glDisable(36281);
          if (this.secondaryFramebuffer == 0) {
            this.secondaryFramebuffer = GL30.glGenFramebuffers();
          }
          GL30.glBindFramebuffer(36008, this.secondaryFramebuffer);
          GL30.glFramebufferTexture2D(36008, 36064, 3553, glId2, 0);
          if (texture2 > 0) {
            GL30.glFramebufferTexture2D(36008, 36096, 3553, texture2, 0);
          } else {
            GL30.glFramebufferTexture2D(36008, 36096, 3553, 0, 0);
          }
          int intValue = GL30.glCheckFramebufferStatus(36008);
          if (intValue != 36053) {
            throw new IllegalStateException("Source framebuffer incomplete: status=" + intValue);
          }
          GL30.glBindFramebuffer(36009, this.depthRenderTarget.framebuffer);
          GL11.glReadBuffer(36064);
          GL11.glDrawBuffer(36064);
          short mask = 16384;
          if (texture2 > 0) {
            mask = 16640;
          }
          GL30.glBlitFramebuffer(0, 0, width2, height2, 0, 0, width2, height2, mask, 9728);
        } finally {
          GlStateTracker.bindBuffer(integer);
        }
        return new GlRenderBackend.FramebufferView(
            this.depthRenderTarget.texture, this.depthRenderTarget.textureCount, width2, height2);
      }
    }
  }

  public void disable(int texture2, int w2, int h2) {
    if (texture2 > 0 && w2 > 0 && h2 > 0) {
      GlStateTracker.Snapshot integer = GlStateTracker.getInteger();
      try {
        this.bindVertexArray();
        ShaderProgram uniformLocation = this.getUniformLocation();
        GL30.glBindFramebuffer(36160, 0);
        GL11.glViewport(0, 0, w2, h2);
        GL11.glDisable(3089);
        GL11.glDisable(2884);
        GL11.glDisable(2929);
        GL11.glDisable(3042);
        GL11.glDisable(36281);
        uniformLocation.applyShaderProgram();
        if (this.locationCount >= 0) {
          GL20.glUniform1i(this.locationCount, 0);
        }
        GL13.glActiveTexture(33984);
        GL11.glBindTexture(3553, texture2);
        GL30.glBindVertexArray(this.arrayCount);
        RenderProfiler.getINSTANCE().updateCount(2);
        GL11.glDrawArrays(4, 0, 6);
        GL30.glBindVertexArray(0);
      } finally {
        GL13.glActiveTexture(33984);
        GL11.glBindTexture(3553, 0);
        GL20.glUseProgram(0);
        GlStateTracker.bindBuffer(integer);
      }
    }
  }

  public void applyShaderProgram() {
    if (!this.quaternaryEnabled) {
      this.quaternaryEnabled = true;
      this.blurRenderer.applyShaderProgram();
      this.primaryBlurRenderer.applyShaderProgram();
      this.depthRenderTarget.resetFramebuffer();
      if (this.secondaryFramebuffer != 0) {
        GL30.glDeleteFramebuffers(this.secondaryFramebuffer);
        this.secondaryFramebuffer = 0;
      }
      if (this.arrayCount != 0) {
        GL30.glDeleteVertexArrays(this.arrayCount);
        this.arrayCount = 0;
      }
      if (this.primaryBuffer != 0) {
        GL15.glDeleteBuffers(this.primaryBuffer);
        this.primaryBuffer = 0;
      }
      if (this.framebuffer != 0) {
        GL30.glDeleteFramebuffers(this.framebuffer);
        this.framebuffer = 0;
      }
      if (this.texture != 0) {
        GL11.glDeleteTextures(this.texture);
        this.texture = 0;
      }
      this.widthCount = 0;
      this.heightCount = 0;
      if (this.waterclientBlurCaptureGpuTexture != null) {
        try {
          this.waterclientBlurCaptureGpuTexture.close();
        } catch (Exception failure) {
        }
        this.waterclientBlurCaptureGpuTexture = null;
        this.width = 0;
        this.height = 0;
        this.glId = 0;
      }
      if (this.framebufferCount != 0) {
        GL30.glDeleteFramebuffers(this.framebufferCount);
        this.framebufferCount = 0;
      }
      if (this.textureCount != 0) {
        GL11.glDeleteTextures(this.textureCount);
        this.textureCount = 0;
      }
      this.quaternaryCount = 0;
      this.quinaryCount = 0;
      if (this.primaryFramebuffer != 0) {
        GL30.glDeleteFramebuffers(this.primaryFramebuffer);
        this.primaryFramebuffer = 0;
      }
      if (this.primaryTexture != 0) {
        GL11.glDeleteTextures(this.primaryTexture);
        this.primaryTexture = 0;
      }
      this.primaryWidth = 0;
      this.primaryHeight = 0;
      this.senaryCount = 0;
      this.septenaryCount = 0;
      this.octonaryCount = 0;
      this.senaryAmount = 1.0F;
      this.septenaryAmount = 1.0F;
      this.blurRegionTexture = 0;
      this.blurRegionWidth = 0;
      this.blurRegionHeight = 0;
      this.blurRegionX = 0;
      this.blurRegionY = 0;
      this.integersByInteger.clear();
      this.integers.clear();
      GL30.glBindVertexArray(0);
      GL20.glUseProgram(0);
      if (this.array != 0) {
        GL30.glDeleteVertexArrays(this.array);
      }
      if (this.buffer != 0) {
        GL15.glDeleteBuffers(this.buffer);
      }
      if (this.bufferCount != 0) {
        GL15.glDeleteBuffers(this.bufferCount);
      }
      this.assetsWaterclientShadersShapeShaderProgram.applyShaderProgramAndGlDeleteProgram();
      if (this.shaderProgram != null) {
        this.shaderProgram.applyShaderProgramAndGlDeleteProgram();
        this.shaderProgram = null;
      }
      if (this.callback != null) {
        this.callback.free();
        this.callback = null;
      }
    }
  }

  private void installDebugCallback(GLCapabilities glCapabilities) {
    if (this.callback == null) {
      this.callback =
          GLDebugMessageCallback.create(
              (intValue, intValue2, intValue3, intValue4, length, message, longValue) -> {
                String message2 = GLDebugMessageCallback.getMessage(length, message);
                if (intValue4 != 33387) {
                  System.err.println(
                      "[OpenGL] " + message2 + " (severity=" + computeString(intValue4) + ")");
                }
              });
      if (glCapabilities.OpenGL43) {
        GL11.glEnable(37600);
        GL11.glEnable(33346);
        GL43.glDebugMessageCallback(this.callback, 0L);
        GL43.glDebugMessageControl(4352, 4352, 33387, (int[]) null, false);
      } else {
        GL11.glEnable(37600);
        GL11.glEnable(33346);
        KHRDebug.glDebugMessageCallback(this.callback, 0L);
        KHRDebug.glDebugMessageControl(4352, 4352, 33387, (int[]) null, false);
      }
    }
  }

  private static String computeString(int intValue) {
    String text;
    switch (intValue) {
      case 33387:
        text = "NOTIFICATION";
        break;
      case 37190:
        text = "HIGH";
        break;
      case 37191:
        text = "MEDIUM";
        break;
      case 37192:
        text = "LOW";
        break;
      default:
        text = Integer.toString(intValue);
    }
    return text;
  }

  static {
    float[] floatValues;
    float[] AMOUNT_ARRAY2 = floatValues = new float[9];
    floatValues[0] = 1.0F;
    AMOUNT_ARRAY2[1] = 0.0F;
    AMOUNT_ARRAY2[2] = 0.0F;
    AMOUNT_ARRAY2[3] = 0.0F;
    AMOUNT_ARRAY2[4] = 1.0F;
    AMOUNT_ARRAY2[5] = 0.0F;
    AMOUNT_ARRAY2[6] = 0.0F;
    AMOUNT_ARRAY2[7] = 0.0F;
    AMOUNT_ARRAY2[8] = 1.0F;
    AMOUNT_ARRAY = AMOUNT_ARRAY2;
  }

  public static void ensureInitialized() {}

  @Environment(EnvType.CLIENT)
  public record FramebufferView(int colorTexture, int depthTexture, int width, int height) {}
}
