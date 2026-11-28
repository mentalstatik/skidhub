package water.client.internal;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.UUID;
import water.client.module.FeatureModule;

public final class LiteApiProtocol {
  private LiteApiProtocol() {}

  private static JsonObject has(JsonObject jsonObject, String memberName) {
    return jsonObject != null
            && jsonObject.has(memberName)
            && jsonObject.get(memberName).isJsonObject()
        ? jsonObject.getAsJsonObject(memberName)
        : null;
  }

  private static String hasWithJsonObjectString(JsonObject jsonObject, String memberName) {
    return jsonObject != null
            && jsonObject.has(memberName)
            && jsonObject.get(memberName).isJsonPrimitive()
        ? jsonObject.get(memberName).getAsString()
        : null;
  }

  public static LiteApiProtocol.Response has(String json2) {
    JsonObject jsonObject;
    try {
      JsonElement jsonElement = JsonParser.parseString(json2);
      if (!jsonElement.isJsonObject()) {
        return null;
      }
      jsonObject = jsonElement.getAsJsonObject();
    } catch (RuntimeException failure) {
      return null;
    }
    JsonObject jsonObject3 = jsonObject;
    JsonObject payload2 = has(jsonObject, "payload");
    if (!jsonObject.has("id") && jsonObject.has("event")) {
      return new LiteApiProtocol.Response(
          null, false, false, null, null, hasWithJsonObjectString(jsonObject, "event"), payload2);
    } else {
      jsonObject3 = jsonObject;
      String id2 = hasWithJsonObjectString(jsonObject, "id");
      boolean ok2 =
          jsonObject.has("ok")
              && jsonObject.get("ok").isJsonPrimitive()
              && jsonObject.get("ok").getAsBoolean();
      jsonObject3 = jsonObject;
      String error2 = hasWithJsonObjectString(jsonObject, "error");
      jsonObject3 = jsonObject;
      String message2 = hasWithJsonObjectString(jsonObject, "message");
      return new LiteApiProtocol.Response(id2, true, ok2, error2, message2, null, payload2);
    }
  }

  public static LiteApiProtocol.Request getAddProperty(
      String value, Collection<String> collection) {
    String value2 = UUID.randomUUID().toString();
    JsonArray value3 = new JsonArray();
    for (String string : collection) {
      value3.add(string);
    }
    JsonObject value4 = new JsonObject();
    value4.addProperty("client", value);
    value4.add("features", value3);
    JsonObject jsonObject = new JsonObject();
    jsonObject.addProperty("id", value2);
    jsonObject.addProperty("method", "checkFeatures");
    jsonObject.add("payload", value4);
    return new LiteApiProtocol.Request(value2, jsonObject.toString());
  }

  public static List<String> has(JsonObject jsonObject) {
    ArrayList arrayList = new ArrayList();
    if (jsonObject != null
        && jsonObject.has("blocklist")
        && jsonObject.get("blocklist").isJsonArray()) {
      for (JsonElement jsonElement : jsonObject.getAsJsonArray("blocklist")) {
        if (jsonElement != null && jsonElement.isJsonPrimitive()) {
          arrayList.add(jsonElement.getAsString());
        }
      }
      return arrayList;
    } else {
      return arrayList;
    }
  }

  public record Request(String id, String json) {
    public String id() {
      return this.id;
    }

    public String json() {
      return this.json;
    }
  }

  public record Response(
      String id,
      boolean hasId,
      boolean ok,
      String error,
      String message,
      String event,
      JsonObject payload) {
    public Response(
        String id,
        boolean hasId,
        boolean ok,
        String error,
        String message,
        String event,
        JsonObject payload) {
      this.id = id;
      this.hasId = hasId;
      this.ok = ok;
      this.error = error;
      this.message = message;
      this.event = event;
      this.payload = payload;
      FeatureModule.ensureInitialized();
    }

    public boolean isPushEvent() {
      return this.event != null;
    }

    public String id() {
      return this.id;
    }

    public boolean hasId() {
      return this.hasId;
    }

    public boolean ok() {
      return this.ok;
    }

    public String error() {
      return this.error;
    }

    public String message() {
      return this.message;
    }

    public String event() {
      return this.event;
    }

    public JsonObject payload() {
      return this.payload;
    }
  }
}
