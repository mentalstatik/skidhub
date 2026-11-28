package water.client.internal;

import java.awt.Color;
import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.IntBuffer;
import java.nio.charset.StandardCharsets;
import java.util.LinkedHashMap;
import java.util.Map.Entry;
import java.util.function.Consumer;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.texture.GlTexture;
import net.minecraft.client.util.Window;
import org.lwjgl.opengl.GL33C;
import org.lwjgl.system.MemoryStack;
import org.lwjgl.system.MemoryUtil;
import water.client.module.FeatureModule;

public final class MusicRenderer implements AutoCloseable {
  private int count;
  private int primaryCount;
  private int secondaryCount;
  private int tertiaryCount;
  private int quaternaryCount;
  private int quinaryCount;
  private int senaryCount;
  private int framebufferWidth;
  private int framebufferHeight;
  private long timestamp = -1L;
  private Font font;
  private float amount;
  private float primaryAmount;
  private float secondaryAmount;
  public float tertiaryAmount = 1.0F;
  private final LinkedHashMap<String, MusicRenderer.Texture> texturesByString =
      new LinkedHashMap<>(32, 0.75F, true);
  private final LinkedHashMap<String, Float> floatValuesByString =
      new LinkedHashMap<>(32, 0.75F, true);

  public void frame(Consumer<MusicRenderer> consumer) {
    Window window = MinecraftClient.getInstance().getWindow();
    Immediate2D.ensureInitialized();
    int framebufferWidth2 = window.getFramebufferWidth();
    int framebufferHeight2 = window.getFramebufferHeight();
    if (framebufferWidth2 > 0 && framebufferHeight2 > 0) {
      try (MemoryStack memoryStack = MemoryStack.stackPush()) {
        MusicRenderer.GlState glState = new MusicRenderer.GlState(memoryStack);
        try {
          if (this.count == 0) {
            this.count = this.glCreateProgram("quad.vert", "glass.frag");
            this.primaryCount = GL33C.glGenVertexArrays();
            try (InputStream inputStream =
                ProtectedResources.decode(
                    ProtectedResources.decode(
                        MusicRenderer.class.getResourceAsStream(
                            "/assets/waterclient/music/Inter.ttf")))) {
              if (inputStream == null) {
                throw new IOException("Missing music font");
              }
              this.font = Font.createFont(0, inputStream);
            } catch (Exception failure) {
              throw new IllegalStateException("Music font unavailable", failure);
            }
          }
          if (MinecraftClient.getInstance().getFramebuffer().getColorAttachment()
              instanceof GlTexture glTexture) {
            if (this.senaryCount == 0) {
              this.senaryCount = GL33C.glGenFramebuffers();
            }
            GL33C.glBindFramebuffer(36009, this.senaryCount);
            GL33C.glFramebufferTexture2D(36009, 36064, 3553, glTexture.getGlId(), 0);
            GL33C.glDrawBuffer(36064);
            if (GL33C.glCheckFramebufferStatus(36009) != 36053) {
              throw new IllegalStateException("Music framebuffer unavailable");
            }
            this.framebufferWidth = framebufferWidth2;
            this.framebufferHeight = framebufferHeight2;
            this.amount = 1.0F;
            this.primaryAmount = framebufferWidth2;
            this.secondaryAmount = framebufferHeight2;
            this.tertiaryAmount = 1.0F;
            this.bindFramebuffer(framebufferWidth2, framebufferHeight2);
            GL33C.glDisable(2929);
            GL33C.glDisable(2884);
            GL33C.glDisable(2960);
            GL33C.glDisable(3089);
            GL33C.glDisable(3058);
            GL33C.glDisable(32926);
            GL33C.glDisable(32928);
            GL33C.glDisable(36281);
            GL33C.glColorMask(true, true, true, true);
            GL33C.glDepthMask(false);
            GL33C.glBindVertexArray(this.primaryCount);
            GL33C.glActiveTexture(33984);
            GL33C.glBindSampler(0, 0);
            GL33C.glViewport(0, 0, framebufferWidth2, framebufferHeight2);
            GL33C.glEnable(3042);
            GL33C.glBlendEquationSeparate(32774, 32774);
            GL33C.glBlendFuncSeparate(770, 771, 1, 771);
            consumer.accept(this);
            return;
          }
        } finally {
          glState.bindFramebuffer();
        }
      }
    }
  }

  private void bindFramebuffer(int width2, int height2) {
    Immediate2D.ensureInitialized();
    if (this.tertiaryCount == 0) {
      this.tertiaryCount = GL33C.glGenTextures();
    }
    GL33C.glBindTexture(3553, this.tertiaryCount);
    GL33C.glTexParameteri(3553, 10241, 9987);
    GL33C.glTexParameteri(3553, 10240, 9729);
    GL33C.glTexParameteri(3553, 10242, 33071);
    GL33C.glTexParameteri(3553, 10243, 33071);
    if (this.quaternaryCount != width2 || this.quinaryCount != height2) {
      GL33C.glTexImage2D(3553, 0, 32856, width2, height2, 0, 6408, 5121, 0L);
      this.quaternaryCount = width2;
      this.quinaryCount = height2;
    }
    GL33C.glBindFramebuffer(36008, this.senaryCount);
    GL33C.glReadBuffer(36064);
    GL33C.glCopyTexSubImage2D(3553, 0, 0, 0, 0, 0, width2, height2);
    GL33C.glGenerateMipmap(3553);
    GL33C.glBindFramebuffer(36009, this.senaryCount);
  }

  private void getUniformLocation(
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      int intValue,
      int intValue2) {
    Immediate2D.ensureInitialized();
    GL33C.glUseProgram(this.count);
    GL33C.glBindTexture(3553, intValue2 == 13 ? this.tertiaryCount : 0);
    GL33C.glUniform1i(GL33C.glGetUniformLocation(this.count, "uTexture"), 0);
    GL33C.glUniform2f(
        GL33C.glGetUniformLocation(this.count, "uViewport"),
        this.primaryAmount,
        this.secondaryAmount);
    GL33C.glUniform4f(
        GL33C.glGetUniformLocation(this.count, "uRect"),
        floatValue,
        floatValue2,
        floatValue3,
        floatValue4);
    GL33C.glUniform4f(
        GL33C.glGetUniformLocation(this.count, "uColor"),
        (intValue >> 16 & 0xFF) / 255.0F,
        (intValue >> 8 & 0xFF) / 255.0F,
        (intValue & 0xFF) / 255.0F,
        (intValue >>> 24 & 0xFF) / 255.0F * this.tertiaryAmount);
    GL33C.glUniform4f(
        GL33C.glGetUniformLocation(this.count, "uPreviousColor"),
        (intValue >> 16 & 0xFF) / 255.0F,
        (intValue >> 8 & 0xFF) / 255.0F,
        (intValue & 0xFF) / 255.0F,
        (intValue >>> 24 & 0xFF) / 255.0F * this.tertiaryAmount);
    GL33C.glUniform1f(GL33C.glGetUniformLocation(this.count, "uThemeBlend"), 1.0F);
    GL33C.glUniform1i(GL33C.glGetUniformLocation(this.count, "uMode"), intValue2);
    GL33C.glUniform1f(GL33C.glGetUniformLocation(this.count, "uTime"), 0.0F);
    GL33C.glUniform2f(GL33C.glGetUniformLocation(this.count, "uMouse"), 0.0F, 0.0F);
    GL33C.glUniform3f(GL33C.glGetUniformLocation(this.count, "uMaterial"), 1.0F, 0.0F, 0.0F);
    GL33C.glUniform3f(GL33C.glGetUniformLocation(this.count, "uAccent"), 0.6F, 0.8F, 1.0F);
    GL33C.glUniform3f(GL33C.glGetUniformLocation(this.count, "uPreviousAccent"), 0.6F, 0.8F, 1.0F);
  }

  @Override
  public void close() {
    GL33C.glDeleteFramebuffers(this.senaryCount);
    this.senaryCount = 0;
    Immediate2D.ensureInitialized();
    GL33C.glDeleteTextures(this.secondaryCount);
    GL33C.glDeleteTextures(this.tertiaryCount);
    for (MusicRenderer.Texture texture2 : this.texturesByString.values()) {
      GL33C.glDeleteTextures(texture2.texture());
    }
    this.texturesByString.clear();
    GL33C.glDeleteProgram(this.count);
    GL33C.glDeleteVertexArrays(this.primaryCount);
    this.count = 0;
    this.primaryCount = 0;
    this.secondaryCount = 0;
    this.tertiaryCount = 0;
    this.quaternaryCount = this.quinaryCount = 0;
    this.timestamp = -1L;
  }

  public void hudTransform(float amount2, float tertiaryAmount2) {
    this.amount = amount2;
    this.primaryAmount = this.framebufferWidth / amount2;
    this.secondaryAmount = this.framebufferHeight / amount2;
    this.tertiaryAmount = tertiaryAmount2;
  }

  private int glGenTextures(int width2, int height2, ByteBuffer pixels) {
    int intValue = GL33C.glGenTextures();
    GL33C.glBindTexture(3553, intValue);
    GL33C.glTexParameteri(3553, 10241, 9987);
    GL33C.glTexParameteri(3553, 10240, 9729);
    GL33C.glTexParameteri(3553, 10242, 33071);
    GL33C.glTexParameteri(3553, 10243, 33071);
    int intValue2 = GL33C.glGetInteger(3317);
    int intValue3 = GL33C.glGetInteger(3314);
    int intValue4 = GL33C.glGetInteger(3315);
    int intValue5 = GL33C.glGetInteger(3316);
    int intValue6 = GL33C.glGetInteger(35055);
    try {
      GL33C.glBindBuffer(35052, 0);
      GL33C.glPixelStorei(3317, 1);
      GL33C.glPixelStorei(3314, 0);
      GL33C.glPixelStorei(3315, 0);
      GL33C.glPixelStorei(3316, 0);
      GL33C.glTexImage2D(3553, 0, 32856, width2, height2, 0, 6408, 5121, pixels);
      GL33C.glGenerateMipmap(3553);
    } finally {
      GL33C.glPixelStorei(3317, intValue2);
      GL33C.glPixelStorei(3314, intValue3);
      GL33C.glPixelStorei(3315, intValue4);
      GL33C.glPixelStorei(3316, intValue5);
      GL33C.glBindBuffer(35052, intValue6);
    }
    return intValue;
  }

  public void rect(
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      float floatValue5,
      int intValue,
      int intValue2) {
    Immediate2D.ensureInitialized();
    if (!(floatValue3 <= 0.0F) && !(floatValue4 <= 0.0F)) {
      this.getUniformLocation(
          floatValue, floatValue2, floatValue3, floatValue4, intValue, intValue2);
      GL33C.glUniform4f(
          GL33C.glGetUniformLocation(this.count, "uDraw"),
          floatValue - 1.0F,
          floatValue2 - 1.0F,
          floatValue3 + 2.0F,
          floatValue4 + 2.0F);
      GL33C.glUniform1f(GL33C.glGetUniformLocation(this.count, "uRadius"), floatValue5);
      GL33C.glDrawArrays(4, 0, 6);
    }
  }

  public void appleGlass(
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      float floatValue5,
      int intValue) {
    Immediate2D.ensureInitialized();
    if (!(floatValue3 <= 0.0F) && !(floatValue4 <= 0.0F)) {
      this.getUniformLocation(floatValue, floatValue2, floatValue3, floatValue4, intValue, 13);
      GL33C.glUniform4f(
          GL33C.glGetUniformLocation(this.count, "uDraw"),
          floatValue - 18.0F,
          floatValue2 - 18.0F,
          floatValue3 + 36.0F,
          floatValue4 + 36.0F);
      GL33C.glUniform1f(GL33C.glGetUniformLocation(this.count, "uRadius"), floatValue5);
      GL33C.glUniform1f(
          GL33C.glGetUniformLocation(this.count, "uTime"),
          (float) (System.nanoTime() % 20000000000L) / 1.0E9F);
      GL33C.glDrawArrays(4, 0, 6);
    }
  }

  public void album(
      BufferedImage bufferedImage,
      long timestamp2,
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      float floatValue5) {
    Immediate2D.ensureInitialized();
    if (timestamp2 != this.timestamp) {
      GL33C.glDeleteTextures(this.secondaryCount);
      this.secondaryCount = 0;
      if (bufferedImage != null) {
        this.secondaryCount = this.glGenTextures(bufferedImage);
      }
      this.timestamp = timestamp2;
    }
    this.getUniformLocation(floatValue, floatValue2, floatValue3, floatValue4, -1, 8);
    GL33C.glBindTexture(3553, this.secondaryCount);
    GL33C.glUniform4f(
        GL33C.glGetUniformLocation(this.count, "uDraw"),
        floatValue - 1.0F,
        floatValue2 - 1.0F,
        floatValue3 + 2.0F,
        floatValue4 + 2.0F);
    GL33C.glUniform1f(GL33C.glGetUniformLocation(this.count, "uRadius"), floatValue5);
    GL33C.glUniform4f(
        GL33C.glGetUniformLocation(this.count, "uGlyph"),
        this.secondaryCount == 0 ? 0.0F : 1.0F,
        0.0F,
        0.0F,
        0.0F);
    GL33C.glDrawArrays(4, 0, 6);
  }

  public void albumIcon(
      BufferedImage bufferedImage,
      long timestamp2,
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4) {
    Immediate2D.ensureInitialized();
    if (timestamp2 != this.timestamp) {
      GL33C.glDeleteTextures(this.secondaryCount);
      this.secondaryCount = 0;
      if (bufferedImage != null) {
        this.secondaryCount = this.glGenTextures(bufferedImage);
      }
      this.timestamp = timestamp2;
    }
    this.getUniformLocation(floatValue, floatValue2, floatValue3, floatValue3, -1, 15);
    GL33C.glBindTexture(3553, this.secondaryCount);
    GL33C.glUniform4f(
        GL33C.glGetUniformLocation(this.count, "uDraw"),
        floatValue - 1.0F,
        floatValue2 - 1.0F,
        floatValue3 + 2.0F,
        floatValue3 + 2.0F);
    GL33C.glUniform1f(GL33C.glGetUniformLocation(this.count, "uRadius"), floatValue4);
    GL33C.glDrawArrays(4, 0, 6);
  }

  public void playbackIcon(
      int intValue, float floatValue, float floatValue2, float floatValue3, int intValue2) {
    this.getUniformLocation(floatValue, floatValue2, floatValue3, floatValue3, intValue2, 9);
    GL33C.glUniform4f(
        GL33C.glGetUniformLocation(this.count, "uDraw"),
        floatValue,
        floatValue2,
        floatValue3,
        floatValue3);
    GL33C.glUniform1f(GL33C.glGetUniformLocation(this.count, "uRadius"), 0.0F);
    GL33C.glUniform4f(GL33C.glGetUniformLocation(this.count, "uGlyph"), intValue, 0.0F, 0.0F, 0.0F);
    GL33C.glDrawArrays(4, 0, 6);
  }

  public void appleIcon(
      int intValue, float floatValue, float floatValue2, float floatValue3, int intValue2) {
    this.getUniformLocation(floatValue, floatValue2, floatValue3, floatValue3, intValue2, 14);
    GL33C.glUniform4f(
        GL33C.glGetUniformLocation(this.count, "uDraw"),
        floatValue,
        floatValue2,
        floatValue3,
        floatValue3);
    GL33C.glUniform1f(GL33C.glGetUniformLocation(this.count, "uRadius"), 0.0F);
    GL33C.glUniform4f(GL33C.glGetUniformLocation(this.count, "uGlyph"), intValue, 0.0F, 0.0F, 0.0F);
    GL33C.glDrawArrays(4, 0, 6);
  }

  public void audioIndicator(float floatValue, float floatValue2, long longValue, String text) {
    this.getUniformLocation(floatValue, floatValue2, 29.0F, 18.0F, -805306369, 16);
    Immediate2D.ensureInitialized();
    GL33C.glUniform4f(
        GL33C.glGetUniformLocation(this.count, "uDraw"),
        floatValue - 2.0F,
        floatValue2 - 2.0F,
        33.0F,
        22.0F);
    GL33C.glUniform1f(GL33C.glGetUniformLocation(this.count, "uRadius"), 0.0F);
    GL33C.glUniform1f(GL33C.glGetUniformLocation(this.count, "uTime"), (float) longValue / 1000.0F);
    GL33C.glUniform4f(
        GL33C.glGetUniformLocation(this.count, "uGlyph"),
        0.0F,
        (text == null ? 0 : text.hashCode()) * 1.7E-4F,
        0.0F,
        0.0F);
    GL33C.glDrawArrays(4, 0, 6);
  }

  public float hudLabelWidth(String text, float floatValue, boolean flag) {
    String text2 = text + "/" + floatValue + "/" + flag;
    Immediate2D.ensureInitialized();
    Float floatValue2 = this.floatValuesByString.get(text2);
    if (floatValue2 != null) {
      return floatValue2;
    }
    BufferedImage bufferedImage = new BufferedImage(1, 1, 2);
    Graphics2D graphics = bufferedImage.createGraphics();
    graphics.setFont(this.canDisplayUpTo(text, floatValue, flag));
    float floatValue3 = graphics.getFontMetrics().stringWidth(text);
    graphics.dispose();
    this.floatValuesByString.put(text2, floatValue3);
    if (this.floatValuesByString.size() > 96) {
      this.floatValuesByString.remove(this.floatValuesByString.keySet().iterator().next());
    }
    return floatValue3;
  }

  private Font canDisplayUpTo(String text, float floatValue, boolean flag) {
    Immediate2D.ensureInitialized();
    Font font2 = this.font.deriveFont(flag ? 1 : 0, floatValue);
    return font2.canDisplayUpTo(text) < 0
        ? font2
        : new Font("Dialog", flag ? 1 : 0, Math.round(floatValue));
  }

  public void hudLabel(
      String text,
      float floatValue,
      float floatValue2,
      float floatValue3,
      int intValue,
      boolean flag,
      float floatValue4) {
    Immediate2D.ensureInitialized();
    String text2 =
        this.font.getFontName()
            + "/"
            + text
            + "\u0000"
            + floatValue3
            + "/"
            + flag
            + "/"
            + floatValue4;
    MusicRenderer.Texture texture2 = this.texturesByString.get(text2);
    if (texture2 == null) {
      BufferedImage bufferedImage = new BufferedImage(1, 1, 2);
      Graphics2D graphics = bufferedImage.createGraphics();
      graphics.setFont(this.canDisplayUpTo(text, floatValue3, flag));
      FontMetrics fontMetrics = graphics.getFontMetrics();
      String text3 = text;
      if (fontMetrics.stringWidth(text3) > floatValue4) {
        int index = text3.codePointCount(0, text3.length());
        while (index > 0
            && fontMetrics.stringWidth(text3.substring(0, text3.offsetByCodePoints(0, index)) + "…")
                > floatValue4) {
          index--;
        }
        text3 = text3.substring(0, text3.offsetByCodePoints(0, index)) + "…";
      }
      int width2 = Math.max(1, fontMetrics.stringWidth(text3) + 2);
      int height2 = fontMetrics.getHeight() + 2;
      BufferedImage bufferedImage2 = new BufferedImage(width2 * 4, height2 * 4, 2);
      Graphics2D graphics2 = bufferedImage2.createGraphics();
      graphics2.scale(4.0, 4.0);
      graphics2.setFont(graphics.getFont());
      graphics2.setColor(Color.WHITE);
      graphics2.setRenderingHint(
          RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
      graphics2.setRenderingHint(
          RenderingHints.KEY_FRACTIONALMETRICS, RenderingHints.VALUE_FRACTIONALMETRICS_ON);
      graphics2.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);
      graphics2.drawString(text3, 0, fontMetrics.getAscent());
      graphics2.dispose();
      graphics.dispose();
      texture2 = new MusicRenderer.Texture(this.glGenTextures(bufferedImage2), width2, height2);
      this.texturesByString.put(text2, texture2);
      if (this.texturesByString.size() > 96) {
        var iterator = this.texturesByString.entrySet().iterator();
        GL33C.glDeleteTextures(
            ((MusicRenderer.Texture) ((Entry) iterator.next()).getValue()).texture());
        iterator.remove();
      }
    }
    float floatValue5 = texture2.width();
    float floatValue6 = texture2.height();
    this.getUniformLocation(floatValue, floatValue2, floatValue5, floatValue6, intValue, 4);
    GL33C.glBindTexture(3553, texture2.texture());
    GL33C.glUniform4f(
        GL33C.glGetUniformLocation(this.count, "uDraw"),
        floatValue,
        floatValue2,
        texture2.width(),
        texture2.height());
    GL33C.glUniform4f(GL33C.glGetUniformLocation(this.count, "uGlyph"), 0.0F, 0.0F, 1.0F, 1.0F);
    GL33C.glDrawArrays(4, 0, 6);
  }

  private int glGenTextures(BufferedImage bufferedImage) {
    Immediate2D.ensureInitialized();
    ByteBuffer ptr = MemoryUtil.memAlloc(bufferedImage.getWidth() * bufferedImage.getHeight() * 4);
    try {
      for (int index = 0; index < bufferedImage.getHeight(); index++) {
        for (int index2 = 0; index2 < bufferedImage.getWidth(); index2++) {
          int rgb = bufferedImage.getRGB(index2, index);
          ptr.put((byte) (rgb >> 16))
              .put((byte) (rgb >> 8))
              .put((byte) rgb)
              .put((byte) (rgb >>> 24));
        }
      }
      ptr.flip();
      int width2 = bufferedImage.getWidth();
      int height2 = bufferedImage.getHeight();
      return this.glGenTextures(width2, height2, ptr);
    } finally {
      MemoryUtil.memFree(ptr);
    }
  }

  private String getResourceAsStream(String text) {
    Immediate2D.ensureInitialized();
    try (InputStream inputStream =
        ProtectedResources.decode(
            ProtectedResources.decode(
                MusicRenderer.class.getResourceAsStream(
                    "/assets/waterclient/music/shaders/" + text)))) {
      if (inputStream == null) {
        throw new IllegalStateException("Missing shader " + text);
      } else {
        return new String(inputStream.readAllBytes(), StandardCharsets.UTF_8);
      }
    } catch (IOException failure) {
      throw new IllegalStateException(failure);
    }
  }

  private int glCreateShader(int intValue, String text) {
    int shader = GL33C.glCreateShader(intValue);
    Immediate2D.ensureInitialized();
    GL33C.glShaderSource(shader, this.getResourceAsStream(text));
    GL33C.glCompileShader(shader);
    if (GL33C.glGetShaderi(shader, 35713) == 0) {
      String text2 = GL33C.glGetShaderInfoLog(shader);
      GL33C.glDeleteShader(shader);
      throw new IllegalStateException(text + ": " + text2);
    } else {
      return shader;
    }
  }

  private int glCreateProgram(String text, String text2) {
    int intValue = this.glCreateShader(35633, text);
    Immediate2D.ensureInitialized();
    int intValue2 = this.glCreateShader(35632, text2);
    int program = GL33C.glCreateProgram();
    GL33C.glAttachShader(program, intValue);
    GL33C.glAttachShader(program, intValue2);
    GL33C.glLinkProgram(program);
    GL33C.glDeleteShader(intValue);
    GL33C.glDeleteShader(intValue2);
    if (GL33C.glGetProgrami(program, 35714) == 0) {
      String text3 = GL33C.glGetProgramInfoLog(program);
      GL33C.glDeleteProgram(program);
      throw new IllegalStateException(text3);
    } else {
      return program;
    }
  }

  static final class GlState {
    final int count;
    final int primaryCount;
    final int secondaryCount;
    final int tertiaryCount;
    final int quaternaryCount;
    final int quinaryCount;
    final int senaryCount;
    final int septenaryCount;
    final int octonaryCount;
    final int nonaryCount;
    final int denaryCount;
    final int[] countArray;
    final boolean[] enabledArray;
    final boolean enabled;
    final IntBuffer intBuffer;
    final IntBuffer primaryIntBuffer;
    final ByteBuffer byteBuffer;
    final int additionalCountCount;
    final int samplerBinding;

    GlState(MemoryStack memoryStack) {
      Immediate2D.ensureInitialized();
      this.count = GL33C.glGetInteger(35725);
      this.primaryCount = GL33C.glGetInteger(34229);
      this.secondaryCount = GL33C.glGetInteger(34016);
      this.tertiaryCount = GL33C.glGetInteger(36010);
      this.quaternaryCount = GL33C.glGetInteger(36006);
      this.quinaryCount = GL33C.glGetInteger(32969);
      this.senaryCount = GL33C.glGetInteger(32968);
      this.septenaryCount = GL33C.glGetInteger(32971);
      this.octonaryCount = GL33C.glGetInteger(32970);
      this.nonaryCount = GL33C.glGetInteger(32777);
      this.denaryCount = GL33C.glGetInteger(34877);
      this.countArray = new int[] {3042, 2929, 2884, 2960, 3089, 36281, 3058, 32926, 32928};
      this.enabledArray = new boolean[this.countArray.length];
      this.enabled = GL33C.glGetBoolean(2930);
      this.intBuffer = memoryStack.mallocInt(4);
      this.primaryIntBuffer = memoryStack.mallocInt(4);
      this.byteBuffer = memoryStack.malloc(4);
      GL33C.glGetIntegerv(2978, this.intBuffer);
      GL33C.glGetIntegerv(3088, this.primaryIntBuffer);
      GL33C.glGetBooleanv(3107, this.byteBuffer);
      for (int index = 0; index < this.countArray.length; index++) {
        this.enabledArray[index] = GL33C.glIsEnabled(this.countArray[index]);
      }
      GL33C.glActiveTexture(33984);
      this.additionalCountCount = GL33C.glGetInteger(32873);
      this.samplerBinding = GL33C.glGetInteger(35097);
      FeatureModule.ensureInitialized();
    }

    void bindFramebuffer() {
      GL33C.glUseProgram(this.count);
      Immediate2D.ensureInitialized();
      GL33C.glBindVertexArray(this.primaryCount);
      GL33C.glBindFramebuffer(36008, this.tertiaryCount);
      GL33C.glBindFramebuffer(36009, this.quaternaryCount);
      GL33C.glViewport(
          this.intBuffer.get(0),
          this.intBuffer.get(1),
          this.intBuffer.get(2),
          this.intBuffer.get(3));
      GL33C.glScissor(
          this.primaryIntBuffer.get(0),
          this.primaryIntBuffer.get(1),
          this.primaryIntBuffer.get(2),
          this.primaryIntBuffer.get(3));
      GL33C.glBlendFuncSeparate(
          this.quinaryCount, this.senaryCount, this.septenaryCount, this.octonaryCount);
      GL33C.glBlendEquationSeparate(this.nonaryCount, this.denaryCount);
      GL33C.glColorMask(
          this.byteBuffer.get(0) != 0,
          this.byteBuffer.get(1) != 0,
          this.byteBuffer.get(2) != 0,
          this.byteBuffer.get(3) != 0);
      GL33C.glDepthMask(this.enabled);
      for (int index = 0; index < this.countArray.length; index++) {
        if (this.enabledArray[index]) {
          GL33C.glEnable(this.countArray[index]);
        } else {
          GL33C.glDisable(this.countArray[index]);
        }
      }
      GL33C.glActiveTexture(33984);
      GL33C.glBindTexture(3553, this.additionalCountCount);
      GL33C.glBindSampler(0, this.samplerBinding);
      GL33C.glActiveTexture(this.secondaryCount);
    }
  }

  private record Texture(int texture, int width, int height) {}
}
