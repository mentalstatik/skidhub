package dev.nova.client.overlay;

import dev.nova.client.network.NetworkGuard;
import dev.nova.client.overlay.PaperAndBlackjackOverlay;

public final class BlackjackOverlayState {
    private static int A = -1;
    private static String C = "";
    private static long B;

    private BlackjackOverlayState() {
    }

    public static String G(Object object) {
        String string;
        if (object == null) {
            BlackjackOverlayState.A();
            return "";
        }
        boolean bl = BlackjackOverlayState.I(object);
        if (!BlackjackOverlayState.E(object)) {
            if (bl) {
                String string2 = PaperAndBlackjackOverlay.G(object);
            }
            BlackjackOverlayState.A();
            return "";
        }
        if (bl && !(string = PaperAndBlackjackOverlay.G(object)).isEmpty()) {
            return string;
        }
        int n = BlackjackOverlayState.A(object);
        if (n != -1) {
            A = n;
            C = BlackjackOverlayState.A(BlackjackOverlayState.C(object));
            B = System.currentTimeMillis();
            return "Forced " + C;
        }
        String string3 = BlackjackOverlayState.F(object);
        if (!string3.isEmpty()) {
            BlackjackOverlayState.A();
            return string3;
        }
        String string4 = BlackjackOverlayState.D(object);
        if (!string4.isEmpty()) {
            BlackjackOverlayState.A();
            return "No queued force | " + string4;
        }
        BlackjackOverlayState.A();
        return "No queued force";
    }

    private static void A() {
        A = -1;
        C = "";
    }

    private static String D(Object object) {
        int n = BlackjackOverlayState.B(object);
        if (n == -1) {
            return "";
        }
        int n2 = BlackjackOverlayState.H(object);
        String string = "Real Card: " + BlackjackOverlayState.A(n);
        if (n2 != -1) {
            string = string + " | Forced Card: " + BlackjackOverlayState.A(n2);
        }
        return string;
    }

    private static boolean E(Object object) {
        try {
            boolean bl = dev.nova.client.loader.MappedReflection.getField(object.getClass(), "enabled").getBoolean(object);
            return bl;
        }
        catch (ReflectiveOperationException reflectiveOperationException) {
            return false;
        }
    }

    private static boolean I(Object object) {
        boolean bl = object != null && "dev.nova.client.module.rigging.RussianRouletteRig".equals(object.getClass().getName());
        return bl;
    }

    private static int A(Object object) {
        return BlackjackOverlayState.B(object, "getPendingValue");
    }

    private static String C(Object object) {
        return BlackjackOverlayState.A(object, "pendingLabel");
    }

    private static int B(Object object) {
        return BlackjackOverlayState.B(object, "getOverlayRealValue");
    }

    private static int H(Object object) {
        return BlackjackOverlayState.B(object, "getOverlayForcedValue");
    }

    private static String F(Object object) {
        return BlackjackOverlayState.A(object, "getOverlayNotice").trim();
    }

    private static int B(Object object, String string) {
        try {
            int n = (Integer)NetworkGuard.invoke(dev.nova.client.loader.MappedReflection.getMethod(object.getClass(), string, new Class[0]), object, new Object[0]);
            return n;
        }
        catch (ReflectiveOperationException reflectiveOperationException) {
            return -1;
        }
    }

    private static String A(Object object, String string) {
        try {
            Object object2 = NetworkGuard.invoke(dev.nova.client.loader.MappedReflection.getMethod(object.getClass(), string, new Class[0]), object, new Object[0]);
            String string2 = object2 == null ? "" : object2.toString();
            return string2;
        }
        catch (ReflectiveOperationException reflectiveOperationException) {
            return "";
        }
    }

    private static String A(int n) {
        String string = n == 1 ? "1/11" : String.valueOf(n);
        return string;
    }

    private static String A(String string) {
        String string2 = string == null || string.trim().isEmpty() ? "?" : string.trim();
        return string2;
    }
}

