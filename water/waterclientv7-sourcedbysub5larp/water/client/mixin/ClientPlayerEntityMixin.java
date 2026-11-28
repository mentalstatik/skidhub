package water.client.mixin;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.util.PlayerInput;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import water.client.internal.EventBus;
import water.client.internal.MovementKeysEvent;
import water.client.internal.PlayerTickEvent;
import water.client.internal.ScreenOpenEvent;

@org.spongepowered.asm.mixin.Mixin(ClientPlayerEntity.class)
public abstract class ClientPlayerEntityMixin {
  @Inject(method = "closeScreen", at = @At("HEAD"), cancellable = true, require = 0)
  private void waterclient_closeHandledScreenHook(CallbackInfo callbackInfo) {
    MinecraftClient instance = MinecraftClient.getInstance();
    Screen screen = instance == null ? null : instance.currentScreen;
    EventBus instance2 = EventBus.getINSTANCE();
    if (instance2.matchesClassValue(ScreenOpenEvent.class)) {
      ScreenOpenEvent enabled = instance2.isEnabled(new ScreenOpenEvent(screen));
      if (enabled.isEnabled()) {
        callbackInfo.cancel();
      }
    }
  }

  @Inject(method = "tickMovement", at = @At("HEAD"), require = 0)
  private void waterclient_onAiStep(CallbackInfo callbackInfo) {
    ClientPlayerEntity clientPlayerEntity =
        ((net.minecraft.client.network.ClientPlayerEntity)
            (net.minecraft.client.network.ClientPlayerEntity)
                (net.minecraft.client.network.ClientPlayerEntity)
                    (net.minecraft.client.network.ClientPlayerEntity) (Object) this);
    if (clientPlayerEntity.input != null && clientPlayerEntity.input.playerInput != null) {
      EventBus instance = EventBus.getINSTANCE();
      if (instance.matchesClassValue(MovementKeysEvent.class)) {
        PlayerInput playerInput = clientPlayerEntity.input.playerInput;
        MovementKeysEvent enabled =
            instance.isEnabled(
                new MovementKeysEvent(
                    playerInput.forward(),
                    playerInput.backward(),
                    playerInput.left(),
                    playerInput.right(),
                    playerInput.jump(),
                    playerInput.sprint(),
                    playerInput.sneak()));
        if (enabled.isEnabled()) {
          clientPlayerEntity.input.playerInput = PlayerInput.DEFAULT;
        } else if (this.waterclient_inputChanged(playerInput, enabled)) {
          clientPlayerEntity.input.playerInput =
              new PlayerInput(
                  enabled.isEnabledForEnabled(),
                  enabled.isPrimaryEnabled(),
                  enabled.isSecondaryEnabled(),
                  enabled.isTertiaryEnabled(),
                  enabled.isQuaternaryEnabled(),
                  enabled.isSenaryEnabled(),
                  enabled.isQuinaryEnabled());
        }
      }
    }
  }

  @Inject(method = "tickMovement", at = @At("HEAD"), require = 0)
  private void waterclient_onUsingItemPre(CallbackInfo callbackInfo) {
    ClientPlayerEntity clientPlayerEntity =
        ((net.minecraft.client.network.ClientPlayerEntity)
            (net.minecraft.client.network.ClientPlayerEntity)
                (net.minecraft.client.network.ClientPlayerEntity)
                    (net.minecraft.client.network.ClientPlayerEntity) (Object) this);
    if (clientPlayerEntity.isUsingItem()) {
      EventBus instance = EventBus.getINSTANCE();
      if (instance.matchesClassValue(PlayerTickEvent.class)) {
        instance.isEnabled(new PlayerTickEvent(0));
      }
    }
  }

  @Inject(method = "tickMovement", at = @At("RETURN"), require = 0)
  private void waterclient_onUsingItemPost(CallbackInfo callbackInfo) {
    ClientPlayerEntity clientPlayerEntity =
        ((net.minecraft.client.network.ClientPlayerEntity)
            (net.minecraft.client.network.ClientPlayerEntity)
                (net.minecraft.client.network.ClientPlayerEntity)
                    (net.minecraft.client.network.ClientPlayerEntity) (Object) this);
    if (clientPlayerEntity.isUsingItem()) {
      EventBus instance = EventBus.getINSTANCE();
      if (instance.matchesClassValue(PlayerTickEvent.class)) {
        instance.isEnabled(new PlayerTickEvent(1));
      }
    }
  }

  @Unique
  private boolean waterclient_inputChanged(
      PlayerInput playerInput, MovementKeysEvent movementKeysEvent) {
    return playerInput.forward() != movementKeysEvent.isEnabledForEnabled()
        || playerInput.backward() != movementKeysEvent.isPrimaryEnabled()
        || playerInput.left() != movementKeysEvent.isSecondaryEnabled()
        || playerInput.right() != movementKeysEvent.isTertiaryEnabled()
        || playerInput.jump() != movementKeysEvent.isQuaternaryEnabled()
        || playerInput.sprint() != movementKeysEvent.isQuinaryEnabled()
        || playerInput.sneak() != movementKeysEvent.isSenaryEnabled();
  }
}
