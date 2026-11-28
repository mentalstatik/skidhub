package water.client.internal;

import java.io.IOException;
import java.nio.channels.FileChannel;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.nio.file.AtomicMoveNotSupportedException;
import java.nio.file.CopyOption;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.OpenOption;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.nio.file.StandardOpenOption;
import java.util.function.Predicate;
import water.client.module.FeatureModule;

public final class AtomicConfigFiles {
  private AtomicConfigFiles() {}

  public static Path resolveSibling(Path path) {
    return path.resolveSibling(path.getFileName() + ".bak");
  }

  public static boolean matchesPath(Path get) {
    LinkOption[] linkOptionArray = new LinkOption[0];
    if (!Files.exists(get, linkOptionArray)) {
      Path path = resolveSibling(get);
      LinkOption[] linkOptionArray2 = new LinkOption[0];
      if (!Files.exists(path, linkOptionArray2)) {
        return false;
      }
    }
    return true;
  }

  public static String readString(Path root, Predicate<String> predicate) throws IOException {
    IOException ioException = null;
    Path[] pathArray = new Path[] {root, resolveSibling(root)};
    for (int index = 0; index < 2; index++) {
      Path path = pathArray[index];
      LinkOption[] linkOptionArray = new LinkOption[0];
      if (Files.exists(path, linkOptionArray)) {
        try {
          Charset UTF_8 = StandardCharsets.UTF_8;
          String string = Files.readString(path, UTF_8);
          if (predicate.test(string)) {
            return string;
          }
          ioException = new IOException("Invalid config: " + path);
        } catch (IOException | RuntimeException failure) {
          ioException = new IOException("Could not read config: " + path, failure);
        }
      }
    }
    throw ioException == null ? new IOException("Missing config: " + root) : ioException;
  }

  public static void readString(Path path, Path get, Predicate<String> predicate)
      throws IOException {
    Charset UTF_8 = StandardCharsets.UTF_8;
    String string = Files.readString(path, UTF_8);
    if (!predicate.test(string)) {
      throw new IOException("Refusing incomplete config: " + path);
    }
    try (FileChannel fileChannel = FileChannel.open(path, StandardOpenOption.WRITE)) {
      fileChannel.force(true);
    }
    LinkOption[] linkOptionArray = new LinkOption[0];
    if (Files.exists(get, linkOptionArray)) {
      String text = null;
      try {
        Charset UTF_82 = StandardCharsets.UTF_8;
        text = Files.readString(get, UTF_82);
      } catch (IOException failure) {
      }
      if (text != null && predicate.test(text)) {
        Path path2 = get.resolveSibling(get.getFileName() + ".bak.tmp");
        Charset UTF_83 = StandardCharsets.UTF_8;
        OpenOption[] openOptionArray = new OpenOption[0];
        Files.writeString(path2, text, UTF_83, openOptionArray);
        Path path3 = resolveSibling(get);
        applyAtomicConfigFiles(path2, path3);
      }
    }
    Path path4 = path;
    applyAtomicConfigFiles(path, get);
    path4 = resolveSibling(get);
    LinkOption[] linkOptionArray2 = new LinkOption[0];
    Path path6 = path4;
    if (!Files.exists(path6, linkOptionArray2)) {
      Path path7 = resolveSibling(get);
      CopyOption[] copyOptionArray = new CopyOption[0];
      Files.copy(get, path7, copyOptionArray);
    }
    FeatureModule.ensureInitialized();
  }

  private static void applyAtomicConfigFiles(Path path, Path path2) throws IOException {
    try {
      CopyOption[] copyOptionArray =
          new CopyOption[] {StandardCopyOption.REPLACE_EXISTING, StandardCopyOption.ATOMIC_MOVE};
      Files.move(path, path2, copyOptionArray);
    } catch (AtomicMoveNotSupportedException failure) {
      CopyOption[] copyOptionArray2 = new CopyOption[] {StandardCopyOption.REPLACE_EXISTING};
      Files.move(path, path2, copyOptionArray2);
    }
  }
}
