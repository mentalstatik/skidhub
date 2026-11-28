package com.zenya.mixin;

import com.zenya.module.modules.render.Freecam;
import net.minecraft.client.input.KeyboardInput;
import net.minecraft.util.PlayerInput;
import net.minecraft.util.math.Vec2f;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(KeyboardInput.class)
public class KeyboardInputMixin {

    @Inject(method = "tick()V", at = @At("RETURN"))
    private void onTickReturn(CallbackInfo ci) {
        if (Freecam.instance != null && Freecam.instance.isEnabled()
                && !Freecam.instance.preservePlayerFlightInput()) {
            InputAccessor input = (InputAccessor) this;
            input.zenya$setPlayerInput(new PlayerInput(false, false, false, false, false, false, false));
            input.zenya$setMovementVector(Vec2f.ZERO);
        } else if (com.zenya.module.modules.misc.TunnelBaseFinder.shouldForceForwardInput()) {
            InputAccessor input = (InputAccessor) this;
            PlayerInput current = input.zenya$getPlayerInput();
            input.zenya$setPlayerInput(new PlayerInput(
                    true, false, current.left(), current.right(),
                    current.jump(), false, true));
            float sideways = current.left() == current.right() ? 0.0f : (current.left() ? 1.0f : -1.0f);
            input.zenya$setMovementVector(new Vec2f(sideways, 1.0f));
        } else {
            // Vanilla may rebuild KeyboardInput from the native window state
            // after a module acquired its lease. An unfocused or covered GLFW
            // window then reports every physical key as released, which made
            // the schematic builder visibly hold jump/bridge leases while the
            // player stood still. Merge synthetic leases into the ordinary
            // PlayerInput record after vanilla's tick; movement still follows
            // the same client input and networking path as a real key press.
            var mc=net.minecraft.client.MinecraftClient.getInstance();
            if(mc.options==null)return;
            InputAccessor input=(InputAccessor)this;
            PlayerInput current=input.zenya$getPlayerInput();
            boolean forward=current.forward()||com.zenya.utils.PvpInputManager.isVirtuallyHeld(mc.options.forwardKey);
            boolean backward=current.backward()||com.zenya.utils.PvpInputManager.isVirtuallyHeld(mc.options.backKey);
            boolean left=current.left()||com.zenya.utils.PvpInputManager.isVirtuallyHeld(mc.options.leftKey);
            boolean right=current.right()||com.zenya.utils.PvpInputManager.isVirtuallyHeld(mc.options.rightKey);
            boolean jump=current.jump()||com.zenya.utils.PvpInputManager.isVirtuallyHeld(mc.options.jumpKey);
            boolean sneak=current.sneak()||com.zenya.utils.PvpInputManager.isVirtuallyHeld(mc.options.sneakKey);
            boolean sprint=current.sprint()||com.zenya.utils.PvpInputManager.isVirtuallyHeld(mc.options.sprintKey);
            input.zenya$setPlayerInput(new PlayerInput(forward,backward,left,right,jump,sneak,sprint));
            float ahead=forward==backward?0.0f:(forward?1.0f:-1.0f);
            float sideways=left==right?0.0f:(left?1.0f:-1.0f);
            input.zenya$setMovementVector(new Vec2f(sideways,ahead));
        }
    }
}
