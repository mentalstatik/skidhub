package com.drdonut.modules;

import com.drdonut.module.ModuleManager;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.network.PlayerListEntry;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;

public class ClientEntry {

    private final List<HudComponent> components = new ArrayList<>();

    private final HudRenderer hudRenderer;

    public ClientEntry(ModuleManager moduleManager, ThemeManager themeManager, SpotifyBridge spotifyBridge, NotificationsHud notificationsHud) {
        HudRenderer hudRenderer = moduleManager.hud;
        this.hudRenderer = hudRenderer;
        this.components.add(new WatermarkHudComponent(themeManager, () -> hudRenderer.isEnabled() && hudRenderer.watermark.get()));
        this.components.add(new ModuleRegistry(moduleManager, hudRenderer, themeManager, () -> hudRenderer.isEnabled() && hudRenderer.arrayList.get()));
        this.components.add(new TextHudComponent("fps", themeManager, "FPS", () -> Integer.toString(MinecraftClient.getInstance().getCurrentFps()), 0.006F, 0.985F, () -> hudRenderer.isEnabled() && hudRenderer.fps.get()));
        this.components.add(new TextHudComponent("ping", themeManager, "Ping", ClientEntry::pingString, 0.055F, 0.985F, () -> hudRenderer.isEnabled() && hudRenderer.ping.get()));
        this.components.add(new TextHudComponent("coords", themeManager, "XYZ", ClientEntry::coordsString, 0.115F, 0.985F, () -> hudRenderer.isEnabled() && hudRenderer.coordinates.get()));
        this.components.add(new TextHudComponent("direction", themeManager, "Facing", ClientEntry::directionString, 0.24F, 0.985F, () -> hudRenderer.isEnabled() && hudRenderer.direction.get()));
        this.components.add(new TextHudComponent("tps", themeManager, "TPS", () -> String.format("%.1f", ServerTpsTracker.get()), 0.33F, 0.985F, () -> hudRenderer.isEnabled() && hudRenderer.tps.get()));
        this.components.add(new TextHudComponent("cps", themeManager, "CPS", () -> CpsTracker.get(0) + " | " + CpsTracker.get(1), 0.4F, 0.985F, () -> hudRenderer.isEnabled() && hudRenderer.cps.get()));
        this.components.add(new ArmorHudComponent(themeManager, () -> hudRenderer.isEnabled() && hudRenderer.armor.get()));
        this.components.add(new PotionEffectsHudComponent(themeManager, () -> hudRenderer.isEnabled() && hudRenderer.potions.get()));
        this.components.add(new KeystrokesHud(themeManager, () -> hudRenderer.isEnabled() && hudRenderer.keystrokes.get()));
        this.components.add(new RadarHudComponent(hudRenderer, moduleManager.susChunkFinder, themeManager, () -> hudRenderer.isEnabled() && hudRenderer.radar.get()));
        this.components.add(new RegionMapHudComponent(moduleManager.regionMap, themeManager));
        this.components.add(new StaffListHud(moduleManager.staffList, themeManager));
        this.components.add(new SpotifyHud(moduleManager.spotify, spotifyBridge, themeManager));
        this.components.add(notificationsHud);
    }

    private static String coordsString() {
        ClientPlayerEntity client = MinecraftClient.getInstance().player;
        if (client == null) {
            return "0, 0, 0";
        }
        BlockPos pos = client.getBlockPos();
        return pos.getX() + ", " + pos.getY() + ", " + pos.getZ();
    }

    private static String pingString() {
        MinecraftClient client = MinecraftClient.getInstance();
        if (client.player != null && client.getNetworkHandler() != null) {
            PlayerListEntry entry = client.getNetworkHandler().getPlayerListEntry(client.player.getUuid());
            return entry == null ? "0ms" : entry.getLatency() + "ms";
        } else {
            return "0ms";
        }
    }

    private static String directionString() {
        ClientPlayerEntity client = MinecraftClient.getInstance().player;
        if (client == null) {
            return "N";
        }
        Direction direction = client.getHorizontalFacing();
        return switch(direction) {
            case field_11043 ->
                "N  -Z";
            case field_11035 ->
                "S  +Z";
            case field_11039 ->
                "W  -X";
            case field_11034 ->
                "E  +X";
            default ->
                direction.getId().toUpperCase();
        };
    }

    public List<HudComponent> getComponents() {
        return this.components;
    }

    public List<HudComponentPlacement> layout(NanoVGRenderer renderer, float width, float height, boolean enabled) {
        ArrayList<HudComponentPlacement> placements = new ArrayList<>();
        for (HudComponent component : this.components) {
            if (enabled || component.visible()) {
                float gridX = component.getScale();
                float gridY = component.measureWidth(renderer) * gridX;
                float gridWidth = component.measureHeight(renderer) * gridX;
                float gridHeight = component.getFx() * (width - gridY);
                float positionY = component.getFy() * (height - gridWidth);
                placements.add(new HudComponentPlacement(component, gridHeight, positionY, gridY, gridWidth));
            }
        }
        return placements;
    }

    public List<HudComponentPlacement> editorLayout(NanoVGRenderer renderer, float width, float height) {
        return this.layout(renderer, width, height, this.hudRenderer.showHiddenInEditor.get());
    }

    public void render(NanoVGRenderer renderer, float mouseX, float mouseY) {
        for (HudComponentPlacement placement : this.layout(renderer, mouseX, mouseY, false)) {
            this.renderPlacement(renderer, placement);
        }
    }

    public void renderPlacement(NanoVGRenderer renderer, HudComponentPlacement placement) {
        float scale = placement.component().getScale();
        renderer.save();
        renderer.translate(Math.round(placement.x()), Math.round(placement.y()));
        renderer.scale(scale);
        placement.component().render(renderer, 0.0F, 0.0F, placement.w() / scale, placement.h() / scale);
        renderer.restore();
    }

    public JsonObject toJson() {
        JsonObject json = new JsonObject();
        for (HudComponent component : this.components) {
            JsonObject componentJson = new JsonObject();
            componentJson.addProperty("fx", component.getFx());
            componentJson.addProperty("fy", component.getFy());
            componentJson.addProperty("scale", component.getScale());
            json.add(component.getId(), componentJson);
        }
        return json;
    }

    public void fromJson(JsonObject json) {
        for (HudComponent component : this.components) {
            JsonObject componentJson = json.getAsJsonObject(component.getId());
            if (componentJson != null && componentJson.has("fx") && componentJson.has("fy")) {
                component.setPosition(componentJson.get("fx").getAsFloat(), componentJson.get("fy").getAsFloat());
                if (componentJson.has("scale")) {
                    component.setScale(componentJson.get("scale").getAsFloat());
                }
            }
        }
    }
}
