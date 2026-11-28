package water.client.module.features;

import java.awt.Color;
import org.lwjgl.glfw.GLFW;
import water.client.WaterRuntime;
import water.client.internal.AwtFont;
import water.client.internal.BooleanValueSetting;
import water.client.internal.ClickGuiScreen;
import water.client.internal.ClientBootstrap;
import water.client.internal.ModeSetting;
import water.client.internal.SettingValue;
import water.client.internal.SpotifyAuth;
import water.client.internal.alternate.AspectRatioModule;
import water.client.internal.alternate.MenuModule;
import water.client.module.FeatureCategory;
import water.client.module.FeatureModule;

public final class WaterModule extends FeatureModule {
  private static WaterModule INSTANCE;
  private final SettingValue<Float> guiScaleSetting =
      new SettingValue<>("GUI Scale", 1.0F, 0.45F, 1.25F);
  private final SettingValue<Float> guiStretchXSetting =
      new SettingValue<>("GUI Stretch X", 1.0F, 0.5F, 1.5F);
  private final SettingValue<Float> guiStretchYSetting =
      new SettingValue<>("GUI Stretch Y", 1.0F, 0.5F, 1.5F);
  private final SettingValue<Boolean> value3DSetting = new SettingValue<>("3D", false);
  private final SettingValue<Boolean> throughWallsSetting;
  private final SettingValue<Color> colorSetting;
  private final SettingValue<Color> backgroundSetting;
  private final ModeSetting guiFontSetting;
  private final SettingValue<Color> innerColorSetting;
  private final SettingValue<Color> activeRowColorSetting;
  private final SettingValue<Float> rowRoundnessSetting;
  private final SettingValue<Boolean> animationsSetting;
  private final SettingValue<Double> tracerWidthSetting;
  private final SettingValue<Double> guiRoundnessSetting;
  private final SettingValue<Integer> glassIntensitySetting;
  private final SettingValue<Boolean> menuBlurSetting;
  private final SettingValue<Integer> accentGlowSetting;
  private final ModeSetting rowStyleSetting;
  private final ModeSetting headerStyleSetting;
  private final ModeSetting panelShapeSetting;
  private final ModeSetting animSpeedSetting;
  private final SettingValue<Boolean> notificationsSetting;
  private final SettingValue<Boolean> notifyIconsSetting;
  private final SettingValue<Boolean> moduleIconsSetting;
  private final SettingValue<Boolean> uiSoundsSetting;
  private final SettingValue<String> guiKeySetting;
  private final BooleanValueSetting stretchSetting;
  private final ModeSetting menuSizeSetting;
  private final SettingValue<String> spotifyClientIdSetting;
  private final SettingValue<Integer> panelOpacitySetting;
  private final SettingValue<Color> guiTextSetting;
  private final SettingValue<Color> guiBorderSetting;
  private final SettingValue<Boolean> scrollbarsSetting;
  private final SettingValue<Boolean> categoryIconsSetting;
  private final SettingValue<Boolean> searchToolbarSetting;
  private final SettingValue<Boolean> releaseGuiLayoutInitializedSetting;
  private static volatile int code = 344;
  public static volatile boolean enabled = false;

  public static float clamp() {
    float floatValue;
    if (INSTANCE == null) {
      floatValue = 1.0F;
    } else {
      WaterModule waterModule = INSTANCE;
      floatValue = Math.clamp(waterModule.guiStretchXSetting.getValue(), 0.5F, 1.5F);
    }
    return floatValue;
  }

  public static float clampForGuiStretchYSetting() {
    float floatValue;
    if (INSTANCE == null) {
      floatValue = 1.0F;
    } else {
      WaterModule waterModule = INSTANCE;
      floatValue = Math.clamp(waterModule.guiStretchYSetting.getValue(), 0.5F, 1.5F);
    }
    return floatValue;
  }

  public static float clampForGuiScaleSetting() {
    float floatValue;
    if (INSTANCE == null) {
      floatValue = 1.0F;
    } else {
      WaterModule waterModule = INSTANCE;
      floatValue = Math.clamp(waterModule.guiScaleSetting.getValue(), 0.45F, 1.25F);
    }
    return floatValue;
  }

  public static boolean matchesStateForValue3DSetting() {
    if (INSTANCE != null) {
      WaterModule waterModule = INSTANCE;
      if (waterModule.value3DSetting.getValue()) {
        return true;
      }
    }
    return false;
  }

  public static boolean matchesStateForThroughWallsSetting() {
    if (INSTANCE != null) {
      WaterModule waterModule = INSTANCE;
      if (waterModule.throughWallsSetting.getValue()) {
        return true;
      }
    }
    return false;
  }

  public static String computeHashCode() {
    String text;
    if (INSTANCE == null) {
      text = "Clean";
    } else {
      WaterModule waterModule = INSTANCE;
      text = waterModule.guiFontSetting.getValue();
    }
    String text2 = text;
    switch (text2) {
      case "Clean":
        text = "montserrat-medium";
        break;
      case "Normal":
        text = "sf-regular";
        break;
      case "Ubuntu":
        text = "ubuntu";
        break;
      case "Silkscreen":
        text = "startup-silkscreen";
        break;
      case "Jersey M54":
        text = "jersey-m54";
        break;
      case "One Slice":
        text = "one-slice";
        break;
      default:
        text = "montserrat-medium";
    }
    return text;
  }

  public static boolean matchesStateForGuiFontSetting() {
    if (INSTANCE != null) {
      WaterModule waterModule = INSTANCE;
      if (waterModule.guiFontSetting.equalsIgnoreCase("Minecraft")) {
        return true;
      }
    }
    return false;
  }

  public static boolean matchesStateAndEqualsIgnoreCase() {
    if (INSTANCE != null) {
      WaterModule waterModule = INSTANCE;
      if (waterModule.guiFontSetting.equalsIgnoreCase("Silkscreen")) {
        return true;
      }
    }
    return false;
  }

  public static int getRGB() {
    int intValue;
    if (INSTANCE == null) {
      intValue = -167442422;
    } else {
      WaterModule waterModule = INSTANCE;
      intValue = waterModule.innerColorSetting.getValue().getRGB();
    }
    return intValue;
  }

  public static int getRGBForActiveRowColorSetting() {
    int intValue;
    if (INSTANCE == null) {
      intValue = -337461760;
    } else {
      WaterModule waterModule = INSTANCE;
      intValue = waterModule.activeRowColorSetting.getValue().getRGB();
    }
    return intValue;
  }

  public static float clampForRowRoundnessSetting() {
    float floatValue;
    if (INSTANCE == null) {
      floatValue = 5.0F;
    } else {
      WaterModule waterModule = INSTANCE;
      floatValue = Math.clamp(waterModule.rowRoundnessSetting.getValue(), 0.0F, 11.0F);
    }
    return floatValue;
  }

  public static int round() {
    return Math.round(198.0F * Math.max(1.0F, 0.88F));
  }

  public static int roundAndMax() {
    return Math.round(25.0F * Math.max(1.0F, 0.88F));
  }

  public static int roundForWaterModule() {
    return Math.round(29.0F * Math.max(1.0F, 0.88F));
  }

  public static int getRGBForPanelOpacitySetting() {
    int intValue = getRGB();
    int intValue2;
    if (INSTANCE == null) {
      intValue2 = 48;
    } else {
      WaterModule waterModule = INSTANCE;
      intValue2 = Math.clamp(waterModule.panelOpacitySetting.getValue().intValue(), 0, 100);
    }
    return intValue & 16777215 | Math.round(intValue2 * 2.55F) << 24;
  }

  public static int getRGBForGuiTextSetting() {
    int intValue;
    if (INSTANCE == null) {
      intValue = -1;
    } else {
      WaterModule waterModule = INSTANCE;
      intValue = waterModule.guiTextSetting.getValue().getRGB();
    }
    return intValue;
  }

  public static int getRGBForGuiBorderSetting() {
    int intValue;
    if (INSTANCE == null) {
      intValue = -16777216;
    } else {
      WaterModule waterModule = INSTANCE;
      intValue = waterModule.guiBorderSetting.getValue().getRGB();
    }
    return intValue;
  }

  public static boolean matchesStateForScrollbarsSetting() {
    if (INSTANCE != null) {
      WaterModule waterModule = INSTANCE;
      if (!waterModule.scrollbarsSetting.getValue()) {
        return false;
      }
    }
    return true;
  }

  public static boolean matchesStateForCategoryIconsSetting() {
    if (INSTANCE != null) {
      WaterModule waterModule = INSTANCE;
      if (!waterModule.categoryIconsSetting.getValue()) {
        return false;
      }
    }
    return true;
  }

  public static boolean matchesStateForSearchToolbarSetting() {
    if (INSTANCE != null) {
      WaterModule waterModule = INSTANCE;
      if (!waterModule.searchToolbarSetting.getValue()) {
        return false;
      }
    }
    return true;
  }

  public static void setValue() {
    if (INSTANCE != null) {
      WaterModule waterModule = INSTANCE;
      if (!waterModule.releaseGuiLayoutInitializedSetting.getValue()) {
        setValueForReleaseGuiLayoutInitializedSetting();
      }
    }
  }

  public static void setValueForReleaseGuiLayoutInitializedSetting() {
    if (INSTANCE != null) {
      ClickGuiScreen.resetCustom();
      WaterModule waterModule = INSTANCE;
      waterModule.releaseGuiLayoutInitializedSetting.setValue(true);
      waterModule.colorSetting.setValue(new Color(226, 190, 0));
      waterModule.backgroundSetting.setValue(new Color(0, 0, 0));
      waterModule.rowStyleSetting.setValue("Filled");
      waterModule.headerStyleSetting.setValue("Transparent");
      waterModule.panelShapeSetting.setValue("Rounded");
      waterModule.guiRoundnessSetting.setValue(16.2);
      waterModule.panelOpacitySetting.setValue(48);
      waterModule.innerColorSetting.setValue(new Color(10, 9, 15, 252));
      waterModule.activeRowColorSetting.setValue(new Color(226, 190, 0, 235));
      waterModule.rowRoundnessSetting.setValue(5.0F);
      waterModule.guiTextSetting.setValue(new Color(255, 255, 255));
      waterModule.guiBorderSetting.setValue(new Color(0, 0, 0, 255));
      waterModule.scrollbarsSetting.setValue(true);
      waterModule.categoryIconsSetting.setValue(true);
      waterModule.searchToolbarSetting.setValue(true);
      waterModule.accentGlowSetting.setValue(4);
      waterModule.glassIntensitySetting.setValue(40);
      waterModule.menuBlurSetting.setValue(true);
      waterModule.animSpeedSetting.setValue("Normal");
      waterModule.animationsSetting.setValue(true);
      waterModule.uiSoundsSetting.setValue(true);
      waterModule.notificationsSetting.setValue(true);
      waterModule.notifyIconsSetting.setValue(true);
    }
  }

  public WaterModule() {
    super("Water +", FeatureCategory.CLIENT);
    var settingValue = new SettingValue<>("Through Walls", true);
    this.throughWallsSetting =
        settingValue.visibleWhen(
            () -> {
              return this.value3DSetting.getValue();
            });
    this.colorSetting = new SettingValue<>("Color", new Color(226, 190, 0, 255));
    this.backgroundSetting = new SettingValue<>("Background", new Color(0, 0, 0, 255));
    this.guiFontSetting =
        new ModeSetting(
            "GUI Font",
            "Clean",
            "Clean",
            "Normal",
            "Minecraft",
            "Ubuntu",
            "Silkscreen",
            "Jersey M54",
            "One Slice");
    this.innerColorSetting = new SettingValue<>("Inner Color", new Color(5, 8, 10, 246));
    this.activeRowColorSetting =
        new SettingValue<>("Active Row Color", new Color(226, 190, 0, 235));
    this.rowRoundnessSetting = new SettingValue<>("Row Roundness", 5.0F, 0.0F, 11.0F);
    this.animationsSetting = new SettingValue<>("Animations", true);
    this.tracerWidthSetting = new SettingValue<>("Tracer Width", 2.0, 1.0, 6.0);
    this.guiRoundnessSetting = new SettingValue<>("GUI Roundness", 16.2, 0.0, 50.0);
    this.glassIntensitySetting = new SettingValue<>("Glass Intensity", 40, 0, 200);
    this.menuBlurSetting = new SettingValue<>("Menu Blur", true);
    this.accentGlowSetting = new SettingValue<>("Accent Glow", 4, 0, 100);
    this.rowStyleSetting = new ModeSetting("Row Style", "Filled", "Filled", "Minimal", "Outlined");
    this.headerStyleSetting =
        new ModeSetting("Header Style", "Transparent", "Solid", "Gradient", "Transparent");
    this.panelShapeSetting = new ModeSetting("Panel Shape", "Rounded", "Rounded", "Sharp", "Pill");
    this.animSpeedSetting =
        new ModeSetting("Anim Speed", "Normal", "Slow", "Normal", "Fast", "Off");
    this.notificationsSetting = new SettingValue<>("Notifications", true);
    this.notifyIconsSetting = new SettingValue<>("Notify Icons", true);
    this.moduleIconsSetting = new SettingValue<>("Module Icons", true);
    this.uiSoundsSetting = new SettingValue<>("UI Sounds", true);
    this.guiKeySetting = new SettingValue<>("GUI Key", "RShift");
    this.stretchSetting = new BooleanValueSetting("Stretch", "Stretch", WaterModule::resetSettings);
    this.menuSizeSetting =
        new ModeSetting("Menu Size", "3", "1", "2", "3", "4", "5", "6", "7", "8", "9", "10");
    this.spotifyClientIdSetting = new SettingValue<>("Spotify Client ID", "");
    this.panelOpacitySetting = new SettingValue<>("Panel Opacity", 48, 0, 100);
    this.guiTextSetting = new SettingValue<>("GUI Text", new Color(255, 255, 255));
    this.guiBorderSetting = new SettingValue<>("GUI Border", new Color(0, 0, 0, 255));
    this.scrollbarsSetting = new SettingValue<>("Scrollbars", true);
    this.categoryIconsSetting = new SettingValue<>("Category Icons", true);
    this.searchToolbarSetting = new SettingValue<>("Search Toolbar", true);
    this.releaseGuiLayoutInitializedSetting =
        new SettingValue<>("Release GUI Layout Initialized", false).visibleWhen(() -> false);
    this.addSetting(this.panelOpacitySetting);
    this.addSetting(this.guiTextSetting);
    this.addSetting(this.guiBorderSetting);
    this.addSetting(this.scrollbarsSetting);
    this.addSetting(this.categoryIconsSetting);
    this.addSetting(this.searchToolbarSetting);
    this.addSetting(this.releaseGuiLayoutInitializedSetting);
    this.addSetting(this.guiFontSetting);
    this.addSetting(this.guiScaleSetting);
    this.addSetting(this.guiStretchXSetting);
    this.addSetting(this.guiStretchYSetting);
    this.addSetting(this.value3DSetting);
    this.addSetting(this.throughWallsSetting);
    this.addSetting(this.colorSetting);
    this.addSetting(this.backgroundSetting);
    this.addSetting(this.innerColorSetting);
    this.addSetting(this.activeRowColorSetting);
    this.addSetting(this.rowRoundnessSetting);
    this.addSetting(this.glassIntensitySetting);
    this.addSetting(this.menuBlurSetting);
    this.addSetting(this.accentGlowSetting);
    this.addSetting(this.rowStyleSetting);
    this.addSetting(this.headerStyleSetting);
    this.addSetting(this.panelShapeSetting);
    this.addSetting(this.animSpeedSetting);
    this.addSetting(this.animationsSetting);
    this.addSetting(this.uiSoundsSetting);
    this.addSetting(this.notificationsSetting);
    this.addSetting(this.notifyIconsSetting);
    this.addSetting(this.guiRoundnessSetting);
    this.addSetting(this.guiKeySetting);
    this.addSetting(this.stretchSetting);
    this.addSetting(this.spotifyClientIdSetting);
    INSTANCE = this;
  }

  private static void resetSettings() {
    if (ClientBootstrap.INSTANCE != null && ClientBootstrap.INSTANCE.manager != null) {
      AspectRatioModule aspectRatioModule =
          ClientBootstrap.INSTANCE.manager.get(AspectRatioModule.class);
      if (aspectRatioModule != null) {
        AspectRatioModule.screenRatioSetting.settings = "4:3";
        AspectRatioModule.screenRatioSetting.commandSuggestionScroll =
            AspectRatioModule.screenRatioSetting.strings.indexOf("4:3");
        if (!aspectRatioModule.enabled) {
          aspectRatioModule.toggle();
        }
      }
    }
  }

  @Override
  public void onTick() {
    if (INSTANCE != null) {
      AwtFont.Typeface typeface = getGuiTypeface();
      if (AwtFont.getTypeface() != typeface) {
        AwtFont.clear(typeface);
      }
      String value = this.spotifyClientIdSetting.getValue();
      if (value != null && !value.isBlank() && !value.equals(SpotifyAuth.getMsdfFont())) {
        SpotifyAuth.matches(value);
      }
      code = getStartsWith(this.guiKeySetting.getValue());
    }
  }

  public static void setValue(int code2, String value) {
    if (INSTANCE != null) {
      WaterModule waterModule = INSTANCE;
      waterModule.guiKeySetting.setValue(value);
      code = code2;
      WaterRuntime.createFromCode(code2);
      enabled = false;
    }
  }

  public static String isBlank() {
    if (INSTANCE == null) {
      return "RShift";
    }
    WaterModule waterModule = INSTANCE;
    String value = waterModule.guiKeySetting.getValue();
    return value != null && !value.isBlank() ? value : "RShift";
  }

  public static float getAmount() {
    if (INSTANCE == null) {
      return 0.04F;
    }
    WaterModule waterModule = INSTANCE;
    return Math.max(0, Math.min(100, waterModule.accentGlowSetting.getValue())) / 100.0F;
  }

  public static String getRowStyle() {
    if (INSTANCE == null) {
      return "Filled";
    }
    WaterModule waterModule = INSTANCE;
    return waterModule.rowStyleSetting.getValue();
  }

  public static String getHeaderStyle() {
    if (INSTANCE == null) {
      return "Transparent";
    }
    WaterModule waterModule = INSTANCE;
    return waterModule.headerStyleSetting.getValue();
  }

  public static float computeHashCodeForPanelShapeSetting() {
    if (INSTANCE == null) {
      return 16.2F;
    }
    WaterModule waterModule = INSTANCE;
    String value = waterModule.panelShapeSetting.getValue();
    float floatValue;
    switch (value) {
      case "Sharp":
        floatValue = 0.0F;
        break;
      case "Pill":
        floatValue = 50.0F;
        break;
      default:
        floatValue = isNaN();
    }
    return floatValue;
  }

  public static float computeHashCodeForAnimSpeedSetting() {
    if (INSTANCE == null) {
      return 1.0F;
    }
    WaterModule waterModule = INSTANCE;
    String value = waterModule.animSpeedSetting.getValue();
    float floatValue;
    switch (value) {
      case "Slow":
        floatValue = 0.4F;
        break;
      case "Fast":
        floatValue = 2.5F;
        break;
      case "Off":
        floatValue = 999.0F;
        break;
      default:
        floatValue = 1.0F;
    }
    return floatValue;
  }

  public static boolean isAnimationsForAnimSpeedSetting() {
    if (!isAnimations()) {
      return false;
    }
    Object value;
    if (INSTANCE == null) {
      value = "Normal";
    } else {
      WaterModule waterModule = INSTANCE;
      value = waterModule.animSpeedSetting.getValue();
    }
    return !"Off".equals(value);
  }

  public static AwtFont.Typeface getGuiTypeface() {
    return MenuModule.getSettingsForBLISS_BLOOM();
  }

  public static int getCode() {
    return WaterRuntime.getCode();
  }

  public static boolean isNotifications() {
    if (INSTANCE == null) {
      return true;
    }
    WaterModule waterModule = INSTANCE;
    return waterModule.notificationsSetting.getValue();
  }

  public static boolean isUiSounds() {
    if (INSTANCE == null) {
      return true;
    }
    WaterModule waterModule = INSTANCE;
    return waterModule.uiSoundsSetting.getValue();
  }

  public static boolean isNotifyIcons() {
    if (INSTANCE == null) {
      return true;
    }
    WaterModule waterModule = INSTANCE;
    return waterModule.notifyIconsSetting.getValue();
  }

  public static boolean isModuleIcons() {
    if (INSTANCE == null) {
      return true;
    }
    WaterModule waterModule = INSTANCE;
    return waterModule.moduleIconsSetting.getValue();
  }

  public static boolean matchesStateForMenuBlurSetting() {
    if (INSTANCE != null) {
      WaterModule waterModule = INSTANCE;
      if (!waterModule.menuBlurSetting.getValue()) {
        return false;
      }
    }
    return true;
  }

  public static float isNaN() {
    if (INSTANCE == null) {
      return 16.2F;
    }
    WaterModule waterModule = INSTANCE;
    double value = waterModule.guiRoundnessSetting.getValue();
    if (Double.isNaN(value) || Double.isInfinite(value)) {
      value = 8.0;
    }
    return (float) Math.max(0.0, Math.min(50.0, value));
  }

  public static float clampForGlassIntensitySetting() {
    float floatValue;
    if (INSTANCE == null) {
      floatValue = 0.38F;
    } else {
      WaterModule waterModule = INSTANCE;
      floatValue =
          Math.clamp(waterModule.glassIntensitySetting.getValue().intValue() / 100.0F, 0.0F, 2.0F);
    }
    return floatValue;
  }

  public static float matchesState() {
    return matchesStateForMenuBlurSetting() ? 18.0F : 0.0F;
  }

  public static int getAlpha() {
    Color color = getColor();
    return color.getAlpha() << 24 | color.getRed() << 16 | color.getGreen() << 8 | color.getBlue();
  }

  public static Color getColor() {
    if (INSTANCE == null) {
      return new Color(226, 190, 0, 255);
    }
    WaterModule waterModule = INSTANCE;
    return waterModule.colorSetting.getValue();
  }

  public static void setColor(Color color) {
    if (INSTANCE != null) {
      WaterModule waterModule = INSTANCE;
      waterModule.colorSetting.setValue(
          new Color(color.getRed(), color.getGreen(), color.getBlue(), 255));
    }
  }

  public static int getAlphaAndBackground() {
    Color color = getBackground();
    return color.getAlpha() << 24 | color.getRed() << 16 | color.getGreen() << 8 | color.getBlue();
  }

  public static Color getBackground() {
    if (INSTANCE == null) {
      return new Color(0, 0, 0, 255);
    }
    WaterModule waterModule = INSTANCE;
    Color value = waterModule.backgroundSetting.getValue();
    return value == null ? new Color(0, 0, 0, 255) : value;
  }

  public static boolean isAnimations() {
    if (INSTANCE == null) {
      return true;
    }
    WaterModule waterModule = INSTANCE;
    return waterModule.animationsSetting.getValue();
  }

  public static int getCount() {
    if (INSTANCE == null) {
      return 5;
    }
    try {
      WaterModule waterModule = INSTANCE;
      return Integer.parseInt(waterModule.menuSizeSetting.getValue());
    } catch (Exception failure) {
      return 5;
    }
  }

  public static String getString() {
    if (INSTANCE == null) {
      return "";
    }
    WaterModule waterModule = INSTANCE;
    String value = waterModule.spotifyClientIdSetting.getValue();
    return value != null ? value : "";
  }

  public static float isNaNForTracerWidthSetting() {
    if (INSTANCE == null) {
      return 2.0F;
    }
    double doubleValue = 2.0;
    try {
      WaterModule waterModule = INSTANCE;
      doubleValue = waterModule.tracerWidthSetting.getValue();
    } catch (Exception failure) {
    }
    if (Double.isNaN(doubleValue) || Double.isInfinite(doubleValue)) {
      doubleValue = 1.0;
    }
    doubleValue = Math.max(1.0, Math.min(6.0, doubleValue));
    return (float) doubleValue;
  }

  public static int getStartsWith(String text) {
    if (text == null) {
      return 344;
    }
    if (text.startsWith("KeyCode:")) {
      try {
        return Integer.parseInt(text.substring(8));
      } catch (NumberFormatException failure) {
        return 344;
      }
    } else {
      char character;
      switch (text) {
        case "RShift":
          character = 344;
          break;
        case "LShift":
          character = 340;
          break;
        case "RCtrl":
          character = 345;
          break;
        case "LCtrl":
          character = 341;
          break;
        case "RAlt":
          character = 346;
          break;
        case "LAlt":
          character = 342;
          break;
        case "Enter":
          character = 257;
          break;
        case "Tab":
          character = 258;
          break;
        case "Insert":
          character = 260;
          break;
        case "Delete":
          character = 261;
          break;
        case "Home":
          character = 268;
          break;
        case "End":
          character = 269;
          break;
        case "PageUp":
          character = 266;
          break;
        case "PageDn":
          character = 267;
          break;
        default:
          if (text.length() == 1) {
            character =
                (GLFW.glfwGetKeyScancode(text.charAt(0)) > 0 ? text.toUpperCase().charAt(0) : 'Ř');
          } else {
            label105:
            if (text.startsWith("F") && text.length() <= 3) {
              int intValue;
              try {
                int intValue2 = Integer.parseInt(text.substring(1));
                intValue = 290 + (intValue2 - 1);
              } catch (Exception failure2) {
                break label105;
              }
              return intValue;
            }
            label98:
            if (text.startsWith("KP")) {
              int intValue3;
              try {
                int intValue4 = Integer.parseInt(text.substring(2));
                intValue3 = 320 + intValue4;
              } catch (Exception failure3) {
                break label98;
              }
              return intValue3;
            }
            character = 344;
          }
      }
      return character;
    }
  }

  public static void ensureInitialized() {}
}
