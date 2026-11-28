package water.client.legacy.module;

import java.awt.Color;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import net.minecraft.block.Block;
import net.minecraft.registry.Registries;
import water.client.internal.ActionSetting;
import water.client.internal.AlternateBlockSetting;
import water.client.internal.BindSetting;
import water.client.internal.BlockSelectionSetting;
import water.client.internal.BooleanSetting;
import water.client.internal.BooleanValueSetting;
import water.client.internal.ChoiceSetting;
import water.client.internal.ColorSetting;
import water.client.internal.CombatAssistModule;
import water.client.internal.KeyActivatedModule;
import water.client.internal.KeyBind;
import water.client.internal.LegacyModeSetting;
import water.client.internal.LegacySetting;
import water.client.internal.ModeOption;
import water.client.internal.ModeSetting;
import water.client.internal.MultiSelectSetting;
import water.client.internal.MultiSelectionSetting;
import water.client.internal.NumberSetting;
import water.client.internal.NumberValueSetting;
import water.client.internal.SeparatorSetting;
import water.client.internal.SettingValue;
import water.client.internal.TextSetting;
import water.client.internal.TextValueSetting;
import water.client.legacy.LegacyCategory;
import water.client.legacy.LegacyModule;
import water.client.module.FeatureCategory;
import water.client.module.FeatureModule;
import water.client.module.ModuleManager;
import water.client.module.features.BlockESPModule;
import water.client.module.features.ExtraESPModule;
import water.client.module.features.FreeLookModule;
import water.client.module.features.StorageESPModule;

public final class WaterClientModuleModule extends LegacyModule {
  private final FeatureModule val$active;

  public WaterClientModuleModule(FeatureModule val$active2) {
    FeatureCategory featureCategory = val$active2.getCategory();
    super(val$active2.getName(), "WaterClient module", computeLegacyCategory(featureCategory));
    this.val$active = val$active2;
    this.updateEnabled(val$active2.isEnabled());
    if (val$active2.getKeyBind() != 0) {
      super.resetTertiaryEnabled(KeyBind.computeKeyBind(val$active2.getKeyBind()));
      val$active2.clearKeyBind();
    }
    this.matchesState(val$active2);
    if (val$active2 instanceof FreeLookModule freeLookModule) {
      freeLookModule.setBooleanSupplier(
          () ->
              this.instance.getWindow() != null
                  && this.getINSTANCE().matchesStateForKeyBind()
                  && this.getINSTANCE().canBindDevice(this.instance.getWindow().getHandle()));
    }
    FeatureModule.ensureInitialized();
  }

  @Override
  public LegacyModule.BindMode getBindMode() {
    return this.val$active instanceof FreeLookModule freeLookModule && freeLookModule.isMode()
        ? LegacyModule.BindMode.HOLD
        : super.getBindMode();
  }

  public FeatureModule getVal$active() {
    return this.val$active;
  }

  @Override
  public boolean isEnabled() {
    return this.val$active.isEnabled();
  }

  @Override
  protected void onEnable() {
    this.updateEnabled(true);
    if (!this.val$active.isEnabled()) {
      this.val$active.updateEnabled(true);
    }
  }

  @Override
  protected void onDisable() {
    this.updateEnabled(false);
    if (this.val$active.isEnabled()) {
      this.val$active.updateEnabled(false);
    }
  }

  private void matchesState(FeatureModule val$active2) {
    if (val$active2 instanceof KeyActivatedModule keyActivatedModule
        && !(val$active2 instanceof CombatAssistModule combatAssistModule
            && !combatAssistModule.matchesState())) {
      this.getRunnable(
          new BindSetting("Activate Key", "Hold or press to activate") {
            @Override
            public int getKey() {
              return keyActivatedModule.computeCount();
            }

            @Override
            public KeyBind getValue() {
              return new KeyBind(this.getKey());
            }

            @Override
            public boolean isBound() {
              return this.getKey() != -1;
            }

            @Override
            public BindSetting setKey(int intValue) {
              keyActivatedModule.updateCount(intValue);
              return this;
            }
          });
    }
    this.registerBlockColors(val$active2);
    for (SettingValue settingValue2 : val$active2.getSettings()) {
      LegacySetting legacySetting = getName(val$active2, settingValue2);
      this.getRunnable(legacySetting);
    }
  }

  private void registerBlockColors(FeatureModule val$module) {
    if (val$module instanceof StorageESPModule
        || val$module instanceof BlockESPModule
        || val$module instanceof ExtraESPModule) {
      Map map = getMap(val$module);
      if (val$module instanceof StorageESPModule storageESPModule) {
        map.putAll(storageESPModule.copyOfForBlocksSetting());
      }
      for (SettingValue settingValue2 : val$module.getSettings()) {
        if (settingValue2 instanceof BlockSelectionSetting blockSelectionSetting) {
          for (Block block : blockSelectionSetting.unmodifiableSet()) {
            map.putIfAbsent(block, new Color(11115263));
          }
        }
      }
      for (Block block2 : Registries.BLOCK) {
        map.putIfAbsent(block2, new Color(11115263));
      }
      FeatureModule val$module2 = val$module;
      map.forEach(
          (value, value2) ->
              this.getRunnable(
                  new WaterClientModuleModule.ColorAdapter(
                      new SettingValue<Color>(
                          ((net.minecraft.block.Block) value).getName().getString() + " Color",
                          (java.awt.Color) value2) {
                        @Override
                        public boolean isVisible() {
                          if (val$module2 instanceof StorageESPModule storageESPModule2
                              && storageESPModule2.copyOfForBlocksSetting().containsKey(value)) {
                            return true;
                          } else {
                            for (SettingValue settingValue3 : val$module2.getSettings()) {
                              if (settingValue3
                                      instanceof BlockSelectionSetting blockSelectionSetting2
                                  && blockSelectionSetting2.matchesBlock(
                                      (net.minecraft.block.Block) value)) {
                                return true;
                              }
                            }
                            return false;
                          }
                        }

                        public Color getValue() {
                          return (java.awt.Color)
                              WaterClientModuleModule.getMap(val$module2)
                                  .getOrDefault(value, value2);
                        }

                        public void setValue(Color color) {
                          Map map2 = WaterClientModuleModule.getMap(val$module2);
                          map2.put(value, color);
                          if (val$module2 instanceof StorageESPModule storageESPModule3) {
                            storageESPModule3.applyStorageESPModule(map2);
                          } else if (val$module2 instanceof BlockESPModule blockESPModule) {
                            blockESPModule.clear(map2);
                          } else if (val$module2 instanceof ExtraESPModule extraESPModule) {
                            extraESPModule.clear(map2);
                          }
                          ModuleManager.INSTANCE.write();
                        }
                      },
                      (java.awt.Color) value2)));
    }
  }

  private static Map getMap(FeatureModule val$module) {
    if (val$module instanceof StorageESPModule storageESPModule) {
      return storageESPModule.getMap();
    } else if (val$module instanceof BlockESPModule blockESPModule) {
      return blockESPModule.getMap();
    } else {
      return val$module instanceof ExtraESPModule extraESPModule
          ? extraESPModule.getMap()
          : new LinkedHashMap();
    }
  }

  private static LegacySetting getName(final FeatureModule val$owner, SettingValue settingValue2) {
    if (settingValue2 instanceof BlockSelectionSetting blockSelectionSetting) {
      return new ActionSetting(
          blockSelectionSetting.getName(), "Choose blocks and their ESP colors") {
        private static final String d = "Select blocks (";

        {
          this.onClick(
              () -> new AlternateBlockSetting(val$owner, blockSelectionSetting).setScreen());
        }

        @Override
        public String getLabel() {
          return d + blockSelectionSetting.getCount() + ")";
        }

        @Override
        public boolean isVisible() {
          return blockSelectionSetting.isVisible();
        }
      };
    } else if (settingValue2 instanceof NumberValueSetting numberValueSetting) {
      return new SeparatorSetting(numberValueSetting.getName()) {
        @Override
        public boolean isVisible() {
          return numberValueSetting.isVisible();
        }
      };
    } else if (settingValue2 instanceof BooleanValueSetting booleanValueSetting2) {
      return new WaterClientModuleModule.BooleanActionAdapter(booleanValueSetting2);
    } else if (settingValue2 instanceof ModeSetting modeSetting2) {
      return new WaterClientModuleModule.ModeAdapter(modeSetting2);
    } else if (settingValue2 instanceof ChoiceSetting choiceSetting2) {
      return new WaterClientModuleModule.ChoiceAdapter(choiceSetting2);
    } else if (settingValue2 instanceof MultiSelectionSetting multiSelectionSetting2) {
      return new WaterClientModuleModule.MultiSelectAdapter(multiSelectionSetting2);
    } else if (settingValue2 instanceof TextValueSetting textValueSetting2) {
      return new WaterClientModuleModule.NumericTextAdapter(textValueSetting2);
    } else {
      Object value = settingValue2.getValue();
      if (value instanceof Boolean) {
        return new WaterClientModuleModule.BooleanAdapter(settingValue2);
      } else if (value instanceof Number) {
        return new WaterClientModuleModule.NumberAdapter(settingValue2);
      } else if (value instanceof String) {
        return new WaterClientModuleModule.TextAdapter(settingValue2);
      } else {
        return value instanceof Color color
            ? new WaterClientModuleModule.ColorAdapter(settingValue2, color)
            : new SeparatorSetting(settingValue2.getName());
      }
    }
  }

  private static LegacyCategory computeLegacyCategory(FeatureCategory featureCategory) {
    if (featureCategory == null) {
      return LegacyCategory.UTILS;
    }
    LegacyCategory legacyCategory;
    switch (featureCategory) {
      case COMBAT:
        legacyCategory = LegacyCategory.COMBAT;
        break;
      case RENDER:
        legacyCategory = LegacyCategory.VISUALS;
        break;
      case CLIENT:
        legacyCategory = LegacyCategory.DISPLAY;
        break;
      case DONUT:
        legacyCategory = LegacyCategory.DONUT;
        break;
      case MISC:
        legacyCategory = LegacyCategory.UTILS;
        break;
      default:
        throw new MatchException(null, null);
    }
    return legacyCategory;
  }

  private static final class BooleanActionAdapter extends ActionSetting {
    private final BooleanValueSetting booleanValueSetting;

    private BooleanActionAdapter(BooleanValueSetting booleanValueSetting2) {
      super(booleanValueSetting2.getName(), "");
      this.booleanValueSetting = booleanValueSetting2;
      this.computeActionSetting(String.valueOf(booleanValueSetting2.getValue()));
      this.onClick(booleanValueSetting2::applyBooleanValueSetting);
    }

    @Override
    public boolean isVisible() {
      return this.booleanValueSetting.isVisible();
    }
  }

  private static final class BooleanAdapter extends BooleanSetting {
    private final SettingValue<Boolean> settingValue;

    private BooleanAdapter(SettingValue<Boolean> settingValue2) {
      super(settingValue2.getName(), "");
      this.settingValue = settingValue2;
    }

    @Override
    public boolean getValue() {
      Boolean value = this.settingValue.getValue();
      return value != null && value;
    }

    @Override
    public BooleanSetting setValue(boolean value) {
      this.settingValue.setValue(value);
      this.applyLegacySetting();
      return this;
    }

    @Override
    public boolean isVisible() {
      return this.settingValue.isVisible();
    }
  }

  private static final class ChoiceAdapter extends LegacyModeSetting {
    private final ChoiceSetting choiceSetting;
    private final List<String> strings;
    private static final String d = "Choose";

    private ChoiceAdapter(ChoiceSetting choiceSetting2) {
      super(choiceSetting2.getName(), "");
      this.choiceSetting = choiceSetting2;
      this.strings = new ArrayList<>();
      for (ModeOption modeOption : choiceSetting2.getModeOptions()) {
        this.strings.add(modeOption.label());
      }
      this.computeLegacyModeSetting(this.strings.toArray(new String[0]));
      super.selected(this.matchesModeOption());
    }

    @Override
    public String getSelected() {
      return this.matchesModeOption();
    }

    @Override
    public String getValue() {
      return this.matchesModeOption();
    }

    @Override
    public LegacyModeSetting selected(String headAccessory) {
      for (ModeOption modeOption : this.choiceSetting.getModeOptions()) {
        if (modeOption.label().equalsIgnoreCase(headAccessory)
            || modeOption.value().equalsIgnoreCase(headAccessory)) {
          this.choiceSetting.setValue(modeOption.value());
          super.selected(modeOption.label());
          return this;
        }
      }
      return this;
    }

    @Override
    public LegacyModeSetting setSelected(String selected2) {
      return this.selected(selected2);
    }

    @Override
    public boolean isVisible() {
      return this.choiceSetting.isVisible();
    }

    private String matchesModeOption() {
      ModeOption modeOption = this.choiceSetting.matchesModeOption();
      return modeOption == null ? d : modeOption.label();
    }
  }

  private static final class ColorAdapter extends ColorSetting {
    private final SettingValue<Color> settingValue;

    private ColorAdapter(SettingValue<Color> settingValue2, Color color) {
      super(settingValue2.getName(), "");
      this.settingValue = settingValue2;
      super.setColor(color.getRGB());
    }

    @Override
    public int getColor() {
      Color value = this.settingValue.getValue();
      return value == null ? super.getColor() : value.getRGB();
    }

    @Override
    public ColorSetting setColor(int color) {
      this.settingValue.setValue(new Color(color, true));
      super.setColor(color);
      return this;
    }

    @Override
    public boolean isVisible() {
      return this.settingValue.isVisible();
    }
  }

  private static final class ModeAdapter extends LegacyModeSetting {
    private final ModeSetting modeSetting;

    private ModeAdapter(ModeSetting modeSetting2) {
      super(modeSetting2.getName(), "");
      this.modeSetting = modeSetting2;
      this.computeLegacyModeSetting(modeSetting2.getStrings().toArray(new String[0]));
      super.selected(modeSetting2.getValue());
    }

    @Override
    public String getSelected() {
      return this.modeSetting.getValue();
    }

    @Override
    public String getValue() {
      return this.modeSetting.getValue();
    }

    @Override
    public LegacyModeSetting selected(String value) {
      this.modeSetting.setValue(value);
      super.selected(this.modeSetting.getValue());
      return this;
    }

    @Override
    public LegacyModeSetting setSelected(String selected2) {
      return this.selected(selected2);
    }

    @Override
    public boolean is(String text) {
      return this.modeSetting.equalsIgnoreCase(text);
    }

    @Override
    public boolean isVisible() {
      return this.modeSetting.isVisible();
    }
  }

  private static final class MultiSelectAdapter extends MultiSelectSetting {
    private final MultiSelectionSetting multiSelectionSetting;

    private MultiSelectAdapter(MultiSelectionSetting multiSelectionSetting2) {
      super(multiSelectionSetting2.getName(), "");
      this.multiSelectionSetting = multiSelectionSetting2;
      ArrayList<String> arrayList = new ArrayList<>();
      ArrayList<String> arrayList2 = new ArrayList<>();
      var value = multiSelectionSetting2.getValue();
      for (ModeOption modeOption : multiSelectionSetting2.getModeOptions()) {
        arrayList.add(modeOption.label());
        if (value.contains(modeOption.value())) {
          arrayList2.add(modeOption.label());
        }
      }
      this.computeMultiSelectSetting(arrayList.toArray(new String[0]));
      this.computeMultiSelectSettingForAliasesList(arrayList2.toArray(new String[0]));
    }

    @Override
    public boolean toggle(String headAccessory) {
      for (ModeOption modeOption : this.multiSelectionSetting.getModeOptions()) {
        if (modeOption.label().equalsIgnoreCase(headAccessory)
            || modeOption.value().equalsIgnoreCase(headAccessory)) {
          this.multiSelectionSetting.remove(modeOption.value());
          return super.toggle(modeOption.label());
        }
      }
      return false;
    }

    @Override
    public boolean isVisible() {
      return this.multiSelectionSetting.isVisible();
    }
  }

  private static final class NumberAdapter extends NumberSetting {
    private final SettingValue<Number> settingValue;

    private NumberAdapter(SettingValue settingValue2) {
      super(settingValue2.getName(), "");
      this.settingValue = settingValue2;
      Object value = settingValue2.getValue();
      float value2 = computeAmount(value, 0.0F);
      Object minimum = settingValue2.getMinimum();
      float floatValue = Math.min(0.0F, value2);
      float rainGradient = computeAmount(minimum, floatValue);
      minimum = settingValue2.getMaximum();
      float floatValue2 = Math.max(1.0F, value2);
      float floatValue3 = computeAmount(minimum, floatValue2);
      if (rainGradient == floatValue3) {
        floatValue3 = rainGradient + 1.0F;
      }
      if (settingValue2.getValue() instanceof Integer) {
        this.computeAmount(Math.round(rainGradient), Math.round(floatValue3));
      } else {
        this.computeAmount(rainGradient, floatValue3);
      }
      this.computeAmount(
          !(settingValue2.getValue() instanceof Integer)
                  && !(settingValue2.getMinimum() instanceof Integer)
                  && !(settingValue2.getMaximum() instanceof Integer)
              ? 0.1F
              : 1.0F);
      super.setValue(value2);
    }

    @Override
    public float getValue() {
      Object value = this.settingValue.getValue();
      float value2 = super.getValue();
      return computeAmount(value, value2);
    }

    @Override
    public float getFloat() {
      return this.getValue();
    }

    @Override
    public int getInt() {
      return Math.round(this.getValue());
    }

    @Override
    public NumberSetting setValue(float value) {
      Number value2 = this.settingValue.getValue();
      Number value3 = computeNumber(value, value2);
      this.settingValue.setValue(value3);
      super.setValue(value);
      return this;
    }

    @Override
    public boolean isVisible() {
      return this.settingValue.isVisible();
    }

    private static float computeAmount(Object value, float floatValue) {
      return value instanceof Number number ? number.floatValue() : floatValue;
    }

    private static Number computeNumber(float floatValue, Number number) {
      if (number instanceof Integer) {
        return Math.round(floatValue);
      } else if (number instanceof Double) {
        return (double) floatValue;
      } else if (number instanceof Long) {
        return (long) Math.round(floatValue);
      } else if (number instanceof Short) {
        return (short) Math.round(floatValue);
      } else {
        return number instanceof Byte ? (byte) Math.round(floatValue) : floatValue;
      }
    }
  }

  private static final class NumericTextAdapter extends NumberSetting {
    private final TextValueSetting textValueSetting;

    private NumericTextAdapter(TextValueSetting textValueSetting2) {
      super(textValueSetting2.getName(), "");
      this.textValueSetting = textValueSetting2;
      Object minimum = textValueSetting2.getMinimum();
      int intValue = computeCount(minimum, 0);
      Object maximum = textValueSetting2.getMaximum();
      int intValue2 = Math.max(1, textValueSetting2.getValue());
      this.computeAmount(intValue, computeCount(maximum, intValue2));
      this.computeAmount(1.0F);
      super.setValue(textValueSetting2.getValue().intValue());
    }

    @Override
    public float getValue() {
      return this.textValueSetting.getValue().intValue();
    }

    @Override
    public NumberSetting setValue(float value) {
      this.textValueSetting.setValue(Math.round(value));
      super.setValue(value);
      return this;
    }

    @Override
    public boolean isVisible() {
      return this.textValueSetting.isVisible();
    }

    private static int computeCount(Object value, int intValue) {
      return value instanceof Number number ? number.intValue() : intValue;
    }
  }

  private static final class TextAdapter extends TextSetting {
    private final SettingValue<String> settingValue;

    private TextAdapter(SettingValue settingValue2) {
      super(settingValue2.getName(), "");
      this.settingValue = settingValue2;
      super.setText((String) settingValue2.getValue());
      int intValue = 256;
      this.computeTextSetting(intValue);
    }

    @Override
    public String getValue() {
      String text;
      if (this.settingValue.getValue() == null) {
        text = "";
      } else {
        text = this.settingValue.getValue();
      }
      return text;
    }

    @Override
    public String getText() {
      return this.getValue();
    }

    @Override
    public TextSetting setText(String text) {
      this.settingValue.setValue(text == null ? "" : text);
      super.setText(text);
      return this;
    }

    @Override
    public boolean isVisible() {
      return this.settingValue.isVisible();
    }
  }
}
