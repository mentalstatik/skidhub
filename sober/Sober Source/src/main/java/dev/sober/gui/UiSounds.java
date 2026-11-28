package dev.sober.gui;

import dev.sober.SoberClient;
import dev.sober.modules.ClickGui;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.sound.PositionedSoundInstance;
import net.minecraft.client.sound.SoundInstance;
import net.minecraft.client.sound.SoundInstance.AttenuationType;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.Identifier;

public final class UiSounds {
   private static long lastHover;
   private static int burst;
   private static long lastPlayed;

   private UiSounds() {
   }

   private static ClickGui gui() {
      return SoberClient.MODULES.get(ClickGui.class);
   }

   public static boolean playedWithin(long millis) {
      return System.currentTimeMillis() - lastPlayed < millis;
   }

   private static boolean silk() {
      return gui().soundPack.get() == ClickGui.SoundPack.Silk;
   }

   private static boolean pulse() {
      return gui().soundPack.get() == ClickGui.SoundPack.Pulse || glide();
   }

   private static boolean glide() {
      return gui().soundPack.get() == ClickGui.SoundPack.Glide;
   }

   private static void play(SoundEvent sound, float pitch, float volume) {
      MinecraftClient mc = MinecraftClient.getInstance();
      float master = gui().volume.get().intValue() / 100.0F;
      if (!(master <= 0.0F) && mc.getSoundManager() != null) {
         mc.getSoundManager().play(PositionedSoundInstance.master(sound, pitch, volume * master));
      }
   }

   private static void silk(String name, float pitch, float volume) {
      MinecraftClient mc = MinecraftClient.getInstance();
      float master = gui().volume.get().intValue() / 100.0F;
      if (!(master <= 0.0F) && mc.getSoundManager() != null) {
         Identifier id = Identifier.of("sober", "ui." + name);
         mc.getSoundManager()
            .play(
               new PositionedSoundInstance(
                  id, SoundCategory.UI, volume * master, pitch, SoundInstance.createRandom(), false, 0, AttenuationType.NONE, 0.0, 0.0, 0.0, true
               )
            );
      }
   }

   private static float jitter(float amount) {
      return 1.0F + (float)(Math.random() * amount * 2.0 - amount);
   }

   public static void open() {
      if (gui().openSound.get()) {
         if (glide()) {
            silk("glide_open", 1.0F, 0.45F);
         } else if (pulse()) {
            silk("pulse_open", 1.0F, 0.3F);
         } else if (silk()) {
            silk("silk_open", 1.0F, 0.55F);
         } else {
            play(SoundEvents.BLOCK_AMETHYST_BLOCK_CHIME, 1.35F, 0.8F);
         }
      }
   }

   public static void close() {
      if (gui().openSound.get()) {
         if (glide()) {
            silk("glide_close", 1.0F, 0.45F);
         } else if (pulse()) {
            silk("pulse_close", 1.0F, 0.3F);
         } else if (silk()) {
            silk("silk_close", 1.0F, 0.45F);
         } else {
            play(SoundEvents.BLOCK_AMETHYST_BLOCK_CHIME, 0.95F, 0.6F);
         }
      }
   }

   public static void hover() {
      long now = System.currentTimeMillis();
      if (gui().hoverSound.get()) {
         if (now - lastHover > 400L) {
            burst = 0;
         }

         if (now - lastHover >= 90L && burst < 4) {
            lastHover = now;
            burst++;
            hoverSound();
         } else {
            lastHover = now;
         }
      }
   }

   public static void previewHover() {
      Screen screen = MinecraftClient.getInstance().currentScreen;
      if (screen instanceof ModuleMenu) {
         lastHover = System.currentTimeMillis();
         hoverSound();
      }
   }

   private static void hoverSound() {
      float jitter = (float)(Math.random() * 0.08 - 0.04);
      switch ((ClickGui.HoverStyle)gui().hoverStyle.get()) {
         case Glide:
            silk("glide_hover", jitter(0.02F), 0.2F);
            break;
         case Silk:
            silk("silk_hover", jitter(0.03F), 0.35F);
            break;
         case Bubble:
            play(SoundEvents.UI_HUD_BUBBLE_POP, 1.45F + jitter, 0.45F);
            break;
         case Crystal:
            play(SoundEvents.BLOCK_AMETHYST_BLOCK_HIT, 1.7F + jitter, 0.3F);
            break;
         case Wood:
            play(SoundEvents.BLOCK_BAMBOO_WOOD_BUTTON_CLICK_ON, 1.75F + jitter, 0.22F);
            break;
         case Tick:
            play((SoundEvent)SoundEvents.BLOCK_NOTE_BLOCK_HAT.value(), 1.8F + jitter, 0.18F);
            break;
         case Classic:
            play((SoundEvent)SoundEvents.UI_BUTTON_CLICK.value(), 1.9F + jitter * 1.5F, 0.2F);
      }
   }

   public static void key(float volume) {
      if (glide()) {
         silk("glide_type", jitter(0.02F), 0.22F * volume + 0.1F);
      } else if (!silk() && !pulse()) {
         float pitch = 1.9F + (float)(Math.random() * 0.12 - 0.06);
         play((SoundEvent)SoundEvents.UI_BUTTON_CLICK.value(), pitch, 0.2F * volume);
      } else {
         silk("silk_type", jitter(0.025F), 0.5F * volume + 0.15F);
      }
   }

   public static void click() {
      lastPlayed = System.currentTimeMillis();
      if (gui().clickSound.get()) {
         if (glide()) {
            silk("glide_click", 1.0F, 0.4F);
         } else if (pulse()) {
            silk("pulse_swish", 1.0F, 1.0F);
         } else if (silk()) {
            silk("silk_nav", 1.0F, 0.55F);
         } else {
            play((SoundEvent)SoundEvents.UI_BUTTON_CLICK.value(), 1.6F, 0.25F);
         }
      }
   }

   public static void select() {
      lastPlayed = System.currentTimeMillis();
      if (gui().clickSound.get()) {
         if (glide()) {
            silk("glide_click", 1.19F, 0.4F);
         } else if (pulse()) {
            silk("pulse_swish", 1.06F, 1.0F);
         } else if (silk()) {
            silk("silk_select", 1.0F, 0.5F);
         } else {
            play((SoundEvent)SoundEvents.UI_BUTTON_CLICK.value(), 1.75F, 0.25F);
         }
      }
   }

   public static void keybind(boolean on) {
      lastPlayed = System.currentTimeMillis();
      if (gui().hoverSound.get()) {
         if (glide()) {
            silk("glide_click", on ? 1.12F : 0.94F, 0.35F);
         } else if (pulse()) {
            silk("pulse_swish", on ? 1.05F : 0.95F, 0.9F);
         } else if (silk()) {
            silk("silk_select", on ? 1.06F : 0.94F, 0.45F);
         } else {
            play((SoundEvent)SoundEvents.UI_BUTTON_CLICK.value(), on ? 1.9F : 1.75F, 0.2F);
         }
      }
   }

   public static void moduleToggle(boolean on) {
      lastPlayed = System.currentTimeMillis();
      if (gui().moduleSound.get()) {
         if (glide()) {
            silk(on ? "glide_on" : "glide_off", 1.0F, 0.6F);
         } else if (pulse()) {
            silk(on ? "pulse_on" : "pulse_off", 1.0F, 0.6F);
         } else if (silk()) {
            silk(on ? "silk_on" : "silk_off", 1.0F, 0.5F);
         } else {
            play((SoundEvent)SoundEvents.BLOCK_NOTE_BLOCK_PLING.value(), on ? 1.7F : 1.2F, 0.3F);
         }
      }
   }

   public static void intro() {
      play(SoundEvents.BLOCK_BEACON_ACTIVATE, 1.5F, 0.7F);
   }

   public static void reveal() {
      play(SoundEvents.BLOCK_AMETHYST_BLOCK_CHIME, 1.2F, 0.9F);
   }

   public static void toggle(boolean on) {
      lastPlayed = System.currentTimeMillis();
      if (gui().clickSound.get()) {
         if (glide()) {
            silk(on ? "glide_check_on" : "glide_check_off", 1.0F, 0.45F);
         } else if (pulse()) {
            silk("pulse_check", on ? 1.04F : 0.94F, 0.6F);
         } else if (silk()) {
            silk(on ? "silk_on" : "silk_off", 1.0F, 0.5F);
         } else {
            play((SoundEvent)SoundEvents.BLOCK_NOTE_BLOCK_PLING.value(), on ? 1.7F : 1.2F, 0.3F);
         }
      }
   }
}
