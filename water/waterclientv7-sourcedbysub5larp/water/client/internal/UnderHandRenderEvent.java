package water.client.internal;

public final class UnderHandRenderEvent extends Event {
  private final UnderHand2D INSTANCE;

  public UnderHandRenderEvent(UnderHand2D INSTANCE2) {
    this.INSTANCE = INSTANCE2;
  }

  public UnderHand2D getINSTANCE() {
    return this.INSTANCE;
  }
}
