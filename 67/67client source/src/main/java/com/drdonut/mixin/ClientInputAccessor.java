package com.drdonut.mixin;

import net.minecraft.client.input.Input;
import net.minecraft.util.PlayerInput;
import net.minecraft.util.math.Vec2f;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(Input.class)
public interface ClientInputAccessor {

    @Accessor("field_54155")
    void sixsevenclient$setKeyPresses(PlayerInput playerInput);

    @Accessor("field_55868")
    void sixsevenclient$setMoveVector(Vec2f vec2f);
}
