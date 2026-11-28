package com.drdonut.modules;

import com.drdonut.SixSevenClient;
import net.fabricmc.fabric.api.client.screen.v1.ScreenEvents;
import net.fabricmc.fabric.api.client.screen.v1.ScreenMouseEvents;
import net.fabricmc.fabric.api.client.screen.v1.ScreenEvents.AfterInit;
import net.fabricmc.fabric.api.client.screen.v1.ScreenEvents.AfterRender;
import net.fabricmc.fabric.api.client.screen.v1.ScreenMouseEvents.AllowMouseClick;
import net.minecraft.client.gui.screen.ingame.Generic3x3ContainerScreen;

public final class GambleRiggerScreenHooks {

    private GambleRiggerScreenHooks() {
    }

    public static void register() {
        ScreenEvents.AFTER_INIT.register((AfterInit) (client, screen, scaledWidth, scaledHeight) -> {
            if (screen instanceof Generic3x3ContainerScreen generic3x3ContainerScreen) {
                GambleRigger gambleRigger = SixSevenClient.modules() == null ? null : SixSevenClient.modules().gambleRigger;
                if (gambleRigger != null && gambleRigger.isEnabled()) {
                    GambleRiggerOverlay gambleRiggerOverlay = new GambleRiggerOverlay(generic3x3ContainerScreen, gambleRigger);
                    ScreenEvents.afterRender(screen).register((AfterRender) (renderedScreen, drawContext, mouseX, mouseY, tickDelta) -> gambleRiggerOverlay.render(drawContext, mouseX, mouseY));
                    ScreenMouseEvents.allowMouseClick(screen).register((AllowMouseClick) (clickedScreen, click) -> !gambleRiggerOverlay.mouseClicked(click.comp_4798(), click.comp_4799(), click.button()));
                }
            }
        });
    }
}
