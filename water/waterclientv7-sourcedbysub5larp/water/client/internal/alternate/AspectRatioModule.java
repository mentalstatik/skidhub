package water.client.internal.alternate;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import water.client.internal.AlternateModeSetting;
import water.client.internal.AlternateModule;
import water.client.internal.AlternateModuleCategory;
import water.client.internal.AlternateNumberSetting;
import water.client.internal.ClientBootstrap;
import water.client.internal.ModuleInfo;
import water.client.internal.ScaledResolution;

@ModuleInfo(
    name = "Aspect Ratio",
    description = "Modifies the screen aspect ratio for a stretched or custom FOV effect",
    category = AlternateModuleCategory.Render,
    bind = -1)
@Environment(EnvType.CLIENT)
public class AspectRatioModule extends AlternateModule {
  public static final AlternateModeSetting screenRatioSetting =
      new AlternateModeSetting(
          "Screen Ratio",
          "16:9",
          "16:9",
          "4:3",
          "1:1",
          "16:10",
          "21:9",
          "32:9",
          "5:4",
          "2:1",
          "Custom");
  public static final AlternateNumberSetting customValueSetting =
      new AlternateNumberSetting("Custom Value", 2.0F, 1.0F, 3.0F, 0.1F, false)
          .setBooleanValues(() -> !screenRatioSetting.equalsIgnoreCase("Custom"));

  public AspectRatioModule() {
    this.addAll(screenRatioSetting, customValueSetting);
  }

  public static float computeHashCode() {
    ScaledResolution scaledResolution = new ScaledResolution(instance);
    if (!ClientBootstrap.INSTANCE.manager.computeGetClass(AspectRatioModule.class).enabled) {
      return 0.0F;
    }
    float floatValue =
        (float) scaledResolution.getWidthForWidth() / scaledResolution.getHeightForHeight();
    String settings = screenRatioSetting.getSettings();
    float floatValue2;
    switch (settings) {
      case "16:9":
        floatValue2 = 1.7777778F;
        break;
      case "4:3":
        floatValue2 = 1.3333334F;
        break;
      case "1:1":
        floatValue2 = 1.0F;
        break;
      case "16:10":
        floatValue2 = 1.6F;
        break;
      case "21:9":
        floatValue2 = 2.3333333F;
        break;
      case "32:9":
        floatValue2 = 3.5555556F;
        break;
      case "5:4":
        floatValue2 = 1.25F;
        break;
      case "2:1":
        floatValue2 = 2.0F;
        break;
      default:
        floatValue2 = customValueSetting.getSettings();
    }
    return floatValue2 - floatValue;
  }

  public static void ensureInitialized() {}
}
