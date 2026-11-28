package water.client.internal;

import java.awt.Color;
import water.client.module.FeatureModule;
import water.client.module.features.WaterModule;

public class GuiTheme {
  public int getAlpha() {
    return WaterModule.getAlpha();
  }

  public void setColor(int intValue) {
    WaterModule.setColor(new Color(intValue, true));
  }

  public String getString() {
    return "Water+";
  }

  public boolean matchesState() {
    return true;
  }

  public int computeCount() {
    return GuiColorMath.computeCount(this.getAlpha(), 0.12F);
  }

  public int getCount() {
    return this.computeCount();
  }

  public int getRGB() {
    return WaterModule.getRGBForPanelOpacitySetting();
  }

  public int getCountAndRGB() {
    return this.getRGB();
  }

  public int getCountAndHeaderStyle() {
    int intValue;
    switch (WaterModule.getHeaderStyle()) {
      case "Solid":
        intValue = WaterModule.getBackground().getRGB();
        break;
      case "Gradient":
        intValue = GuiColorMath.computeCount(this.getRGB(), this.getAlpha(), 0.22F);
        break;
      default:
        intValue = GuiColorMath.clamp(this.getRGB(), 0.28F);
    }
    return intValue;
  }

  public int getCountAndCountAndHeaderStyle() {
    return "Gradient".equals(WaterModule.getHeaderStyle())
        ? this.getRGB()
        : this.getCountAndHeaderStyle();
  }

  public float computeHashCode() {
    return WaterModule.computeHashCodeForPanelShapeSetting();
  }

  public float min() {
    return Math.min(13.0F, this.computeHashCode());
  }

  public int clamp() {
    int intValue =
        GuiColorMath.clamp(
            this.getAlpha(), "Filled".equals(WaterModule.getRowStyle()) ? 0.3F : 0.1F);
    FeatureModule.ensureInitialized();
    return intValue;
  }

  public int getRGBForGuiTheme() {
    return WaterModule.getRGBForGuiTextSetting();
  }

  public int clampAndRGB() {
    return GuiColorMath.clamp(WaterModule.getRGBForGuiTextSetting(), 0.65F);
  }

  public int primaryGetCount() {
    return -8946293;
  }

  public int getCountAndAlpha() {
    return this.getAlpha();
  }

  public int getCountForGuiTheme() {
    return this.primaryGetCount();
  }
}
