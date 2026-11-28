package water.client.internal;

import java.util.function.Supplier;

public class NumberValue extends NumberSetting {
  public NumberValue(
      String name,
      String text,
      double doubleValue,
      double doubleValue2,
      double doubleValue3,
      double doubleValue4) {
    super(name, text);
    this.computeAmount((float) doubleValue2, (float) doubleValue3);
    this.computeAmount((float) doubleValue4);
    this.setValue((float) doubleValue);
  }

  public NumberValue computeNumberValue(Supplier<Boolean> supplier) {
    this.computeNumberSetting(supplier);
    return this;
  }
}
