package water.client.internal;

import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.tooltip.TooltipComponent;
import net.minecraft.item.ItemStack;

public class ShulkerTooltipComponent implements TooltipComponent {
  private final ShulkerTooltipData shulkerTooltipData;

  public ShulkerTooltipComponent(ShulkerTooltipData shulkerTooltipData2) {
    this.shulkerTooltipData = shulkerTooltipData2;
  }

  @Override
  public int getHeight(TextRenderer textRenderer) {
    return 58;
  }

  @Override
  public int getWidth(TextRenderer textRenderer) {
    return 162;
  }

  @Override
  public void drawItems(
      TextRenderer textRenderer,
      int intValue,
      int intValue2,
      int intValue3,
      int intValue4,
      DrawContext drawContext) {
    ShulkerTooltipData.ensureInitialized();
    if (this.shulkerTooltipData != null) {
      if (this.shulkerTooltipData.items() != null) {
        var list = this.shulkerTooltipData.items();
        for (int index = 0; index < list.size() && index < 27; index++) {
          ItemStack item = list.get(index);
          int x1 = intValue + index % 9 * 18;
          int y1 = intValue2 + index / 9 * 18;
          drawContext.fill(x1, y1, x1 + 18, y1 + 18, 1140850688);
          drawContext.fill(x1, y1, x1 + 17, y1 + 1, 587202559);
          drawContext.fill(x1, y1, x1 + 1, y1 + 17, 587202559);
          if (!item.isEmpty()) {
            drawContext.drawItem(item, x1 + 1, y1 + 1);
            drawContext.drawStackOverlay(textRenderer, item, x1 + 1, y1 + 1);
          }
        }
        return;
      }
    }
  }
}
