package water.client.internal;

public class BindComponent extends SettingComponent {
  private final ActionSettingView actionSettingView;
  private static final String c = ": ";

  public BindComponent(GuiThemeState guiThemeState, ActionSettingView actionSettingView2) {
    super(guiThemeState, actionSettingView2);
    this.actionSettingView = actionSettingView2;
  }

  @Override
  public float height(GuiRenderer guiRenderer) {
    return 34.0F;
  }

  @Override
  public void render(GuiRenderer guiRenderer, float floatValue, float floatValue2) {
    guiRenderer.applyGuiRenderer(
        this.x, this.y, this.amount, 30.0F, 6.0F, this.getGuiTheme().clamp());
    guiRenderer.matchesState(
        this.actionSettingView.getString() + c + this.actionSettingView.getObject(),
        this.x + 6.0F,
        this.y + 15.0F,
        12.0F,
        this.getGuiTheme().getRGBForGuiTheme(),
        this.amount - 12.0F);
  }

  @Override
  public boolean mouseClicked(float floatValue, float floatValue2, int intValue) {
    if (intValue == 0 && this.matchesAmount(floatValue, floatValue2)) {
      this.actionSettingView.runnable.run();
      return true;
    } else {
      return false;
    }
  }
}
