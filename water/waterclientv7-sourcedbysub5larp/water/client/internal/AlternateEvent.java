package water.client.internal;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;

@Environment(EnvType.CLIENT)
public interface AlternateEvent {
  boolean isCancelled();

  void cancel();
}
