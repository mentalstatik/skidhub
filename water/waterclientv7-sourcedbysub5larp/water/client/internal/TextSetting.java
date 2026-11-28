package water.client.internal;

import java.util.function.Supplier;

public class TextSetting extends LegacySetting {
  private String value;
  private String string;
  private String primaryString;
  private boolean enabled;
  private int count;
  private int primaryCount;

  public TextSetting(String text, String text2) {
    super(text, text2);
    this.value = "";
    this.string = "";
    this.primaryString = "";
    this.count = 0;
    this.primaryCount = 2147483647;
  }

  public String getValue() {
    return this.value;
  }

  public String getText() {
    return this.value;
  }

  public TextSetting computeTextSetting(Supplier<Boolean> supplier) {
    this.setBooleanValues(supplier);
    return this;
  }

  public TextSetting setText(String text) {
    BooleanSetting.ensureInitialized();
    boolean flag = !this.value.equals((text == null ? "" : text));
    this.value = (text == null ? "" : text);
    if (!this.enabled) {
      this.primaryString = this.value;
      this.enabled = true;
    }
    if (flag) {
      this.applyLegacySetting();
    }
    return this;
  }

  public int getPrimaryCount() {
    return this.primaryCount;
  }

  public int getCount() {
    return this.count;
  }

  public String getPrimaryStringForPrimaryString() {
    return this.primaryString;
  }

  public TextSetting setString(String string2) {
    BooleanSetting.ensureInitialized();
    this.string = string2;
    return this;
  }

  public String getStringForString() {
    return this.string;
  }

  public TextSetting computeTextSetting(int intValue) {
    this.count = Math.max(0, 0);
    this.primaryCount = Math.max(this.count, intValue);
    return this;
  }
}
