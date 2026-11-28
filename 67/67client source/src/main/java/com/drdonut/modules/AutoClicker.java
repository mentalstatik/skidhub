package com.drdonut.modules;

import com.drdonut.mixin.MinecraftAccessor;
import com.drdonut.module.Category;
import com.drdonut.module.Module;
import java.nio.charset.StandardCharsets;
import net.minecraft.client.MinecraftClient;

public class AutoClicker extends Module {

    public final BoolSetting clickInScreens = this.addSetting(new BoolSetting("While In Screens", "Whether to click while a screen is open.", true));

    public final ModeSetting leftClickMode = this.addSetting(new ModeSetting("Left Click Mode", "The method of clicking for left clicks.", "Press", "Disabled", "Hold", "Press"));

    public final NumberSetting leftClickDelay = this.addSetting(new NumberSetting("Left Click Delay", "Delay between left clicks in ticks.", 2.0, 0.0, 60.0, 1.0, " ticks"));

    public final ModeSetting rightClickMode = this.addSetting(new ModeSetting("Right Click Mode", "The method of clicking for right clicks.", "Press", "Disabled", "Hold", "Press"));

    public final NumberSetting rightClickDelay = this.addSetting(new NumberSetting("Right Click Delay", "Delay between right clicks in ticks.", 2.0, 0.0, 60.0, 1.0, " ticks"));

    private int leftClickTicks;

    private int rightClickTicks;

    public AutoClicker() {
        super("AutoClicker", "Automatically clicks.", Category.MISC);
        this.leftClickDelay.visibleWhen(() -> this.leftClickMode.is("Press"));
        this.rightClickDelay.visibleWhen(() -> this.rightClickMode.is("Press"));
    }

    @Override
    protected void onEnable() {
        this.leftClickTicks = 0;
        this.rightClickTicks = 0;
        this.release();
    }

    @Override
    protected void onDisable() {
        this.release();
    }

    private void release() {
        MinecraftClient client = MinecraftClient.getInstance();
        if (client.options != null) {
            client.options.attackKey.setPressed(false);
            client.options.useKey.setPressed(false);
        }
    }

    @Override
    public void onTick() {
        MinecraftClient client = MinecraftClient.getInstance();
        if (client.player != null && (this.clickInScreens.get() || client.currentScreen == null)) {
            switch((String) this.leftClickMode.get()) {
                case "Hold":
                    client.options.attackKey.setPressed(true);
                    break;
                case "Press":
                    this.leftClickTicks++;
                    if (this.leftClickTicks > this.leftClickDelay.getInt()) {
                        this.leftClick(client);
                        this.leftClickTicks = 0;
                    }
            }
            switch((String) this.rightClickMode.get()) {
                case "Hold":
                    client.options.useKey.setPressed(true);
                    break;
                case "Press":
                    this.rightClickTicks++;
                    if (this.rightClickTicks > this.rightClickDelay.getInt()) {
                        this.rightClick(client);
                        this.rightClickTicks = 0;
                    }
            }
        }
    }

    private void leftClick(MinecraftClient client) {
        if (((MinecraftAccessor) client).sixsevenclient$getAttackCooldown() == 10000) {
            ((MinecraftAccessor) client).sixsevenclient$setAttackCooldown(0);
        }
        client.options.attackKey.setPressed(true);
        ((MinecraftAccessor) client).sixsevenclient$startAttack();
        client.options.attackKey.setPressed(false);
    }

    private void rightClick(MinecraftClient client) {
        ((MinecraftAccessor) client).sixsevenclient$startUseItem();
    }
}
