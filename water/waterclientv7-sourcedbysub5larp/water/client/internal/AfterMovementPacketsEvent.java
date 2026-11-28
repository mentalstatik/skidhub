package water.client.internal;

import java.util.Objects;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.world.ClientWorld;

@Environment(EnvType.CLIENT)
public final class AfterMovementPacketsEvent extends AlternateCancellableEvent {
  private final MinecraftClient client;
  private final ClientPlayerEntity clientPlayerEntity;
  private final ClientWorld clientWorld;

  public AfterMovementPacketsEvent(
      MinecraftClient minecraftClient,
      ClientPlayerEntity clientPlayerEntity2,
      ClientWorld clientWorld2) {
    this.client = Objects.requireNonNull(minecraftClient, "client");
    this.clientPlayerEntity = Objects.requireNonNull(clientPlayerEntity2, "player");
    this.clientWorld = Objects.requireNonNull(clientWorld2, "world");
  }

  public MinecraftClient getClient() {
    return this.client;
  }

  public ClientPlayerEntity getClientPlayerEntity() {
    return this.clientPlayerEntity;
  }

  public ClientWorld getClientWorld() {
    return this.clientWorld;
  }
}
