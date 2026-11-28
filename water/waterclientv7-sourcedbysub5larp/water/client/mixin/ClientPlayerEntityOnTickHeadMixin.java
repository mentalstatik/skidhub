package water.client.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.input.Input;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec2f;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import water.client.internal.AfterMovementPacketsEvent;
import water.client.internal.AlternateEventManager;
import water.client.internal.BeforeMovementPacketsEvent;
import water.client.internal.ClientBootstrap;
import water.client.internal.InstantRotation;
import water.client.internal.ItemSlowdownEvent;
import water.client.internal.ItemUseStateEvent;
import water.client.internal.PlayerTickHeadEvent;
import water.client.internal.WalkingPlayerUpdateEvent;
import water.client.internal.alternate.NoPushModule;

@Environment(EnvType.CLIENT)
@org.spongepowered.asm.mixin.Mixin(ClientPlayerEntity.class)
public abstract class ClientPlayerEntityOnTickHeadMixin {
  @Shadow protected Input input;

  @Inject(method = "tick", at = @At("HEAD"))
  private void onTickHead(CallbackInfo callbackInfo) {
    AlternateEventManager.computeGetClass(new PlayerTickHeadEvent());
  }

  @Inject(method = "sendMovementPackets", at = @At("HEAD"))
  private void onBeforeMovementPackets(CallbackInfo callbackInfo) {
    ClientPlayerEntity clientPlayerEntity =
        ((net.minecraft.client.network.ClientPlayerEntity)
            (net.minecraft.client.network.ClientPlayerEntity)
                (net.minecraft.client.network.ClientPlayerEntity)
                    (net.minecraft.client.network.ClientPlayerEntity) (Object) this);
    AlternateEventManager.computeGetClass(
        new BeforeMovementPacketsEvent(
            MinecraftClient.getInstance(),
            clientPlayerEntity,
            (ClientWorld) clientPlayerEntity.getEntityWorld()));
  }

  @Inject(method = "sendMovementPackets", at = @At("TAIL"))
  private void onAfterMovementPackets(CallbackInfo callbackInfo) {
    ClientPlayerEntity clientPlayerEntity =
        ((net.minecraft.client.network.ClientPlayerEntity)
            (net.minecraft.client.network.ClientPlayerEntity)
                (net.minecraft.client.network.ClientPlayerEntity)
                    (net.minecraft.client.network.ClientPlayerEntity) (Object) this);
    AlternateEventManager.computeGetClass(
        new AfterMovementPacketsEvent(
            MinecraftClient.getInstance(),
            clientPlayerEntity,
            (ClientWorld) clientPlayerEntity.getEntityWorld()));
  }

  @Redirect(
      method = "tickMovementInput",
      at =
          @At(
              value = "INVOKE",
              target = "Lnet/minecraft/client/network/ClientPlayerEntity;getPitch()F"))
  private float redirectRenderPitchUpdate(ClientPlayerEntity clientPlayerEntity) {
    return InstantRotation.enabled
        ? MinecraftClient.getInstance().gameRenderer.getCamera().getPitch()
        : clientPlayerEntity.getPitch();
  }

  @ModifyExpressionValue(
      method = "applyMovementSpeedFactors",
      at =
          @At(
              value = "INVOKE",
              target = "Lnet/minecraft/client/network/ClientPlayerEntity;isUsingItem()Z"))
  private boolean usingItemHook(boolean flag) {
    if (flag) {
      ItemUseStateEvent itemUseStateEvent = new ItemUseStateEvent((byte) 1);
      AlternateEventManager.computeGetClass(itemUseStateEvent);
      if (itemUseStateEvent.isCancelled()) {
        return false;
      }
    }
    return flag;
  }

  @Redirect(
      method = "tickMovementInput",
      at =
          @At(
              value = "INVOKE",
              target = "Lnet/minecraft/client/network/ClientPlayerEntity;getYaw()F"))
  private float redirectRenderYawUpdate(ClientPlayerEntity clientPlayerEntity) {
    return InstantRotation.enabled
        ? MinecraftClient.getInstance().gameRenderer.getCamera().getYaw()
        : clientPlayerEntity.getYaw();
  }

  @Redirect(
      method = "tickMovement",
      at =
          @At(
              value = "INVOKE",
              target = "Lnet/minecraft/client/network/ClientPlayerEntity;pushOutOfBlocks(DD)V"))
  private void redirectPushOutOfBlocks(
      ClientPlayerEntity clientPlayerEntity, double doubleValue, double doubleValue2) {
    if (ClientBootstrap.INSTANCE != null && ClientBootstrap.INSTANCE.manager != null) {
      NoPushModule noPushModule =
          (NoPushModule) ClientBootstrap.INSTANCE.manager.computeGetClass(NoPushModule.class);
      if (noPushModule != null && noPushModule.enabled && noPushModule.blocksSetting.isEnabled()) {
        return;
      }
    }
  }

  @Inject(method = "tickMovement", at = @At("HEAD"))
  private void onUpdateWalkingPlayer(CallbackInfo callbackInfo) {
    ClientPlayerEntity clientPlayerEntity =
        ((net.minecraft.client.network.ClientPlayerEntity)
            (net.minecraft.client.network.ClientPlayerEntity)
                (net.minecraft.client.network.ClientPlayerEntity)
                    (net.minecraft.client.network.ClientPlayerEntity) (Object) this);
    Box boundingBox = clientPlayerEntity.getBoundingBox();
    WalkingPlayerUpdateEvent walkingPlayerUpdateEvent =
        new WalkingPlayerUpdateEvent(
            clientPlayerEntity.getYaw(),
            clientPlayerEntity.getPitch(),
            clientPlayerEntity.getX(),
            clientPlayerEntity.getY(),
            clientPlayerEntity.getZ(),
            clientPlayerEntity.isOnGround(),
            boundingBox,
            null);
    AlternateEventManager.computeGetClass(walkingPlayerUpdateEvent);
    if (!walkingPlayerUpdateEvent.isCancelled()) {
      if (walkingPlayerUpdateEvent.getAmount() != clientPlayerEntity.getYaw()
          || walkingPlayerUpdateEvent.getPrimaryAmount() != clientPlayerEntity.getPitch()) {
        clientPlayerEntity.setYaw(walkingPlayerUpdateEvent.getAmount());
        clientPlayerEntity.setPitch(walkingPlayerUpdateEvent.getPrimaryAmount());
      }
      if (walkingPlayerUpdateEvent.getDistance() != clientPlayerEntity.getX()
          || walkingPlayerUpdateEvent.getPrimaryDistance() != clientPlayerEntity.getY()
          || walkingPlayerUpdateEvent.getSecondaryDistance() != clientPlayerEntity.getZ()) {
        clientPlayerEntity.refreshPositionAndAngles(
            walkingPlayerUpdateEvent.getDistance(),
            walkingPlayerUpdateEvent.getPrimaryDistance(),
            walkingPlayerUpdateEvent.getSecondaryDistance(),
            walkingPlayerUpdateEvent.getAmount(),
            walkingPlayerUpdateEvent.getPrimaryAmount());
      }
      if (walkingPlayerUpdateEvent.isEnabled() != clientPlayerEntity.isOnGround()) {
        clientPlayerEntity.setOnGround(walkingPlayerUpdateEvent.isEnabled());
      }
    }
  }

  @Redirect(
      method = "applyMovementSpeedFactors",
      at =
          @At(
              value = "INVOKE",
              target = "Lnet/minecraft/util/math/Vec2f;multiply(F)Lnet/minecraft/util/math/Vec2f;",
              ordinal = 1))
  private Vec2f preventSlowdownMultiply(Vec2f vec2f, float value2) {
    ClientPlayerEntity clientPlayerEntity =
        ((net.minecraft.client.network.ClientPlayerEntity)
            (net.minecraft.client.network.ClientPlayerEntity)
                (net.minecraft.client.network.ClientPlayerEntity)
                    (net.minecraft.client.network.ClientPlayerEntity) (Object) this);
    if (value2 == 0.2F && clientPlayerEntity.isUsingItem() && !clientPlayerEntity.hasVehicle()) {
      float y = vec2f.y;
      float x = vec2f.x;
      ItemSlowdownEvent itemSlowdownEvent = new ItemSlowdownEvent(y, x);
      AlternateEventManager.computeGetClass(itemSlowdownEvent);
      itemSlowdownEvent.initialize();
      if (itemSlowdownEvent.isCancelled()) {
        return vec2f;
      }
    }
    return vec2f.multiply(value2);
  }

  @Unique
  private static float getMovementMultiplier(boolean flag, boolean flag2) {
    if (flag == flag2) {
      return 0.0F;
    } else {
      return flag ? 1.0F : -1.0F;
    }
  }
}
