package water.client.internal;

public final class PlayerUpdateEvent extends Event {
  private final PlayerUpdateEvent.Phase phase;

  public PlayerUpdateEvent(PlayerUpdateEvent.Phase phase2) {
    this.phase = phase2;
  }

  public boolean matchesState() {
    return this.phase == PlayerUpdateEvent.Phase.POST;
  }

  public boolean matchesStateForPlayerUpdateEvent() {
    return this.phase == PlayerUpdateEvent.Phase.PRE;
  }

  public PlayerUpdateEvent.Phase getPhase() {
    return this.phase;
  }

  public enum Phase {
    PRE,
    POST;
  }
}
