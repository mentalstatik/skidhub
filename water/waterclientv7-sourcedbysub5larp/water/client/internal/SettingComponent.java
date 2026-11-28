package water.client.internal;

public abstract class SettingComponent {
  protected final GuiThemeState guiThemeState;
  private final SettingView<?> settingView;
  protected float x;
  protected float y;
  protected float amount;

  protected SettingComponent(GuiThemeState guiThemeState2, SettingView<?> settingView2) {
    this.guiThemeState = guiThemeState2;
    this.settingView = settingView2;
  }

  public boolean matchesState() {
    return this.settingView == null || this.settingView.matchesState();
  }

  public String getString() {
    return this.settingView == null ? "" : this.settingView.getString();
  }

  protected GuiTheme getGuiTheme() {
    return this.guiThemeState.getGuiTheme();
  }

  public void setAmount(float amount2) {
    this.amount = amount2;
  }

  public void updateX(float x2, float y2, float amount2) {
    this.x = x2;
    this.y = y2;
    this.amount = amount2;
  }

  public boolean matchesAmount(float floatValue, float floatValue2) {
    return floatValue >= this.x
        && floatValue <= this.x + this.amount
        && floatValue2 >= this.y
        && floatValue2 <= this.y + this.height((GuiRenderer) null);
  }

  public abstract float height(GuiRenderer guiRenderer);

  public abstract void render(GuiRenderer guiRenderer, float floatValue, float floatValue2);

  public boolean mouseClicked(float floatValue, float floatValue2, int intValue) {
    return false;
  }

  public void mouseDragged(float floatValue, float floatValue2) {}

  public void mouseReleased() {}

  public boolean keyPressed(int intValue) {
    return false;
  }

  public boolean charTyped(int intValue) {
    return false;
  }

  public boolean isListening() {
    return false;
  }
}
