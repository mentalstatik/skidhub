package water.client.internal;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.nio.file.CopyOption;
import java.nio.file.FileVisitOption;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.OpenOption;
import java.nio.file.Path;
import java.nio.file.attribute.FileAttribute;
import java.util.Map;
import java.util.stream.Stream;
import net.fabricmc.loader.api.FabricLoader;

public final class RepositoryStorage {
  private static final Gson gson = new GsonBuilder().setPrettyPrinting().create();
  private static final Path get =
      ConfigMigration.prepare(FabricLoader.getInstance().getGameDir()).resolve("configs");
  private static final Path PATH = get.resolve("system");
  private static final Path primaryPATH =
      FabricLoader.getInstance().getGameDir().resolve("waterclient");
  private static final Map<String, String> STRINGS_BY_STRING = Map.of("waypoints", "way");

  private RepositoryStorage() {}

  private static String getOrDefault(String text) {
    return STRINGS_BY_STRING.getOrDefault(text, text);
  }

  private static Path resolve(String text) {
    return PATH.resolve(getOrDefault(text) + ".waterclient");
  }

  public static JsonObject getAsJsonObject(String text) {
    Path path = resolve(text);
    LinkOption[] linkOptionArray = new LinkOption[0];
    Path path2 = path;
    if (!Files.exists(path2, linkOptionArray)) {
      Path path3 = resolveForPATH(text);
      LinkOption[] linkOptionArray2 = new LinkOption[0];
      if (Files.exists(path3, linkOptionArray2)) {
        path = path3;
      } else {
        Path path4 = getOrDefaultForPrimaryPATH(text);
        LinkOption[] linkOptionArray3 = new LinkOption[0];
        if (!Files.exists(path4, linkOptionArray3)) {
          return new JsonObject();
        }
        path = path4;
      }
    }
    try {
      Path path5 = path;
      try (BufferedReader reader = Files.newBufferedReader(path5)) {
        return JsonParser.parseReader(reader).getAsJsonObject();
      }
    } catch (Exception failure) {
      ClientLog.logger.error("[RepositoryStorage] Failed to read {}", text, failure);
      return new JsonObject();
    }
  }

  public static Path getPATH() {
    return PATH;
  }

  public static void createDirectories(String text, JsonObject jsonElement) {
    try {
      Path path = PATH;
      FileAttribute[] fileAttributeArray = new FileAttribute[0];
      Files.createDirectories(path, fileAttributeArray);
      Path path2 = resolve(text);
      OpenOption[] openOptionArray = new OpenOption[0];
      try (BufferedWriter writer = Files.newBufferedWriter(path2, openOptionArray)) {
        gson.toJson(jsonElement, writer);
      }
    } catch (Exception failure) {
      ClientLog.logger.error("[RepositoryStorage] Failed to write {}", text, failure);
    }
  }

  public static Path getGet() {
    return get;
  }

  public static void migratePreviousFormat() {
    Path path = get;
    LinkOption[] linkOptionArray = new LinkOption[0];
    Path path2 = path;
    if (Files.exists(path2, linkOptionArray)) {
      try {
        path = get;
        FileVisitOption[] fileVisitOptionArray = new FileVisitOption[0];
        Path path3 = path;
        try (Stream<Path> stream = Files.walk(path3, fileVisitOptionArray)) {
          stream
              .filter(
                  path4 -> {
                    LinkOption[] linkOptionArray2 = new LinkOption[0];
                    return Files.isRegularFile(path4, linkOptionArray2);
                  })
              .filter(path5 -> path5.getFileName().toString().endsWith(".tria"))
              .forEach(RepositoryStorage::getFileName);
        }
      } catch (Exception failure) {
        ClientLog.logger.error("[RepositoryStorage] Failed to migrate .tria configs", failure);
      }
    }
  }

  public static void getAsJsonObject(String text, JsonObject jsonElement) {
    Path path = resolve(text);
    LinkOption[] linkOptionArray = new LinkOption[0];
    if (!Files.exists(path, linkOptionArray)) {
      JsonObject jsonObject = getAsJsonObject(text);
      createDirectories(text, jsonObject.isEmpty() ? jsonElement : jsonObject);
    }
  }

  private static void getFileName(Path path) {
    String text = path.getFileName().toString();
    Path path2 =
        path.resolveSibling(text.substring(0, text.length() - ".tria".length()) + ".waterclient");
    LinkOption[] linkOptionArray = new LinkOption[0];
    if (!Files.exists(path2, linkOptionArray)) {
      try {
        CopyOption[] copyOptionArray = new CopyOption[0];
        Files.move(path, path2, copyOptionArray);
      } catch (Exception failure) {
        ClientLog.logger.warn("[RepositoryStorage] Failed to migrate {}", path, failure);
      }
    }
  }

  private static Path resolveForPATH(String text) {
    return PATH.resolve(getOrDefault(text) + ".tria");
  }

  private static Path getOrDefaultForPrimaryPATH(String text) {
    String text2 = getOrDefault(text);
    Path path = primaryPATH.resolve(text2 + ".json");
    LinkOption[] linkOptionArray = new LinkOption[0];
    return Files.exists(path, linkOptionArray) ? path : primaryPATH.resolve(text + ".json");
  }
}
