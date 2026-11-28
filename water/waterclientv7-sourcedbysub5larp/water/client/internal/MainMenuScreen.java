package water.client.internal;

import dev.wateroffline.OfflineReflection;
import java.util.ArrayList;
import java.util.List;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.screen.multiplayer.MultiplayerScreen;
import net.minecraft.client.gui.screen.option.OptionsScreen;
import net.minecraft.client.gui.screen.world.SelectWorldScreen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.text.MutableText;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;

public final class MainMenuScreen extends Screen {
  private static final Identifier texturesMenuBackgroundIdentifier =
      Identifier.of("waterclient", "textures/menu/background.png");
  private long updatedAtNanos;
  private final List<ButtonWidget> buttonWidgets;

  public MainMenuScreen() {
    super(Text.literal("Water Client"));
    this.updatedAtNanos = System.nanoTime();
    this.buttonWidgets = new ArrayList<>();
  }

  @Override
  protected void init() {
    this.buttonWidgets.clear();
    this.updatedAtNanos = System.nanoTime();
    int x = this.width / 2 - 80;
    int y = this.height / 2;
    this.buttonWidgets.add(
        this.addDrawableChild(
            ButtonWidget.builder(
                    Text.translatable("menu.singleplayer"),
                    buttonWidget -> this.client.setScreen(new SelectWorldScreen(this)))
                .dimensions(x, y, 160, 20)
                .build()));
    ButtonWidget buttonWidget2 =
        this.addDrawableChild(
            ButtonWidget.builder(
                    Text.translatable("menu.multiplayer"),
                    buttonWidget3 -> this.client.setScreen(new MultiplayerScreen(this)))
                .dimensions(x, y + 26, 160, 20)
                .build());
    buttonWidget2.active = this.client.isMultiplayerEnabled();
    this.buttonWidgets.add(buttonWidget2);
    var buttonWidgets2 = this.buttonWidgets;
    MutableText message = Text.literal("Mods");
    buttonWidgets2.add(
        this.addDrawableChild(
            ButtonWidget.builder(
                    message,
                    buttonWidget4 -> {
                      this.setScreen();
                    })
                .dimensions(x, y + 52, 160, 20)
                .build()));
    this.addDrawableChild(
        ButtonWidget.builder(
                Text.literal("Accounts"),
                buttonWidget5 -> this.client.setScreen(new AccountSwitcherScreen(this)))
            .dimensions(12, this.height - 30, 76, 20)
            .build());
    this.addDrawableChild(
        ButtonWidget.builder(Text.literal("×"), buttonWidget6 -> this.client.scheduleStop())
            .dimensions(this.width / 2 - 15, this.height - 32, 30, 22)
            .build());
    this.addDrawableChild(
        ButtonWidget.builder(
                Text.translatable("menu.options"),
                buttonWidget7 ->
                    this.client.setScreen(new OptionsScreen(this, this.client.options)))
            .dimensions(this.width - 84, this.height - 30, 72, 20)
            .build());
  }

  private void setScreen() {
    try {
      Class type = OfflineReflection.forName("com.terraformersmc.modmenu.gui.ModsScreen");
      this.client.setScreen(
          (Screen)
              OfflineReflection.newInstance(
                  type.getConstructor(Screen.class), new Object[] {this}));
    } catch (ReflectiveOperationException failure) {
      this.client.setScreen(new MainMenuScreen.AccountMenu(this));
    }
  }

  public static void getMatrices(
      DrawContext drawContext, int endX, int endY, int intValue, int intValue2) {
    double doubleValue = System.nanoTime() / 1.0E9;
    float x =
        Math.max(endX / 848.0F, endY / 532.0F)
            * (1.045F + 0.003F * (float) Math.sin(doubleValue * 0.18));
    BlockSelectionController.getFeatureModuleArray();
    float x2 = (endX - 848.0F * x) / 2.0F + (intValue - endX / 2.0F) / Math.max(1, endX) * 8.0F;
    float y = (endY - 532.0F * x) / 2.0F + (intValue2 - endY / 2.0F) / Math.max(1, endY) * 6.0F;
    drawContext.getMatrices().pushMatrix();
    drawContext.getMatrices().translate(x2, y);
    drawContext.getMatrices().scale(x, x);
    drawContext.drawTexture(
        RenderPipelines.GUI_TEXTURED,
        texturesMenuBackgroundIdentifier,
        0,
        0,
        0.0F,
        0.0F,
        848,
        532,
        848,
        532);
    drawContext.getMatrices().popMatrix();
    drawContext.fillGradient(0, 0, endX, endY, 671682585, -804712423);
    Render2D.getBatchedBlurRenderer(drawContext);
    drawContext.getMatrices().pushMatrix();
    float x3 = 1.0F / GuiTransforms.getWindowForGuiTransforms();
    drawContext.getMatrices().scaleLocal(x3, x3);
    if (true) {
      Render2D.applyRender2D(
          new GlassCommand(
                  0.0F, 0.0F, endX, endY, 0.0F, 0.0F, 0.0F, 0.0F, -15722716, 0.6F, 4.0F, 0, 0.04F,
                  false, 0.0F, 0.0F, 0.0F, 0.0F)
              .withBlurRadius(12.799999F));
    }
    Render2D.flush();
    drawContext.getMatrices().popMatrix();
  }

  @Override
  public void render(DrawContext context, int mouseX, int mouseY, float deltaTicks) {
    context.fillGradient(0, 0, this.width, this.height, -15263457, -16184560);
    long longValue = System.nanoTime();
    float floatValue = (float) (longValue - this.updatedAtNanos) / 1.0E9F;
    BlockSelectionController.getFeatureModuleArray();
    int index = 0;
    while (true) {
      if (index >= this.buttonWidgets.size()) {
        super.render(context, mouseX, mouseY, deltaTicks);
        return;
      }
      float alpha = Math.clamp((floatValue - index * 0.08F) / 0.5F, 0.0F, 1.0F);
      this.buttonWidgets.get(index).setAlpha(alpha);
      this.buttonWidgets
          .get(index)
          .setY(this.height / 2 + index * 26 + Math.round((1.0F - alpha) * (1.0F - alpha) * 12.0F));
      index++;
    }
  }

  @Override
  public boolean shouldCloseOnEsc() {
    return false;
  }

  private static final class AccountMenu extends Screen {
    private final Screen screen;
    private int count;
    private final List<String> strings =
        FabricLoader.getInstance().getAllMods().stream()
            .map(
                modContainer ->
                    modContainer.getMetadata().getName()
                        + "  "
                        + modContainer.getMetadata().getVersion().getFriendlyString())
            .sorted()
            .toList();

    AccountMenu(Screen screen2) {
      super(Text.literal("Installed mods"));
      this.screen = screen2;
    }

    private int max() {
      return Math.max(1, (this.height - 100) / 15);
    }

    @Override
    protected void init() {
      MutableText message = Text.literal("<");
      this.addDrawableChild(
          ButtonWidget.builder(
                  message,
                  buttonWidget -> {
                    this.count = Math.max(0, this.count - 1);
                  })
              .dimensions(this.width / 2 - 110, this.height - 38, 35, 22)
              .build());
      this.addDrawableChild(
          ButtonWidget.builder(Text.translatable("gui.done"), buttonWidget2 -> this.close())
              .dimensions(this.width / 2 - 65, this.height - 38, 130, 22)
              .build());
      message = Text.literal(">");
      this.addDrawableChild(
          ButtonWidget.builder(
                  message,
                  buttonWidget3 -> {
                    int intValue = this.strings.size() - 1;
                    intValue /= this.max();
                    this.count = Math.min(intValue, this.count + 1);
                  })
              .dimensions(this.width / 2 + 75, this.height - 38, 35, 22)
              .build());
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float deltaTicks) {
      MainMenuScreen.getMatrices(context, this.width, this.height, mouseX, mouseY);
      BlockSelectionController.getFeatureModuleArray();
      context.drawCenteredTextWithShadow(this.textRenderer, this.title, this.width / 2, 24, -1);
      int index = 0;
      while (true) {
        if (index >= this.max()) {
          break;
        }
        int intValue = this.count * this.max() + index;
        if (intValue >= this.strings.size()) {
          break;
        }
        context.drawCenteredTextWithShadow(
            this.textRenderer,
            this.textRenderer.trimToWidth(
                this.strings.get(this.count * this.max() + index), this.width - 40),
            this.width / 2,
            52 + index * 15,
            -2103826);
        index++;
      }
      super.render(context, mouseX, mouseY, deltaTicks);
    }

    @Override
    public void close() {
      this.client.setScreen(this.screen);
    }
  }
}
