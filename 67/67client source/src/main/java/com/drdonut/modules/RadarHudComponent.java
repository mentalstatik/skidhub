package com.drdonut.modules;

import java.nio.charset.StandardCharsets;
import java.util.function.BooleanSupplier;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.client.network.ClientPlayerEntity;

public class RadarHudComponent extends HudComponent {

    private static final float RADAR_SIZE;

    private final HudRenderer hudRenderer;

    private final SusChunkFinder susChunkFinder;

    private final ThemeManager themes;

    public RadarHudComponent(HudRenderer hudRenderer, SusChunkFinder susChunkFinder, ThemeManager themeManager, BooleanSupplier booleanSupplier) {
        super("radar", 0.006F, 0.45F, booleanSupplier);
        this.hudRenderer = hudRenderer;
        this.susChunkFinder = susChunkFinder;
        this.themes = themeManager;
    }

    @Override
    public float measureWidth(NanoVGRenderer renderer) {
        return 110.0F;
    }

    @Override
    public float measureHeight(NanoVGRenderer renderer) {
        return 110.0F;
    }

    @Override
    public void render(NanoVGRenderer renderer, float mouseX, float mouseY, float width, float height) {
        ClientTheme theme = this.themes.current();
        ClientPlayerEntity player = MinecraftClient.getInstance().player;
        if (player != null) {
            float radius = width / 2.0F;
            float centerX = mouseX + radius;
            float centerY = mouseY + radius;
            float backgroundAlpha = 0.55F;
            renderer.circle(centerX, centerY, radius, ArgbColorMath.withAlpha(-15856621, backgroundAlpha));
            renderer.circleOutline(centerX, centerY, radius * 0.5F, 1.0F, ArgbColorMath.withAlpha(theme.accent(), 0.22F));
            int axisColor = ArgbColorMath.withAlpha(theme.accent(), 0.18F);
            renderer.line(centerX - radius, centerY, centerX + radius, centerY, 1.0F, axisColor);
            renderer.line(centerX, centerY - radius, centerX, centerY + radius, 1.0F, axisColor);
            float yaw = player.getYaw();
            float yawRad = (float) Math.toRadians(yaw + 90.0F);
            String[] labels = new String[] { "N", "E", "S", "W" };
            float[][] directionVectors = new float[][] { { 0.0F, -1.0F }, { 1.0F, 0.0F }, { 0.0F, 1.0F }, { -1.0F, 0.0F } };
            for (int directionIndex = 0; directionIndex < 4; directionIndex++) {
                float dirX = screenX(directionVectors[directionIndex][0], directionVectors[directionIndex][1], yawRad);
                float dirY = screenY(directionVectors[directionIndex][0], directionVectors[directionIndex][1], yawRad);
                float labelX = centerX + dirX * (radius - 9.0F);
                float labelY = centerY + dirY * (radius - 9.0F);
                boolean isNorth = directionIndex == 0;
                renderer.text(labels[directionIndex], labelX - renderer.textWidth(labels[directionIndex], 11.0F) / 2.0F, labelY, 11.0F, isNorth ? theme.accentBright() : theme.textMuted());
            }
            float range = this.hudRenderer.radarRange.getFloat();
            if (this.susChunkFinder.isEnabled() && this.susChunkFinder.showOnRadar.get()) {
                int threshold = this.susChunkFinder.scanner.threshold();
                for (SuspiciousZone suspiciousZone : this.susChunkFinder.scanner.zones()) {
                    this.drawZoneBlip(renderer, theme, centerX, centerY, radius, range, yawRad, (float) (suspiciousZone.centroidX() - player.getX()), (float) (suspiciousZone.centroidZ() - player.getZ()), strength(suspiciousZone.maxScore(), threshold));
                }
            }
            renderer.circleGlow(centerX, centerY, 3.0F, 4.0F, ArgbColorMath.withAlpha(theme.accent(), 0.6F));
            renderer.circle(centerX, centerY, 3.0F, theme.accentBright());
            float headSize = Math.max(10.0F, radius * 0.17F);
            for (AbstractClientPlayerEntity otherPlayer : MinecraftClient.getInstance().world.getPlayers()) {
                if (otherPlayer != player) {
                    float relX = (float) (otherPlayer.getX() - player.getX());
                    float relZ = (float) (otherPlayer.getZ() - player.getZ());
                    float distance = (float) Math.sqrt(relX * relX + relZ * relZ);
                    if (!(distance > range)) {
                        float distanceRatio = distance / range;
                        float blipX = centerX + screenX(relX, relZ, yawRad) / Math.max(distance, 0.001F) * distanceRatio * (radius - headSize / 2.0F - 3.0F);
                        float blipY = centerY + screenY(relX, relZ, yawRad) / Math.max(distance, 0.001F) * distanceRatio * (radius - headSize / 2.0F - 3.0F);
                        if (this.hudRenderer.radarHeads.get()) {
                            int textureId = NanoVGImageManager.wrapGlTexture(otherPlayer.getSkin().comp_1626().comp_3627(), 64, 64);
                            if (textureId > 0) {
                                float iconX = blipX - headSize / 2.0F;
                                float iconY = blipY - headSize / 2.0F;
                                NanoVGImageManager.drawSubImage(renderer, textureId, 64.0F, 64.0F, 8.0F, 8.0F, 16.0F, 16.0F, iconX, iconY, headSize, headSize, 1.0F);
                                NanoVGImageManager.drawSubImage(renderer, textureId, 64.0F, 64.0F, 40.0F, 8.0F, 48.0F, 16.0F, iconX, iconY, headSize, headSize, 1.0F);
                                renderer.rectOutline(iconX - 1.0F, iconY - 1.0F, headSize + 2.0F, headSize + 2.0F, 3.0F, 1.0F, ArgbColorMath.withAlpha(-1, 0.35F));
                                continue;
                            }
                        }
                        renderer.circleGlow(blipX, blipY, 2.5F, 3.0F, ArgbColorMath.withAlpha(-1, 0.4F));
                        renderer.circle(blipX, blipY, 2.5F, -1);
                    }
                }
            }
        }
    }

    private static float strength(double score, int threshold) {
        return threshold <= 0 ? 1.0F : Math.clamp((float) ((score - threshold) / (threshold * 2.0)), 0.0F, 1.0F);
    }

    private void drawZoneBlip(NanoVGRenderer renderer, ClientTheme theme, float centerX, float centerY, float radius, float range, float yawRad, float relX, float relZ, float strength) {
        float distance = (float) Math.sqrt(relX * relX + relZ * relZ);
        if (!(distance < 0.5F)) {
            boolean outOfRange = distance > range;
            float distanceRatio = Math.min(distance / range, 1.0F);
            float baseSize = outOfRange ? 6.0F : 9.0F;
            float blipX = centerX + screenX(relX, relZ, yawRad) / distance * distanceRatio * (radius - baseSize);
            float blipY = centerY + screenY(relX, relZ, yawRad) / distance * distanceRatio * (radius - baseSize);
            double time = System.nanoTime() % 1000000000000L / 1.0E9;
            float pulse = (float) (0.5 + 0.5 * Math.sin(time * Math.PI * 2.0 / 1.8));
            float markerSize = (outOfRange ? 2.4F : 3.0F + 1.5F * strength) * (1.0F + 0.1F * pulse);
            float alphaScale = (0.72F + 0.28F * strength) * (0.88F + 0.12F * pulse);
            int markerColor = theme.accent();
            renderer.glow(blipX - markerSize, blipY - markerSize, markerSize * 2.0F, markerSize * 2.0F, markerSize * 0.6F, 3.5F + 2.5F * pulse, ArgbColorMath.withAlpha(markerColor, (0.3F + 0.25F * strength) * alphaScale));
            renderer.rect(blipX - markerSize, blipY - markerSize, markerSize * 2.0F, markerSize * 2.0F, markerSize * 0.6F, ArgbColorMath.withAlpha(markerColor, alphaScale));
            renderer.rectOutline(blipX - markerSize, blipY - markerSize, markerSize * 2.0F, markerSize * 2.0F, markerSize * 0.6F, 1.0F, ArgbColorMath.withAlpha(theme.accentBright(), 0.55F * alphaScale));
            if (outOfRange && distance <= range * 2.5F) {
                String distanceLabel = (int) distance + "m";
                float labelWidth = renderer.textWidth(distanceLabel, 8.5F);
                float labelX = blipX + (centerX - blipX) * 0.24F;
                float labelY = blipY + (centerY - blipY) * 0.24F;
                renderer.rect(labelX - labelWidth / 2.0F - 3.0F, labelY - 5.5F, labelWidth + 6.0F, 11.0F, 5.5F, ArgbColorMath.withAlpha(-15856621, 0.72F));
                renderer.text(distanceLabel, labelX - labelWidth / 2.0F, labelY, 8.5F, ArgbColorMath.withAlpha(theme.accentBright(), 0.95F));
            }
        }
    }

    private static float screenX(float dx, float dz, float yawRad) {
        return (float) (-dx * Math.sin(yawRad) + dz * Math.cos(yawRad));
    }

    private static float screenY(float dx, float dz, float yawRad) {
        return (float) (-(dx * Math.cos(yawRad) + dz * Math.sin(yawRad)));
    }

    static {
        RADAR_SIZE = 110.0F;
    }
}
