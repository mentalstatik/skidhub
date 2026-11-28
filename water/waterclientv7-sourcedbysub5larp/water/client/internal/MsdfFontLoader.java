package water.client.internal;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.BufferedReader;
import java.util.HashMap;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.texture.ResourceTexture;
import net.minecraft.util.Identifier;

final class MsdfFontLoader {
  private static final long h = 4294967295L;

  private MsdfFontLoader() {}

  static MsdfFontData getAsJsonObject(String text) {
    Identifier id = Identifier.of("waterclient", text + ".json");
    MsdfTextRenderer.ensureInitialized();
    Identifier id2 = Identifier.of("waterclient", text + ".png");
    MinecraftClient instance = MinecraftClient.getInstance();
    try {
      instance.getTextureManager().registerTexture(id2, new ResourceTexture(id2));
    } catch (Throwable failure) {
      ClientLog.logger.warn("[MSDF] Failed to register atlas texture {}", id2, failure);
      return null;
    }
    var resource = instance.getResourceManager().getResource(id);
    if (resource.isEmpty()) {
      ClientLog.logger.warn("[MSDF] Layout JSON not found: {}", id);
      return null;
    }
    try (BufferedReader reader = resource.get().getReader()) {
      JsonObject asJsonObject = JsonParser.parseReader(reader).getAsJsonObject();
      JsonObject asJsonObject2 = asJsonObject.getAsJsonObject("atlas");
      int asInt = asJsonObject2.get("width").getAsInt();
      int asInt2 = asJsonObject2.get("height").getAsInt();
      JsonObject asJsonObject3 = asJsonObject.getAsJsonObject("metrics");
      float asFloat = asJsonObject3.get("lineHeight").getAsFloat();
      float asFloat2 = asJsonObject3.get("ascender").getAsFloat();
      float asFloat3 = asJsonObject3.get("descender").getAsFloat();
      HashMap hashMap = new HashMap(512);
      for (JsonElement jsonElement : asJsonObject.getAsJsonArray("glyphs")) {
        JsonObject asJsonObject4 = jsonElement.getAsJsonObject();
        int asInt3 = asJsonObject4.get("unicode").getAsInt();
        float advance =
            asJsonObject4.has("advance") ? asJsonObject4.get("advance").getAsFloat() : 0.0F;
        if (asJsonObject4.has("planeBounds") && asJsonObject4.has("atlasBounds")) {
          JsonObject asJsonObject5 = asJsonObject4.getAsJsonObject("planeBounds");
          JsonObject asJsonObject6 = asJsonObject4.getAsJsonObject("atlasBounds");
          float asFloat4 = asJsonObject5.get("left").getAsFloat();
          float asFloat5 = asJsonObject5.get("bottom").getAsFloat();
          float asFloat6 = asJsonObject5.get("right").getAsFloat();
          float asFloat7 = asJsonObject5.get("top").getAsFloat();
          float asFloat8 = asJsonObject6.get("left").getAsFloat();
          float asFloat9 = asJsonObject6.get("bottom").getAsFloat();
          float asFloat10 = asJsonObject6.get("right").getAsFloat();
          float asFloat11 = asJsonObject6.get("top").getAsFloat();
          float u0 = asFloat8 / asInt;
          float u1 = asFloat10 / asInt;
          float v0 = (asInt2 - asFloat11) / asInt2;
          float v1 = (asInt2 - asFloat9) / asInt2;
          hashMap.put(
              asInt3,
              new MsdfGlyph(true, advance, asFloat4, asFloat7, asFloat6, asFloat5, u0, v0, u1, v1));
        } else {
          hashMap.put(asInt3, MsdfGlyph.computeMsdfGlyph(advance));
        }
      }
      HashMap hashMap2 = new HashMap();
      if (asJsonObject.has("kerning")) {
        for (JsonElement jsonElement2 : asJsonObject.getAsJsonArray("kerning")) {
          JsonObject asJsonObject7 = jsonElement2.getAsJsonObject();
          int asInt4 = asJsonObject7.get("unicode1").getAsInt();
          int asInt5 = asJsonObject7.get("unicode2").getAsInt();
          float asFloat12 = asJsonObject7.get("advance").getAsFloat();
          if (asFloat12 != 0.0F) {
            hashMap2.put((long) asInt4 << 32 | asInt5 & h, asFloat12);
          }
        }
      }
      ClientLog.logger.info(
          "[MSDF] Loaded font {} ({} glyphs, {}x{} atlas)", text, hashMap.size(), asInt, asInt2);
      return new MsdfFontData(id2, asInt, asInt2, asFloat, asFloat2, asFloat3, hashMap, hashMap2);
    } catch (Throwable failure2) {
      ClientLog.logger.warn("[MSDF] Failed to parse layout {}", id, failure2);
      return null;
    }
  }
}
