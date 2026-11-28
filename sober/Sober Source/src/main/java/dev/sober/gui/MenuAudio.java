package dev.sober.gui;

import dev.sober.SoberClient;
import dev.sober.modules.MainMenu;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.sound.PositionedSoundInstance;
import net.minecraft.client.sound.SoundInstance;
import net.minecraft.client.sound.SoundInstance.AttenuationType;
import net.minecraft.sound.SoundCategory;
import net.minecraft.util.Identifier;

public final class MenuAudio {
   private static final Identifier THEME = Identifier.of("sober", "menu_theme");
   private static SoundInstance current;
   private static boolean pending = true;

   private MenuAudio() {
   }

   public static void menuShown() {
      if (pending) {
         pending = false;
         MainMenu menu = SoberClient.MODULES.get(MainMenu.class);
         if (menu != null && menu.audio.get()) {
            MinecraftClient client = MinecraftClient.getInstance();
            if (client.getSoundManager() != null) {
               client.getMusicTracker().stop();
               current = new PositionedSoundInstance(
                  THEME,
                  SoundCategory.UI,
                  menu.audioVolume.get().intValue() / 100.0F,
                  1.0F,
                  SoundInstance.createRandom(),
                  false,
                  0,
                  AttenuationType.NONE,
                  0.0,
                  0.0,
                  0.0,
                  true
               );
               client.getSoundManager().play(current);
            }
         }
      }
   }

   public static boolean playing() {
      if (current == null) {
         return false;
      }

      if (MinecraftClient.getInstance().getSoundManager().isPlaying(current)) {
         return true;
      }

      current = null;
      return false;
   }

   public static void stop() {
      if (current != null) {
         MinecraftClient.getInstance().getSoundManager().stop(current);
      }

      current = null;
   }

   public static void tick(MinecraftClient client) {
      if (client.world != null) {
         pending = false;
         if (current != null) {
            stop();
         }
      }
   }
}
