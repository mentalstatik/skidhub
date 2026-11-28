package water.client.internal;

import com.mojang.blaze3d.textures.GpuTextureView;
import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics2D;
import java.awt.GraphicsEnvironment;
import java.awt.RenderingHints;
import java.awt.font.FontRenderContext;
import java.awt.image.BufferedImage;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.util.LinkedHashMap;
import java.util.Map.Entry;
import java.util.concurrent.atomic.AtomicInteger;
import javax.imageio.ImageIO;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.texture.NativeImage;
import net.minecraft.client.texture.NativeImageBackedTexture;
import net.minecraft.util.Identifier;
import org.joml.Matrix4f;
import water.client.module.features.WaterModule;

public class AwtFont {
  public static final AwtFont INSTANCE = new AwtFont();
  private static volatile AwtFont.Typeface typeface = AwtFont.Typeface.INTER;
  private Font font;
  private AwtFont.Typeface primaryTypeface = null;
  private boolean enabled;
  private static volatile int count = -1;
  private final AtomicInteger atomicInteger = new AtomicInteger(0);
  private final LinkedHashMap<String, AwtFont.TextTexture> textTexturesByString =
      new LinkedHashMap<String, AwtFont.TextTexture>() {
        @Override
        protected boolean removeEldestEntry(Entry<String, AwtFont.TextTexture> entry) {
          Immediate2D.ensureInitialized();
          if (this.size() > 300) {
            MinecraftClient instance = MinecraftClient.getInstance();
            if (instance != null) {
              try {
                instance.getTextureManager().destroyTexture(entry.getValue().id);
              } catch (Exception failure) {
              }
            } else {
              entry.getValue().nativeImageBackedTexture.close();
            }
            return true;
          } else {
            return false;
          }
        }
      };

  public static void setCount(int count2) {
    count = count2;
  }

  public static void resetCount() {
    count = -1;
  }

  public static void clear(AwtFont.Typeface typeface2) {
    Immediate2D.ensureInitialized();
    if (typeface2 != typeface) {
      typeface = typeface2;
      INSTANCE.font = null;
      INSTANCE.primaryTypeface = null;
      INSTANCE.textTexturesByString.clear();
    }
  }

  public static AwtFont.Typeface getTypeface() {
    return typeface;
  }

  public static String[] getStringArray() {
    AwtFont.Typeface[] typefaceArray = AwtFont.Typeface.values();
    String[] textArray = new String[typefaceArray.length];
    Immediate2D.ensureInitialized();
    for (int index = 0; index < typefaceArray.length; index++) {
      textArray[index] = typefaceArray[index].displayName;
    }
    return textArray;
  }

  public static AwtFont.Typeface computeTypeface(String text) {
    Immediate2D.ensureInitialized();
    if (text != null) {
      for (AwtFont.Typeface typeface2 : AwtFont.Typeface.values()) {
        if (typeface2.displayName.equalsIgnoreCase(text.trim())) {
          return typeface2;
        }
      }
    }
    return AwtFont.Typeface.BLISS_BLOOM;
  }

  private void clear() {
    Immediate2D.ensureInitialized();
    if (!this.enabled) {
      AwtFont.Typeface settings = WaterModule.getGuiTypeface();
      if (settings != typeface) {
        typeface = settings;
        this.font = null;
        this.primaryTypeface = null;
        this.textTexturesByString.clear();
      }
    }
  }

  private void clearAndLocalGraphicsEnvironment() {
    this.clear();
    Immediate2D.ensureInitialized();
    AwtFont.Typeface primaryTypeface2 = typeface;
    if (this.primaryTypeface != primaryTypeface2 || this.font == null) {
      if (primaryTypeface2 == AwtFont.Typeface.VANILLA) {
        this.font = null;
        this.primaryTypeface = primaryTypeface2;
      } else {
        this.font = this.getLocalGraphicsEnvironment(primaryTypeface2);
        if (this.font == null) {
          AwtFont.Typeface INTER2 = AwtFont.Typeface.INTER;
          this.font = this.getLocalGraphicsEnvironment(INTER2);
        }
        if (this.font == null) {
          AwtFont.Typeface MINECRAFT_TEN2 = AwtFont.Typeface.MINECRAFT_TEN;
          this.font = this.getLocalGraphicsEnvironment(MINECRAFT_TEN2);
        }
        if (this.font == null) {
          this.font = new Font("Monospaced", 1, 16);
        }
        this.primaryTypeface = primaryTypeface2;
      }
    }
  }

  private Font getLocalGraphicsEnvironment(AwtFont.Typeface typeface2) {
    Immediate2D.ensureInitialized();
    if (typeface2 != null && typeface2.resourcePath != null) {
      byte[] allBytes = this.readAllBytes(typeface2);
      if (allBytes != null && allBytes.length != 0) {
        Font font2 = this.createFont(allBytes, 0, typeface2.size);
        if (font2 == null) {
          font2 = this.createFont(allBytes, 1, typeface2.size);
        }
        if (font2 == null) {
          return null;
        }
        try {
          GraphicsEnvironment.getLocalGraphicsEnvironment().registerFont(font2);
        } catch (Throwable failure) {
        }
        return font2.deriveFont(0, typeface2.size);
      } else {
        return null;
      }
    } else {
      return null;
    }
  }

  private Font createFont(byte[] bytes, int intValue, float size2) {
    try (ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bytes)) {
      return Font.createFont(intValue, byteArrayInputStream).deriveFont(0, size2);
    } catch (Throwable failure) {
      return null;
    }
  }

  private byte[] readAllBytes(AwtFont.Typeface typeface2) {
    Immediate2D.ensureInitialized();
    String resourcePath2 = typeface2.resourcePath;
    try (InputStream inputStream =
        ProtectedResources.decode(this.getClass().getResourceAsStream(resourcePath2))) {
      if (inputStream != null) {
        return inputStream.readAllBytes();
      }
    } catch (Throwable failure) {
    }
    try {
      ClassLoader contextClassLoader = Thread.currentThread().getContextClassLoader();
      String text = resourcePath2.startsWith("/") ? resourcePath2.substring(1) : resourcePath2;
      if (contextClassLoader != null) {
        try (InputStream inputStream2 =
            ProtectedResources.decode(contextClassLoader.getResourceAsStream(text))) {
          if (inputStream2 != null) {
            return inputStream2.readAllBytes();
          }
        }
      }
    } catch (Throwable failure2) {
    }
    try {
      MinecraftClient instance = MinecraftClient.getInstance();
      if (instance != null && instance.getResourceManager() != null) {
        String path =
            resourcePath2.startsWith("/assets/water/")
                ? resourcePath2.substring("/assets/water/".length())
                : resourcePath2;
        if (path.startsWith("/")) {
          path = path.substring(1);
        }
        Identifier id2 = Identifier.of("water", path);
        var resource = instance.getResourceManager().getResource(id2);
        if (resource.isPresent()) {
          try (InputStream inputStream3 = resource.get().getInputStream()) {
            return inputStream3.readAllBytes();
          }
        }
      }
    } catch (Throwable failure3) {
    }
    return null;
  }

  private AwtFont.TextTexture buildForTypeface(String text) {
    String text2 = typeface.name() + ":" + text;
    Immediate2D.ensureInitialized();
    AwtFont.TextTexture textTexture = this.textTexturesByString.get(text2);
    if (textTexture != null) {
      return textTexture;
    }
    textTexture = this.build(text);
    if (textTexture != null) {
      this.textTexturesByString.put(text2, textTexture);
    }
    return textTexture;
  }

  private AwtFont.TextTexture build(String text) {
    Immediate2D.ensureInitialized();
    this.clearAndLocalGraphicsEnvironment();
    if (this.font == null) {
      return null;
    }
    BufferedImage bufferedImage = new BufferedImage(1, 1, 2);
    Graphics2D graphics = bufferedImage.createGraphics();
    graphics.setFont(this.font);
    FontRenderContext fontRenderContext = graphics.getFontRenderContext();
    java.awt.geom.Rectangle2D stringBounds = this.font.getStringBounds(text, fontRenderContext);
    graphics.dispose();
    int intValue = Math.max(1, (int) Math.ceil(stringBounds.getWidth()) + 6);
    int intValue2 = Math.max(1, (int) Math.ceil(this.font.getSize() * 1.3F));
    BufferedImage bufferedImage2 = new BufferedImage(intValue, intValue2, 2);
    Graphics2D graphics2 = bufferedImage2.createGraphics();
    graphics2.setRenderingHint(
        RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
    graphics2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
    graphics2.setRenderingHint(
        RenderingHints.KEY_FRACTIONALMETRICS, RenderingHints.VALUE_FRACTIONALMETRICS_ON);
    graphics2.setFont(this.font);
    graphics2.setColor(Color.WHITE);
    graphics2.drawString(text, 1, this.font.getSize() - 1);
    graphics2.dispose();
    try {
      ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
      ImageIO.write(bufferedImage2, "png", byteArrayOutputStream);
      NativeImage image =
          NativeImage.read(new ByteArrayInputStream(byteArrayOutputStream.toByteArray()));
      NativeImageBackedTexture texture =
          new NativeImageBackedTexture(() -> "water_font_cache", image);
      Identifier id2 = Identifier.of("water", "font_cache_" + this.atomicInteger.getAndIncrement());
      MinecraftClient instance = MinecraftClient.getInstance();
      if (instance != null) {
        instance.getTextureManager().registerTexture(id2, texture);
      }
      return new AwtFont.TextTexture(texture, id2, intValue / 2, intValue2 / 2);
    } catch (Exception failure) {
      return null;
    }
  }

  public void getGlTextureView(
      DrawContext drawContext, String text, float floatValue, float floatValue2, int color) {
    Immediate2D.ensureInitialized();
    if (text != null && !text.isEmpty()) {
      if (count < 0 || !(floatValue2 >= count)) {
        this.clear();
        if (typeface == AwtFont.Typeface.VANILLA) {
          MinecraftClient instance = MinecraftClient.getInstance();
          if (instance != null) {
            drawContext.drawText(
                instance.textRenderer, text, (int) floatValue, (int) floatValue2, color, false);
          }
        } else {
          AwtFont.TextTexture textTexture = this.buildForTypeface(text);
          if (textTexture != null
              && textTexture.nativeImageBackedTexture.getGlTextureView() != null) {
            Matrix4f matrix4f = Immediate2D.mul(drawContext);
            float count2 = textTexture.count;
            float primaryCount2 = textTexture.primaryCount;
            GpuTextureView glTextureView = textTexture.nativeImageBackedTexture.getGlTextureView();
            Texture2D.drawWH(
                matrix4f, floatValue, floatValue2, count2, primaryCount2, glTextureView, color);
          }
        }
      }
    }
  }

  public void getGlTextureView(
      DrawContext drawContext,
      String text,
      float floatValue,
      float floatValue2,
      int color,
      AwtFont.Typeface typeface2) {
    Immediate2D.ensureInitialized();
    if (typeface2 == null) {
      this.getGlTextureView(drawContext, text, floatValue, floatValue2, color);
    } else {
      AwtFont.Typeface typeface3 = typeface;
      Font font2 = this.font;
      AwtFont.Typeface primaryTypeface2 = this.primaryTypeface;
      boolean enabled2 = this.enabled;
      try {
        this.enabled = true;
        typeface = typeface2;
        if (this.primaryTypeface != typeface2) {
          this.font = null;
          this.primaryTypeface = null;
        }
        this.getGlTextureView(drawContext, text, floatValue, floatValue2, color);
      } finally {
        typeface = typeface3;
        this.font = font2;
        this.primaryTypeface = primaryTypeface2;
        this.enabled = enabled2;
      }
    }
  }

  public int getClear(String text) {
    Immediate2D.ensureInitialized();
    if (text != null && !text.isEmpty()) {
      this.clear();
      if (typeface == AwtFont.Typeface.VANILLA) {
        MinecraftClient instance = MinecraftClient.getInstance();
        return instance != null ? instance.textRenderer.getWidth(text) : text.length() * 6;
      }
      this.clearAndLocalGraphicsEnvironment();
      if (this.font == null) {
        return text.length() * 6;
      }
      BufferedImage bufferedImage = new BufferedImage(1, 1, 2);
      Graphics2D graphics = bufferedImage.createGraphics();
      graphics.setFont(this.font);
      int intValue = graphics.getFontMetrics().stringWidth(text) / 2;
      graphics.dispose();
      return intValue;
    } else {
      return 0;
    }
  }

  public int getClear(CharSequence text) {
    Immediate2D.ensureInitialized();
    return this.getClear(text != null ? text.toString() : "");
  }

  private static class TextTexture {
    NativeImageBackedTexture nativeImageBackedTexture;
    Identifier id;
    int count;
    int primaryCount;

    TextTexture(
        NativeImageBackedTexture nativeImageBackedTexture2,
        Identifier id2,
        int count2,
        int primaryCount2) {
      this.nativeImageBackedTexture = nativeImageBackedTexture2;
      this.id = id2;
      this.count = count2;
      this.primaryCount = primaryCount2;
    }
  }

  public enum Typeface {
    INTER("Inter", "/assets/waterclient/fonts/medium.ttf", 14.0F, 0),
    DEKATRON("Dekatron", "/assets/water/font/dekatron.otf", 16.0F, 0),
    MINECRAFT_TEN("Minecraft Ten", "/assets/water/font/minecraft_ten.ttf", 16.0F, 0),
    BASKETBALL("Basketball", "/assets/water/font/basketball.otf", 16.0F, 0),
    SECOND_TIME("Second Time", "/assets/water/font/second_time_demo.ttf", 16.0F, 0),
    UNDER_TRAINED("Under Trained", "/assets/water/font/under_trained.ttf", 16.0F, 0),
    BELASH("Belash", "/assets/water/font/belash.ttf", 16.0F, 0),
    BLISS_BLOOM("Bliss Bloom", "/assets/water/font/bliss_bloom.otf", 16.0F, 0),
    NEVO("Nevo", "/assets/water/font/nevo.ttf", 16.0F, 0),
    BOLDRIC("Boldric", "/assets/water/font/boldric.ttf", 16.0F, 0),
    UBUNTU("Ubuntu", "/assets/waterclient/fonts/ubuntu.ttf", 16.0F, 0),
    VANILLA("Vanilla", null, 16.0F, -1);
    public final String displayName;
    public final String resourcePath;
    public final float size;
    public final int fontType;

    Typeface(String displayName2, String resourcePath2, float size2, int fontType2) {
      this.displayName = displayName2;
      this.resourcePath = resourcePath2;
      this.size = size2;
      this.fontType = fontType2;
    }
  }
}
