package water.client.internal;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.nio.ByteBuffer;
import java.nio.IntBuffer;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import org.lwjgl.stb.STBImage;
import org.lwjgl.system.MemoryStack;
import water.client.module.FeatureModule;

@Environment(EnvType.CLIENT)
final class MsdfFont {
  private final Map<Integer, MsdfFont.Glyph> glyphsByInteger;
  private final Map<Long, Float> floatValuesByLong;
  private final int count;
  private final int primaryCount;
  private final int secondaryCount;
  private final float amount;
  private final float primaryAmount;
  private final float secondaryAmount;
  private final float tertiaryAmount;
  private final float quaternaryAmount;

  private static final long f = 4294967295L;

  private MsdfFont(
      int count2,
      int primaryCount2,
      int secondaryCount2,
      float amount2,
      float primaryAmount2,
      float secondaryAmount2,
      float tertiaryAmount2,
      float quaternaryAmount2,
      Map<Integer, MsdfFont.Glyph> glyphsByInteger2,
      Map<Long, Float> floatValuesByLong2) {
    this.count = count2;
    this.primaryCount = primaryCount2;
    this.secondaryCount = secondaryCount2;
    this.amount = amount2;
    this.primaryAmount = primaryAmount2;
    this.secondaryAmount = secondaryAmount2;
    this.tertiaryAmount = tertiaryAmount2;
    this.quaternaryAmount = quaternaryAmount2;
    this.glyphsByInteger = glyphsByInteger2;
    this.floatValuesByLong = floatValuesByLong2;
  }

  static MsdfFont has(GlRenderBackend glRenderBackend, String resourcePath, String resourcePath2) {
    Objects.requireNonNull(glRenderBackend, "backend");
    Objects.requireNonNull(resourcePath, "jsonResourcePath");
    FontRegistry.ensureInitialized();
    Objects.requireNonNull(resourcePath2, "textureResourcePath");
    String append = ShaderResources.getAppend(resourcePath);
    JsonObject asJsonObject = JsonParser.parseString(append).getAsJsonObject();
    JsonObject asJsonObject2 = asJsonObject.getAsJsonObject("atlas");
    if (asJsonObject2 == null) {
      throw new IllegalStateException("Missing 'atlas' section in MSDF font: " + resourcePath);
    }
    int asInt = asJsonObject2.get("width").getAsInt();
    int asInt2 = asJsonObject2.get("height").getAsInt();
    float floatValue =
        asJsonObject2.has("distanceRange") ? asJsonObject2.get("distanceRange").getAsFloat() : 6.0F;
    JsonObject asJsonObject3 = asJsonObject.getAsJsonObject("metrics");
    if (asJsonObject3 == null) {
      throw new IllegalStateException("Missing 'metrics' section in MSDF font: " + resourcePath);
    }
    float floatValue2 =
        asJsonObject3.has("emSize") ? asJsonObject3.get("emSize").getAsFloat() : 1.0F;
    float floatValue3 =
        asJsonObject3.has("lineHeight")
            ? asJsonObject3.get("lineHeight").getAsFloat()
            : floatValue2;
    float floatValue4 =
        asJsonObject3.has("ascender") ? asJsonObject3.get("ascender").getAsFloat() : floatValue3;
    float floatValue5 =
        asJsonObject3.has("descender") ? asJsonObject3.get("descender").getAsFloat() : 0.0F;
    float floatValue6 = Math.abs(floatValue5);
    HashMap hashMap = new HashMap();
    JsonArray asJsonArray = asJsonObject.getAsJsonArray("glyphs");
    if (asJsonArray != null) {
      for (JsonElement jsonElement : asJsonArray) {
        JsonObject asJsonObject4 = jsonElement.getAsJsonObject();
        if (asJsonObject4.has("unicode")) {
          int asInt3 = asJsonObject4.get("unicode").getAsInt();
          float floatValue7 =
              asJsonObject4.has("advance") ? asJsonObject4.get("advance").getAsFloat() : 0.0F;
          JsonObject jsonObject =
              asJsonObject4.has("planeBounds")
                  ? asJsonObject4.getAsJsonObject("planeBounds")
                  : null;
          JsonObject jsonObject2 =
              asJsonObject4.has("atlasBounds")
                  ? asJsonObject4.getAsJsonObject("atlasBounds")
                  : null;
          MsdfFont.Glyph glyph;
          if (jsonObject != null && jsonObject2 != null) {
            float asFloat = jsonObject.get("left").getAsFloat();
            float asFloat2 = jsonObject.get("bottom").getAsFloat();
            float asFloat3 = jsonObject.get("right").getAsFloat();
            float asFloat4 = jsonObject.get("top").getAsFloat();
            float asFloat5 = jsonObject2.get("left").getAsFloat();
            float asFloat6 = jsonObject2.get("bottom").getAsFloat();
            float asFloat7 = jsonObject2.get("right").getAsFloat();
            float asFloat8 = jsonObject2.get("top").getAsFloat();
            glyph =
                new MsdfFont.Glyph(
                    floatValue7,
                    asFloat,
                    asFloat2,
                    asFloat3,
                    asFloat4,
                    asFloat5,
                    asFloat6,
                    asFloat7,
                    asFloat8,
                    asInt,
                    asInt2);
          } else {
            glyph = new MsdfFont.Glyph(floatValue7);
          }
          hashMap.put(asInt3, glyph);
        }
      }
    }
    HashMap hashMap2 = new HashMap();
    JsonArray asJsonArray2 = asJsonObject.getAsJsonArray("kerning");
    if (asJsonArray2 != null) {
      for (JsonElement jsonElement2 : asJsonArray2) {
        JsonObject asJsonObject5 = jsonElement2.getAsJsonObject();
        if (asJsonObject5.has("unicode1") && asJsonObject5.has("unicode2")) {
          int asInt4 = asJsonObject5.get("unicode1").getAsInt();
          int asInt5 = asJsonObject5.get("unicode2").getAsInt();
          float floatValue8 =
              asJsonObject5.has("advance") ? asJsonObject5.get("advance").getAsFloat() : 0.0F;
          hashMap2.put(computeTimestamp(asInt4, asInt5), floatValue8);
        }
      }
    }
    ByteBuffer byteBuffer = ShaderResources.createByteBuffer(resourcePath2);
    int intValue;
    int width;
    int height;
    try (MemoryStack memoryStack = MemoryStack.stackPush()) {
      IntBuffer x = memoryStack.mallocInt(1);
      IntBuffer y = memoryStack.mallocInt(1);
      IntBuffer channels_in_file = memoryStack.mallocInt(1);
      ByteBuffer pixels = STBImage.stbi_load_from_memory(byteBuffer, x, y, channels_in_file, 4);
      if (pixels == null) {
        throw new IllegalStateException(
            "Failed to load MSDF atlas '" + resourcePath2 + "': " + STBImage.stbi_failure_reason());
      }
      width = x.get(0);
      height = y.get(0);
      intValue = glRenderBackend.glGenTextures(width, height, pixels);
      STBImage.stbi_image_free(pixels);
    }
    return new MsdfFont(
        intValue,
        width,
        height,
        floatValue,
        floatValue2,
        floatValue3,
        floatValue4,
        floatValue6,
        hashMap,
        hashMap2);
  }

  int getCount() {
    return this.count;
  }

  int getPrimaryCount() {
    return this.primaryCount;
  }

  int getSecondaryCount() {
    return this.secondaryCount;
  }

  float getAmount() {
    return this.amount;
  }

  float getPrimaryAmount() {
    return this.primaryAmount;
  }

  float getSecondaryAmount() {
    return this.secondaryAmount;
  }

  float getTertiaryAmount() {
    return this.tertiaryAmount;
  }

  float getQuaternaryAmount() {
    return this.quaternaryAmount;
  }

  MsdfFont.Glyph computeGlyph(int intValue) {
    return this.glyphsByInteger.get(intValue);
  }

  float getOrDefault(int intValue, int intValue2) {
    return this.floatValuesByLong.getOrDefault(computeTimestamp(intValue, intValue2), 0.0F);
  }

  private static long computeTimestamp(int intValue, int intValue2) {
    return (long) intValue << 32 | intValue2 & f;
  }

  @Environment(EnvType.CLIENT)
  static final class Glyph {
    final float amount;
    final boolean enabled;
    final float primaryAmount;
    final float secondaryAmount;
    final float tertiaryAmount;
    final float quaternaryAmount;
    final float quinaryAmount;
    final float senaryAmount;
    final float septenaryAmount;
    final float octonaryAmount;

    Glyph(float amount2) {
      this.amount = amount2;
      this.enabled = false;
      this.primaryAmount = 0.0F;
      this.secondaryAmount = 0.0F;
      this.tertiaryAmount = 0.0F;
      this.quaternaryAmount = 0.0F;
      this.quinaryAmount = 0.0F;
      this.senaryAmount = 0.0F;
      this.septenaryAmount = 0.0F;
      this.octonaryAmount = 0.0F;
    }

    Glyph(
        float amount2,
        float primaryAmount2,
        float secondaryAmount2,
        float tertiaryAmount2,
        float quaternaryAmount2,
        float floatValue,
        float floatValue2,
        float floatValue3,
        float floatValue4,
        int intValue,
        int intValue2) {
      this.amount = amount2;
      this.enabled = true;
      this.primaryAmount = primaryAmount2;
      this.secondaryAmount = secondaryAmount2;
      this.tertiaryAmount = tertiaryAmount2;
      FontRegistry.ensureInitialized();
      this.quaternaryAmount = quaternaryAmount2;
      this.quinaryAmount = floatValue / intValue;
      this.septenaryAmount = floatValue3 / intValue;
      float floatValue5 = floatValue2 / intValue2;
      float floatValue6 = floatValue4 / intValue2;
      this.senaryAmount = 1.0F - floatValue5;
      this.octonaryAmount = 1.0F - floatValue6;
      FeatureModule.ensureInitialized();
    }
  }
}
