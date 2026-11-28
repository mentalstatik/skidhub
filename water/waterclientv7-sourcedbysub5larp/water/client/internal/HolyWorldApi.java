package water.client.internal;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.net.http.HttpClient;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Map.Entry;
import water.client.module.FeatureModule;

public final class HolyWorldApi {
  public static final HolyWorldApi INSTANCE = new HolyWorldApi();
  private final HttpClient httpClient =
      HttpClient.newBuilder().connectTimeout(Duration.ofSeconds(5L)).build();
  private volatile String string;

  private HolyWorldApi() {
    this.string = HolyWorldEndpoints.getMethodBaseUrl();
  }

  private static String isJsonPrimitive(JsonObject jsonObject, String memberName, String text) {
    HolyWorldMine.ensureInitialized();
    if (jsonObject == null) {
      return text;
    } else {
      JsonElement jsonElement = jsonObject.get(memberName);
      if (jsonElement != null && jsonElement.isJsonPrimitive()) {
        String text2 = jsonElement.getAsString().trim();
        return text2.isEmpty() ? text : text2;
      } else {
        return text;
      }
    }
  }

  private static long isJsonPrimitive(JsonObject jsonObject, String memberName) {
    HolyWorldMine.ensureInitialized();
    if (jsonObject == null) {
      return 0L;
    }
    JsonElement jsonElement = jsonObject.get(memberName);
    return jsonElement != null
            && jsonElement.isJsonPrimitive()
            && jsonElement.getAsJsonPrimitive().isNumber()
        ? jsonElement.getAsLong()
        : 0L;
  }

  private JsonObject getJsonObject() throws HolyWorldApiException {
    return new JsonObject();
  }

  public List<HolyWorldEvent> isJsonPrimitive() throws HolyWorldApiException {
    JsonObject jsonObject = this.getJsonObject();
    JsonObject jsonObject2 = getAsJsonObject(jsonObject);
    HolyWorldMine.ensureInitialized();
    ArrayList arrayList = new ArrayList();
    for (Entry entry : jsonObject2.entrySet()) {
      String text = (String) entry.getKey();
      int anarchy = getAppend(text);
      if (((JsonElement) entry.getValue()).isJsonArray()) {
        for (JsonElement jsonElement : ((JsonElement) entry.getValue()).getAsJsonArray()) {
          if (jsonElement.isJsonObject()) {
            JsonObject asJsonObject = jsonElement.getAsJsonObject();
            String name = isJsonPrimitive(asJsonObject, "name", "Событие");
            String status = isJsonPrimitive(asJsonObject, "id", "");
            arrayList.add(
                new HolyWorldEvent(
                    name, anarchy, 0, status, isJsonPrimitive(asJsonObject, "rarity", "")));
          }
        }
      }
    }
    return arrayList;
  }

  private static JsonObject getAsJsonObject(JsonObject jsonObject) {
    HolyWorldMine.ensureInitialized();
    JsonObject asJsonObject = jsonObject.getAsJsonObject("servers");
    return asJsonObject == null ? new JsonObject() : asJsonObject;
  }

  public List<HolyWorldMine> isJsonPrimitiveAndJsonObject() throws HolyWorldApiException {
    JsonObject jsonObject = this.getJsonObject();
    JsonObject jsonObject2 = getAsJsonObject(jsonObject);
    HolyWorldMine.ensureInitialized();
    ArrayList arrayList = new ArrayList();
    for (Entry entry : jsonObject2.entrySet()) {
      String serverId = (String) entry.getKey();
      if (((JsonElement) entry.getValue()).isJsonArray()) {
        for (JsonElement jsonElement : ((JsonElement) entry.getValue()).getAsJsonArray()) {
          if (jsonElement.isJsonObject()) {
            JsonObject asJsonObject = jsonElement.getAsJsonObject();
            String serverRuName = isBlank(serverId);
            String rarity = "name";
            String mineName = isJsonPrimitive(asJsonObject, rarity, "");
            rarity = isJsonPrimitive(asJsonObject, "rarity", "");
            arrayList.add(
                new HolyWorldMine(
                    serverId,
                    serverRuName,
                    mineName,
                    rarity,
                    "",
                    isJsonPrimitive(asJsonObject, "refillAt")));
          }
        }
      }
    }
    FeatureModule.ensureInitialized();
    return arrayList;
  }

  private static String isBlank(String text) {
    HolyWorldMine.ensureInitialized();
    if (text != null && !text.isBlank()) {
      int intValue = getAppend(text);
      if (intValue <= 0) {
        return text;
      }
      String text2 = text.toUpperCase(Locale.ROOT);
      String text3 = text2.contains("LITE") ? "Лайт-Анархия" : "Анархия";
      String text4 = text2.contains("NEW") ? " (1.21)" : "";
      return text3 + " " + intValue + text4;
    } else {
      return "";
    }
  }

  public void isBlankWithString(String text) {
    HolyWorldMine.ensureInitialized();
    if (text != null && !text.isBlank()) {
      this.string = (text.endsWith("/") ? text.trim() : text.trim() + "/");
    }
  }

  private static int getAppend(String text) {
    HolyWorldMine.ensureInitialized();
    if (text == null) {
      return 0;
    }
    StringBuilder builder = new StringBuilder();
    for (int index = 0; index < text.length(); index++) {
      char character = text.charAt(index);
      if (character >= '0' && character <= '9') {
        builder.append(character);
      }
    }
    try {
      return builder.isEmpty() ? 0 : Integer.parseInt(builder.toString());
    } catch (NumberFormatException failure) {
      return 0;
    }
  }
}
