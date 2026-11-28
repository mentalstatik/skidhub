package water.client.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.client.model.Model;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.command.ModelCommandRenderer.CrumblingOverlayCommand;
import net.minecraft.client.render.command.RenderCommandQueue;
import net.minecraft.client.render.entity.equipment.EquipmentRenderer;
import net.minecraft.client.render.entity.state.LivingEntityRenderState;
import net.minecraft.client.texture.Sprite;
import net.minecraft.client.util.math.MatrixStack;
import org.spongepowered.asm.mixin.injection.At;
import water.client.legacy.module.HitColorModule;

@org.spongepowered.asm.mixin.Mixin(EquipmentRenderer.class)
public abstract class EquipmentRendererMixin {
  @WrapOperation(
      method = "render",
      at =
          @At(
              value = "INVOKE",
              target =
                  "Lnet/minecraft/client/render/command/RenderCommandQueue;submitModel(Lnet/minecraft/client/model/Model;Ljava/lang/Object;Lnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/RenderLayer;IIILnet/minecraft/client/texture/Sprite;ILnet/minecraft/client/render/command/ModelCommandRenderer$CrumblingOverlayCommand;)V"),
      require = 0)
  private void waterclient_tintHitArmor(
      RenderCommandQueue renderCommandQueue,
      Model model,
      Object value2,
      MatrixStack matrixStack,
      RenderLayer renderLayer,
      int intValue,
      int intValue2,
      int intValue3,
      Sprite sprite,
      int intValue4,
      CrumblingOverlayCommand crumblingOverlayCommand,
      Operation<Void> operation) {
    Integer intValue5;
    if (value2 instanceof LivingEntityRenderState livingEntityRenderState) {
      intValue5 = HitColorModule.isEnabled(livingEntityRenderState);
    } else {
      intValue5 = null;
    }
    operation.call(
        renderCommandQueue,
        model,
        value2,
        matrixStack,
        renderLayer,
        intValue,
        intValue2,
        intValue5 != null ? intValue5 : intValue3,
        sprite,
        intValue4,
        crumblingOverlayCommand);
  }
}
