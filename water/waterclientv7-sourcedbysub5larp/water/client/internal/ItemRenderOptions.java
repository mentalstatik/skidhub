package water.client.internal;

import net.minecraft.item.ItemStack;

public record ItemRenderOptions(
    float alpha,
    boolean showCount,
    boolean showDurability,
    boolean glow,
    int glowColor,
    ItemRenderOptions.GlintMode glintMode,
    float glintStrength,
    int color) {
  public ItemRenderOptions(
      float alpha2, boolean showCount2, boolean showDurability2, boolean glow2, int glowColor2) {
    this(
        alpha2,
        showCount2,
        showDurability2,
        glow2,
        glowColor2,
        ItemRenderOptions.GlintMode.AUTO,
        1.0F,
        -1);
  }

  public static ItemRenderOptions getItemRenderOptions() {
    return new ItemRenderOptions(
        1.0F, true, true, false, -1, ItemRenderOptions.GlintMode.AUTO, 1.0F, -1);
  }

  public ItemRenderOptions alpha(float alpha2) {
    return new ItemRenderOptions(
        alpha2,
        this.showCount,
        this.showDurability,
        this.glow,
        this.glowColor,
        this.glintMode,
        this.glintStrength,
        this.color);
  }

  public ItemRenderOptions withShowCount(boolean showCount2) {
    return new ItemRenderOptions(
        this.alpha,
        showCount2,
        this.showDurability,
        this.glow,
        this.glowColor,
        this.glintMode,
        this.glintStrength,
        this.color);
  }

  public ItemRenderOptions withShowDurability(boolean showDurability2) {
    return new ItemRenderOptions(
        this.alpha,
        this.showCount,
        showDurability2,
        this.glow,
        this.glowColor,
        this.glintMode,
        this.glintStrength,
        this.color);
  }

  public ItemRenderOptions withGlintMode(ItemRenderOptions.GlintMode glintMode2) {
    return new ItemRenderOptions(
        this.alpha,
        this.showCount,
        this.showDurability,
        this.glow,
        this.glowColor,
        glintMode2,
        this.glintStrength,
        this.color);
  }

  public ItemRenderOptions withGlintStrength(float glintStrength2) {
    return new ItemRenderOptions(
        this.alpha,
        this.showCount,
        this.showDurability,
        this.glow,
        this.glowColor,
        this.glintMode,
        glintStrength2,
        this.color);
  }

  public ItemRenderOptions withColor(int color2) {
    return new ItemRenderOptions(
        this.alpha,
        this.showCount,
        this.showDurability,
        this.glow,
        this.glowColor,
        this.glintMode,
        this.glintStrength,
        color2);
  }

  public float alpha() {
    return this.alpha;
  }

  public boolean showCount() {
    return this.showCount;
  }

  public boolean showDurability() {
    return this.showDurability;
  }

  public boolean glow() {
    return this.glow;
  }

  public int glowColor() {
    return this.glowColor;
  }

  public ItemRenderOptions.GlintMode glintMode() {
    return this.glintMode;
  }

  public float glintStrength() {
    return this.glintStrength;
  }

  public int color() {
    return this.color;
  }

  public enum GlintMode {
    ALWAYS,
    AUTO,
    NEVER;

    public boolean enabled(ItemStack itemStack, boolean flag) {
      ItemRenderer.ensureInitialized();
      boolean flag2;
      switch (this) {
        case ALWAYS:
          flag2 = true;
          break;
        case AUTO:
          flag2 = flag || itemStack != null && itemStack.hasGlint();
          break;
        case NEVER:
          flag2 = false;
          break;
        default:
          throw new MatchException(null, null);
      }
      return flag2;
    }
  }
}
