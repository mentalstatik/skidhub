package water.client.internal;

import java.util.function.BooleanSupplier;
import java.util.function.Consumer;
import java.util.function.Supplier;

public class SettingView<T> {
  protected String string;
  protected Supplier<T> supplier;
  protected Consumer<T> consumer;
  public BooleanSupplier booleanSupplier = () -> true;

  public SettingView(String string2, Supplier<T> supplier2, Consumer<T> consumer2) {
    this.string = string2;
    this.supplier = supplier2;
    this.consumer = consumer2;
  }

  public String getString() {
    return this.string;
  }

  public T getObject() {
    return this.supplier.get();
  }

  public void resetTertiaryEnabled(T value) {
    this.consumer.accept(value);
    ConfigManager.createDirectories();
  }

  public boolean matchesState() {
    return this.booleanSupplier.getAsBoolean();
  }
}
