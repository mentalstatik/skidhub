package water.client.internal;

import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;

public final class ElytraInventoryChecks {
  private ElytraInventoryChecks() {}

  private static boolean isOf(ItemStack itemStack) {
    return itemStack.isOf(Items.NETHERITE_CHESTPLATE)
        || itemStack.isOf(Items.DIAMOND_CHESTPLATE)
        || itemStack.isOf(Items.IRON_CHESTPLATE)
        || itemStack.isOf(Items.GOLDEN_CHESTPLATE)
        || itemStack.isOf(Items.CHAINMAIL_CHESTPLATE)
        || itemStack.isOf(Items.LEATHER_CHESTPLATE);
  }

  public static int isOf() {
    MinecraftClient instance = MinecraftClient.getInstance();
    if (instance.player == null) {
      return -1;
    }
    ItemStack equippedStack = instance.player.getEquippedStack(EquipmentSlot.CHEST);
    boolean of = equippedStack.isOf(Items.ELYTRA);
    for (int index = 9; index < 45; index++) {
      ItemStack stack = instance.player.getInventory().getStack(index >= 36 ? index - 36 : index);
      if (of) {
        if (isOf(stack)) {
          return index;
        }
      } else if (stack.isOf(Items.ELYTRA)) {
        return index;
      }
    }
    return -1;
  }
}
