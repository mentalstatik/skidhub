package dev.sober.mixin;

import dev.sober.SoberClient;
import dev.sober.gui.HomeScreen;
import dev.sober.gui.MenuScreen;
import dev.sober.gui.MultiplayerGridScreen;
import dev.sober.gui.ScreenStyle;
import dev.sober.gui.SoberScreen;
import dev.sober.gui.VanillaPlusScreen;
import dev.sober.modules.MainMenu;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.screen.TitleScreen;
import net.minecraft.client.gui.screen.multiplayer.MultiplayerScreen;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(MinecraftClient.class)
public class MinecraftClientMixin {
   @Inject(method = "setScreen", at = @At("HEAD"), cancellable = true, require = 0)
   private void sober$customMenu(Screen screen, CallbackInfo ci) {
      try {
         MinecraftClient client = ((MinecraftClient)(Object)this);
         boolean title = screen instanceof TitleScreen || screen == null && client.world == null;
         if (!title || !MenuScreen.enabled()) {
            return;
         }

         MainMenu settings = SoberClient.MODULES.get(MainMenu.class);
         MainMenu.Style style = settings == null ? MainMenu.Style.Sober : settings.style.get();
         Screen menu = (Screen)(style == MainMenu.Style.Sober
            ? new SoberScreen()
            : (style == MainMenu.Style.VanillaPlus ? new VanillaPlusScreen() : (style == MainMenu.Style.Home ? new HomeScreen() : new MenuScreen())));
         ci.cancel();
         client.setScreen(menu);
      } catch (RuntimeException e) {
         SoberClient.LOG.error("Custom menu failed", e);
      }
   }

   @Inject(method = "setScreen", at = @At("HEAD"), cancellable = true, require = 0)
   private void sober$multiplayer(Screen screen, CallbackInfo ci) {
      if (screen != null && screen.getClass() == MultiplayerScreen.class && ScreenStyle.screens() && ScreenStyle.home()) {
         try {
            Screen grid = MultiplayerGridScreen.replace((MultiplayerScreen)screen);
            ci.cancel();
            ((MinecraftClient)(Object)this).setScreen(grid);
         } catch (RuntimeException e) {
            SoberClient.LOG.error("Custom multiplayer screen failed", e);
         }
      }
   }
}
