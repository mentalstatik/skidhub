package com.drdonut.modules;

import net.minecraft.client.MinecraftClient;

public class BlockListSettingWidget extends SettingWidget {

    private static final float WIDGET_HEIGHT;

    private final BlockListSetting setting;

    public BlockListSettingWidget(ThemeManager themeManager, BlockListSetting blockListSetting) {
        super(themeManager, blockListSetting);
        this.setting = blockListSetting;
    }

    @Override
    public float height(NanoVGRenderer renderer) {
        return 30.0F;
    }

    @Override
    public void render(NanoVGRenderer renderer, float mouseX, float mouseY) {
        ClientTheme theme = this.theme();
        float buttonCenterY = this.y + 15.0F;
        float buttonWidth = 88.0F;
        float buttonHeight = 20.0F;
        float buttonX = this.x + this.width - buttonWidth;
        float buttonY = buttonCenterY - buttonHeight / 2.0F;
        float textMaxWidth = Math.max(0.0F, buttonX - this.x - 8.0F);
        renderer.textTruncated(this.setting.getName(), this.x, this.y + 9.0F, 12.5F, theme.textPrimary(), textMaxWidth);
        String statusText = this.setting.enabledCount() + "/" + this.setting.size() + " active";
        renderer.textTruncated(statusText, this.x, this.y + 21.0F, 10.5F, theme.textMuted(), textMaxWidth);
        boolean hovered = mouseX >= buttonX && mouseX <= buttonX + buttonWidth && mouseY >= buttonY && mouseY <= buttonY + buttonHeight;
        renderer.rectGradient(buttonX, buttonY, buttonWidth, buttonHeight, buttonHeight / 2.0F, theme.headerTop(), theme.headerBottom(), true);
        renderer.rectOutline(buttonX, buttonY, buttonWidth, buttonHeight, buttonHeight / 2.0F, 1.1F, ArgbColorMath.withAlpha(hovered ? theme.accentBright() : theme.accent(), hovered ? 0.9F : 0.4F));
        String buttonLabel = "Pick Block";
        float labelWidth = renderer.textWidth(buttonLabel, 12.0F);
        renderer.textGradient(buttonLabel, buttonX + (buttonWidth - labelWidth) / 2.0F, buttonY + buttonHeight / 2.0F, 12.0F, theme.accentBright(), theme.accent());
    }

    @Override
    public boolean mouseClicked(float mouseX, float mouseY, int button) {
        if (button == 0 && this.contains(mouseX, mouseY)) {
            if (MinecraftClient.getInstance().currentScreen instanceof ClickGuiScreen clickGuiScreen) {
                clickGuiScreen.openBlockPicker(this.setting);
                GuiSoundPlayer.select();
                return true;
            } else {
                return false;
            }
        } else {
            return false;
        }
    }

    static {
        WIDGET_HEIGHT = 30.0F;
    }
}
