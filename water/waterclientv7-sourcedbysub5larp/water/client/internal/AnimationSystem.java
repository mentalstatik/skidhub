package water.client.internal;

import java.util.ArrayList;
import java.util.List;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;

@Environment(EnvType.CLIENT)
public final class AnimationSystem {
  private static final AnimationSystem INSTANCE = new AnimationSystem();
  private final Object object = new Object();
  private final List<AnimationSystem.Tickable> tickables = new ArrayList<>();
  private long updatedAtNanos = System.nanoTime();
  private float amount = 0.0F;

  private AnimationSystem() {}

  public static AnimationSystem getINSTANCE() {
    return INSTANCE;
  }

  public void update() {
    long updatedAtNanos2 = System.nanoTime();
    long longValue = updatedAtNanos2 - this.updatedAtNanos;
    this.updatedAtNanos = updatedAtNanos2;
    if (longValue < 0L) {
      longValue = 0L;
    }
    float amount2 = (float) longValue / 1.0E9F;
    if (amount2 < 1.0E-4F) {
      amount2 = 1.0E-4F;
    } else if (amount2 > 0.06666667F) {
      amount2 = 0.06666667F;
    }
    this.amount = amount2;
    synchronized (this.object) {
      if (!this.tickables.isEmpty()) {
        var iterator = this.tickables.iterator();
        while (iterator.hasNext()) {
          AnimationSystem.Tickable tickable = iterator.next();
          boolean flag = tickable.update(amount2);
          if (!flag) {
            iterator.remove();
          }
        }
      }
    }
  }

  public float getAmount() {
    return this.amount;
  }

  public void applyAnimationSystem(AnimationSystem.Tickable FUTURE) {
    synchronized (this.object) {
      if (!this.tickables.contains(FUTURE)) {
        this.tickables.add(FUTURE);
      }
    }
  }

  public void remove(AnimationSystem.Tickable tickable) {
    synchronized (this.object) {
      this.tickables.remove(tickable);
    }
  }

  public static void ensureInitialized() {}

  @Environment(EnvType.CLIENT)
  public interface Tickable {
    boolean update(float floatValue);
  }
}
