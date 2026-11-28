package water.client.internal;

public class SmoothStepAnimation extends Animation {
  @Override
  public double calculation(double doubleValue) {
    return 1.0 - (1.0 - doubleValue) * (1.0 - doubleValue);
  }
}
