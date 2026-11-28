package water.client.internal;

import java.util.function.Supplier;

public class BindSetting extends LegacySetting {
  private int key;
  private int keyCount;
  private boolean enabled;
  private BindSetting.BindMode HOLD;

  public BindSetting(String text, String text2) {
    super(text, text2);
    this.key = -1;
    this.keyCount = -1;
    this.HOLD = BindSetting.BindMode.TOGGLE;
  }

  public BindSetting(String text, String text2, KeyBind keyBind) {
    this(text, text2);
    if (keyBind != null) {
      this.setKey(keyBind.getKey());
    }
  }

  public KeyBind getValue() {
    return new KeyBind(this.key);
  }

  public int getKey() {
    return this.key;
  }

  public BindSetting.BindMode getHOLD() {
    return this.HOLD;
  }

  public BindSetting.BindMode getHOLDForHOLD() {
    return this.HOLD;
  }

  public boolean isBound() {
    BooleanSetting.ensureInitialized();
    return this.key != -1;
  }

  public BindSetting setKey(int key2) {
    BooleanSetting.ensureInitialized();
    boolean flag = this.key != key2;
    this.key = key2;
    if (!this.enabled) {
      this.keyCount = key2;
      this.enabled = true;
    }
    if (flag) {
      this.applyLegacySetting();
    }
    return this;
  }

  public BindSetting computeBindSettingWithSupplier(Supplier<Boolean> supplier) {
    this.setBooleanValues(supplier);
    return this;
  }

  public BindSetting computeBindSetting(BindSetting.BindMode HOLD2) {
    BooleanSetting.ensureInitialized();
    BindSetting.BindMode HOLD3 = HOLD2 == null ? BindSetting.BindMode.TOGGLE : HOLD2;
    if (this.HOLD != HOLD3) {
      this.HOLD = HOLD3;
      this.applyLegacySetting();
    }
    return this;
  }

  public BindSetting computeBindSetting(Supplier<Boolean> supplier) {
    return this.computeBindSettingWithSupplier(supplier);
  }

  public int getKeyCount() {
    return this.keyCount;
  }

  public enum BindMode {
    HOLD,
    TOGGLE;
  }
}
