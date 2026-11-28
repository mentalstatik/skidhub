package water.client.internal;

import java.util.function.Supplier;

public class MultiSelectValue extends MultiSelectSetting {
  public MultiSelectValue(String text, String text2, String[] textArray, String... textArray2) {
    super(text, text2);
    this.computeMultiSelectSetting(textArray);
    this.computeMultiSelectSettingForAliasesList(textArray2);
  }

  public MultiSelectValue computeMultiSelectValue(Supplier<Boolean> supplier) {
    this.computeMultiSelectSetting(supplier);
    return this;
  }

  @Override
  public boolean isSelected(String FUTURE) {
    return this.matchesString(FUTURE);
  }
}
