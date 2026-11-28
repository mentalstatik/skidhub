package com.drdonut.modules;

import java.nio.charset.StandardCharsets;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.sound.SoundEvent;
import net.minecraft.util.Identifier;

public final class ClientSoundRegistry {

    public static final SoundEvent guiOpenSound;

    public static final SoundEvent guiCloseSound;

    public static final SoundEvent hoverSound;

    public static final SoundEvent toggleOnSound;

    public static final SoundEvent toggleOffSound;

    public static final SoundEvent sliderSound;

    public static final SoundEvent selectSound;

    public static final SoundEvent keybindSound;

    public static final SoundEvent notifyOnSound;

    public static final SoundEvent notifyOffSound;

    public static final SoundEvent[] creamyKeySounds;

    public static final SoundEvent creamySpaceSound;

    public static final SoundEvent creamyEnterSound;

    public static final SoundEvent creamyBackspaceSound;

    public static final SoundEvent creamyModifierSound;

    public static final SoundEvent mouseLeftSound;

    public static final SoundEvent mouseRightSound;

    public static final SoundEvent mouseMiddleSound;

    public static final SoundEvent scrollUpSound;

    public static final SoundEvent scrollDownSound;

    public static final SoundEvent startupSadSound;

    public static final SoundEvent startupSongSound;

    public static final SoundEvent startupTikiSound;

    public static final SoundEvent startup67Sound;

    private ClientSoundRegistry() {
    }

    private static SoundEvent register(String path) {
        Identifier id = Identifier.of("sixsevenclient", path);
        return (SoundEvent) Registry.register(Registries.SOUND_EVENT, id, SoundEvent.of(id));
    }

    private static SoundEvent[] registerSeries(String prefix, int count) {
        SoundEvent[] sounds = new SoundEvent[count];
        for (int index = 0; index < count; index++) {
            sounds[index] = register(prefix + String.format("%02d", index + 1));
        }
        return sounds;
    }

    public static void bootstrap() {
    }

    static {
        guiOpenSound = register("ui.gui_open");
        guiCloseSound = register("ui.gui_close");
        hoverSound = register("ui.hover");
        toggleOnSound = register("ui.toggle_on");
        toggleOffSound = register("ui.toggle_off");
        sliderSound = register("ui.slider");
        selectSound = register("ui.select");
        keybindSound = register("ui.keybind");
        notifyOnSound = register("ui.notify_on");
        notifyOffSound = register("ui.notify_off");
        creamyKeySounds = registerSeries("creamy_keys.key_", 36);
        creamySpaceSound = register("creamy_keys.space");
        creamyEnterSound = register("creamy_keys.enter");
        creamyBackspaceSound = register("creamy_keys.backspace");
        creamyModifierSound = register("creamy_keys.modifier");
        mouseLeftSound = register("creamy_keys.mouse_left");
        mouseRightSound = register("creamy_keys.mouse_right");
        mouseMiddleSound = register("creamy_keys.mouse_middle");
        scrollUpSound = register("creamy_keys.scroll_up");
        scrollDownSound = register("creamy_keys.scroll_down");
        startupSadSound = register("startup.sad");
        startupSongSound = register("startup.song");
        startupTikiSound = register("startup.tiki");
        startup67Sound = register("startup.67");
    }
}
