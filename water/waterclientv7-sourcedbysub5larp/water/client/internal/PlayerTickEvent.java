package water.client.internal;

public final class PlayerTickEvent extends CancellableEvent {
  private final int count;

  public PlayerTickEvent(int count2) {
    this.count = count2;
  }
}
