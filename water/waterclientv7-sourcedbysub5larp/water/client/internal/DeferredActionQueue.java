package water.client.internal;

import net.minecraft.text.Text;

public final class DeferredActionQueue {
  private DeferredActionQueue() {}

  public static DeferredActionQueue.ActionKey getActionKey() {
    return new DeferredActionQueue.ActionKey();
  }

  public static void initialize() {}

  public static void acceptObject(Object value, DeferredActionQueue.ActionKey actionKey) {}

  public static final class ActionKey {
    public DeferredActionQueue.ActionKey getActionKey() {
      return this;
    }

    public DeferredActionQueue.ActionKey getActionKeyForActionKey() {
      return this;
    }

    public DeferredActionQueue.ActionKey primaryGetActionKey() {
      return this;
    }

    public DeferredActionQueue.ActionKey secondaryGetActionKey() {
      return this;
    }

    public DeferredActionQueue.ActionKey tertiaryGetActionKey() {
      return this;
    }

    public DeferredActionQueue.ActionKey quaternaryGetActionKey() {
      return this;
    }

    public DeferredActionQueue.ActionKey computeActionKey(
        int intValue, int intValue2, int intValue3) {
      return this;
    }

    public DeferredActionQueue.ActionKey computeActionKey(Text text) {
      return this;
    }

    public Text empty() {
      return Text.empty();
    }
  }
}
