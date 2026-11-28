package dev.nova.client.screen;

import dev.nova.client.config.NovaSettings;
import dev.nova.client.network.NetworkGuard;
import dev.nova.client.screen.theme.NovaTheme;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

public final class ThemeControlsBridge {
    private ThemeControlsBridge() {
    }

    public static void A(Object object, int n, int n2, int n3) {
        try {
            int n4;
            Class<?> clazz = object.getClass();
            Class<?> clazz2 = dev.nova.client.loader.MappedReflection.forName("dev.nova.client.screen.NovaClickGui$SettingButton");
            Class[] classArray = new Class[]{clazz, Integer.TYPE, Integer.TYPE, Integer.TYPE, Integer.TYPE, String.class, Boolean.TYPE, Boolean.TYPE, Runnable.class};
            Constructor<?> constructor = clazz2.getDeclaredConstructor(classArray);
            constructor.setAccessible(true);
            Method method = ThemeControlsBridge.A(clazz, "addDrawableChild", 1);
            Method method2 = ThemeControlsBridge.A(clazz, "selectTheme", 1);
            int n5 = Math.max(240, n3 - 20);
            int n6 = (n5 - 8) / 2;
            for (int i = 0; i < (n4 = NovaTheme.E()); ++i) {
                int n7;
                int n8;
                int n9 = i - 1;
                int n10 = Math.max(0, n9);
                int n11 = n10 % 2;
                if (i == 0) {
                    n8 = 0;
                } else {
                    int n12 = n10 / 2;
                    n8 = 1 + n12;
                }
                if (i == 0) {
                    n7 = n + 10;
                } else {
                    int n13 = n + 10;
                    int n14 = n6 + 8;
                    int n15 = n11 * n14;
                    n7 = n13 + n15;
                }
                int n16 = n2 + 34;
                int n17 = n8 * 34;
                int n18 = n16 + n17;
                int n19 = i == 0 ? n5 : n6;
                int n20 = NovaSettings.getThemeIndex2();
                boolean bl = n20 == i;
                final int themeIndex = i;
                Runnable runnable = () -> {
                    try {
                        Object[] objectArray = new Object[]{themeIndex};
                        Object object2 = NetworkGuard.invoke(method2, object, objectArray);
                    }
                    catch (ReflectiveOperationException reflectiveOperationException) {
                        RuntimeException runtimeException = new RuntimeException(reflectiveOperationException);
                        throw runtimeException;
                    }
                };
                Object[] objectArray = new Object[9];
                objectArray[0] = object;
                Integer n21 = n7;
                objectArray[1] = n21;
                Integer n22 = n18;
                objectArray[2] = n22;
                Integer n23 = n19;
                objectArray[3] = n23;
                Integer n24 = 28;
                objectArray[4] = n24;
                String string = NovaTheme.B(i);
                objectArray[5] = string;
                Boolean bl2 = bl;
                objectArray[6] = bl2;
                Boolean bl3 = false;
                objectArray[7] = bl3;
                objectArray[8] = runnable;
                Object object2 = NetworkGuard.construct(constructor, objectArray);
                Object[] objectArray2 = new Object[]{object2};
                Object object3 = NetworkGuard.invoke(method, object, objectArray2);
            }
            return;
        }
        catch (ReflectiveOperationException reflectiveOperationException) {
            RuntimeException runtimeException = new RuntimeException("Failed to build theme controls", reflectiveOperationException);
            throw runtimeException;
        }
    }

    /*
     * Enabled aggressive block sorting
     */
    private static Method A(Class<?> clazz, String string, int n) throws NoSuchMethodException {
        block0: while (true) {
            if (clazz == null) {
                NoSuchMethodException noSuchMethodException = new NoSuchMethodException(string);
                throw noSuchMethodException;
            }
            Method[] methodArray = clazz.getDeclaredMethods();
            int n2 = 0;
            while (true) {
                if (n2 < methodArray.length) {
                    Method method;
                    int n3;
                    Method method2 = methodArray[n2];
                    Method method3 = method2;
                    Method method4 = method3;
                    String string2 = method4.getName();
                    boolean bl = dev.nova.client.loader.MappedReflection.matchesName(method4, string);
                    if (bl && (n3 = (method = method3).getParameterCount()) == n) {
                        method3.setAccessible(true);
                        return method3;
                    }
                } else {
                    Class<?> clazz2 = clazz.getSuperclass();
                    clazz = clazz2;
                    continue block0;
                }
                ++n2;
            }
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static Field A(Class<?> clazz, String string) throws NoSuchFieldException {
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
}

