package water.client.internal;

import java.util.function.Consumer;
import java.util.function.Supplier;

public class BindSettingView extends SettingView<Integer> {
  public BindSettingView(String text, Supplier<Integer> supplier, Consumer<Integer> consumer) {
    super(text, supplier, consumer);
  }

  public boolean matchesCount(int intValue) {
    return this.getObject() == intValue;
  }

  public String getStringAndComputeString() {
    return new KeyBind(this.getObject()).computeString();
  }
}
