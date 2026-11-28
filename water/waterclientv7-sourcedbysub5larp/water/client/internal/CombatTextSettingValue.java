package water.client.internal;

public final class CombatTextSettingValue extends CombatSettingValue {
  private String string;

  public CombatTextSettingValue(String text, String string2) {
    super(text);
    this.string = string2;
  }

  public String getString() {
    return this.string;
  }

  public void updateString(String text) {
    this.string = text.substring(0, Math.min(65536, text.length()));
  }
}
