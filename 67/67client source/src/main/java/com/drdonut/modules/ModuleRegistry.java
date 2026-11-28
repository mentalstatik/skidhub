package com.drdonut.modules;

import com.drdonut.module.Category;
import com.drdonut.module.Module;
import com.drdonut.module.ModuleManager;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.BooleanSupplier;

public class ModuleRegistry extends HudComponent {

    private static final float ENTRY_HEIGHT;

    private static final float FONT_SIZE;

    private static final float PADDING;

    private static final float BAR_WIDTH;

    private final ModuleManager moduleManager;

    private final HudRenderer hudRenderer;

    private final ThemeManager themes;

    private final Map<Module, EasedFloat> animations = new HashMap<>();

    public ModuleRegistry(ModuleManager moduleManager, HudRenderer hudRenderer, ThemeManager themeManager, BooleanSupplier booleanSupplier) {
        super("arraylist", 1.0F, 0.008F, booleanSupplier);
        this.moduleManager = moduleManager;
        this.hudRenderer = hudRenderer;
        this.themes = themeManager;
    }

    private List<Module> animatedEntries(NanoVGRenderer renderer) {
        ArrayList<Module> entries = new ArrayList<>();
        for (Module module : this.moduleManager.all()) {
            if (module.getCategory() != Category.CLIENT) {
                EasedFloat easedFloat = this.animations.computeIfAbsent(module, cachedModule -> new EasedFloat(240.0F, cachedModule.isEnabled() ? 1.0F : 0.0F, EasingFunction.EASE_OUT_CUBIC));
                easedFloat.setTarget(module.isEnabled() ? 1.0F : 0.0F);
                if (module.isEnabled() || easedFloat.value() > 0.01F) {
                    entries.add(module);
                }
            }
        }
        entries.sort(Comparator.<Module>comparingDouble(candidate -> renderer.textWidth(candidate.getName(), 13.5F)).reversed());
        return entries;
    }

    @Override
    public float measureWidth(NanoVGRenderer renderer) {
        float maxWidth = 40.0F;
        for (Module module : this.animatedEntries(renderer)) {
            maxWidth = Math.max(maxWidth, renderer.textWidth(module.getName(), 13.5F) + 16.0F + 2.5F + 2.0F);
        }
        return maxWidth;
    }

    @Override
    public float measureHeight(NanoVGRenderer renderer) {
        float totalHeight = 0.0F;
        for (Module module : this.animatedEntries(renderer)) {
            totalHeight += 20.0F * this.animations.get(module).value();
        }
        return Math.max(20.0F, totalHeight);
    }

    @Override
    public void render(NanoVGRenderer renderer, float mouseX, float mouseY, float width, float height) {
        ClientTheme clientTheme = this.themes.current();
        boolean themeSynced = this.hudRenderer.themeSync.get();
        boolean rightAnchored = this.rightAnchored();
        float cursorY = mouseY;
        for (Module module : this.animatedEntries(renderer)) {
            float eased = this.animations.get(module).value();
            if (!(eased <= 0.01F)) {
                int accentColor = themeSynced ? clientTheme.accent() : this.hudRenderer.listColor.get();
                int brightColor = themeSynced ? clientTheme.accentBright() : ArgbColorMath.lighten(accentColor, 0.35F);
                float nameWidth = renderer.textWidth(module.getName(), 13.5F);
                float rowWidth = nameWidth + 16.0F + 2.5F + 2.0F;
                float easeOffset = (1.0F - eased) * (rowWidth + 12.0F) * (rightAnchored ? 1 : -1);
                float rowX = Math.round((rightAnchored ? mouseX + width - rowWidth : mouseX) + easeOffset);
                float rowY = Math.round(cursorY);
                renderer.save();
                renderer.alpha(eased);
                renderer.rectGradient(rowX, rowY, rowWidth, 20.0F, 5.0F, ArgbColorMath.withAlpha(-15330788, 0.86F), ArgbColorMath.withAlpha(-15791084, 0.86F), true);
                float barX = rightAnchored ? rowX + rowWidth - 2.5F : rowX;
                renderer.glow(barX - 1.0F, rowY + 2.0F, 4.5F, 16.0F, 2.0F, 3.0F, ArgbColorMath.withAlpha(accentColor, 0.35F));
                renderer.rect(barX, rowY + 2.0F, 2.5F, 16.0F, 1.25F, accentColor);
                float textX = Math.round(rightAnchored ? rowX + 8.0F : rowX + 2.5F + 2.0F + 8.0F - 2.0F);
                renderer.textGradient(module.getName(), textX, rowY + 10.0F, 13.5F, brightColor, accentColor);
                renderer.restore();
                cursorY += 20.0F * eased;
            }
        }
    }

    static {
        BAR_WIDTH = 2.5F;
        PADDING = 8.0F;
        FONT_SIZE = 13.5F;
        ENTRY_HEIGHT = 20.0F;
    }
}
