package dev.nova.client.mixin.autobuild;

import dev.nova.client.autobuild.debug.InstanceTraceRecorder;
import net.minecraft.block.BlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(World.class)
public abstract class WorldSetBlockStateMixin {
   @Unique
   private BlockPos C;
   @Unique
   private BlockState D;
   @Unique
   private BlockState A;
   @Unique
   private int B;

   @Inject(method = "setBlockState", at = @At("HEAD"))
   private void onSetBlockState(BlockPos var1, BlockState var2, int var3, CallbackInfoReturnable<Boolean> var4) {
      World var5 = (World)(Object)this;
      if (var5.isClient() && InstanceTraceRecorder.A()) {
         this.C = var1.toImmutable();
         this.D = var5.getBlockState(var1);
         this.A = var2;
         this.B = var3;
      }
   }

   @Inject(method = "setBlockState", at = @At("RETURN"))
   private void onSetBlockState2(BlockPos var1, BlockState var2, int var3, CallbackInfoReturnable<Boolean> var4) {
      World var5 = (World)(Object)this;
      if (var5.isClient() && this.C != null && this.C.equals(var1)) {
         InstanceTraceRecorder.A(this.C, this.D, this.A, this.B, var4.getReturnValueZ());
      }

      this.C = null;
      this.D = null;
      this.A = null;
   }
}
