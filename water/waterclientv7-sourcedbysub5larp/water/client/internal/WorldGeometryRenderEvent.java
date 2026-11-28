package water.client.internal;

import java.util.Objects;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.GameRenderer;
import net.minecraft.client.util.math.MatrixStack;
import org.joml.Matrix4f;
import water.client.module.FeatureModule;

@Environment(EnvType.CLIENT)
public final class WorldGeometryRenderEvent extends AlternateCancellableEvent {
  private final MinecraftClient client;
  private final GameRenderer gameRenderer;
  private final WorldRenderBuffers worldRendererWorldRenderBuffers;
  private final float amount;

  public WorldGeometryRenderEvent(
      MinecraftClient minecraftClient,
      GameRenderer gameRenderer2,
      WorldRenderBuffers worldRenderBuffers,
      float amount2) {
    AlternateWorldRenderEvent.ensureInitialized();
    this.client = Objects.requireNonNull(minecraftClient, "client");
    this.gameRenderer = Objects.requireNonNull(gameRenderer2, "gameRenderer");
    this.worldRendererWorldRenderBuffers =
        Objects.requireNonNull(worldRenderBuffers, "worldRenderer");
    this.amount = amount2;
    FeatureModule.ensureInitialized();
  }

  public MinecraftClient getClient() {
    return this.client;
  }

  public GameRenderer getGameRenderer() {
    return this.gameRenderer;
  }

  public WorldRenderBuffers getWorldRendererWorldRenderBuffers() {
    return this.worldRendererWorldRenderBuffers;
  }

  public MatrixStack matrixStack() {
    return this.worldRendererWorldRenderBuffers.matrixStack();
  }

  public Matrix4f positionMatrix() {
    return this.worldRendererWorldRenderBuffers.positionMatrix();
  }

  public Matrix4f projectionMatrix() {
    return this.worldRendererWorldRenderBuffers.projectionMatrix();
  }

  public float getAmount() {
    return this.amount;
  }
}
