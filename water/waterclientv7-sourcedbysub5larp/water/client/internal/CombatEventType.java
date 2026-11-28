package water.client.internal;

public interface CombatEventType {
  default boolean isCancelled() {
    return false;
  }
}
