package water.client.internal;

public class MultiSelectComponent extends SettingComponent {
  private final BindSettingView bindSettingView;
  private boolean listening;
  private static MultiSelectComponent INSTANCE;
  private static final String c = "...";

  public static boolean matchesStateForMultiSelectComponent() {
    return INSTANCE != null;
  }

  public static void resetListening() {
    if (INSTANCE != null) {
      INSTANCE.listening = false;
    }
    INSTANCE = null;
  }

  public static boolean canResetListening(int intValue) {
    if (INSTANCE == null) {
      return false;
    }
    INSTANCE.bindSettingView.resetTertiaryEnabled(KeyBind.computeCount(intValue).getKey());
    resetListening();
    return true;
  }

  public static boolean matchesCount(int intValue) {
    if (INSTANCE == null) {
      return false;
    }
    INSTANCE.keyPressed(intValue);
    return true;
  }

  public MultiSelectComponent(GuiThemeState guiThemeState, BindSettingView bindSettingView2) {
    super(guiThemeState, bindSettingView2);
    this.bindSettingView = bindSettingView2;
  }

  @Override
  public float height(GuiRenderer guiRenderer) {
    return 28.0F;
  }

  @Override
  public void render(GuiRenderer guiRenderer, float floatValue, float floatValue2) {
    GuiTheme guiTheme = this.getGuiTheme();
    float floatValue3 = this.y + 14.0F;
    guiRenderer.text(
        this.bindSettingView.getString(), this.x, floatValue3, 12.5F, guiTheme.clampAndRGB());
    String c2 = this.listening ? c : this.bindSettingView.getStringAndComputeString();
    float floatValue4 = Math.max(30.0F, guiRenderer.matchesState(c2, 11.5F) + 12.0F);
    float x = this.x + this.amount - floatValue4;
    int intValue =
        this.listening
            ? GuiColorMath.clamp(guiTheme.getAlpha(), 0.3F)
            : GuiColorMath.clamp(-16777216, 0.45F);
    guiRenderer.applyGuiRenderer(x, (floatValue3 - 10.0F), floatValue4, 20.0F, 5.0F, intValue);
    if (this.listening) {
      float floatValue5 = (float) (0.5 + 0.5 * Math.sin(System.nanoTime() / 2.2E8));
      guiRenderer.rectOutline(
          x,
          (floatValue3 - 10.0F),
          floatValue4,
          20.0F,
          5.0F,
          1.2F,
          GuiColorMath.clamp(guiTheme.computeCount(), 0.4F + 0.6F * floatValue5));
    }
    guiRenderer.text(
        c2,
        x + (floatValue4 - guiRenderer.matchesState(c2, 11.5F)) / 2.0F,
        floatValue3,
        11.5F,
        this.listening ? guiTheme.computeCount() : guiTheme.getRGBForGuiTheme());
  }

  @Override
  public boolean mouseClicked(float floatValue, float floatValue2, int intValue) {
    if (matchesStateForMultiSelectComponent()) {
      return canResetListening(intValue);
    } else if (intValue == 0 && this.matchesAmount(floatValue, floatValue2)) {
      resetListening();
      INSTANCE = this;
      this.listening = true;
      return true;
    } else {
      return false;
    }
  }

  @Override
  public boolean keyPressed(int intValue) {
    if (!this.listening) {
      return false;
    }
    if (intValue == 256) {
      this.bindSettingView.resetTertiaryEnabled(-1);
    } else {
      this.bindSettingView.resetTertiaryEnabled(intValue);
    }
    resetListening();
    return true;
  }

  @Override
  public boolean isListening() {
    return this.listening;
  }
}
