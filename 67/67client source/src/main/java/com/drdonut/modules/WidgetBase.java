package com.drdonut.modules;

import java.nio.charset.StandardCharsets;

public class WidgetBase extends SettingWidget {

    private static final float HEIGHT;

    private static final float FIELD_HEIGHT;

    private static final float TEXT_SIZE;

    private final TextSetting setting;

    private boolean editing;

    public WidgetBase(ThemeManager themeManager, TextSetting setting) {
        super(themeManager, setting);
        this.setting = setting;
    }

    @Override
    public float height(NanoVGRenderer renderer) {
        return 34.0F;
    }

    @Override
    public void render(NanoVGRenderer renderer, float mouseX, float mouseY) {
        ClientTheme clientTheme = this.theme();
        renderer.text(this.setting.getName(), this.x, this.y + 8.0F, 12.5F, clientTheme.textMuted());
        float boxX = this.x;
        float boxY = this.y + 14.0F;
        float boxWidth = this.width;
        int color = ArgbColorMath.withAlpha(-16777216, 0.45F);
        renderer.rect(boxX, boxY, boxWidth, 18.0F, 9.0F, color);
        renderer.rectOutline(boxX, boxY, boxWidth, 18.0F, 9.0F, 1.1F, ArgbColorMath.withAlpha(this.editing ? clientTheme.accentBright() : clientTheme.accent(), this.editing ? 0.9F : 0.35F));
        float textX = boxX + 8.0F;
        float textY = boxY + 9.0F;
        String currentText = this.setting.get();
        if (currentText.isEmpty() && !this.editing) {
            renderer.text(this.setting.getPlaceholder(), textX, textY, 12.0F, clientTheme.textDisabled());
        } else {
            float textWidth = renderer.text(currentText, textX, textY, 12.0F, clientTheme.textPrimary());
            if (this.editing && System.nanoTime() / 400000000L % 2L == 0L) {
                renderer.rect(textX + textWidth + 1.5F, textY - 6.0F, 1.4F, 12.0F, 0.7F, clientTheme.accentBright());
            }
        }
    }

    @Override
    public boolean mouseClicked(float mouseX, float mouseY, int button) {
        if (button == 0 && this.contains(mouseX, mouseY)) {
            this.editing = true;
            GuiSoundPlayer.select();
            return true;
        } else {
            this.editing = false;
            return false;
        }
    }

    @Override
    public boolean keyPressed(int keyCode) {
        if (!this.editing) {
            return false;
        }
        switch(keyCode) {
            case 256:
            case 257:
            case 335:
                this.editing = false;
                break;
            case 259:
                String currentText = this.setting.get();
                if (!currentText.isEmpty()) {
                    this.setting.set(currentText.substring(0, currentText.length() - 1));
                }
        }
        return true;
    }

    @Override
    public boolean charTyped(int codePoint) {
        if (!this.editing) {
            return false;
        } else if (this.setting.get().length() >= this.setting.getMaxLength()) {
            return true;
        } else if (Character.isValidCodePoint(codePoint) && !Character.isISOControl(codePoint)) {
            this.setting.set(this.setting.get() + new String(Character.toChars(codePoint)));
            return true;
        } else {
            return true;
        }
    }

    @Override
    public boolean isListening() {
        return this.editing;
    }

    static {
        TEXT_SIZE = 12.0F;
        FIELD_HEIGHT = 18.0F;
        HEIGHT = 34.0F;
    }
}
