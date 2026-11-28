package water.client.internal;

import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public final class SpotifyAuth {
  private static String msdfFont;
  private static final Path get =
      Paths.get(System.getProperty("user.home"), ".water_spotify_token");
  private static volatile String string;
  private static volatile String primaryString;
  private static volatile long timestamp = 0L;
  private static volatile boolean enabled = false;
  private static final ExecutorService EXECUTOR_SERVICE =
      Executors.newSingleThreadExecutor(
          runnable -> {
            Thread thread = new Thread(runnable, "spotify-auth");
            thread.setDaemon(true);
            return thread;
          });

  public static void matches(String text) {
    if (text != null && text.trim().matches("[0-9a-fA-F]{32}")) {
      text = text.trim();
      if (text != null && !text.isBlank() && !text.equals(msdfFont)) {
        msdfFont = text.trim();
        try {
          Path path = get;
          Files.deleteIfExists(path);
        } catch (Exception failure) {
        }
        Object value = null;
        string = (String) value;
        Object value2 = null;
        primaryString = (String) value2;
        timestamp = 0L;
      }
    }
  }

  public static String getMsdfFont() {
    return msdfFont;
  }

  public static boolean isBlank() {
    return !msdfFont.isBlank();
  }

  public static boolean canReadString() {
    if (string != null && System.currentTimeMillis() < timestamp - 30000L) {
      return true;
    }
    readString();
    return string != null && System.currentTimeMillis() < timestamp - 30000L;
  }

  public static String matchesState() {
    if (!canReadString()) {
      return null;
    }
    if (System.currentTimeMillis() > timestamp - 60000L) {
      EXECUTOR_SERVICE.submit(SpotifyAuth::initialize);
    }
    return string;
  }

  public static void startAuth() {
    if (isBlank() && !enabled) {
      enabled = true;
      EXECUTOR_SERVICE.submit(() -> {});
    }
  }

  private static void initialize() {}

  private static void readString() {
    try {
      Path path = get;
      LinkOption[] linkOptionArray = new LinkOption[0];
      if (!Files.exists(path, linkOptionArray)) {
        return;
      }
      Charset UTF_8 = StandardCharsets.UTF_8;
      Path path2 = get;
      String[] textArray = Files.readString(path2, UTF_8).split("\n");
      if (textArray.length >= 3) {
        string = textArray[0].trim();
        primaryString = textArray[1].trim();
        timestamp = Long.parseLong(textArray[2].trim());
        if (System.currentTimeMillis() > timestamp - 30000L && primaryString != null) {}
      }
    } catch (Exception failure) {
    }
  }

  public static boolean isEnabled() {
    return enabled;
  }

  static {
    msdfFont = "";
    Object value = null;
    string = (String) value;
    Object value2 = null;
    primaryString = (String) value2;
  }

  public static void ensureInitialized() {}
}
