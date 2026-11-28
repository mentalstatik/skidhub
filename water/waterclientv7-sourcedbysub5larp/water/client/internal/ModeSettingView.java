package water.client.internal;

import java.util.List;
import java.util.function.Consumer;
import java.util.function.Supplier;

public class ModeSettingView extends SettingView<String> {
  List<String> strings;

  public ModeSettingView(
      String text, Supplier<String> supplier, Consumer<String> consumer, List<String> strings2) {
    super(text, supplier, consumer);
    this.strings = strings2;
  }

  public List<String> getStrings() {
    return this.strings;
  }

  public boolean matchesString(String msdfFont) {
    return this.getObject().equals(msdfFont);
  }
}
