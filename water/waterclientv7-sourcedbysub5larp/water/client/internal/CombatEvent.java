package water.client.internal;

public abstract class CombatEvent implements CombatEventType {
  private boolean cancelled;

  public CombatEvent() {
    this.cancelled = false;
  }

  @Override
  public boolean isCancelled() {
    return this.cancelled;
  }

  public void resetCancelled() {
    this.cancelled = true;
  }
}
