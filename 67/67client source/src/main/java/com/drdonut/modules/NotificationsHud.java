package com.drdonut.modules;

import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class NotificationsHud extends HudComponent {

    private static final float textHorizontalPadding;

    private static final float compactToastHeight;

    private static final float detailedToastHeight;

    private static final float toastSpacing;

    private static final float titleFontSize;

    private static final float subtitleFontSize;

    private static final float weatherIconWidth;

    private static final float toastWidth;

    private static final float baseToastHeight;

    private final ThemeManager themeManager;

    private final HudRenderer hudRenderer;

    private final List<ToastNotification> toastQueue = new ArrayList<>();

    public NotificationsHud(ThemeManager themeManager, HudRenderer hudRenderer) {
        super("notifications", 0.99F, 0.71F, () -> hudRenderer.isEnabled() && hudRenderer.notifications.get());
        this.themeManager = themeManager;
        this.hudRenderer = hudRenderer;
    }

    private boolean enabled() {
        return this.hudRenderer.isEnabled() && this.hudRenderer.notifications.get();
    }

    private float lifeSeconds() {
        return this.hudRenderer.notifyDuration.getFloat();
    }

    public void push(String message, boolean enabled) {
        this.add(new ToastNotification(message + (enabled ? " enabled" : " disabled"), null, null, enabled));
    }

    public void pushInfo(String message) {
        this.add(new ToastNotification(message, null, null, true));
    }

    public void pushWeather(String title, String subtitle, WeatherCondition weatherCondition, boolean enabled) {
        this.add(new ToastNotification(title, subtitle, weatherCondition, enabled));
    }

    private void add(ToastNotification toastNotification) {
        if (this.enabled()) {
            synchronized (this.toastQueue) {
                this.toastQueue.add(toastNotification);
                if (this.toastQueue.size() > 6) {
                    this.toastQueue.removeFirst();
                }
            }
        }
    }

    @Override
    public float measureWidth(NanoVGRenderer nanoVGRenderer) {
        return 168.0F;
    }

    @Override
    public float measureHeight(NanoVGRenderer renderer) {
        return 30.0F;
    }

    @Override
    public void render(NanoVGRenderer renderer, float mouseX, float mouseY, float width, float height) {
    }

    public void renderToasts(NanoVGRenderer renderer, float uiWidth, float uiHeight) {
        ClientTheme clientTheme = this.themeManager.current();
        float lifeSeconds = this.lifeSeconds();
        float lifeNanos = lifeSeconds * 1.0E9F;
        synchronized (this.toastQueue) {
            Iterator queueIterator = this.toastQueue.iterator();
            ArrayList<ToastNotification> visible = new ArrayList<>();
            while (queueIterator.hasNext()) {
                ToastNotification toast = (ToastNotification) queueIterator.next();
                if ((float) (System.nanoTime() - toast.createdAtNanos) > lifeNanos + 3.0E8F) {
                    queueIterator.remove();
                } else {
                    visible.add(toast);
                }
            }
            boolean editorPreview = HudEditorController.isEditing() && (this.visible() || this.hudRenderer.showHiddenInEditor.get());
            if (!visible.isEmpty() || editorPreview) {
                float scale = this.getScale();
                float scaledWidth = 168.0F * scale;
                float scaledHeight = 30.0F * scale;
                float toastX = this.getFx() * (uiWidth - scaledWidth);
                float toastY = this.getFy() * (uiHeight - scaledHeight);
                renderer.save();
                renderer.translate(Math.round(toastX), Math.round(toastY));
                renderer.scale(scale);
                float drawX = 168.0F;
                float drawY = 30.0F;
                for (int slot = visible.size() - 1; slot >= 0; slot--) {
                    ToastNotification toast = (ToastNotification) visible.get(slot);
                    float ageSeconds = (float) (System.nanoTime() - toast.createdAtNanos) / 1.0E9F;
                    float fadeIn = Math.clamp((lifeSeconds + 0.3F - ageSeconds) / 0.3F, 0.0F, 1.0F);
                    float enterProgress = toast.enterAnimation.value();
                    float toastHeight = this.drawToast(renderer, clientTheme, drawX, drawY, enterProgress, fadeIn, toast.title, toast.subtitle, toast.weather, toast.active);
                    drawY -= toastHeight + 6.0F;
                }
                if (visible.isEmpty() && editorPreview) {
                    this.drawToast(renderer, clientTheme, drawX, drawY, 1.0F, 0.5F, "Notification", null, null, true);
                }
                renderer.restore();
            }
        }
    }

    private float drawToast(NanoVGRenderer renderer, ClientTheme theme, float x, float y, float slideProgress, float alpha, String title, String subtitle, WeatherCondition weather, boolean active) {
        boolean hasSubtitle = subtitle != null;
        float height = hasSubtitle ? 42.0F : 30.0F;
        float iconWidth = weather != null ? 26.0F : 0.0F;
        float textX = 16.0F + iconWidth;
        float textWidth = Math.max(renderer.textWidth(title, 13.5F), hasSubtitle ? renderer.textWidth(subtitle, 11.0F) : 0.0F);
        float width = textX + textWidth + 12.0F;
        float rectX = x - width + (1.0F - slideProgress) * (width + 10.0F);
        float rectY = y - height;
        int accent = active ? theme.accent() : theme.textDisabled();
        renderer.save();
        renderer.alpha(alpha);
        renderer.rectGradient(rectX, rectY, width, height, 9.0F, theme.background(), theme.backgroundTo(), true);
        renderer.rect(rectX + 3.0F, rectY + 5.0F, 3.0F, height - 10.0F, 1.5F, accent);
        renderer.glow(rectX, rectY, width, height, 9.0F, 5.0F, ArgbColorMath.withAlpha(accent, 0.2F * alpha));
        if (weather != null) {
            this.drawWeatherGlyph(renderer, rectX + 12.0F + 2.0F + iconWidth / 2.0F - 4.0F, rectY + height / 2.0F, weather, accent, theme.accentBright());
        }
        if (hasSubtitle) {
            if (active) {
                renderer.textGradient(title, rectX + textX, rectY + height / 2.0F - 8.0F, 13.5F, theme.accentBright(), theme.accent());
            } else {
                renderer.text(title, rectX + textX, rectY + height / 2.0F - 8.0F, 13.5F, theme.textPrimary());
            }
            renderer.text(subtitle, rectX + textX, rectY + height / 2.0F + 8.0F, 11.0F, theme.textMuted());
        } else if (active) {
            renderer.textGradient(title, rectX + textX, rectY + height / 2.0F, 13.5F, theme.accentBright(), theme.accent());
        } else {
            renderer.text(title, rectX + textX, rectY + height / 2.0F, 13.5F, theme.textMuted());
        }
        renderer.restore();
        return height;
    }

    private void drawWeatherGlyph(NanoVGRenderer renderer, float x, float y, WeatherCondition weather, int accent, int brightAccent) {
        switch(weather) {
            case RAIN:
                this.drawCloud(renderer, x, y - 3.0F, accent);
                for (int dropIndex = -1; dropIndex <= 1; dropIndex++) {
                    float dropX = x + dropIndex * 4.0F;
                    renderer.line(dropX + 1.0F, y + 4.0F, dropX - 1.0F, y + 9.0F, 1.6F, accent);
                }
                break;
            case THUNDER:
                this.drawCloud(renderer, x, y - 3.0F, accent);
                renderer.line(x + 1.5F, y + 2.0F, x - 2.5F, y + 6.0F, 1.9F, brightAccent);
                renderer.line(x - 2.5F, y + 6.0F, x + 1.5F, y + 6.0F, 1.9F, brightAccent);
                renderer.line(x + 1.5F, y + 6.0F, x - 2.5F, y + 11.0F, 1.9F, brightAccent);
                break;
            case CLEAR:
                renderer.circle(x, y, 4.5F, brightAccent);
                for (int ray = 0; ray < 8; ray++) {
                    double angle = ray * Math.PI / 4.0;
                    float cos = (float) Math.cos(angle);
                    float sin = (float) Math.sin(angle);
                    renderer.line(x + cos * 6.5F, y + sin * 6.5F, x + cos * 9.0F, y + sin * 9.0F, 1.6F, accent);
                }
        }
    }

    private void drawCloud(NanoVGRenderer renderer, float x, float y, int color) {
        renderer.rect(x - 7.0F, y - 1.0F, 14.0F, 5.0F, 2.5F, color);
        renderer.circle(x - 4.5F, y + 1.0F, 4.0F, color);
        renderer.circle(x + 4.5F, y + 1.0F, 4.0F, color);
        renderer.circle(x, y - 2.5F, 5.0F, color);
    }

    static {
        baseToastHeight = 30.0F;
        toastWidth = 168.0F;
        weatherIconWidth = 26.0F;
        subtitleFontSize = 11.0F;
        titleFontSize = 13.5F;
        toastSpacing = 6.0F;
        detailedToastHeight = 42.0F;
        compactToastHeight = 30.0F;
        textHorizontalPadding = 12.0F;
    }
}
