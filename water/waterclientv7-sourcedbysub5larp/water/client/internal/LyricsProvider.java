package water.client.internal;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.net.URLEncoder;
import java.net.http.HttpClient;
import java.nio.charset.StandardCharsets;
import java.text.Normalizer;
import java.text.Normalizer.Form;
import java.time.Duration;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CompletionException;
import java.util.concurrent.ConcurrentHashMap;
import java.util.regex.Pattern;
import water.client.module.FeatureModule;

public final class LyricsProvider {
  private static final LyricsProvider.Lyrics lyrics =
      new LyricsProvider.Lyrics(List.of(), List.of(), 0.0, false, false);
  private static final Pattern PATTERN =
      Pattern.compile(
          "(?iu)(?:\\s*[-–—]\\s*|\\s*[\\[(])(?:super\\s+|ultra\\s+)?(?:slowed(?:\\s*(?:down|[+&]\\s*reverb))?|sped\\s*up|speed\\s*up|nightcore|reverb)(?:\\s+version)?[\\])]?$");
  private static final HttpClient HTTP_CLIENT =
      HttpClient.newBuilder().connectTimeout(Duration.ofSeconds(8L)).build();
  private static final Map<String, LyricsProvider.CachedLyrics> CACHED_LYRICSS_BY_STRING =
      Collections.synchronizedMap(new LinkedHashMap<>());
  private static final Map<String, CompletableFuture<LyricsProvider.Lyrics>> LYRICSS_BY_STRING =
      new ConcurrentHashMap<>();

  private LyricsProvider() {}

  public static CompletableFuture<List<LyricLine>> fetchLyricsAsync(String text, String text2) {
    return fetchHudLyricsAsync(text, text2, 0L)
        .thenApply(LyricsProvider.Lyrics::synced)
        .exceptionally(throwable -> List.of());
  }

  public static CompletableFuture<LyricsProvider.Lyrics> fetchHudLyricsAsync(
      String text, String text2, long longValue) {
    if (text != null && !text.isBlank()) {
      String text3 = text2 == null ? "" : text2;
      String text4 = text + "\n" + text3 + "\n" + Math.round(longValue / 1000.0);
      LyricsProvider.CachedLyrics cachedLyrics = CACHED_LYRICSS_BY_STRING.get(text4);
      if (cachedLyrics != null) {
        if (cachedLyrics.expires > System.currentTimeMillis()) {
          return CompletableFuture.completedFuture(cachedLyrics.lyrics);
        }
      }
      long longValue2 = longValue;
      String text5 = text;
      var ifAbsent =
          LYRICSS_BY_STRING.computeIfAbsent(
              text4,
              text6 -> {
                var completableFuture =
                    CompletableFuture.supplyAsync(
                        () -> {
                          try {
                            double doubleValue = longValue2 / 1000.0;
                            return isBlank(text5, text3);
                          } catch (Exception failure) {
                            throw new CompletionException(failure);
                          }
                        });
                String text7 = text6;
                completableFuture.thenAccept(
                    var1xx -> {
                      synchronized (CACHED_LYRICSS_BY_STRING) {
                        if (CACHED_LYRICSS_BY_STRING.size() >= 64) {
                          CACHED_LYRICSS_BY_STRING.remove(
                              CACHED_LYRICSS_BY_STRING.keySet().iterator().next());
                        }
                        CACHED_LYRICSS_BY_STRING.put(
                            text7,
                            new LyricsProvider.CachedLyrics(
                                var1xx,
                                System.currentTimeMillis()
                                    + (var1xx.available() ? 3600000 : 60000)));
                      }
                    });
                return completableFuture;
              });
      return ifAbsent.whenComplete((lyrics2, throwable) -> LYRICSS_BY_STRING.remove(text4));
    } else {
      return CompletableFuture.completedFuture(lyrics);
    }
  }

  static String isBlank(String text) {
    String text2 = text.strip();
    String text3;
    do {
      text3 = text2;
      text2 = PATTERN.matcher(text2).replaceFirst("").strip();
      text2 =
          text2
              .replaceFirst(
                  "(?iu)\\s*[\\[(](?:feat\\.?|ft\\.?|featuring)\\s+[^\\])]+[\\])]\\s*$", "")
              .strip();
      text2 = text2.replaceFirst("(?iu)\\s+(?:feat\\.?|ft\\.?|featuring)\\s+.+$", "").strip();
      text2 =
          text2
              .replaceFirst(
                  "(?iu)(?:\\s*[-–—]\\s*|\\s*[\\[(])(?:(?:19|20)\\d{2}\\s+)?remaster(?:ed)?(?:\\s+(?:19|20)\\d{2})?[\\])]?$",
                  "")
              .strip();
      text2 =
          text2
              .replaceFirst(
                  "(?iu)\\s*[\\[(](?:explicit|clean|official\\s+(?:audio|video)|lyrics?)[\\])]$",
                  "")
              .strip();
    } while (!text2.equals(text3));
    return text2.isBlank() ? text.strip() : text2;
  }

  private static String strip(String text) {
    return text
        .split("(?iu)\\s*(?:[,;、]|\\s[&×]\\s|\\s(?:feat\\.?|ft\\.?|featuring|and|x)\\s)\\s*", 2)[0]
        .strip();
  }

  private static String replaceAll(String text) {
    return Normalizer.normalize(text, Form.NFKC)
        .toLowerCase(Locale.ROOT)
        .replaceAll("[^\\p{L}\\p{N}]", "");
  }

  private static String has(JsonObject jsonObject, String memberName) {
    return jsonObject.has(memberName) && !jsonObject.get(memberName).isJsonNull()
        ? jsonObject.get(memberName).getAsString()
        : "";
  }

  static LyricsProvider.Lyrics decode(JsonObject jsonObject) {
    JsonObject jsonObject2 = jsonObject;
    var blank = LrcParser.isBlank(has(jsonObject, "syncedLyrics"));
    jsonObject2 = jsonObject;
    JsonObject jsonObject4 = jsonObject;
    var plain2 =
        has(jsonObject4, "plainLyrics")
            .lines()
            .map(String::strip)
            .filter(text -> !text.isBlank())
            .toList();
    double duration2 =
        jsonObject.has("duration") && !jsonObject.get("duration").isJsonNull()
            ? jsonObject.get("duration").getAsDouble()
            : 0.0;
    boolean instrumental2 =
        jsonObject.has("instrumental")
            && !jsonObject.get("instrumental").isJsonNull()
            && jsonObject.get("instrumental").getAsBoolean();
    LyricsProvider.Lyrics lyrics2 =
        new LyricsProvider.Lyrics(blank, plain2, duration2, false, instrumental2);
    FeatureModule.ensureInitialized();
    return lyrics2;
  }

  private static LyricsProvider.Lyrics isBlank(String text, String text2) throws Exception {
    Exception exception = null;
    try {
      String text3 = encode(text);
      var unusedResult1 = "get?track_name=" + text3 + "&artist_name=" + encode(text2);
      getJsonElement();
    } catch (Exception failure) {
      exception = failure;
    }
    String text4 = isBlank(text);
    LinkedHashSet linkedHashSet = new LinkedHashSet();
    linkedHashSet.add(text4 + " " + text2);
    linkedHashSet.add(text4 + " " + strip(text2));
    linkedHashSet.add(text4);
    boolean flag = !PATTERN.matcher(text.strip()).replaceFirst("").equals(text.strip());
    for (String text5 : (java.lang.Iterable<String>) (java.lang.Iterable<?>) linkedHashSet) {
      try {
        String text6 = text5.strip();
        var unusedResult2 = "search?q=" + encode(text6);
        getJsonElement();
        LyricsProvider.Lyrics lyrics2 = getLyrics();
        if (lyrics2.available()) {
          return lyrics2;
        }
        if (flag && text5.equals(text4)) {
          lyrics2 = getLyrics();
          if (lyrics2.available()) {
            return lyrics2;
          }
        }
      } catch (Exception failure2) {
        exception = failure2;
      }
    }
    if (exception != null) {
      throw exception;
    } else {
      return lyrics;
    }
  }

  static LyricsProvider.Lyrics getLyrics() {
    return lyrics;
  }

  private static String encode(String text) {
    return URLEncoder.encode(text, StandardCharsets.UTF_8);
  }

  private static JsonElement getJsonElement() throws Exception {
    return null;
  }

  private record CachedLyrics(LyricsProvider.Lyrics lyrics, long expires) {
    public LyricsProvider.Lyrics lyrics() {
      return this.lyrics;
    }

    public long expires() {
      return this.expires;
    }
  }

  public record Lyrics(
      List<LyricLine> synced,
      List<String> plain,
      double duration,
      boolean approximate,
      boolean instrumental) {
    public boolean available() {
      if (this.synced.isEmpty()) {
        if (this.plain.isEmpty()) {
          if (!this.instrumental) {
            return false;
          }
        }
      }
      return true;
    }

    public List<LyricLine> synced() {
      return this.synced;
    }

    public List<String> plain() {
      return this.plain;
    }

    public double duration() {
      return this.duration;
    }

    public boolean approximate() {
      return this.approximate;
    }

    public boolean instrumental() {
      return this.instrumental;
    }
  }
}
