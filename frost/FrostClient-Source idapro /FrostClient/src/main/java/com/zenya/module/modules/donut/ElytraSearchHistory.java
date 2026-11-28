/*
 * Decompiled with CFR 0.152.
 */
package com.zenya.module.modules.donut;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.AtomicMoveNotSupportedException;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.OpenOption;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.nio.file.attribute.FileAttribute;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;

public final class ElytraSearchHistory {
    private final Map<String, String> entries = new LinkedHashMap<String, String>();

    public static boolean allowedHost(String address) {
        if (address == null) {
            return false;
        }
        String host = address.toLowerCase(Locale.ROOT).split(":", 2)[0];
        return host.equals("donutsmp.net") || host.endsWith(".donutsmp.net");
    }

    public static String key(String world, int x, int z) {
        return world + "|" + x + "|" + z;
    }

    public boolean contains(String world, int x, int z) {
        return this.entries.containsKey(ElytraSearchHistory.key(world, x, z));
    }

    public void put(String world, int x, int z, String outcome) {
        this.entries.put(ElytraSearchHistory.key(world, x, z), outcome);
    }

    public void load(Path file) throws IOException {
        this.entries.clear();
        if (!Files.exists(file, new LinkOption[0])) {
            return;
        }
        for (String line : Files.readAllLines(file, StandardCharsets.UTF_8)) {
            int tab = line.indexOf(9);
            if (tab <= 0) continue;
            this.entries.put(line.substring(0, tab), line.substring(tab + 1));
        }
    }

    public void save(Path file) throws IOException {
        Files.createDirectories(file.getParent(), new FileAttribute[0]);
        Path temporary = file.resolveSibling(String.valueOf(file.getFileName()) + ".tmp");
        List<String> lines = this.entries.entrySet().stream().map(e -> (String)e.getKey() + "\t" + (String)e.getValue()).toList();
        Files.write(temporary, lines, StandardCharsets.UTF_8, new OpenOption[0]);
        try {
            Files.move(temporary, file, StandardCopyOption.REPLACE_EXISTING, StandardCopyOption.ATOMIC_MOVE);
        }
        catch (AtomicMoveNotSupportedException ex) {
            Files.move(temporary, file, StandardCopyOption.REPLACE_EXISTING);
        }
    }

    public static boolean closeThreat(double squaredDistance, int radius) {
        return squaredDistance <= (double)radius * (double)radius;
    }

    public static boolean sameInvestigation(String expectedWorld, String actualWorld, double distance, double heightDifference) {
        return Objects.equals(expectedWorld, actualWorld) && distance <= 8.0 && Math.abs(heightDifference) <= 8.0;
    }
}

