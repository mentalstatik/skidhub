package water.client.internal;

import water.client.module.FeatureModule;

public class NumberComponent extends SettingComponent {
  private final NumberSettingView numberSettingView;
  private final GuiAnimation guiAnimation = new GuiAnimation(90.0F, 0.0F);
  private boolean enabled;
  private float amount;
  private float primaryAmount;
  private boolean listening;
  private String string = "";

  public NumberComponent(GuiThemeState guiThemeState, NumberSettingView numberSettingView2) {
    super(guiThemeState, numberSettingView2);
    this.numberSettingView = numberSettingView2;
    this.guiAnimation.updateSecondaryAmount(numberSettingView2.getAmount());
  }

  @Override
  public float height(GuiRenderer guiRenderer) {
    return 36.0F;
  }

  @Override
  public void render(GuiRenderer guiRenderer, float floatValue, float floatValue2) {
    GuiTheme guiTheme = this.getGuiTheme();
    float floatValue3 = this.y + 10.0F;
    guiRenderer.matchesState(
        this.numberSettingView.getString(),
        this.x,
        floatValue3,
        12.5F,
        guiTheme.clampAndRGB(),
        Math.max(20.0F, this.amount - 65.0F));
    String c = this.listening ? this.string + "|" : this.numberSettingView.getStringAndFormat();
    guiRenderer.text(
        c,
        this.x + this.amount - guiRenderer.matchesState(c, 12.5F),
        floatValue3,
        12.5F,
        guiTheme.getRGBForGuiTheme());
    float y = this.y + 36.0F - 5.0F - 5.0F;
    this.guiAnimation.clamp(this.numberSettingView.getAmount());
    float floatValue4 = Math.clamp(this.guiAnimation.clamp(), 0.0F, 1.0F);
    guiRenderer.applyGuiRenderer(
        this.x, y, this.amount, 5.0F, 2.5F, GuiColorMath.clamp(-16777216, 0.45F));
    float floatValue5 = Math.max(5.0F, floatValue4 * this.amount);
    guiRenderer.applyGuiRenderer(this.x, y, floatValue5, 5.0F, 2.5F, guiTheme.getAlpha());
    float floatValue6 = this.x + floatValue4 * (this.amount - 5.0F) + 2.5F;
    if (this.enabled) {
      int count = guiTheme.getCount();
      guiRenderer.applyGuiRenderer(floatValue6, (y + 2.5F), count);
    }
    guiRenderer.applyGuiRenderer(floatValue6, y + 2.5F, 5.0F, -1);
    FeatureModule.ensureInitialized();
  }

  @Override
  public boolean mouseClicked(float floatValue, float floatValue2, int intValue) {
    if (intValue == 0
        && this.matchesAmount(floatValue, floatValue2)
        && floatValue2 < this.y + 19.0F) {
      this.listening = true;
      this.string = this.numberSettingView.getStringAndFormat();
      return true;
    } else if (intValue == 0 && this.matchesAmount(floatValue, floatValue2)) {
      this.listening = false;
      this.amount = this.x;
      this.primaryAmount = this.amount;
      this.enabled = true;
      this.getAmount(floatValue);
      return true;
    } else {
      return false;
    }
  }

  @Override
  public void mouseDragged(float floatValue, float floatValue2) {
    if (this.enabled) {
      this.getAmount(floatValue);
    }
  }

  @Override
  public void mouseReleased() {
    this.enabled = false;
  }

  @Override
  public boolean isListening() {
    return this.listening;
  }

  @Override
  public boolean charTyped(int intValue) {
    if (!this.listening) {
      return false;
    }
    if ((intValue >= 48 && intValue <= 57 || intValue == 45 || intValue == 46)
        && this.string.length() < 16) {
      this.string = this.string + Character.toString(intValue);
    }
    return true;
  }

  @Override
  public boolean keyPressed(int intValue) {
    if (!this.listening) {
      return false;
    }
    if (intValue == 256) {
      this.listening = false;
      return true;
    }
    if (intValue == 259) {
      this.string =
          this.string.isEmpty() ? this.string : this.string.substring(0, this.string.length() - 1);
      return true;
    }
    if (intValue == 257 || intValue == 335) {
      try {
        this.numberSettingView.clampWithDistance(Double.parseDouble(this.string));
      } catch (NumberFormatException failure) {
      }
      this.listening = false;
    }
    return true;
  }

  private void getAmount(float floatValue) {
    double amount2 = this.numberSettingView.getAmount();
    this.numberSettingView.clamp((floatValue - this.amount) / this.primaryAmount);
    if (this.numberSettingView.getAmount() != amount2) {
      this.numberSettingView.getAmount();
    }
  }
}
