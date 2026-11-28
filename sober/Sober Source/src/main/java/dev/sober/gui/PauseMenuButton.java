package dev.sober.gui;

import dev.sober.SoberClient;
import dev.sober.modules.ClickGui;
import java.util.List;
import net.fabricmc.fabric.api.client.screen.v1.ScreenEvents;
import net.fabricmc.fabric.api.client.screen.v1.Screens;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.GameMenuScreen;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.tooltip.Tooltip;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.client.gui.widget.ClickableWidget;
import net.minecraft.client.gui.widget.ButtonWidget.PressAction;
import net.minecraft.text.Text;
import net.minecraft.text.TranslatableTextContent;

public final class PauseMenuButton {
   private PauseMenuButton() {
   }

   public static void register() {
      ScreenEvents.AFTER_INIT.register(PauseMenuButton::addButton);
   }

   private static void addButton(MinecraftClient client, Screen screen, int width, int height) {
      if (screen instanceof GameMenuScreen menu && menu.shouldShowMenu()) {
         try {
            List<ClickableWidget> buttons = Screens.getButtons(screen);

            for (ClickableWidget widget : buttons) {
               if (widget.getMessage().getContent() instanceof TranslatableTextContent text && text.getKey().equals("menu.returnToGame")) {
                  ButtonWidget button = new PauseMenuButton.LogoButton(
                     widget.getX() + widget.getWidth() + 4, widget.getY(), 20, widget.getHeight(), pressed -> open(client)
                  );
                  button.setTooltip(Tooltip.of(Text.literal("SoberClient Menu")));
                  buttons.add(button);
                  return;
               }
            }
         } catch (RuntimeException e) {
            SoberClient.LOG.warn("Could not add the Sober button to the pause menu", e);
         }
      }
   }

   private static void open(MinecraftClient client) {
      ClickGui gui = SoberClient.MODULES.get(ClickGui.class);
      if (gui != null) {
         client.setScreen(MenuKit.menu());
         UiSounds.open();
      }
   }

   private static final class LogoButton extends ButtonWidget {
      LogoButton(int x, int y, int width, int height, PressAction action) {
         super(x, y, width, height, net.minecraft.text.Text.literal("SoberClient"), action, DEFAULT_NARRATION_SUPPLIER);
      }

      protected void drawIcon(DrawContext context, int mouseX, int mouseY, float deltaTicks) {
         this.drawButton(context);
         int size = Math.min(this.getWidth(), this.getHeight()) - 4;
         Smooth.logo(context, this.getX() + (this.getWidth() - size) / 2, this.getY() + (this.getHeight() - size) / 2, size, -1);
      }
   }
}
