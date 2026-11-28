package water.client.internal;

public abstract class CancellableEvent extends Event {
  private boolean enabled;

  public void resetEnabled() {
    this.enabled = true;
  }

  public boolean isEnabled() {
    return this.enabled;
  }

  public void resetEnabledForCancellableEvent() {
    this.enabled = true;
  }
}
