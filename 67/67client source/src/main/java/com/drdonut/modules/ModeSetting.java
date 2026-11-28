package com.drdonut.modules;

import com.google.gson.JsonElement;
import com.google.gson.JsonPrimitive;
import java.util.List;

public class ModeSetting extends Setting<String> {

    private final List<String> modes;

    public ModeSetting(String name, String description, String defaultMode, String... modes) {
        super(name, description, defaultMode);
        this.modes = List.of(modes);
        if (!this.modes.contains(defaultMode)) {
            throw new IllegalArgumentException("Default mode '" + defaultMode + "' not in modes for " + name);
        }
    }

    public List<String> getModes() {
        return this.modes;
    }

    public boolean is(String mode) {
        return this.get().equals(mode);
    }

    public void cycle() {
        int count = (this.modes.indexOf(this.get()) + 1) % this.modes.size();
        this.set(this.modes.get(count));
    }

    @Override
    public JsonElement toJson() {
        return new JsonPrimitive(this.value);
    }

    @Override
    public void fromJson(JsonElement json) {
        if (json != null && json.isJsonPrimitive() && this.modes.contains(json.getAsString())) {
            this.value = json.getAsString();
        }
    }
}
