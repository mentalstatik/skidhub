package com.drdonut.modules;

import com.drdonut.SixSevenClient;
import java.nio.charset.StandardCharsets;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gl.Framebuffer;
import net.minecraft.client.gui.screen.ChatScreen;
import net.minecraft.client.texture.GlTexture;
import org.lwjgl.opengl.GL33C;

public final class NanoVGOverlayRenderer {

    private static ClientEntry hudComponents;

    private static NotificationsHud notificationHudComponent;

    private static int overlayFramebuffer;

    private static boolean overlayDisabled;

    private NanoVGOverlayRenderer() {
    }

    public static void init(ClientEntry clientEntry, NotificationsHud notificationsHud) {
        hudComponents = clientEntry;
        notificationHudComponent = notificationsHud;
    }

    public static float uiScale() {
        MinecraftClient client = MinecraftClient.getInstance();
        return Math.max(1.0F, client.getWindow().getFramebufferHeight() / 1080.0F);
    }

    public static void render() {
        try {
            CustomGlintTextures.tick();
        } catch (Throwable exception) {
        }
        if (!overlayDisabled && hudComponents != null) {
            MinecraftClient client = MinecraftClient.getInstance();
            Framebuffer framebuffer = client.getFramebuffer();
            if (framebuffer != null && framebuffer.getColorAttachment() instanceof GlTexture glTexture) {
                boolean nvgScreen = client.currentScreen instanceof NanoVgRenderable;
                boolean chatScreen = client.currentScreen instanceof ChatScreen;
                boolean tracersVisible = TracerRenderer.shouldRender(client);
                boolean hudVisible = !client.options.hudHidden && client.world != null && !nvgScreen;
                boolean worldVisible = client.world != null && !client.options.hudHidden;
                MotionBlur motionBlur = SixSevenClient.modules() != null ? SixSevenClient.modules().motionBlur : null;
                boolean motionBlurVisible = motionBlur != null && motionBlur.isEnabled() && client.world != null && !nvgScreen;
                if (nvgScreen || hudVisible || worldVisible || motionBlurVisible || tracersVisible) {
                    try {
                        GLStateSnapshot stateSnapshot = GLStateSnapshot.capture();
                        try {
                            if (bindOverlayFbo(glTexture, framebuffer.textureWidth, framebuffer.textureHeight)) {
                                NanoVGRenderer nanoVGRenderer = NanoVGRenderer.get();
                                if (motionBlurVisible) {
                                    MotionBlurRenderer.render(nanoVGRenderer, framebuffer.textureWidth, framebuffer.textureHeight, motionBlur);
                                }
                                nanoVGRenderer.setFontMode(SixSevenClient.modules().clickGui.font.get());
                                if (!nanoVGRenderer.hasFont()) {
                                    return;
                                }
                                float scale = uiScale();
                                float uiWidth = framebuffer.textureWidth / scale;
                                float uiHeight = framebuffer.textureHeight / scale;
                                nanoVGRenderer.beginFrame(framebuffer.textureWidth, framebuffer.textureHeight, 1.0F);
                                nanoVGRenderer.save();
                                nanoVGRenderer.scale(scale);
                                if (tracersVisible) {
                                    TracerRenderer.render(nanoVGRenderer, client, uiWidth, uiHeight);
                                }
                                if (hudVisible) {
                                    if (chatScreen && HudEditorController.isDragging()) {
                                        HudEditorController.updateDrag(nanoVGRenderer);
                                    }
                                    CustomCrosshair customCrosshair = SixSevenClient.modules().customCrosshair;
                                    if (customCrosshair.isEnabled() && client.currentScreen == null) {
                                        customCrosshair.render(nanoVGRenderer, uiWidth / 2.0F, uiHeight / 2.0F);
                                    }
                                    if (client.currentScreen == null) {
                                        NameTagsRenderer.render(nanoVGRenderer);
                                    }
                                    hudComponents.render(nanoVGRenderer, uiWidth, uiHeight);
                                    ClusterEsp clusterEsp = SixSevenClient.modules().clusterEsp;
                                    if (clusterEsp != null && clusterEsp.isEnabled()) {
                                        ClusterEspRenderer.renderHud(nanoVGRenderer, clusterEsp);
                                    }
                                    if (chatScreen) {
                                        renderChatEditOverlay(nanoVGRenderer, uiWidth, uiHeight);
                                    }
                                }
                                if (worldVisible) {
                                    notificationHudComponent.renderToasts(nanoVGRenderer, uiWidth, uiHeight);
                                }
                                if (nvgScreen) {
                                    ((NanoVgRenderable) client.currentScreen).renderNvg(nanoVGRenderer, uiMouseX(), uiMouseY(), uiWidth, uiHeight);
                                }
                                nanoVGRenderer.restore();
                                nanoVGRenderer.endFrame();
                                return;
                            }
                        } finally {
                            stateSnapshot.restore();
                        }
                        return;
                    } catch (Throwable renderError) {
                        overlayDisabled = true;
                        SixSevenClient.LOGGER.error("67Client overlay renderer crashed; disabling overlay", renderError);
                    }
                }
            }
        }
    }

    private static void renderChatEditOverlay(NanoVGRenderer renderer, float uiWidth, float uiHeight) {
        ClientTheme clientTheme = SixSevenClient.themes().current();
        float mouseX = uiMouseX();
        float mouseY = uiMouseY();
        String text = "Drag to move  ·  scroll to resize";
        renderer.text(text, (uiWidth - renderer.textWidth(text, 14.0F)) / 2.0F, 22.0F, 14.0F, ArgbColorMath.withAlpha(clientTheme.textMuted(), 0.9F));
        for (HudComponentPlacement hudComponentPlacement : hudComponents.editorLayout(renderer, uiWidth, uiHeight)) {
            boolean hidden = !hudComponentPlacement.component().visible();
            boolean hovered = hudComponentPlacement.contains(mouseX, mouseY) || hudComponentPlacement.component() == HudEditorController.draggedComponent();
            if (hidden) {
                renderer.save();
                renderer.alpha(0.35F);
                hudComponents.renderPlacement(renderer, hudComponentPlacement);
                renderer.restore();
            }
            int highlightColor = hovered ? clientTheme.accentBright() : ArgbColorMath.withAlpha(clientTheme.accent(), 0.5F);
            renderer.rectOutline(hudComponentPlacement.x() - 3.0F, hudComponentPlacement.y() - 3.0F, hudComponentPlacement.w() + 6.0F, hudComponentPlacement.h() + 6.0F, 6.0F, hovered ? 1.6F : 1.0F, highlightColor);
            renderer.rect(hudComponentPlacement.x() + hudComponentPlacement.w() - 2.0F, hudComponentPlacement.y() + hudComponentPlacement.h() - 2.0F, 6.0F, 6.0F, 2.0F, highlightColor);
            if (hovered) {
                String percentLabel = Math.round(hudComponentPlacement.component().getScale() * 100.0F) + "%";
                renderer.text(percentLabel, hudComponentPlacement.x() + hudComponentPlacement.w() + 6.0F, hudComponentPlacement.y() + hudComponentPlacement.h() / 2.0F, 11.0F, clientTheme.accentBright());
            }
        }
    }

    private static boolean bindOverlayFbo(GlTexture texture, int width, int height) {
        if (overlayFramebuffer == -1) {
            overlayFramebuffer = GL33C.glGenFramebuffers();
        }
        GL33C.glBindFramebuffer(36160, overlayFramebuffer);
        GL33C.glFramebufferTexture2D(36160, 36064, 3553, texture.getGlId(), 0);
        if (GL33C.glCheckFramebufferStatus(36160) != 36053) {
            return false;
        }
        GL33C.glViewport(0, 0, width, height);
        GL33C.glDisable(3089);
        return true;
    }

    public static float uiMouseX() {
        MinecraftClient client = MinecraftClient.getInstance();
        return (float) (client.mouse.getX() * client.getWindow().getFramebufferWidth() / Math.max(1, client.getWindow().getWidth())) / uiScale();
    }

    public static float uiMouseY() {
        MinecraftClient client = MinecraftClient.getInstance();
        return (float) (client.mouse.getY() * client.getWindow().getFramebufferHeight() / Math.max(1, client.getWindow().getHeight())) / uiScale();
    }

    public static float guiToUi(double guiX) {
        MinecraftClient client = MinecraftClient.getInstance();
        float scaled = (float) (guiX * client.getWindow().getScaleFactor());
        return scaled / uiScale();
    }

    public static float uiWidth() {
        MinecraftClient client = MinecraftClient.getInstance();
        return client.getWindow().getFramebufferWidth() / uiScale();
    }

    public static float uiHeight() {
        MinecraftClient client = MinecraftClient.getInstance();
        return client.getWindow().getFramebufferHeight() / uiScale();
    }

    static {
        overlayFramebuffer = -1;
    }
}
