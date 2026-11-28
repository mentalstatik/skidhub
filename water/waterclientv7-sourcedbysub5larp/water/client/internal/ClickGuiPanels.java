package water.client.internal;

import net.minecraft.client.MinecraftClient;
import water.client.module.FeatureModule;
import water.client.module.features.WaterModule;

public class ClickGuiPanels {
  private final SettingViewFactory settingViewFactory;
  private final GuiThemeState guiThemeState;
  private final ClickGuiLayout clickGuiLayout;
  private final GuiAnimation guiAnimation = new GuiAnimation(140.0F, 0.0F);
  private final GuiAnimation primaryGuiAnimation = new GuiAnimation(160.0F, 0.0F);
  private SettingsPanel settingsPanel;
  private final GuiAnimation secondaryGuiAnimation = new GuiAnimation(240.0F, 0.0F);
  private boolean enabled;
  private float amount;
  private float x;
  private float primaryAmount;
  private float secondaryAmount;
  private static final String elementCodec = "Friends";

  public ClickGuiPanels(
      SettingViewFactory settingViewFactory2,
      GuiThemeState guiThemeState2,
      ClickGuiLayout clickGuiLayout2) {
    this.settingViewFactory = settingViewFactory2;
    this.guiThemeState = guiThemeState2;
    this.clickGuiLayout = clickGuiLayout2;
    this.primaryGuiAnimation.updateSecondaryAmount(settingViewFactory2.isEnabled() ? 1.0F : 0.0F);
  }

  public SettingViewFactory getSettingViewFactory() {
    return this.settingViewFactory;
  }

  public void updateAmount(float secondaryAmount2) {
    GuiPanel.ensureInitialized();
    this.secondaryAmount = secondaryAmount2;
    if (this.settingsPanel != null) {
      this.settingsPanel.updateAmount(secondaryAmount2 - 24.0F);
    }
  }

  public void updateAmount(float x2, float primaryAmount2, float secondaryAmount2) {
    this.x = x2;
    GuiPanel.ensureInitialized();
    this.primaryAmount = primaryAmount2;
    this.secondaryAmount = secondaryAmount2;
    if (this.settingsPanel != null) {
      this.settingsPanel.updateAmount(secondaryAmount2 - 24.0F);
    }
  }

  private float getAmount() {
    return WaterModule.roundAndMax();
  }

  public float getAmount(GuiRenderer guiRenderer) {
    GuiPanel.ensureInitialized();
    if (!this.enabled && this.secondaryGuiAnimation.canClamp()) {
      this.settingsPanel = null;
    }
    this.amount =
        this.settingsPanel == null
            ? 0.0F
            : this.settingsPanel.contentHeightWithGuiRenderer(guiRenderer)
                * this.secondaryGuiAnimation.clamp();
    return this.getAmount() + this.amount;
  }

  public void getAmount(GuiRenderer guiRenderer, float floatValue, float floatValue2) {
    GuiTheme guiTheme = this.getGuiTheme();
    GuiPanel.ensureInitialized();
    float amount2 = this.getAmount();
    boolean flag =
        floatValue >= this.x
            && floatValue <= this.x + this.secondaryAmount
            && floatValue2 >= this.primaryAmount
            && floatValue2 <= this.primaryAmount + amount2;
    this.guiAnimation.clamp(flag ? 1.0F : 0.0F);
    this.primaryGuiAnimation.clamp(this.settingViewFactory.isEnabled() ? 1.0F : 0.0F);
    float floatValue3 = this.primaryGuiAnimation.clamp();
    guiRenderer.getMatrices();
    guiRenderer.updateSmoothness(1.0F);
    if (floatValue3 > 0.001F) {
      guiRenderer.applyGuiRenderer(
          this.x,
          this.primaryAmount + 1.0F,
          this.secondaryAmount,
          amount2 - 2.0F,
          WaterModule.clampForRowRoundnessSetting(),
          GuiColorMath.clamp(WaterModule.getRGBForActiveRowColorSetting(), floatValue3));
    }
    if (this.guiAnimation.clamp() > 0.01F) {
      guiRenderer.applyGuiRenderer(
          this.x,
          this.primaryAmount + 1.0F,
          this.secondaryAmount,
          amount2 - 2.0F,
          WaterModule.clampForRowRoundnessSetting(),
          GuiColorMath.clamp(-1, 0.055F * this.guiAnimation.clamp()));
    }
    WaterModule.ensureInitialized();
    String message = this.settingViewFactory.text();
    float floatValue4 = this.x + 6.0F;
    float floatValue5 = this.primaryAmount + amount2 / 2.0F;
    WaterModule.ensureInitialized();
    guiRenderer.matchesState(
        message,
        floatValue4,
        floatValue5,
        16.0F,
        GuiColorMath.computeCount(-6909537, -1, floatValue3),
        this.secondaryAmount - 14.0F);
    if (this.settingsPanel != null && this.amount > 0.5F) {
      float waterclient_chatAnimDisplacement = this.primaryAmount + amount2;
      guiRenderer.line(
          this.x + 8.0F,
          waterclient_chatAnimDisplacement,
          this.x + this.secondaryAmount - 8.0F,
          waterclient_chatAnimDisplacement,
          1.0F,
          GuiColorMath.clamp(guiTheme.getAlpha(), 0.12F));
      guiRenderer.getMatrices();
      guiRenderer.scissor(
          this.x, waterclient_chatAnimDisplacement, this.secondaryAmount, this.amount);
      guiRenderer.updateSmoothness(this.secondaryGuiAnimation.clamp());
      this.settingsPanel.renderContentWithGuiRendererAmountAmount(
          guiRenderer,
          this.x + 12.0F,
          waterclient_chatAnimDisplacement,
          floatValue,
          floatValue2,
          waterclient_chatAnimDisplacement + this.amount);
      guiRenderer.getMatricesForBooleanValues();
    }
    guiRenderer.getMatricesForBooleanValues();
    FeatureModule.ensureInitialized();
  }

  public void setSettingViewFactory() {
    GuiPanel.ensureInitialized();
    if (!this.enabled) {
      this.setSettingViewFactoryForSecondaryGuiAnimation();
    }
  }

  public boolean isEnabled() {
    return this.enabled;
  }

  private void setSettingViewFactoryForSecondaryGuiAnimation() {
    GuiPanel.ensureInitialized();
    this.enabled = !this.enabled;
    this.secondaryGuiAnimation.clamp(this.enabled ? 1.0F : 0.0F);
    if (!this.enabled && this.settingsPanel != null) {
      this.settingsPanel.mouseReleased();
      TextComponent.resetINSTANCE();
    } else if (this.settingsPanel == null) {
      ClickGuiLayout clickGuiLayout2 = new ClickGuiLayout();
      clickGuiLayout2.setSettingViewFactory(this.settingViewFactory);
      this.settingsPanel = new SettingsPanel(this.guiThemeState, clickGuiLayout2);
      this.settingsPanel.clear(this.settingViewFactory);
      this.settingsPanel.updateAmount(this.secondaryAmount - 24.0F);
    }
  }

  private GuiTheme getGuiTheme() {
    return this.guiThemeState.getGuiTheme();
  }

  public boolean canAmount(float floatValue, float floatValue2, int intValue) {
    GuiPanel.ensureInitialized();
    if (floatValue >= this.x
        && floatValue <= this.x + this.secondaryAmount
        && floatValue2 >= this.primaryAmount
        && floatValue2 <= this.primaryAmount + this.getAmount()) {
      if (intValue == 0
          && elementCodec.equals(this.settingViewFactory.text())
          && MinecraftClient.getInstance().currentScreen instanceof ClickGuiScreen clickGuiScreen) {
        clickGuiScreen.openFriends();
        return true;
      }
      if (intValue == 1) {
        this.setSettingViewFactoryForSecondaryGuiAnimation();
      } else if (intValue == 0) {
        this.settingViewFactory.isEnabledForLegacyModule();
        this.settingViewFactory.isEnabled();
      }
      return true;
    } else {
      return this.enabled
          && this.settingsPanel != null
          && floatValue >= this.x
          && floatValue <= this.x + this.secondaryAmount
          && floatValue2 >= this.primaryAmount + this.getAmount()
          && floatValue2 <= this.primaryAmount + this.getAmount() + this.amount
          && this.settingsPanel.mouseClicked(floatValue, floatValue2, intValue);
    }
  }

  public void applyClickGuiPanels(float floatValue, float floatValue2) {
    GuiPanel.ensureInitialized();
    if (this.enabled && this.settingsPanel != null) {
      this.settingsPanel.mouseDragged(floatValue, floatValue2);
    }
  }

  public void applyClickGuiPanels() {
    GuiPanel.ensureInitialized();
    if (this.settingsPanel != null) {
      this.settingsPanel.mouseReleased();
    }
  }

  public boolean matchesCount(int intValue) {
    GuiPanel.ensureInitialized();
    return this.enabled && this.settingsPanel != null && this.settingsPanel.keyPressed(intValue);
  }

  public boolean matchesCountForSettingsPanel(int intValue) {
    GuiPanel.ensureInitialized();
    return this.enabled && this.settingsPanel != null && this.settingsPanel.charTyped(intValue);
  }

  public boolean isListening() {
    GuiPanel.ensureInitialized();
    return this.enabled && this.settingsPanel != null && this.settingsPanel.isListening();
  }
}
