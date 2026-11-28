package water.client.internal;

import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.OpenOption;
import java.nio.file.Path;
import java.nio.file.attribute.FileAttribute;
import java.util.ArrayList;
import java.util.List;
import net.fabricmc.loader.api.FabricLoader;

public final class CommandHistory {
  private static final Path get =
      FabricLoader.getInstance().getGameDir().resolve("waterclient").resolve("command-history.txt");
  private static final List<String> STRINGS = new ArrayList<>();
  private static boolean enabled;
  public static volatile boolean primaryEnabled;

  private CommandHistory() {}

  private static synchronized void readAllLines() {
    if (!enabled) {
      enabled = true;
      try {
        Path path = get;
        LinkOption[] linkOptionArray = new LinkOption[0];
        if (Files.exists(path, linkOptionArray)) {
          Charset UTF_8 = StandardCharsets.UTF_8;
          Path path2 = get;
          for (String text : Files.readAllLines(path2, UTF_8)) {
            if (text != null && !text.isBlank()) {
              STRINGS.add(text);
            }
          }
        }
      } catch (IOException failure) {
      }
    }
  }

  public static synchronized void readAllLines(String text) {
    if (text != null) {
      String text2 = text.strip();
      if (!text2.isEmpty()) {
        readAllLines();
        if (STRINGS.isEmpty() || !STRINGS.get(STRINGS.size() - 1).equals(text2)) {
          STRINGS.add(text2);
          while (STRINGS.size() > 200) {
            STRINGS.remove(0);
          }
          getParent();
        }
      }
    }
  }

  private static void getParent() {
    try {
      if (get.getParent() != null) {
        Path parent = get.getParent();
        FileAttribute[] fileAttributeArray = new FileAttribute[0];
        Files.createDirectories(parent, fileAttributeArray);
      }
      Path path = get;
      var list = STRINGS;
      Charset UTF_8 = StandardCharsets.UTF_8;
      OpenOption[] openOptionArray = new OpenOption[0];
      Files.write(path, list, UTF_8, openOptionArray);
    } catch (IOException failure) {
    }
  }

  public static synchronized List<String> readAllLinesForCommandHistory() {
    readAllLines();
    return new ArrayList<>(STRINGS);
  }
}
