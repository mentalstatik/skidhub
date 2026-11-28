package com.drdonut.modules;

import com.google.gson.JsonObject;
import java.util.List;

public class GuiSoundSettings {

    public final NumberSetting masterVolume = new NumberSetting("Master Volume", "Volume for all client sounds", 60.0, 0.0, 100.0, 5.0, "%");

    public final BoolSetting guiOpenCloseSounds = new BoolSetting("GUI Open/Close", "Whoosh when the menu opens and closes", true);

    public final BoolSetting hoverSounds = new BoolSetting("Hover", "Soft ticks when hovering elements", true);

    public final BoolSetting clickSounds = new BoolSetting("Clicks & Toggles", "Pops for toggles, sliders and keybinds", true);

    public final BoolSetting notificationSounds = new BoolSetting("Notifications", "Chimes with toggle toasts", true);

    public final BoolSetting startup67Track = new BoolSetting("67", "Startup track candidate", true);

    public final BoolSetting startupSadSongTrack = new BoolSetting("67 Sad Song", "Startup track candidate", false);

    public final BoolSetting startupSongTrack = new BoolSetting("67 Song", "Startup track candidate", false);

    public final BoolSetting startupTikiPhonkTrack = new BoolSetting("67 Tiki Phonk", "Startup track candidate", false);

    private final List<Setting<?>> settings = List.of(this.masterVolume, this.guiOpenCloseSounds, this.hoverSounds, this.clickSounds, this.notificationSounds, this.startup67Track, this.startupSadSongTrack, this.startupSongTrack, this.startupTikiPhonkTrack);

    public List<Setting<?>> all() {
        return this.settings;
    }

    public float volume() {
        return this.masterVolume.getFloat() / 100.0F;
    }

    public JsonObject toJson() {
        JsonObject json = new JsonObject();
        for (Setting setting : this.settings) {
            json.add(setting.getName(), setting.toJson());
        }
        return json;
    }

    public void fromJson(JsonObject json) {
        for (Setting setting : this.settings) {
            if (json.has(setting.getName())) {
                setting.fromJson(json.get(setting.getName()));
            }
        }
    }
}
