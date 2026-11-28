package water.client.internal;

import java.io.IOException;
import java.nio.file.CopyOption;
import java.nio.file.FileVisitOption;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.nio.file.attribute.FileAttribute;
import java.util.stream.Stream;

public final class ConfigMigration {
  private ConfigMigration() {}

  public static Path prepare(Path path) {
    Path path2 = path.resolve("waterclient");
    String text = new String(new char[] {'k', 'i', 'm', 'i', 'k', 'o'});
    Path path3 = path.resolve(text);
    LinkOption[] linkOptionArray = new LinkOption[0];
    if (!Files.isDirectory(path3, linkOptionArray)) {
      return path2;
    }
    try {
      FileVisitOption[] fileVisitOptionArray = new FileVisitOption[0];
      try (Stream stream = Files.walk(path3, fileVisitOptionArray)) {
        for (Path path4 :
            (java.lang.Iterable<Path>)
                (java.lang.Iterable<?>)
                    stream
                        .filter(
                            value -> {
                              LinkOption[] linkOptionArray2 = new LinkOption[0];
                              Path path5 = (java.nio.file.Path) value;
                              return Files.isRegularFile(path5, linkOptionArray2);
                            })
                        .toList()) {
          Path path6 = path3.relativize(path4);
          String text2 = path6.getFileName().toString().replace("." + text, ".waterclient");
          Path path7 = path2.resolve(path6).resolveSibling(text2);
          LinkOption[] linkOptionArray3 = new LinkOption[0];
          if (!Files.exists(path7, linkOptionArray3)) {
            Path parent = path7.getParent();
            FileAttribute[] fileAttributeArray = new FileAttribute[0];
            Files.createDirectories(parent, fileAttributeArray);
            parent = path7.getParent();
            FileAttribute[] fileAttributeArray2 = new FileAttribute[0];
            Path tempFile = Files.createTempFile(parent, "migration-", ".tmp", fileAttributeArray2);
            try {
              CopyOption[] copyOptionArray = new CopyOption[] {StandardCopyOption.REPLACE_EXISTING};
              Files.copy(path4, tempFile, copyOptionArray);
              CopyOption[] copyOptionArray2 = new CopyOption[0];
              Files.move(tempFile, path7, copyOptionArray2);
            } finally {
              Files.deleteIfExists(tempFile);
            }
          }
        }
      }
      return path2;
    } catch (IOException failure) {
      throw new IllegalStateException(
          "Cannot import existing Water Client settings; original files remain intact", failure);
    }
  }
}
