package water.client.mixin;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.input.KeyboardInput;
import net.minecraft.util.PlayerInput;
import net.minecraft.util.math.Vec2f;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.At.Shift;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import water.client.internal.AlternateEventManager;
import water.client.internal.AlternatePlayerInputEvent;

@Environment(EnvType.CLIENT)
@org.spongepowered.asm.mixin.Mixin(KeyboardInput.class)
public abstract class KeyboardInputOnTickBeforeMovementVectorMixin {
  @Unique private AlternatePlayerInputEvent waterclient$inputEvent;

  @Inject(
      method = "tick",
      at =
          @At(
              value = "INVOKE",
              target = "Lnet/minecraft/util/math/Vec2f;<init>(FF)V",
              shift = Shift.BEFORE))
  private void onTickBeforeMovementVector(CallbackInfo callbackInfo) {
    KeyboardInput keyboardInput =
        ((net.minecraft.client.input.KeyboardInput)
            (net.minecraft.client.input.KeyboardInput)
                (net.minecraft.client.input.KeyboardInput)
                    (net.minecraft.client.input.KeyboardInput) (Object) this);
    float floatValue =
        getMovementMultiplier(
            keyboardInput.playerInput.forward(), keyboardInput.playerInput.backward());
    float floatValue2 =
        getMovementMultiplier(keyboardInput.playerInput.left(), keyboardInput.playerInput.right());
    boolean flag = keyboardInput.playerInput.sneak();
    boolean flag2 = keyboardInput.playerInput.jump();
    this.waterclient$inputEvent =
        new AlternatePlayerInputEvent(floatValue, floatValue2, flag2, flag);
    AlternateEventManager.computeGetClass(this.waterclient$inputEvent);
  }

  @Redirect(method = "tick", at = @At(value = "NEW", target = "Lnet/minecraft/util/math/Vec2f;"))
  private Vec2f redirectVec2fCreation(float x, float y) {
    return this.waterclient$inputEvent != null
        ? new Vec2f(
                this.waterclient$inputEvent.getPrimaryAmount(),
                this.waterclient$inputEvent.getAmount())
            .normalize()
        : new Vec2f(x, y).normalize();
  }

  @Inject(
      method = "tick",
      at =
          @At(
              value = "FIELD",
              target =
                  "Lnet/minecraft/client/input/KeyboardInput;playerInput:Lnet/minecraft/util/PlayerInput;",
              opcode = 181,
              shift = Shift.AFTER))
  private void onTickAfterPlayerInput(CallbackInfo callbackInfo) {
    if (this.waterclient$inputEvent != null) {
      KeyboardInput keyboardInput =
          ((net.minecraft.client.input.KeyboardInput)
              (net.minecraft.client.input.KeyboardInput)
                  (net.minecraft.client.input.KeyboardInput)
                      (net.minecraft.client.input.KeyboardInput) (Object) this);
      PlayerInput playerInput = keyboardInput.playerInput;
      PlayerInput playerInput2 =
          new PlayerInput(
              playerInput.forward(),
              playerInput.backward(),
              playerInput.left(),
              playerInput.right(),
              this.waterclient$inputEvent.isEnabled(),
              this.waterclient$inputEvent.isPrimaryEnabled(),
              playerInput.sprint());
      keyboardInput.playerInput = playerInput2;
    }
  }

  @Inject(method = "tick", at = @At("RETURN"))
  private void onTickReturn(CallbackInfo callbackInfo) {
    this.waterclient$inputEvent = null;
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
