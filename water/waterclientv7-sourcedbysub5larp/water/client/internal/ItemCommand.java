package water.client.internal;

import net.minecraft.item.ItemStack;

public record ItemCommand(
    ItemStack stack, float x, float y, float size, ItemRenderOptions options, int seed) {
  public ItemCommand(ItemStack stack2, float x2, float y2, float size2) {
    this(stack2, x2, y2, size2, ItemRenderOptions.getItemRenderOptions(), 0);
  }

  public boolean visible() {
    ItemRenderer.ensureInitialized();
    if (this.stack != null) {
      if (!this.stack.isEmpty()) {
        if (this.size > 0.0F) {
          if (this.options.alpha() > 0.0F) {
            return true;
          }
        }
      }
    }
    return false;
  }

  public ItemStack stack() {
    return this.stack;
  }

  public float x() {
    return this.x;
  }

  public float y() {
    return this.y;
  }

  public float size() {
    return this.size;
  }

  public ItemRenderOptions options() {
    return this.options;
  }

  public int seed() {
    return this.seed;
  }
}
