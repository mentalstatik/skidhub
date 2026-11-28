package water.client.internal;

import java.util.Locale;
import java.util.function.Consumer;
import java.util.function.Supplier;

public class NumberSettingView extends SettingView<Double> {
  double distance;
  double primaryDistance;
  boolean enabled;
  private static final String elementCodec = "%.2f";

  public NumberSettingView(
      String text,
      Supplier<Double> supplier,
      Consumer<Double> consumer,
      double distance2,
      double primaryDistance2,
      boolean enabled2) {
    super(text, supplier, consumer);
    this.distance = distance2;
    this.primaryDistance = primaryDistance2;
    this.enabled = enabled2;
  }

  public float getAmount() {
    return this.primaryDistance == this.distance
        ? 0.0F
        : (float) ((this.getObject() - this.distance) / (this.primaryDistance - this.distance));
  }

  public void clamp(double doubleValue) {
    this.resetTertiaryEnabled(
        this.distance + Math.clamp(doubleValue, 0.0, 1.0) * (this.primaryDistance - this.distance));
  }

  public void clampWithDistance(double doubleValue) {
    if (Double.isFinite(doubleValue)) {
      this.resetTertiaryEnabled(
          this.enabled
              ? Math.rint(Math.clamp(doubleValue, this.distance, this.primaryDistance))
              : Math.clamp(doubleValue, this.distance, this.primaryDistance));
    }
  }

  public String getStringAndFormat() {
    return this.enabled
        ? Integer.toString(this.getObject().intValue())
        : String.format(Locale.ROOT, elementCodec, this.getObject());
  }
}
