package water.client.internal;

import java.util.ArrayList;
import java.util.List;

public class SettingsPanel extends GuiPanel {
  private final ClickGuiLayout clickGuiLayout;
  private final GuiThemeState guiThemeState;
  private float amount = 198.0F;
  private SettingViewFactory settingViewFactory;
  private final List<SettingComponent> settingComponents = new ArrayList<>();

  public void updateAmount(float floatValue) {
    this.amount = Math.max(120.0F, floatValue);
  }

  public SettingsPanel(GuiThemeState guiThemeState2, ClickGuiLayout clickGuiLayout2) {
    super(guiThemeState2, clickGuiLayout2.panel("SETTINGS"));
    this.guiThemeState = guiThemeState2;
    this.clickGuiLayout = clickGuiLayout2;
  }

  public void clear(SettingViewFactory settingViewFactory2) {
    this.settingViewFactory = settingViewFactory2;
    this.settingComponents.clear();
    if (settingViewFactory2 != null) {
      for (SettingView settingView : settingViewFactory2.getSettingViews()) {
        if (settingView instanceof ActionSettingView actionSettingView) {
          this.settingComponents.add(new BindComponent(this.guiThemeState, actionSettingView));
        } else if (settingView instanceof BooleanSettingView booleanSettingView) {
          this.settingComponents.add(new BooleanComponent(this.guiThemeState, booleanSettingView));
        } else if (settingView instanceof NumberSettingView numberSettingView) {
          this.settingComponents.add(new NumberComponent(this.guiThemeState, numberSettingView));
        } else if (settingView instanceof ModeSettingView modeSettingView) {
          this.settingComponents.add(new ModeComponent(this.guiThemeState, modeSettingView));
        } else if (settingView instanceof ColorSettingView colorSettingView) {
          this.settingComponents.add(new ColorComponent(this.guiThemeState, colorSettingView));
        } else if (settingView instanceof TextSettingView textSettingView) {
          this.settingComponents.add(new TextComponent(this.guiThemeState, textSettingView));
        } else if (settingView instanceof BindSettingView bindSettingView) {
          this.settingComponents.add(new MultiSelectComponent(this.guiThemeState, bindSettingView));
        }
      }
      if (!settingViewFactory2.canVal$active()) {
        this.settingComponents.add(
            new MultiSelectComponent(this.guiThemeState, settingViewFactory2.getBindSettingView()));
      }
    }
  }

  public float contentHeightWithGuiRenderer(GuiRenderer guiRenderer) {
    return this.contentHeight(guiRenderer);
  }

  public void renderContentWithGuiRendererAmountAmount(
      GuiRenderer guiRenderer,
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      float floatValue5) {
    this.column.x = floatValue - 6.0F;
    this.renderContent(
        guiRenderer, floatValue2 + 6.0F, floatValue3, floatValue4, floatValue2, floatValue5);
  }

  public SettingViewFactory getSettingViewFactory() {
    return this.settingViewFactory;
  }

  @Override
  protected String title() {
    this.getSettingViewFactoryForClickGuiLayout();
    return this.settingViewFactory != null ? this.settingViewFactory.text() : "Settings";
  }

  private void getSettingViewFactoryForClickGuiLayout() {
    SettingViewFactory settingViewFactory2 = this.clickGuiLayout.getSettingViewFactory();
    if (settingViewFactory2 != this.settingViewFactory) {
      this.mouseReleased();
      TextComponent.resetINSTANCE();
      this.updateSecondaryAmount();
      this.clear(settingViewFactory2);
    }
  }

  @Override
  protected String iconGlyph() {
    return null;
  }

  @Override
  protected int icon() {
    return CategoryIcons.computeCount(GuiCategory.SETTINGS);
  }

  @Override
  protected float contentHeight(GuiRenderer guiRenderer) {
    this.getSettingViewFactoryForClickGuiLayout();
    if (this.settingViewFactory == null) {
      return 80.0F;
    }
    boolean flag = "Storage ESP".equals(this.settingViewFactory.text());
    float floatValue = flag ? 7.0F : 12.0F;
    for (SettingComponent settingComponent : this.settingComponents) {
      if (settingComponent.matchesState()) {
        settingComponent.setAmount(this.amount);
        floatValue += settingComponent.height(guiRenderer) + (flag ? 3.0F : 6.0F);
      }
    }
    return Math.max(floatValue - (flag ? 3.0F : 6.0F), 0.0F);
  }

  @Override
  protected void renderContent(
      GuiRenderer guiRenderer,
      float y,
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4) {
    if (this.settingViewFactory == null) {
      GuiTheme guiTheme = this.getGuiTheme();
      guiRenderer.text(
          "Right-click a module", this.column.x + 16.0F, y + 30.0F, 13.0F, guiTheme.clampAndRGB());
      guiRenderer.text(
          "to edit its settings", this.column.x + 16.0F, y + 46.0F, 13.0F, guiTheme.clampAndRGB());
    } else {
      float amount2 = this.amount;
      float y2 = y;
      boolean flag = "Storage ESP".equals(this.settingViewFactory.text());
      if (flag) {
        float floatValue5 = this.contentHeight(guiRenderer);
        guiRenderer.applyGuiRenderer(
            this.column.x + 3.0F,
            y - 3.0F,
            amount2 + 6.0F,
            floatValue5 + 6.0F,
            8.0F,
            GuiColorMath.clamp(-16777216, 0.12F));
        guiRenderer.rectOutline(
            this.column.x + 3.0F,
            y - 3.0F,
            amount2 + 6.0F,
            floatValue5 + 6.0F,
            8.0F,
            0.7F,
            GuiColorMath.clamp(-1, 0.075F));
      }
      for (SettingComponent settingComponent : this.settingComponents) {
        if (settingComponent.matchesState()) {
          settingComponent.updateX(this.column.x + 6.0F, y2, amount2);
          settingComponent.render(guiRenderer, floatValue, floatValue2);
          y2 += settingComponent.height(guiRenderer) + (flag ? 3.0F : 6.0F);
        }
      }
    }
  }

  @Override
  public boolean mouseClicked(float floatValue, float floatValue2, int intValue) {
    if (this.settingViewFactory == null) {
      return false;
    }
    for (SettingComponent settingComponent : this.settingComponents) {
      if (settingComponent.matchesState()
          && settingComponent.mouseClicked(floatValue, floatValue2, intValue)) {
        return true;
      }
    }
    return false;
  }

  @Override
  public void mouseDragged(float floatValue, float floatValue2) {
    for (SettingComponent settingComponent : this.settingComponents) {
      settingComponent.mouseDragged(floatValue, floatValue2);
    }
  }

  @Override
  public void mouseReleased() {
    for (SettingComponent settingComponent : this.settingComponents) {
      settingComponent.mouseReleased();
    }
  }

  @Override
  public boolean keyPressed(int intValue) {
    for (SettingComponent settingComponent : this.settingComponents) {
      if (settingComponent.keyPressed(intValue)) {
        return true;
      }
    }
    return false;
  }

  @Override
  public boolean charTyped(int intValue) {
    for (SettingComponent settingComponent : this.settingComponents) {
      if (settingComponent.charTyped(intValue)) {
        return true;
      }
    }
    return false;
  }

  @Override
  public boolean isListening() {
    for (SettingComponent settingComponent : this.settingComponents) {
      if (settingComponent.isListening()) {
        return true;
      }
    }
    return false;
  }
}
