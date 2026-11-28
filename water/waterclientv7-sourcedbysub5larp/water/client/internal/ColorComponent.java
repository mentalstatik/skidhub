package water.client.internal;

public class ColorComponent extends SettingComponent {
  private static ColorComponent INSTANCE;
  private static float x;
  private static float y;
  private static float amount;
  private static float primaryAmount;
  private final ColorSettingView colorSettingView;
  private final GuiAnimation guiAnimation = new GuiAnimation(170.0F, 0.0F);
  private boolean enabled;
  private float secondaryAmount;
  private float tertiaryAmount;
  private float quaternaryAmount;
  private float quinaryAmount;
  private float senaryAmount;
  private float septenaryAmount;
  private float octonaryAmount = 74.0F;
  private boolean primaryEnabled;
  private boolean secondaryEnabled;
  private boolean listening;
  private final StringBuilder root = new StringBuilder();

  public static boolean matchesStateForColorComponent() {
    return INSTANCE != null;
  }

  public static void getParent() {
    if (INSTANCE != null) {
      if (INSTANCE.listening) {
        INSTANCE.resetSecondaryAmount();
      }
      INSTANCE.mouseReleased();
      INSTANCE.listening = false;
      INSTANCE.enabled = false;
      GuiStateStore.getParent();
      INSTANCE = null;
    }
  }

  public static void applyGuiRenderer(
      GuiRenderer guiRenderer, float floatValue, float floatValue2) {
    if (INSTANCE != null) {
      amount = Math.min(460.0F, floatValue - 24.0F);
      primaryAmount = Math.min(312.0F, floatValue2 - 18.0F);
      x = (floatValue - amount) / 2.0F;
      y = (floatValue2 - primaryAmount) / 2.0F;
      float x2 = x + 22.0F;
      float floatValue3 = amount - 44.0F;
      float y2 = y + 88.0F;
      float y3 = y2 + 144.0F;
      float y4 = y3 + 25.0F;
      guiRenderer.applyGuiRenderer(0.0F, 0.0F, floatValue, floatValue2, 0.0F, 1912602624);
      guiRenderer.applyGuiRenderer(
          x + 7.0F,
          y + 10.0F,
          amount - 14.0F,
          primaryAmount - 12.0F,
          30.0F,
          26.0F,
          Integer.MIN_VALUE);
      guiRenderer.panelGlass(x, y, amount, primaryAmount, 30.0F, 0.86F, 26.0F, -182707170);
      guiRenderer.rectOutline(x, y, amount, primaryAmount, 30.0F, 0.8F, 721420287);
      guiRenderer.applyGuiRenderer(
          x + amount / 2.0F - 20.0F, y + 9.0F, 40.0F, 5.0F, 2.5F, 1442840575);
      guiRenderer.text(
          "Colors",
          x + (amount - guiRenderer.matchesState("Colors", 17.0F)) / 2.0F,
          y + 40.0F,
          17.0F,
          -657929);
      guiRenderer.text(
          "Done",
          x + amount - 24.0F - guiRenderer.matchesState("Done", 14.0F),
          y + 40.0F,
          14.0F,
          -16087809);
      guiRenderer.text(INSTANCE.colorSettingView.getString(), x2, y + 69.0F, 12.5F, -6776673);
      int intValue = GuiColorMath.HSBtoRGB(INSTANCE.secondaryAmount, 1.0F, 1.0F);
      guiRenderer.applyGuiRenderer(x2, y2, floatValue3, 132.0F, 14.0F, intValue);
      guiRenderer.rectGradient(x2, y2, floatValue3, 132.0F, 14.0F, -1, 16777215, false);
      guiRenderer.rectGradient(x2, y2, floatValue3, 132.0F, 14.0F, 0, -16777216, true);
      float floatValue4 = x2 + INSTANCE.tertiaryAmount * floatValue3;
      float floatValue5 = y2 + (1.0F - INSTANCE.quaternaryAmount) * 132.0F;
      guiRenderer.applyGuiRenderer(floatValue4, floatValue5, 7.5F, -1);
      guiRenderer.applyGuiRenderer(
          floatValue4,
          floatValue5,
          5.2F,
          GuiColorMath.HSBtoRGB(
              INSTANCE.secondaryAmount, INSTANCE.tertiaryAmount, INSTANCE.quaternaryAmount));
      float floatValue6 = floatValue3 / 6.0F;
      for (int index = 0; index < 6; index++) {
        int intValue2 = GuiColorMath.HSBtoRGB(index * 60, 1.0F, 1.0F);
        int intValue3 =
            GuiColorMath.HSBtoRGB(
                (index + 1) * 60 % 360 == 0 ? 359.9F : (index + 1) * 60, 1.0F, 1.0F);
        guiRenderer.rectGradient(
            x2 + index * floatValue6,
            y3,
            floatValue6 + 0.5F,
            12.0F,
            0.0F,
            intValue2,
            intValue3,
            false);
      }
      guiRenderer.rectOutline(x2, y3, floatValue3, 12.0F, 6.0F, 1.0F, 956301311);
      float floatValue7 = x2 + INSTANCE.secondaryAmount / 360.0F * floatValue3;
      guiRenderer.applyGuiRenderer(floatValue7, y3 + 6.0F, 7.0F, -1);
      guiRenderer.applyGuiRenderer(floatValue7, y3 + 6.0F, 4.6F, intValue);
      guiRenderer.applyGuiRenderer(
          x2 + 15.0F, y4 + 15.0F, 14.0F, INSTANCE.colorSettingView.getObject() | 0xFF000000);
      guiRenderer.applyGuiRenderer(x2 + 15.0F, y4 + 15.0F, 15.0F, 822083583);
      float x3 = x2 + 39.0F;
      guiRenderer.applyGuiRenderer(
          x3, y4, (floatValue3 - 39.0F), 30.0F, 10.0F, INSTANCE.listening ? -13619146 : -14211284);
      guiRenderer.rectOutline(
          x3,
          y4,
          (floatValue3 - 39.0F),
          30.0F,
          10.0F,
          1.0F,
          INSTANCE.listening ? -16087809 : 587202559);
      String c =
          INSTANCE.listening
              ? "#" + INSTANCE.root + (System.nanoTime() / 400000000L % 2L == 0L ? "_" : "")
              : INSTANCE.colorSettingView.format();
      guiRenderer.text(c, x3 + 12.0F, y4 + 15.0F, 13.0F, -657929);
    }
  }

  public static boolean canParent(float floatValue, float floatValue2, int intValue) {
    if (INSTANCE == null) {
      return false;
    }
    if (intValue == 0) {
      float floatValue3 = x + amount - 85.0F;
      float floatValue4 = y + 20.0F;
      if (matchesAmount(floatValue, floatValue2, floatValue3, floatValue4, 70.0F, 36.0F)) {
        getParent();
        return true;
      }
    }
    float floatValue5 = primaryAmount;
    float floatValue6 = amount;
    float floatValue7 = y;
    float floatValue8 = x;
    if (!matchesAmount(
        floatValue, floatValue2, floatValue8, floatValue7, floatValue6, floatValue5)) {
      if (intValue == 0) {
        getParent();
      }
      return true;
    } else {
      if (intValue != 0) {
        return true;
      }
      float quinaryAmount2 = x + 22.0F;
      float senaryAmount2 = amount - 44.0F;
      float septenaryAmount2 = y + 88.0F;
      if (matchesAmount(
          floatValue, floatValue2, quinaryAmount2, septenaryAmount2, senaryAmount2, 132.0F)) {
        INSTANCE.quinaryAmount = quinaryAmount2;
        INSTANCE.senaryAmount = senaryAmount2;
        INSTANCE.septenaryAmount = septenaryAmount2;
        INSTANCE.octonaryAmount = 132.0F;
        INSTANCE.primaryEnabled = true;
        INSTANCE.clamp(floatValue, floatValue2);
        return true;
      }
      if (matchesAmount(
          floatValue,
          floatValue2,
          quinaryAmount2,
          ((septenaryAmount2 + 144.0F) - 3.0F),
          senaryAmount2,
          18.0F)) {
        INSTANCE.quinaryAmount = quinaryAmount2;
        INSTANCE.senaryAmount = senaryAmount2;
        INSTANCE.secondaryEnabled = true;
        INSTANCE.clamp(floatValue);
        return true;
      }
      if (matchesAmount(
          floatValue,
          floatValue2,
          (quinaryAmount2 + 39.0F),
          ((septenaryAmount2 + 144.0F) + 25.0F),
          (senaryAmount2 - 39.0F),
          30.0F)) {
        INSTANCE.listening = true;
        INSTANCE.root.setLength(0);
        return true;
      }
      if (INSTANCE.listening) {
        INSTANCE.resetSecondaryAmount();
      }
      return true;
    }
  }

  public static void applyColorComponent(float floatValue, float floatValue2) {
    if (INSTANCE != null) {
      INSTANCE.mouseDragged(floatValue, floatValue2);
    }
  }

  public static void applyColorComponent() {
    if (INSTANCE != null) {
      INSTANCE.mouseReleased();
    }
  }

  public static boolean canParent(int intValue) {
    if (INSTANCE == null) {
      return false;
    } else if (intValue == 256) {
      getParent();
      return true;
    } else {
      return INSTANCE.keyPressed(intValue);
    }
  }

  public static boolean matchesCount(int intValue) {
    if (INSTANCE != null) {
      INSTANCE.charTyped(intValue);
    }
    return false;
  }

  public ColorComponent(GuiThemeState guiThemeState, ColorSettingView colorSettingView2) {
    super(guiThemeState, colorSettingView2);
    this.colorSettingView = colorSettingView2;
    this.resetSecondaryAmountForColorSettingView();
  }

  private void resetSecondaryAmountForColorSettingView() {
    float[] floatValues = GuiColorMath.RGBtoHSB(this.colorSettingView.getObject());
    this.secondaryAmount = floatValues[0];
    this.tertiaryAmount = floatValues[1];
    this.quaternaryAmount = floatValues[2];
  }

  public void resetSecondaryAmount(boolean enabled2) {
    if (enabled2 && !this.enabled) {
      this.resetSecondaryAmountForColorSettingView();
    }
    this.enabled = enabled2;
  }

  public boolean isEnabled() {
    return this.enabled;
  }

  private void applyColorComponentForColorSettingView() {
    this.colorSettingView.resetTertiaryEnabled(
        GuiColorMath.HSBtoRGB(this.secondaryAmount, this.tertiaryAmount, this.quaternaryAmount));
  }

  @Override
  public float height(GuiRenderer guiRenderer) {
    return 22.0F + this.guiAnimation.clamp() * 124.0F;
  }

  @Override
  public void render(GuiRenderer guiRenderer, float floatValue, float floatValue2) {
    GuiTheme guiTheme = this.getGuiTheme();
    float floatValue3 = this.y + 11.0F;
    guiRenderer.text(
        this.colorSettingView.getString(), this.x, floatValue3, 12.5F, guiTheme.clampAndRGB());
    guiRenderer.applyGuiRenderer(
        this.x + this.amount - 26.0F,
        floatValue3 - 7.0F,
        26.0F,
        14.0F,
        5.0F,
        this.colorSettingView.getObject() | 0xFF000000);
    guiRenderer.rectOutline(
        this.x + this.amount - 26.0F,
        floatValue3 - 7.0F,
        26.0F,
        14.0F,
        5.0F,
        1.0F,
        GuiColorMath.clamp(-1, 0.25F));
    this.guiAnimation.clamp(this.enabled ? 1.0F : 0.0F);
    float floatValue4 = this.guiAnimation.clamp();
    if (!(floatValue4 < 0.01F)) {
      guiRenderer.getMatrices();
      guiRenderer.scissor(this.x - 4.0F, this.y + 22.0F, this.amount + 8.0F, floatValue4 * 124.0F);
      guiRenderer.updateSmoothness(floatValue4);
      float y2 = this.primaryGetAmount();
      int intValue = GuiColorMath.HSBtoRGB(this.secondaryAmount, 1.0F, 1.0F);
      guiRenderer.applyGuiRenderer(this.x, y2, this.amount, 74.0F, 6.0F, intValue);
      guiRenderer.rectGradient(
          this.x, y2, this.amount, 74.0F, 6.0F, -1, GuiColorMath.clamp(-1, 0.0F), false);
      guiRenderer.rectGradient(
          this.x,
          y2,
          this.amount,
          74.0F,
          6.0F,
          GuiColorMath.clamp(-16777216, 0.0F),
          -16777216,
          true);
      float floatValue5 = this.x + this.tertiaryAmount * this.amount;
      float floatValue6 = y2 + (1.0F - this.quaternaryAmount) * 74.0F;
      guiRenderer.applyGuiRenderer(floatValue5, floatValue6, 6.0F, -1);
      guiRenderer.applyGuiRenderer(
          floatValue5,
          floatValue6,
          4.2F,
          GuiColorMath.HSBtoRGB(this.secondaryAmount, this.tertiaryAmount, this.quaternaryAmount));
      float amount2 = this.getAmount();
      float floatValue7 = this.amount / 6.0F;
      for (int index = 0; index < 6; index++) {
        int intValue2 = GuiColorMath.HSBtoRGB(index * 60, 1.0F, 1.0F);
        int intValue3 =
            GuiColorMath.HSBtoRGB(
                (index + 1) * 60 % 360 == 0 ? 359.9F : (index + 1) * 60, 1.0F, 1.0F);
        guiRenderer.rectGradient(
            this.x + index * floatValue7,
            amount2,
            floatValue7 + 0.5F,
            10.0F,
            0.0F,
            intValue2,
            intValue3,
            false);
      }
      guiRenderer.rectOutline(
          this.x, amount2, this.amount, 10.0F, 5.0F, 1.5F, GuiColorMath.clamp(-15988208, 0.9F));
      float floatValue8 = this.x + this.secondaryAmount / 360.0F * this.amount;
      guiRenderer.applyGuiRenderer(floatValue8, amount2 + 5.0F, 6.0F, -1);
      guiRenderer.applyGuiRenderer(floatValue8, amount2 + 5.0F, 4.2F, intValue);
      float amountForColorComponent = this.getAmountForColorComponent();
      guiRenderer.applyGuiRenderer(
          this.x,
          amountForColorComponent,
          30.0F,
          18.0F,
          5.0F,
          this.colorSettingView.getObject() | 0xFF000000);
      guiRenderer.rectOutline(
          this.x, amountForColorComponent, 30.0F, 18.0F, 5.0F, 1.0F, GuiColorMath.clamp(-1, 0.25F));
      float x2 = this.x + 38.0F;
      float floatValue9 = this.amount - 38.0F;
      int intValue4 =
          this.listening
              ? GuiColorMath.clamp(guiTheme.getAlpha(), 0.18F)
              : GuiColorMath.clamp(-16777216, 0.45F);
      guiRenderer.applyGuiRenderer(
          x2, amountForColorComponent, floatValue9, 18.0F, 5.0F, intValue4);
      if (this.listening) {
        guiRenderer.rectOutline(
            x2, amountForColorComponent, floatValue9, 18.0F, 5.0F, 1.2F, guiTheme.computeCount());
      }
      String c =
          this.listening
              ? "#" + this.root + (System.nanoTime() / 400000000L % 2L == 0L ? "_" : "")
              : this.colorSettingView.format();
      guiRenderer.text(
          c,
          x2 + 8.0F,
          amountForColorComponent + 9.0F,
          12.0F,
          this.listening ? guiTheme.getRGBForGuiTheme() : guiTheme.clampAndRGB());
      guiRenderer.getMatricesForBooleanValues();
    }
  }

  private float primaryGetAmount() {
    return this.y + 22.0F + 2.0F;
  }

  private float getAmount() {
    return this.primaryGetAmount() + 74.0F + 6.0F;
  }

  private float getAmountForColorComponent() {
    return this.getAmount() + 10.0F + 6.0F;
  }

  @Override
  public boolean mouseClicked(float floatValue, float floatValue2, int intValue) {
    if (intValue != 0) {
      return false;
    }
    if (floatValue2 >= this.y
        && floatValue2 <= this.y + 22.0F
        && floatValue >= this.x
        && floatValue <= this.x + this.amount) {
      if (INSTANCE == this) {
        return true;
      }
      INSTANCE = this;
      this.resetSecondaryAmountForColorSettingView();
      this.enabled = true;
      this.guiAnimation.updateSecondaryAmount(1.0F);
      this.listening = false;
      return true;
    } else {
      if (!this.enabled) {
        return false;
      }
      float x2 = this.x;
      float amount2 = this.amount;
      float floatValue3 = this.primaryGetAmount();
      float floatValue4 = x2;
      if (matchesAmount(floatValue, floatValue2, floatValue4, floatValue3, amount2, 74.0F)) {
        this.quinaryAmount = this.x;
        this.senaryAmount = this.amount;
        this.septenaryAmount = this.primaryGetAmount();
        this.octonaryAmount = 74.0F;
        this.primaryEnabled = true;
        this.clamp(floatValue, floatValue2);
        return true;
      }
      x2 = this.x;
      float floatValue5 = this.getAmount() - 3.0F;
      float amount3 = this.amount;
      float floatValue6 = x2;
      if (matchesAmount(floatValue, floatValue2, floatValue6, floatValue5, amount3, 16.0F)) {
        this.quinaryAmount = this.x;
        this.senaryAmount = this.amount;
        this.secondaryEnabled = true;
        this.clamp(floatValue);
        return true;
      }
      x2 = this.x + 38.0F;
      float floatValue7 = this.amount - 38.0F;
      float amountForColorComponent = this.getAmountForColorComponent();
      float floatValue8 = x2;
      if (matchesAmount(
          floatValue, floatValue2, floatValue8, amountForColorComponent, floatValue7, 18.0F)) {
        this.listening = true;
        this.root.setLength(0);
        return true;
      }
      if (this.listening) {
        this.resetSecondaryAmount();
      }
      return false;
    }
  }

  private static boolean matchesAmount(
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      float floatValue5,
      float floatValue6) {
    return floatValue >= floatValue3
        && floatValue <= floatValue3 + floatValue5
        && floatValue2 >= floatValue4
        && floatValue2 <= floatValue4 + floatValue6;
  }

  private void clamp(float floatValue, float floatValue2) {
    this.tertiaryAmount =
        Math.clamp((floatValue - this.quinaryAmount) / this.senaryAmount, 0.0F, 1.0F);
    this.quaternaryAmount =
        1.0F - Math.clamp((floatValue2 - this.septenaryAmount) / this.octonaryAmount, 0.0F, 1.0F);
    this.applyColorComponentForColorSettingView();
  }

  private void clamp(float floatValue) {
    this.secondaryAmount =
        Math.clamp((floatValue - this.quinaryAmount) / this.senaryAmount, 0.0F, 1.0F) * 359.9F;
    this.applyColorComponentForColorSettingView();
  }

  @Override
  public void mouseDragged(float floatValue, float floatValue2) {
    if (this.primaryEnabled) {
      this.clamp(floatValue, floatValue2);
    }
    if (this.secondaryEnabled) {
      this.clamp(floatValue);
    }
  }

  @Override
  public void mouseReleased() {
    this.primaryEnabled = false;
    this.secondaryEnabled = false;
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
    if (intValue == 257 || intValue == 335) {
      this.resetSecondaryAmount();
      return true;
    }
    if (intValue == 259) {
      if (!this.root.isEmpty()) {
        this.root.deleteCharAt(this.root.length() - 1);
      }
      return true;
    } else {
      char character = computeCharacter(intValue);
      if (character != 0 && this.root.length() < 6) {
        this.root.append(character);
        if (this.root.length() == 6) {
          this.resetSecondaryAmount();
        }
      }
      return true;
    }
  }

  private static char computeCharacter(int intValue) {
    if (intValue >= 48 && intValue <= 57) {
      return (char) (48 + intValue - 48);
    } else if (intValue >= 320 && intValue <= 329) {
      return (char) (48 + intValue - 320);
    } else {
      return intValue >= 65 && intValue <= 70 ? (char) (65 + intValue - 65) : '\u0000';
    }
  }

  private void resetSecondaryAmount() {
    this.listening = false;
    if (this.root.length() == 6) {
      try {
        this.colorSettingView.resetTertiaryEnabled(
            0xFF000000 | Integer.parseInt(this.root.toString(), 16));
        this.resetSecondaryAmountForColorSettingView();
      } catch (NumberFormatException failure) {
      }
    }
    this.root.setLength(0);
  }

  @Override
  public boolean isListening() {
    return this.listening;
  }
}
