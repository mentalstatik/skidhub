package com.drdonut.modules;

import java.util.ArrayList;
import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.sound.PositionedSoundInstance;
import net.minecraft.sound.SoundEvent;

public final class GuiSoundPlayer {

    private static GuiSoundSettings settings = new GuiSoundSettings();

    private static long lastHoverSoundAt;

    private static long lastSliderSoundAt;

    private GuiSoundPlayer() {
    }

    public static void init(GuiSoundSettings guiSoundSettings) {
        settings = guiSoundSettings;
    }

    private static void play(SoundEvent soundEvent, float pitch, float volume) {
        float masterVolume = settings.volume();
        if (!(masterVolume <= 0.01F)) {
            MinecraftClient.getInstance().getSoundManager().play(PositionedSoundInstance.ui(soundEvent, pitch, volume * masterVolume));
        }
    }

    public static void guiOpen() {
        if (settings.guiOpenCloseSounds.get()) {
            play(ClientSoundRegistry.guiOpenSound, 1.0F, 0.85F);
        }
    }

    public static void guiClose() {
        if (settings.guiOpenCloseSounds.get()) {
            play(ClientSoundRegistry.guiCloseSound, 1.0F, 0.75F);
        }
    }

    public static void hover() {
        if (settings.hoverSounds.get()) {
            long timestamp = System.nanoTime();
            if (timestamp - lastHoverSoundAt >= 45000000L) {
                lastHoverSoundAt = timestamp;
                play(ClientSoundRegistry.hoverSound, 0.95F + (float) (timestamp % 7L) * 0.015F, 0.5F);
            }
        }
    }

    public static void toggle(boolean enabled) {
        if (settings.clickSounds.get()) {
            play(enabled ? ClientSoundRegistry.toggleOnSound : ClientSoundRegistry.toggleOffSound, 1.0F, 0.8F);
        }
    }

    public static void checkbox(boolean enabled) {
        if (settings.clickSounds.get()) {
            play(enabled ? ClientSoundRegistry.toggleOnSound : ClientSoundRegistry.toggleOffSound, 1.25F, 0.55F);
        }
    }

    public static void select() {
        if (settings.clickSounds.get()) {
            play(ClientSoundRegistry.selectSound, 1.0F, 0.65F);
        }
    }

    public static void sliderTick(float fraction) {
        if (settings.clickSounds.get()) {
            long timestamp = System.nanoTime();
            if (timestamp - lastSliderSoundAt >= 60000000L) {
                lastSliderSoundAt = timestamp;
                play(ClientSoundRegistry.sliderSound, 0.85F + fraction * 0.55F, 0.5F);
            }
        }
    }

    public static void keybindListen() {
        if (settings.clickSounds.get()) {
            play(ClientSoundRegistry.keybindSound, 0.8F, 0.6F);
        }
    }

    public static void keybindSet() {
        if (settings.clickSounds.get()) {
            play(ClientSoundRegistry.keybindSound, 1.1F, 0.6F);
        }
    }

    public static void notification(boolean enabled) {
        if (settings.notificationSounds.get()) {
            play(enabled ? ClientSoundRegistry.notifyOnSound : ClientSoundRegistry.notifyOffSound, 1.0F, 0.7F);
        }
    }

    public static void panelCollapse() {
        if (settings.clickSounds.get()) {
            play(ClientSoundRegistry.selectSound, 0.8F, 0.5F);
        }
    }

    public static void playStartup() {
        ArrayList<SoundEvent> candidates = new ArrayList<>();
        if (settings.startup67Track.get()) {
            candidates.add(ClientSoundRegistry.startup67Sound);
        }
        if (settings.startupSadSongTrack.get()) {
            candidates.add(ClientSoundRegistry.startupSadSound);
        }
        if (settings.startupSongTrack.get()) {
            candidates.add(ClientSoundRegistry.startupSongSound);
        }
        if (settings.startupTikiPhonkTrack.get()) {
            candidates.add(ClientSoundRegistry.startupTikiSound);
        }
        if (!candidates.isEmpty()) {
            SoundEvent chosen = (SoundEvent) candidates.get(ThreadLocalRandom.current().nextInt(candidates.size()));
            play(chosen, 1.0F, 0.9F);
        }
    }
}
