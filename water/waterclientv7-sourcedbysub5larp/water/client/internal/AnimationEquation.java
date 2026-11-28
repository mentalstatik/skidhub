package water.client.internal;

public interface AnimationEquation {
  default double calculation(double doubleValue) {
    return 0.0;
  }
}
