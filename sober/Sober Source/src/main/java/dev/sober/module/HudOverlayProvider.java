package dev.sober.module;

import dev.sober.gui.OverlayCanvas;

public interface HudOverlayProvider {
   boolean isHudOverlayEnabled();

   void renderHudOverlay(OverlayCanvas var1, float var2, float var3);
}
