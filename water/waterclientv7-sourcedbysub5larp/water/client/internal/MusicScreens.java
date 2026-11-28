package water.client.internal;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import org.lwjgl.glfw.GLFW;
import water.client.module.ModuleManager;
import water.client.module.features.MusicHUDModule;

public final class MusicScreens {
  public static final MusicScreens INSTANCE = new MusicScreens();
  private String string;
  private int count;
  private int primaryCount;
  private boolean enabled;
  private float floatValue;
  private float floatValueAmount;
  private String primaryString;
  private int secondaryCount;
  private int tertiaryCount;
  private float amount;
  public static volatile boolean primaryEnabled = false;

  private MusicScreens() {
    Object value = null;
    this.string = (String) value;
    this.enabled = false;
    this.floatValue = Float.NaN;
    this.floatValueAmount = Float.NaN;
    Object value2 = null;
    this.primaryString = (String) value2;
  }

  public boolean canScreen(double doubleValue, double doubleValue2, int intValue) {
    BlockSelectionController.getFeatureModuleArray();
    if (intValue != 0 && intValue != 1) {
      return false;
    }
    for (water.client.module.features.HudModule.Element STAFF_LIST :
        water.client.module.features.HudModule.Element.values()) {
      if (water.client.module.features.HudModule.isEnabled(STAFF_LIST)) {
        if (isEnabled(STAFF_LIST)) {
          int[] intValues = getWindow(STAFF_LIST);
          int intValue2 = getWindowWithElement(STAFF_LIST);
          int intValue3 = getWindowAndFeatureModuleArray(STAFF_LIST);
          if (intValue == 0) {
            if (canFeatureModuleArray(doubleValue, doubleValue2, intValues, intValue2, intValue3)) {
              this.primaryString = STAFF_LIST.name();
              this.secondaryCount = ((int) doubleValue);
              this.tertiaryCount = ((int) doubleValue2);
              this.amount = getOrDefault(STAFF_LIST);
              this.enabled = false;
              Object value = null;
              this.string = (String) value;
              primaryEnabled = true;
              return true;
            }
          }
          if (doubleValue >= intValues[0]
              && doubleValue <= intValues[0] + intValue2
              && doubleValue2 >= intValues[1]
              && doubleValue2 <= intValues[1] + intValue3) {
            if (intValue == 1
                && STAFF_LIST == water.client.module.features.HudModule.Element.SPOTIFY_HUD) {
              MinecraftClient instance = MinecraftClient.getInstance();
              if (instance != null) {
                instance.setScreen(new SpotifyScreen(instance.currentScreen));
              }
              return true;
            }
            if (intValue == 0) {
              this.string = STAFF_LIST.name();
              this.count = ((int) (doubleValue - intValues[0]));
              this.primaryCount = ((int) (doubleValue2 - intValues[1]));
              this.enabled = true;
              Object value2 = null;
              this.primaryString = (String) value2;
              primaryEnabled = true;
              return true;
            }
          }
        }
      }
    }
    if (intValue == 0) {
      Object value3 = null;
      this.string = (String) value3;
      this.enabled = false;
      Object value4 = null;
      this.primaryString = (String) value4;
    }
    return false;
  }

  public boolean canFeatureModuleArray() {
    BlockSelectionController.getFeatureModuleArray();
    if (this.string != null) {
      if (this.enabled) {
        return true;
      }
    }
    return this.primaryString != null;
  }

  public boolean matchesState() {
    return this.primaryString != null;
  }

  public void getWindow(double doubleValue, double doubleValue2) {
    BlockSelectionController.getFeatureModuleArray();
    MinecraftClient instance = MinecraftClient.getInstance();
    boolean flag =
        instance != null
            && instance.getWindow() != null
            && GLFW.glfwGetMouseButton(instance.getWindow().getHandle(), 0) == 1;
    if (!flag) {
      this.resetString();
    } else {
      if (this.primaryString != null) {
        try {
          water.client.module.features.HudModule.Element element =
              water.client.module.features.HudModule.Element.valueOf(this.primaryString);
          double doubleValue3 = doubleValue - this.secondaryCount;
          double doubleValue4 = doubleValue2 - this.tertiaryCount;
          float floatValue2 =
              Math.max(
                  0.5F,
                  Math.min(3.0F, this.amount + (float) ((doubleValue3 + doubleValue4) * 0.006F)));
          water.client.module.features.HudModule.clamp(element, floatValue2);
        } catch (Exception failure) {
        }
      } else {
        if (this.string != null) {
          if (this.enabled) {
            try {
              water.client.module.features.HudModule.Element STAFF_LIST =
                  water.client.module.features.HudModule.Element.valueOf(this.string);
              float window = water.client.module.features.HudModule.getWindow(STAFF_LIST);
              float floatValue3 = (float) doubleValue;
              float floatValue4 = floatValue3 - this.count;
              floatValue3 = (float) doubleValue2;
              float floatValue5 = floatValue3 - this.primaryCount;
              this.floatValue = Float.NaN;
              this.floatValueAmount = Float.NaN;
              if (instance != null && instance.getWindow() != null) {
                int scaledWidth = instance.getWindow().getScaledWidth();
                int scaledHeight = instance.getWindow().getScaledHeight();
                int intValue = getWindowWithElement(STAFF_LIST);
                int intValue2 = getWindowAndFeatureModuleArray(STAFF_LIST);
                float floatValue6 = scaledWidth / 2.0F;
                float floatValueAmount2 = scaledHeight / 2.0F;
                if (Math.abs(floatValue4 + intValue / 2.0F - floatValue6) <= 7.0F) {
                  floatValue4 = floatValue6 - intValue / 2.0F;
                  this.floatValue = floatValue6;
                }
                if (Math.abs(floatValue5 + intValue2 / 2.0F - floatValueAmount2) <= 7.0F) {
                  floatValue5 = floatValueAmount2 - intValue2 / 2.0F;
                  this.floatValueAmount = floatValueAmount2;
                }
              }
              if (STAFF_LIST == water.client.module.features.HudModule.Element.SPOTIFY_HUD) {
                int intValue3 = Math.round(floatValue4);
                int intValue4 = Math.round(floatValue5);
                if (instance != null && instance.getWindow() != null) {
                  int scaledWidth2 = instance.getWindow().getScaledWidth();
                  int scaledHeight2 = instance.getWindow().getScaledHeight();
                  int intValue5 = MusicHUDModule.round();
                  int intValue6 = MusicHUDModule.roundAndMatchesState();
                  intValue3 = Math.max(0, Math.min(intValue3, scaledWidth2 - intValue5));
                  intValue4 = Math.max(0, Math.min(intValue4, scaledHeight2 - intValue6));
                }
                water.client.module.features.HudModule.resetTertiaryEnabled(
                    STAFF_LIST, intValue3, intValue4);
              } else {
                int intValue7 = Math.round(floatValue4 / window);
                int intValue8 = Math.round(floatValue5 / window);
                if (instance != null && instance.getWindow() != null) {
                  int scaledWidth3 = instance.getWindow().getScaledWidth();
                  int scaledHeight3 = instance.getWindow().getScaledHeight();
                  int[] intValues =
                      STAFF_LIST == water.client.module.features.HudModule.Element.MODULE_LIST
                          ? water.client.module.features.HudModule.getWindow()
                          : water.client.module.features.HudModule.getWindowWithElement(STAFF_LIST);
                  int intValue9 = intValues[2];
                  int intValue10 = intValues[3];
                  if (intValue9 < 1) {
                    intValue9 = 1;
                  }
                  if (intValue10 < 1) {
                    intValue10 = 1;
                  }
                  if (scaledWidth3 > 0) {
                    intValue7 =
                        Math.max(
                            0,
                            Math.min(
                                intValue7, (int) ((scaledWidth3 - intValue9 * window) / window)));
                  }
                  if (scaledHeight3 > 0) {
                    intValue8 =
                        Math.max(
                            0,
                            Math.min(
                                intValue8, (int) ((scaledHeight3 - intValue10 * window) / window)));
                  }
                }
                if (STAFF_LIST == water.client.module.features.HudModule.Element.MODULE_LIST) {
                  int[] window2 = water.client.module.features.HudModule.getWindow();
                  water.client.module.features.HudModule.resetTertiaryEnabled(
                      STAFF_LIST, intValue7 + window2[2], intValue8);
                } else {
                  water.client.module.features.HudModule.resetTertiaryEnabled(
                      STAFF_LIST, intValue7, intValue8);
                }
              }
            } catch (Exception failure2) {
            }
            return;
          }
        }
      }
    }
  }

  public void resetString() {
    Object value = null;
    this.string = (String) value;
    this.enabled = false;
    Object value2 = null;
    this.primaryString = (String) value2;
    primaryEnabled = false;
    this.floatValue = Float.NaN;
    this.floatValueAmount = Float.NaN;
  }

  public boolean isFinite(double doubleValue, double doubleValue2, double doubleValue3) {
    BlockSelectionController.getFeatureModuleArray();
    if (Double.isFinite(doubleValue3) && doubleValue3 != 0.0 && !this.canFeatureModuleArray()) {
      water.client.module.features.HudModule.Element[] elementArray =
          water.client.module.features.HudModule.Element.values();
      for (int index = elementArray.length - 1; index >= 0; index--) {
        water.client.module.features.HudModule.Element STAFF_LIST = elementArray[index];
        if (water.client.module.features.HudModule.isEnabled(STAFF_LIST)) {
          int[] intValues = getWindow(STAFF_LIST);
          if (!(doubleValue < intValues[0])) {
            int intValue = intValues[0];
            if (!(doubleValue > intValue + getWindowWithElement(STAFF_LIST))
                && !(doubleValue2 < intValues[1])) {
              intValue = intValues[1];
              if (!(doubleValue2 > intValue + getWindowAndFeatureModuleArray(STAFF_LIST))) {
                ModuleManager INSTANCE2 = ModuleManager.INSTANCE;
                INSTANCE2.resetCount();
                try {
                  water.client.module.features.HudModule.clamp(
                      STAFF_LIST,
                      Math.clamp(
                          water.client.module.features.HudModule.getWindow(STAFF_LIST)
                              + (float) (doubleValue3 * 0.08),
                          0.5F,
                          3.0F));
                  if (STAFF_LIST != water.client.module.features.HudModule.Element.SPOTIFY_HUD) {
                    float window = water.client.module.features.HudModule.getWindow(STAFF_LIST);
                    int[] windowWithElement =
                        water.client.module.features.HudModule.getWindowWithElement(STAFF_LIST);
                    int intValue2 = Math.round(intValues[0] / window);
                    if (STAFF_LIST == water.client.module.features.HudModule.Element.MODULE_LIST) {
                      intValue2 += windowWithElement[2];
                    }
                    water.client.module.features.HudModule.resetTertiaryEnabled(
                        STAFF_LIST, intValue2, Math.round(intValues[1] / window));
                    water.client.module.features.HudModule.getWindowWithElement(STAFF_LIST);
                  }
                } finally {
                  INSTANCE2.writeForModuleManager();
                }
                return true;
              }
            }
          }
        }
      }
      return false;
    } else {
      return false;
    }
  }

  public void isFinite(DrawContext drawContext) {
    BlockSelectionController.getFeatureModuleArray();
    MinecraftClient instance = MinecraftClient.getInstance();
    if (instance != null) {
      if (this.enabled) {
        if (this.string != null) {
          if (Float.isFinite(this.floatValue)) {
            int intValue = Math.round(this.floatValue);
            drawContext.fill(
                intValue - 1, 0, intValue + 1, instance.getWindow().getScaledHeight(), -218103809);
          }
          if (Float.isFinite(this.floatValueAmount)) {
            int intValue2 = Math.round(this.floatValueAmount);
            drawContext.fill(
                0, intValue2 - 1, instance.getWindow().getScaledWidth(), intValue2 + 1, -218103809);
          }
        }
      }
    }
  }

  private static boolean canFeatureModuleArray(
      double doubleValue, double doubleValue2, int[] intValues, int intValue, int intValue2) {
    BlockSelectionController.getFeatureModuleArray();
    return doubleValue >= intValues[0] + intValue - 8
        && doubleValue <= intValues[0] + intValue
        && doubleValue2 >= intValues[1] + intValue2 - 8
        && doubleValue2 <= intValues[1] + intValue2;
  }

  private static float getOrDefault(water.client.module.features.HudModule.Element STAFF_LIST) {
    return water.client.module.features.HudModule.getWindow(STAFF_LIST);
  }

  private static boolean isEnabled(water.client.module.features.HudModule.Element element) {
    return water.client.module.features.HudModule.isEnabled(element);
  }

  private static int[] getWindow(water.client.module.features.HudModule.Element STAFF_LIST) {
    BlockSelectionController.getFeatureModuleArray();
    float window = water.client.module.features.HudModule.getWindow(STAFF_LIST);
    if (STAFF_LIST == water.client.module.features.HudModule.Element.MODULE_LIST) {
      int[] window2 = water.client.module.features.HudModule.getWindow();
      return new int[] {Math.round(window2[0] * window), Math.round(window2[1] * window)};
    }
    if (STAFF_LIST == water.client.module.features.HudModule.Element.SPOTIFY_HUD) {
      int[] ifAbsentForELEMENTS =
          water.client.module.features.HudModule.computeIfAbsentForELEMENTS(STAFF_LIST);
      MinecraftClient instance = MinecraftClient.getInstance();
      if (instance != null && instance.getWindow() != null) {
        int intValue = Math.max(0, instance.getWindow().getScaledWidth() - MusicHUDModule.round());
        int intValue2 =
            Math.max(
                0, instance.getWindow().getScaledHeight() - MusicHUDModule.roundAndMatchesState());
        return new int[] {
          Math.max(0, Math.min(ifAbsentForELEMENTS[0], intValue)),
          Math.max(0, Math.min(ifAbsentForELEMENTS[1], intValue2))
        };
      } else {
        return new int[] {ifAbsentForELEMENTS[0], ifAbsentForELEMENTS[1]};
      }
    } else {
      int[] windowWithElement =
          water.client.module.features.HudModule.getWindowWithElement(STAFF_LIST);
      return new int[] {
        Math.round(windowWithElement[0] * window), Math.round(windowWithElement[1] * window)
      };
    }
  }

  private static int getWindowWithElement(
      water.client.module.features.HudModule.Element STAFF_LIST) {
    BlockSelectionController.getFeatureModuleArray();
    float window = water.client.module.features.HudModule.getWindow(STAFF_LIST);
    if (STAFF_LIST == water.client.module.features.HudModule.Element.MODULE_LIST) {
      return Math.round(water.client.module.features.HudModule.getWindow()[2] * window);
    } else {
      return STAFF_LIST == water.client.module.features.HudModule.Element.SPOTIFY_HUD
          ? MusicHUDModule.round()
          : Math.round(
              water.client.module.features.HudModule.getWindowWithElement(STAFF_LIST)[2] * window);
    }
  }

  private static int getWindowAndFeatureModuleArray(
      water.client.module.features.HudModule.Element STAFF_LIST) {
    BlockSelectionController.getFeatureModuleArray();
    float window = water.client.module.features.HudModule.getWindow(STAFF_LIST);
    if (STAFF_LIST == water.client.module.features.HudModule.Element.MODULE_LIST) {
      return Math.round(water.client.module.features.HudModule.getWindow()[3] * window);
    } else {
      return STAFF_LIST == water.client.module.features.HudModule.Element.SPOTIFY_HUD
          ? MusicHUDModule.roundAndMatchesState()
          : Math.round(
              water.client.module.features.HudModule.getWindowWithElement(STAFF_LIST)[3] * window);
    }
  }
}
