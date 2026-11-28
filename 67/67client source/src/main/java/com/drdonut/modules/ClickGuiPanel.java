package com.drdonut.modules;

import java.nio.charset.StandardCharsets;

public abstract class ClickGuiPanel {

    public static final float panelWidth;

    public static final float headerHeight;

    public static final float cornerRadius;

    protected static final float contentPadding;

    private static final float edgeFadeDistance;

    protected final ThemeManager themeManager;

    protected final ClickGuiPanelState panelState;

    private final EasedFloat expandAnimation;

    private final EasedFloat scrollAnimation = new EasedFloat(200.0F, 0.0F);

    private float maxScroll;

    private boolean headerHovered;

    protected ClickGuiPanel(ThemeManager themeManager, ClickGuiPanelState panelState) {
        this.themeManager = themeManager;
        this.panelState = panelState;
        this.expandAnimation = new EasedFloat(200.0F, panelState.collapsed ? 0.0F : 1.0F);
    }

    protected ClientTheme currentTheme() {
        return this.themeManager.current();
    }

    public float getX() {
        return this.panelState.x;
    }

    public float getY() {
        return this.panelState.y;
    }

    public void setPosition(float x, float y) {
        this.panelState.x = x;
        this.panelState.y = y;
    }

    public void toggleCollapsed() {
        this.panelState.collapsed = !this.panelState.collapsed;
        this.expandAnimation.setTarget(this.panelState.collapsed ? 0.0F : 1.0F);
    }

    protected abstract String title();

    protected int iconImage() {
        return -1;
    }

    protected abstract float contentHeight(NanoVGRenderer renderer);

    protected abstract void renderContent(NanoVGRenderer renderer, float contentY, float mouseX, float mouseY, float viewportTop, float viewportBottom);

    protected float availableContentHeight(float screenHeight) {
        return Math.max(60.0F, screenHeight - this.panelState.y - 38.0F - 24.0F);
    }

    protected float visibleContentHeight(NanoVGRenderer renderer, float screenHeight) {
        return Math.min(this.contentHeight(renderer), this.availableContentHeight(screenHeight)) * this.expandAnimation.value();
    }

    public float totalHeight(NanoVGRenderer renderer, float screenHeight) {
        return 38.0F + this.visibleContentHeight(renderer, screenHeight);
    }

    protected float viewportFadeAlpha(float elementTop, float elementBottom, float viewportTop, float viewportBottom) {
        float topFade = Math.clamp((elementBottom - viewportTop) / 16.0F, 0.0F, 1.0F);
        float bottomFade = Math.clamp((viewportBottom - elementTop) / 16.0F, 0.0F, 1.0F);
        return Math.min(topFade, bottomFade);
    }

    public void render(NanoVGRenderer renderer, float mouseX, float mouseY, float screenWidth, float screenHeight) {
        this.panelState.x = Math.clamp(this.panelState.x, -170.0F, screenWidth - 40.0F);
        this.panelState.y = Math.clamp(this.panelState.y, 0.0F, screenHeight - 38.0F);
        ClientTheme theme = this.currentTheme();
        float visibleHeight = this.visibleContentHeight(renderer, screenHeight);
        boolean expanded = visibleHeight > 0.5F;
        boolean hovered = this.isHeaderHovered(mouseX, mouseY);
        if (hovered && !this.headerHovered) {
            GuiSoundPlayer.hover();
        }
        this.headerHovered = hovered;
        renderer.glow(this.panelState.x, this.panelState.y, 210.0F, 38.0F + visibleHeight, 12.0F, 14.0F, ArgbColorMath.withAlpha(-16777216, 0.35F));
        if (expanded) {
            renderer.rectVaryingGradient(this.panelState.x, this.panelState.y + 38.0F, 210.0F, visibleHeight, 0.0F, 0.0F, 12.0F, 12.0F, theme.background(), theme.backgroundTo());
        }
        float bottomRadius = expanded ? 0.0F : 12.0F;
        renderer.rectVaryingGradient(this.panelState.x, this.panelState.y, 210.0F, 38.0F, 12.0F, 12.0F, bottomRadius, bottomRadius, theme.headerTop(), theme.headerBottom());
        if (expanded) {
            renderer.rectGradient(this.panelState.x + 1.0F, this.panelState.y + 38.0F - 1.5F, 208.0F, 1.5F, 0.75F, ArgbColorMath.withAlpha(theme.accent(), 0.85F), ArgbColorMath.withAlpha(theme.accentBright(), 0.5F), false);
        }
        float titleX = this.panelState.x + 12.0F;
        int iconId = this.iconImage();
        if (iconId > 0) {
            renderer.image(iconId, this.panelState.x + 11.0F, this.panelState.y + 19.0F - 9.0F, 18.0F, 18.0F, theme.accentBright());
            titleX = this.panelState.x + 36.0F;
        }
        renderer.text(this.title(), titleX, this.panelState.y + 19.0F, 16.5F, theme.textPrimary());
        float chevronX = this.panelState.x + 210.0F - 16.0F;
        float chevronY = this.panelState.y + 19.0F;
        renderer.save();
        renderer.translate(chevronX, chevronY);
        renderer.rotate((float) (this.expandAnimation.value() * Math.PI / 2.0));
        renderer.chevron(0.0F, 0.0F, 4.5F, 1.8F, theme.textMuted(), false);
        renderer.restore();
        if (expanded) {
            float contentTop = this.panelState.y + 38.0F;
            float contentBottom = contentTop + visibleHeight;
            this.maxScroll = Math.max(0.0F, this.contentHeight(renderer) - this.availableContentHeight(screenHeight));
            this.scrollAnimation.setTarget(Math.clamp(this.scrollAnimation.getTarget(), 0.0F, this.maxScroll));
            renderer.save();
            renderer.scissor(this.panelState.x, contentTop, 210.0F, visibleHeight);
            this.renderContent(renderer, contentTop + 6.0F - this.scrollAnimation.value(), mouseX, mouseY, contentTop, contentBottom);
            renderer.restore();
        }
    }

    public boolean isHeaderHovered(float mouseX, float mouseY) {
        return mouseX >= this.panelState.x && mouseX <= this.panelState.x + 210.0F && mouseY >= this.panelState.y && mouseY <= this.panelState.y + 38.0F;
    }

    public boolean isContentHovered(NanoVGRenderer renderer, float mouseX, float mouseY, float screenHeight) {
        float visibleHeight = this.visibleContentHeight(renderer, screenHeight);
        return mouseX >= this.panelState.x && mouseX <= this.panelState.x + 210.0F && mouseY >= this.panelState.y + 38.0F && mouseY <= this.panelState.y + 38.0F + visibleHeight;
    }

    public void scroll(double scrollAmount) {
        if (!(this.maxScroll <= 0.0F)) {
            this.scrollAnimation.setTarget(Math.clamp(this.scrollAnimation.getTarget() - (float) scrollAmount * 38.0F, 0.0F, this.maxScroll));
        }
    }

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

    static {
        edgeFadeDistance = 16.0F;
        contentPadding = 6.0F;
        cornerRadius = 12.0F;
        headerHeight = 38.0F;
        panelWidth = 210.0F;
    }
}
