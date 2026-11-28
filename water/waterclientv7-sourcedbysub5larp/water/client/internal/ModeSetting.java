package water.client.internal;

import java.util.List;

public final class ModeSetting extends SettingValue<String> {
  private final List<String> strings;
  private final List<String> stringsList;
  private static final String c = "ModeSetting requires at least one mode";

  public ModeSetting(String name, String text, String... textArray) {
    this(name, text, new String[0], textArray);
  }

  public ModeSetting(String name, String value, String[] textArray, String... textArray2) {
    super(name, value);
    if (textArray2 != null && textArray2.length != 0) {
      this.strings = List.of(textArray2);
      this.stringsList = List.of(textArray);
      this.setValue(value);
    } else {
      throw new IllegalArgumentException(c);
    }
  }

  public List<String> getStrings() {
    return this.strings;
  }

  public void setValue() {
    this.setValue(this.getFirst(1));
  }

  public void setValueAndFirst() {
    this.setValue(this.getFirst(-1));
  }

  public boolean equalsIgnoreCase(String text) {
    return this.computeString(text).equalsIgnoreCase(this.getValue());
  }

  public void setValue(String value) {
    super.setValue(this.getFirst(value));
  }

  @Override
  public boolean matchesName(String headAccessory) {
    if (super.matchesName(headAccessory)) {
      return true;
    }
    String string = this.computeString(headAccessory);
    for (String text : this.stringsList) {
      if (text.equalsIgnoreCase(string)) {
        return true;
      }
    }
    return false;
  }

  private String getFirst(int intValue) {
    int size = this.strings.size();
    if (size == 0) {
      return "";
    }
    String value = this.getValue();
    for (int index = 0; index < size; index++) {
      if (this.strings.get(index).equalsIgnoreCase(value)) {
        int intValue2 = Math.floorMod(index + intValue, size);
        return this.strings.get(intValue2);
      }
    }
    return this.strings.getFirst();
  }

  private String getFirst(String text) {
    String string = this.computeString(text);
    for (String text2 : this.strings) {
      if (text2.equalsIgnoreCase(string)) {
        return text2;
      }
    }
    return this.strings.getFirst();
  }

  private String computeString(String text) {
    return text == null ? "" : text.trim();
  }
}
