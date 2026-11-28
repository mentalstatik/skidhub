package water.client.module.features;

import java.util.function.Predicate;
import net.minecraft.block.BambooBlock;
import net.minecraft.block.BambooShootBlock;
import net.minecraft.block.BlockState;
import net.minecraft.block.LeavesBlock;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.AttributeModifiersComponent;
import net.minecraft.component.type.AttributeModifiersComponent.Entry;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.ShearsItem;
import net.minecraft.registry.Registries;
import net.minecraft.registry.tag.BlockTags;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.EntityHitResult;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.hit.HitResult.Type;
import net.minecraft.util.math.BlockPos;
import water.client.module.FeatureCategory;
import water.client.module.FeatureModule;

public final class AutoToolModule extends FeatureModule {
  public AutoToolModule() {
    super("Auto Tool", FeatureCategory.MISC);
  }

  @Override
  public void onTick() {
    if (instance.player != null && instance.world != null && instance.interactionManager != null) {
      if (instance.options.attackKey.isPressed() && instance.crosshairTarget != null) {
        HitResult crosshairTarget = instance.crosshairTarget;
        if (crosshairTarget.getType() == Type.ENTITY
            && crosshairTarget instanceof EntityHitResult) {
          this.getInventory();
        } else {
          if (crosshairTarget.getType() == Type.BLOCK
              && crosshairTarget instanceof BlockHitResult blockHitResult) {
            BlockPos blockPos = blockHitResult.getBlockPos();
            this.switchToBestTool(blockPos);
          }
        }
      }
    }
  }

  private void switchToBestTool(BlockPos blockPos) {
    BlockState blockState = instance.world.getBlockState(blockPos);
    ItemStack mainHandStack = instance.player.getMainHandStack();
    int intValue = -1;
    double doubleValue = -1.0;
    for (int index = 0; index < 9; index++) {
      ItemStack stack = instance.player.getInventory().getStack(index);
      double doubleValue2 = getBlock(stack, blockState, itemStack -> true);
      if (doubleValue2 > doubleValue) {
        doubleValue = doubleValue2;
        intValue = index;
      }
    }
    if (intValue != -1) {
      double doubleValue3 = getBlock(mainHandStack, blockState, itemStack2 -> true);
      if (doubleValue > doubleValue3 || !canId(mainHandStack)) {
        this.getInventory(intValue);
      }
    }
  }

  private void getInventory() {
    int intValue = -1;
    double NEGATIVE_INFINITY = Double.NEGATIVE_INFINITY;
    for (int index = 0; index < 9; index++) {
      ItemStack stack = instance.player.getInventory().getStack(index);
      if (!stack.isEmpty()) {
        double item = this.getItem(stack);
        if (item > NEGATIVE_INFINITY) {
          NEGATIVE_INFINITY = item;
          intValue = index;
        }
      }
    }
    if (intValue != -1) {
      this.getInventory(intValue);
    }
  }

  private double getItem(ItemStack itemStack) {
    AttributeModifiersComponent attributeModifiersComponent =
        itemStack.get(DataComponentTypes.ATTRIBUTE_MODIFIERS);
    double doubleValue = 0.0;
    if (attributeModifiersComponent != null) {
      for (Entry entry : attributeModifiersComponent.modifiers()) {
        if (entry.attribute().toString().contains("attack_damage")) {
          doubleValue += entry.modifier().value();
        }
      }
    }
    if (doubleValue > 0.0) {
      return doubleValue;
    } else {
      String path = Registries.ITEM.getId(itemStack.getItem()).getPath();
      if (path.endsWith("_sword")) {
        return 10.0 + this.getStartsWith(path);
      } else if (path.endsWith("_axe")) {
        return 5.0 + this.getStartsWith(path);
      } else {
        return 0.0;
      }
    }
  }

  private void getInventory(int slot) {
    if (slot >= 0 && slot <= 8) {
      if (instance.player.getInventory().getSelectedSlot() != slot) {
        instance.player.getInventory().setSelectedSlot(slot);
      }
    }
  }

  public static double getBlock(
      ItemStack itemStack, BlockState state, Predicate<ItemStack> predicate) {
    if (predicate.test(itemStack) && canId(itemStack)) {
      String path = Registries.ITEM.getId(itemStack.getItem()).getPath();
      boolean flag = path.endsWith("_sword");
      return !itemStack.isSuitableFor(state)
              && (!flag
                  || !(state.getBlock() instanceof BambooBlock)
                      && !(state.getBlock() instanceof BambooShootBlock))
              && (!(itemStack.getItem() instanceof ShearsItem)
                  || !(state.getBlock() instanceof LeavesBlock))
              && !state.isIn(BlockTags.WOOL)
          ? -1.0
          : itemStack.getMiningSpeedMultiplier(state) * 1000.0F;
    } else {
      return -1.0;
    }
  }

  public static boolean canId(ItemStack itemStack) {
    return canId(itemStack.getItem());
  }

  public static boolean canId(Item value) {
    if (value instanceof ShearsItem) {
      return true;
    }
    String path = Registries.ITEM.getId(value).getPath();
    return path.endsWith("_pickaxe")
        || path.endsWith("_axe")
        || path.endsWith("_shovel")
        || path.endsWith("_hoe")
        || path.endsWith("_sword");
  }

  private double getStartsWith(String text) {
    if (text.startsWith("netherite_")) {
      return 6.0;
    } else if (text.startsWith("diamond_")) {
      return 5.0;
    } else if (text.startsWith("iron_")) {
      return 4.0;
    } else if (text.startsWith("golden_")) {
      return 3.0;
    } else if (text.startsWith("stone_")) {
      return 2.0;
    } else {
      return text.startsWith("wooden_") ? 1.0 : 0.0;
    }
  }
}
