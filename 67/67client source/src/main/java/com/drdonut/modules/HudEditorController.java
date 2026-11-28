package com.drdonut.modules;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.ChatScreen;

public final class HudEditorController {

    private static HudComponent draggedComponent;

    private static float dragOffsetX;

    private static float dragOffsetY;

    private HudEditorController() {
    }

    public static boolean isEditing() {
        return MinecraftClient.getInstance().currentScreen instanceof ChatScreen;
    }

    public static boolean isDragging() {
        return draggedComponent != null;
    }

    public static boolean tryStartDrag(ClientEntry clientEntry) {
        NanoVGRenderer renderer = NanoVGRenderer.get();
        float mouseX = NanoVGOverlayRenderer.uiMouseX();
        float mouseY = NanoVGOverlayRenderer.uiMouseY();
        for (HudComponentPlacement placement : clientEntry.editorLayout(renderer, NanoVGOverlayRenderer.uiWidth(), NanoVGOverlayRenderer.uiHeight())) {
            if (placement.contains(mouseX, mouseY)) {
                float scale = placement.component().getScale();
                if (placement.component().onEditClick((mouseX - placement.x()) / scale, (mouseY - placement.y()) / scale)) {
                    return true;
                }
                draggedComponent = placement.component();
                dragOffsetX = mouseX - placement.x();
                dragOffsetY = mouseY - placement.y();
                return true;
            }
        }
        return false;
    }

    public static boolean tryResize(ClientEntry clientEntry, double scrollDelta) {
        NanoVGRenderer renderer = NanoVGRenderer.get();
        float mouseX = NanoVGOverlayRenderer.uiMouseX();
        float mouseY = NanoVGOverlayRenderer.uiMouseY();
        for (HudComponentPlacement placement : clientEntry.editorLayout(renderer, NanoVGOverlayRenderer.uiWidth(), NanoVGOverlayRenderer.uiHeight())) {
            if (placement.contains(mouseX, mouseY)) {
                HudComponent component = placement.component();
                component.setScale(component.getScale() + (float) scrollDelta * 0.06F);
                return true;
            }
        }
        return false;
    }

    public static void updateDrag(NanoVGRenderer renderer) {
        if (draggedComponent != null) {
            float screenWidth = NanoVGOverlayRenderer.uiWidth();
            float screenHeight = NanoVGOverlayRenderer.uiHeight();
            float scale = draggedComponent.getScale();
            float scaledWidth = draggedComponent.measureWidth(renderer) * scale;
            float scaledHeight = draggedComponent.measureHeight(renderer) * scale;
            float maxDragX = Math.max(1.0F, screenWidth - scaledWidth);
            float maxDragY = Math.max(1.0F, screenHeight - scaledHeight);
            draggedComponent.setPosition((NanoVGOverlayRenderer.uiMouseX() - dragOffsetX) / maxDragX, (NanoVGOverlayRenderer.uiMouseY() - dragOffsetY) / maxDragY);
        }
    }

    public static void stopDrag() {
        draggedComponent = null;
    }

    public static HudComponent draggedComponent() {
        return draggedComponent;
    }
}
