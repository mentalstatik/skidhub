package water.client.mixin;

import net.minecraft.client.input.Input;
import net.minecraft.util.PlayerInput;
import net.minecraft.util.math.Vec2f;
import org.spongepowered.asm.mixin.gen.Accessor;

@org.spongepowered.asm.mixin.Mixin(Input.class)
public interface InputMixin {
  @Accessor("playerInput")
  void water$setPlayerInput(PlayerInput playerInput);

  @Accessor("movementVector")
  void water$setMovementVector(Vec2f vec2f);
}
