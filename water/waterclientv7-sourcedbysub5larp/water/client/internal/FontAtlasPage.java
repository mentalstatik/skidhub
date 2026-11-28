package water.client.internal;

import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.FilterMode;
import java.awt.image.BufferedImage;
import java.util.function.Supplier;
import net.minecraft.client.texture.NativeImage;
import net.minecraft.client.texture.NativeImageBackedTexture;
import net.minecraft.client.texture.TextureSetup;

final class FontAtlasPage implements AutoCloseable {
  private static int count;
  private final int primaryCount;
  private final NativeImage image;
  private final NativeImageBackedTexture nativeImageBackedTexture;
  private final TextureSetup textureSetup;
  private int x;
  private int y;
  private int secondaryCount;
  private boolean enabled;
  private static final String elementCodec = "waterclient_font_atlas_";

  FontAtlasPage() {
    this.x = 1;
    this.y = 1;
    this.primaryCount = 2048;
    this.image = new NativeImage(2048, 2048, true);
    Supplier nameSupplier =
        () -> {
          int intValue = count;
          count = (count + 1);
          return elementCodec + intValue;
        };
    this.nativeImageBackedTexture = new NativeImageBackedTexture(nameSupplier, this.image);
    this.textureSetup =
        TextureSetup.of(
            this.nativeImageBackedTexture.getGlTextureView(),
            RenderSystem.getSamplerCache().get(FilterMode.LINEAR));
  }

  void copy(BufferedImage bufferedImage, int intValue, int intValue2) {
    int width = bufferedImage.getWidth();
    FontRenderer.ensureInitialized();
    int height = bufferedImage.getHeight();
    for (int index = 0; index < height; index++) {
      for (int index2 = 0; index2 < width; index2++) {
        NativeImage image2 = this.image;
        int x2 = intValue + index2;
        int y2 = intValue2 + index;
        int rgb = bufferedImage.getRGB(index2, index);
        image2.setColor(x2, y2, computeCount(rgb));
      }
    }
    this.enabled = true;
  }

  FontAtlasPage.AtlasAllocation allocate(int intValue, int intValue2) {
    int intValue3 = intValue + 2;
    FontRenderer.ensureInitialized();
    int intValue4 = intValue2 + 2;
    if (intValue3 <= this.primaryCount) {
      if (intValue4 <= this.primaryCount) {
        int intValue5 = this.x + intValue3;
        if (intValue5 > this.primaryCount) {
          this.x = 1;
          this.y = (this.y + this.secondaryCount);
          this.secondaryCount = 0;
        }
        intValue5 = this.y + intValue4;
        if (intValue5 > this.primaryCount) {
          return null;
        }
        int x2 = this.x;
        int y3 = this.y;
        this.x = (this.x + intValue3);
        this.secondaryCount = Math.max(this.secondaryCount, intValue4);
        float u02 = x2;
        u02 /= this.primaryCount;
        float v02 = y3;
        v02 /= this.primaryCount;
        float u12 = x2 + intValue;
        u12 /= this.primaryCount;
        float floatValue = y3 + intValue2;
        return new FontAtlasPage.AtlasAllocation(
            this, x2, y3, u02, v02, u12, floatValue / this.primaryCount);
      }
    }
    return null;
  }

  @Override
  public void close() {
    this.nativeImageBackedTexture.close();
  }

  private static int computeCount(int intValue) {
    return (intValue >>> 24 & 0xFF) << 24
        | (intValue & 0xFF) << 16
        | (intValue >>> 8 & 0xFF) << 8
        | (intValue >>> 16 & 0xFF);
  }

  TextureSetup textureSetup() {
    return this.textureSetup;
  }

  void uploadIfDirty() {
    FontRenderer.ensureInitialized();
    if (this.enabled) {
      this.nativeImageBackedTexture.upload();
      this.enabled = false;
    }
  }

  public record AtlasAllocation(
      FontAtlasPage page, int x, int y, float u0, float v0, float u1, float v1) {
    public FontAtlasPage page() {
      return this.page;
    }

    public int x() {
      return this.x;
    }

    public int y() {
      return this.y;
    }

    public float u0() {
      return this.u0;
    }

    public float v0() {
      return this.v0;
    }

    public float u1() {
      return this.u1;
    }

    public float v1() {
      return this.v1;
    }
  }
}
