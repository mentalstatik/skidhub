package com.nexonclient.mixin;

import net.minecraft.client.network.ClientPlayerEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin({ClientPlayerEntity.class})
public interface ClientPlayerAccessor {
   @Accessor("lastYawClient")
   float legion$sentYaw();

   @Accessor("lastPitchClient")
   float legion$sentPitch();
}
