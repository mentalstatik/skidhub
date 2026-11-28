package water.client.internal;

import java.util.function.Consumer;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.widget.ButtonWidget;

public class AccountButton extends ButtonWidget {
  public AccountButton(int x, String string, Consumer<ButtonWidget> consumer) {
    super(
        x,
        8,
        20,
        20,
        net.minecraft.text.Text.literal(string),
        consumer::accept,
        DEFAULT_NARRATION_SUPPLIER);
  }

  @Override
  public void drawIcon(DrawContext drawContext, int intValue, int intValue2, float floatValue) {}
}
