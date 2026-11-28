package water.client.internal;

import java.io.InputStream;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.texture.NativeImage;
import net.minecraft.client.texture.NativeImageBackedTexture;
import net.minecraft.resource.Resource;
import net.minecraft.util.AssetInfo.TextureAsset;
import net.minecraft.util.AssetInfo.TextureAssetInfo;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.ColorHelper;
import org.lwjgl.system.MemoryUtil;

public final class CapeGradientTexture {
  private static final Identifier texturesCapesCapeIdentifier =
      Identifier.of("waterclient", "textures/capes/cape.png");
  private static final Identifier dynamicCapeGradientIdentifier =
      Identifier.of("waterclient", "dynamic/cape_gradient");
  private static final Identifier capesCapeGradientIdentifier =
      Identifier.of("waterclient", "capes/cape_gradient");
  public static final TextureAsset TEXTURE_ASSET =
      new TextureAssetInfo(Identifier.of("waterclient", "capes/cape"), texturesCapesCapeIdentifier);
  private static final int[] COUNT_ARRAY = new int[256];
  private static TextureAsset textureAsset;
  private static NativeImage nativeImage;
  private static NativeImage image;
  private static int[] countArray;
  private static int width;
  private static int height;
  private static int count;
  private static int primaryCount;
  private static int secondaryCount;
  private static int tertiaryCount;
  private static boolean enabled;
  private static int[] primaryCountArray;
  private static NativeImageBackedTexture texture;
  private static int[] secondaryCountArray;
  private static final int[] COUNT_ARRAYCountArray = new int[65536];
  private static long updatedAtMillis;
  private static int quaternaryCount = Integer.MIN_VALUE;
  private static boolean primaryEnabled;
  private static boolean secondaryEnabled;
  private static final long h = 40L;

  private CapeGradientTexture() {}

  public static TextureAsset getTextureAsset() {
    ensureInit();
    return !secondaryEnabled && textureAsset != null ? textureAsset : TEXTURE_ASSET;
  }

  private static void ensureInit() {
    if (!primaryEnabled && !secondaryEnabled) {
      primaryEnabled = true;
      try {
        MinecraftClient instance = MinecraftClient.getInstance();
        Resource resourceOrThrow =
            instance.getResourceManager().getResourceOrThrow(texturesCapesCapeIdentifier);
        try (InputStream inputStream = resourceOrThrow.getInputStream()) {
          nativeImage = NativeImage.read(inputStream);
        }
        width = nativeImage.getWidth();
        height = nativeImage.getHeight();
        countArray = (new int[width * height]);
        count = width;
        primaryCount = height;
        secondaryCount = 0;
        tertiaryCount = 0;
        for (int index = 0; index < height; index++) {
          for (int index2 = 0; index2 < width; index2++) {
            int argb;
            countArray[index * width + index2] = argb = nativeImage.getColorArgb(index2, index);
            if (ColorHelper.getAlpha(argb) >= 8
                && Math.max(
                        ColorHelper.getRed(argb),
                        Math.max(ColorHelper.getGreen(argb), ColorHelper.getBlue(argb)))
                    > 40) {
              if (index2 < count) {
                count = index2;
              }
              if (index2 > secondaryCount) {
                secondaryCount = index2;
              }
              if (index < primaryCount) {
                primaryCount = index;
              }
              if (index > tertiaryCount) {
                tertiaryCount = index;
              }
            }
          }
        }
        if (secondaryCount < count || tertiaryCount < primaryCount) {
          count = 0;
          primaryCount = 0;
          secondaryCount = (width - 1);
          tertiaryCount = (height - 1);
        }
        enabled = (secondaryCount - count >= tertiaryCount - primaryCount);
        int intValue = Math.max(1, enabled ? width : height);
        int[] intValues = new int[intValue];
        int index3 = 0;
        for (int index4 = 0; index4 < height; index4++) {
          for (int index5 = 0; index5 < width; index5++) {
            int argb2 = countArray[index4 * width + index5];
            if (ColorHelper.getAlpha(argb2) >= 8
                && Math.max(
                        ColorHelper.getRed(argb2),
                        Math.max(ColorHelper.getGreen(argb2), ColorHelper.getBlue(argb2)))
                    > 40) {
              int index6 = enabled ? index5 : index4;
              intValues[index6]++;
              index3++;
            }
          }
        }
        primaryCountArray = (new int[intValue]);
        if (index3 > 0) {
          int intValue2 = 0;
          for (int index7 = 0; index7 < intValue; index7++) {
            float floatValue =
                ((intValue2 += intValues[index7]) - intValues[index7] * 0.5F) / index3;
            int intValue3 = Math.round(floatValue * 255.0F);
            primaryCountArray[index7] = Math.max(0, Math.min(255, intValue3));
          }
        }
        getAlpha();
        image = new NativeImage(width, height, false);
        texture = new NativeImageBackedTexture(() -> "waterclient_cape_gradient", image);
        instance.getTextureManager().registerTexture(dynamicCapeGradientIdentifier, texture);
        textureAsset =
            new TextureAssetInfo(capesCapeGradientIdentifier, dynamicCapeGradientIdentifier);
        computeCount(true);
      } catch (Throwable failure) {
        secondaryEnabled = true;
        ClientLog.logger.error("[CapeGradient] init failed, falling back to plain cape", failure);
      }
    }
  }

  public static void computeCount() {
    ensureInit();
    if (!secondaryEnabled && texture != null) {
      long updatedAtMillis2 = System.currentTimeMillis();
      if (updatedAtMillis2 - updatedAtMillis >= h) {
        updatedAtMillis = updatedAtMillis2;
        computeCount(false);
      }
    }
  }

  private static void getAlpha() {
    int intValue = width * height;
    secondaryCountArray = (new int[intValue]);
    for (int index = 0; index < height; index++) {
      int intValue2 = index * width;
      int intValue3 =
          primaryCountArray != null && primaryCountArray.length != 0 && !enabled
              ? primaryCountArray[index]
              : 0;
      for (int index2 = 0; index2 < width; index2++) {
        int argb = countArray[intValue2 + index2];
        int alpha = ColorHelper.getAlpha(argb);
        int intValue4 =
            Math.max(
                ColorHelper.getRed(argb),
                Math.max(ColorHelper.getGreen(argb), ColorHelper.getBlue(argb)));
        int intValue5 =
            primaryCountArray != null && primaryCountArray.length != 0
                ? (enabled ? primaryCountArray[index2] : intValue3)
                : 0;
        secondaryCountArray[intValue2 + index2] = alpha << 24 | intValue5 << 8 | intValue4;
      }
    }
  }

  private static void initialize() {
    for (int index = 0; index < 256; index++) {
      int intValue = COUNT_ARRAY[index];
      int intValue2 = index << 8;
      for (int index2 = 0; index2 < 256; index2++) {
        COUNT_ARRAYCountArray[intValue2 + index2] =
            index2 * (intValue & 0xFF) / 255 << 16
                | index2 * (intValue >> 8 & 0xFF) / 255 << 8
                | index2 * (intValue >> 16 & 0xFF) / 255;
      }
    }
  }

  private static void applyCapeGradientTexture() {
    long longValue = image.imageId();
    int[] intValues = secondaryCountArray;
    int[] intValues2 = COUNT_ARRAYCountArray;
    int length = intValues.length;
    for (int index = 0; index < length; index++) {
      int intValue = intValues[index];
      MemoryUtil.memPutInt(
          longValue + ((long) index << 2), intValue & 0xFF000000 | intValues2[intValue & 65535]);
    }
  }

  private static void computeCount(boolean flag) {
    if (image != null && texture != null && countArray != null) {
      int quaternaryCount2 = computeCountAndComputeCountForCOUNT_ARRAYCountArray();
      if (flag || quaternaryCount2 != quaternaryCount) {
        quaternaryCount = quaternaryCount2;
        int[] countForCOUNT_ARRAYCountArray = ThemeSettings.computeCountForCOUNT_ARRAYCountArray();
        int intValue = countForCOUNT_ARRAYCountArray[0] & 16777215;
        int intValue2 =
            countForCOUNT_ARRAYCountArray[countForCOUNT_ARRAYCountArray.length - 1] & 16777215;
        for (int index = 0; index < 256; index++) {
          float floatValue = index / 255.0F;
          int intValue3 =
              Math.round(
                  (intValue >> 16 & 0xFF)
                      + ((intValue2 >> 16 & 0xFF) - (intValue >> 16 & 0xFF)) * floatValue);
          int intValue4 =
              Math.round(
                  (intValue >> 8 & 0xFF)
                      + ((intValue2 >> 8 & 0xFF) - (intValue >> 8 & 0xFF)) * floatValue);
          int intValue5 =
              Math.round((intValue & 0xFF) + ((intValue2 & 0xFF) - (intValue & 0xFF)) * floatValue);
          COUNT_ARRAY[index] = intValue3 << 16 | intValue4 << 8 | intValue5;
        }
        initialize();
        try {
          applyCapeGradientTexture();
          texture.upload();
        } catch (Throwable failure) {
          secondaryEnabled = true;
          ClientLog.logger.error(
              "[CapeGradient] upload failed, falling back to plain cape", failure);
        }
      }
    }
  }

  private static int computeCountAndComputeCountForCOUNT_ARRAYCountArray() {
    int[] countForCOUNT_ARRAYCountArray = ThemeSettings.computeCountForCOUNT_ARRAYCountArray();
    return (countForCOUNT_ARRAYCountArray[0] & 16777215) * 31
        + (countForCOUNT_ARRAYCountArray[countForCOUNT_ARRAYCountArray.length - 1] & 16777215);
  }
}
