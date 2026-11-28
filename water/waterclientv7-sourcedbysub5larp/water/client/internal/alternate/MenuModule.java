package water.client.internal.alternate;

import java.util.Objects;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import water.client.internal.AlternateActionSetting;
import water.client.internal.AlternateModeSetting;
import water.client.internal.AlternateModule;
import water.client.internal.AlternateModuleCategory;
import water.client.internal.AwtFont;
import water.client.internal.ClientBootstrap;
import water.client.internal.ModuleInfo;
import water.client.module.FeatureModule;

@ModuleInfo(
    name = "Menu",
    description = "Controls how the client menu opens and closes.",
    category = AlternateModuleCategory.Client,
    bind = -1)
@Environment(EnvType.CLIENT)
public class MenuModule extends AlternateModule {
  public static MenuModule INSTANCE;
  public AlternateModeSetting animationSetting =
      new AlternateModeSetting("Animation", "Sliding", "None", "Smoothy", "Sliding", "Cascade");
  public AlternateModeSetting scaleSetting =
      new AlternateModeSetting("Scale", "Auto", "80%", "Auto", "120%");
  public AlternateModeSetting fontSetting =
      new AlternateModeSetting("Font", "Bliss Bloom", AwtFont.getStringArray());
  public AlternateActionSetting stretchSetting;

  public MenuModule() {
    this.stretchSetting = new AlternateActionSetting("Stretch", 0, this::resetSettings);
    this.addAll(this.animationSetting, this.scaleSetting, this.fontSetting, this.stretchSetting);
    INSTANCE = this;
  }

  private void resetSettings() {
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

  public static MenuModule getINSTANCE() {
    return INSTANCE;
  }

  public static AwtFont.Typeface getSettingsForBLISS_BLOOM() {
    MenuModule menuModule = INSTANCE;
    return menuModule == null
        ? AwtFont.Typeface.BLISS_BLOOM
        : AwtFont.computeTypeface(menuModule.fontSetting.getSettings());
  }

  public boolean canSettings(MenuModule.OpenAnimation openAnimation) {
    Objects.requireNonNull(openAnimation, "track");
    String settings = this.animationSetting.getSettings();
    boolean flag;
    switch (settings) {
      case "None":
        flag = false;
        break;
      case "Smoothy":
        flag =
            openAnimation == MenuModule.OpenAnimation.SCALE
                || openAnimation == MenuModule.OpenAnimation.FADE;
        break;
      case "Sliding":
        flag =
            openAnimation == MenuModule.OpenAnimation.SCALE
                || openAnimation == MenuModule.OpenAnimation.FADE
                || openAnimation == MenuModule.OpenAnimation.SLIDE;
        break;
      case "Cascade":
        flag =
            openAnimation == MenuModule.OpenAnimation.FADE
                || openAnimation == MenuModule.OpenAnimation.SCALE
                || openAnimation == MenuModule.OpenAnimation.CASCADE;
        break;
      default:
        flag = true;
    }
    FeatureModule.ensureInitialized();
    return flag;
  }

  public double getSettingsForScaleSetting() {
    String settings = this.scaleSetting.getSettings();
    double window = this.getWindow();
    if ("Auto".equals(settings)) {
      return window;
    }
    try {
      double doubleValue = Double.parseDouble(settings.replace("%", "")) / 100.0;
      if ("120%".equals(settings)) {
        doubleValue = 1.12;
      }
      return window * doubleValue;
    } catch (NumberFormatException failure) {
      return window;
    }
  }

  private double getWindow() {
    MinecraftClient instance = MinecraftClient.getInstance();
    if (instance != null && instance.getWindow() != null) {
      int framebufferWidth = instance.getWindow().getFramebufferWidth();
      int framebufferHeight = instance.getWindow().getFramebufferHeight();
      double doubleValue = framebufferWidth * framebufferHeight;
      double doubleValue2 = Math.sqrt(doubleValue / 3686400.0);
      doubleValue2 = Math.max(1.0, Math.min(1.2, doubleValue2));
      return Math.round(doubleValue2 * 20.0) / 20.0;
    } else {
      return 1.0;
    }
  }

  @Environment(EnvType.CLIENT)
  public enum OpenAnimation {
    FADE,
    SCALE,
    SLIDE,
    CASCADE;
  }
}
