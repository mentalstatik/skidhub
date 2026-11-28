package com.drdonut.modules;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

public class ThemeManager {

    public static final int defaultAccentColor;

    private final List<ClientTheme> themes = new ArrayList<>();

    private ClientTheme currentTheme;

    public ThemeManager() {
        this.themes.add(new ClientTheme("Pink", -49508, false));
        this.themes.add(new ClientTheme("Purple", -5743361, false));
        this.themes.add(new ClientTheme("Blue", -11689985, false));
        this.themes.add(new ClientTheme("Red", -45715, false));
        this.themes.add(new ClientTheme("Emerald", -12654960, false));
        this.themes.add(new RainbowTheme());
        this.currentTheme = this.themes.getFirst();
    }

    public ClientTheme current() {
        return this.currentTheme;
    }

    public List<ClientTheme> getThemes() {
        return this.themes;
    }

    public void select(ClientTheme clientTheme) {
        if (this.themes.contains(clientTheme)) {
            this.currentTheme = clientTheme;
        }
    }

    public ClientTheme addCustom(int accentColor) {
        int index = 1;
        for (ClientTheme theme : this.themes) {
            if (theme.isCustom()) {
                index++;
            }
        }
        ClientTheme theme = new ClientTheme("Custom " + index, accentColor, true);
        this.themes.add(theme);
        return theme;
    }

    public void removeCustom(ClientTheme theme) {
        if (theme.isCustom() && this.themes.remove(theme) && this.currentTheme == theme) {
            this.currentTheme = this.themes.getFirst();
        }
    }

    public JsonObject toJson() {
        JsonObject json = new JsonObject();
        json.addProperty("current", this.currentTheme.getName());
        JsonArray jsonArray = new JsonArray();
        for (ClientTheme theme : this.themes) {
            if (theme.isCustom()) {
                JsonObject themeJson = new JsonObject();
                themeJson.addProperty("name", theme.getName());
                themeJson.addProperty("accent", theme.accent());
                jsonArray.add(themeJson);
            }
        }
        json.add("custom", jsonArray);
        return json;
    }

    public void fromJson(JsonObject json) {
        if (json != null) {
            this.themes.removeIf(ClientTheme::isCustom);
            if (json.has("custom")) {
                for (JsonElement element : json.getAsJsonArray("custom")) {
                    JsonObject themeJson = element.getAsJsonObject();
                    this.themes.add(new ClientTheme(themeJson.get("name").getAsString(), themeJson.get("accent").getAsInt(), true));
                }
            }
            if (json.has("current")) {
                String themeName = json.get("current").getAsString();
                for (ClientTheme theme : this.themes) {
                    if (theme.getName().equals(themeName)) {
                        this.currentTheme = theme;
                        break;
                    }
                }
            }
        }
    }

    static {
        defaultAccentColor = -49508;
    }
}
