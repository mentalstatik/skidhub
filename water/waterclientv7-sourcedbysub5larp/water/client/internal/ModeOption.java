package water.client.internal;

import net.minecraft.item.ItemStack;

public record ModeOption(String value, String label, ItemStack previewStack) {
  public ItemStack getPreviewStack() {
    ItemStack itemStack;
    if (this.previewStack == null) {
      itemStack = ItemStack.EMPTY;
    } else {
      itemStack = this.previewStack.copy();
    }
    return itemStack;
  }

  public String value() {
    return this.value;
  }

  public String label() {
    return this.label;
  }

  public ItemStack previewStack() {
    return this.previewStack;
  }
}
