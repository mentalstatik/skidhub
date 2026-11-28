package dev.sober.mixin;

import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.util.PlayerInput;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(ClientPlayerEntity.class)
public interface ClientPlayerStateAccessor {
   @Accessor("lastSprinting")
   boolean sober$wasSprinting();

   @Accessor("lastPlayerInput")
   PlayerInput sober$lastSentInput();
}
