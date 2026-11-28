package water.client.module.features;

import java.awt.Color;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import water.client.internal.SettingValue;
import water.client.module.FeatureCategory;
import water.client.module.FeatureModule;

public final class FriendsModule extends FeatureModule {
  private static FriendsModule INSTANCE;
  private final SettingValue<String> namesSetting = new SettingValue<>("Names", "");
  private final SettingValue<String> nicknamesSetting = new SettingValue<>("Nicknames", "");
  private final SettingValue<Boolean> antiTriggerbotSetting =
      new SettingValue<>("Anti Triggerbot", true);
  private final SettingValue<Boolean> antiAttackSetting = new SettingValue<>("Anti Attack", true);
  private final SettingValue<Boolean> espColorSetting = new SettingValue<>("ESP Color", true);
  private final SettingValue<Boolean> autoLogSetting = new SettingValue<>("Auto Log", true);
  private final SettingValue<Boolean> spawnerProtectSetting =
      new SettingValue<>("Spawner Protect", true);
  private final SettingValue<Color> friendColorSetting =
      new SettingValue<>("Friend Color", new Color(0, 200, 255));

  public FriendsModule() {
    super("Friends", FeatureCategory.CLIENT);
    this.addSetting(this.namesSetting);
    this.addSetting(this.nicknamesSetting);
    this.addSetting(this.antiTriggerbotSetting);
    this.addSetting(this.antiAttackSetting);
    this.addSetting(this.espColorSetting);
    this.addSetting(this.autoLogSetting);
    this.addSetting(this.spawnerProtectSetting);
    this.addSetting(this.friendColorSetting);
    INSTANCE = this;
  }

  public static boolean isEnabledForINSTANCE(String get) {
    WaterModule.ensureInitialized();
    if (INSTANCE != null && INSTANCE.isEnabled() && get != null && !get.isEmpty()) {
      String text = get.trim().toLowerCase(Locale.ROOT);
      FriendsModule friendsModule = INSTANCE;
      Object value = friendsModule.namesSetting.getValue();
      String text2 = (String) value;
      for (String text3 :
          (java.lang.Iterable<String>) (java.lang.Iterable<?>) isBlankWithString(text2)) {
        if (text3.equalsIgnoreCase(text)) {
          return true;
        }
      }
      return false;
    } else {
      return false;
    }
  }

  public static boolean isEnabledForINSTANCE() {
    WaterModule.ensureInitialized();
    return INSTANCE != null && INSTANCE.isEnabled();
  }

  public static void isEnabledForFriendsModule() {
    WaterModule.ensureInitialized();
    if (INSTANCE != null && !INSTANCE.isEnabled()) {
      INSTANCE.updateEnabled(true);
    }
  }

  public static boolean isEnabled(String get) {
    return isEnabledForINSTANCE(get);
  }

  public static String isBlank(String get) {
    WaterModule.ensureInitialized();
    String text = computeString(get);
    return text.isBlank() ? get : text;
  }

  public static String computeString(String get) {
    WaterModule.ensureInitialized();
    if (INSTANCE != null && get != null) {
      FriendsModule friendsModule = INSTANCE;
      for (String text : friendsModule.nicknamesSetting.getValue().split("\\n")) {
        int intValue = text.indexOf(61);
        if (intValue > 0 && text.substring(0, intValue).equalsIgnoreCase(get)) {
          return text.substring(intValue + 1).trim();
        }
      }
      return "";
    } else {
      return "";
    }
  }

  public static void isBlank(String get, String text) {
    WaterModule.ensureInitialized();
    if (INSTANCE != null && get != null && !get.isBlank()) {
      ArrayList arrayList = new ArrayList();
      FriendsModule friendsModule = INSTANCE;
      for (String text2 : friendsModule.nicknamesSetting.getValue().split("\\n")) {
        int intValue = text2.indexOf(61);
        if (intValue > 0 && !text2.substring(0, intValue).equalsIgnoreCase(get)) {
          arrayList.add(text2);
        }
      }
      String text3 = text == null ? "" : text.replaceAll("[\\r\\n=]", "").trim();
      if (!text3.isEmpty()) {
        arrayList.add(get + "=" + text3);
      }
      FriendsModule friendsModule2 = INSTANCE;
      friendsModule2.nicknamesSetting.setValue(String.join("\n", arrayList));
    }
  }

  public static boolean matchesState() {
    WaterModule.ensureInitialized();
    if (INSTANCE != null) {
      FriendsModule friendsModule = INSTANCE;
      if (friendsModule.antiTriggerbotSetting.getValue()) {
        return true;
      }
    }
    return false;
  }

  public static boolean matchesStateForAntiAttackSetting() {
    WaterModule.ensureInitialized();
    if (INSTANCE != null) {
      FriendsModule friendsModule = INSTANCE;
      if (friendsModule.antiAttackSetting.getValue()) {
        return true;
      }
    }
    return false;
  }

  public static void setValue() {
    WaterModule.ensureInitialized();
    if (INSTANCE != null) {
      FriendsModule friendsModule = INSTANCE;
      FriendsModule friendsModule2 = INSTANCE;
      friendsModule.antiAttackSetting.setValue(!friendsModule2.antiAttackSetting.getValue());
    }
  }

  public static void setValueForAntiTriggerbotSetting() {
    WaterModule.ensureInitialized();
    if (INSTANCE != null) {
      FriendsModule friendsModule = INSTANCE;
      FriendsModule friendsModule2 = INSTANCE;
      friendsModule.antiTriggerbotSetting.setValue(
          !friendsModule2.antiTriggerbotSetting.getValue());
    }
  }

  public static void setValueForEspColorSetting() {
    WaterModule.ensureInitialized();
    if (INSTANCE != null) {
      FriendsModule friendsModule = INSTANCE;
      FriendsModule friendsModule2 = INSTANCE;
      friendsModule.espColorSetting.setValue(!friendsModule2.espColorSetting.getValue());
    }
  }

  public static boolean matchesStateForEspColorSetting() {
    WaterModule.ensureInitialized();
    if (INSTANCE != null) {
      FriendsModule friendsModule = INSTANCE;
      if (friendsModule.espColorSetting.getValue()) {
        return true;
      }
    }
    return false;
  }

  public static boolean matchesStateForAutoLogSetting() {
    WaterModule.ensureInitialized();
    if (INSTANCE != null) {
      FriendsModule friendsModule = INSTANCE;
      if (friendsModule.autoLogSetting.getValue()) {
        return true;
      }
    }
    return false;
  }

  public static boolean matchesStateForSpawnerProtectSetting() {
    WaterModule.ensureInitialized();
    if (INSTANCE != null) {
      FriendsModule friendsModule = INSTANCE;
      if (friendsModule.spawnerProtectSetting.getValue()) {
        return true;
      }
    }
    return false;
  }

  public static Color getFriendColor() {
    WaterModule.ensureInitialized();
    if (INSTANCE == null) {
      return new Color(0, 200, 255);
    } else {
      FriendsModule friendsModule = INSTANCE;
      Color value = friendsModule.friendColorSetting.getValue();
      if (value == null) {
        return new Color(0, 200, 255);
      } else {
        return value.getAlpha() == 0
            ? new Color(value.getRed(), value.getGreen(), value.getBlue(), 255)
            : value;
      }
    }
  }

  public static void initialize() {}

  public static List<String> isBlank() {
    WaterModule.ensureInitialized();
    if (INSTANCE == null) {
      return List.of();
    }
    FriendsModule friendsModule = INSTANCE;
    String value = friendsModule.namesSetting.getValue();
    return isBlankWithString(value);
  }

  public static void setNames(List<String> list) {
    WaterModule.ensureInitialized();
    if (INSTANCE != null) {
      FriendsModule friendsModule = INSTANCE;
      friendsModule.namesSetting.setValue(getAppend(list));
    }
  }

  private static List isBlankWithString(String text) {
    WaterModule.ensureInitialized();
    if (text != null && !text.isBlank()) {
      String text2 = text.replace('\n', ',').replace('\r', ',');
      LinkedHashSet linkedHashSet = new LinkedHashSet();
      LinkedHashSet linkedHashSet2 = new LinkedHashSet();
      for (String text3 : text2.split(",")) {
        String text4 = text3 == null ? "" : text3.trim();
        if (!text4.isEmpty() && linkedHashSet2.add(text4.toLowerCase(Locale.ROOT))) {
          linkedHashSet.add(text4);
        }
      }
      return new ArrayList(linkedHashSet);
    } else {
      return List.of();
    }
  }

  private static String getAppend(List list) {
    WaterModule.ensureInitialized();
    if (list != null && !list.isEmpty()) {
      StringBuilder builder = new StringBuilder();
      for (String text : (java.lang.Iterable<String>) (java.lang.Iterable<?>) list) {
        String text2 = text == null ? "" : text.trim();
        if (!text2.isEmpty()) {
          if (!builder.isEmpty()) {
            builder.append(", ");
          }
          builder.append(text2);
        }
      }
      return builder.toString();
    } else {
      return "";
    }
  }
}
