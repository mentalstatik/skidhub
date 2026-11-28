package water.client.mixin;

import java.util.function.Consumer;
import net.minecraft.component.ComponentsAccess;
import net.minecraft.component.type.ContainerComponent;
import net.minecraft.item.Item.TooltipContext;
import net.minecraft.item.tooltip.TooltipType;
import net.minecraft.text.Text;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import water.client.legacy.module.ShulkerPreviewModule;

@org.spongepowered.asm.mixin.Mixin(ContainerComponent.class)
public abstract class ContainerComponentMixin {
  @Inject(method = "appendTooltip", at = @At("HEAD"), cancellable = true, require = 0)
  private void waterclient_shulkerPreviewHideVanillaContainerTooltip(
      TooltipContext tooltipContext,
      Consumer<Text> consumer,
      TooltipType tooltipType,
      ComponentsAccess componentsAccess,
      CallbackInfo callbackInfo) {
    if (ShulkerPreviewModule.canINSTANCE()) {
      callbackInfo.cancel();
    }
  }
}
