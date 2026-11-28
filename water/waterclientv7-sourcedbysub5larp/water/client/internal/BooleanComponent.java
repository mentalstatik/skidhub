package water.client.internal;

public class BooleanComponent extends SettingComponent {
  private final BooleanSettingView booleanSettingView;
  private final GuiAnimation guiAnimation = new GuiAnimation(150.0F, 0.0F);

  public BooleanComponent(GuiThemeState guiThemeState, BooleanSettingView booleanSettingView2) {
    super(guiThemeState, booleanSettingView2);
    this.booleanSettingView = booleanSettingView2;
    this.guiAnimation.updateSecondaryAmount(booleanSettingView2.getObject() ? 1.0F : 0.0F);
  }

  @Override
  public float height(GuiRenderer guiRenderer) {
    return 28.0F;
  }

  @Override
  public void render(GuiRenderer guiRenderer, float floatValue, float floatValue2) {
    GuiTheme guiTheme = this.getGuiTheme();
    float floatValue3 = this.y + 14.0F;
    this.guiAnimation.clamp(this.booleanSettingView.getObject() ? 1.0F : 0.0F);
    float floatValue4 = this.guiAnimation.clamp();
    boolean flag =
        floatValue >= this.x
            && floatValue <= this.x + this.amount
            && floatValue2 >= this.y
            && floatValue2 <= this.y + 28.0F;
    int count =
        GuiColorMath.computeCount(guiTheme.clampAndRGB(), guiTheme.computeCount(), floatValue4);
    if (flag) {
      GuiColorMath.computeCount(count, -1, 0.3F);
    }
    guiRenderer.matchesState(
        this.booleanSettingView.getString(),
        this.x,
        floatValue3,
        12.0F,
        guiTheme.getRGBForGuiTheme(),
        this.amount - 44.0F);
    guiRenderer.applyGuiRenderer(
        this.x + this.amount - 30.0F,
        floatValue3 - 7.0F,
        28.0F,
        14.0F,
        7.0F,
        GuiColorMath.computeCount(
            GuiColorMath.clamp(guiTheme.getRGBForGuiTheme(), 0.12F),
            guiTheme.getAlpha(),
            floatValue4));
    guiRenderer.applyGuiRenderer(
        this.x + this.amount - 23.0F + floatValue4 * 14.0F,
        floatValue3,
        4.0F,
        floatValue4 > 0.5F ? -15722464 : guiTheme.clampAndRGB());
  }

  @Override
  public boolean mouseClicked(float floatValue, float floatValue2, int intValue) {
    if (intValue == 0 && this.matchesAmount(floatValue, floatValue2)) {
      this.booleanSettingView.applyBooleanSettingView();
      this.booleanSettingView.getObject();
      return true;
    } else {
      return false;
    }
  }
}
