package water.client.internal;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;

@Environment(EnvType.CLIENT)
public class AlternateEventState implements AlternateEvent {
  private boolean cancelled;

  @Override
  public boolean isCancelled() {
    return this.cancelled;
  }

  @Override
  public void cancel() {
    this.cancelled = true;
  }

  public static void ensureInitialized() {}
}
