package com.nexonclient.gui;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.TimeUnit;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.sound.PositionedSoundInstance;
import net.minecraft.sound.SoundEvent;
import net.minecraft.util.Identifier;

public final class UiSounds {
   private static final SoundEvent CLICK = of("click");
   private static final SoundEvent HOVER = of("hover");
   private static final SoundEvent TOGGLE_ON = of("toggle_on");
   private static final SoundEvent TOGGLE_OFF = of("toggle_off");
   private static final SoundEvent NOTIFY = of("notify");
   private static final SoundEvent WHOOSH_IN = vanilla("ui.toast.in");
   private static final SoundEvent WHOOSH_OUT = vanilla("ui.toast.out");
   private static final SoundEvent CHIME = vanilla("block.amethyst_block.chime");
   private static final SoundEvent BELL = vanilla("block.note_block.bell");
   private static long lastHover;
   private static long lastPlay;
   private static long lastOpenClose;

   private static SoundEvent of(String name) {
      return SoundEvent.of(Identifier.of("nexonclient", "ui." + name));
   }

   private static SoundEvent vanilla(String name) {
      return SoundEvent.of(Identifier.ofVanilla(name));
   }

   private static void play(SoundEvent sound, float volume) {
      play(sound, 1.0F, volume);
   }

   private static void play(SoundEvent sound, float pitch, float volume) {
      if (UiSettings.sounds && !(UiSettings.soundVolume <= 0.0F)) {
         lastPlay = System.currentTimeMillis();

         try {
            MinecraftClient.getInstance().getSoundManager().play(PositionedSoundInstance.ui(sound, pitch, volume * UiSettings.soundVolume));
         } catch (Throwable var4) {
         }
      }
   }

   private static void later(long ms, SoundEvent sound, float pitch, float volume) {
      CompletableFuture.delayedExecutor(ms, TimeUnit.MILLISECONDS).execute(() -> MinecraftClient.getInstance().execute(() -> play(sound, pitch, volume)));
   }

   public static void click() {
      if (System.currentTimeMillis() - lastPlay >= 40L) {
         play(CLICK, 0.55F);
      }
   }

   public static void toggle(boolean on) {
      play(on ? TOGGLE_ON : TOGGLE_OFF, 0.6F);
   }

   public static void notification() {
      play(NOTIFY, 0.6F);
   }

   public static void open() {
      if (!spam()) {
         play(WHOOSH_IN, 1.25F, 0.35F);
         play(BELL, 1.19F, 0.16F);
         later(70L, BELL, 1.5F, 0.11F);
         later(140L, BELL, 1.78F, 0.07F);
         later(60L, CHIME, 1.6F, 0.22F);
         later(220L, CHIME, 1.9F, 0.08F);
      }
   }

   public static void close() {
      if (!spam()) {
         play(WHOOSH_OUT, 1.15F, 0.3F);
         play(BELL, 1.5F, 0.12F);
         later(80L, BELL, 1.19F, 0.08F);
         later(160L, BELL, 0.94F, 0.045F);
         later(40L, CHIME, 1.2F, 0.12F);
      }
   }

   private static boolean spam() {
      long now = System.currentTimeMillis();
      boolean tooSoon = now - lastOpenClose < 120L;
      lastOpenClose = now;
      return tooSoon;
   }

   public static void hover() {
      long now = System.currentTimeMillis();
      if (now - lastHover >= 45L) {
         lastHover = now;
         play(HOVER, 0.18F);
      }
   }
}
