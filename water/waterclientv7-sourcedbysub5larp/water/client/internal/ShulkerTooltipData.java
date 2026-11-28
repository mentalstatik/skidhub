package water.client.internal;

import java.util.List;
import net.minecraft.item.ItemStack;
import net.minecraft.item.tooltip.TooltipData;

public record ShulkerTooltipData(ItemStack stack, List<ItemStack> items, boolean show)
    implements TooltipData {
  public ShulkerTooltipData(ItemStack stack2) {
    this(stack2, List.of(), true);
  }

  public ItemStack stack() {
    return this.stack;
  }

  public List<ItemStack> items() {
    return this.items;
  }

  public boolean show() {
    return this.show;
  }

  public static void ensureInitialized() {}
}
