package water.client.legacy.module;

import java.awt.Color;
import net.minecraft.client.gl.Framebuffer;
import water.client.internal.BooleanSetting;
import water.client.internal.ColorSetting;
import water.client.internal.FogBlurRenderer;
import water.client.internal.GlStateSnapshot;
import water.client.internal.ModeValue;
import water.client.internal.NumberValue;
import water.client.internal.ThemeSettings;
import water.client.legacy.LegacyCategory;
import water.client.legacy.LegacyModule;
import water.client.legacy.LegacyModuleManager;

public class FogBlurModule extends LegacyModule {
  private static FogBlurModule INSTANCE;
  private final NumberValue blurStrengthSetting =
      this.getRunnable(
          new NumberValue(
              "Сила размытия", "Сила размытия для эффекта тумана", 6.0, 1.0, 20.0, 1.0));
  private final NumberValue fogDistanceSetting =
      this.getRunnable(
          new NumberValue(
              "Дистанция тумана",
              "На какой дистанции начинается эффект тумана",
              50.0,
              0.0,
              200.0,
              5.0));
  private final ModeValue colorModeSetting =
      this.getRunnable(
          new ModeValue(
              "Режим цвета", "Режим окрашивания тумана", "Радуга", "Радуга", "Клиент", "Кастом"));
  private final BooleanSetting secondColorSetting;
  private final ColorSetting colorSetting;
  private final ColorSetting color2Setting;
  private final NumberValue colorOpacitySetting;

  public FogBlurModule() {
    super(
        "Fog Blur",
        "Размывает удалённые пиксели мира по глубине, создавая эффект тумана.",
        LegacyCategory.VISUALS);
    BooleanSetting booleanSetting =
        new BooleanSetting("Второй цвет", "Использовать второй цвет в режиме Кастом", false);
    this.secondColorSetting =
        this.getRunnable(
            booleanSetting.withVisibility(
                () -> {
                  return this.colorModeSetting.is("Кастом");
                }));
    ColorSetting colorSetting2 =
        new ColorSetting("Цвет", "Основной цвет тумана", new Color(255, 255, 255));
    this.colorSetting =
        this.getRunnable(
            colorSetting2.computeColorSetting(
                () -> {
                  return this.colorModeSetting.is("Кастом");
                }));
    ColorSetting colorSetting3 =
        new ColorSetting("Цвет 2", "Второй цвет тумана", new Color(87, 87, 87, 129));
    this.color2Setting =
        this.getRunnable(
            colorSetting3.computeColorSetting(
                () -> {
                  if (this.colorModeSetting.is("Кастом")) {
                    if (this.secondColorSetting.getValue()) {
                      return true;
                    }
                  }
                  return false;
                }));
    this.colorOpacitySetting =
        this.getRunnable(
            new NumberValue(
                "Прозрачность цвета", "Прозрачность окрашивания тумана", 30.0, 1.0, 100.0, 1.0));
    INSTANCE = this;
  }

  public static FogBlurModule getINSTANCEForINSTANCE() {
    if (INSTANCE == null) {
      INSTANCE = LegacyModuleManager.getINSTANCE().isInstance(FogBlurModule.class);
    }
    return INSTANCE;
  }

  @Override
  protected void onDisable() {
    FogBlurRenderer.resetGpuTextureView();
  }

  public int getCount() {
    return -1;
  }

  public void getFloat(Framebuffer framebuffer) {
    if (this.instance.player != null
        && this.instance.world != null
        && this.instance.gameRenderer != null) {
      if (!FogBlurRenderer.isEnabled()) {
        int color = this.getColor();
        float floatValue = this.colorOpacitySetting.getFloat() / 100.0F;
        FogBlurRenderer.isFinite(
            (color >> 16 & 0xFF) / 255.0F,
            (color >> 8 & 0xFF) / 255.0F,
            (color & 0xFF) / 255.0F,
            floatValue);
        float value = this.blurStrengthSetting.getFloat();
        float floatValue2 = Math.max(1.0F, this.fogDistanceSetting.getFloat());
        FogBlurRenderer.getColorAttachment(framebuffer, value, floatValue2);
      }
    }
  }

  public boolean matchesState() {
    return false;
  }

  private int getColor() {
    if (this.colorModeSetting.is("Клиент")) {
      InterfaceModule instanceForINSTANCE = InterfaceModule.getINSTANCEForINSTANCE();
      return instanceForINSTANCE != null
          ? instanceForINSTANCE.computeCountForInterfaceModule()
          : -1;
    }
    if (this.colorModeSetting.is("Кастом")) {
      int color = this.colorSetting.getColor();
      if (!this.secondColorSetting.getValue()) {
        return color;
      }
      float floatValue = 0.5F + 0.5F * (float) Math.sin(System.currentTimeMillis() / 1200.0);
      return GlStateSnapshot.computeCount(color, this.color2Setting.getColor(), floatValue);
    } else {
      return ThemeSettings.computeCount();
    }
  }

  public float getAmount() {
    return 1.0F;
  }

  public boolean matchesStateForFogBlurModule() {
    return false;
  }
}
