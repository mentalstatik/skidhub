package water.client.mixin;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.screen.ingame.HandledScreen;
import net.minecraft.client.gui.screen.ingame.InventoryScreen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.screen.PlayerScreenHandler;
import net.minecraft.text.Text;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import water.client.internal.InventoryArranger;
import water.client.internal.InventoryManagerScreen;

@org.spongepowered.asm.mixin.Mixin(InventoryScreen.class)
public abstract class InventoryScreenMixin extends HandledScreen<PlayerScreenHandler> {
  @Unique private ButtonWidget waterclient_setsButton;
  @Unique private ButtonWidget waterclient_arrangeButton;

  protected InventoryScreenMixin(
      PlayerScreenHandler handler, PlayerInventory inventory, Text title) {
    super(handler, inventory, title);
  }

  @Inject(method = "init", at = @At("TAIL"), require = 0)
  private void waterclient_addManagerButtons(CallbackInfo callbackInfo) {
    if (this.waterclient_setsButton != null) {
      this.remove(this.waterclient_setsButton);
    }
    if (this.waterclient_arrangeButton != null) {
      this.remove(this.waterclient_arrangeButton);
    }
    int x = this.x - 90 - 4;
    this.waterclient_setsButton =
        this.addDrawableChild(
            ButtonWidget.builder(
                    Text.literal("Sets"),
                    buttonWidget ->
                        MinecraftClient.getInstance().setScreen(new InventoryManagerScreen()))
                .dimensions(x, this.y, 90, 20)
                .build());
    this.waterclient_arrangeButton =
        this.addDrawableChild(
            ButtonWidget.builder(
                    Text.literal(InventoryArranger.isEnabled() ? "Arranging…" : "Arrange"),
                    buttonWidget2 -> triggerArrange())
                .dimensions(x, this.y + 23, 90, 20)
                .build());
  }

  @Inject(method = "render", at = @At("TAIL"), require = 0)
  private void waterclient_tickArranger(
      DrawContext drawContext,
      int intValue,
      int intValue2,
      float floatValue,
      CallbackInfo callbackInfo) {
    if (InventoryArranger.isEnabled()) {
      InventoryArranger.initialize();
    }
  }

  private static void triggerArrange() {
    Screen currentScreen = MinecraftClient.getInstance().currentScreen;
    if (currentScreen instanceof HandledScreen) {
      InventoryArranger.resetEnabled();
    }
  }
}
