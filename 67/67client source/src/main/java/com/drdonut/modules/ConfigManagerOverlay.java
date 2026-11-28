package com.drdonut.modules;

import com.drdonut.SixSevenClient;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.MinecraftClient;

public class ConfigManagerOverlay {

    private static final float windowWidth;

    private static final float headerHeight;

    private static final float footerHeight;

    private static final float slotHeight;

    private static final float slotSpacing;

    private static final float cornerRadius;

    private static final float closeIconSize;

    private static final int dangerColor;

    private static final int dangerBrightColor;

    private final EasedFloat openAnimation = new EasedFloat(160.0F, 0.0F);

    private boolean open;

    private float windowX;

    private float windowY;

    private float windowHeight;

    private final List<ConfigButtonRegion> buttonRegions = new ArrayList<>();

    private float closeButtonX;

    private float closeButtonY;

    private float closeButtonSize;

    private int renamingSlot = -1;

    private final StringBuilder renameInput = new StringBuilder();

    private PendingConfigAction pendingConfirmation;

    private float confirmButtonX;

    private float confirmButtonY;

    private float confirmButtonWidth;

    private float confirmButtonHeight;

    private float cancelButtonX;

    private float cancelButtonY;

    private float cancelButtonWidth;

    private float cancelButtonHeight;

    private float dialogX;

    private float dialogY;

    private float dialogWidth;

    private float dialogHeight;

    public boolean isOpen() {
        return this.open;
    }

    public void open() {
        this.open = true;
        this.openAnimation.setTarget(1.0F);
    }

    public void close() {
        this.open = false;
        this.openAnimation.setTarget(0.0F);
        this.cancelRename();
        this.pendingConfirmation = null;
    }

    public boolean isListening() {
        return this.open && this.renamingSlot >= 0;
    }

    private ConfigSlotManager store() {
        return SixSevenClient.configStore();
    }

    public void render(NanoVGRenderer nanoVGRenderer, float mouseX, float mouseY, float screenWidth, float screenHeight) {
        float openProgress = this.openAnimation.value();
        if (!(openProgress <= 0.002F) || this.open) {
            ClientTheme clientTheme = SixSevenClient.themes().current();
            nanoVGRenderer.rect(0.0F, 0.0F, screenWidth, screenHeight, 0.0F, ArgbColorMath.withAlpha(-16316918, 0.55F * openProgress));
            nanoVGRenderer.save();
            nanoVGRenderer.alpha(openProgress);
            float openScale = 0.97F + 0.03F * openProgress;
            nanoVGRenderer.translate(screenWidth / 2.0F, screenHeight / 2.0F);
            nanoVGRenderer.scale(openScale);
            nanoVGRenderer.translate(-screenWidth / 2.0F, -screenHeight / 2.0F);
            ConfigSlotManager configSlotManager = this.store();
            this.windowHeight = 434.0F;
            this.windowX = (screenWidth - 600.0F) / 2.0F;
            this.windowY = (screenHeight - this.windowHeight) / 2.0F;
            nanoVGRenderer.glow(this.windowX, this.windowY, 600.0F, this.windowHeight, 18.0F, 22.0F, ArgbColorMath.withAlpha(-16777216, 0.45F));
            nanoVGRenderer.rectVaryingGradient(this.windowX, this.windowY, 600.0F, this.windowHeight, 18.0F, 18.0F, 18.0F, 18.0F, clientTheme.background(), clientTheme.backgroundTo());
            nanoVGRenderer.rectOutline(this.windowX, this.windowY, 600.0F, this.windowHeight, 18.0F, 1.2F, ArgbColorMath.withAlpha(clientTheme.accent(), 0.3F));
            this.renderHeader(nanoVGRenderer, clientTheme, mouseX, mouseY);
            this.buttonRegions.clear();
            float slotY = this.windowY + 64.0F;
            for (int slotIndex = 0; slotIndex < 5; slotIndex++) {
                this.renderSlot(nanoVGRenderer, clientTheme, configSlotManager.slot(slotIndex), this.windowX + 18.0F, slotY, 564.0F, mouseX, mouseY, configSlotManager.activeIndex() == slotIndex);
                slotY += 68.0F;
            }
            this.renderFooter(nanoVGRenderer, clientTheme);
            if (this.pendingConfirmation != null) {
                this.renderConfirm(nanoVGRenderer, clientTheme, mouseX, mouseY, screenWidth, screenHeight);
            }
            nanoVGRenderer.restore();
        }
    }

    private void renderHeader(NanoVGRenderer nanoVGRenderer, ClientTheme clientTheme, float mouseX, float mouseY) {
        float iconX = this.windowX + 18.0F;
        float iconY = this.windowY + 22.0F;
        nanoVGRenderer.rect(iconX + 4.0F, iconY + 3.0F, 15.0F, 12.0F, 3.0F, ArgbColorMath.withAlpha(clientTheme.accent(), 0.45F));
        nanoVGRenderer.rect(iconX, iconY, 15.0F, 12.0F, 3.0F, clientTheme.accentBright());
        nanoVGRenderer.text("Configs", iconX + 28.0F, this.windowY + 26.0F, 19.0F, clientTheme.textPrimary());
        nanoVGRenderer.text("Save, activate & share your full client setup", iconX + 28.0F, this.windowY + 44.0F, 12.0F, clientTheme.textMuted());
        this.closeButtonSize = 16.0F;
        this.closeButtonX = this.windowX + 600.0F - 18.0F - this.closeButtonSize;
        this.closeButtonY = this.windowY + 20.0F;
        boolean hovering = mouseX >= this.closeButtonX - 4.0F && mouseX <= this.closeButtonX + this.closeButtonSize + 4.0F && mouseY >= this.closeButtonY - 4.0F && mouseY <= this.closeButtonY + this.closeButtonSize + 4.0F;
        if (hovering) {
            nanoVGRenderer.rect(this.closeButtonX - 5.0F, this.closeButtonY - 5.0F, this.closeButtonSize + 10.0F, this.closeButtonSize + 10.0F, 6.0F, ArgbColorMath.withAlpha(clientTheme.accent(), 0.18F));
        }
        nanoVGRenderer.cross(this.closeButtonX, this.closeButtonY, this.closeButtonSize, 1.8F, hovering ? clientTheme.accentBright() : clientTheme.textMuted());
        nanoVGRenderer.rect(this.windowX + 18.0F, this.windowY + 64.0F - 2.0F, 564.0F, 1.0F, 0.5F, ArgbColorMath.withAlpha(clientTheme.accent(), 0.2F));
    }

    private void renderSlot(NanoVGRenderer nanoVGRenderer, ClientTheme clientTheme, ConfigSlot configSlot, float slotX, float slotY, float slotWidth, float mouseX, float mouseY, boolean enabled) {
        boolean hovered = mouseX >= slotX && mouseX <= slotX + slotWidth && mouseY >= slotY && mouseY <= slotY + 60.0F;
        int backgroundFill = enabled ? clientTheme.moduleActiveFill() : ArgbColorMath.withAlpha(-16777216, hovered ? 0.32F : 0.22F);
        nanoVGRenderer.rect(slotX, slotY, slotWidth, 60.0F, 12.0F, backgroundFill);
        if (enabled) {
            nanoVGRenderer.rect(slotX, slotY + 10.0F, 3.0F, 40.0F, 1.5F, clientTheme.accentBright());
            nanoVGRenderer.rectOutline(slotX, slotY, slotWidth, 60.0F, 12.0F, 1.1F, ArgbColorMath.withAlpha(clientTheme.accent(), 0.5F));
        }
        float statusDotX = slotX + 16.0F;
        float statusDotY = slotY + 30.0F;
        if (enabled) {
            nanoVGRenderer.circleGlow(statusDotX, statusDotY, 4.0F, 5.0F, clientTheme.accent());
            nanoVGRenderer.circle(statusDotX, statusDotY, 4.0F, clientTheme.accentBright());
        } else if (configSlot.filled()) {
            nanoVGRenderer.circle(statusDotX, statusDotY, 3.5F, clientTheme.statusEnabled());
        } else {
            nanoVGRenderer.circleOutline(statusDotX, statusDotY, 3.5F, 1.2F, clientTheme.statusDisabled());
        }
        float labelX = slotX + 32.0F;
        if (this.renamingSlot == configSlot.index()) {
            this.renderRenameField(nanoVGRenderer, clientTheme, labelX, slotY + 12.0F, 190.0F);
        } else {
            nanoVGRenderer.textTruncated(configSlot.name(), labelX, slotY + 22.0F, 15.0F, clientTheme.textPrimary(), 200.0F);
            if (enabled) {
                float nameWidth = nanoVGRenderer.textWidth(configSlot.name(), 15.0F);
                this.drawTag(nanoVGRenderer, clientTheme, labelX + Math.min(nameWidth, 200.0F) + 8.0F, slotY + 22.0F, "ACTIVE");
            }
        }
        String statusText = this.renamingSlot == configSlot.index() ? "Enter to confirm · Esc to cancel" : (configSlot.filled() ? "Saved · " + relativeTime(configSlot.savedAt()) : "Empty slot");
        nanoVGRenderer.text(statusText, labelX, slotY + 40.0F, 11.5F, clientTheme.textMuted());
        this.layoutButtons(nanoVGRenderer, clientTheme, configSlot, slotX + slotWidth - 16.0F, slotY, mouseX, mouseY);
    }

    private void renderRenameField(NanoVGRenderer nanoVGRenderer, ClientTheme clientTheme, float fieldX, float fieldY, float fieldWidth) {
        float fieldHeight = 20.0F;
        nanoVGRenderer.rect(fieldX, fieldY, fieldWidth, fieldHeight, fieldHeight / 2.0F, ArgbColorMath.withAlpha(-16777216, 0.5F));
        nanoVGRenderer.rectOutline(fieldX, fieldY, fieldWidth, fieldHeight, fieldHeight / 2.0F, 1.2F, ArgbColorMath.withAlpha(clientTheme.accentBright(), 0.9F));
        float textX = fieldX + 8.0F;
        float textY = fieldY + fieldHeight / 2.0F;
        float textWidth = nanoVGRenderer.text(this.renameInput.toString(), textX, textY, 12.5F, clientTheme.textPrimary());
        if (System.nanoTime() / 400000000L % 2L == 0L) {
            nanoVGRenderer.rect(textX + textWidth + 1.5F, textY - 6.0F, 1.4F, 12.0F, 0.7F, clientTheme.accentBright());
        }
    }

    private void drawTag(NanoVGRenderer nanoVGRenderer, ClientTheme clientTheme, float tagX, float tagY, String label) {
        float labelWidth = nanoVGRenderer.textWidth(label, 9.5F);
        nanoVGRenderer.rect(tagX, tagY - 7.0F, labelWidth + 12.0F, 14.0F, 7.0F, ArgbColorMath.withAlpha(clientTheme.accent(), 0.22F));
        nanoVGRenderer.text(label, tagX + 6.0F, tagY, 9.5F, clientTheme.accentBright());
    }

    private void layoutButtons(NanoVGRenderer nanoVGRenderer, ClientTheme clientTheme, ConfigSlot configSlot, float rightEdgeX, float slotY, float mouseX, float mouseY) {
        record Spec(ConfigAction action, String label, boolean primary, boolean danger) {
        }
        ArrayList<Spec> specs = new ArrayList<>();
        if (configSlot.filled()) {
            specs.add(new Spec(ConfigAction.ACTIVATE, "Activate", true, false));
            specs.add(new Spec(ConfigAction.SAVE, "Save", false, false));
            specs.add(new Spec(ConfigAction.RENAME, "Rename", false, false));
            specs.add(new Spec(ConfigAction.EXPORT, "Export", false, false));
            specs.add(new Spec(ConfigAction.IMPORT, "Import", false, false));
            specs.add(new Spec(ConfigAction.DELETE, "Delete", false, true));
        } else {
            specs.add(new Spec(ConfigAction.SAVE, "Save", true, false));
            specs.add(new Spec(ConfigAction.IMPORT, "Import", false, false));
        }
        float buttonHeight = 26.0F;
        float horizontalPadding = 11.0F;
        float buttonGap = 6.0F;
        float labelFontSize = 12.0F;
        float totalWidth = 0.0F;
        float[] buttonWidths = new float[specs.size()];
        for (int specIndex = 0; specIndex < specs.size(); specIndex++) {
            buttonWidths[specIndex] = nanoVGRenderer.textWidth(((Spec) specs.get(specIndex)).label(), labelFontSize) + horizontalPadding * 2.0F;
            totalWidth += buttonWidths[specIndex] + (specIndex > 0 ? buttonGap : 0.0F);
        }
        float buttonX = rightEdgeX - totalWidth;
        float buttonY = slotY + (60.0F - buttonHeight) / 2.0F;
        for (int specIndex = 0; specIndex < specs.size(); specIndex++) {
            Spec spec = (Spec) specs.get(specIndex);
            float buttonWidth = buttonWidths[specIndex];
            boolean hovered = mouseX >= buttonX && mouseX <= buttonX + buttonWidth && mouseY >= buttonY && mouseY <= buttonY + buttonHeight;
            this.drawButton(nanoVGRenderer, clientTheme, buttonX, buttonY, buttonWidth, buttonHeight, spec.label(), labelFontSize, spec.primary(), hovered, spec.danger());
            this.buttonRegions.add(new ConfigButtonRegion(spec.action(), configSlot.index(), buttonX, buttonY, buttonWidth, buttonHeight, spec.primary()));
            buttonX += buttonWidth + buttonGap;
        }
    }

    private void drawButton(NanoVGRenderer nanoVGRenderer, ClientTheme clientTheme, float buttonX, float buttonY, float buttonWidth, float buttonHeight, String label, float fontSize, boolean primary, boolean hovered, boolean danger) {
        int baseColor = danger ? -45730 : clientTheme.accent();
        int highlightColor = danger ? -37252 : clientTheme.accentBright();
        if (primary) {
            int gradientTop = hovered ? ArgbColorMath.lighten(highlightColor, 0.1F) : highlightColor;
            nanoVGRenderer.rectGradient(buttonX, buttonY, buttonWidth, buttonHeight, buttonHeight / 2.0F, gradientTop, baseColor, true);
            if (hovered) {
                nanoVGRenderer.glow(buttonX, buttonY, buttonWidth, buttonHeight, buttonHeight / 2.0F, 5.0F, ArgbColorMath.withAlpha(baseColor, 0.35F));
            }
            nanoVGRenderer.text(label, buttonX + (buttonWidth - nanoVGRenderer.textWidth(label, fontSize)) / 2.0F, buttonY + buttonHeight / 2.0F, fontSize, -15593706);
        } else {
            nanoVGRenderer.rect(buttonX, buttonY, buttonWidth, buttonHeight, buttonHeight / 2.0F, ArgbColorMath.withAlpha(-1, hovered ? 0.12F : 0.06F));
            nanoVGRenderer.rectOutline(buttonX, buttonY, buttonWidth, buttonHeight, buttonHeight / 2.0F, 1.0F, ArgbColorMath.withAlpha(hovered ? highlightColor : baseColor, hovered ? 0.7F : 0.28F));
            int disabledTextColor = danger ? ArgbColorMath.withAlpha(baseColor, 0.85F) : clientTheme.textMuted();
            nanoVGRenderer.text(label, buttonX + (buttonWidth - nanoVGRenderer.textWidth(label, fontSize)) / 2.0F, buttonY + buttonHeight / 2.0F, fontSize, hovered ? (danger ? highlightColor : clientTheme.textPrimary()) : disabledTextColor);
        }
    }

    private void renderFooter(NanoVGRenderer nanoVGRenderer, ClientTheme clientTheme) {
        float footerTextY = this.windowY + this.windowHeight - 19.0F;
        nanoVGRenderer.text("Export copies to your clipboard & a file · Import pastes it", this.windowX + 18.0F, footerTextY, 11.0F, clientTheme.textMuted());
        String versionLabel = "v1";
        nanoVGRenderer.text(versionLabel, this.windowX + 600.0F - 18.0F - nanoVGRenderer.textWidth(versionLabel, 11.0F), footerTextY, 11.0F, clientTheme.textDisabled());
    }

    private void renderConfirm(NanoVGRenderer nanoVGRenderer, ClientTheme clientTheme, float mouseX, float mouseY, float screenWidth, float screenHeight) {
        nanoVGRenderer.rect(this.windowX, this.windowY, 600.0F, this.windowHeight, 18.0F, ArgbColorMath.withAlpha(-16316918, 0.55F));
        this.dialogWidth = 380.0F;
        this.dialogHeight = 148.0F;
        this.dialogX = (screenWidth - this.dialogWidth) / 2.0F;
        this.dialogY = (screenHeight - this.dialogHeight) / 2.0F;
        boolean isDeleteAction = this.pendingConfirmation.action() == ConfigAction.DELETE;
        nanoVGRenderer.glow(this.dialogX, this.dialogY, this.dialogWidth, this.dialogHeight, 16.0F, 20.0F, ArgbColorMath.withAlpha(-16777216, 0.5F));
        nanoVGRenderer.rectVaryingGradient(this.dialogX, this.dialogY, this.dialogWidth, this.dialogHeight, 16.0F, 16.0F, 16.0F, 16.0F, clientTheme.headerTop(), clientTheme.background());
        nanoVGRenderer.rectOutline(this.dialogX, this.dialogY, this.dialogWidth, this.dialogHeight, 16.0F, 1.2F, ArgbColorMath.withAlpha(isDeleteAction ? -45730 : clientTheme.accent(), 0.45F));
        nanoVGRenderer.text(this.pendingConfirmation.title(), this.dialogX + 22.0F, this.dialogY + 34.0F, 16.0F, clientTheme.textPrimary());
        nanoVGRenderer.text(this.pendingConfirmation.description(), this.dialogX + 22.0F, this.dialogY + 58.0F, 12.0F, clientTheme.textMuted());
        float buttonHeight = 30.0F;
        float buttonGap = 10.0F;
        float buttonY = this.dialogY + this.dialogHeight - buttonHeight - 20.0F;
        this.confirmButtonWidth = 118.0F;
        this.cancelButtonWidth = 92.0F;
        this.confirmButtonHeight = buttonHeight;
        this.cancelButtonHeight = buttonHeight;
        this.confirmButtonX = this.dialogX + this.dialogWidth - 22.0F - this.confirmButtonWidth;
        this.confirmButtonY = buttonY;
        this.cancelButtonX = this.confirmButtonX - buttonGap - this.cancelButtonWidth;
        this.cancelButtonY = buttonY;
        boolean hoveringConfirm = mouseX >= this.confirmButtonX && mouseX <= this.confirmButtonX + this.confirmButtonWidth && mouseY >= buttonY && mouseY <= buttonY + buttonHeight;
        boolean hoveringCancel = mouseX >= this.cancelButtonX && mouseX <= this.cancelButtonX + this.cancelButtonWidth && mouseY >= buttonY && mouseY <= buttonY + buttonHeight;
        this.drawButton(nanoVGRenderer, clientTheme, this.cancelButtonX, this.cancelButtonY, this.cancelButtonWidth, this.cancelButtonHeight, "Cancel", 12.5F, false, hoveringCancel, false);
        this.drawButton(nanoVGRenderer, clientTheme, this.confirmButtonX, this.confirmButtonY, this.confirmButtonWidth, this.confirmButtonHeight, this.confirmLabel(), 12.5F, true, hoveringConfirm, isDeleteAction);
    }

    private String confirmLabel() {
        return switch(this.pendingConfirmation.action()) {
            case IMPORT ->
                "Import";
            case DELETE ->
                "Delete";
            default ->
                "Overwrite";
        };
    }

    public boolean mouseClicked(float mouseX, float mouseY, int button) {
        if (!this.open) {
            return false;
        }
        if (this.renamingSlot >= 0) {
            this.commitRename();
        }
        if (this.pendingConfirmation != null) {
            if (this.hit(mouseX, mouseY, this.confirmButtonX, this.confirmButtonY, this.confirmButtonWidth, this.confirmButtonHeight)) {
                this.runConfirm();
            } else if (this.hit(mouseX, mouseY, this.cancelButtonX, this.cancelButtonY, this.cancelButtonWidth, this.cancelButtonHeight) || !this.hit(mouseX, mouseY, this.dialogX, this.dialogY, this.dialogWidth, this.dialogHeight)) {
                this.pendingConfirmation = null;
                GuiSoundPlayer.select();
            }
            return true;
        } else {
            if (mouseX >= this.closeButtonX - 5.0F && mouseX <= this.closeButtonX + this.closeButtonSize + 5.0F && mouseY >= this.closeButtonY - 5.0F && mouseY <= this.closeButtonY + this.closeButtonSize + 5.0F) {
                this.close();
                GuiSoundPlayer.guiClose();
                return true;
            }
            for (ConfigButtonRegion configButtonRegion : this.buttonRegions) {
                if (configButtonRegion.contains(mouseX, mouseY)) {
                    this.dispatch(configButtonRegion.action, configButtonRegion.slotIndex);
                    return true;
                }
            }
            if (mouseX < this.windowX || mouseX > this.windowX + 600.0F || mouseY < this.windowY || mouseY > this.windowY + this.windowHeight) {
                this.close();
                GuiSoundPlayer.guiClose();
            }
            return true;
        }
    }

    public boolean keyPressed(int keyCode) {
        if (!this.open) {
            return false;
        }
        if (this.renamingSlot >= 0) {
            switch(keyCode) {
                case 256:
                    this.cancelRename();
                    break;
                case 257:
                case 335:
                    this.commitRename();
                    break;
                case 259:
                    if (this.renameInput.length() > 0) {
                        this.renameInput.deleteCharAt(this.renameInput.length() - 1);
                    }
            }
            return true;
        } else if (this.pendingConfirmation != null) {
            switch(keyCode) {
                case 256:
                    this.pendingConfirmation = null;
                    GuiSoundPlayer.select();
                    break;
                case 257:
                case 335:
                    this.runConfirm();
            }
            return true;
        } else if (keyCode == 256) {
            this.close();
            GuiSoundPlayer.guiClose();
            return true;
        } else {
            return true;
        }
    }

    public boolean charTyped(int codePoint) {
        if (this.open && this.renamingSlot >= 0) {
            if (this.renameInput.length() >= 24) {
                return true;
            }
            char typedChar = (char) codePoint;
            if (typedChar >= ' ' && typedChar < 127) {
                this.renameInput.append(typedChar);
            }
            return true;
        } else {
            return false;
        }
    }

    private void dispatch(ConfigAction configAction, int slotIndex) {
        ConfigSlotManager slotManager = this.store();
        switch(configAction) {
            case IMPORT:
                String payload = this.readClipboard();
                if (payload == null || payload.isBlank()) {
                    this.toast("Nothing on the clipboard to import");
                    GuiSoundPlayer.select();
                    return;
                }
                if (slotManager.slot(slotIndex).filled()) {
                    this.pendingConfirmation = new PendingConfigAction(ConfigAction.IMPORT, slotIndex, "Import over \"" + slotManager.slot(slotIndex).name() + "\"?", "This replaces slot " + (slotIndex + 1) + " with the pasted config.", payload);
                    GuiSoundPlayer.select();
                } else {
                    this.doImport(slotIndex, payload);
                }
                break;
            case DELETE:
                this.pendingConfirmation = new PendingConfigAction(ConfigAction.DELETE, slotIndex, "Delete \"" + slotManager.slot(slotIndex).name() + "\"?", "This permanently removes slot " + (slotIndex + 1) + ".", null);
                GuiSoundPlayer.select();
                break;
            case ACTIVATE:
                this.doActivate(slotIndex);
                break;
            case SAVE:
                if (slotManager.slot(slotIndex).filled()) {
                    this.pendingConfirmation = new PendingConfigAction(ConfigAction.SAVE, slotIndex, "Overwrite \"" + slotManager.slot(slotIndex).name() + "\"?", "This replaces the config saved in slot " + (slotIndex + 1) + ".", null);
                    GuiSoundPlayer.select();
                } else {
                    this.doSave(slotIndex);
                }
                break;
            case RENAME:
                this.beginRename(slotIndex);
                break;
            case EXPORT:
                this.doExport(slotIndex);
        }
    }

    private void runConfirm() {
        PendingConfigAction pendingConfigAction = this.pendingConfirmation;
        this.pendingConfirmation = null;
        if (pendingConfigAction != null) {
            if (pendingConfigAction.action() == ConfigAction.SAVE) {
                this.doSave(pendingConfigAction.slotIndex());
            } else if (pendingConfigAction.action() == ConfigAction.IMPORT) {
                this.doImport(pendingConfigAction.slotIndex(), pendingConfigAction.payload());
            } else if (pendingConfigAction.action() == ConfigAction.DELETE) {
                this.doDelete(pendingConfigAction.slotIndex());
            }
        }
    }

    private void doDelete(int slotIndex) {
        String slotName = this.store().slot(slotIndex).name();
        if (this.store().delete(slotIndex)) {
            this.toast("Deleted \"" + slotName + "\"");
            GuiSoundPlayer.select();
        } else {
            this.toast("Couldn't delete the config");
        }
    }

    private void doSave(int slotIndex) {
        if (this.store().save(slotIndex)) {
            this.toast("Saved to \"" + this.store().slot(slotIndex).name() + "\"");
            GuiSoundPlayer.toggle(true);
        } else {
            this.toast("Couldn't save the config");
        }
    }

    private void doActivate(int slotIndex) {
        if (this.store().activate(slotIndex)) {
            this.toast("Activated \"" + this.store().slot(slotIndex).name() + "\"");
            GuiSoundPlayer.toggle(true);
        } else {
            this.toast("That slot is empty");
        }
    }

    private void doExport(int slotIndex) {
        String exported = this.store().export(slotIndex);
        if (exported == null) {
            this.toast("That slot is empty");
        } else {
            this.setClipboard(exported);
            this.toast("Copied \"" + this.store().slot(slotIndex).name() + "\" to clipboard");
            GuiSoundPlayer.select();
        }
    }

    private void doImport(int slotIndex, String payload) {
        ConfigImportResult configImportResult = this.store().importInto(slotIndex, payload);
        this.toast(configImportResult.message());
        GuiSoundPlayer.toggle(true);
    }

    private void beginRename(int slotIndex) {
        this.renamingSlot = slotIndex;
        this.renameInput.setLength(0);
        this.renameInput.append(this.store().slot(slotIndex).name());
        GuiSoundPlayer.select();
    }

    private void commitRename() {
        if (this.renamingSlot >= 0) {
            this.store().rename(this.renamingSlot, this.renameInput.toString());
            this.renamingSlot = -1;
        }
    }

    private void cancelRename() {
        this.renamingSlot = -1;
    }

    private boolean hit(float mouseX, float mouseY, float left, float top, float width, float height) {
        return mouseX >= left && mouseX <= left + width && mouseY >= top && mouseY <= top + height;
    }

    private void toast(String message) {
        if (SixSevenClient.notifications() != null) {
            SixSevenClient.notifications().pushInfo(message);
        }
    }

    private String readClipboard() {
        try {
            return MinecraftClient.getInstance().keyboard.getClipboard();
        } catch (Exception exception) {
            return null;
        }
    }

    private void setClipboard(String clipboardText) {
        try {
            MinecraftClient.getInstance().keyboard.setClipboard(clipboardText);
        } catch (Exception ignored) {
        }
    }

    private static String relativeTime(long savedAtMillis) {
        if (savedAtMillis <= 0L) {
            return "just now";
        }
        long elapsedMillis = System.currentTimeMillis() - savedAtMillis;
        if (elapsedMillis < 60000L) {
            return "just now";
        }
        long minutes = elapsedMillis / 60000L;
        if (minutes < 60L) {
            return minutes + "m ago";
        }
        long hours = minutes / 60L;
        return hours < 24L ? hours + "h ago" : hours / 24L + "d ago";
    }

    public void debugBeginRename(int slotIndex) {
        this.open();
        this.beginRename(slotIndex);
    }

    public void debugConfirmOverwrite(int slotIndex) {
        this.open();
        this.pendingConfirmation = new PendingConfigAction(ConfigAction.SAVE, slotIndex, "Overwrite \"" + this.store().slot(slotIndex).name() + "\"?", "This replaces the config saved in slot " + (slotIndex + 1) + ".", null);
    }

    public void debugConfirmDelete(int slotIndex) {
        this.open();
        this.pendingConfirmation = new PendingConfigAction(ConfigAction.DELETE, slotIndex, "Delete \"" + this.store().slot(slotIndex).name() + "\"?", "This permanently removes slot " + (slotIndex + 1) + ".", null);
    }

    static {
        dangerBrightColor = -37252;
        dangerColor = -45730;
        closeIconSize = 16.0F;
        cornerRadius = 18.0F;
        slotSpacing = 8.0F;
        slotHeight = 60.0F;
        footerHeight = 38.0F;
        headerHeight = 64.0F;
        windowWidth = 600.0F;
    }
}
