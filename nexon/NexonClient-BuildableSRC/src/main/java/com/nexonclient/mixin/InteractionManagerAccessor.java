package com.nexonclient.mixin;

import net.minecraft.client.network.ClientPlayerInteractionManager;
import net.minecraft.util.math.BlockPos;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin({ClientPlayerInteractionManager.class})
public interface InteractionManagerAccessor {
   @Accessor("currentBreakingProgress")
   float legion$getProgress();

   @Accessor("currentBreakingProgress")
   void legion$setProgress(float var1);

   @Accessor("currentBreakingPos")
   BlockPos legion$getPos();

   @Accessor("blockBreakingCooldown")
   void legion$setCooldown(int var1);
}
