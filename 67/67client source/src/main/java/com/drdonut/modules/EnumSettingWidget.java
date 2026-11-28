package com.drdonut.modules;

import java.util.ArrayList;
import java.util.List;

public class EnumSettingWidget extends SettingWidget {

    private static final float ROW_HEIGHT = 16.0F;

    private static final float FONT_SIZE = 12.5F;

    private static final float OPTION_GAP = 10.0F;

    private final ModeSetting setting;

    private final List<float[]> optionBounds = new ArrayList<>();

    private int rowCount = 1;

    public EnumSettingWidget(ThemeManager themeManager, ModeSetting modeSetting) {
        super(themeManager, modeSetting);
        this.setting = modeSetting;
    }

    @Override
    public float height(NanoVGRenderer renderer) {
        return 17.0F + this.rowCount * 16.0F + 3.0F;
    }

    @Override
    public void render(NanoVGRenderer renderer, float mouseX, float mouseY) {
        ClientTheme clientTheme = this.theme();
        renderer.text(this.setting.getName(), this.x, this.y + 8.0F, 12.5F, clientTheme.textMuted());
        this.optionBounds.clear();
        float optionX = this.x;
        float optionY = this.y + 17.0F + 8.0F;
        this.rowCount = 1;
        for (String mode : this.setting.getModes()) {
            float optionWidth = renderer.textWidth(mode, 12.5F);
            if (optionX + optionWidth > this.x + this.width && optionX > this.x) {
                optionX = this.x;
                optionY += 16.0F;
                this.rowCount++;
            }
            boolean selected = this.setting.is(mode);
            boolean hovered = mouseX >= optionX && mouseX <= optionX + optionWidth && mouseY >= optionY - 8.0F && mouseY <= optionY + 8.0F;
            if (selected) {
                renderer.textGradient(mode, optionX, optionY, 12.5F, clientTheme.accentBright(), clientTheme.accent());
            } else {
                renderer.text(mode, optionX, optionY, 12.5F, hovered ? clientTheme.textPrimary() : clientTheme.textDisabled());
            }
            this.optionBounds.add(new float[] { optionX, optionY - 8.0F, optionWidth });
            optionX += optionWidth + 10.0F;
        }
    }

    @Override
    public boolean mouseClicked(float mouseX, float mouseY, int button) {
        if (button != 0) {
            return false;
        }
        List modes = this.setting.getModes();
        for (int index = 0; index < this.optionBounds.size() && index < modes.size(); index++) {
            float[] bounds = this.optionBounds.get(index);
            if (mouseX >= bounds[0] && mouseX <= bounds[0] + bounds[2] && mouseY >= bounds[1] && mouseY <= bounds[1] + 16.0F) {
                this.setting.set((String) modes.get(index));
                GuiSoundPlayer.select();
                return true;
            }
        }
        return false;
    }
}
