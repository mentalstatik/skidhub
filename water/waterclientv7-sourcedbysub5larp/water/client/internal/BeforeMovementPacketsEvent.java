package water.client.internal;

import java.util.Objects;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.world.ClientWorld;
import water.client.module.FeatureModule;

@Environment(EnvType.CLIENT)
public final class BeforeMovementPacketsEvent extends AlternateCancellableEvent {
  private final MinecraftClient client;
  private final ClientPlayerEntity clientPlayerEntity;
  private final ClientWorld clientWorld;

  public BeforeMovementPacketsEvent(
      MinecraftClient minecraftClient,
      ClientPlayerEntity clientPlayerEntity2,
      ClientWorld clientWorld2) {
    CameraRotationEvent.ensureInitialized();
    this.client = Objects.requireNonNull(minecraftClient, "client");
    this.clientPlayerEntity = Objects.requireNonNull(clientPlayerEntity2, "player");
    this.clientWorld = Objects.requireNonNull(clientWorld2, "world");
    FeatureModule.ensureInitialized();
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
