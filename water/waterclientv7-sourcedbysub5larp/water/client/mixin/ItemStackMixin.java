package water.client.mixin;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Optional;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item.TooltipContext;
import net.minecraft.item.ItemStack;
import net.minecraft.item.tooltip.TooltipData;
import net.minecraft.item.tooltip.TooltipType;
import net.minecraft.text.Text;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import water.client.internal.ShulkerPreview;
import water.client.internal.ShulkerTooltipData;

@org.spongepowered.asm.mixin.Mixin(ItemStack.class)
public abstract class ItemStackMixin {
  @Inject(method = "getTooltipData", at = @At("HEAD"), cancellable = true, require = 0)
  private void waterclient_shulkerPreviewTooltipImage(
      CallbackInfoReturnable<Optional<TooltipData>> callbackInfoReturnable) {
    ItemStack itemStack =
        ((net.minecraft.item.ItemStack)
            (net.minecraft.item.ItemStack)
                (net.minecraft.item.ItemStack) (net.minecraft.item.ItemStack) (Object) this);
    if (ShulkerPreview.matchesState(itemStack)) {
      var items = ShulkerPreview.copyOf(itemStack);
      callbackInfoReturnable.setReturnValue(
          Optional.of(new ShulkerTooltipData(itemStack.copy(), items, true)));
    }
  }

  @Inject(method = "getTooltip", at = @At("RETURN"), cancellable = true, require = 0)
  private void waterclient_shulkerPreviewTooltipLines(
      TooltipContext tooltipContext,
      PlayerEntity playerEntity,
      TooltipType tooltipType,
      CallbackInfoReturnable<List<Text>> callbackInfoReturnable) {
    ItemStack itemStack =
        ((net.minecraft.item.ItemStack)
            (net.minecraft.item.ItemStack)
                (net.minecraft.item.ItemStack) (net.minecraft.item.ItemStack) (Object) this);
    ArrayList returnValue = new ArrayList((Collection) callbackInfoReturnable.getReturnValue());
    returnValue.addAll(ShulkerPreview.getStyle(itemStack));
    callbackInfoReturnable.setReturnValue(returnValue);
  }
}
