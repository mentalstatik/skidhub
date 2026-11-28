package com.nexonclient.media;

import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.net.URI;
import java.net.URLEncoder;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse.BodyHandlers;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.util.concurrent.CompletableFuture;

public final class MediaLookup {
   private static final HttpClient HTTP = HttpClient.newBuilder().connectTimeout(Duration.ofSeconds(6L)).build();
   private static final Gson GSON = new Gson();

   private MediaLookup() {
   }

   public static CompletableFuture<byte[]> cover(String title, String artist) {
      String term = enc((artist + " " + cleanTitle(title)).trim());
      return getString("https://itunes.apple.com/search?media=music&entity=song&limit=1&term=" + term).thenCompose(body -> {
         String art = null;

         try {
            JsonArray results = GSON.fromJson(body, JsonObject.class).getAsJsonArray("results");
            if (results != null && !results.isEmpty()) {
               art = str(results.get(0).getAsJsonObject(), "artworkUrl100").replace("100x100", "300x300");
            }
         } catch (RuntimeException var4) {
         }

         return art != null && !art.isEmpty() ? getBytes(art) : deezerCover(term);
      }).exceptionallyCompose(t -> deezerCover(term));
   }

   private static CompletableFuture<byte[]> deezerCover(String term) {
      return getString("https://api.deezer.com/search?limit=1&q=" + term).thenCompose(body -> {
         try {
            JsonArray data = GSON.fromJson(body, JsonObject.class).getAsJsonArray("data");
            String art;
            if (data != null && !data.isEmpty() && !(art = str(data.get(0).getAsJsonObject().getAsJsonObject("album"), "cover_medium")).isEmpty()) {
               return getBytes(art);
            }
         } catch (RuntimeException var3) {
         }

         return CompletableFuture.completedFuture(null);
      });
   }

   public static CompletableFuture<String> syncedLyrics(String title, String artist, String album, long durationMs) {
      long secs = durationMs > 0L ? Math.round(durationMs / 1000.0) : 0L;
      String clean = cleanTitle(title);
      String main = mainArtist(artist);
      String exact = "https://lrclib.net/api/get?track_name="
         + enc(title)
         + "&artist_name="
         + enc(artist)
         + (album.isBlank() ? "" : "&album_name=" + enc(album))
         + (secs > 0L ? "&duration=" + secs : "");
      String noAlbum = "https://lrclib.net/api/get?track_name=" + enc(clean) + "&artist_name=" + enc(main) + (secs > 0L ? "&duration=" + secs : "");
      String search = "https://lrclib.net/api/search?track_name=" + enc(clean) + "&artist_name=" + enc(main);
      String loose = "https://lrclib.net/api/search?q=" + enc((main + " " + clean).trim());
      return getString(exact)
         .thenApply(MediaLookup::synced)
         .thenCompose(s -> !s.isEmpty() ? done(s) : getString(noAlbum).thenApply(MediaLookup::synced))
         .thenCompose(s -> !s.isEmpty() ? done(s) : getString(search).thenApply(b -> best(b, secs)))
         .thenCompose(s -> !s.isEmpty() ? done(s) : getString(loose).thenApply(b -> best(b, secs)))
         .exceptionally(t -> "");
   }

   private static CompletableFuture<String> done(String s) {
      return CompletableFuture.completedFuture(s);
   }

   private static String synced(String body) {
      try {
         return str(GSON.fromJson(body, JsonObject.class), "syncedLyrics");
      } catch (RuntimeException var2) {
         return "";
      }
   }

   private static String best(String body, long secs) {
      try {
         JsonArray arr = GSON.fromJson(body, JsonArray.class);
         if (arr == null) {
            return "";
         } else {
            String pick = "";
            double bestDiff = Double.MAX_VALUE;

            for (JsonElement e : arr) {
               JsonObject o = e.getAsJsonObject();
               String lrc = str(o, "syncedLyrics");
               if (!lrc.isEmpty()) {
                  double d = o.has("duration") && !o.get("duration").isJsonNull() ? o.get("duration").getAsDouble() : 0.0;
                  double diff = secs > 0L && d > 0.0 ? Math.abs(d - secs) : 0.0;
                  if ((secs <= 0L || !(d > 0.0) || !(diff > 6.0)) && diff < bestDiff) {
                     bestDiff = diff;
                     pick = lrc;
                  }
               }
            }

            return pick;
         }
      } catch (RuntimeException var15) {
         return "";
      }
   }

   static String cleanTitle(String t) {
      String c = t.replaceAll("\\s+-\\s+.*$|\\s*[(\\[].*$", "").trim();
      return c.isEmpty() ? t : c;
   }

   static String mainArtist(String a) {
      String c = a.split("(?i)\\s*(,|&|;|/|\\bfeat\\.?|\\bft\\.?|\\bx\\b|\\bwith\\b)\\s*")[0].trim();
      return c.isEmpty() ? a : c;
   }

   private static CompletableFuture<String> getString(String url) {
      return HTTP.sendAsync(request(url), BodyHandlers.ofString(StandardCharsets.UTF_8))
         .thenApply(r -> r.statusCode() == 200 ? r.body() : "")
         .exceptionally(t -> "");
   }

   private static CompletableFuture<byte[]> getBytes(String url) {
      return HTTP.sendAsync(request(url), BodyHandlers.ofByteArray()).thenApply(r -> r.statusCode() == 200 ? r.body() : null);
   }

   private static HttpRequest request(String url) {
      return HttpRequest.newBuilder(URI.create(url)).timeout(Duration.ofSeconds(10L)).header("User-Agent", "NexonClient (Minecraft mod)").GET().build();
   }

   private static String str(JsonObject o, String k) {
      return o != null && o.has(k) && !o.get(k).isJsonNull() ? o.get(k).getAsString() : "";
   }

   private static String enc(String s) {
      return URLEncoder.encode(s, StandardCharsets.UTF_8);
   }
}
