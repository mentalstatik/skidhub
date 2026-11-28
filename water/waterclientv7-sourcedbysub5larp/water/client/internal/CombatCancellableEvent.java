package water.client.internal;

public abstract class CombatCancellableEvent {
  private boolean enabled;

  public void resetEnabled() {
    this.enabled = true;
  }

  public void resetEnabledForCombatCancellableEvent() {
    this.enabled = true;
  }

  public boolean isEnabled() {
    return this.enabled;
  }
}
