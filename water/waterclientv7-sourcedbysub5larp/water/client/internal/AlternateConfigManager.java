package water.client.internal;

import com.google.gson.GsonBuilder;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import org.apache.commons.io.FilenameUtils;

@Environment(EnvType.CLIENT)
public final class AlternateConfigManager extends ConfigCollection<AlternateConfig> {
  private static final String STRING = System.getProperty("os.name").toLowerCase();
  private static final boolean ENABLED =
      STRING.contains("nix") || STRING.contains("nux") || STRING.contains("aix");
  private static File file;
  private static final ArrayList<AlternateConfig> ALTERNATE_CONFIGS = new ArrayList<>();

  public static File getProperty() {
    return getPropertyForFile();
  }

  private static File getPropertyForFile() {
    if (file == null) {
      if (ENABLED) {
        String property = System.getProperty("user.home");
        file =
            new File(
                property, ".waterclient" + File.separator + "configs" + File.separator + "cfg");
      } else if (ClientBootstrap.INSTANCE != null && ClientBootstrap.INSTANCE.root != null) {
        file = new File(ClientBootstrap.INSTANCE.root, "configs" + File.separator + "cfg");
      } else {
        file =
            new File(
                System.getProperty("user.home"),
                ".waterclient" + File.separator + "configs" + File.separator + "cfg");
      }
    }
    return file;
  }

  public AlternateConfigManager() {
    this.setList(getName());
    getPropertyForFile().mkdirs();
  }

  private static ArrayList getName() {
    File file2 = getPropertyForFile();
    File[] fileArray = file2.listFiles();
    if (fileArray != null) {
      for (File file3 : fileArray) {
        if (FilenameUtils.getExtension(file3.getName()).equals("json")) {
          ALTERNATE_CONFIGS.add(
              new AlternateConfig(FilenameUtils.removeExtension(file3.getName())));
        }
      }
    }
    return ALTERNATE_CONFIGS;
  }

  public static ArrayList<AlternateConfig> getALTERNATE_CONFIGS() {
    return ALTERNATE_CONFIGS;
  }

  public void load() {
    File file2 = getPropertyForFile();
    if (!file2.exists()) {
      file2.mkdirs();
    }
    if (file2 != null) {
      File[] fileArray =
          file2.listFiles(
              file3 ->
                  !file3.isDirectory()
                      && FilenameUtils.getExtension(file3.getName()).equals("json"));
      for (File file4 : fileArray) {
        AlternateConfig alternateConfig =
            new AlternateConfig(FilenameUtils.removeExtension(file4.getName()).replace(" ", ""));
        ALTERNATE_CONFIGS.add(alternateConfig);
      }
    }
  }

  public boolean canFile(String headAccessory) {
    if (headAccessory == null) {
      return false;
    }
    AlternateConfig string = this.getString(headAccessory);
    if (string == null) {
      return false;
    }
    try (FileReader json = new FileReader(string.getFile())) {
      JsonParser jsonParser = new JsonParser();
      JsonObject jsonObject = (JsonObject) jsonParser.parse(json);
      string.load(jsonObject);
      return true;
    } catch (IOException failure) {
      return false;
    }
  }

  public boolean canPrettyPrinting(String headAccessory) {
    if (headAccessory == null) {
      return false;
    }
    AlternateConfig alternateConfig;
    if ((alternateConfig = this.getString(headAccessory)) == null) {
      AlternateConfig alternateConfig2 = alternateConfig = new AlternateConfig(headAccessory);
      this.getList().add(alternateConfig2);
    }
    String text = new GsonBuilder().setPrettyPrinting().create().toJson(alternateConfig.save());
    try (FileWriter fileWriter = new FileWriter(alternateConfig.getFile())) {
      fileWriter.write(text);
      return true;
    } catch (IOException failure) {
      return false;
    }
  }

  public AlternateConfig getString(String headAccessory) {
    if (headAccessory == null) {
      return null;
    }
    for (AlternateConfig alternateConfig : this.getList()) {
      if (alternateConfig.getString().equalsIgnoreCase(headAccessory)) {
        return alternateConfig;
      }
    }
    return new File(getPropertyForFile(), headAccessory + ".json").exists()
        ? new AlternateConfig(headAccessory)
        : null;
  }

  public boolean canString(String headAccessory) {
    if (headAccessory == null) {
      return false;
    }
    AlternateConfig alternateConfig;
    if ((alternateConfig = this.getString(headAccessory)) == null) {
      return false;
    }
    File file2 = alternateConfig.getFile();
    this.getList().remove(alternateConfig);
    return file2.exists() && file2.delete();
  }

  public void canPrettyPrinting() {
    if (ClientBootstrap.INSTANCE.configManager != null) {
      this.canPrettyPrinting("default");
    }
  }

  static {
    STRING.contains("win");
  }
}
