package water.client.internal;

public abstract class CombatSettingValue {
  private CharSequence charSequence;
  public CharSequence description;

  public CombatSettingValue(CharSequence charSequence2) {
    this.charSequence = charSequence2;
  }

  public void setCharSequence(CharSequence charSequence2) {
    this.charSequence = charSequence2;
  }

  public CharSequence getCharSequence() {
    return this.charSequence;
  }

  public CharSequence getDescription() {
    return this.description;
  }

  public CombatSettingValue setDescription(CharSequence description2) {
    this.description = description2;
    return this;
  }

  public static void ensureInitialized() {}
}
