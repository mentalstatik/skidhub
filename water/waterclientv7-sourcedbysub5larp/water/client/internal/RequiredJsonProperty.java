package water.client.internal;

import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;

public final class RequiredJsonProperty {
  private static final String elementCodec = "Missing property: ";

  public static <T> T fromJson(Gson gson, JsonElement json, Class<T> classOfT) {
    return gson.fromJson(json, classOfT);
  }

  public static int has(JsonObject jsonObject, String memberName) {
    if (!jsonObject.has(memberName)) {
      throw new IllegalArgumentException(elementCodec + memberName);
    } else {
      return jsonObject.get(memberName).getAsInt();
    }
  }
}
