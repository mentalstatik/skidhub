package water.client.internal;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.OpenOption;
import java.nio.file.Path;
import java.nio.file.attribute.FileAttribute;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Stream;
import net.fabricmc.loader.api.FabricLoader;
import water.client.legacy.LegacyModule;
import water.client.legacy.LegacyModuleManager;
import water.client.legacy.module.ClickGuiModule;
import water.client.legacy.module.WaterClientModuleModule;
import water.client.module.FeatureModule;

public final class ConfigManager {
  private static final Gson gson = new GsonBuilder().setPrettyPrinting().create();
  private static final ConfigManager INSTANCE = new ConfigManager();
  private boolean enabled;
  private boolean primaryEnabled;
  private boolean secondaryEnabled;
  private boolean tertiaryEnabled;
  private long updatedAtMillis;
  private String msdfFont;
  private JsonObject jsonObject;

  private ConfigManager() {
    this.jsonObject = new JsonObject();
  }

  public static void addProperty() {
    ConfigManager configManager = INSTANCE;
    if (!configManager.enabled) {
      ConfigManager configManager2 = INSTANCE;
      configManager2.enabled = true;
      RepositoryStorage.migratePreviousFormat();
      addPropertyAndComputeJsonObject();
      ConfigManager configManager3 = INSTANCE;
      configManager3.primaryEnabled = true;
      try {
        applyConfigManager();
      } finally {
        ConfigManager configManager4 = INSTANCE;
        configManager4.primaryEnabled = false;
      }
      createDirectories(true);
      EventBus.getINSTANCE().subscribe(INSTANCE);
    }
  }

  private static int has(JsonObject jsonObject2, String memberName, int intValue) {
    try {
      return jsonObject2.has(memberName) ? jsonObject2.get(memberName).getAsInt() : intValue;
    } catch (Exception failure) {
      return intValue;
    }
  }

  private static void getGameDir() {
    JsonObject jsonObject2 = getGameDirForLogger();
    hasForINSTANCE(jsonObject2);
  }

  private static boolean has(JsonObject jsonObject2, String memberName, boolean flag) {
    try {
      return jsonObject2.has(memberName) ? jsonObject2.get(memberName).getAsBoolean() : flag;
    } catch (Exception failure) {
      return flag;
    }
  }

  public static void applyConfigManager() {
    getGameDir();
  }

  public static boolean isPrimaryEnabled() {
    ConfigManager configManager = INSTANCE;
    return configManager.primaryEnabled;
  }

  public static void createDirectories() {
    ConfigManager configManager = INSTANCE;
    if (configManager.enabled) {
      ConfigManager configManager2 = INSTANCE;
      if (!configManager2.primaryEnabled) {
        ConfigManager configManager3 = INSTANCE;
        configManager3.tertiaryEnabled = true;
        createDirectories(false);
      }
    }
  }

  @Subscribe
  private void onTick(PlayerUpdateEvent playerUpdateEvent) {
    if (playerUpdateEvent.matchesState()) {
      if (this.tertiaryEnabled) {
        long updatedAtMillis2 = System.currentTimeMillis();
        if (updatedAtMillis2 - this.updatedAtMillis >= 5000L) {
          this.updatedAtMillis = updatedAtMillis2;
          createDirectories(false);
        }
      }
    }
  }

  private static void has(JsonObject jsonObject2) {
    if (jsonObject2.has("drags") && jsonObject2.get("drags").isJsonObject()) {
      DragManager.getINSTANCE().has(jsonObject2.getAsJsonObject("drags"));
    }
  }

  public static Path getPATH() {
    return RepositoryStorage.getPATH();
  }

  private static void addPropertyAndComputeJsonObject() {
    RepositoryStorage.getAsJsonObject("friends", computeJsonObject("list"));
    RepositoryStorage.getAsJsonObject("waypoints", computeJsonObject("ways"));
    RepositoryStorage.getAsJsonObject("macros", computeJsonObject("macros"));
    RepositoryStorage.getAsJsonObject("staff", computeJsonObject("list"));
    JsonObject jsonElement = new JsonObject();
    jsonElement.addProperty("prefix", ".");
    RepositoryStorage.getAsJsonObject("prefix", jsonElement);
  }

  @Subscribe
  private void onModuleToggle(LegacyModuleToggleEvent legacyModuleToggleEvent) {
    if (this.enabled) {
      if (!this.primaryEnabled) {
        this.tertiaryEnabled = true;
        createDirectories(false);
        return;
      }
    }
  }

  private static JsonObject computeJsonObject(String property) {
    JsonObject jsonObject2 = new JsonObject();
    jsonObject2.add(property, new JsonArray());
    return jsonObject2;
  }

  private static boolean isJsonObject(String json) {
    try {
      JsonElement jsonElement = JsonParser.parseString(json);
      return jsonElement.isJsonObject()
          && jsonElement.getAsJsonObject().has("modules")
          && jsonElement.getAsJsonObject().get("modules").isJsonObject();
    } catch (RuntimeException failure) {
      return false;
    }
  }

  private static JsonObject getGameDirForLogger() {
    ConfigManager configManager = INSTANCE;
    configManager.secondaryEnabled = false;
    Path get = resolve();
    if (!AtomicConfigFiles.matchesPath(get)) {
      Path get2 = RepositoryStorage.getPATH().resolve("autocfg.tria");
      Path get3 = FabricLoader.getInstance().getGameDir().resolve("waterclient/autocfg.json");
      if (AtomicConfigFiles.matchesPath(get2)) {
        get = get2;
      } else {
        if (!AtomicConfigFiles.matchesPath(get3)) {
          return new JsonObject();
        }
        get = get3;
      }
    }
    try {
      return JsonParser.parseString(AtomicConfigFiles.readString(get, ConfigManager::isJsonObject))
          .getAsJsonObject();
    } catch (Exception failure) {
      ConfigManager configManager2 = INSTANCE;
      configManager2.secondaryEnabled = true;
      ClientLog.logger.error(
          "[ConfigManager] Config and recovery copy could not be loaded; preserving existing files",
          failure);
      return new JsonObject();
    }
  }

  private static void hasForINSTANCE(JsonObject jsonObject2) {
    ConfigManager configManager = INSTANCE;
    configManager.jsonObject = jsonObject2;
    if (jsonObject2.has("theme") && jsonObject2.get("theme").isJsonPrimitive()) {
      try {
        ThemeColors.resetTertiaryEnabled(
            ThemePreset.valueOf(jsonObject2.get("theme").getAsString()));
      } catch (Exception failure) {
      }
    }
    JsonObject jsonObject3 =
        jsonObject2.has("modules") && jsonObject2.get("modules").isJsonObject()
            ? jsonObject2.getAsJsonObject("modules")
            : new JsonObject();
    for (LegacyModule legacyModule : LegacyModuleManager.getINSTANCE().unmodifiableList()) {
      String string = legacyModule.getString();
      JsonObject jsonObject4 = isJsonObject(jsonObject3, string);
      if (jsonObject4 != null) {
        if (jsonObject4.has("bind")) {
          int key = KeyBind.INSTANCE.getKey();
          legacyModule.resetTertiaryEnabled(new KeyBind(has(jsonObject4, "bind", key)));
        }
        if (jsonObject4.has("bindMode")) {
          try {
            legacyModule.resetTertiaryEnabled(
                LegacyModule.BindMode.valueOf(jsonObject4.get("bindMode").getAsString()));
          } catch (Exception failure2) {
          }
        }
        if (jsonObject4.has("settings")
            && jsonObject4.get("settings").isJsonObject()
            && !(legacyModule instanceof WaterClientModuleModule)) {
          JsonObject asJsonObject = jsonObject4.getAsJsonObject("settings");
          has(legacyModule, asJsonObject);
        }
      }
    }
    var iterator = LegacyModuleManager.getINSTANCE().unmodifiableList().iterator();
    while (iterator.hasNext()) {
      LegacyModule legacyModule2;
      String string2 = (legacyModule2 = iterator.next()).getString();
      JsonObject jsonObject5 = isJsonObject(jsonObject3, string2);
      if (!(legacyModule2 instanceof WaterClientModuleModule)) {
        boolean flag;
        if (jsonObject5 != null) {
          boolean flag2 = legacyModule2.defaultEnabled();
          flag = has(jsonObject5, "enabled", flag2);
        } else {
          flag = legacyModule2.defaultEnabled();
        }
        legacyModule2.getINSTANCE(flag);
      }
    }
    has(jsonObject2);
  }

  private static JsonObject getAddPropertyAndAddProperty() {
    JsonObject jsonObject2 = new JsonObject();
    jsonObject2.addProperty("version", 1);
    jsonObject2.addProperty("theme", ThemeColors.getWATERCLIENT().name());
    JsonObject value = new JsonObject();
    for (LegacyModule legacyModule : LegacyModuleManager.getINSTANCE().unmodifiableList()) {
      JsonObject value2 = new JsonObject();
      value2.addProperty(
          "enabled",
          legacyModule instanceof WaterClientModuleModule waterClientModuleModule
              ? waterClientModuleModule.getVal$active().isConfiguredEnabled()
              : legacyModule.isEnabled());
      value2.addProperty("bind", legacyModule.getINSTANCE().getKey());
      value2.addProperty("bindMode", legacyModule.getBindMode().name());
      value2.add("settings", getSettingGroup(legacyModule));
      value.add(legacyModule.getString(), value2);
    }
    jsonObject2.add("modules", value);
    jsonObject2.add("drags", has());
    return jsonObject2;
  }

  private static Path resolve() {
    return RepositoryStorage.getPATH().resolve("autocfg.waterclient");
  }

  private static JsonObject getSettingGroup(LegacyModule legacyModule) {
    JsonObject jsonObject2 = new JsonObject();
    if (legacyModule instanceof WaterClientModuleModule) {
      return jsonObject2;
    }
    HashMap hashMap = new HashMap();
    for (LegacySetting legacySetting : legacyModule.getSettingGroup().unmodifiableList()) {
      String primaryString = legacySetting.getPrimaryString();
      Map map = hashMap;
      String property = computeString(map, primaryString);
      JsonElement value = getAddProperty(legacySetting);
      if (value != null) {
        jsonObject2.add(property, value);
      }
    }
    return jsonObject2;
  }

  private static JsonObject has() {
    JsonObject addProperty2 = DragManager.getINSTANCE().getAddProperty();
    if (!addProperty2.entrySet().isEmpty()) {
      return addProperty2;
    }
    ConfigManager configManager = INSTANCE;
    if (configManager.jsonObject.has("drags")) {
      ConfigManager configManager2 = INSTANCE;
      if (configManager2.jsonObject.get("drags").isJsonObject()) {
        ConfigManager configManager3 = INSTANCE;
        return configManager3.jsonObject.getAsJsonObject("drags").deepCopy();
      }
    }
    return addProperty2;
  }

  private static JsonObject isJsonObject(JsonObject jsonObject2, String memberName) {
    if (jsonObject2.has(memberName) && jsonObject2.get(memberName).isJsonObject()) {
      return jsonObject2.getAsJsonObject(memberName);
    }
    for (String memberName2 : jsonObject2.keySet()) {
      if (ConfigAliases.computeString(memberName2).equals(ConfigAliases.computeString(memberName))
          && jsonObject2.get(memberName2).isJsonObject()) {
        return jsonObject2.getAsJsonObject(memberName2);
      }
    }
    return null;
  }

  private static void has(LegacyModule legacyModule, JsonObject jsonObject2) {
    HashMap hashMap = new HashMap();
    for (LegacySetting legacySetting : legacyModule.getSettingGroup().unmodifiableList()) {
      String primaryString = legacySetting.getPrimaryString();
      Map map = hashMap;
      String memberName = computeString(map, primaryString);
      JsonElement jsonElement;
      if (jsonObject2.has(memberName)) {
        jsonElement = jsonObject2.get(memberName);
      } else {
        String primaryString2 = legacySetting.getPrimaryString();
        jsonElement = has(jsonObject2, primaryString2);
      }
      JsonElement jsonElement2 = jsonElement;
      if (jsonElement2 != null && !jsonElement2.isJsonNull()) {
        applySetting(legacySetting, jsonElement2);
      }
    }
  }

  public static void hasForConfigManager() {
    ConfigManager configManager = INSTANCE;
    configManager.primaryEnabled = true;
    try {
      ConfigManager configManager2 = INSTANCE;
      JsonObject jsonObject2 = configManager2.jsonObject;
      has(jsonObject2);
    } finally {
      ConfigManager configManager3 = INSTANCE;
      configManager3.primaryEnabled = false;
    }
  }

  private static synchronized void createDirectories(boolean flag) {
    ConfigManager configManager = INSTANCE;
    if (configManager.enabled) {
      ConfigManager configManager2 = INSTANCE;
      if (!configManager2.primaryEnabled) {
        ConfigManager configManager3 = INSTANCE;
        if (!configManager3.secondaryEnabled) {
          if (!flag) {
            ConfigManager configManager4 = INSTANCE;
            if (!configManager4.tertiaryEnabled) {
              return;
            }
          }
          try {
            Path path = RepositoryStorage.getPATH();
            FileAttribute[] fileAttributeArray = new FileAttribute[0];
            Files.createDirectories(path, fileAttributeArray);
            JsonObject jsonElement = getAddPropertyAndAddProperty();
            String msdfFont2 = gson.toJson(jsonElement);
            if (!flag) {
              ConfigManager configManager5 = INSTANCE;
              if (msdfFont2.equals(configManager5.msdfFont)) {
                ConfigManager configManager6 = INSTANCE;
                configManager6.tertiaryEnabled = false;
                return;
              }
            }
            Path get = resolve();
            Path path2 = get.resolveSibling(get.getFileName() + ".tmp");
            OpenOption[] openOptionArray = new OpenOption[0];
            try (BufferedWriter bufferedWriter = Files.newBufferedWriter(path2, openOptionArray)) {
              bufferedWriter.write(msdfFont2);
            }
            AtomicConfigFiles.readString(path2, get, ConfigManager::isJsonObject);
            ConfigManager configManager7 = INSTANCE;
            configManager7.msdfFont = msdfFont2;
            ConfigManager configManager8 = INSTANCE;
            configManager8.tertiaryEnabled = false;
          } catch (Exception failure) {
            ClientLog.logger.error("[ConfigManager] Failed to save module config", failure);
          }
          return;
        }
      }
    }
  }

  public static List<String> listProfiles() {
    Path path = resolveAndPATH();
    LinkOption[] linkOptionArray = new LinkOption[0];
    if (!Files.exists(path, linkOptionArray)) {
      return new ArrayList<>();
    }
    ArrayList arrayList = new ArrayList();
    try {
      try (Stream stream = Files.list(path)) {
        stream.forEach(
            value -> {
              String text = ((java.nio.file.Path) value).getFileName().toString();
              if (text.endsWith(".waterclient")) {
                arrayList.add(text.substring(0, text.length() - ".waterclient".length()));
              } else if (text.endsWith(".tria")) {
                Path path2 =
                    ((java.nio.file.Path) value)
                        .resolveSibling(
                            text.substring(0, text.length() - ".tria".length()) + ".waterclient");
                LinkOption[] linkOptionArray2 = new LinkOption[0];
                if (!Files.exists(path2, linkOptionArray2)) {
                  arrayList.add(text.substring(0, text.length() - ".tria".length()));
                }
              }
            });
      }
    } catch (Exception failure) {
      ClientLog.logger.error("[ConfigManager] Failed to list profiles", failure);
    }
    arrayList.sort(String.CASE_INSENSITIVE_ORDER);
    return arrayList;
  }

  public static Path resolveAndPATH() {
    return RepositoryStorage.getPATH().resolve("profiles");
  }

  public static JsonObject getAddProperty() {
    return getAddPropertyAndAddProperty();
  }

  public static void createDirectories(String text) {
    String text2 = computeString(text);
    if (!text2.isEmpty()) {
      try {
        Path path = resolveAndPATH();
        FileAttribute[] fileAttributeArray = new FileAttribute[0];
        Files.createDirectories(path, fileAttributeArray);
        Path path2 = path.resolve(text2 + ".waterclient");
        OpenOption[] openOptionArray = new OpenOption[0];
        try (BufferedWriter bufferedWriter = Files.newBufferedWriter(path2, openOptionArray)) {
          bufferedWriter.write(gson.toJson(getAddPropertyAndAddProperty()));
        }
      } catch (Exception failure) {
        ClientLog.logger.error("[ConfigManager] Failed to save profile {}", text, failure);
      }
    }
  }

  private static String computeString(String text) {
    return text == null ? "" : text.trim().replaceAll("[\\\\/:*?\"<>|]", "_");
  }

  private static Path resolve(String text) {
    Path path = resolveAndPATH();
    return path.resolve(computeString(text) + ".waterclient");
  }

  public static void isJsonObjectForLogger(String text) {
    Path path = resolve(text);
    LinkOption[] linkOptionArray = new LinkOption[0];
    Path path2 = path;
    if (!Files.exists(path2, linkOptionArray)) {
      path = resolveWithString(text);
    }
    LinkOption[] linkOptionArray2 = new LinkOption[0];
    Path path3 = path;
    if (Files.exists(path3, linkOptionArray2)) {
      ConfigManager configManager = INSTANCE;
      configManager.primaryEnabled = true;
      try {
        Path path4 = path;
        try (BufferedReader reader = Files.newBufferedReader(path4)) {
          JsonElement jsonElement = JsonParser.parseReader(reader);
          if (jsonElement != null && jsonElement.isJsonObject()) {
            JsonObject asJsonObject = jsonElement.getAsJsonObject();
            hasForINSTANCE(asJsonObject);
          }
        }
      } catch (Exception failure) {
        ClientLog.logger.error("[ConfigManager] Failed to load profile {}", text, failure);
      } finally {
        ConfigManager configManager2 = INSTANCE;
        configManager2.primaryEnabled = false;
      }
      createDirectories(true);
      FeatureModule.ensureInitialized();
    }
  }

  public static Path getGet() {
    return RepositoryStorage.getGet();
  }

  private static Path resolveWithString(String text) {
    Path path = resolveAndPATH();
    return path.resolve(computeString(text) + ".tria");
  }

  private static void resetSetting(LegacySetting legacySetting) {
    try {
      if (legacySetting instanceof BooleanSetting booleanSetting) {
        booleanSetting.setValue(booleanSetting.getDefaultValue());
      } else if (legacySetting instanceof NumberSetting numberSetting) {
        numberSetting.setValue(numberSetting.getSecondaryAmount());
      } else if (legacySetting instanceof LegacyModeSetting legacyModeSetting) {
        legacyModeSetting.setSelected(legacyModeSetting.getStringForString());
      } else if (legacySetting instanceof MultiSelectSetting multiSelectSetting) {
        multiSelectSetting.computeMultiSelectSettingForAliasesList(
            multiSelectSetting.unmodifiableListForMultiSelectSetting().toArray(String[]::new));
      } else if (legacySetting instanceof ColorSetting colorSetting) {
        colorSetting.setColor(colorSetting.getColorForColor());
      } else if (legacySetting instanceof TextSetting textSetting) {
        textSetting.setText(textSetting.getPrimaryStringForPrimaryString());
      } else if (legacySetting instanceof BindSetting bindSetting) {
        bindSetting.setKey(bindSetting.getKeyCount());
      } else if (legacySetting instanceof PopupSetting popupSetting) {
        if (popupSetting.isEnabled()) {
          popupSetting.updateAmount(popupSetting.getNonaryAmount());
        }
        if (popupSetting.isPrimaryEnabled()) {
          popupSetting.updatePrimaryAmount(popupSetting.getDenaryAmount());
        }
        if (popupSetting.isSecondaryEnabled()) {
          popupSetting.updateSecondaryAmount(popupSetting.getAdditionalAmountAmount());
        }
      }
    } catch (Exception failure) {
      ClientLog.logger.warn(
          "[ConfigManager] Failed to reset setting {}", legacySetting.getString(), failure);
    }
  }

  private static String computeString(Map<String, Integer> map, String text) {
    int intValue = map.merge(text, 1, Integer::sum);
    return intValue == 1 ? text : text + "#" + intValue;
  }

  public static void applyConfigManager(String text) {
    try {
      Path path = resolve(text);
      Files.deleteIfExists(path);
      Path path2 = resolveWithString(text);
      Files.deleteIfExists(path2);
    } catch (Exception failure) {
      ClientLog.logger.error("[ConfigManager] Failed to delete profile {}", text, failure);
    }
  }

  private static void applySetting(LegacySetting legacySetting, JsonElement jsonElement) {
    try {
      if (legacySetting instanceof BooleanSetting booleanSetting && jsonElement.isJsonPrimitive()) {
        booleanSetting.setValue(jsonElement.getAsBoolean());
        return;
      }
      if (legacySetting instanceof NumberSetting numberSetting && jsonElement.isJsonPrimitive()) {
        numberSetting.setValue(jsonElement.getAsFloat());
        return;
      }
      if (legacySetting instanceof PopupSetting popupSetting && jsonElement.isJsonObject()) {
        JsonObject asJsonObject = jsonElement.getAsJsonObject();
        if (asJsonObject.has("x")) {
          popupSetting.updateAmount(asJsonObject.get("x").getAsFloat());
        }
        if (asJsonObject.has("y")) {
          popupSetting.updatePrimaryAmount(asJsonObject.get("y").getAsFloat());
        }
        if (asJsonObject.has("z")) {
          popupSetting.updateSecondaryAmount(asJsonObject.get("z").getAsFloat());
        }
        return;
      }
      if (legacySetting instanceof LegacyModeSetting legacyModeSetting
          && jsonElement.isJsonPrimitive()) {
        legacyModeSetting.setSelected(
            jsonElement.getAsString().equals("Bass Bubbles")
                ? "Hit Bubble"
                : jsonElement.getAsString());
        return;
      }
      if (legacySetting instanceof MultiSelectSetting multiSelectSetting
          && jsonElement.isJsonArray()) {
        ArrayList arrayList = new ArrayList();
        for (JsonElement jsonElement2 : jsonElement.getAsJsonArray()) {
          if (jsonElement2.isJsonPrimitive()) {
            String asString = jsonElement2.getAsString();
            if (multiSelectSetting.primaryUnmodifiableList().contains(asString)) {
              arrayList.add(asString);
            }
          }
        }
        if (arrayList.size() >= multiSelectSetting.getCount()) {
          multiSelectSetting.computeMultiSelectSettingForAliasesList(
              (String[]) arrayList.toArray(String[]::new));
        }
        return;
      }
      if (legacySetting instanceof BindSetting bindSetting && jsonElement.isJsonObject()) {
        JsonObject asJsonObject2 = jsonElement.getAsJsonObject();
        int key = bindSetting.getKey();
        bindSetting.setKey(has(asJsonObject2, "key", key));
        if (asJsonObject2.has("type")) {
          bindSetting.computeBindSetting(
              BindSetting.BindMode.valueOf(asJsonObject2.get("type").getAsString()));
        }
        return;
      }
      if (legacySetting instanceof ColorSetting colorSetting && jsonElement.isJsonPrimitive()) {
        colorSetting.setColor(jsonElement.getAsInt());
        return;
      }
      if (legacySetting instanceof TextSetting textSetting && jsonElement.isJsonPrimitive()) {
        textSetting.setText(jsonElement.getAsString());
      }
    } catch (Exception failure) {
      ClientLog.logger.warn(
          "[ConfigManager] Failed to apply setting {}", legacySetting.getString(), failure);
    }
  }

  private static JsonElement getAddProperty(LegacySetting legacySetting) {
    if (legacySetting instanceof BooleanSetting booleanSetting) {
      return gson.toJsonTree(booleanSetting.getValue());
    } else if (legacySetting instanceof NumberSetting numberSetting) {
      return gson.toJsonTree(numberSetting.getFloat());
    } else if (legacySetting instanceof PopupSetting popupSetting) {
      JsonObject jsonObject2 = new JsonObject();
      jsonObject2.addProperty("x", popupSetting.getAmount());
      jsonObject2.addProperty("y", popupSetting.getPrimaryAmount());
      jsonObject2.addProperty("z", popupSetting.getSecondaryAmount());
      return jsonObject2;
    } else if (legacySetting instanceof LegacyModeSetting legacyModeSetting) {
      return gson.toJsonTree(legacyModeSetting.getValue());
    } else if (!(legacySetting instanceof MultiSelectSetting multiSelectSetting)) {
      if (legacySetting instanceof BindSetting bindSetting) {
        JsonObject jsonObject3 = new JsonObject();
        jsonObject3.addProperty("key", bindSetting.getKey());
        jsonObject3.addProperty("type", bindSetting.getHOLD().name());
        return jsonObject3;
      } else if (legacySetting instanceof ColorSetting colorSetting) {
        return gson.toJsonTree(colorSetting.getColor());
      } else {
        return legacySetting instanceof TextSetting textSetting
            ? gson.toJsonTree(textSetting.getText())
            : null;
      }
    } else {
      JsonArray jsonArray = new JsonArray();
      for (String string : multiSelectSetting.unmodifiableList()) {
        jsonArray.add(string);
      }
      return jsonArray;
    }
  }

  private static JsonElement has(JsonObject jsonObject2, String memberName) {
    if (jsonObject2.has(memberName)) {
      return jsonObject2.get(memberName);
    }
    for (String memberName2 : jsonObject2.keySet()) {
      if (memberName2.equalsIgnoreCase(memberName)) {
        return jsonObject2.get(memberName2);
      }
    }
    return null;
  }

  public static String getString() {
    var list = listProfiles();
    int index = 1;
    while (true) {
      String text = "Config " + index;
      if (list.stream().noneMatch(text::equalsIgnoreCase)) {
        return text;
      }
      index++;
    }
  }

  public static void resetSetting() {
    ConfigManager configManager = INSTANCE;
    configManager.primaryEnabled = true;
    try {
      ThemeColors.resetTertiaryEnabled(ThemePreset.WATERCLIENT);
      for (LegacyModule legacyModule : LegacyModuleManager.getINSTANCE().unmodifiableList()) {
        for (LegacySetting legacySetting : legacyModule.getSettingGroup().unmodifiableList()) {
          resetSetting(legacySetting);
        }
        if (legacyModule instanceof ClickGuiModule) {
          legacyModule.resetTertiaryEnabled(KeyBind.computeKeyBind(344));
        } else {
          legacyModule.resetTertiaryEnabled(KeyBind.INSTANCE);
        }
        legacyModule.getINSTANCE(legacyModule.defaultEnabled());
      }
      for (DraggableComponent draggableComponent : DragManager.getINSTANCE().unmodifiableList()) {
        draggableComponent.updateAmount();
      }
    } finally {
      ConfigManager configManager2 = INSTANCE;
      configManager2.primaryEnabled = false;
    }
    try {
      Path path = resolve();
      Files.deleteIfExists(path);
    } catch (Exception failure) {
      ClientLog.logger.error(
          "[ConfigManager] Failed to delete active config during reset", failure);
    }
    createDirectories(true);
  }

  public static boolean matchesString(String text) {
    Path path = resolve(text);
    LinkOption[] linkOptionArray = new LinkOption[0];
    Path path2 = path;
    if (!Files.exists(path2, linkOptionArray)) {
      path = resolveWithString(text);
      LinkOption[] linkOptionArray2 = new LinkOption[0];
      Path path3 = path;
      if (!Files.exists(path3, linkOptionArray2)) {
        return false;
      }
    }
    return true;
  }

  public static int isJsonObjectWithString(String text) {
    Path path = resolve(text);
    LinkOption[] linkOptionArray = new LinkOption[0];
    Path path2 = path;
    if (!Files.exists(path2, linkOptionArray)) {
      path = resolveWithString(text);
    }
    LinkOption[] linkOptionArray2 = new LinkOption[0];
    Path path3 = path;
    if (!Files.exists(path3, linkOptionArray2)) {
      return 0;
    }
    try {
      Path path4 = path;
      try (BufferedReader reader = Files.newBufferedReader(path4)) {
        JsonElement jsonElement = JsonParser.parseReader(reader);
        if (jsonElement != null && jsonElement.isJsonObject()) {
          JsonObject asJsonObject = jsonElement.getAsJsonObject();
          if (!asJsonObject.has("modules") || !asJsonObject.get("modules").isJsonObject()) {
            return 0;
          }
          JsonObject asJsonObject2 = asJsonObject.getAsJsonObject("modules");
          int index = 0;
          for (String memberName : asJsonObject2.keySet()) {
            if (asJsonObject2.get(memberName).isJsonObject()) {
              JsonObject asJsonObject3 = asJsonObject2.getAsJsonObject(memberName);
              JsonObject jsonObject3 = asJsonObject3;
              if (has(jsonObject3, "enabled", false)) {
                index++;
              }
            }
          }
          return index;
        }
      }
      return 0;
    } catch (Exception failure) {
      return 0;
    }
  }

  public static void createDirectoriesForConfigManager() {
    createDirectories(true);
  }
}
