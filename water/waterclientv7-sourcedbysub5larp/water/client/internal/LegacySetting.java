package water.client.internal;

import java.util.function.Supplier;

public abstract class LegacySetting {
  private final String string;
  private final String primaryString;
  private final String secondaryString;
  private Supplier<Boolean> booleanValues;
  private Runnable runnable;

  protected LegacySetting(String text) {
    this(text, "");
  }

  protected LegacySetting(String text, String text2) {
    this.string = GuiLanguage.computeString(text);
    this.primaryString = GuiLanguage.matchesString(text);
    this.secondaryString = GuiLanguage.computeString(text2 == null ? "" : text2);
  }

  public String getString() {
    return this.string;
  }

  public String getPrimaryString() {
    return this.primaryString;
  }

  public String getSecondaryString() {
    return this.secondaryString;
  }

  public boolean isVisible() {
    if (this.booleanValues != null) {
      if (!Boolean.TRUE.equals(this.booleanValues.get())) {
        return false;
      }
    }
    return true;
  }

  protected void setBooleanValues(Supplier<Boolean> booleanValues2) {
    this.booleanValues = booleanValues2;
  }

  public void setRunnable(Runnable runnable2) {
    this.runnable = runnable2;
  }

  protected final void applyLegacySetting() {
    if (this.runnable != null) {
      this.runnable.run();
    }
  }
}
