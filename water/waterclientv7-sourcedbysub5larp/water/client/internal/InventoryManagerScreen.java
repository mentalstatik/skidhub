package water.client.internal;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.text.Text;

public class InventoryManagerScreen extends Screen {
  private static final String elementCodec = "Inventory Manager";

  public InventoryManagerScreen() {
    super(Text.literal(elementCodec));
  }

  @Override
  public void render(DrawContext context, int mouseX, int mouseY, float deltaTicks) {
    super.render(context, mouseX, mouseY, deltaTicks);
    context.drawCenteredTextWithShadow(this.textRenderer, this.title, this.width / 2, 20, 16777215);
  }
}
