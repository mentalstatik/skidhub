package water.client.internal;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;

@Environment(EnvType.CLIENT)
public final class CursorLockEvent extends AlternateCancellableEvent {
  private final MinecraftClient client;
  private final long timestamp;

  public CursorLockEvent(MinecraftClient client2, long timestamp2) {
    this.client = client2;
    this.timestamp = timestamp2;
  }

  public MinecraftClient getClient() {
    return this.client;
  }

  public long getTimestamp() {
    return this.timestamp;
  }
}
