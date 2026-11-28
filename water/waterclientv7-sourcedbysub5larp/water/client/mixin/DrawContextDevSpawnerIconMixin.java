package water.client.mixin;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.item.ItemStack;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import water.client.module.features.FakeSpawnerModule;

@org.spongepowered.asm.mixin.Mixin(DrawContext.class)
public class DrawContextDevSpawnerIconMixin {
  @ModifyVariable(
      method = "drawItem(Lnet/minecraft/item/ItemStack;II)V",
      at = @At("HEAD"),
      argsOnly = true,
      ordinal = 0)
  private ItemStack water$devSpawnerIcon(ItemStack itemStack) {
    return FakeSpawnerModule.isEnabledWithItemStack(itemStack);
  }

  @ModifyVariable(
      method = "drawItem(Lnet/minecraft/item/ItemStack;III)V",
      at = @At("HEAD"),
      argsOnly = true,
      ordinal = 0)
  private ItemStack water$devSpawnerIconWithSeed(ItemStack itemStack) {
    return FakeSpawnerModule.isEnabledWithItemStack(itemStack);
  }

  @ModifyVariable(
      method = "drawItemWithoutEntity(Lnet/minecraft/item/ItemStack;II)V",
      at = @At("HEAD"),
      argsOnly = true,
      ordinal = 0)
  private ItemStack water$devSpawnerIconWithoutEntity(ItemStack itemStack) {
    return FakeSpawnerModule.isEnabledWithItemStack(itemStack);
  }

  @ModifyVariable(
      method = "drawItemWithoutEntity(Lnet/minecraft/item/ItemStack;III)V",
      at = @At("HEAD"),
      argsOnly = true,
      ordinal = 0)
  private ItemStack water$devSpawnerIconWithoutEntityWithSeed(ItemStack itemStack) {
    return FakeSpawnerModule.isEnabledWithItemStack(itemStack);
  }

  @ModifyVariable(
      method = "drawItem(Lnet/minecraft/entity/LivingEntity;Lnet/minecraft/item/ItemStack;III)V",
      at = @At("HEAD"),
      argsOnly = true,
      ordinal = 0)
  private ItemStack water$devSpawnerIconWithEntity(ItemStack itemStack) {
    return FakeSpawnerModule.isEnabledWithItemStack(itemStack);
  }
}
