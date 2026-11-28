package water.client.internal;

import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.client.gui.widget.TextFieldWidget;
import net.minecraft.text.MutableText;
import net.minecraft.text.Text;
import water.client.module.FeatureModule;

public final class AccountSwitcherScreen extends Screen {
  private ButtonWidget tertiaryButtonWidget;

  private ButtonWidget secondaryButtonWidget;

  private ButtonWidget primaryButtonWidget;

  private ButtonWidget buttonWidget;

  private AccountSwitcherScreen.AccountSelection accountSelection;

  private TextFieldWidget textFieldWidget;

  private final Screen screen;
  private final List<AccountSwitcherScreen.ServerAddress> serverAddresss = new ArrayList<>();

  public AccountSwitcherScreen(Screen screen2) {
    super(Text.literal("Account Switcher"));
    this.screen = screen2;
  }

  @Override
  protected void init() {
    super.init();
    MutableText message = Text.literal("Back");
    this.addDrawableChild(
        ButtonWidget.builder(
                message,
                buttonWidget2 -> {
                  if (this.client != null) {
                    this.client.setScreen(this.screen);
                  }
                })
            .dimensions(this.width / 2 - 100, this.height - 28, 200, 20)
            .build());
  }

  @Override
  public void close() {
    if (this.client != null) {
      this.client.setScreen(this.screen);
    }
  }

  @Override
  public void render(DrawContext context, int mouseX, int mouseY, float deltaTicks) {
    super.render(context, mouseX, mouseY, deltaTicks);
    context.drawCenteredTextWithShadow(this.textRenderer, this.title, this.width / 2, 20, 16777215);
    FeatureModule.ensureInitialized();
  }

  public static final class AccountSelection {}

  public record ServerAddress(String name, String address) {
    public String name() {
      return this.name;
    }

    public String address() {
      return this.address;
    }
  }
}
