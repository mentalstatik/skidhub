package water.client.module;

import net.minecraft.item.ItemStack;

public enum FeatureCategory {
  COMBAT("COMBAT"),
  RENDER("RENDER"),
  MISC("MISC"),
  DONUT("DONUT"),
  CLIENT("CLIENT");

  private final String name;

  FeatureCategory(String name2) {
    this.name = name2;
  }

  public String getName() {
    return this.name;
  }

  public ItemStack getIcon() {
    return ItemStack.EMPTY;
  }

  public static void ensureInitialized() {}
}
