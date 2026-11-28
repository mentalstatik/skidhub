package com.nexonclient.mixin;

import net.minecraft.client.input.Input;
import net.minecraft.util.PlayerInput;
import net.minecraft.util.math.Vec2f;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin({Input.class})
public interface ClientInputAccessor {
   @Accessor("playerInput")
   PlayerInput getPlayerInput();

   @Accessor("playerInput")
   void setPlayerInput(PlayerInput var1);

   @Accessor("movementVector")
   Vec2f getMoveVector();

   @Accessor("movementVector")
   void setMoveVector(Vec2f var1);
}
