package water.client.internal;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import dev.wateroffline.OfflineReflection;
import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.OpenOption;
import java.nio.file.Path;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public abstract class WaveyCapes {
  public static final Logger logger = LogManager.getLogger("WaveyCapes");
  public static WaveyCapesConfig config;
  public static boolean enabled = false;
  private final File file = new File("config", "waveycapes.json");
  private final Gson gson = new GsonBuilder().setPrettyPrinting().create();
  public static WaveyCapes INSTANCE;

  public void init() {
    INSTANCE = this;
    if (this.file.exists()) {
      try {
        Gson gson2 = this.gson;
        Path path = this.file.toPath();
        config =
            gson2.fromJson(
                new String(Files.readAllBytes(path), StandardCharsets.UTF_8),
                WaveyCapesConfig.class);
      } catch (Exception failure) {
        System.out.println("Error while loading config! Creating a new one!");
        failure.printStackTrace();
      }
    }
    if (config == null) {
      config = new WaveyCapesConfig();
      this.getBytes();
    } else if (config.configVersion == 1) {
      config.configVersion = 2;
      if (config.gravity < 0) {
        config.gravity *= -1;
      }
      this.getBytes();
    }
  }

  public void getBytes() {
    if (this.file.exists()) {
      this.file.delete();
    }
    try {
      Path path = this.file.toPath();
      byte[] bytes = this.gson.toJson(config).getBytes(StandardCharsets.UTF_8);
      OpenOption[] openOptionArray = new OpenOption[0];
      Files.write(path, bytes, openOptionArray);
    } catch (IOException failure) {
      failure.printStackTrace();
    }
  }

  protected static boolean matchesString(String text) {
    try {
      if (OfflineReflection.forName(text) != null) {
        return true;
      }
    } catch (ClassNotFoundException failure) {
    }
    return false;
  }

  public abstract void initSupportHooks();

  public static WaveyCapes getINSTANCEForINSTANCE() {
    return INSTANCE;
  }

  public abstract CapeVector applyModAnimations(
      CapePlayerState capePlayerState, CapeVector capeVector);

  public static void ensureInitialized() {}
}
