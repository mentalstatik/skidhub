package water.client.mixin;

import java.util.function.Consumer;
import net.minecraft.component.type.TooltipDisplayComponent;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item.TooltipContext;
import net.minecraft.item.ItemStack;
import net.minecraft.item.tooltip.TooltipType;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import water.client.module.features.FakeSpawnerModule;
import water.client.module.features.GambleRigModule;

@org.spongepowered.asm.mixin.Mixin(ItemStack.class)
public class ItemStackSelectedBlockNameAsSpawnerMixin {
  @Inject(method = "getName", at = @At("RETURN"), cancellable = true)
  private void water$selectedBlockNameAsSpawner(
      CallbackInfoReturnable<Text> callbackInfoReturnable) {
    if (FakeSpawnerModule.isEnabled(
        ((net.minecraft.item.ItemStack)
            (net.minecraft.item.ItemStack)
                (net.minecraft.item.ItemStack) (net.minecraft.item.ItemStack) (Object) this))) {
      callbackInfoReturnable.setReturnValue(
          Text.literal("Spawner").formatted(Formatting.LIGHT_PURPLE));
    } else {
      ItemStack itemStack =
          ((net.minecraft.item.ItemStack)
              (net.minecraft.item.ItemStack)
                  (net.minecraft.item.ItemStack) (net.minecraft.item.ItemStack) (Object) this);
      if (GambleRigModule.canComputeString(itemStack)) {
        callbackInfoReturnable.setReturnValue(GambleRigModule.literal());
      }
    }
  }

  @Inject(method = "appendTooltip", at = @At("HEAD"), cancellable = true)
  private void water$selectedBlockSpawnerTooltip(
      TooltipContext tooltipContext,
      TooltipDisplayComponent tooltipDisplayComponent,
      PlayerEntity playerEntity,
      TooltipType tooltipType,
      Consumer<Text> consumer,
      CallbackInfo callbackInfo) {
    if (FakeSpawnerModule.isEnabled(
        ((net.minecraft.item.ItemStack)
            (net.minecraft.item.ItemStack)
                (net.minecraft.item.ItemStack) (net.minecraft.item.ItemStack) (Object) this))) {
      consumer.accept(Text.literal("Skeleton").formatted(Formatting.YELLOW));
      consumer.accept(Text.empty());
      consumer.accept(Text.literal("Interact with Spawn Egg:").formatted(Formatting.GRAY));
      consumer.accept(Text.literal("Sets Mob Type").formatted(Formatting.BLUE));
      callbackInfo.cancel();
    }
  }
}
