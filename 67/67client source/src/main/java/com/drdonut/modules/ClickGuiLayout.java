package com.drdonut.modules;

import com.drdonut.module.Category;
import com.google.gson.JsonObject;
import java.nio.charset.StandardCharsets;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;

public class ClickGuiLayout {

    public static final String themesPanelKey;

    private final Map<String, ClickGuiPanelState> panelStates = new LinkedHashMap<>();

    private final Set<String> expandedModules = new HashSet<>();

    private boolean layoutInitialized;

    private boolean customized;

    private float lastScreenWidth = -1.0F;

    private float lastScreenHeight = -1.0F;

    private static final int layoutVersion;

    private static final float panelWidth;

    private static final float themesPanelGap;

    public void markCustomized() {
        this.customized = true;
    }

    public ClickGuiLayout() {
        float panelX = 16.0F;
        for (Category category : Category.values()) {
            this.panelStates.put(category.name(), new ClickGuiPanelState(panelX, 16.0F));
            panelX += 222.0F;
        }
        this.panelStates.put("__themes__", new ClickGuiPanelState(panelX, 320.0F));
    }

    public void ensureDefaultLayout(float screenWidth, float screenHeight) {
        if (!this.customized && (!this.layoutInitialized || screenWidth != this.lastScreenWidth || screenHeight != this.lastScreenHeight)) {
            this.layoutInitialized = true;
            this.lastScreenWidth = screenWidth;
            this.lastScreenHeight = screenHeight;
            String[] panelKeys = new String[] { Category.COMBAT.name(), Category.MISC.name(), Category.RENDER.name(), Category.VISUALS.name(), Category.CLIENT.name(), "__themes__" };
            String[] layoutKeys = panelKeys;
            float wideScreenThreshold = 1572.0F;
            if (screenWidth >= wideScreenThreshold) {
                float panelGap = (screenWidth - 1260.0F - 280.0F) / 8.0F;
                float panelX = panelGap;
                for (int panelIndex = 0; panelIndex < layoutKeys.length; panelIndex++) {
                    ClickGuiPanelState panelState = this.panel(layoutKeys[panelIndex]);
                    panelState.x = panelX;
                    panelState.y = 16.0F;
                    panelState.collapsed = false;
                    panelX += 210.0F + panelGap;
                    if (panelIndex == 2) {
                        panelX += 280.0F + panelGap;
                    }
                }
            } else {
                float gridCellWidth = 222.0F;
                int columns = Math.max(1, (int) ((screenWidth - 24.0F) / gridCellWidth));
                for (int panelIndex = 0; panelIndex < layoutKeys.length; panelIndex++) {
                    ClickGuiPanelState panelState = this.panel(layoutKeys[panelIndex]);
                    panelState.x = 12.0F + panelIndex % columns * gridCellWidth;
                    panelState.y = 58.0F + panelIndex / columns * (screenHeight * 0.44F);
                    panelState.collapsed = panelIndex / columns > 0;
                }
            }
        }
    }

    public ClickGuiPanelState panel(String key) {
        return this.panelStates.computeIfAbsent(key, panelKey -> new ClickGuiPanelState(16.0F, 16.0F));
    }

    public boolean isExpanded(String moduleName) {
        return this.expandedModules.contains(moduleName);
    }

    public void setExpanded(String moduleName, boolean enabled) {
        if (enabled) {
            this.expandedModules.add(moduleName);
        } else {
            this.expandedModules.remove(moduleName);
        }
    }

    public JsonObject toJson() {
        JsonObject root = new JsonObject();
        root.addProperty("v", 3);
        root.addProperty("custom", this.customized);
        for (Entry panelEntry : this.panelStates.entrySet()) {
            JsonObject panelJson = new JsonObject();
            panelJson.addProperty("x", ((ClickGuiPanelState) panelEntry.getValue()).x);
            panelJson.addProperty("y", ((ClickGuiPanelState) panelEntry.getValue()).y);
            panelJson.addProperty("collapsed", ((ClickGuiPanelState) panelEntry.getValue()).collapsed);
            root.add((String) panelEntry.getKey(), panelJson);
        }
        return root;
    }

    public void fromJson(JsonObject root) {
        if (root.has("v") && root.get("v").getAsInt() >= 3 && root.has("custom") && root.get("custom").getAsBoolean()) {
            this.layoutInitialized = true;
            this.customized = true;
            for (Entry panelEntry : this.panelStates.entrySet()) {
                JsonObject panelJson = root.getAsJsonObject((String) panelEntry.getKey());
                if (panelJson != null) {
                    if (panelJson.has("x")) {
                        ((ClickGuiPanelState) panelEntry.getValue()).x = panelJson.get("x").getAsFloat();
                    }
                    if (panelJson.has("y")) {
                        ((ClickGuiPanelState) panelEntry.getValue()).y = panelJson.get("y").getAsFloat();
                    }
                    if (panelJson.has("collapsed")) {
                        ((ClickGuiPanelState) panelEntry.getValue()).collapsed = panelJson.get("collapsed").getAsBoolean();
                    }
                }
            }
        }
    }

    static {
        themesPanelGap = 280.0F;
        panelWidth = 210.0F;
        layoutVersion = 3;
        themesPanelKey = "__themes__";
    }
}
