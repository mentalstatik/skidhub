package water.client.internal;

import java.util.ArrayList;
import java.util.List;

public class ModeComponent extends SettingComponent {
  private int count = 1;

  private final ModeSettingView modeSettingView;
  private final List<float[]> list = new ArrayList<>();

  public ModeComponent(GuiThemeState guiThemeState, ModeSettingView modeSettingView2) {
    super(guiThemeState, modeSettingView2);
    this.modeSettingView = modeSettingView2;
  }

  @Override
  public float height(GuiRenderer guiRenderer) {
    if (guiRenderer == null) {
      guiRenderer = GuiRenderer.getGuiRenderer();
    }
    int index = 1;
    float floatValue = 0.0F;
    float floatValue2 = this.amount > 0.0F ? this.amount : 198.0F;
    for (String c : this.modeSettingView.getStrings()) {
      float floatValue3 = Math.min(floatValue2, guiRenderer.matchesState(c, 11.5F) + 16.0F);
      if (floatValue > 0.0F && floatValue + floatValue3 > floatValue2) {
        index++;
        floatValue = 0.0F;
      }
      floatValue += floatValue3 + 6.0F;
    }
    return 22 + index * 24;
  }

  @Override
  public void render(GuiRenderer guiRenderer, float floatValue, float floatValue2) {
    GuiTheme guiTheme = this.getGuiTheme();
    guiRenderer.text(
        this.modeSettingView.getString(), this.x, this.y + 9.0F, 12.0F, guiTheme.clampAndRGB());
    this.list.clear();
    float x = this.x;
    float floatValue3 = this.y + 30.0F;
    for (String c : this.modeSettingView.getStrings()) {
      float floatValue4 = Math.min(this.amount, guiRenderer.matchesState(c, 11.5F) + 16.0F);
      if (x > this.x && x + floatValue4 > this.x + this.amount) {
        x = this.x;
        floatValue3 += 24.0F;
      }
      boolean flag = this.modeSettingView.matchesString(c);
      boolean flag2 =
          floatValue >= x
              && floatValue <= x + floatValue4
              && floatValue2 >= floatValue3 - 10.0F
              && floatValue2 <= floatValue3 + 10.0F;
      guiRenderer.applyGuiRenderer(
          x,
          floatValue3 - 10.0F,
          floatValue4,
          20.0F,
          5.0F,
          GuiColorMath.clamp(
              flag ? guiTheme.getAlpha() : guiTheme.getRGBForGuiTheme(),
              flag ? 0.17F : (flag2 ? 0.1F : 0.045F)));
      guiRenderer.matchesState(
          c,
          x + 8.0F,
          floatValue3,
          11.5F,
          flag ? guiTheme.computeCount() : guiTheme.clampAndRGB(),
          floatValue4 - 16.0F);
      this.list.add(new float[] {x, floatValue3 - 10.0F, floatValue4});
      x += floatValue4 + 6.0F;
    }
  }

  @Override
  public boolean mouseClicked(float floatValue, float floatValue2, int intValue) {
    if (intValue != 0) {
      return false;
    }
    var strings = this.modeSettingView.getStrings();
    for (int index = 0; index < this.list.size() && index < strings.size(); index++) {
      float[] floatValues = this.list.get(index);
      if (floatValue >= floatValues[0]
          && floatValue <= floatValues[0] + floatValues[2]
          && floatValue2 >= floatValues[1]
          && floatValue2 <= floatValues[1] + 20.0F) {
        this.modeSettingView.resetTertiaryEnabled(strings.get(index));
        return true;
      }
    }
    return false;
  }
}
