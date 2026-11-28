package com.drdonut.modules;

import com.drdonut.module.Category;
import com.drdonut.module.Module;
import com.drdonut.module.ModuleManager;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class ModuleCategoryPanel extends ClickGuiPanel {

    private static final float moduleSpacing = 3.0F;

    private static final float contentPadding = 6.0F;

    private final Category category;

    private final List<ModuleSettingsPanel> moduleWidgets = new ArrayList<>();

    private String filter = "";

    public ModuleCategoryPanel(Category category, ModuleManager moduleManager, ThemeManager themeManager, ClickGuiLayout clickGuiLayout) {
        super(themeManager, clickGuiLayout.panel(category.name()));
        this.category = category;
        for (Module module : moduleManager.inCategory(category)) {
            this.moduleWidgets.add(new ModuleSettingsPanel(module, themeManager, clickGuiLayout));
        }
    }

    public void setFilter(String filterText) {
        this.filter = filterText == null ? "" : filterText.toLowerCase(Locale.ROOT).trim();
    }

    private List<ModuleSettingsPanel> filteredModules() {
        return this.filter.isEmpty() ? this.moduleWidgets : this.moduleWidgets.stream().filter(panel -> panel.module().getName().toLowerCase(Locale.ROOT).contains(this.filter)).toList();
    }

    @Override
    protected String title() {
        return this.category.getDisplayName();
    }

    @Override
    protected int iconImage() {
        return CategoryIconCache.get(this.category);
    }

    @Override
    protected float contentHeight(NanoVGRenderer renderer) {
        float height = 12.0F;
        for (ModuleSettingsPanel panel : this.filteredModules()) {
            height += panel.height(renderer) + 3.0F;
        }
        return height - 3.0F;
    }

    @Override
    protected void renderContent(NanoVGRenderer renderer, float y, float width, float height, float scrollTop, float scrollBottom) {
        float panelY = y;
        float panelWidth = 198.0F;
        for (ModuleSettingsPanel panel : this.filteredModules()) {
            float panelHeight = panel.height(renderer);
            panel.setBounds(this.panelState.x + 6.0F, panelY, panelWidth);
            if (panelY + panelHeight >= scrollTop - 20.0F && panelY <= scrollBottom + 20.0F) {
                float alpha = this.viewportFadeAlpha(panelY, panelY + panelHeight, scrollTop, scrollBottom);
                panel.render(renderer, width, height, alpha);
            }
            panelY += panelHeight + 3.0F;
        }
    }

    @Override
    public boolean mouseClicked(float mouseX, float mouseY, int button) {
        for (ModuleSettingsPanel panel : this.filteredModules()) {
            if (panel.mouseClicked(mouseX, mouseY, button)) {
                return true;
            }
        }
        return false;
    }

    @Override
    public void mouseDragged(float mouseX, float mouseY) {
        for (ModuleSettingsPanel panel : this.filteredModules()) {
            panel.mouseDragged(mouseX, mouseY);
        }
    }

    @Override
    public void mouseReleased() {
        for (ModuleSettingsPanel panel : this.filteredModules()) {
            panel.mouseReleased();
        }
    }

    @Override
    public boolean keyPressed(int keyCode) {
        for (ModuleSettingsPanel panel : this.filteredModules()) {
            if (panel.keyPressed(keyCode)) {
                return true;
            }
        }
        return false;
    }

    @Override
    public boolean charTyped(int codePoint) {
        for (ModuleSettingsPanel panel : this.filteredModules()) {
            if (panel.charTyped(codePoint)) {
                return true;
            }
        }
        return false;
    }

    @Override
    public boolean isListening() {
        for (ModuleSettingsPanel panel : this.filteredModules()) {
            if (panel.isListening()) {
                return true;
            }
        }
        return false;
    }
}
