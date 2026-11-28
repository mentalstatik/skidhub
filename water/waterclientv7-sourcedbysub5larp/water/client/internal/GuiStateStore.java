package water.client.internal;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.text.Text;
import water.client.WaterRuntime;
import water.client.module.ModuleManager;

public final class GuiStateStore {
  private static boolean enabled;
  private static final GuiThemeState GUI_THEME_STATE = new GuiThemeState();
  private static GuiLayoutState guiLayoutState;
  private static final ConfigSlots CONFIG_SLOTS = new ConfigSlots();

  public static GuiLayoutState getGuiLayoutState() {
    if (guiLayoutState == null) {
      guiLayoutState = new GuiLayoutState();
    }
    return guiLayoutState;
  }

  public static GuiThemeState getGUI_THEME_STATE() {
    return GUI_THEME_STATE;
  }

  public static ConfigSlots getCONFIG_SLOTS() {
    return CONFIG_SLOTS;
  }

  public static GuiStateStore.JsonType getJsonType() {
    return new GuiStateStore.JsonType();
  }

  public static void getParent() {
    ModuleManager.INSTANCE.writeForFeatureModules();
    ConfigManager.createDirectoriesForConfigManager();
    try {
      Path path = MinecraftClient.getInstance().runDirectory.toPath().resolve("water/gui.json");
      Files.createDirectories(path.getParent());
      JsonObject addProperty = ClickGuiScreen.getSelected().getAddProperty();
      addProperty.addProperty("appearanceVersion", 2);
      Files.writeString(path, addProperty.toString());
    } catch (IOException failure) {
      WaterRuntime.logger.warn("GUI state could not be saved", failure);
    }
  }

  public static void load() {
    if (MinecraftClient.getInstance().getWindow() == null) {
      if (!enabled) {
        enabled = true;
        boolean[] flags = new boolean[] {true};
        ClientTickEvents.END_CLIENT_TICK.register(
            minecraftClient -> {
              if (flags[0] && minecraftClient.getWindow() != null) {
                flags[0] = false;
                load();
              }
            });
      }
    } else {
      try {
        Path path = MinecraftClient.getInstance().runDirectory.toPath().resolve("water/gui.json");
        if (Files.isRegularFile(path)) {
          JsonObject asJsonObject =
              JsonParser.parseString(Files.readString(path)).getAsJsonObject();
          ClickGuiScreen.getSelected().has(asJsonObject);
        }
      } catch (Exception failure) {
        WaterRuntime.logger.warn("GUI state could not be loaded", failure);
      }
    }
  }

  public static void ensureInitialized() {}

  public static class JsonType {
    private static final String elementCodec = "[Water] ";

    public void sendMessage(String text) {
      GuiStateStore.ensureInitialized();
      ClientPlayerEntity player = MinecraftClient.getInstance().player;
      if (player != null) {
        player.sendMessage(Text.literal(elementCodec + text), false);
      }
    }
  }
}
