package com.zenya.utils;

import com.zenya.module.ModuleManager;
import com.zenya.setting.ModeSetting;
import java.nio.charset.StandardCharsets;
import java.util.*;
import java.io.*;
import java.util.zip.*;

/** Public shares retain visual/gameplay settings while keeping private free text local. */
public final class PublicConfigSnapshot {
    private PublicConfigSnapshot() {}
    private static Set<String> privateSettings() {
        Set<String> keys = new HashSet<>();
        for (var m : ModuleManager.INSTANCE.getModules()) for (var s : m.getSettings()) {
            if (s.getValue() instanceof String && !(s instanceof ModeSetting)) keys.add(m.getName() + "\t" + s.getName());
        }
        return keys;
    }
    private static String decode(String s) { return new String(Base64.getDecoder().decode(s), StandardCharsets.UTF_8); }
    public static byte[] filter(byte[] data, Set<String> privateKeys) {
        StringBuilder out = new StringBuilder("ZENYA_CONFIG_V2\n");
        for (String line : new String(data, StandardCharsets.UTF_8).split("\\R")) {
            String[] p = line.split("\t", -1);
            try {
                if (p[0].equals("SETTING") && p.length == 4) {
                    if (!privateKeys.contains(decode(p[1]) + "\t" + decode(p[2]))) out.append(line).append('\n');
                } else if (p[0].equals("MODULE") && p.length == 5) {
                    if (!decode(p[1]).equals("Public Configs")) out.append(line).append('\n');
                } else if (Set.of("HUDPOS3", "HUDSCALE1", "FAVORITE").contains(p[0])) out.append(line).append('\n');
            } catch (IllegalArgumentException ignored) {}
        }
        return out.toString().getBytes(StandardCharsets.UTF_8);
    }
    public static String create() throws IOException {
        return pack(filter(ModuleManager.INSTANCE.buildSnapshotPayload(), privateSettings()));
    }
    private static String pack(byte[] data) throws IOException {
        var out = new ByteArrayOutputStream();
        try (var gzip = new GZIPOutputStream(out)) { gzip.write(data); }
        return "XCFG2-" + Base64.getUrlEncoder().withoutPadding().encodeToString(out.toByteArray());
    }
    public static boolean apply(String code) throws IOException {
        if (code == null || !code.startsWith("XCFG2-") || code.length() > 180_006) return false;
        byte[] data;
        try (var gzip = new GZIPInputStream(new ByteArrayInputStream(Base64.getUrlDecoder().decode(code.substring(6))))) {
            data = gzip.readNBytes(4_000_001);
        }
        if (data.length > 4_000_000 || !new String(data, StandardCharsets.UTF_8).startsWith("ZENYA_CONFIG_V2")) return false;
        if (!ConfigStore.saveAs("Before Public Import " + System.currentTimeMillis(), "Backup")) throw new IOException("Could not back up current settings");
        return ConfigStore.redeemShareCode(pack(filter(data, privateSettings())));
    }
}
