package com.drdonut.modules;

import com.drdonut.mixin.AbstractContainerScreenAccessor;
import java.nio.charset.StandardCharsets;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.ingame.HandledScreen;
import net.minecraft.text.MutableText;
import net.minecraft.text.Text;

public class GambleRiggerOverlay {

    private static final int PANEL_PADDING;

    private static final int SLOT_SIZE;

    private static final int GRID_TOP_PADDING;

    private static final int TITLE_HEIGHT;

    private static final int RESTORE_BUTTON_HEIGHT;

    private static final int RESET_BUTTON_HEIGHT;

    private static final int PANEL_FILL_COLOR;

    private static final int HOVER_FILL_COLOR;

    private static final int DISABLED_FILL_COLOR;

    private static final int PRESSED_HIGHLIGHT_COLOR;

    private static final int BEVEL_SHADOW_COLOR;

    private static final int SELECTED_SLOT_FILL_COLOR;

    private static final int PRESSED_SHADOW_COLOR;

    private static final int PANEL_BORDER_COLOR;

    private static final int TITLE_TEXT_COLOR;

    private static final int ENABLED_TEXT_COLOR;

    private static final int HOVER_TEXT_COLOR;

    private static final int DISABLED_TEXT_COLOR;

    private final HandledScreen<?> screen;

    private final AbstractContainerScreenAccessor containerScreenAccess;

    private final GambleRigger gambleRigger;

    public GambleRiggerOverlay(HandledScreen<?> handledScreen, GambleRigger gambleRigger) {
        this.screen = handledScreen;
        this.containerScreenAccess = (AbstractContainerScreenAccessor) handledScreen;
        this.gambleRigger = gambleRigger;
    }

    private int actionButtonWidth() {
        return 74;
    }

    private int panelWidth() {
        return this.actionButtonWidth() + 16;
    }

    private int panelX() {
        int preferredX = this.containerScreenAccess.getLeftPos() + this.containerScreenAccess.getImageWidth() + 6;
        if (preferredX + this.panelWidth() > this.screen.width) {
            int leftSideX = this.containerScreenAccess.getLeftPos() - this.panelWidth() - 6;
            if (leftSideX >= 2) {
                return leftSideX;
            }
        }
        return preferredX;
    }

    private int panelY() {
        return this.containerScreenAccess.getTopPos();
    }

    private int slotGridY() {
        return this.panelY() + 8 + 12 + 4;
    }

    private int slotGridHeight() {
        return 74;
    }

    private int restoreButtonY() {
        return this.slotGridY() + this.slotGridHeight() + 6;
    }

    private int resetButtonY() {
        return this.restoreButtonY() + 16 + 3;
    }

    private int statusTextY() {
        return this.resetButtonY() + 12 + 5;
    }

    private int panelHeight() {
        return this.statusTextY() + 16 + 7 - this.panelY();
    }

    private int slotX(int slotIndex) {
        return this.panelX() + 8 + slotIndex % 3 * 26;
    }

    private int slotY(int slotIndex) {
        return this.slotGridY() + slotIndex / 3 * 26;
    }

    private int actionButtonX() {
        return this.panelX() + 8;
    }

    private static boolean contains(double mouseX, double mouseY, int left, int top, int width, int height) {
        return mouseX >= left && mouseX < left + width && mouseY >= top && mouseY < top + height;
    }

    public void render(DrawContext context, int mouseX, int mouseY) {
        if (this.gambleRigger.isEnabled()) {
            TextRenderer textRenderer = MinecraftClient.getInstance().textRenderer;
            int panelX = this.panelX();
            int panelY = this.panelY();
            int panelWidth = this.panelWidth();
            int panelHeight = this.panelHeight();
            context.fill(panelX - 1, panelY - 1, panelX + panelWidth + 1, panelY + panelHeight + 1, -16777216);
            drawRaisedButton(context, panelX, panelY, panelWidth, panelHeight, -3750202);
            this.drawCenteredText(context, textRenderer, Text.literal("Gamble Rigger"), panelX + panelWidth / 2, panelY + 8, -12566464, false);
            boolean canExtract = this.gambleRigger.canExtract();
            for (int index = 0; index < 9; index++) {
                this.drawSlotButton(context, textRenderer, index, mouseX, mouseY, canExtract);
            }
            this.drawActionButton(context, textRenderer, this.actionButtonX(), this.restoreButtonY(), this.actionButtonWidth(), 16, "Restore", this.gambleRigger.canRestore(), mouseX, mouseY);
            boolean canReset = this.gambleRigger.phase() != GamblePhase.IDLE || this.gambleRigger.keepSlot() >= 0;
            this.drawActionButton(context, textRenderer, this.actionButtonX(), this.resetButtonY(), this.actionButtonWidth(), 12, "Reset", canReset, mouseX, mouseY);
            String status = switch(this.gambleRigger.phase()) {
                case EXTRACTING ->
                    "Taking... " + this.gambleRigger.queued();
                case EXTRACTED ->
                    "Kept #" + (this.gambleRigger.keepSlot() + 1);
                case RESTORING ->
                    "Restoring... " + this.gambleRigger.queued();
                default ->
                    "Pick a slot";
            };
            this.drawCenteredText(context, textRenderer, Text.literal(status), panelX + panelWidth / 2, this.statusTextY(), -12566464, false);
        }
    }

    private void drawSlotButton(DrawContext context, TextRenderer textRenderer, int slotIndex, int mouseX, int mouseY, boolean canExtract) {
        int slotX = this.slotX(slotIndex);
        int slotY = this.slotY(slotIndex);
        boolean selected = this.gambleRigger.keepSlot() == slotIndex && this.gambleRigger.phase() != GamblePhase.IDLE;
        boolean hovered = canExtract && contains(mouseX, mouseY, slotX, slotY, 22, 22);
        MutableText label = Text.literal(Integer.toString(slotIndex + 1));
        int centerX = slotX + 11;
        int centerY = slotY + 7;
        if (selected) {
            drawPressedButton(context, slotX, slotY, 22, 22, -7631989);
            this.drawCenteredText(context, textRenderer, label, centerX, centerY, -1, true);
        } else {
            drawRaisedButton(context, slotX, slotY, 22, 22, hovered ? -2697514 : -3750202);
            int textColor = !canExtract ? -6250336 : (hovered ? -96 : -1);
            this.drawCenteredText(context, textRenderer, label, centerX, centerY, textColor, true);
        }
    }

    private void drawActionButton(DrawContext context, TextRenderer textRenderer, int x, int y, int width, int height, String label, boolean enabled, int mouseX, int mouseY) {
        boolean hovered = enabled && contains(mouseX, mouseY, x, y, width, height);
        int fillColor = !enabled ? -5263441 : (hovered ? -2697514 : -3750202);
        drawRaisedButton(context, x, y, width, height, fillColor);
        int textColor = !enabled ? -6250336 : (hovered ? -96 : -1);
        this.drawCenteredText(context, textRenderer, Text.literal(label), x + width / 2, y + (height - 8) / 2, textColor, true);
    }

    private static void drawRaisedButton(DrawContext context, int x, int y, int width, int height, int fillColor) {
        context.fill(x, y, x + width, y + height, fillColor);
        context.fill(x, y, x + width, y + 1, -1);
        context.fill(x, y, x + 1, y + height, -1);
        context.fill(x, y + height - 1, x + width, y + height, -11184811);
        context.fill(x + width - 1, y, x + width, y + height, -11184811);
    }

    private static void drawPressedButton(DrawContext context, int x, int y, int width, int height, int fillColor) {
        context.fill(x, y, x + width, y + height, fillColor);
        context.fill(x, y, x + width, y + 1, -13158601);
        context.fill(x, y, x + 1, y + height, -13158601);
        context.fill(x, y + height - 1, x + width, y + height, -1);
        context.fill(x + width - 1, y, x + width, y + height, -1);
    }

    private void drawCenteredText(DrawContext context, TextRenderer textRenderer, Text text, int centerX, int y, int color, boolean shadow) {
        context.drawText(textRenderer, text, centerX - textRenderer.getWidth(text) / 2, y, color, shadow);
    }

    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        if (!this.gambleRigger.isEnabled()) {
            return false;
        }
        int panelX = this.panelX();
        int panelY = this.panelY();
        if (!contains(mouseX, mouseY, panelX, panelY, this.panelWidth(), this.panelHeight())) {
            return false;
        }
        if (button == 0) {
            if (this.gambleRigger.canExtract()) {
                for (int slotIndex = 0; slotIndex < 9; slotIndex++) {
                    if (contains(mouseX, mouseY, this.slotX(slotIndex), this.slotY(slotIndex), 22, 22)) {
                        this.gambleRigger.requestKeep(slotIndex);
                        return true;
                    }
                }
            }
            if (this.gambleRigger.canRestore() && contains(mouseX, mouseY, this.actionButtonX(), this.restoreButtonY(), this.actionButtonWidth(), 16)) {
                this.gambleRigger.requestRestore();
                return true;
            }
            if (contains(mouseX, mouseY, this.actionButtonX(), this.resetButtonY(), this.actionButtonWidth(), 12)) {
                this.gambleRigger.reset();
                return true;
            }
        }
        return true;
    }

    static {
        DISABLED_TEXT_COLOR = -6250336;
        HOVER_TEXT_COLOR = -96;
        ENABLED_TEXT_COLOR = -1;
        TITLE_TEXT_COLOR = -12566464;
        PANEL_BORDER_COLOR = -16777216;
        PRESSED_SHADOW_COLOR = -13158601;
        SELECTED_SLOT_FILL_COLOR = -7631989;
        BEVEL_SHADOW_COLOR = -11184811;
        PRESSED_HIGHLIGHT_COLOR = -1;
        DISABLED_FILL_COLOR = -5263441;
        HOVER_FILL_COLOR = -2697514;
        PANEL_FILL_COLOR = -3750202;
        RESET_BUTTON_HEIGHT = 12;
        RESTORE_BUTTON_HEIGHT = 16;
        TITLE_HEIGHT = 12;
        GRID_TOP_PADDING = 4;
        SLOT_SIZE = 22;
        PANEL_PADDING = 8;
    }
}
