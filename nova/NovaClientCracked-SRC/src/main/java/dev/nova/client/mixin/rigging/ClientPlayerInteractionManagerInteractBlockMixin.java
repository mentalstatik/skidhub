package dev.nova.client.mixin.rigging;

import dev.nova.client.module.spawner.FakeSkeletonSpawner;
import net.minecraft.block.BlockState;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.network.ClientPlayerInteractionManager;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(ClientPlayerInteractionManager.class)
public class ClientPlayerInteractionManagerInteractBlockMixin {
   @Inject(method = "interactBlock", at = @At("HEAD"), cancellable = true, require = 0)
   private void onInteractBlock(ClientPlayerEntity var1, Hand var2, BlockHitResult var3, CallbackInfoReturnable<ActionResult> var4) {
      FakeSkeletonSpawner var5 = FakeSkeletonSpawner.D();
      if (var5.N() && var1 != null && var3 != null) {
         MinecraftClient var6 = MinecraftClient.getInstance();
         if (var6 != null && var6.world != null) {
            BlockPos var7 = var3.getBlockPos().toImmutable();
            BlockState var8 = var6.world.getBlockState(var7);
            boolean var9 = var5.D(var1, var2);
            ItemStack var10 = var5.C(var1, var2);
            if (!var9 || !var5.A(var8, var1)) {
               if (!var5.L(var7) && !var5.A(var8)) {
                  Direction var11 = var3.getSide();
                  BlockPos var12 = var7.offset(var11).toImmutable();
                  BlockState var13 = var6.world.getBlockState(var12);
                  if (var13.isAir() || var13.isReplaceable()) {
                     if (var5.B(var12, var10, var2, var1.isSneaking())) {
                        var4.setReturnValue(ActionResult.SUCCESS);
                     } else {
                        if (var9) {
                           var4.setReturnValue(ActionResult.SUCCESS);
                        }
                     }
                  }
               } else if (var1.isSneaking() && var5.A(var7, var10, var2)) {
                  var4.setReturnValue(ActionResult.SUCCESS);
               } else if (var1.isSneaking() && var9) {
                  var4.setReturnValue(ActionResult.SUCCESS);
               } else {
                  var6.execute(() -> var5.C(var7));
                  var4.setReturnValue(ActionResult.SUCCESS);
               }
            }
         }
      }
   }
}
