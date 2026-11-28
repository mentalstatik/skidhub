package water.client.internal;

import java.util.function.Supplier;

public class SeparatorSetting extends LegacySetting {
  public SeparatorSetting(String text) {
    super(text);
  }

  public SeparatorSetting computeSeparatorSetting(Supplier<Boolean> supplier) {
    this.setBooleanValues(supplier);
    return this;
  }
}
