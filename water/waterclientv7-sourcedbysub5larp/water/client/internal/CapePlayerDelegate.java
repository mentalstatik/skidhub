package water.client.internal;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.client.network.ClientMannequinEntity;
import net.minecraft.entity.PlayerLikeEntity;
import water.client.module.FeatureModule;

public class CapePlayerDelegate implements CapePlayerState {
  private PlayerLikeEntity playerLikeEntity;

  public CapePlayerDelegate(PlayerLikeEntity playerLikeEntity2) {
    this.playerLikeEntity = playerLikeEntity2;
  }

  public PlayerLikeEntity getPlayerLikeEntity() {
    return this.playerLikeEntity;
  }

  @Override
  public float getYRot() {
    return this.getPlayerLikeEntity().getYaw();
  }

  @Override
  public double getX() {
    return this.getPlayerLikeEntity().getX();
  }

  @Override
  public double getY() {
    return this.getPlayerLikeEntity().getY();
  }

  @Override
  public double getZCloak() {
    float tickProgress =
        MinecraftClient.getInstance().getRenderTickCounter().getTickProgress(false);
    if (this.playerLikeEntity instanceof AbstractClientPlayerEntity abstractClientPlayerEntity) {
      return abstractClientPlayerEntity.getState().lerpZ(tickProgress);
    } else {
      if (this.playerLikeEntity instanceof ClientMannequinEntity clientMannequinEntity) {
        return clientMannequinEntity.getState().lerpZ(tickProgress);
      } else {
        FeatureModule.ensureInitialized();
        return 0.0;
      }
    }
  }

  @Override
  public double getXo() {
    return this.playerLikeEntity.lastX;
  }

  @Override
  public double getZo() {
    return this.playerLikeEntity.lastZ;
  }

  @Override
  public double getYo() {
    return this.playerLikeEntity.lastY;
  }

  @Override
  public double getZ() {
    return this.getPlayerLikeEntity().getZ();
  }

  @Override
  public double getXCloak() {
    float tickProgress =
        MinecraftClient.getInstance().getRenderTickCounter().getTickProgress(false);
    if (this.playerLikeEntity instanceof AbstractClientPlayerEntity abstractClientPlayerEntity) {
      return abstractClientPlayerEntity.getState().lerpX(tickProgress);
    } else {
      return this.playerLikeEntity instanceof ClientMannequinEntity clientMannequinEntity
          ? clientMannequinEntity.getState().lerpX(tickProgress)
          : 0.0;
    }
  }

  @Override
  public float getXRot() {
    return this.getPlayerLikeEntity().getPitch();
  }

  @Override
  public boolean isVisuallySwimming() {
    return this.getPlayerLikeEntity().isInSwimmingPose();
  }

  @Override
  public float getYBodyRotO() {
    return this.playerLikeEntity.lastBodyYaw;
  }

  @Override
  public float getYBodyRot() {
    return this.playerLikeEntity.bodyYaw;
  }

  @Override
  public boolean isCrouching() {
    return this.getPlayerLikeEntity().isInSneakingPose();
  }

  @Override
  public boolean isUnderWater() {
    return this.getPlayerLikeEntity().isSubmergedInWater();
  }
}
