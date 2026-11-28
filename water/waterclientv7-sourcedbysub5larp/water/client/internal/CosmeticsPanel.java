package water.client.internal;

import java.awt.Color;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.function.Supplier;
import water.client.legacy.LegacyModule;
import water.client.legacy.LegacyModuleManager;
import water.client.module.FeatureModule;
import water.client.module.features.CosmeticsModule;

public final class CosmeticsPanel {
  private boolean enabled;
  private int count;
  private int primaryCount;
  private float amount;
  private float waterclient_chatAnimDisplacement;
  private float nativeScale = 1.0F;
  private float primaryAmount;
  private float secondaryAmount;
  private final List<SettingComponent> settingComponents = new ArrayList<>();
  private SettingComponent settingComponent;

  public boolean isEnabled() {
    return this.enabled;
  }

  public void resetEnabled() {
    this.enabled = true;
    this.primaryCount = 0;
    this.rebuild();
  }

  public void resetSettingComponent() {
    this.resetSettingComponentForSettingComponents();
    MultiSelectComponent.resetListening();
    this.enabled = false;
  }

  private CosmeticsModule getINSTANCE() {
    return CosmeticsModule.INSTANCE;
  }

  private SettingValue<?> setting(String text) {
    return this.getINSTANCE().getSettings().stream()
        .filter(settingValue -> settingValue.getName().equals(text))
        .findFirst()
        .orElseThrow();
  }

  private String getString() {
    return this.count == 1 ? "Angel Wings" : "Hats";
  }

  private ModeSetting setting() {
    return (ModeSetting) this.setting(this.count == 1 ? "Wing Style" : "Style");
  }

  private List getStrings() {
    return this.setting().getStrings();
  }

  private boolean canString() {
    return (Boolean) this.setting(this.getString()).getValue();
  }

  private void rebuild() {
    this.resetSettingComponentForSettingComponents();
    MultiSelectComponent.resetListening();
    this.settingComponents.clear();
    this.primaryAmount = 0.0F;
    if (this.getINSTANCE() != null) {
      GuiThemeState guI_THEME_STATE = GuiStateStore.getGUI_THEME_STATE();
      SettingValue settingValue = this.setting(this.getString());
      List settingComponents2 = this.settingComponents;
      String text = this.count == 1 ? "Show wings" : "Show hats";
      Supplier supplier = settingValue::getValue;
      settingComponents2.add(
          new BooleanComponent(
              guI_THEME_STATE,
              new BooleanSettingView(
                  text,
                  supplier,
                  value -> {
                    settingValue.setValue(value);
                    if (value && !this.getINSTANCE().isEnabled()) {
                      this.getINSTANCE().updateEnabled(true);
                    }
                  })));
      ModeSetting modeSetting = (ModeSetting) this.setting("Players");
      this.settingComponents.add(
          new ModeComponent(
              guI_THEME_STATE,
              new ModeSettingView(
                  "Players",
                  modeSetting::getValue,
                  modeSetting::setValue,
                  modeSetting.getStrings())));
      if (this.count == 1) {
        this.settingForSettingComponents("Wing Size");
        this.settingForSettingComponents("Wing Distance");
        this.settingWithString("Wing Movement");
        this.color("Wing Color");
      } else {
        this.settingForSettingComponents("Size");
        this.settingForSettingComponents("Height Offset");
        this.color("Hat Color");
        this.color("Band Color");
      }
      LegacyModule string = LegacyModuleManager.getINSTANCE().getString("Cosmetics");
      if (string != null) {
        settingComponents2 = this.settingComponents;
        supplier = () -> string.getINSTANCE().getKey();
        settingComponents2.add(
            new MultiSelectComponent(
                guI_THEME_STATE,
                new BindSettingView(
                    "Keybind",
                    supplier,
                    key ->
                        string.resetTertiaryEnabled(
                            key < 0 ? KeyBind.INSTANCE : new KeyBind(key)))));
      }
    }
  }

  private void settingForSettingComponents(String text) {
    SettingValue<Double> settingValue = (SettingValue<Double>) this.setting(text);
    this.settingComponents.add(
        new NumberComponent(
            GuiStateStore.getGUI_THEME_STATE(),
            new NumberSettingView(
                text,
                settingValue::getValue,
                settingValue::setValue,
                settingValue.getMinimum(),
                settingValue.getMaximum(),
                false)));
  }

  private void settingWithString(String text) {
    SettingValue<Boolean> settingValue = (SettingValue<Boolean>) this.setting(text);
    this.settingComponents.add(
        new BooleanComponent(
            GuiStateStore.getGUI_THEME_STATE(),
            new BooleanSettingView(text, settingValue::getValue, settingValue::setValue)));
  }

  private void color(String text) {
    SettingValue settingValue = this.setting(text);
    this.settingComponents.add(
        new ColorComponent(
            GuiStateStore.getGUI_THEME_STATE(),
            new ColorSettingView(
                text,
                () -> ((Color) settingValue.getValue()).getRGB(),
                intValue -> settingValue.setValue(new Color(intValue, true)))));
  }

  public void getINSTANCE(
      GuiRenderer guiRenderer,
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4) {
    if (this.enabled && this.getINSTANCE() != null) {
      GuiTheme guiTheme = GuiStateStore.getGUI_THEME_STATE().getGuiTheme();
      this.nativeScale =
          Math.min(1.0F, Math.min((floatValue3 - 24.0F) / 860.0F, (floatValue4 - 24.0F) / 560.0F));
      this.amount = (floatValue3 - 860.0F * this.nativeScale) / 2.0F;
      this.waterclient_chatAnimDisplacement = (floatValue4 - 560.0F * this.nativeScale) / 2.0F;
      float floatValue5 = (floatValue - this.amount) / this.nativeScale;
      float floatValue6 = (floatValue2 - this.waterclient_chatAnimDisplacement) / this.nativeScale;
      guiRenderer.applyGuiRenderer(0.0F, 0.0F, floatValue3, floatValue4, 0.0F, -1728053248);
      guiRenderer.getMatrices();
      guiRenderer.getMatrices(this.amount, this.waterclient_chatAnimDisplacement);
      guiRenderer.getMatrices(this.nativeScale);
      guiRenderer.rectGradient(0.0F, 0.0F, 860.0F, 560.0F, 20.0F, -15394784, -16250352, true);
      guiRenderer.rectOutline(
          0.0F, 0.0F, 860.0F, 560.0F, 20.0F, 1.0F, GuiColorMath.clamp(guiTheme.getAlpha(), 0.28F));
      guiRenderer.text("Wardrobe", 24.0F, 31.0F, 22.0F, guiTheme.getRGBForGuiTheme());
      guiRenderer.text(
          "Choose a style and customize it here", 24.0F, 55.0F, 12.0F, guiTheme.clampAndRGB());
      this.getGUI_THEME_STATE(
          guiRenderer, 768.0F, 20.0F, 68.0F, 30.0F, "Close", false, floatValue5, floatValue6);
      boolean flag = this.count == 0;
      this.getGUI_THEME_STATE(
          guiRenderer, 24.0F, 82.0F, 254.0F, 32.0F, "Hats", flag, floatValue5, floatValue6);
      flag = this.count == 1;
      this.getGUI_THEME_STATE(
          guiRenderer, 286.0F, 82.0F, 254.0F, 32.0F, "Wings", flag, floatValue5, floatValue6);
      guiRenderer.text(
          this.count == 1 ? "Wing collection" : "Hat collection",
          24.0F,
          130.0F,
          12.0F,
          guiTheme.clampAndRGB());
      guiRenderer.text("Customize", 572.0F, 130.0F, 13.0F, guiTheme.getRGBForGuiTheme());
      List strings = this.getStrings();
      int intValue = this.primaryCount * 6;
      for (int index = 0; index < 6 && intValue + index < strings.size(); index++) {
        String c = (String) strings.get(intValue + index);
        float x = 24 + index % 3 * 174;
        float y = 146 + index / 3 * 148;
        boolean flag4 = this.setting().equalsIgnoreCase(c);
        boolean flag5 = matchesAmount(floatValue5, floatValue6, x, y, 164.0F, 136.0F);
        guiRenderer.rectGradient(
            x,
            y,
            164.0F,
            136.0F,
            12.0F,
            GuiColorMath.computeCount(-14670543, guiTheme.getAlpha(), flag4 ? 0.12F : 0.0F),
            -15723749,
            true);
        guiRenderer.rectOutline(
            x,
            y,
            164.0F,
            136.0F,
            12.0F,
            flag4 ? 1.5F : 1.0F,
            GuiColorMath.clamp(
                flag4 ? guiTheme.getAlpha() : -1, flag4 ? 0.8F : (flag5 ? 0.25F : 0.08F)));
        String text = c.toLowerCase(Locale.ROOT).replace(' ', '_');
        int intValue2 =
            this.count == 1 ? ((Color) this.setting("Wing Color").getValue()).getRGB() : -1;
        String text2 = this.count == 1 ? "wardrobe/" : "previews/";
        guiRenderer.image(
            "waterclient:textures/cosmetics/" + text2 + text + ".png",
            x + 6.0F,
            y + 6.0F,
            152.0F,
            102.0F,
            intValue2);
        guiRenderer.text(c, x + 10.0F, y + 120.0F, 12.0F, guiTheme.getRGBForGuiTheme());
        if (flag4) {
          guiRenderer.text("Selected", x + 106.0F, y + 120.0F, 9.0F, guiTheme.computeCount());
        }
      }
      int intValue3 = (strings.size() + 5) / 6;
      if (intValue3 > 1) {
        this.getGUI_THEME_STATE(
            guiRenderer, 24.0F, 457.0F, 82.0F, 28.0F, "Previous", false, floatValue5, floatValue6);
        this.getGUI_THEME_STATE(
            guiRenderer, 458.0F, 457.0F, 82.0F, 28.0F, "Next", false, floatValue5, floatValue6);
        guiRenderer.text(
            "Page " + (this.primaryCount + 1) + " / " + intValue3,
            220.0F,
            471.0F,
            11.0F,
            guiTheme.clampAndRGB());
      }
      guiRenderer.line(555.0F, 122.0F, 555.0F, 492.0F, 1.0F, 553648127);
      this.secondaryAmount = 0.0F;
      for (SettingComponent settingComponent2 : this.settingComponents) {
        settingComponent2.setAmount(264.0F);
        this.secondaryAmount =
            this.secondaryAmount + (settingComponent2.height(guiRenderer) + 9.0F);
      }
      this.primaryAmount =
          Math.clamp(this.primaryAmount, 0.0F, Math.max(0.0F, this.secondaryAmount - 346.0F));
      guiRenderer.getMatrices();
      guiRenderer.scissor(568.0F, 146.0F, 272.0F, 346.0F);
      float y2 = 146.0F - this.primaryAmount;
      boolean flag6 = matchesAmount(floatValue5, floatValue6, 572.0F, 146.0F, 264.0F, 346.0F);
      for (SettingComponent settingComponent3 : this.settingComponents) {
        settingComponent3.updateX(572.0F, y2, 264.0F);
        settingComponent3.render(
            guiRenderer, flag6 ? floatValue5 : -10000.0F, flag6 ? floatValue6 : -10000.0F);
        y2 += settingComponent3.height(guiRenderer) + 9.0F;
      }
      guiRenderer.getMatricesForBooleanValues();
      if (this.secondaryAmount > 346.0F) {
        float floatValue7 = 119716.0F / this.secondaryAmount;
        guiRenderer.applyGuiRenderer(
            842.0F,
            146.0F + this.primaryAmount / (this.secondaryAmount - 346.0F) * (346.0F - floatValue7),
            3.0F,
            floatValue7,
            2.0F,
            GuiColorMath.clamp(guiTheme.getAlpha(), 0.65F));
      }
      guiRenderer.line(24.0F, 505.0F, 836.0F, 505.0F, 1.0F, 553648127);
      String c2 =
          !this.getINSTANCE().isEnabled()
              ? "Cosmetics are disabled"
              : (this.canString() ? "Visible in third person" : "This category is disabled");
      guiRenderer.text(c2, 24.0F, 531.0F, 11.0F, guiTheme.clampAndRGB());
      String c3 =
          this.canString() && this.getINSTANCE().isEnabled()
              ? "Disable category"
              : "Enable category";
      flag = this.canString() && this.getINSTANCE().isEnabled();
      this.getGUI_THEME_STATE(
          guiRenderer, 650.0F, 517.0F, 186.0F, 28.0F, c3, flag, floatValue5, floatValue6);
      guiRenderer.getMatricesForBooleanValues();
    }
  }

  private void getGUI_THEME_STATE(
      GuiRenderer guiRenderer,
      float x,
      float y,
      float floatValue,
      float floatValue2,
      String c,
      boolean flag,
      float floatValue3,
      float floatValue4) {
    GuiTheme guiTheme = GuiStateStore.getGUI_THEME_STATE().getGuiTheme();
    int intValue;
    if (flag) {
      intValue = GuiColorMath.clamp(guiTheme.getAlpha(), 0.25F);
    } else {
      intValue =
          matchesAmount(floatValue3, floatValue4, x, y, floatValue, floatValue2)
              ? -14078148
              : -14999509;
    }
    guiRenderer.applyGuiRenderer(x, y, floatValue, floatValue2, 8.0F, intValue);
    guiRenderer.text(
        c,
        x + (floatValue - guiRenderer.matchesState(c, 12.0F)) / 2.0F,
        y + floatValue2 / 2.0F,
        12.0F,
        flag ? guiTheme.computeCount() : guiTheme.getRGBForGuiTheme());
  }

  public void getINSTANCE(float floatValue, float floatValue2, int intValue) {
    if (this.getINSTANCE() != null) {
      float floatValue3 = (floatValue - this.amount) / this.nativeScale;
      float floatValue4 = (floatValue2 - this.waterclient_chatAnimDisplacement) / this.nativeScale;
      if (MultiSelectComponent.matchesStateForMultiSelectComponent()) {
        MultiSelectComponent.canResetListening(intValue);
      } else {
        if (matchesAmount(floatValue3, floatValue4, 572.0F, 146.0F, 264.0F, 346.0F)) {
          for (SettingComponent settingComponent2 : this.settingComponents) {
            if (settingComponent2.mouseClicked(floatValue3, floatValue4, intValue)) {
              this.settingComponent = settingComponent2;
              return;
            }
          }
        }
        if (intValue == 0) {
          if (matchesAmount(floatValue3, floatValue4, 768.0F, 20.0F, 68.0F, 30.0F)) {
            this.resetSettingComponent();
          } else {
            for (int index = 0; index < 2; index++) {
              float floatValue5 = 24 + index * 262;
              if (matchesAmount(floatValue3, floatValue4, floatValue5, 82.0F, 254.0F, 32.0F)) {
                this.count = index;
                this.primaryCount = 0;
                this.rebuild();
                return;
              }
            }
            List strings = this.getStrings();
            for (int index2 = 0;
                index2 < 6 && this.primaryCount * 6 + index2 < strings.size();
                index2++) {
              float floatValue6 = 24 + index2 % 3 * 174;
              float floatValue7 = 146 + index2 / 3 * 148;
              if (matchesAmount(
                  floatValue3, floatValue4, floatValue6, floatValue7, 164.0F, 136.0F)) {
                this.setting().setValue((String) strings.get(this.primaryCount * 6 + index2));
                return;
              }
            }
            if (matchesAmount(floatValue3, floatValue4, 24.0F, 457.0F, 82.0F, 28.0F)) {
              this.primaryCount = Math.max(0, this.primaryCount - 1);
            } else {
              if (matchesAmount(floatValue3, floatValue4, 458.0F, 457.0F, 82.0F, 28.0F)) {
                this.primaryCount = Math.min((strings.size() - 1) / 6, this.primaryCount + 1);
              } else {
                if (matchesAmount(floatValue3, floatValue4, 650.0F, 517.0F, 186.0F, 28.0F)) {
                  boolean value = !this.getINSTANCE().isEnabled() || !this.canString();
                  ((SettingValue<Boolean>) this.setting(this.getString())).setValue(value);
                  if (value && !this.getINSTANCE().isEnabled()) {
                    this.getINSTANCE().updateEnabled(true);
                  }
                }
              }
            }
          }
        }
      }
    }
  }

  public void applyCosmeticsPanel(float floatValue, float floatValue2) {
    if (this.settingComponent != null) {
      this.settingComponent.mouseDragged(
          (floatValue - this.amount) / this.nativeScale,
          (floatValue2 - this.waterclient_chatAnimDisplacement) / this.nativeScale);
    }
  }

  public void resetSettingComponentForSettingComponents() {
    for (SettingComponent settingComponent2 : this.settingComponents) {
      settingComponent2.mouseReleased();
    }
    this.settingComponent = null;
    FeatureModule.ensureInitialized();
  }

  public void resetSettingComponent(float floatValue, float floatValue2, double doubleValue) {
    float floatValue3 = (floatValue - this.amount) / this.nativeScale;
    float floatValue4 = (floatValue2 - this.waterclient_chatAnimDisplacement) / this.nativeScale;
    if (matchesAmount(floatValue3, floatValue4, 572.0F, 146.0F, 264.0F, 346.0F)) {
      this.resetSettingComponentForSettingComponents();
      this.primaryAmount =
          Math.clamp(
              this.primaryAmount - (float) doubleValue * 32.0F,
              0.0F,
              Math.max(0.0F, this.secondaryAmount - 346.0F));
    }
  }

  public boolean matchesState(int intValue) {
    if (MultiSelectComponent.matchesStateForMultiSelectComponent()) {
      MultiSelectComponent.matchesCount(intValue);
      return true;
    }
    for (SettingComponent settingComponent2 : this.settingComponents) {
      if (settingComponent2.keyPressed(intValue)) {
        return true;
      }
    }
    return false;
  }

  public void applyCosmeticsPanel(int intValue) {
    for (SettingComponent settingComponent2 : this.settingComponents) {
      if (settingComponent2.charTyped(intValue)) {
        return;
      }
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
        && floatValue2 >= floatValue4
        && floatValue < floatValue3 + floatValue5
        && floatValue2 < floatValue4 + floatValue6;
  }
}
