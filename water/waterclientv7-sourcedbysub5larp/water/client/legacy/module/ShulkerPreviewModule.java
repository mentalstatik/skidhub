package water.client.legacy.module;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.item.Item.TooltipContext;
import net.minecraft.item.ItemStack;
import net.minecraft.item.tooltip.TooltipType;
import net.minecraft.util.math.MathHelper;
import water.client.internal.GlStateSnapshot;
import water.client.internal.HudRenderEvent;
import water.client.internal.ItemCommand;
import water.client.internal.ItemRenderer;
import water.client.internal.PlayerUpdateEvent;
import water.client.internal.Render2D;
import water.client.internal.ShulkerPreview;
import water.client.internal.Subscribe;
import water.client.legacy.LegacyCategory;
import water.client.legacy.LegacyModule;
import water.client.legacy.LegacyModuleManager;

public final class ShulkerPreviewModule extends LegacyModule {
  private boolean enabled;

  public ShulkerPreviewModule() {
    super(
        "Shulker Preview",
        "Показывает содержимое шалкера. SHIFT — заглянуть, CTRL — закрепить.",
        LegacyCategory.UTILS);
    this.enabled = false;
  }

  public static boolean canINSTANCE() {
    OptimizationModule.ensureInitialized();
    ShulkerPreviewModule instance =
        LegacyModuleManager.getINSTANCE().isInstance(ShulkerPreviewModule.class);
    return instance != null && instance.isEnabled();
  }

  @Override
  protected void onDisable() {
    ShulkerPreview.resetItemStack();
    this.enabled = false;
  }

  @Subscribe
  private void onTick(PlayerUpdateEvent playerUpdateEvent) {
    OptimizationModule.ensureInitialized();
    if (playerUpdateEvent.matchesStateForPlayerUpdateEvent() && this.instance.player != null) {
      boolean enabled2 = ShulkerPreview.canWindowAndWindow();
      if (enabled2 && !this.enabled) {
        ShulkerPreview.copy();
      } else if (!enabled2 && this.enabled) {
        ShulkerPreview.resetItemStack();
      }
      this.enabled = enabled2;
    }
  }

  private float clamp(float value) {
    float scaledWidth = this.instance.getWindow().getScaledWidth();
    return MathHelper.clamp(value, 4.0F, scaledWidth - 178.0F - 4.0F);
  }

  private float clampForInstance(float value) {
    float scaledHeight = this.instance.getWindow().getScaledHeight();
    return MathHelper.clamp(value, 4.0F, scaledHeight - 70.0F - 4.0F);
  }

  @Subscribe
  private void onDraw(HudRenderEvent hudRenderEvent) {
    OptimizationModule.ensureInitialized();
    if (ShulkerPreview.matchesState()) {
      ItemStack itemStack = ShulkerPreview.getItemStack();
      if (itemStack != null && !itemStack.isEmpty()) {
        DrawContext drawContext = hudRenderEvent.getDrawContext();
        if (drawContext != null) {
          var list = ShulkerPreview.copyOf(itemStack);
          float floatValue =
              (float) this.instance.mouse.getX()
                  * this.instance.getWindow().getScaleFactor()
                  / this.instance.getWindow().getWidth()
                  * this.instance.getWindow().getScaledWidth();
          float floatValue2 =
              (float) this.instance.mouse.getY()
                  * this.instance.getWindow().getScaleFactor()
                  / this.instance.getWindow().getHeight()
                  * this.instance.getWindow().getScaledHeight();
          float amount = ShulkerPreview.getAmount();
          ShulkerPreviewModule shulkerPreviewModule = this;
          float x = this.clamp(amount);
          float primaryAmount = ShulkerPreview.getPrimaryAmount();
          shulkerPreviewModule = this;
          float y = this.clampForInstance(primaryAmount);
          int item = ShulkerPreview.getItem(itemStack);
          int intValue = item >> 16 & 0xFF;
          int intValue2 = item >> 8 & 0xFF;
          int intValue3 = item & 0xFF;
          int count =
              GlStateSnapshot.computeCount(
                  Math.max(8, intValue / 6),
                  Math.max(8, intValue2 / 6),
                  Math.max(8, intValue3 / 6),
                  230);
          int count2 =
              GlStateSnapshot.computeCount(
                  Math.min(255, intValue + 60),
                  Math.min(255, intValue2 + 60),
                  Math.min(255, intValue3 + 60),
                  180);
          int count3 =
              GlStateSnapshot.computeCount(
                  Math.min(255, intValue + 30),
                  Math.min(255, intValue2 + 30),
                  Math.min(255, intValue3 + 30),
                  100);
          Render2D.getBatchedBlurRenderer(drawContext);
          Render2D.applyRender2DWithAmountAmountAmount(
              x, y, 178.0F, 70.0F, 5.0F, 14.0F, 1.0F, count);
          Render2D.applyRender2DWithAmountAmountAmount(x, y, 178.0F, 70.0F, 5.0F, count);
          Render2D.applyRender2D(x, y, 178.0F, 70.0F, 5.0F, 1.0F, count2);
          Render2D.applyRender2D(x + 1.0F, y + 1.0F, 176.0F, 68.0F, 4.0F, 0.5F, count3);
          ItemStack itemStack2 = null;
          for (int index = 0; index < list.size(); index++) {
            float floatValue3 = x + 8.0F + index % 9 * 18.0F;
            float floatValue4 = y + 8.0F + index / 9 * 18.0F;
            boolean flag =
                floatValue >= floatValue3 - 1.0F
                    && floatValue < floatValue3 + 17.0F
                    && floatValue2 >= floatValue4 - 1.0F
                    && floatValue2 < floatValue4 + 17.0F;
            if (flag) {
              Render2D.applyRender2DWithAmountAmountAmount(
                  floatValue3 - 2.0F,
                  floatValue4 - 2.0F,
                  20.0F,
                  20.0F,
                  3.0F,
                  GlStateSnapshot.computeCount(255, 255, 255, 50));
              Render2D.applyRender2D(
                  floatValue3 - 2.0F,
                  floatValue4 - 2.0F,
                  20.0F,
                  20.0F,
                  3.0F,
                  0.75F,
                  GlStateSnapshot.computeCount(255, 255, 255, 120));
              if (!list.get(index).isEmpty()) {
                itemStack2 = list.get(index);
              }
            }
          }
          Render2D.flush();
          ItemRenderer itemRenderer = ItemRenderer.getItemRenderer();
          itemRenderer.beginFrame(drawContext);
          for (int index2 = 0; index2 < list.size(); index2++) {
            ItemStack stack = list.get(index2);
            if (!stack.isEmpty()) {
              float x2 = x + 8.0F + index2 % 9 * 18.0F;
              float y2 = y + 8.0F + index2 / 9 * 18.0F;
              itemRenderer.enqueue(new ItemCommand(stack, x2, y2, 16.0F));
            }
          }
          for (int index3 = 0; index3 < list.size(); index3++) {
            ItemStack stack2 = list.get(index3);
            if (!stack2.isEmpty() && stack2.getCount() > 1) {
              int x3 = Math.round(x + 8.0F + index3 % 9 * 18.0F);
              int y3 = Math.round(y + 8.0F + index3 / 9 * 18.0F);
              drawContext.drawStackOverlay(this.instance.textRenderer, stack2, x3, y3);
            }
          }
          if (itemStack2 != null && ShulkerPreview.canWindow()) {
            var tooltip =
                itemStack2.getTooltip(
                    TooltipContext.create(this.instance.world),
                    this.instance.player,
                    this.instance.options.advancedItemTooltips
                        ? TooltipType.ADVANCED
                        : TooltipType.BASIC);
            var tooltipData = itemStack2.getTooltipData();
            drawContext.drawTooltip(
                this.instance.textRenderer,
                tooltip,
                tooltipData,
                (int) floatValue,
                (int) floatValue2);
          }
        }
      }
    }
  }
}
