package com.zenya.utils;

/** @deprecated Use {@link PvpInputManager}; retained for older module calls. */
@Deprecated
public final class MouseSimulation {
    public static void mousePress(int keyCode) {
        if (keyCode == 0) PvpInputManager.holdMouse("legacy", PvpInputManager.MouseButton.ATTACK);
        else if (keyCode == 1) PvpInputManager.holdMouse("legacy", PvpInputManager.MouseButton.USE);
    }

    public static void mouseRelease(int keyCode) {
        PvpInputManager.release("legacy");
    }

    public static void mouseClick(int keyCode, int millis) {
        int ticks = Math.max(1, (int) Math.ceil(Math.max(1, millis) / 50.0));
        if (keyCode == 0) PvpInputManager.tapMouse("legacy", PvpInputManager.MouseButton.ATTACK, ticks);
        else if (keyCode == 1) PvpInputManager.tapMouse("legacy", PvpInputManager.MouseButton.USE, ticks);
    }

    public static void mouseClick(int keyCode) {
        mouseClick(keyCode, 35);
    }
}
