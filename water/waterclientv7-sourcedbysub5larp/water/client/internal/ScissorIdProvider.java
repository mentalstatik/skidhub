package water.client.internal;

@FunctionalInterface
public interface ScissorIdProvider {
  int computeCount(int intValue, float floatValue);
}
