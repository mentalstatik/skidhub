package dev.nova.client.screen.render;

import dev.nova.client.auth.AuthenticationState;
import dev.nova.client.network.NetworkGuard;
import dev.nova.client.screen.NovaClickGui;
import dev.nova.client.screen.theme.NovaTheme;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import net.minecraft.text.MutableText;

public final class ClickGuiBranding {
    private static final String A = "larp-tabs";
    private static final String C = "textures/gui/discord-icon.png";
    private static final int B = 144;

    private ClickGuiBranding() {
    }

    public static void B(Object object, Object object2, int n, int n2, int n3, int n4) {
        try {
            Class<?> clazz = object.getClass();
            Class<?> clazz2 = object2.getClass();
            Object object3 = ClickGuiBranding.A("net.minecraft.client.gl.RenderPipelines", "GUI_TEXTURED_PREMULTIPLIED_ALPHA").get(null);
            Object object4 = ClickGuiBranding.A(clazz, "CORE_LOGO_TEXTURE").get(null);
            Object object5 = ClickGuiBranding.B(A, C);
            Object object6 = ClickGuiBranding.A(clazz, "textRenderer").get(object);
            Method method = ClickGuiBranding.A(clazz2, "drawTexture", 12);
            Method method2 = ClickGuiBranding.A(clazz2, "drawText", 6);
            Method method3 = ClickGuiBranding.A(clazz, "fillRound", 7);
            Method method4 = ClickGuiBranding.A(clazz, "drawRoundOutline", 9);
            Method method5 = ClickGuiBranding.A(clazz, "withAlpha", 2);
            Method method6 = ClickGuiBranding.A(clazz, "frame", 0);
            Method method7 = ClickGuiBranding.A(clazz, "moduleGroupTitle", 0);
            Method method8 = ClickGuiBranding.A(clazz, "sidebarGeneralHeadingY", 0);
            Method method9 = ClickGuiBranding.A(object6.getClass(), "getWidth", 1);
            Object object7 = NetworkGuard.invoke(method6, object, new Object[0]);
            NovaTheme.State state = NovaTheme.D();
            int n5 = NovaTheme.A();
            int n6 = 0xFF000000 | state.P;
            int n7 = 0xFF000000 | state.P;
            int n8 = 0xFF000000 | state.J;
            MutableText mutableText = NovaClickGui.F("Nova Client");
            Object[] objectArray = new Object[]{mutableText};
            int n9 = n + Math.max(10, (144 - (27 + (Integer)NetworkGuard.invoke(method9, object6, objectArray))) / 2);
            int n10 = n2 + 12;
            Object[] objectArray2 = new Object[]{object3, object4, n9, n10, Float.valueOf(331.0f), Float.valueOf(386.0f), 20, 15, 612, 467, 1254, 1254};
            Object object8 = NetworkGuard.invoke(method, object2, objectArray2);
            Object[] objectArray3 = new Object[]{object6, mutableText, n9 + 27, n10 + 3, n6, false};
            Object object9 = NetworkGuard.invoke(method2, object2, objectArray3);
            Object object10 = ClickGuiBranding.A("MODULES");
            Object[] objectArray4 = new Object[]{object10};
            int n11 = (Integer)NetworkGuard.invoke(method9, object6, objectArray4);
            Object[] objectArray5 = new Object[]{object6, object10, n + (144 - n11) / 2 + 1, n2 + 43, n8, false};
            Object object11 = NetworkGuard.invoke(method2, object2, objectArray5);
            int n12 = (Integer)NetworkGuard.invoke(method8, object, new Object[0]);
            Object object12 = ClickGuiBranding.A("GENERAL");
            Object[] objectArray6 = new Object[]{object12};
            int n13 = (Integer)NetworkGuard.invoke(method9, object6, objectArray6);
            Object[] objectArray7 = new Object[]{object6, object12, n + (144 - n13) / 2 + 1, n12, n8, false};
            Object object13 = NetworkGuard.invoke(method2, object2, objectArray7);
            int n14 = n + 10;
            int n15 = ((int[])object7)[3];
            int n16 = n2 + n15 - 31;
            Object[] objectArray8 = new Object[]{state.I, 236};
            int n17 = (Integer)NetworkGuard.invoke(method5, object, objectArray8);
            Object[] objectArray9 = new Object[]{state.H, 102};
            int n18 = (Integer)NetworkGuard.invoke(method5, object, objectArray9);
            Object[] objectArray10 = new Object[]{object2, n14, n16, 124, 22, 7, n17};
            Object object14 = NetworkGuard.invoke(method3, object, objectArray10);
            Object[] objectArray11 = new Object[]{object2, n14, n16, 124, 22, 7, n18, n17, 1};
            Object object15 = NetworkGuard.invoke(method4, object, objectArray11);
            MutableText mutableText2 = NovaClickGui.B("trillium.solutions");
            Object[] objectArray12 = new Object[]{mutableText2};
            int n19 = n14 + Math.max(6, (124 - (20 + (Integer)NetworkGuard.invoke(method9, object6, objectArray12))) / 2);
            Object[] objectArray13 = new Object[]{object3, object5, n19, n16 + 4, Float.valueOf(0.0f), Float.valueOf(0.0f), 14, 14, 72, 72, 72, 72};
            Object object16 = NetworkGuard.invoke(method, object2, objectArray13);
            Object[] objectArray14 = new Object[]{object6, mutableText2, n19 + 20, n16 + 7, n6, false};
            Object object17 = NetworkGuard.invoke(method2, object2, objectArray14);
            int n20 = n + 144 + 14;
            int n21 = ((int[])object7)[2] - 144 - 28;
            int n22 = n20 + Math.max(0, (n21 - Math.min(240, Math.max(200, n21 - 110))) / 2);
            Object[] objectArray15 = new Object[]{state.I, 240};
            int n23 = (Integer)NetworkGuard.invoke(method5, object, objectArray15);
            Object[] objectArray16 = new Object[]{object2, n22 + 6, n2 + 12, 15, 15, 7, n23};
            Object object18 = NetworkGuard.invoke(method3, object, objectArray16);
            Object[] objectArray17 = new Object[]{object6, NovaClickGui.C("\uf002"), n22 + 8, n2 + 15, n8, false};
            Object object19 = NetworkGuard.invoke(method2, object2, objectArray17);
            Object object20 = ClickGuiBranding.A(clazz, "searchText").get(object);
            Object object21 = ClickGuiBranding.A(clazz, "searchBox").get(object);
            if ((String)object20 != null && ((String)object20).isBlank() && object21 != null && !((Boolean)NetworkGuard.invoke(ClickGuiBranding.A(object21.getClass(), "isFocused", 0), object21, new Object[0])).booleanValue()) {
                Object[] objectArray18 = new Object[]{object6, ClickGuiBranding.A("CRACKEDBYLOREX"), n22 + 26, n2 + 16, n8, false};
                Object object22 = NetworkGuard.invoke(method2, object2, objectArray18);
            }
            Object object23 = NetworkGuard.invoke(method7, object, new Object[0]);
            Object[] objectArray19 = new Object[]{object6, ClickGuiBranding.A((String)object23), n20, n2 + 42, n7, false};
            Object object24 = NetworkGuard.invoke(method2, object2, objectArray19);
            return;
        }
        catch (ReflectiveOperationException reflectiveOperationException) {
            RuntimeException runtimeException = new RuntimeException("Failed to render polished header", reflectiveOperationException);
            throw runtimeException;
        }
    }

    public static void A(Object object, Object object2, int n, int n2, int n3, int n4) {
        if (!AuthenticationState.isAuthenticated()) {
            return;
        }
        try {
            Object object3;
            Class<?> clazz = object.getClass();
            Class<?> clazz2 = object2.getClass();
            Object object4 = ClickGuiBranding.A(clazz, "textRenderer").get(object);
            Method method = ClickGuiBranding.A(clazz, "withAlpha", 2);
            Method method2 = ClickGuiBranding.A(clazz, "fillRound", 7);
            Method method3 = ClickGuiBranding.A(clazz, "drawRoundOutline", 9);
            Method method4 = ClickGuiBranding.A(clazz2, "drawText", 6);
            Method method5 = ClickGuiBranding.A(object4.getClass(), "getWidth", 1);
            Method method6 = ClickGuiBranding.A(clazz, "formatRemaining", 1);
            long l = AuthenticationState.getRemainingMillis();
            NovaTheme.State state = NovaTheme.D();
            int n5 = NovaTheme.A();
            if (l < 0L) {
                object3 = "LICENSE  LIFETIME";
            } else {
                Object[] objectArray = new Object[]{l};
                object3 = "LICENSE  " + String.valueOf(NetworkGuard.invoke(method6, object, objectArray)).toUpperCase();
            }
            Object[] objectArray = new Object[]{NovaClickGui.B((String)object3)};
            int n6 = Math.min(142, (Integer)NetworkGuard.invoke(method5, object4, objectArray) + 24);
            int n7 = n + n3 - 14 - n6;
            int n8 = n2 + 38;
            Object[] objectArray2 = new Object[]{state.L, 228};
            int n9 = (Integer)NetworkGuard.invoke(method, object, objectArray2);
            Object[] objectArray3 = new Object[]{state.F, 98};
            int n10 = (Integer)NetworkGuard.invoke(method, object, objectArray3);
            Object[] objectArray4 = new Object[]{object2, n7, n8, n6, 16, 5, n9};
            Object object5 = NetworkGuard.invoke(method2, object, objectArray4);
            Object[] objectArray5 = new Object[]{object2, n7, n8, n6, 16, 5, n10, n9, 1};
            Object object6 = NetworkGuard.invoke(method3, object, objectArray5);
            Object[] objectArray6 = new Object[7];
            objectArray6[0] = object2;
            objectArray6[1] = n7 + 8;
            objectArray6[2] = n8 + 7;
            objectArray6[3] = 3;
            objectArray6[4] = 3;
            objectArray6[5] = 2;
            Object[] objectArray7 = new Object[]{n5, 210};
            objectArray6[6] = (Integer)NetworkGuard.invoke(method, object, objectArray7);
            Object object7 = NetworkGuard.invoke(method2, object, objectArray6);
            Object[] objectArray8 = new Object[]{object4, ClickGuiBranding.A((String)object3), n7 + 16, n8 + 4, 0xFF000000 | state.J, false};
            Object object8 = NetworkGuard.invoke(method4, object2, objectArray8);
            return;
        }
        catch (ReflectiveOperationException reflectiveOperationException) {
            RuntimeException runtimeException = new RuntimeException("Failed to render key badge", reflectiveOperationException);
            throw runtimeException;
        }
    }

    private static Object A(String string) throws ReflectiveOperationException {
        return NovaClickGui.B(string);
    }

    private static Object B(String string, String string2) throws ReflectiveOperationException {
        Class<?> clazz = dev.nova.client.loader.MappedReflection.forName("net.minecraft.util.Identifier");
        Class[] classArray = new Class[]{String.class, String.class};
        Method method = dev.nova.client.loader.MappedReflection.getMethod(clazz, "of", classArray);
        Object[] objectArray = new Object[]{string, string2};
        return NetworkGuard.invoke(method, null, objectArray);
    }

    private static Field A(String string, String string2) throws ReflectiveOperationException {
        Field field = dev.nova.client.loader.MappedReflection.getDeclaredField(dev.nova.client.loader.MappedReflection.forName(string), string2);
        field.setAccessible(true);
        return field;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static Field A(Class<?> clazz, String string) throws ReflectiveOperationException {
        while (true) {
            if (clazz == null) {
                NoSuchFieldException noSuchFieldException = new NoSuchFieldException(string);
                throw noSuchFieldException;
            }
            try {
                Field field = dev.nova.client.loader.MappedReflection.getDeclaredField(clazz, string);
                field.setAccessible(true);
                return field;
            }
            catch (NoSuchFieldException noSuchFieldException2) {
                Class<?> clazz2 = clazz.getSuperclass();
                clazz = clazz2;
                continue;
            }
        }
    }

    /*
     * Enabled aggressive block sorting
     */
    private static Method A(Class<?> clazz, String string, int n) throws ReflectiveOperationException {
        Method exactRenderMethod = GuiRenderMethods.resolve(clazz, string, n);
        if (exactRenderMethod != null) return exactRenderMethod;
        // Interface methods (for example Element.isFocused on a TextFieldWidget) are not
        // declared on the concrete class, so check the public method set first.
        for (Method method : clazz.getMethods()) {
            if (dev.nova.client.loader.MappedReflection.matchesName(method, string) && method.getParameterCount() == n) {
                method.setAccessible(true);
                return method;
            }
        }
        while (true) {
            if (clazz == null) {
                NoSuchMethodException noSuchMethodException = new NoSuchMethodException(string);
                throw noSuchMethodException;
            }
            Method[] methodArray = clazz.getDeclaredMethods();
            for (int i = 0; i < methodArray.length; ++i) {
                Method method;
                int n2;
                Method method2 = methodArray[i];
                Method method3 = method2;
                Method method4 = method3;
                String string2 = method4.getName();
                boolean bl = dev.nova.client.loader.MappedReflection.matchesName(method4, string);
                if (!bl || (n2 = (method = method3).getParameterCount()) != n) continue;
                method3.setAccessible(true);
                return method3;
            }
            Class<?> clazz2 = clazz.getSuperclass();
            clazz = clazz2;
        }
    }
}

