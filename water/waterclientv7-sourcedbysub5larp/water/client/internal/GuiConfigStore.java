package water.client.internal;

import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Properties;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;

@Environment(EnvType.CLIENT)
public class GuiConfigStore {
  public static MinecraftClient instance = MinecraftClient.getInstance();
  private File configFile;
  private AlternateTheme alternateTheme;
  private AlternateModuleCategory alternateModuleCategory;

  public GuiConfigStore() {
    this.alternateTheme = AlternateTheme.THEME1;
    this.alternateModuleCategory = AlternateModuleCategory.Render;
  }

  public void getParentFile() {
    AlternateConfigCommand.ensureInitialized();
    this.configFile = new File(ClientBootstrap.INSTANCE.root + "\\configs", "gui.cfg");
    try {
      if (!this.configFile.getParentFile().exists()) {
        this.configFile.getParentFile().mkdirs();
      }
      if (!this.configFile.exists()) {
        this.configFile.createNewFile();
        this.setProperty();
      } else {
        this.getProperty();
      }
    } catch (Exception failure) {
      failure.printStackTrace();
    }
  }

  public void setProperty(AlternateTheme alternateTheme2) {
    this.alternateTheme = alternateTheme2;
    this.setProperty();
  }

  public void setProperty(AlternateModuleCategory alternateModuleCategory2) {
    this.alternateModuleCategory = alternateModuleCategory2;
    this.setProperty();
  }

  public AlternateTheme getAlternateTheme() {
    return this.alternateTheme;
  }

  public AlternateModuleCategory getAlternateModuleCategory() {
    return this.alternateModuleCategory;
  }

  private void setProperty() {
    try {
      try (FileWriter fileWriter = new FileWriter(this.configFile)) {
        Properties properties = new Properties();
        properties.setProperty("theme", this.alternateTheme.name());
        properties.setProperty("category", this.alternateModuleCategory.name());
        properties.store(fileWriter, "GUI Settings");
      }
    } catch (IOException failure) {
      failure.printStackTrace();
    }
  }

  private void getProperty() {
    try {
      try (FileReader fileReader = new FileReader(this.configFile)) {
        Properties properties = new Properties();
        properties.load(fileReader);
        this.alternateTheme =
            AlternateTheme.valueOf(properties.getProperty("theme", AlternateTheme.THEME1.name()));
        this.alternateModuleCategory =
            AlternateModuleCategory.valueOf(
                properties.getProperty("category", AlternateModuleCategory.Render.name()));
      }
    } catch (IllegalArgumentException | IOException failure) {
      failure.printStackTrace();
    }
  }
}
