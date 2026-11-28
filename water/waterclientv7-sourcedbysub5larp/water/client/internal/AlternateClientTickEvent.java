package water.client.internal;

import java.util.Objects;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;

@Environment(EnvType.CLIENT)
public final class AlternateClientTickEvent extends AlternateCancellableEvent {
  private final MinecraftClient client;
  private static final String c = "client";

  public AlternateClientTickEvent(MinecraftClient minecraftClient) {
    this.client = Objects.requireNonNull(minecraftClient, c);
  }

  public MinecraftClient getClient() {
    return this.client;
  }
}
