package com.drdonut.modules;

public abstract class SettingWidget {

    protected final ThemeManager themes;

    private final Setting<?> setting;

    protected float x;

    protected float y;

    protected float width;

    protected SettingWidget(ThemeManager themeManager, Setting<?> setting) {
        this.themes = themeManager;
        this.setting = setting;
    }

    public boolean isVisible() {
        return this.setting == null || this.setting.isVisible();
    }

    protected ClientTheme theme() {
        return this.themes.current();
    }

    public void setBounds(float x, float y, float width) {
        this.x = x;
        this.y = y;
        this.width = width;
    }

    public boolean contains(float x, float y) {
        return x >= this.x && x <= this.x + this.width && y >= this.y && y <= this.y + this.height(null);
    }

    public abstract float height(NanoVGRenderer renderer);

    public abstract void render(NanoVGRenderer renderer, float mouseX, float mouseY);

    public boolean mouseClicked(float mouseX, float mouseY, int button) {
        return false;
    }

    public void mouseDragged(float mouseX, float mouseY) {
    }

    public void mouseReleased() {
    }

    public boolean keyPressed(int keyCode) {
        return false;
    }

    public boolean charTyped(int codePoint) {
        return false;
    }

    public boolean isListening() {
        return false;
    }
}
