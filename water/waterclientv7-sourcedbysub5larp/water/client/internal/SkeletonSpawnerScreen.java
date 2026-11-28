package water.client.internal;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.client.gui.Click;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.input.KeyInput;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import water.client.module.features.FakeSpawnerModule;

public final class SkeletonSpawnerScreen extends Screen {
  private static final Identifier texturesGuiContainerGeneric54Identifier =
      Identifier.of("minecraft", "textures/gui/container/generic_54.png");
  private final ItemStack[] itemStackArray =
      new ItemStack[] {
        new ItemStack(Items.GOLD_INGOT),
        new ItemStack(Items.SKELETON_SKULL),
        new ItemStack(Items.DROPPER)
      };
  private final int count;
  private int x;
  private int y;

  public SkeletonSpawnerScreen(int intValue) {
    super(Text.literal("Skeleton Spawners"));
    this.count = Math.max(1, Math.min(999, intValue));
  }

  @Override
  protected void init() {
    this.x = ((this.width - 176) / 2);
    this.y = ((this.height - 221) / 2);
  }

  private Text literal() {
    return Text.literal(
        this.count + (this.count == 1 ? " Skeleton Spawner" : " Skeleton Spawners"));
  }

  @Override
  public void renderBackground(
      DrawContext drawContext, int intValue, int intValue2, float floatValue) {}

  @Override
  public void render(DrawContext context, int mouseX, int mouseY, float deltaTicks) {
    super.renderBackground(context, mouseX, mouseY, deltaTicks);
    context.drawTexture(
        RenderPipelines.GUI_TEXTURED,
        texturesGuiContainerGeneric54Identifier,
        this.x,
        this.y,
        0.0F,
        0.0F,
        176,
        125,
        256,
        256);
    BlockSelectionController.getFeatureModuleArray();
    context.drawTexture(
        RenderPipelines.GUI_TEXTURED,
        texturesGuiContainerGeneric54Identifier,
        this.x,
        this.y + 125,
        0.0F,
        126.0F,
        176,
        96,
        256,
        256);
    TextRenderer textRenderer = this.textRenderer;
    Text text = this.literal();
    int x2 = this.x + 8;
    context.drawText(textRenderer, text, x2, this.y + 6, -12566464, false);
    int enabledForINSTANCE = FakeSpawnerModule.isEnabledForINSTANCE();
    for (int index = 0; index < enabledForINSTANCE; index++) {
      int x3 = this.x + 8 + index % 9 * 18;
      int y2 = this.y + 18 + index / 9 * 18;
      ItemStack item = new ItemStack(Items.BONE, 64);
      context.drawItem(item, x3, y2);
      context.drawStackOverlay(this.textRenderer, item, x3, y2);
    }
    int intValue = (9 - this.itemStackArray.length) / 2;
    int index2 = 0;
    while (true) {
      if (index2 >= this.itemStackArray.length) {
        this.getInventory(context);
        super.render(context, mouseX, mouseY, deltaTicks);
        return;
      }
      int x4 = this.x + 8 + (intValue + index2) * 18;
      int y3 = this.y + 18 + 90;
      context.drawItem(this.itemStackArray[index2], x4, y3);
      index2++;
    }
  }

  private void getInventory(DrawContext drawContext) {
    BlockSelectionController.getFeatureModuleArray();
    MinecraftClient instance = MinecraftClient.getInstance();
    if (instance.player != null) {
      int intValue = this.y + 140;
      for (int index = 0; index < 3; index++) {
        for (int index2 = 0; index2 < 9; index2++) {
          ItemStack stack = instance.player.getInventory().getStack(9 + index * 9 + index2);
          int x2 = this.x + 8 + index2 * 18;
          int y2 = intValue + index * 18;
          this.drawItem(drawContext, stack, x2, y2);
        }
      }
      for (int index3 = 0; index3 < 9; index3++) {
        ItemStack stack2 = instance.player.getInventory().getStack(index3);
        int x3 = this.x + 8 + index3 * 18;
        this.drawItem(drawContext, stack2, x3, (intValue + 54 + 4));
      }
    }
  }

  private void drawItem(DrawContext drawContext, ItemStack item, int x2, int y2) {
    BlockSelectionController.getFeatureModuleArray();
    if (item != null && !item.isEmpty()) {
      drawContext.drawItem(item, x2, y2);
      drawContext.drawStackOverlay(MinecraftClient.getInstance().textRenderer, item, x2, y2);
    }
  }

  @Override
  public boolean shouldPause() {
    return false;
  }

  @Override
  public boolean mouseClicked(Click click, boolean flag) {
    return true;
  }

  @Override
  public boolean keyPressed(KeyInput input) {
    BlockSelectionController.getFeatureModuleArray();
    if (!input.isEscape() && input.getKeycode() != 69) {
      return super.keyPressed(input);
    }
    this.close();
    return true;
  }
}
