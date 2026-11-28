package water.client.internal;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.entity.state.PlayerEntityRenderState;
import net.minecraft.entity.PlayerLikeEntity;
import net.minecraft.util.Identifier;

public final class CapeMath {
  private final PlayerLikeEntity playerLikeEntity;
  private final PlayerEntityRenderState playerEntityRenderState;
  private final Identifier identifier;
  private final boolean enabled;
  private final boolean primaryEnabled;

  public CapeMath(
      PlayerLikeEntity playerLikeEntity2,
      PlayerEntityRenderState playerEntityRenderState2,
      Identifier identifier2,
      boolean enabled2,
      boolean primaryEnabled2) {
    this.playerLikeEntity = playerLikeEntity2;
    this.playerEntityRenderState = playerEntityRenderState2;
    this.identifier = identifier2;
    this.enabled = enabled2;
    this.primaryEnabled = primaryEnabled2;
  }

  public CapeMath(PlayerEntityRenderState playerEntityRenderState2) {
    MinecraftClient instance = MinecraftClient.getInstance();
    this.playerLikeEntity =
        (instance.world != null ? instance.world.getEntityById(playerEntityRenderState2.id) : null)
                instanceof PlayerLikeEntity playerLikeEntity2
            ? playerLikeEntity2
            : null;
    this.playerEntityRenderState = playerEntityRenderState2;
    this.identifier =
        playerEntityRenderState2.skinTextures != null
                && playerEntityRenderState2.skinTextures.cape() != null
            ? playerEntityRenderState2.skinTextures.cape().id()
            : null;
    this.enabled =
        playerEntityRenderState2.skinTextures != null
            && playerEntityRenderState2.skinTextures.cape() != null
            && playerEntityRenderState2.capeVisible
            && !playerEntityRenderState2.invisible;
    this.primaryEnabled =
        instance.player != null && instance.player.getId() == playerEntityRenderState2.id;
  }

  public PlayerLikeEntity getPlayerLikeEntity() {
    return this.playerLikeEntity;
  }

  public PlayerEntityRenderState getPlayerEntityRenderState() {
    return this.playerEntityRenderState;
  }

  public Identifier getIdentifier() {
    return this.identifier;
  }

  public boolean isEnabled() {
    return this.enabled;
  }

  public boolean isPrimaryEnabled() {
    return this.primaryEnabled;
  }

  public boolean matchesState() {
    if (this.playerEntityRenderState != null) {
      if (this.playerEntityRenderState.invisible) {
        return true;
      }
    }
    return false;
  }

  public boolean matchesStateForCapeMath() {
    if (this.playerEntityRenderState != null) {
      if (this.playerEntityRenderState.glidingTicks > 0.0F) {
        return true;
      }
    }
    return false;
  }

  public boolean primaryMatchesState() {
    return false;
  }

  public static void ensureInitialized() {}
}
