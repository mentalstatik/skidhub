package water.client.internal;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;

@Environment(EnvType.CLIENT)
public abstract class EventCancellation extends AlternateCancellableEvent {
  private boolean enabled;

  public void resetEnabled() {
    this.enabled = true;
  }

  public boolean isEnabled() {
    return this.enabled;
  }
}
