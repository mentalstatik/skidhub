package water.client.internal;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

public final class SpotifyApi {
  public static SpotifyApi.Track computeString() {
    SpotifyAuth.ensureInitialized();
    String text = getString();
    if (text.isEmpty()) {
      return null;
    }
    String text2 = text;
    String text3 = "item";
    String text6 = computeString(text, text3, "id");
    text2 = text;
    text3 = "item";
    String text9 = computeString(text, text3, "name");
    String text10 = computeStringForSpotifyApi(text);
    text2 = text;
    text3 = "item";
    String text13 = computeString(text, text3, "uri");
    return text9 == null
        ? null
        : new SpotifyApi.Track(
            text6, text9, text10 != null ? text10 : "", text13 != null ? text13 : "");
  }

  public static List<SpotifyApi.Track> getAddAll(String text) {
    ArrayList arrayList = new ArrayList();
    SpotifyAuth.ensureInitialized();
    String text2 =
        "https://api.spotify.com/v1/playlists/"
            + text
            + "/tracks?limit=50&fields=items(track(id,name,artists,uri)),next";
    while (text2 != null) {
      String text3 = getString();
      arrayList.addAll(computeString(text3));
      String text4 = computeStringAndIndexOf(text3, "next");
      text2 = text4 != null && !text4.equals("null") ? text4 : null;
    }
    return arrayList;
  }

  public static List<SpotifyApi.Track> getAddAll() {
    SpotifyAuth.ensureInitialized();
    String text = getString();
    ArrayList arrayList = new ArrayList();
    String text2 = text;
    String text3 = "currently_playing";
    String text6 = computeString(text, text3, "id");
    text2 = text;
    text3 = "currently_playing";
    String text9 = computeString(text, text3, "name");
    text2 = text;
    String text11 = computeString(text, "currently_playing");
    String text12 = computeStringAndBlank(text11);
    text2 = text;
    text3 = "currently_playing";
    String text15 = computeString(text, text3, "uri");
    if (text9 != null) {
      arrayList.add(
          new SpotifyApi.Track(
              text6, text9, text12 != null ? text12 : "", text15 != null ? text15 : ""));
    }
    text2 = text;
    String text17 = computeStringWithStringString(text, "queue");
    if (text17 != null) {
      arrayList.addAll(computeStringWithString(text17));
    }
    return arrayList;
  }

  public static List<String[]> computeStringAndString() {
    SpotifyAuth.ensureInitialized();
    String text = getString();
    ArrayList arrayList = new ArrayList();
    String text2 = text;
    String text4 = computeStringWithStringString(text, "items");
    if (text4 == null) {
      return arrayList;
    }
    for (String text5 : (java.lang.Iterable<String>) (java.lang.Iterable<?>) isBlank(text4)) {
      text2 = text5;
      String text7 = computeStringAndIndexOf(text5, "id");
      text2 = text5;
      String text9 = computeStringAndIndexOf(text5, "name");
      if (text7 != null && text9 != null) {
        arrayList.add(new String[] {text7, text9});
      }
    }
    return arrayList;
  }

  public static boolean canComputeCount(String text) {
    SpotifyAuth.ensureInitialized();
    String text2 = "{\"uris\":[\"" + text + "\"]}";
    getCount();
    return false;
  }

  public static boolean canComputeCount(String text, String text2) {
    SpotifyAuth.ensureInitialized();
    String text3 = "{\"context_uri\":\"" + text + "\",\"offset\":{\"uri\":\"" + text2 + "\"}}";
    getCount();
    return false;
  }

  public static boolean canComputeCount() {
    SpotifyAuth.ensureInitialized();
    getCount();
    return false;
  }

  public static boolean canComputeCountAndCount() {
    SpotifyAuth.ensureInitialized();
    getCount();
    return false;
  }

  public static boolean canComputeCountAndCountWithStringString() {
    SpotifyAuth.ensureInitialized();
    getCountWithStringString();
    return false;
  }

  public static boolean canComputeCountForSpotifyApi() {
    SpotifyAuth.ensureInitialized();
    getCountWithStringString();
    return false;
  }

  public static JsonObject isBlank() {
    SpotifyAuth.ensureInitialized();
    try {
      String json = getString();
      return json.isBlank() ? null : JsonParser.parseString(json).getAsJsonObject();
    } catch (Exception failure) {
      return null;
    }
  }

  public static boolean canClamp(int intValue) {
    SpotifyAuth.ensureInitialized();
    String text =
        "https://api.spotify.com/v1/me/player/volume?volume_percent="
            + Math.clamp(intValue, 0, 100);
    getCount();
    return false;
  }

  public static Boolean getAsJsonArray(String text) {
    var unusedResult1 =
        "https://api.spotify.com/v1/me/library/contains?uris="
            + URLEncoder.encode(text, StandardCharsets.UTF_8);
    String json = getString();
    try {
      return JsonParser.parseString(json).getAsJsonArray().get(0).getAsBoolean();
    } catch (Exception failure) {
      return null;
    }
  }

  public static boolean canCount(String text, boolean flag) {
    SpotifyAuth.ensureInitialized();
    var unusedResult2 =
        "https://api.spotify.com/v1/me/library?uris="
            + URLEncoder.encode(text, StandardCharsets.UTF_8);
    String text2 = flag ? "PUT" : "DELETE";
    getCount();
    return false;
  }

  private static String getString() {
    return "";
  }

  private static int getCountWithStringString() {
    return getCount();
  }

  private static int getCount() {
    return 0;
  }

  private static List computeString(String text) {
    ArrayList arrayList = new ArrayList();
    SpotifyAuth.ensureInitialized();
    String text2 = text;
    String text4 = computeStringWithStringString(text, "items");
    if (text4 == null) {
      return arrayList;
    }
    for (String text5 : (java.lang.Iterable<String>) (java.lang.Iterable<?>) isBlank(text4)) {
      text2 = text5;
      String text7 = computeString(text5, "track");
      if (text7 != null) {
        text2 = text7;
        String text9 = computeStringAndIndexOf(text7, "id");
        text2 = text7;
        String text11 = computeStringAndIndexOf(text7, "name");
        String text12 = computeStringAndBlank(text7);
        text2 = text7;
        String text14 = computeStringAndIndexOf(text7, "uri");
        if (text11 != null) {
          arrayList.add(
              new SpotifyApi.Track(
                  text9, text11, text12 != null ? text12 : "", text14 != null ? text14 : ""));
        }
      }
    }
    return arrayList;
  }

  private static List computeStringWithString(String text) {
    ArrayList arrayList = new ArrayList();
    SpotifyAuth.ensureInitialized();
    for (String text2 : (java.lang.Iterable<String>) (java.lang.Iterable<?>) isBlank(text)) {
      String text3 = text2;
      String text5 = computeStringAndIndexOf(text2, "id");
      text3 = text2;
      String text7 = computeStringAndIndexOf(text2, "name");
      String text8 = computeStringAndBlank(text2);
      text3 = text2;
      String text10 = computeStringAndIndexOf(text2, "uri");
      if (text7 != null) {
        arrayList.add(
            new SpotifyApi.Track(
                text5, text7, text8 != null ? text8 : "", text10 != null ? text10 : ""));
      }
    }
    return arrayList;
  }

  private static String computeStringForSpotifyApi(String text) {
    SpotifyAuth.ensureInitialized();
    String text2 = text;
    String text4 = computeString(text, "item");
    if (text4 != null) {
      text2 = computeStringAndBlank(text4);
    } else {
      text2 = null;
    }
    return text2;
  }

  private static String computeStringAndBlank(String text) {
    SpotifyAuth.ensureInitialized();
    if (text == null) {
      return null;
    }
    String text2 = text;
    String text4 = computeStringWithStringString(text, "artists");
    if (text4 == null) {
      return null;
    }
    List list = isBlank(text4);
    if (list.isEmpty()) {
      return null;
    }
    text2 = (String) list.get(0);
    return computeStringAndIndexOf(text2, "name");
  }

  private static String computeStringAndIndexOf(String text, String text2) {
    SpotifyAuth.ensureInitialized();
    if (text == null) {
      return null;
    }
    String text3 = "\"" + text2 + "\":";
    int index = text.indexOf(text3);
    if (index < 0) {
      return null;
    }
    index += text3.length();
    while (index < text.length() && text.charAt(index) == ' ') {
      index++;
    }
    if (index >= text.length()) {
      return null;
    }
    if (text.charAt(index) == '"') {
      int index2;
      for (index2 = ++index; index2 < text.length() && text.charAt(index2) != '"'; index2++) {
        if (text.charAt(index2) == '\\') {
          index2++;
        }
      }
      return text.substring(index, Math.min(index2, text.length()));
    } else {
      if (text.charAt(index) == 'n') {
        return null;
      }
      int index3 = index;
      while (index3 < text.length() && ",}]".indexOf(text.charAt(index3)) < 0) {
        index3++;
      }
      return text.substring(index, index3).trim();
    }
  }

  private static String computeString(String text, String text2, String text3) {
    SpotifyAuth.ensureInitialized();
    String text4 = text;
    String text6 = computeString(text, text2);
    if (text6 != null) {
      text4 = text6;
      text4 = computeStringAndIndexOf(text6, text3);
    } else {
      text4 = null;
    }
    return text4;
  }

  private static String computeString(String text, String text2) {
    SpotifyAuth.ensureInitialized();
    if (text == null) {
      return null;
    }
    String text3 = "\"" + text2 + "\":";
    int index = text.indexOf(text3);
    if (index < 0) {
      return null;
    }
    index += text3.length();
    while (index < text.length() && text.charAt(index) == ' ') {
      index++;
    }
    if (index < text.length() && text.charAt(index) == '{') {
      return computeString(text, index, '{', '}');
    } else {
      return null;
    }
  }

  private static String computeStringWithStringString(String text, String text2) {
    SpotifyAuth.ensureInitialized();
    if (text == null) {
      return null;
    }
    String text3 = "\"" + text2 + "\":";
    int index = text.indexOf(text3);
    if (index < 0) {
      return null;
    }
    index += text3.length();
    while (index < text.length() && text.charAt(index) == ' ') {
      index++;
    }
    if (index < text.length() && text.charAt(index) == '[') {
      String text4 = computeString(text, index, '[', ']');
      return text4 != null ? text4.substring(1, text4.length() - 1) : null;
    } else {
      return null;
    }
  }

  private static String computeString(String text, int intValue, char character, char character2) {
    int index = 0;
    int index2 = intValue;
    SpotifyAuth.ensureInitialized();
    boolean flag = false;
    while (index2 < text.length()) {
      char character3 = text.charAt(index2);
      if (character3 == '"' && (index2 == 0 || text.charAt(index2 - 1) != '\\')) {
        flag = !flag;
      }
      if (!flag) {
        if (character3 == character) {
          index++;
        }
        if (character3 == character2) {
          if (--index == 0) {
            return text.substring(intValue, index2 + 1);
          }
        }
      }
      index2++;
    }
    return null;
  }

  private static List isBlank(String text) {
    SpotifyAuth.ensureInitialized();
    ArrayList arrayList = new ArrayList();
    if (text != null && !text.isBlank()) {
      int index = 0;
      int intValue = -1;
      boolean flag = false;
      for (int index2 = 0; index2 < text.length(); index2++) {
        char character = text.charAt(index2);
        if (character == '"' && (index2 == 0 || text.charAt(index2 - 1) != '\\')) {
          flag = !flag;
        }
        if (!flag) {
          if (character == '{') {
            if (index++ == 0) {
              intValue = index2;
            }
          } else if (character == '}') {
            if (--index == 0 && intValue >= 0) {
              arrayList.add(text.substring(intValue, index2 + 1));
              intValue = -1;
            }
          }
        }
      }
      return arrayList;
    } else {
      return arrayList;
    }
  }

  public static final class Track {
    public final String string;
    public final String primaryString;
    public final String secondaryString;
    public final String tertiaryString;
    private static final String elementCodec = " - ";

    public Track(
        String string2, String primaryString2, String secondaryString2, String tertiaryString2) {
      this.string = string2;
      this.primaryString = primaryString2;
      this.secondaryString = secondaryString2;
      this.tertiaryString = tertiaryString2;
    }

    public String getString() {
      SpotifyAuth.ensureInitialized();
      return this.secondaryString.isEmpty()
          ? this.primaryString
          : this.secondaryString + elementCodec + this.primaryString;
    }
  }
}
