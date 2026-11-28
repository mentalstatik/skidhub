package water.client.internal;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.AtomicMoveNotSupportedException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.nio.file.StandardOpenOption;
import java.util.IdentityHashMap;
import water.client.WaterRuntime;
import water.client.module.ModuleManager;

public class ConfigSlots {
  private int active = -1;
  private final String[] stringArray =
      new String[] {"Config 1", "Config 2", "Config 3", "Config 4", "Config 5"};
  private final long[] timestampArray = new long[5];
  private final String[] primaryStringArray = new String[] {"", "", "", "", ""};
  private final int[] countArray = new int[] {0, 1, 2, 3, 4};
  private boolean enabled;

  private Path resolve() {
    return ConfigManager.resolveAndPATH().resolve("water-slots.json");
  }

  private void getAsJsonObject() {
    if (!this.enabled) {
      this.enabled = true;
      try {
        if (!Files.isRegularFile(this.resolve())) {
          return;
        }
        JsonObject asJsonObject =
            JsonParser.parseString(Files.readString(this.resolve())).getAsJsonObject();
        this.active = Math.clamp(asJsonObject.get("active").getAsInt(), -1, 4);
        JsonArray asJsonArray = asJsonObject.getAsJsonArray("slots");
        for (int index2 = 0; index2 < Math.min(5, asJsonArray.size()); index2++) {
          JsonObject asJsonObject2 = asJsonArray.get(index2).getAsJsonObject();
          this.stringArray[index2] = asJsonObject2.get("name").getAsString();
          this.timestampArray[index2] = asJsonObject2.get("savedAt").getAsLong();
          if (asJsonObject2.has("cloudCode")) {
            try {
              this.primaryStringArray[index2] =
                  ConfigSharing.toUpperCase(asJsonObject2.get("cloudCode").getAsString());
            } catch (Exception failure) {
            }
          }
          if (asJsonObject2.has("icon")) {
            this.countArray[index2] = Math.floorMod(asJsonObject2.get("icon").getAsInt(), 8);
          }
        }
      } catch (Exception failure2) {
        WaterRuntime.logger.warn("Cannot load GUI slots", failure2);
      }
    }
  }

  private void addProperty() {
    try {
      JsonObject jsonObject = new JsonObject();
      jsonObject.addProperty("active", this.active);
      JsonArray value = new JsonArray();
      for (int index2 = 0; index2 < 5; index2++) {
        JsonObject element = new JsonObject();
        element.addProperty("name", this.stringArray[index2]);
        element.addProperty("savedAt", this.timestampArray[index2]);
        element.addProperty("cloudCode", this.primaryStringArray[index2]);
        element.addProperty("icon", this.countArray[index2]);
        value.add(element);
      }
      jsonObject.add("slots", value);
      Files.createDirectories(this.resolve().getParent());
      Path path = this.resolve();
      byte[] bytes = jsonObject.toString().getBytes(StandardCharsets.UTF_8);
      getParent(path, bytes);
    } catch (Exception failure) {
      WaterRuntime.logger.warn("Cannot save GUI slots", failure);
    }
  }

  public ConfigSlots.Slot getAsJsonObject(int index2) {
    this.getAsJsonObject();
    String name2 = this.stringArray[index2];
    return new ConfigSlots.Slot(
        index2,
        name2,
        ConfigManager.matchesString(this.computeString(index2)),
        this.timestampArray[index2],
        this.primaryStringArray[index2],
        this.countArray[index2]);
  }

  public void getAsJsonObjectWithCount(int index2) {
    this.getAsJsonObject();
    this.countArray[index2] = (this.countArray[index2] + 1) % 8;
    this.addProperty();
  }

  public int getAsJsonObjectForActive() {
    this.getAsJsonObject();
    return this.active;
  }

  private String computeString(int intValue) {
    if (intValue >= 0 && intValue < 5) {
      return "WaterSlot" + (intValue + 1);
    } else {
      throw new IllegalArgumentException();
    }
  }

  public boolean canReadAllBytes(int active2) {
    this.getAsJsonObject();
    Path path = ConfigManager.resolveAndPATH();
    Path path2 = path.resolve(this.computeString(active2) + ".waterclient");
    byte[] bytes = null;
    byte[] bytes2 = null;
    boolean flag = false;
    try {
      Files.createDirectories(this.resolve().getParent());
      if (Files.exists(path2)) {
        bytes = Files.readAllBytes(path2);
      }
      if (Files.exists(this.resolve(active2))) {
        bytes2 = Files.readAllBytes(this.resolve(active2));
      }
      ModuleManager.INSTANCE.writeForFeatureModules();
      byte[] allBytes = Files.readAllBytes(ModuleManager.INSTANCE.resolve());
      byte[] bytes3 = ConfigManager.getAddProperty().toString().getBytes(StandardCharsets.UTF_8);
      flag = true;
      Path path3 = this.resolve(active2);
      getParent(path3, allBytes);
      getParent(path2, bytes3);
    } catch (Exception failure) {
      if (flag) {
        try {
          if (bytes2 == null) {
            Files.deleteIfExists(this.resolve(active2));
          } else {
            Path path4 = this.resolve(active2);
            getParent(path4, bytes2);
          }
          if (bytes == null) {
            Files.deleteIfExists(path2);
          } else {
            getParent(path2, bytes);
          }
        } catch (Exception failure2) {
          WaterRuntime.logger.error("Config save recovery failed", failure2);
        }
      }
      return false;
    }
    this.primaryStringArray[active2] = "";
    this.active = active2;
    this.timestampArray[active2] = System.currentTimeMillis();
    this.addProperty();
    return true;
  }

  public boolean activate(int active2) {
    if (!this.getAsJsonObject(active2).filled()) {
      return false;
    }
    ModuleManager INSTANCE = ModuleManager.INSTANCE;
    IdentityHashMap identityHashMap = new IdentityHashMap();
    INSTANCE
        .getFeatureModules()
        .forEach(featureModule -> identityHashMap.put(featureModule, featureModule.isEnabled()));
    if (Files.isRegularFile(this.resolve(active2))) {
      if (!INSTANCE.isRegularFile(this.resolve(active2))) {
        return false;
      }
      var featureModules = INSTANCE.getFeatureModules();
      featureModules.forEach(
          featureModule2 -> {
            if ((Boolean) identityHashMap.get(featureModule2) != featureModule2.isEnabled()) {
              try {
                if (featureModule2.isEnabled()) {
                  featureModule2.onEnable();
                } else {
                  featureModule2.onDisable();
                }
              } catch (Exception failure) {
                featureModule2.updateEnabled(false);
              }
            }
          });
      INSTANCE.writeForFeatureModules();
    }
    ConfigManager.isJsonObjectForLogger(this.computeString(active2));
    this.active = active2;
    this.addProperty();
    return true;
  }

  public boolean canAsJsonObject(int index2) {
    this.getAsJsonObject();
    ConfigManager.applyConfigManager(this.computeString(index2));
    if (this.getAsJsonObject(index2).filled()) {
      return false;
    }
    try {
      Files.deleteIfExists(this.resolve(index2));
    } catch (Exception failure) {
    }
    if (this.active == index2) {
      this.active = -1;
    }
    this.timestampArray[index2] = 0L;
    this.primaryStringArray[index2] = "";
    this.addProperty();
    return true;
  }

  private static void getParent(Path path, byte[] bytes) throws IOException {
    Path tempFile = Files.createTempFile(path.getParent(), "config-", ".tmp");
    try {
      Files.write(tempFile, bytes);
      try {
        Files.move(
            tempFile, path, StandardCopyOption.ATOMIC_MOVE, StandardCopyOption.REPLACE_EXISTING);
      } catch (AtomicMoveNotSupportedException failure) {
        Files.move(tempFile, path, StandardCopyOption.REPLACE_EXISTING);
      }
    } finally {
      Files.deleteIfExists(tempFile);
    }
  }

  private Path resolve(int intValue) {
    Path path = ConfigManager.resolveAndPATH();
    return path.resolve(this.computeString(intValue) + ".water");
  }

  public JsonObject getAddProperty(int intValue) throws IOException {
    if (!this.getAsJsonObject(intValue).filled()) {
      throw new IOException("Save this slot first.");
    }
    if (!Files.isRegularFile(this.resolve(intValue))) {
      throw new IOException("Load this old slot, then save it again before exporting.");
    }
    JsonObject jsonObject = new JsonObject();
    jsonObject.addProperty("format", "waterclient-config-v1");
    jsonObject.addProperty("name", this.getAsJsonObject(intValue).name());
    Path path = ConfigManager.resolveAndPATH();
    jsonObject.add(
        "profile",
        JsonParser.parseString(
            Files.readString(path.resolve(this.computeString(intValue) + ".waterclient"))));
    jsonObject.addProperty("water", Files.readString(this.resolve(intValue)));
    return ConfigSharing.getAddPropertyWithString(jsonObject.toString());
  }

  public Path resolveWithCount(int intValue) throws IOException {
    String text = this.getAddProperty(intValue).toString();
    Path path = ConfigManager.resolveAndPATH().resolve("exports");
    Files.createDirectories(path);
    Path path2 =
        path.resolve(this.computeString(intValue) + "-" + System.currentTimeMillis() + ".json");
    Files.writeString(path2, text, StandardOpenOption.CREATE_NEW);
    return path2;
  }

  public void getAddProperty(int index2, JsonObject jsonObject, String text) {
    try {
      if (this.getAddProperty(index2).equals(jsonObject)) {
        this.primaryStringArray[index2] = ConfigSharing.toUpperCase(text);
        this.addProperty();
      }
    } catch (Exception failure) {
    }
  }

  public int getParent(JsonObject jsonObject) throws IOException {
    return this.getParent(jsonObject, "");
  }

  // Please report this to the Vineflower issue tracker, at
  // https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the
  // rights to distribute it!)
  public int getParent(JsonObject jsonObject, String text) throws IOException {
    String text2 =
        !text.isEmpty() && !ConfigSharing.startsWith(text) ? ConfigSharing.toUpperCase(text) : "";
    JsonObject addPropertyWithString =
        ConfigSharing.getAddPropertyWithString(jsonObject.toString());
    int index2 = 0;
    while (index2 < 5 && this.getAsJsonObject(index2).filled()) {
      index2++;
    }
    if (index2 == 5) {
      throw new IOException("All slots are full. Delete a slot before importing.");
    }
    Files.createDirectories(this.resolve().getParent());
    Path path = ConfigManager.resolveAndPATH();
    Path path2 = path.resolve(this.computeString(index2) + ".waterclient");
    Path tempFile = Files.createTempFile(this.resolve().getParent(), "cloud-", ".tmp");
    boolean flag = false;
    boolean flag2 = false /* VF: Semaphore variable */;
    try {
      flag2 = true;
      Files.writeString(tempFile, addPropertyWithString.get("profile").toString());
      Files.writeString(this.resolve(index2), addPropertyWithString.get("water").getAsString());
      Files.move(tempFile, path2);
      flag = true;
      flag2 = false;
    } finally {
      if (flag2) {
        Files.deleteIfExists(tempFile);
        if (!flag) {
          Files.deleteIfExists(this.resolve(index2));
        }
      }
    }
    Files.deleteIfExists(tempFile);
    this.primaryStringArray[index2] = text2;
    this.stringArray[index2] = addPropertyWithString.get("name").getAsString();
    this.timestampArray[index2] = System.currentTimeMillis();
    this.addProperty();
    return index2;
  }

  public void getAsJsonObject(int index2, String text) {
    this.getAsJsonObject();
    this.stringArray[index2] = text.strip().isEmpty() ? "Config " + (index2 + 1) : text.strip();
    this.addProperty();
  }

  public record Slot(
      int index, String name, boolean filled, long savedAt, String cloudCode, int icon) {}
}
