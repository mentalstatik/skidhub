package water.client.internal;

import java.util.function.Consumer;
import java.util.function.Supplier;
import water.client.module.FeatureModule;

public class ColorSettingView extends SettingView<Integer> {
  private int count;
  private static final String elementCodec = "#%08X";

  public ColorSettingView(String text, Supplier<Integer> supplier, Consumer<Integer> consumer) {
    super(text, supplier, consumer);
  }

  public ColorSettingView(String text, String text2, int count2) {
    super(text, null, null);
    this.count = count2;
    this.supplier = () -> this.count;
    this.consumer = count3 -> this.count = count3;
    FeatureModule.ensureInitialized();
  }

  public String format() {
    return String.format(elementCodec, this.getObject());
  }
}
