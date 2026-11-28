package dev.nova.client.overlay;

import dev.nova.client.overlay.StandaloneOverlay;
import java.nio.file.Path;

public final class DispenserStateSnapshot {
    private static volatile boolean A;

    private DispenserStateSnapshot() {
    }

    public static boolean A(Path path) {
        try {
            Path path2 = path == null ? null : path.toAbsolutePath();
            System.out.println("[OverlayManager] Launching in-process overlay with state path: " + String.valueOf(path2));
            StandaloneOverlay.C(path2);
            A = true;
            return true;
        }
        catch (Exception exception) {
            A = false;
            System.err.println("[OverlayManager] Failed to launch in-process overlay: " + exception.getMessage());
            exception.printStackTrace();
            return false;
        }
    }

    public static boolean B(Path path) {
        return DispenserStateSnapshot.A(path);
    }

    public static boolean A() {
        return A;
    }
}

