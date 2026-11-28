package water.client.internal;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Base64;
import java.util.List;
import java.util.Locale;
import java.util.Map.Entry;
import java.util.regex.Pattern;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;
import water.client.module.FeatureModule;

public final class ConfigSharing {
  private static final Pattern PATTERN =
      Pattern.compile(
          "token|password|secret|client.?id|webhook|api.?key|credential|server.?address", 2);

  private ConfigSharing() {}

  public static String toUpperCase(String text) {
    String text2 = text.strip().toUpperCase(Locale.ROOT);
    if (!text2.matches("WC-[A-HJ-NP-Z2-9]{12}")) {
      throw new IllegalArgumentException(
          "Enter a code like WC-ABCDEFGH2345 (12 characters after WC-).");
    } else {
      return text2;
    }
  }

  public static JsonObject getStartsWith(String text) throws IOException {
    if (startsWith(text)) {
      return getAddProperty(text);
    }
    var unusedResult1 = "/api/configs/" + toUpperCase(text);
    return getAddPropertyWithString(getString());
  }

  public static boolean startsWith(String text) {
    return text.strip().startsWith("WCS1-");
  }

  public static String getBytes(JsonObject jsonObject) throws IOException {
    byte[] bytes =
        getAddPropertyWithString(jsonObject.toString()).toString().getBytes(StandardCharsets.UTF_8);
    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
    GZIPOutputStream gzipOutputStream = new GZIPOutputStream(byteArrayOutputStream);
    try {
      gzipOutputStream.write(bytes);
    } catch (Throwable failure) {
      try {
        gzipOutputStream.close();
      } catch (Throwable failure2) {
        failure.addSuppressed(failure2);
      }
      throw failure;
    }
    gzipOutputStream.close();
    String text =
        "WCS1-"
            + Base64.getUrlEncoder()
                .withoutPadding()
                .encodeToString(byteArrayOutputStream.toByteArray());
    if (text.length() > 360000) {
      throw new IOException("Config is too large to share.");
    } else {
      return text;
    }
  }

  public static JsonObject getAddProperty(String text) throws IOException {
    text = text.strip();
    if (text.length() <= 360000 && text.startsWith("WCS1-")) {
      try {
        byte[] bytes = Base64.getUrlDecoder().decode(text.substring(5));
        try (GZIPInputStream gzipInputStream =
            new GZIPInputStream(new ByteArrayInputStream(bytes))) {
          byte[] nBytes = gzipInputStream.readNBytes(262145);
          if (nBytes.length > 262144) {
            throw new IOException("Config exceeds 256 KB.");
          } else {
            return getAddPropertyWithString(new String(nBytes, StandardCharsets.UTF_8));
          }
        }
      } catch (IllegalArgumentException failure) {
        throw new IOException("Invalid share code.", failure);
      }
    } else {
      throw new IOException("Invalid share code.");
    }
  }

  public static ConfigSharing.BrowsePage getAsJsonObject(String text, int intValue)
      throws IOException {
    if (text.length() <= 64 && intValue >= 0 && intValue <= 500) {
      try {
        var unusedResult2 =
            "/api/configs?q="
                + URLEncoder.encode(text, StandardCharsets.UTF_8)
                + "&page="
                + intValue
                + "&limit=5";
        JsonObject asJsonObject = JsonParser.parseString(getString()).getAsJsonObject();
        ArrayList arrayList = new ArrayList();
        for (JsonElement jsonElement : asJsonObject.getAsJsonArray("configs")) {
          JsonObject asJsonObject2 = jsonElement.getAsJsonObject();
          String code2 = toUpperCase(asJsonObject2.get("code").getAsString());
          String asString = asJsonObject2.get("name").getAsString();
          if (asString.length() > 24
              || asString.chars().anyMatch(Character::isISOControl)
              || arrayList.size() >= 5) {
            throw new IllegalArgumentException();
          }
          arrayList.add(
              new ConfigSharing.SharedConfig(
                  code2, asString, asJsonObject2.get("createdAt").getAsLong()));
        }
        return new ConfigSharing.BrowsePage(
            List.copyOf(arrayList), asJsonObject.get("hasMore").getAsBoolean());
      } catch (RuntimeException failure) {
        throw new IOException("Invalid catalog response.", failure);
      }
    } else {
      throw new IllegalArgumentException("Invalid search.");
    }
  }

  private static String getString() throws IOException {
    return "";
  }

  public static JsonObject getAddPropertyWithString(String json) {
    if (json.getBytes(StandardCharsets.UTF_8).length > 262144) {
      throw new IllegalArgumentException("Config exceeds 256 KB.");
    }
    int index = 0;
    boolean flag = false;
    boolean flag2 = false;
    for (char character : json.toCharArray()) {
      if (flag) {
        if (flag2) {
          flag2 = false;
        } else if (character == '\\') {
          flag2 = true;
        } else if (character == '"') {
          flag = false;
        }
      } else if (character == '"') {
        flag = true;
      } else if (character == '{' || character == '[') {
        if (++index > 16) {
          throw new IllegalArgumentException("Config too complex.");
        }
      } else if (character == '}' || character == ']') {
        index--;
      }
    }
    JsonObject jsonObject;
    try {
      JsonObject asJsonObject = JsonParser.parseString(json).getAsJsonObject();
      if (!"waterclient-config-v1".equals(asJsonObject.get("format").getAsString())) {
        throw new IllegalArgumentException();
      }
      String asString = asJsonObject.get("name").getAsString();
      if (asString.isBlank()
          || asString.length() > 24
          || asString.chars().anyMatch(Character::isISOControl)) {
        throw new IllegalArgumentException();
      }
      JsonObject asJsonObject2 = asJsonObject.getAsJsonObject("profile");
      if (!asJsonObject2.get("modules").isJsonObject()) {
        throw new IllegalArgumentException();
      }
      JsonObject jsonObject2 = new JsonObject();
      jsonObject2.addProperty("format", "waterclient-config-v1");
      jsonObject2.addProperty("name", asString);
      jsonObject2.add("profile", isJsonObject(asJsonObject2));
      jsonObject2.addProperty("water", getAppend(asJsonObject.get("water").getAsString()));
      jsonObject = jsonObject2;
    } catch (RuntimeException failure) {
      throw new IllegalArgumentException("Invalid WaterClient cloud config.", failure);
    }
    FeatureModule.ensureInitialized();
    return jsonObject;
  }

  private static JsonElement isJsonObject(JsonElement jsonElement) {
    if (jsonElement.isJsonObject()) {
      JsonObject jsonObject = new JsonObject();
      for (Entry entry : jsonElement.getAsJsonObject().entrySet()) {
        if (!PATTERN.matcher((CharSequence) entry.getKey()).find()) {
          String property = (String) entry.getKey();
          Object value = entry.getValue();
          JsonElement jsonElement2 = (JsonElement) value;
          jsonObject.add(property, isJsonObject(jsonElement2));
        }
      }
      return jsonObject;
    } else {
      if (!jsonElement.isJsonArray()) {
        return jsonElement.deepCopy();
      }
      JsonArray jsonArray = new JsonArray();
      for (JsonElement jsonElement3 : jsonElement.getAsJsonArray()) {
        jsonArray.add(isJsonObject(jsonElement3));
      }
      return jsonArray;
    }
  }

  public static String getAppend(String text) {
    text = text.replace("\r\n", "\n");
    if (!text.startsWith("WATER_CONFIG_V2\n")) {
      throw new IllegalArgumentException("Unsupported native config.");
    }
    StringBuilder builder = new StringBuilder("WATER_CONFIG_V2\n");
    for (String text2 : text.split("\n")) {
      if (!text2.isBlank() && !text2.equals("WATER_CONFIG_V2")) {
        String[] textArray = text2.split("\t", -1);
        switch (textArray[0]) {
          case "MODULE":
            if (textArray.length != 5) {
              throw new IllegalArgumentException();
            }
            String text3 = getDecoder(textArray[1]);
            Integer.parseInt(textArray[2]);
            Integer.parseInt(textArray[3]);
            if (!textArray[4].equals("true") && !textArray[4].equals("false")) {
              throw new IllegalArgumentException();
            }
            if (text3.equalsIgnoreCase("Config Share")) {
              continue;
            }
            break;
          case "SETTING":
            if (textArray.length != 4) {
              throw new IllegalArgumentException();
            }
            getDecoder(textArray[1]);
            String text4 = getDecoder(textArray[2]);
            getDecoder(textArray[3]);
            if (PATTERN.matcher(text4).find()) {
              continue;
            }
            break;
          case "HUDPOS":
            if (textArray.length != 4 && textArray.length != 5) {
              throw new IllegalArgumentException();
            }
            for (int index = 2; index < textArray.length; index++) {
              if (!Float.isFinite(Float.parseFloat(textArray[index]))) {
                throw new IllegalArgumentException();
              }
            }
            break;
          case "BLOCKCOLOR":
          case "STORAGECOLOR":
          case "EXTRACOLOR":
            if (textArray.length != 3) {
              throw new IllegalArgumentException();
            }
            getDecoder(textArray[1]);
            String[] textArray2 = textArray[2].split(",");
            if (textArray2.length != 4) {
              throw new IllegalArgumentException();
            }
            for (String text5 : textArray2) {
              int intValue = Integer.parseInt(text5);
              if (intValue < 0 || intValue > 255) {
                throw new IllegalArgumentException();
              }
            }
            break;
          default:
            throw new IllegalArgumentException("Unknown config line.");
        }
        builder.append(text2).append('\n');
      }
    }
    return builder.toString();
  }

  private static String getDecoder(String text) {
    return new String(Base64.getDecoder().decode(text), StandardCharsets.UTF_8);
  }

  public record BrowsePage(List<ConfigSharing.SharedConfig> entries, boolean hasMore) {}

  public record SharedConfig(String code, String name, long createdAt) {}
}
