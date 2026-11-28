package water.client.internal;

import net.minecraft.item.ItemStack;

public enum HolyWorldItemCategory {
  POTION(HolyWorldPotion.ItemKind.POTION);

  private final HolyWorldPotion.ItemKind itemGroup;
  private final int defaultColor;

  HolyWorldItemCategory(HolyWorldPotion.ItemKind itemGroup2) {
    this.itemGroup = itemGroup2;
    this.defaultColor = 16724530;
  }

  public HolyWorldPotion.ItemKind getItemGroup() {
    return this.itemGroup;
  }

  public int getDefaultColor() {
    return this.defaultColor;
  }

  public static HolyWorldItemCategory getItem(ItemStack itemStack) {
    if (itemStack == null || itemStack.isEmpty()) {
      return null;
    } else {
      return HolyWorldPotion.getItem(itemStack, HolyWorldPotion.ItemKind.POTION) != null
          ? POTION
          : null;
    }
  }
  // Please report this to the Vineflower issue tracker, at
  // https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the
  // rights to distribute it!)
}
