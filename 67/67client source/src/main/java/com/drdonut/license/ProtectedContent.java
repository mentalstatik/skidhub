package com.drdonut.license;

import org.slf4j.Logger;

public final class ProtectedContent {

    private static volatile byte[] key;

    private ProtectedContent() {
    }

    public static void init(byte[] contentKey) {
        if (contentKey != null && contentKey.length == 32) {
            key = (byte[]) contentKey.clone();
        }
    }

    public static <T> T load(Class<T> iface, String implFqcn, Logger log) {
        try {
            return iface.cast(Class.forName(implFqcn).getDeclaredConstructor().newInstance());
        } catch (Exception e) {
            throw new LicenseException("cannot load " + implFqcn, e);
        }
    }

    public static void activate(Logger log, String className) {
        try {
            Object o = Class.forName(className).getDeclaredConstructor().newInstance();
            ((ProtectedFeature) o).activate(log);
        } catch (Exception e) {
            throw new LicenseException("cannot activate " + className, e);
        }
    }
}
