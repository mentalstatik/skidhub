package water.client.internal;

import java.util.ArrayDeque;
import java.util.Deque;

public final class InventoryClickQueue {
  private final Deque<InventoryClickQueue.ClickAction> clickActions = new ArrayDeque<>();
  private long updatedAtMillis;
  private boolean enabled;

  public void resetEnabled() {
    this.enabled = true;
    this.updatedAtMillis = System.currentTimeMillis();
  }

  public void clear() {
    this.clickActions.clear();
    this.enabled = false;
  }

  public boolean matchesState() {
    if (this.enabled) {
      if (!this.clickActions.isEmpty()) {
        return true;
      }
    }
    return false;
  }

  public InventoryClickQueue computeInventoryClickQueue(
      long waterclient_animationDuration, Runnable action2) {
    if (action2 != null) {
      this.clickActions.add(
          new InventoryClickQueue.ClickAction(
              action2, Math.max(0L, waterclient_animationDuration)));
    }
    return this;
  }

  public void resetEnabledForClickActions() {
    if (this.enabled) {
      long longValue = System.currentTimeMillis();
      while (true) {
        if (this.clickActions.isEmpty()) {
          break;
        }
        if (longValue < this.updatedAtMillis) {
          break;
        }
        InventoryClickQueue.ClickAction clickAction = this.clickActions.poll();
        clickAction.action.run();
        InventoryClickQueue.ClickAction clickAction2 = this.clickActions.peek();
        if (clickAction2 == null) {
          this.enabled = false;
        } else {
          this.updatedAtMillis = (longValue + clickAction2.delayMs);
        }
      }
    }
  }

  public InventoryClickQueue computeInventoryClickQueue(Runnable action2) {
    return this.computeInventoryClickQueue(0L, action2);
  }

  public record ClickAction(Runnable action, long delayMs) {
    public Runnable action() {
      return this.action;
    }

    public long delayMs() {
      return this.delayMs;
    }
  }
}
