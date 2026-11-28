package com.drdonut.modules;

import com.drdonut.SixSevenClient;
import com.drdonut.module.Category;
import com.drdonut.module.Module;
import java.nio.charset.StandardCharsets;
import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.sound.PositionedSoundInstance;
import net.minecraft.sound.SoundEvent;

public class CreamyKeys extends Module {

    public final BoolSetting keyboard = this.addSetting(new BoolSetting("Keyboard", "Play a distinct creamy sound for every physical key", true));

    public final NumberSetting keyboardVolume = this.addSetting(new NumberSetting("Keyboard Volume", "Volume of keyboard presses", 70.0, 0.0, 100.0, 5.0, "%"));

    public final BoolSetting mouse = this.addSetting(new BoolSetting("Mouse", "Play distinct left, right and middle mouse clicks", true));

    public final NumberSetting mouseVolume = this.addSetting(new NumberSetting("Mouse Volume", "Volume of mouse-button clicks", 65.0, 0.0, 100.0, 5.0, "%"));

    public final BoolSetting scrollWheel = this.addSetting(new BoolSetting("Scroll Wheel", "Play a soft notch while scrolling up or down", true));

    public final NumberSetting scrollVolume = this.addSetting(new NumberSetting("Scroll Volume", "Volume of scroll-wheel notches", 50.0, 0.0, 100.0, 5.0, "%"));

    public final NumberSetting pitch = this.addSetting(new NumberSetting("Pitch", "Lower for a deeper board, higher for a brighter board", 100.0, 88.0, 112.0, 1.0, "%"));

    public final NumberSetting naturalVariation = this.addSetting(new NumberSetting("Natural Variation", "Tiny pitch differences without losing each key's identity", 2.0, 0.0, 8.0, 1.0, "%"));

    private double scrollAccumulator;

    private long lastScrollSoundNanos;

    public CreamyKeys() {
        super("Creamy Keys", "Per-key creamy keyboard, mouse and scroll sounds", Category.CLIENT);
        this.keyboardVolume.visibleWhen(this.keyboard::get);
        this.mouseVolume.visibleWhen(this.mouse::get);
        this.scrollVolume.visibleWhen(this.scrollWheel::get);
    }

    public void onKeyboardPress(int keyCode) {
        if (this.isEnabled() && this.keyboard.get()) {
            float keyPitch = deterministicPitch(keyCode);
            SoundEvent soundEvent;
            if (keyCode >= 65 && keyCode <= 90) {
                soundEvent = ClientSoundRegistry.creamyKeySounds[keyCode - 65];
            } else if (keyCode >= 48 && keyCode <= 57) {
                soundEvent = ClientSoundRegistry.creamyKeySounds[26 + keyCode - 48];
            } else if (keyCode == 32) {
                soundEvent = ClientSoundRegistry.creamySpaceSound;
                keyPitch = 1.0F;
            } else if (keyCode == 257 || keyCode == 335) {
                soundEvent = ClientSoundRegistry.creamyEnterSound;
                keyPitch = 1.0F;
            } else if (keyCode == 259 || keyCode == 261) {
                soundEvent = ClientSoundRegistry.creamyBackspaceSound;
                keyPitch = 1.0F;
            } else if (isModifier(keyCode)) {
                soundEvent = ClientSoundRegistry.creamyModifierSound;
                keyPitch = 1.0F;
            } else {
                int fallbackIndex = Math.floorMod(keyCode * 17, ClientSoundRegistry.creamyKeySounds.length);
                soundEvent = ClientSoundRegistry.creamyKeySounds[fallbackIndex];
            }
            this.play(soundEvent, this.keyboardVolume, keyPitch, true);
        }
    }

    public void onMousePress(int button) {
        if (this.isEnabled() && this.mouse.get()) {
            SoundEvent soundEvent = switch(button) {
                case 1 ->
                    ClientSoundRegistry.mouseRightSound;
                case 2 ->
                    ClientSoundRegistry.mouseMiddleSound;
                default ->
                    ClientSoundRegistry.mouseLeftSound;
            };
            this.play(soundEvent, this.mouseVolume, deterministicPitch(button + 700), false);
        }
    }

    public void onMouseScroll(double scrollDelta) {
        if (this.isEnabled() && this.scrollWheel.get() && Double.isFinite(scrollDelta) && scrollDelta != 0.0) {
            this.scrollAccumulator += scrollDelta;
            if (!(Math.abs(this.scrollAccumulator) < 0.75)) {
                boolean scrollingUp = this.scrollAccumulator > 0.0;
                this.scrollAccumulator = this.scrollAccumulator - Math.copySign(Math.max(1.0, Math.floor(Math.abs(this.scrollAccumulator))), this.scrollAccumulator);
                long timestamp = System.nanoTime();
                if (timestamp - this.lastScrollSoundNanos >= 9000000L) {
                    this.lastScrollSoundNanos = timestamp;
                    this.play(scrollingUp ? ClientSoundRegistry.scrollUpSound : ClientSoundRegistry.scrollDownSound, this.scrollVolume, 1.0F, false);
                }
            }
        }
    }

    @Override
    protected void onDisable() {
        this.scrollAccumulator = 0.0;
        this.lastScrollSoundNanos = 0L;
    }

    private void play(SoundEvent soundEvent, NumberSetting volumeSetting, float pitchFactor, boolean applyVariation) {
        float masterVolume = SixSevenClient.sounds() == null ? 1.0F : SixSevenClient.sounds().volume();
        float volume = volumeSetting.getFloat() / 100.0F * masterVolume;
        if (!(volume <= 0.001F)) {
            float variation = 1.0F;
            if (applyVariation) {
                float variationAmount = this.naturalVariation.getFloat() / 100.0F;
                if (variationAmount > 0.0F) {
                    variation += ThreadLocalRandom.current().nextFloat(-variationAmount, variationAmount);
                }
            }
            float finalPitch = Math.clamp(this.pitch.getFloat() / 100.0F * pitchFactor * variation, 0.5F, 2.0F);
            MinecraftClient.getInstance().getSoundManager().play(PositionedSoundInstance.ui(soundEvent, finalPitch, volume));
        }
    }

    private static float deterministicPitch(int keyCode) {
        return 0.988F + Math.floorMod(keyCode * 13, 7) * 0.004F;
    }

    private static boolean isModifier(int keyCode) {
        return keyCode == 340 || keyCode == 344 || keyCode == 341 || keyCode == 345 || keyCode == 342 || keyCode == 346 || keyCode == 343 || keyCode == 347 || keyCode == 280 || keyCode == 258 || keyCode == 256;
    }
}
