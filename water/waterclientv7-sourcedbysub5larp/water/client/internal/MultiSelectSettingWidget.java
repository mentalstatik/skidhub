package water.client.internal;

import java.awt.Color;
import net.minecraft.client.gui.DrawContext;

public class MultiSelectSettingWidget implements SettingWidget {
  private final MultiSelectSetting multiSelectSetting;
  private boolean overlayOpen;
  private final SmoothStepAnimation smoothStepAnimation;
  private static final long h = 10000L;

  public MultiSelectSettingWidget(MultiSelectSetting multiSelectSetting2) {
    this.multiSelectSetting = multiSelectSetting2;
    this.smoothStepAnimation = new SmoothStepAnimation();
    this.smoothStepAnimation.setCount(200);
    this.smoothStepAnimation.getAnimation();
    this.smoothStepAnimation.applyAnimation(AnimationDirection.BACKWARDS);
    this.smoothStepAnimation.animationTimer.setUpdatedAtMillis(System.currentTimeMillis() - h);
  }

  @Override
  public String name() {
    return this.multiSelectSetting.getString();
  }

  private String getString() {
    int size = this.multiSelectSetting.unmodifiableList().size();
    return size + " of " + this.multiSelectSetting.primaryUnmodifiableList().size();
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
      float floatValue7 = 0.0F;
      var list = this.multiSelectSetting.primaryUnmodifiableList();
      for (String text : (java.lang.Iterable<String>) (java.lang.Iterable<?>) list) {
        floatValue7 =
            Math.max(
                floatValue7,
                FontFamily.MONTSERRAT_MEDIUM.width(GuiLanguage.computeString(text), 5.5F));
      }
      float width = floatValue7 + 20.0F;
      float height2 = list.size() * 12.0F + 6.0F;
      String string = this.getString();
      float floatValue8 = FontFamily.MONTSERRAT_MEDIUM.width(string, 6.0F) + 10.0F;
      float x = floatValue + floatValue3 - floatValue8 - 4.0F + floatValue8 - width;
      LegacyModulePanel.applyHudDrawing(
          x, (floatValue2 + 16.0F + 1.0F), width, height2, floatValue6);
      for (int index = 0; index < list.size(); index++) {
        float floatValue9 = (floatValue2 + 16.0F + 1.0F) + 3.0F + index * 12.0F;
        String FUTURE = list.get(index);
        boolean selected = this.multiSelectSetting.isSelected(FUTURE);
        int intValue =
            selected
                ? ThemeSettings.primaryComputeCount(230.0F * floatValue6)
                : new Color(255, 255, 255, (int) (140.0F * floatValue6)).getRGB();
        FontFamily.MONTSERRAT_MEDIUM.draw(
            GuiLanguage.computeString(FUTURE), x + 6.0F, floatValue9 + 2.5F, 5.5F, intValue);
        if (selected) {
          ClickGuiPrimitives.applyClickGuiPrimitives(
              x + width - 8.0F, floatValue9 + 6.0F - 1.0F, 2.0F, 2.0F, 1.0F, 200.0F * floatValue6);
        }
      }
    }
  }

  @Override
  public void render(float floatValue, float floatValue2, float floatValue3, float floatValue4) {
    String string = this.getString();
    float width = FontFamily.MONTSERRAT_MEDIUM.width(string, 6.0F) + 10.0F;
    LegacyModulePanel.getRGB(
        this.multiSelectSetting.getString(),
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
    return this.multiSelectSetting.isVisible();
  }

  @Override
  public boolean click(
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      float floatValue5) {
    String string = this.getString();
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
      return true;
    } else {
      return false;
    }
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
  public boolean clickOverlay(
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      float floatValue5) {
    TextSettingWidget.ensureInitialized();
    float floatValue6 = this.smoothStepAnimation.matchesStateAndTimestamp().floatValue();
    if (this.overlayOpen && !(floatValue6 <= 0.1F)) {
      var list = this.multiSelectSetting.primaryUnmodifiableList();
      float floatValue7 = floatValue2 + 16.0F + 1.0F;
      float floatValue8 = 0.0F;
      for (String text : (java.lang.Iterable<String>) (java.lang.Iterable<?>) list) {
        floatValue8 =
            Math.max(
                floatValue8,
                FontFamily.MONTSERRAT_MEDIUM.width(GuiLanguage.computeString(text), 5.5F));
      }
      float floatValue9 = floatValue8 + 20.0F;
      float floatValue10 = list.size() * 12.0F + 6.0F;
      float floatValue11 = FontFamily.MONTSERRAT_MEDIUM.width(this.getString(), 6.0F) + 10.0F;
      if (!(floatValue4
              < (floatValue + floatValue3 - floatValue11 - 4.0F + floatValue11 - floatValue9))
          && !(floatValue4
              > (floatValue + floatValue3 - floatValue11 - 4.0F + floatValue11 - floatValue9)
                  + floatValue9)
          && !(floatValue5 < floatValue7)
          && !(floatValue5 > floatValue7 + floatValue10)) {
        for (int index = 0; index < list.size(); index++) {
          float floatValue12 = floatValue7 + 3.0F + index * 12.0F;
          if (floatValue5 >= floatValue12 && floatValue5 <= floatValue12 + 12.0F) {
            this.multiSelectSetting.toggle(list.get(index));
            return true;
          }
        }
        return true;
      } else {
        return false;
      }
    } else {
      return false;
    }
  }

  @Override
  public boolean hasOverlay() {
    TextSettingWidget.ensureInitialized();
    return this.smoothStepAnimation.matchesStateAndTimestamp().floatValue() > 0.01F;
  }

  @Override
  public float preferredWidth() {
    float floatValue =
        6.0F + FontFamily.MONTSERRAT_MEDIUM.width(this.multiSelectSetting.getString(), 6.5F) + 6.0F;
    return floatValue + FontFamily.MONTSERRAT_MEDIUM.width(this.getString(), 6.0F) + 10.0F + 8.0F;
  }
}
