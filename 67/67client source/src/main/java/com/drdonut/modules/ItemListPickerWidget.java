package com.drdonut.modules;

import net.minecraft.client.MinecraftClient;

public class ItemListPickerWidget extends SettingWidget {

    private static final float rowHeight;

    private final ItemListSetting itemListSetting;

    public ItemListPickerWidget(ThemeManager themeManager, ItemListSetting itemListSetting) {
        super(themeManager, itemListSetting);
        this.itemListSetting = itemListSetting;
    }

    @Override
    public float height(NanoVGRenderer nanoVGRenderer) {
        return 30.0F;
    }

    @Override
    public void render(NanoVGRenderer renderer, float mouseX, float mouseY) {
        ClientTheme clientTheme = this.theme();
        float buttonCenterY = this.y + 15.0F;
        float buttonWidth = 72.0F;
        float buttonHeight = 20.0F;
        float buttonX = this.x + this.width - buttonWidth;
        float buttonY = buttonCenterY - buttonHeight / 2.0F;
        float maxTextWidth = Math.max(0.0F, buttonX - this.x - 8.0F);
        renderer.textTruncated(this.itemListSetting.getName(), this.x, this.y + 9.0F, 12.5F, clientTheme.textPrimary(), maxTextWidth);
        String countLabel = this.itemListSetting.enabledCount() + "/" + this.itemListSetting.size() + " active";
        renderer.textTruncated(countLabel, this.x, this.y + 21.0F, 10.5F, clientTheme.textMuted(), maxTextWidth);
        boolean hovered = mouseX >= buttonX && mouseX <= buttonX + buttonWidth && mouseY >= buttonY && mouseY <= buttonY + buttonHeight;
        renderer.rectGradient(buttonX, buttonY, buttonWidth, buttonHeight, buttonHeight / 2.0F, clientTheme.headerTop(), clientTheme.headerBottom(), true);
        renderer.rectOutline(buttonX, buttonY, buttonWidth, buttonHeight, buttonHeight / 2.0F, 1.1F, ArgbColorMath.withAlpha(hovered ? clientTheme.accentBright() : clientTheme.accent(), hovered ? 0.9F : 0.4F));
        String pickLabel = "Pick";
        float pickWidth = renderer.textWidth(pickLabel, 12.0F);
        renderer.textGradient(pickLabel, buttonX + (buttonWidth - pickWidth) / 2.0F, buttonY + buttonHeight / 2.0F, 12.0F, clientTheme.accentBright(), clientTheme.accent());
    }

    @Override
    public boolean mouseClicked(float mouseX, float mouseY, int button) {
        if (button == 0 && this.contains(mouseX, mouseY)) {
            if (MinecraftClient.getInstance().currentScreen instanceof ClickGuiScreen clickGuiScreen) {
                clickGuiScreen.openIconPicker(this.itemListSetting);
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
        rowHeight = 30.0F;
    }
}
