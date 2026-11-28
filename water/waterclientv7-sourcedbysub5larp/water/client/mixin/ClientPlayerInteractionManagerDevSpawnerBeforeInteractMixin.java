package water.client.mixin;

import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.network.ClientPlayerInteractionManager;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import water.client.module.features.FakeSpawnerModule;
import water.client.module.features.GambleRigModule;

@org.spongepowered.asm.mixin.Mixin(ClientPlayerInteractionManager.class)
public class ClientPlayerInteractionManagerDevSpawnerBeforeInteractMixin {
  @Inject(method = "interactBlock", at = @At("HEAD"), cancellable = true)
  private void water$devSpawnerBeforeInteract(
      ClientPlayerEntity clientPlayerEntity,
      Hand hand,
      BlockHitResult blockHitResult,
      CallbackInfoReturnable<ActionResult> callbackInfoReturnable) {
    GambleRigModule.updatePrimaryBlockPos(blockHitResult.getBlockPos());
    if (GambleRigModule.canBlockState(blockHitResult.getBlockPos())) {
      callbackInfoReturnable.setReturnValue(ActionResult.SUCCESS);
    } else if (FakeSpawnerModule.openFakeSpawnerScreen(clientPlayerEntity, blockHitResult)) {
      callbackInfoReturnable.setReturnValue(ActionResult.SUCCESS);
    } else {
      FakeSpawnerModule.isEnabled(clientPlayerEntity, hand, blockHitResult);
    }
  }
}
