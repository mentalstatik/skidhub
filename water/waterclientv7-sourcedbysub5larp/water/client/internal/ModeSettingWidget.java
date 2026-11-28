package water.client.internal;

import java.awt.Color;
import net.minecraft.client.gui.DrawContext;

public class ModeSettingWidget implements SettingWidget {
  private final LegacyModeSetting legacyModeSetting;
  private boolean overlayOpen;
  private final SmoothStepAnimation smoothStepAnimation;
  private float amount;
  private float primaryAmount;
  private long updatedAtNanos;
  private static final long h = 10000L;

  public ModeSettingWidget(LegacyModeSetting legacyModeSetting2) {
    this.legacyModeSetting = legacyModeSetting2;
    this.smoothStepAnimation = new SmoothStepAnimation();
    this.smoothStepAnimation.setCount(200);
    this.smoothStepAnimation.getAnimation();
    this.smoothStepAnimation.applyAnimation(AnimationDirection.BACKWARDS);
    this.smoothStepAnimation.animationTimer.setUpdatedAtMillis(System.currentTimeMillis() - h);
  }

  @Override
  public String name() {
    return this.legacyModeSetting.getString();
  }

  private static int computeCount(int intValue, int intValue2) {
    TextSettingWidget.ensureInitialized();
    return intValue < 0 ? 0 : (intValue > intValue2 ? intValue2 : intValue);
  }

  private static float computeAmount(float floatValue, float floatValue2) {
    TextSettingWidget.ensureInitialized();
    return floatValue < 0.0F ? 0.0F : (floatValue > floatValue2 ? floatValue2 : floatValue);
  }

  @Override
  public float height() {
    return 16.0F;
  }

  @Override
  public void renderOverlay(
      DrawContext drawContext,
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4) {
    TextSettingWidget.ensureInitialized();
    float floatValue5 = this.smoothStepAnimation.matchesStateAndTimestamp().floatValue();
    if (!(floatValue5 <= 0.01F)) {
      float floatValue6 = floatValue5 * floatValue4;
      var list = this.legacyModeSetting.unmodifiableList();
      float string = this.computeString();
      float x = floatValue + floatValue3 - string - 4.0F;
      float y = floatValue2 + 16.0F + 1.0F;
      int intValue = Math.min(list.size(), 7);
      float height2 = intValue * 12.0F + 6.0F;
      String selected = this.legacyModeSetting.getSelected();
      boolean flag = list.size() > 7;
      this.computeAmount();
      LegacyModulePanel.applyHudDrawing(x, y, string, height2, floatValue6);
      float floatValue7 = y + 1.0F;
      float floatValue8 = y + height2 - 1.0F;
      for (int index = 0; index < list.size(); index++) {
        float floatValue9 = y + 3.0F + index * 12.0F;
        float floatValue10 = floatValue9 - this.amount;
        if (!((floatValue10 + 12.0F - 2.0F) <= floatValue7)
            && !((floatValue10 + 2.0F) >= floatValue8)) {
          if (flag) {
            floatValue9 = min((floatValue10 + 2.0F), floatValue7, floatValue8);
            floatValue9 =
                Math.min(floatValue9, min((floatValue10 + 12.0F - 2.0F), floatValue7, floatValue8));
          } else {
            floatValue9 = 1.0F;
          }
          float floatValue11 = floatValue9;
          if (!(floatValue11 <= 0.01F)) {
            boolean flag2 = list.get(index).equals(selected);
            int intValue2 =
                flag2
                    ? ThemeSettings.primaryComputeCount(230.0F * floatValue6 * floatValue11)
                    : new Color(255, 255, 255, (int) (140.0F * floatValue6 * floatValue11))
                        .getRGB();
            FontFamily.MONTSERRAT_MEDIUM.draw(
                GuiLanguage.computeString(list.get(index)),
                x + 6.0F,
                floatValue10 + 2.5F,
                5.5F,
                intValue2);
            if (flag2) {
              ClickGuiPrimitives.applyClickGuiPrimitives(
                  x + string - (flag ? 8 : 6),
                  floatValue10 + 6.0F - 1.0F,
                  2.0F,
                  2.0F,
                  1.0F,
                  200.0F * floatValue6 * floatValue11);
            }
          }
        }
      }
      if (flag) {
        float amount2 = this.getAmount();
        float height3 = height2 - 4.0F;
        Render2D.applyRender2DWithAmountAmountAmount(
            (x + string - 3.0F),
            (y + 2.0F),
            1.6F,
            height3,
            0.8F,
            new Color(255, 255, 255, (int) (28.0F * floatValue6)).getRGB());
        float height4 = Math.max(10.0F, height3 * 7.0F / list.size());
        float floatValue12;
        if (amount2 <= 0.0F) {
          floatValue12 = 0.0F;
        } else {
          floatValue12 = this.amount / amount2 * (height3 - height4);
        }
        float y2 = (y + 2.0F) + floatValue12;
        Render2D.applyRender2DWithAmountAmountAmount(
            (x + string - 3.0F),
            y2,
            1.6F,
            height4,
            0.8F,
            ThemeSettings.primaryComputeCount(190.0F * floatValue6));
      }
    }
  }

  @Override
  public void render(float floatValue, float floatValue2, float floatValue3, float floatValue4) {
    String string = GuiLanguage.computeString(this.legacyModeSetting.getSelected());
    float width = FontFamily.MONTSERRAT_MEDIUM.width(string, 6.0F) + 10.0F;
    LegacyModulePanel.getRGB(
        this.legacyModeSetting.getString(),
        floatValue,
        floatValue2,
        (floatValue + floatValue3 - width - 4.0F) - (floatValue + 6.0F) - 4.0F,
        floatValue4);
    LegacyModulePanel.getRGB(
        (floatValue + floatValue3 - width - 4.0F),
        (floatValue2 + 2.0F),
        width,
        string,
        floatValue4);
  }

  @Override
  public boolean isVisible() {
    return this.legacyModeSetting.isVisible();
  }

  @Override
  public boolean click(
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      float floatValue5) {
    String string = GuiLanguage.computeString(this.legacyModeSetting.getSelected());
    TextSettingWidget.ensureInitialized();
    float floatValue6 = FontFamily.MONTSERRAT_MEDIUM.width(string, 6.0F) + 10.0F;
    if (floatValue4 >= (floatValue + floatValue3 - floatValue6 - 4.0F)
        && floatValue4 <= (floatValue + floatValue3 - floatValue6 - 4.0F) + floatValue6
        && floatValue5 >= (floatValue2 + 2.0F)
        && floatValue5 <= (floatValue2 + 2.0F) + 12.0F) {
      this.overlayOpen = (!this.overlayOpen);
      GuiSounds.getSoundManager(this.overlayOpen ? "settings_open" : "settings_close");
      this.smoothStepAnimation.applyAnimation(
          this.overlayOpen ? AnimationDirection.FORWARDS : AnimationDirection.BACKWARDS);
      this.smoothStepAnimation.animationTimer.resetUpdatedAtMillis();
      if (this.overlayOpen) {
        this.getSelected();
      }
      return true;
    } else {
      return false;
    }
  }

  private void computeAmount() {
    TextSettingWidget.ensureInitialized();
    long updatedAtNanos2 = System.nanoTime();
    float floatValue;
    if (this.updatedAtNanos == 0L) {
      floatValue = 0.0F;
    } else {
      floatValue = Math.min(0.05F, (float) (updatedAtNanos2 - this.updatedAtNanos) / 1.0E9F);
    }
    this.updatedAtNanos = updatedAtNanos2;
    float amount2 = this.getAmount();
    float primaryAmount2 = this.primaryAmount;
    this.primaryAmount = computeAmount(primaryAmount2, amount2);
    this.amount =
        (this.amount
            + (this.primaryAmount - this.amount) * (1.0F - (float) Math.exp(-floatValue * 18.0F)));
    if (Math.abs(this.primaryAmount - this.amount) < 0.05F) {
      this.amount = this.primaryAmount;
    }
    float amount4 = this.amount;
    this.amount = computeAmount(amount4, amount2);
  }

  private void getSelected() {
    var list = this.legacyModeSetting.unmodifiableList();
    int intValue = Math.max(0, list.indexOf(this.legacyModeSetting.getSelected()));
    int intValue2 = Math.max(0, list.size() - 7);
    int intValue3 = computeCount((intValue - 3), intValue2);
    float floatValue;
    this.primaryAmount = (floatValue = intValue3 * 12.0F);
    this.amount = floatValue;
    this.updatedAtNanos = 0L;
  }

  private float computeString() {
    float floatValue = 0.0F;
    TextSettingWidget.ensureInitialized();
    for (String text : this.legacyModeSetting.unmodifiableList()) {
      floatValue =
          Math.max(
              floatValue,
              FontFamily.MONTSERRAT_MEDIUM.width(GuiLanguage.computeString(text), 5.5F));
    }
    float floatValue2 = floatValue + 16.0F;
    return this.legacyModeSetting.unmodifiableList().size() > 7 ? floatValue2 + 5.0F : floatValue2;
  }

  @Override
  public void closeOverlay() {
    TextSettingWidget.ensureInitialized();
    if (this.overlayOpen) {
      this.overlayOpen = false;
      GuiSounds.getSoundManager("settings_close");
      this.smoothStepAnimation.applyAnimation(AnimationDirection.BACKWARDS);
      this.smoothStepAnimation.animationTimer.resetUpdatedAtMillis();
    }
  }

  @Override
  public boolean isOverlayOpen() {
    return this.overlayOpen;
  }

  @Override
  public boolean scrollOverlay(
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      float floatValue5,
      double doubleValue) {
    TextSettingWidget.ensureInitialized();
    if (!this.overlayOpen) {
      return false;
    }
    float string = this.computeString();
    int intValue = Math.min(this.legacyModeSetting.unmodifiableList().size(), 7);
    if (!(floatValue4 < (floatValue + floatValue3 - string - 4.0F))
        && !(floatValue4 > (floatValue + floatValue3 - string - 4.0F) + string)
        && !(floatValue5 < (floatValue2 + 16.0F + 1.0F))
        && !(floatValue5 > (floatValue2 + 16.0F + 1.0F) + (intValue * 12.0F + 6.0F))) {
      float amount2 = this.getAmount();
      if (amount2 > 0.0F) {
        float floatValue6 = this.primaryAmount - (float) doubleValue * 12.0F;
        this.primaryAmount = computeAmount(floatValue6, amount2);
      }
      return true;
    } else {
      return false;
    }
  }

  @Override
  public boolean clickOverlay(
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      float floatValue5) {
    TextSettingWidget.ensureInitialized();
    float floatValue6 = this.smoothStepAnimation.matchesStateAndTimestamp().floatValue();
    if (this.overlayOpen && !(floatValue6 <= 0.1F)) {
      var list = this.legacyModeSetting.unmodifiableList();
      float string = this.computeString();
      float floatValue7 = floatValue2 + 16.0F + 1.0F;
      int intValue = Math.min(list.size(), 7);
      if (!(floatValue4 < (floatValue + floatValue3 - string - 4.0F))
          && !(floatValue4 > (floatValue + floatValue3 - string - 4.0F) + string)
          && !(floatValue5 < floatValue7 + 3.0F)
          && !(floatValue5 > floatValue7 + (intValue * 12.0F + 6.0F) - 3.0F)) {
        int intValue2 =
            (int) Math.floor(((floatValue5 - (floatValue7 + 3.0F)) + this.amount) / 12.0F);
        if (intValue2 >= 0 && intValue2 < list.size()) {
          this.legacyModeSetting.setSelected(list.get(intValue2));
          this.closeOverlay();
        }
        return true;
      } else {
        return false;
      }
    } else {
      return false;
    }
  }

  private static float min(float floatValue, float floatValue2, float floatValue3) {
    float floatValue4 = (floatValue - floatValue2) / 4.0F;
    float floatValue5 = computeAmount(floatValue4, 1.0F);
    float floatValue6 = (floatValue3 - floatValue) / 4.0F;
    return Math.min(floatValue5, computeAmount(floatValue6, 1.0F));
  }

  @Override
  public boolean hasOverlay() {
    TextSettingWidget.ensureInitialized();
    return this.smoothStepAnimation.matchesStateAndTimestamp().floatValue() > 0.01F;
  }

  private float getAmount() {
    return Math.max(0, this.legacyModeSetting.unmodifiableList().size() - 7) * 12.0F;
  }

  @Override
  public float preferredWidth() {
    float floatValue =
        6.0F + FontFamily.MONTSERRAT_MEDIUM.width(this.legacyModeSetting.getString(), 6.5F) + 6.0F;
    return floatValue
        + FontFamily.MONTSERRAT_MEDIUM.width(
            GuiLanguage.computeString(this.legacyModeSetting.getSelected()), 6.0F)
        + 10.0F
        + 8.0F;
  }
}
