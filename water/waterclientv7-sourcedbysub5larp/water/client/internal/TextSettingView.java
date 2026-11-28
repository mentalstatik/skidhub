package water.client.internal;

import java.util.function.Consumer;
import java.util.function.Supplier;

public class TextSettingView extends SettingView<String> {
  int count;
  String string;

  public TextSettingView(
      String text,
      Supplier<String> supplier,
      Consumer<String> consumer,
      int count2,
      String string2) {
    super(text, supplier, consumer);
    this.count = count2;
    this.string = string2;
  }

  public int getCount() {
    return this.count;
  }

  public String getStringForString() {
    return this.string;
  }
}
