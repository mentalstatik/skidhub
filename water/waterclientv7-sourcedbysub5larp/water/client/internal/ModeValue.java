package water.client.internal;

import java.util.function.Supplier;

public class ModeValue extends LegacyModeSetting {
  public ModeValue(String name, String text, String text2, String... textArray) {
    super(name, text);
    this.computeLegacyModeSetting(textArray);
    this.selected(text2);
  }

  public ModeValue computeModeValue(Supplier<Boolean> supplier) {
    this.computeLegacyModeSetting(supplier);
    return this;
  }
}
