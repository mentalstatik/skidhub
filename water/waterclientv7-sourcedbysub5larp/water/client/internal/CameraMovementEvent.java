package water.client.internal;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;

@Environment(EnvType.CLIENT)
public final class CameraMovementEvent extends AlternateCancellableEvent {
  private final MinecraftClient client;

  public CameraMovementEvent(MinecraftClient client2) {
    this.client = client2;
  }

  public MinecraftClient getClient() {
    return this.client;
  }
}
