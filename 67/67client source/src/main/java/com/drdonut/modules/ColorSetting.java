package com.drdonut.modules;

import com.google.gson.JsonElement;
import com.google.gson.JsonPrimitive;
import java.nio.charset.StandardCharsets;

public class ColorSetting extends Setting<Integer> {

    public ColorSetting(String name, String description, int defaultColor) {
        super(name, description, defaultColor);
    }

    public int red() {
        return this.get() >> 16 & 0xFF;
    }

    public int green() {
        return this.get() >> 8 & 0xFF;
    }

    public int blue() {
        return this.get() & 0xFF;
    }

    public int alpha() {
        return this.get() >>> 24 & 0xFF;
    }

    public void setRed(int red) {
        this.set(this.get() & -16711681 | (red & 0xFF) << 16);
    }

    public void setGreen(int green) {
        this.set(this.get() & -65281 | (green & 0xFF) << 8);
    }

    public void setBlue(int blue) {
        this.set(this.get() & -256 | blue & 0xFF);
    }

    public String hex() {
        return String.format("#%06X", this.get() & 16777215);
    }

    @Override
    public JsonElement toJson() {
        return new JsonPrimitive(this.value);
    }

    @Override
    public void fromJson(JsonElement json) {
        if (json != null && json.isJsonPrimitive() && json.getAsJsonPrimitive().isNumber()) {
            this.value = json.getAsInt();
        }
    }
}
