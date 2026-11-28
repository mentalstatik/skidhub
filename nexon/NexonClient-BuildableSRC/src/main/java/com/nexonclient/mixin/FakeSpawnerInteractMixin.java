package com.nexonclient.mixin;

import com.nexonclient.gui.FakeSpawnerScreen;
import com.nexonclient.modules.visuals.FakeSpawnerModule;
import net.minecraft.block.Blocks;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.network.ClientPlayerInteractionManager;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({ClientPlayerInteractionManager.class})
public class FakeSpawnerInteractMixin {
   @Inject(
      method = {"interactBlock"},
      at = {@At("HEAD")},
      cancellable = true,
      require = 0
   )
   private void nexon$fakeSpawnerMenu(ClientPlayerEntity player, Hand hand, BlockHitResult hit, CallbackInfoReturnable<ActionResult> cir) {
      if (FakeSpawnerModule.active() != null && player != null) {
         if (player.getEntityWorld().getBlockState(hit.getBlockPos()).isOf(Blocks.YELLOW_STAINED_GLASS)) {
            MinecraftClient.getInstance().setScreen(new FakeSpawnerScreen());
            cir.setReturnValue(ActionResult.SUCCESS);
         }
      }
   }
}
