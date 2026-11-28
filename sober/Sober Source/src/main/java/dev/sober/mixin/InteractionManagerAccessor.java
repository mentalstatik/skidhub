package dev.sober.mixin;

import net.minecraft.client.network.ClientPlayerInteractionManager;
import net.minecraft.util.math.BlockPos;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin(ClientPlayerInteractionManager.class)
public interface InteractionManagerAccessor {
   @Invoker("syncSelectedSlot")
   void sober$elytraFlySyncSelected();

   @Accessor("currentBreakingProgress")
   float sober$breakingProgress();

   @Accessor("currentBreakingProgress")
   void sober$setBreakingProgress(float var1);

   @Accessor("blockBreakingCooldown")
   void sober$setBreakingCooldown(int var1);

   @Accessor("currentBreakingPos")
   BlockPos sober$breakingPos();

   @Accessor("breakingBlock")
   boolean sober$breaking();
}
