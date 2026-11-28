package water.client.internal;

public interface CapePlayerExtension {
  boolean matchesState();

  CapeRenderer getCapeRenderer();

  default boolean matchesStateForCapePlayerExtension() {
    return false;
  }
}
