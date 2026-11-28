package water.client.mixin;

import net.minecraft.client.input.Input;
import net.minecraft.client.input.KeyboardInput;
import net.minecraft.util.PlayerInput;
import net.minecraft.util.math.Vec2f;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import water.client.internal.InputSuppression;
import water.client.module.features.AutoFlyModule;
import water.client.module.features.FreecamModule;
import water.client.module.features.SpawnerProtectModule;

@org.spongepowered.asm.mixin.Mixin(KeyboardInput.class)
public class KeyboardInputOnTickReturnMixin {
  @Inject(method = "tick()V", at = @At("RETURN"))
  private void onTickReturn(CallbackInfo callbackInfo) {
    if (SpawnerProtectModule.isEnabledForINSTANCE()) {
      SpawnerProtectModule.isPressed(
          ((net.minecraft.client.input.Input)
              (net.minecraft.client.input.Input)
                  (net.minecraft.client.input.Input)
                      (net.minecraft.client.input.Input) (Object) this));
    } else if (!AutoFlyModule.isEnabledForINSTANCE()) {
      if (FreecamModule.INSTANCE != null && FreecamModule.INSTANCE.isEnabled()) {
        InputMixin inputMixin = (InputMixin) this;
        if (FreecamModule.INSTANCE.isKeepMovement()) {
          inputMixin.water$setPlayerInput(FreecamModule.INSTANCE.getPlayerInput());
          inputMixin.water$setMovementVector(FreecamModule.INSTANCE.getVec2F());
        } else {
          inputMixin.water$setPlayerInput(
              new PlayerInput(false, false, false, false, false, false, false));
          inputMixin.water$setMovementVector(Vec2f.ZERO);
        }
      } else {
        Input input =
            ((net.minecraft.client.input.Input)
                (net.minecraft.client.input.Input)
                    (net.minecraft.client.input.Input)
                        (net.minecraft.client.input.Input) (Object) this);
        PlayerInput sprinting = InputSuppression.getSprinting(input.playerInput);
        if (sprinting != input.playerInput) {
          ((InputMixin) this).water$setPlayerInput(sprinting);
          ((InputMixin) this).water$setMovementVector(Vec2f.ZERO);
        }
      }
    }
  }
}
