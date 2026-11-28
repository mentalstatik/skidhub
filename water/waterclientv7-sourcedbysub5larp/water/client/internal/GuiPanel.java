package water.client.internal;

import water.client.module.features.WaterModule;

public abstract class GuiPanel {
  protected final GuiThemeState guiThemeState;
  protected final ClickGuiLayout.Column column;
  private final GuiAnimation guiAnimation;
  private final GuiAnimation primaryGuiAnimation = new GuiAnimation(150.0F, 0.0F);
  private float amount;
  private boolean enabled;

  protected GuiPanel(GuiThemeState guiThemeState2, ClickGuiLayout.Column column2) {
    this.guiThemeState = guiThemeState2;
    this.column = column2;
    this.guiAnimation = new GuiAnimation(200.0F, column2.collapsed ? 0.0F : 1.0F);
  }

  protected GuiTheme getGuiTheme() {
    return this.guiThemeState.getGuiTheme();
  }

  public float getX() {
    return this.column.x;
  }

  public float getY() {
    return this.column.y;
  }

  public static float min() {
    float floatValue = WaterModule.round();
    float floatValue2 = GuiScissor.getWindow() - 48.0F;
    WaterModule.ensureInitialized();
    return Math.min(floatValue, (floatValue2 - 32.0F) / 5.0F);
  }

  public float minForGuiPanel() {
    return min();
  }

  public float getAmount() {
    return WaterModule.roundForWaterModule();
  }

  public void acceptTimestamp(long longValue, int intValue) {}

  private float getAmountForGuiPanel() {
    return 1.0F;
  }

  public void updateXWithAmountAmount(float x, float y) {
    this.column.x = x;
    this.column.y = y;
  }

  public void clamp() {
    this.column.collapsed = !this.column.collapsed;
    this.guiAnimation.clamp(this.column.collapsed ? 0.0F : 1.0F);
  }

  protected abstract String title();

  protected int icon() {
    return -1;
  }

  protected String iconGlyph() {
    return null;
  }

  protected abstract float contentHeight(GuiRenderer guiRenderer);

  protected abstract void renderContent(
      GuiRenderer guiRenderer,
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      float floatValue5);

  protected float max(float floatValue) {
    WaterModule.ensureInitialized();
    return Math.max(
        0.0F,
        Math.min(720.0F - this.getAmount(), floatValue - this.column.y - this.getAmount() - 76.0F));
  }

  protected float getAmount(GuiRenderer guiRenderer, float floatValue) {
    return Math.min(this.contentHeight(guiRenderer), this.max(floatValue))
        * this.guiAnimation.clamp()
        * this.getAmountForGuiPanel();
  }

  public float getAmountWithGuiRendererAmount(GuiRenderer guiRenderer, float floatValue) {
    return this.getAmount() + this.getAmount(guiRenderer, floatValue);
  }

  protected float primaryGetAmount() {
    return 1.0F;
  }

  public void render(
      GuiRenderer guiRenderer,
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4) {
    float floatValue5 = this.minForGuiPanel();
    float amount2 = this.getAmount();
    this.column.x = Math.clamp(this.column.x, 0.0F, Math.max(0.0F, floatValue3 - floatValue5));
    this.column.y = Math.clamp(this.column.y, 0.0F, Math.max(0.0F, floatValue4 - amount2 - 60.0F));
    GuiTheme guiTheme = this.getGuiTheme();
    float amount3 = this.getAmount(guiRenderer, floatValue4);
    float floatValue6 = Math.min(WaterModule.computeHashCodeForPanelShapeSetting(), amount2 / 2.0F);
    float floatValue7 = WaterModule.clampForGlassIntensitySetting();
    float floatValue8 = WaterModule.matchesState();
    guiRenderer.panelGlass(
        this.column.x,
        this.column.y,
        floatValue5,
        (amount2 + amount3),
        floatValue6,
        floatValue7,
        floatValue8,
        WaterModule.getRGBForPanelOpacitySetting());
    guiRenderer.rectVaryingGradient(
        this.column.x,
        this.column.y,
        floatValue5,
        amount2,
        floatValue6,
        floatValue6,
        amount3 > 0.5F ? 0.0F : floatValue6,
        amount3 > 0.5F ? 0.0F : floatValue6,
        GuiColorMath.clamp(-1, 0.035F + 0.025F * floatValue7),
        GuiColorMath.clamp(-1, 0.008F));
    float floatValue9 = this.column.x + 17.0F;
    if (WaterModule.matchesStateForCategoryIconsSetting() && this.icon() > 0) {
      int intValue = this.icon();
      float floatValue10 = this.column.x + 17.0F;
      float floatValue11 = this.column.y + amount2 / 2.0F;
      int alpha = guiTheme.getAlpha();
      CategoryIcons.applyCategoryIcons(guiRenderer, intValue, floatValue10, floatValue11, alpha);
      floatValue9 = this.column.x + 29.0F;
    }
    String message = this.title();
    float floatValue12 = this.column.y + amount2 / 2.0F;
    WaterModule.ensureInitialized();
    guiRenderer.matchesState(
        message,
        floatValue9,
        floatValue12,
        17.0F,
        -987916,
        floatValue5 - (floatValue9 - this.column.x) - 24.0F);
    guiRenderer.line(
        this.column.x + floatValue5 - 18.0F,
        this.column.y + amount2 / 2.0F - 2.0F,
        this.column.x + floatValue5 - 14.0F,
        this.column.y + amount2 / 2.0F + 2.0F,
        1.0F,
        guiTheme.clampAndRGB());
    guiRenderer.line(
        this.column.x + floatValue5 - 14.0F,
        this.column.y + amount2 / 2.0F + 2.0F,
        this.column.x + floatValue5 - 10.0F,
        this.column.y + amount2 / 2.0F - 2.0F,
        1.0F,
        guiTheme.clampAndRGB());
    if (amount3 > 0.5F) {
      float floatValue13 = this.column.y + amount2;
      float floatValue14 = this.contentHeight(guiRenderer);
      this.amount =
          Math.max(
              0.0F,
              floatValue14
                  - Math.min(floatValue14, this.max(floatValue4)) * this.guiAnimation.clamp());
      if (this.enabled) {
        this.primaryGuiAnimation.clamp(this.amount);
      } else {
        this.primaryGuiAnimation.clamp(
            Math.clamp(this.primaryGuiAnimation.getSecondaryAmount(), 0.0F, this.amount));
      }
      float floatValue15 = Math.clamp(this.primaryGuiAnimation.clamp(), 0.0F, this.amount);
      guiRenderer.getMatrices();
      guiRenderer.scissor(this.column.x + 1.0F, floatValue13, floatValue5 - 2.0F, amount3);
      this.renderContent(
          guiRenderer,
          floatValue13 - floatValue15,
          floatValue,
          floatValue2,
          floatValue13,
          (floatValue13 + amount3));
      guiRenderer.getMatricesForBooleanValues();
      if (WaterModule.matchesStateForScrollbarsSetting()
          && this.amount > 0.0F
          && this.getAmountForGuiPanel() >= 0.999F) {
        float floatValue16 = Math.max(1.0F, amount3 - 24.0F);
        float floatValue17 =
            Math.min(floatValue16, Math.max(24.0F, floatValue16 * amount3 / floatValue14));
        guiRenderer.applyGuiRenderer(
            this.column.x + floatValue5 - 8.0F,
            floatValue13 + 12.0F,
            3.0F,
            floatValue16,
            1.5F,
            GuiColorMath.clamp(guiTheme.getAlpha(), 0.06F));
        guiRenderer.applyGuiRenderer(
            this.column.x + floatValue5 - 8.0F,
            floatValue13 + 12.0F + (floatValue16 - floatValue17) * floatValue15 / this.amount,
            3.0F,
            floatValue17,
            1.5F,
            GuiColorMath.clamp(guiTheme.getAlpha(), 0.2F));
      }
    }
  }

  public boolean canAmount(float floatValue, float floatValue2) {
    return floatValue >= this.column.x
        && floatValue <= this.column.x + this.minForGuiPanel()
        && floatValue2 >= this.column.y
        && floatValue2 <= this.column.y + this.getAmount();
  }

  public boolean canAmount(
      GuiRenderer guiRenderer, float floatValue, float floatValue2, float floatValue3) {
    return !this.column.collapsed
        && floatValue >= this.column.x
        && floatValue <= this.column.x + this.minForGuiPanel()
        && floatValue2 >= this.column.y + this.getAmount()
        && floatValue2
            <= this.column.y + this.getAmountWithGuiRendererAmount(guiRenderer, floatValue3);
  }

  public void updateSecondaryAmount() {
    this.enabled = false;
    this.primaryGuiAnimation.updateSecondaryAmount(0.0F);
  }

  protected void resetEnabled() {
    this.enabled = true;
  }

  public void clamp(double doubleValue) {
    this.enabled = false;
    this.primaryGuiAnimation.clamp(
        Math.clamp(
            this.primaryGuiAnimation.getSecondaryAmount()
                - (float) doubleValue * WaterModule.roundAndMax(),
            0.0F,
            this.amount));
  }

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

  public static void ensureInitialized() {}
}
