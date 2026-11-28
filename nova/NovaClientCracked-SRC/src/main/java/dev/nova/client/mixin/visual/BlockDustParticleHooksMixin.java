package dev.nova.client.mixin.visual;

import dev.nova.client.autobuild.preview.LitematicaRenderBridge;
import dev.nova.client.config.NovaSettings;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.block.BlockState;
import net.minecraft.client.particle.BlockDustParticle;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.util.math.BlockPos;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

@Environment(EnvType.CLIENT)
@Mixin(BlockDustParticle.class)
public abstract class BlockDustParticleHooksMixin {
   @ModifyVariable(method = "<init>(Lnet/minecraft/client/world/ClientWorld;DDDDDDLnet/minecraft/block/BlockState;)V", at = @At("HEAD"), argsOnly = true)
   private static BlockState A(BlockState var0) {
      BlockState var1 = NovaSettings.A(var0);
      return var1 == null ? var0 : var1;
   }

   @ModifyVariable(method = "<init>(Lnet/minecraft/client/world/ClientWorld;DDDDDDLnet/minecraft/block/BlockState;Lnet/minecraft/util/math/BlockPos;)V", at = @At("HEAD"), argsOnly = true)
   private static BlockState A(
      BlockState var0, ClientWorld var1, double var2, double var4, double var6, double var8, double var10, double var12, BlockState var14, BlockPos var15
   ) {
      return LitematicaRenderBridge.A(var0, var15);
   }
}
