package water.client.internal;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Properties;
import net.fabricmc.loader.api.FabricLoader;

public final class ScannerBudget {
  private static final long TIMESTAMP;
  private static final int COUNT;

  private ScannerBudget() {}

  private static double getProperty(
      Properties properties,
      String text,
      double doubleValue,
      double doubleValue2,
      double doubleValue3) {
    try {
      double doubleValue4 = Double.parseDouble(properties.getProperty(text, ""));
      return Double.isFinite(doubleValue4)
          ? Math.clamp(doubleValue4, doubleValue2, doubleValue3)
          : doubleValue;
    } catch (NumberFormatException failure) {
      return doubleValue;
    }
  }

  public static long getTimestamp() {
    return System.nanoTime() + TIMESTAMP;
  }

  public static int getCOUNT() {
    return COUNT;
  }

  static {
    Properties properties = new Properties();
    Path path = FabricLoader.getInstance().getConfigDir().resolve("waterclient-native.properties");
    try {
      if (Files.exists(path)) {
        try (InputStream inputStream = Files.newInputStream(path)) {
          properties.load(inputStream);
        }
      }
      if (!Files.exists(path)
          || properties.getProperty("scanBudgetMillis", "").equals("1.5")
              && properties.getProperty("maxChunksPerTick", "").equals("4")) {
        properties.setProperty("scanBudgetMillis", "3");
        properties.setProperty("maxChunksPerTick", "256");
        Files.createDirectories(path.getParent());
        Files.writeString(
            path,
            "# Budget per scanner and tick; a chunk already running finishes normally.\n"
                + "scanBudgetMillis=3\n"
                + "maxChunksPerTick=256\n");
      }
    } catch (IOException failure) {
    }
    TIMESTAMP = (long) (getProperty(properties, "scanBudgetMillis", 1.0, 0.25, 1.0) * 1000000.0);
    COUNT = (int) getProperty(properties, "maxChunksPerTick", 256.0, 1.0, 1024.0);
  }
}
