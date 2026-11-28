package water.client.module.features;

import java.util.Locale;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.text.Text;
import org.joml.Matrix4f;
import water.client.internal.ModeSetting;
import water.client.internal.SettingValue;
import water.client.internal.ZoomProjection;
import water.client.module.FeatureCategory;
import water.client.module.FeatureModule;

public final class LinoZoomModule extends FeatureModule {
  private static LinoZoomModule INSTANCE;
  private final ModeSetting aspectRatioSetting =
      new ModeSetting(
          "Aspect Ratio", "4:3", "Native", "4:3", "5:4", "16:9", "16:10", "21:9", "Custom");
  private final SettingValue<Float> ratioWidthSetting =
      new SettingValue<>("Ratio Width", 4.0F, 1.0F, 32.0F);
  private final SettingValue<Float> ratioHeightSetting =
      new SettingValue<>("Ratio Height", 3.0F, 1.0F, 32.0F);
  private final SettingValue<Boolean> viewModelSetting = new SettingValue<>("View Model", true);
  private final SettingValue<Boolean> correctHandStretchSetting =
      new SettingValue<>("Correct Hand Stretch", true);
  private final SettingValue<Float> handXSetting = new SettingValue<>("Hand X", 0.0F, -2.0F, 2.0F);
  private final SettingValue<Float> handYSetting = new SettingValue<>("Hand Y", 0.0F, -2.0F, 2.0F);
  private final SettingValue<Float> handZSetting = new SettingValue<>("Hand Z", 0.0F, -2.0F, 2.0F);
  private final SettingValue<Float> handWidthSetting =
      new SettingValue<>("Hand Width", 1.0F, 0.1F, 3.0F);
  private final SettingValue<Float> handHeightSetting =
      new SettingValue<>("Hand Height", 1.0F, 0.1F, 3.0F);
  private final SettingValue<Float> handDepthSetting =
      new SettingValue<>("Hand Depth", 1.0F, 0.1F, 3.0F);
  private final SettingValue<Boolean> insertLiveEditorSetting =
      new SettingValue<>("Insert Live Editor", true);
  private boolean enabled;

  public LinoZoomModule() {
    super("Lino Zoom", FeatureCategory.RENDER);
    INSTANCE = this;
    this.addSetting(this.aspectRatioSetting);
    this.addSetting(
        this.ratioWidthSetting.visibleWhen(
            () -> this.aspectRatioSetting.equalsIgnoreCase("Custom")));
    this.addSetting(
        this.ratioHeightSetting.visibleWhen(
            () -> this.aspectRatioSetting.equalsIgnoreCase("Custom")));
    this.addSetting(this.viewModelSetting);
    SettingValue[] settingValueArray =
        new SettingValue[] {
          this.correctHandStretchSetting,
          this.handXSetting,
          this.handYSetting,
          this.handZSetting,
          this.handWidthSetting,
          this.handHeightSetting,
          this.handDepthSetting,
          this.insertLiveEditorSetting
        };
    for (int index = 0; index < 8; index++) {
      SettingValue settingValue = settingValueArray[index];
      this.addSetting(settingValue.visibleWhen(this.viewModelSetting::getValue));
    }
  }

  public static boolean isEnabledForINSTANCE() {
    return INSTANCE != null && INSTANCE.isEnabled();
  }

  private float clamp(float floatValue) {
    float floatValue2;
    switch (this.aspectRatioSetting.getValue()) {
      case "4:3":
        floatValue2 = 1.3333334F;
        break;
      case "5:4":
        floatValue2 = 1.25F;
        break;
      case "16:9":
        floatValue2 = 1.7777778F;
        break;
      case "16:10":
        floatValue2 = 1.6F;
        break;
      case "21:9":
        floatValue2 = 2.3333333F;
        break;
      case "Custom":
        floatValue2 =
            Math.clamp(this.ratioWidthSetting.getValue(), 1.0F, 32.0F)
                / Math.clamp(this.ratioHeightSetting.getValue(), 1.0F, 32.0F);
        break;
      default:
        floatValue2 = floatValue;
    }
    return floatValue2;
  }

  public static Matrix4f getWindow(Matrix4f mat) {
    if (isEnabledForINSTANCE() && mat != null && instance.getWindow().getFramebufferHeight() > 0) {
      float floatValue =
          (float) instance.getWindow().getFramebufferWidth()
              / instance.getWindow().getFramebufferHeight();
      return ZoomProjection.isFinite(mat, INSTANCE.clamp(floatValue));
    } else {
      return mat;
    }
  }

  public static int isEnabled(int intValue, int intValue2) {
    if (isEnabledForINSTANCE() && intValue > 0 && intValue2 > 0) {
      float floatValue = intValue2;
      float floatValue2 = (float) intValue / intValue2;
      return Math.max(1, Math.round(floatValue * INSTANCE.clamp(floatValue2)));
    } else {
      return intValue;
    }
  }

  public static void getWindow(MatrixStack matrixStack) {
    if (isEnabledForINSTANCE() && INSTANCE.viewModelSetting.getValue()) {
      float x = 1.0F;
      if (INSTANCE.correctHandStretchSetting.getValue()
          && instance.getWindow().getFramebufferHeight() > 0) {
        float floatValue =
            (float) instance.getWindow().getFramebufferWidth()
                / instance.getWindow().getFramebufferHeight();
        if (floatValue > 0.0F) {
          x = INSTANCE.clamp(floatValue) / floatValue;
        }
      }
      matrixStack.scale(x, 1.0F, 1.0F);
      matrixStack.translate(
          INSTANCE.handXSetting.getValue(),
          INSTANCE.handYSetting.getValue(),
          INSTANCE.handZSetting.getValue());
      matrixStack.scale(
          INSTANCE.handWidthSetting.getValue(),
          INSTANCE.handHeightSetting.getValue(),
          INSTANCE.handDepthSetting.getValue());
    }
  }

  public static boolean isEnabled(int intValue, int intValue2, int intValue3) {
    if (!isEnabledForINSTANCE()
        || instance.player == null
        || instance.currentScreen != null
        || !INSTANCE.viewModelSetting.getValue()
        || !INSTANCE.insertLiveEditorSetting.getValue()) {
      return false;
    }
    if (intValue == 260) {
      if (intValue2 == 1) {
        INSTANCE.enabled = !INSTANCE.enabled;
        INSTANCE.sendMessage();
      }
      return true;
    } else {
      if (!INSTANCE.enabled) {
        return false;
      }
      if (intValue == 256) {
        if (intValue2 == 1) {
          INSTANCE.enabled = false;
          INSTANCE.sendMessage();
        }
        return true;
      } else {
        if (!(intValue == 263 || intValue == 262)
            && !(intValue == 265 || intValue == 264)
            && !(intValue == 266 || intValue == 267)) {
          return false;
        }
        if (intValue2 == 0) {
          return true;
        }
        boolean flag = (intValue3 & 2) != 0;
        SettingValue settingValue =
            (intValue == 263 || intValue == 262)
                ? (flag ? INSTANCE.handWidthSetting : INSTANCE.handXSetting)
                : ((intValue == 265 || intValue == 264)
                    ? (flag ? INSTANCE.handHeightSetting : INSTANCE.handYSetting)
                    : (flag ? INSTANCE.handDepthSetting : INSTANCE.handZSetting));
        settingValue.setValue(
            Math.clamp(
                (Float) settingValue.getValue()
                    + (intValue != 263 && intValue != 264 && intValue != 267 ? 1.0F : -1.0F)
                        * ((intValue3 & 1) != 0 ? 0.1F : 0.01F),
                (Float) settingValue.getMinimum(),
                (Float) settingValue.getMaximum()));
        INSTANCE.sendMessage();
        return true;
      }
    }
  }

  private void sendMessage() {
    if (instance.player != null) {
      instance.player.sendMessage(
          Text.literal(
              this.enabled
                  ? String.format(
                      Locale.ROOT,
                      "Lino Zoom | Arrows: move | Ctrl: resize | Shift: faster | PgUp/PgDn: depth |"
                          + " Insert: done | XYZ %.2f %.2f %.2f | Scale %.2f %.2f %.2f",
                      this.handXSetting.getValue(),
                      this.handYSetting.getValue(),
                      this.handZSetting.getValue(),
                      this.handWidthSetting.getValue(),
                      this.handHeightSetting.getValue(),
                      this.handDepthSetting.getValue())
                  : "Lino Zoom | View model saved"),
          true);
    }
  }

  @Override
  public void onTick() {
    if (this.enabled
        && (instance.player == null
            || instance.currentScreen != null
            || !this.viewModelSetting.getValue()
            || !this.insertLiveEditorSetting.getValue())) {
      this.enabled = false;
    }
    if (this.enabled && instance.player.age % 20 == 0) {
      this.sendMessage();
    }
  }

  @Override
  public void onDisable() {
    this.enabled = false;
  }
}
