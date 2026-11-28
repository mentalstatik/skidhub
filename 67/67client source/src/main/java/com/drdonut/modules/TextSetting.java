package com.drdonut.modules;

import com.google.gson.JsonElement;
import com.google.gson.JsonPrimitive;
import java.nio.charset.StandardCharsets;

public class TextSetting extends Setting<String> {

    private final int maxLength;

    private final String placeholder;

    public TextSetting(String name, String description, String defaultValue) {
        this(name, description, defaultValue, 32, "");
    }

    public TextSetting(String name, String description, String defaultValue, int maxLength, String placeholder) {
        super(name, description, defaultValue);
        this.maxLength = maxLength;
        this.placeholder = placeholder;
    }

    public int getMaxLength() {
        return this.maxLength;
    }

    public String getPlaceholder() {
        return this.placeholder;
    }

    @Override
    public JsonElement toJson() {
        return new JsonPrimitive(this.value);
    }

    @Override
    public void fromJson(JsonElement json) {
        if (json != null && json.isJsonPrimitive()) {
            String raw = json.getAsString();
            this.value = raw.length() > this.maxLength ? raw.substring(0, this.maxLength) : raw;
        }
    }
}
