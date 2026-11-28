package water.client.mixin;

import java.util.UUID;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.PlayerLikeEntity;
import net.minecraft.world.World;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import water.client.internal.CapeHolder;
import water.client.internal.CapePlayerDelegate;
import water.client.internal.CapeSimulation;
import water.client.internal.CapeVector;
import water.client.internal.ClientLog;
import water.client.internal.WaveyCapes;

@org.spongepowered.asm.mixin.Mixin(AbstractClientPlayerEntity.class)
public abstract class AbstractClientPlayerEntitySetDirtyMixin extends Entity implements CapeHolder {
  @Unique private CapeSimulation simulation;
  @Unique private CapeVector lastPlayerAnimatorPosition = new CapeVector();
  @Unique private boolean dirty = false;
  @Unique private CapePlayerDelegate waterclient_playerDelegate;

  public AbstractClientPlayerEntitySetDirtyMixin(EntityType<?> type, World world) {
    super(type, world);
  }

  @Override
  public void setDirty() {
    this.dirty = true;
  }

  @Inject(method = "tick", at = @At("TAIL"), require = 0)
  private void moveCloakUpdate(CallbackInfo callbackInfo) {
    if (!WaveyCapes.enabled) {
      if (this.getEntityWorld().isClient()) {
        if (((net.minecraft.entity.PlayerLikeEntity)
                (net.minecraft.entity.PlayerLikeEntity)
                    (net.minecraft.entity.PlayerLikeEntity) (Object) this)
            instanceof PlayerLikeEntity playerLikeEntity) {
          try {
            this.getSimulationAndCanClass();
            CapePlayerDelegate waterclient_playerDelegate2 = this.waterclient_playerDelegate;
            if (waterclient_playerDelegate2 == null) {
              this.waterclient_playerDelegate =
                  waterclient_playerDelegate2 = new CapePlayerDelegate(playerLikeEntity);
            }
            CapeSimulation simulation2 = this.getSimulation();
            if (this.dirty) {
              this.dirty = false;
              if (simulation2 != null) {
                simulation2.applyMovement(new CapeVector(1.0F, 1.0F, 0.0F));
                for (int index = 0; index < 5; index++) {
                  this.isCrouching(waterclient_playerDelegate2);
                }
              }
            }
            this.isCrouching(waterclient_playerDelegate2);
          } catch (Throwable failure) {
            WaveyCapes.enabled = true;
            this.dirty = false;
            this.setSimulation(null);
            ClientLog.logger.error(
                "[WaveyCapes] Cape simulation failed and was disabled for this session", failure);
          }
        }
      }
    }
  }

  @Override
  public UUID getWCUUID() {
    return this.getUuid();
  }

  @Override
  public CapeSimulation getSimulation() {
    return this.simulation;
  }

  @Override
  public void setSimulation(CapeSimulation simulation2) {
    this.simulation = simulation2;
  }

  @Override
  public CapeVector getLastPlayerAnimatorPosition() {
    return this.lastPlayerAnimatorPosition;
  }

  @Override
  public void setLastPlayerAnimatorPosition(CapeVector lastPlayerAnimatorPosition2) {
    this.lastPlayerAnimatorPosition = lastPlayerAnimatorPosition2;
  }

  @Unique
  private static Throwable computeThrowable(Throwable throwable) {
    return throwable;
  }

  @Unique
  private static Throwable computeThrowableWithThrowable(Throwable throwable) {
    return throwable;
  }
}
