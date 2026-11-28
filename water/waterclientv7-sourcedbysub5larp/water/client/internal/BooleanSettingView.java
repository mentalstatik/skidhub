package water.client.internal;

import java.util.function.Consumer;
import java.util.function.Supplier;

public class BooleanSettingView extends SettingView<Boolean> {
  public BooleanSettingView(String text, Supplier<Boolean> supplier, Consumer<Boolean> consumer) {
    super(text, supplier, consumer);
  }

  public void applyBooleanSettingView() {
    this.resetTertiaryEnabled(!this.getObject());
  }
}
