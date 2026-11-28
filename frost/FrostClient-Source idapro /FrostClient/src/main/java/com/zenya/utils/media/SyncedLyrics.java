package com.zenya.utils.media;

import com.google.gson.JsonParser;
import java.net.URI;
import java.net.URLEncoder;
import java.net.http.*;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.util.*;
import java.util.concurrent.*;
import java.util.regex.*;

/** Optional LRCLIB lookup. Network and parsing never run on the render thread. */
public final class SyncedLyrics implements AutoCloseable {
  public record Line(long time, String text) {}

  public record Track(String key, List<Line> lines, String status) {
    public int indexAt(long position) {
      int low = 0, high = lines.size() - 1, result = -1;
      while (low <= high) {
        int mid = (low + high) >>> 1;
        if (lines.get(mid).time <= position) {
          result = mid;
          low = mid + 1;
        } else high = mid - 1;
      }
      return result;
    }
  }

  private static final Pattern TIME = Pattern.compile("\\[(\\d+):(\\d{2})(?:[.:](\\d{1,3}))?]");
  private static final Pattern OFFSET =
      Pattern.compile("\\[offset:([+-]?\\d+)]", Pattern.CASE_INSENSITIVE);
  private final ExecutorService worker =
      Executors.newSingleThreadExecutor(
          r -> {
            Thread t = new Thread(r, "Frost synced lyrics");
            t.setDaemon(true);
            return t;
          });
  private final HttpClient http =
      HttpClient.newBuilder().connectTimeout(Duration.ofSeconds(4)).build();
  private final Map<String, Track> cache = new LinkedHashMap<>();
  private volatile Track track = new Track("", List.of(), "");
  private volatile String desired = "";
  private volatile boolean busy, closed;

  public Track current() {
    return track;
  }

  public void request(String title, String artist, long duration) {
    String key = title + "\n" + artist + "\n" + duration / 1000;
    if (title.isBlank() || artist.isBlank() || duration <= 0) {
      desired = "";
      track = new Track("", List.of(), "No track playing");
      return;
    }
    desired = key;
    if (closed) return;
    if (busy) {
      if (!track.key.equals(key)) track = new Track("", List.of(), "Loading lyrics…");
      return;
    }
    if (track.key.equals(key)) return;
    track = new Track(key, List.of(), "Loading lyrics…");
    busy = true;
    worker.execute(
        () -> {
          Track result;
          try {
            result = cache.get(key);
            if (result == null) {
              String url =
                  "https://lrclib.net/api/get?track_name="
                      + encode(title)
                      + "&artist_name="
                      + encode(artist)
                      + "&duration="
                      + duration / 1000;
              var req =
                  HttpRequest.newBuilder(URI.create(url))
                      .timeout(Duration.ofSeconds(6))
                      .header("User-Agent", "FrostClient/2.0 (optional synced lyrics)")
                      .GET()
                      .build();
              var response = http.send(req, HttpResponse.BodyHandlers.ofInputStream());
              try (var body = response.body()) {
                byte[] bytes = body.readNBytes(1_000_001);
                if (response.statusCode() != 200 || bytes.length > 1_000_000)
                  result = search(key, title, artist);
                else {
                  var json =
                      JsonParser.parseString(new String(bytes, StandardCharsets.UTF_8))
                          .getAsJsonObject();
                  String lrc =
                      json.has("syncedLyrics") && !json.get("syncedLyrics").isJsonNull()
                          ? json.get("syncedLyrics").getAsString()
                          : "";
                  List<Line> lines = parse(lrc);
                  result = lines.isEmpty() ? search(key, title, artist) : new Track(key, lines, "");
                }
              }
              if (cache.size() >= 32) cache.remove(cache.keySet().iterator().next());
              cache.put(key, result);
            }
          } catch (Exception e) {
            result = new Track(key, List.of(), "Lyrics connection unavailable");
          }
          if (!closed && desired.equals(key)) track = result;
          busy = false;
        });
  }

  public static List<Line> parse(String lrc) {
    long offset = 0;
    Matcher om = OFFSET.matcher(lrc);
    if (om.find())
      try {
        offset = Long.parseLong(om.group(1));
      } catch (NumberFormatException ignored) {
      }
    List<Line> lines = new ArrayList<>();
    for (String row : lrc.split("\\R")) {
      Matcher m = TIME.matcher(row);
      List<Long> times = new ArrayList<>();
      int end = 0;
      while (m.find()) {
        try {
          String fraction = m.group(3);
          long ms = fraction == null ? 0 : Long.parseLong((fraction + "000").substring(0, 3));
          times.add(
              Math.max(
                  0,
                  Long.parseLong(m.group(1)) * 60000
                      + Long.parseLong(m.group(2)) * 1000
                      + ms
                      - offset));
          end = m.end();
        } catch (NumberFormatException ignored) {
        }
      }
      String text = row.substring(end).trim();
      for (long time : times) lines.add(new Line(time, text));
    }
    lines.sort(Comparator.comparingLong(Line::time));
    return List.copyOf(lines);
  }

  private static String encode(String s) {
    return URLEncoder.encode(s, StandardCharsets.UTF_8);
  }

  /** Fuzzy fallback for Spotify titles whose reported duration or suffix differs from LRCLIB. */
  private Track search(String key, String title, String artist) {
    try {
      String url = "https://lrclib.net/api/search?track_name=" + encode(title)
          + "&artist_name=" + encode(artist);
      var request = HttpRequest.newBuilder(URI.create(url)).timeout(Duration.ofSeconds(6))
          .header("User-Agent", "FrostClient/2.0 (optional synced lyrics)").GET().build();
      var response = http.send(request, HttpResponse.BodyHandlers.ofInputStream());
      try (var body = response.body()) {
        byte[] bytes = body.readNBytes(1_000_001);
        if (response.statusCode() != 200 || bytes.length > 1_000_000)
          return new Track(key, List.of(), "Synced lyrics unavailable");
        var array = JsonParser.parseString(new String(bytes, StandardCharsets.UTF_8)).getAsJsonArray();
        for (var element : array) {
          var object = element.getAsJsonObject();
          if (!object.has("syncedLyrics") || object.get("syncedLyrics").isJsonNull()) continue;
          List<Line> lines = parse(object.get("syncedLyrics").getAsString());
          if (!lines.isEmpty()) return new Track(key, lines, "");
        }
      }
    } catch (Exception ignored) {
    }
    return new Track(key, List.of(), "Synced lyrics unavailable");
  }

  public void close() {
    closed = true;
    desired = "";
    worker.shutdownNow();
    http.shutdownNow();
  }
}
