package water.client.internal;

import water.client.module.FeatureModule;

public final class MouseButtonEvent extends CancellableEvent {
  public final int count;
  public final int primaryCount;
  public final MouseButtonEvent.Action action;

  public MouseButtonEvent(int count2, int primaryCount2, MouseButtonEvent.Action action2) {
    MouseButtonEvent.Action.ensureInitialized();
    this.count = count2;
    this.primaryCount = primaryCount2;
    this.action = action2;
    FeatureModule.ensureInitialized();
  }

  public enum Action {
    PRESS,
    RELEASE;

    public static MouseButtonEvent.Action computeAction(int intValue) {
      return intValue == 1 ? PRESS : RELEASE;
    }

    public static void ensureInitialized() {}
  }
}
