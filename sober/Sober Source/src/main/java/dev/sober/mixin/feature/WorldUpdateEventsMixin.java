package dev.sober.mixin.feature;

import dev.sober.event.impl.BlockUpdateEvent;
import dev.sober.event.impl.WorldEntityAddEvent;
import net.minecraft.block.BlockState;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.BlockPos;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ClientWorld.class)
public abstract class WorldUpdateEventsMixin {
   @Inject(method = "addEntity", at = @At("HEAD"))
   private void sober$onEntityAdd(Entity entity, CallbackInfo ci) {
      WorldEntityAddEvent.dispatch(entity);
   }

   @Inject(method = "updateListeners", at = @At("HEAD"))
   private void sober$onBlockUpdated(BlockPos pos, BlockState oldState, BlockState newState, int flags, CallbackInfo ci) {
      BlockUpdateEvent.dispatch(pos, oldState, newState);
   }
}
