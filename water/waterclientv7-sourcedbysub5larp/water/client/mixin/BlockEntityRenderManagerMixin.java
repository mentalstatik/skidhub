package water.client.mixin;

import net.minecraft.block.entity.BlockEntity;
import net.minecraft.client.render.block.entity.BlockEntityRenderManager;
import net.minecraft.client.render.block.entity.state.BlockEntityRenderState;
import net.minecraft.client.render.command.ModelCommandRenderer.CrumblingOverlayCommand;
import net.minecraft.util.math.Vec3d;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import water.client.legacy.module.OptimizationModule;

@org.spongepowered.asm.mixin.Mixin(BlockEntityRenderManager.class)
public abstract class BlockEntityRenderManagerMixin {
  @Shadow private Vec3d cameraPos;

  @Inject(method = "getRenderState", at = @At("HEAD"), cancellable = true, require = 0)
  private <E extends BlockEntity, S extends BlockEntityRenderState>
      void waterclient_cullDistantBlockEntities(
          E value2,
          float floatValue,
          CrumblingOverlayCommand crumblingOverlayCommand,
          CallbackInfoReturnable<S> callbackInfoReturnable) {
    if (this.cameraPos != null) {
      double squaredDistance = value2.getPos().getSquaredDistance(this.cameraPos);
      if (!OptimizationModule.isEnabled(squaredDistance)) {
        callbackInfoReturnable.setReturnValue(null);
      }
    }
  }
}
