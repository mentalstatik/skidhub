package com.nexonclient.mixin;

import com.nexonclient.gui.NexonIntroScreen;
import com.nexonclient.gui.UiSettings;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.screen.TitleScreen;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

@Mixin({MinecraftClient.class})
public class TitleScreenSwapMixin {
   @Unique
   private static boolean nexonclient$introShown;

   @ModifyVariable(
      method = {"setScreen(Lnet/minecraft/client/gui/screen/Screen;)V"},
      at = {@At("HEAD")},
      argsOnly = true
   )
   private Screen nexonclient$useNexonTitleScreen(Screen screen) {
      if (screen instanceof TitleScreen && !nexonclient$introShown) {
         nexonclient$introShown = true;
         UiSettings.ensureLoaded();
         return (Screen)(UiSettings.startupIntro ? new NexonIntroScreen(screen) : screen);
      } else {
         return screen;
      }
   }
}
