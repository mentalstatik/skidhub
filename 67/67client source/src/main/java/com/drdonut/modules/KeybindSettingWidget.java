package com.drdonut.modules;

import java.nio.charset.StandardCharsets;

public class KeybindSettingWidget extends SettingWidget {

    public static final float WIDGET_HEIGHT;

    private final KeybindSetting setting;

    private boolean listening;

    public KeybindSettingWidget(ThemeManager themeManager, KeybindSetting setting) {
        super(themeManager, setting);
        this.setting = setting;
    }

    @Override
    public float height(NanoVGRenderer renderer) {
        return 22.0F;
    }

    @Override
    public void render(NanoVGRenderer renderer, float mouseX, float mouseY) {
        ClientTheme clientTheme = this.theme();
        float centerY = this.y + 11.0F;
        renderer.text(this.setting.getName(), this.x, centerY, 12.5F, clientTheme.textMuted());
        String label = this.listening ? "..." : this.setting.keyName();
        float pillWidth = Math.max(30.0F, renderer.textWidth(label, 11.5F) + 12.0F);
        float pillX = this.x + this.width - pillWidth;
        float pillHeight = 16.0F;
        float pillY = centerY - pillHeight / 2.0F;
        int color = this.listening ? ArgbColorMath.withAlpha(clientTheme.accent(), 0.3F) : ArgbColorMath.withAlpha(-16777216, 0.45F);
        renderer.rect(pillX, pillY, pillWidth, pillHeight, pillHeight / 2.0F, color);
        if (this.listening) {
            float pulse = (float) (0.5 + 0.5 * Math.sin(System.nanoTime() / 2.2E8));
            renderer.rectOutline(pillX, pillY, pillWidth, pillHeight, pillHeight / 2.0F, 1.2F, ArgbColorMath.withAlpha(clientTheme.accentBright(), 0.4F + 0.6F * pulse));
        }
        renderer.text(label, pillX + (pillWidth - renderer.textWidth(label, 11.5F)) / 2.0F, centerY, 11.5F, this.listening ? clientTheme.accentBright() : clientTheme.textPrimary());
    }

    @Override
    public boolean mouseClicked(float mouseX, float mouseY, int button) {
        if (this.listening) {
            if (button == 0) {
                this.listening = false;
                return this.contains(mouseX, mouseY);
            } else {
                this.setting.set(button);
                this.listening = false;
                GuiSoundPlayer.keybindSet();
                return true;
            }
        } else if (button == 0 && this.contains(mouseX, mouseY)) {
            this.listening = true;
            GuiSoundPlayer.keybindListen();
            return true;
        } else {
            return false;
        }
    }

    @Override
    public boolean keyPressed(int keyCode) {
        if (!this.listening) {
            return false;
        }
        if (keyCode == 256) {
            this.setting.set(-1);
        } else {
            this.setting.set(keyCode);
        }
        this.listening = false;
        GuiSoundPlayer.keybindSet();
        return true;
    }

    @Override
    public boolean isListening() {
        return this.listening;
    }

    static {
        WIDGET_HEIGHT = 22.0F;
    }
}
