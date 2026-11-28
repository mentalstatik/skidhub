package water.client.internal;

public final class KeyboardEvent extends CancellableEvent {
  public final int count;
  public final int primaryCount;
  public final int secondaryCount;
  public final KeyboardEvent.Action action;

  public KeyboardEvent(
      int count2, int primaryCount2, int secondaryCount2, KeyboardEvent.Action action2) {
    this.count = count2;
    MouseButtonEvent.Action.ensureInitialized();
    this.primaryCount = primaryCount2;
    this.secondaryCount = secondaryCount2;
    this.action = action2;
  }

  public enum Action {
    PRESS,
    RELEASE,
    REPEAT;

    public static KeyboardEvent.Action computeAction(int intValue) {
      KeyboardEvent.Action action2;
      switch (intValue) {
        case 0:
          action2 = RELEASE;
          break;
        case 1:
          action2 = PRESS;
          break;
        default:
          action2 = REPEAT;
      }
      return action2;
    }
  }
}
