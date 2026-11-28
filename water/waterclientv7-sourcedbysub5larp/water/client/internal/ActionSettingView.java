package water.client.internal;

import java.util.function.Supplier;

public class ActionSettingView extends SettingView<String> {
  public final Runnable runnable;

  public ActionSettingView(String text, Supplier<String> supplier, Runnable runnable2) {
    super(text, supplier, text2 -> {});
    this.runnable = runnable2;
  }
}
