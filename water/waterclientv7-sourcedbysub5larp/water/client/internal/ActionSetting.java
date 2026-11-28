package water.client.internal;

import java.util.function.Supplier;

public class ActionSetting extends LegacySetting {
  private String label;
  private float amount;
  private Runnable runnable;

  public ActionSetting(String text, String text2) {
    super(text, text2);
    this.label = "";
    this.runnable = (() -> {});
  }

  public ActionSetting computeActionSetting(String label2) {
    BooleanSetting.ensureInitialized();
    this.label = (label2 == null ? "" : label2);
    return this;
  }

  public String getLabel() {
    return this.label;
  }

  public ActionSetting computeActionSetting(Supplier<Boolean> supplier) {
    this.setBooleanValues(supplier);
    return this;
  }

  public ActionSetting onClick(Runnable runnable2) {
    BooleanSetting.ensureInitialized();
    this.runnable = (runnable2 == null ? () -> {} : runnable2);
    return this;
  }

  public void applyActionSetting() {
    this.runnable.run();
  }

  public float getAmount() {
    return this.amount;
  }

  public ActionSetting setAmount(float amount2) {
    this.amount = amount2;
    return this;
  }
}
