package com.zenya.utils;

import com.zenya.module.Module;
import com.zenya.module.ModuleManager;
import net.minecraft.client.MinecraftClient;
import net.fabricmc.loader.api.FabricLoader;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.*;
import java.util.regex.Pattern;

public final class ConfigStore {

    private static final String EXT = ".txt";
    private static final int MAX_SHARE_CODE_CHARS = 1_500_000;
    private static final int MAX_DECOMPRESSED_BYTES = 4_000_000;
    private static final String TYPE_PREFIX = "CONFIG_TYPE\t";
    private static final Pattern SAFE = Pattern.compile("[^A-Za-z0-9_\\- ]");

    private ConfigStore() {
    }

    public static Path configsDir() {
        Path dir = FabricLoader.getInstance().getConfigDir().resolve("frost").resolve("profiles");
        try {
            Files.createDirectories(dir);
        } catch (IOException ignored) {
        }
        return dir;
    }

    private static Path liveConfig() {
        return FabricLoader.getInstance().getConfigDir().resolve("frost").resolve("client-config.txt");
    }

    public static String sanitize(String name) {
        if (name == null) return "";
        return SAFE.matcher(name.trim()).replaceAll("_");
    }

    public static List<String> list() {
        List<String> out = new ArrayList<>();
        Path dir = configsDir();
        if (!Files.isDirectory(dir)) return out;
        try {
            Files.list(dir).forEach(p -> {
                String fn = p.getFileName().toString();
                if (fn.endsWith(EXT)) out.add(fn.substring(0, fn.length() - EXT.length()));
            });
        } catch (IOException ignored) {
        }
        Collections.sort(out, String.CASE_INSENSITIVE_ORDER);
        return out;
    }

    public static boolean saveAs(String name) {
        return saveAs(name, "Custom");
    }

    public static boolean saveAs(String name, String type) {
        String safe = sanitize(name);
        if (safe.isEmpty()) return false;
        ModuleManager.INSTANCE.saveConfig();
        Path src = liveConfig();
        Path dst = configsDir().resolve(safe + EXT);
        try {
            String payload = Files.readString(src, StandardCharsets.UTF_8);
            String safeType = sanitize(type);
            Files.writeString(dst, TYPE_PREFIX + (safeType.isEmpty() ? "Custom" : safeType) + "\n" + payload,
                    StandardCharsets.UTF_8);
            return true;
        } catch (IOException e) {
            return false;
        }
    }

    public static String typeOf(String name) {
        Path path = configsDir().resolve(sanitize(name) + EXT);
        try {
            for (String line : Files.readAllLines(path, StandardCharsets.UTF_8)) {
                if (line.startsWith(TYPE_PREFIX)) return line.substring(TYPE_PREFIX.length());
                if (line.startsWith("ZENYA_CONFIG")) break;
            }
        } catch (IOException ignored) {
        }
        return "Custom";
    }

    public static boolean load(String name) {
        Path src = configsDir().resolve(sanitize(name) + EXT);
        if (!Files.isRegularFile(src)) return false;
        return applyFromPath(src);
    }

    public static boolean delete(String name) {
        try {
            return Files.deleteIfExists(configsDir().resolve(sanitize(name) + EXT));
        } catch (IOException e) {
            return false;
        }
    }

    public static String generateShareCode() {
        try {
            ModuleManager.INSTANCE.saveConfig();
            // Share the same complete snapshot used by local saves.
            byte[] data = ModuleManager.INSTANCE.buildSnapshotPayload();
            java.io.ByteArrayOutputStream bos = new java.io.ByteArrayOutputStream();
            try (java.util.zip.GZIPOutputStream gz = new java.util.zip.GZIPOutputStream(bos)) {
                gz.write(data);
            }
            return "XCFG2-" + Base64.getUrlEncoder().withoutPadding().encodeToString(bos.toByteArray());
        } catch (IOException e) {
            return null;
        }
    }

    /**
     * Decodes either the new gzipped {@code XCFG2-} format or the legacy uncompressed
     * {@code XCFG-} format and applies the config locally.
     */
    public static boolean redeemShareCode(String code) {
        if (code == null) return false;
        String c = code.trim();
        if (c.isEmpty() || c.length() > MAX_SHARE_CODE_CHARS) return false;

        try {
            byte[] data;
            if (c.startsWith("XCFG2-")) {
                byte[] gz = Base64.getUrlDecoder().decode(c.substring(6));
                java.io.ByteArrayOutputStream bos = new java.io.ByteArrayOutputStream(Math.min(gz.length * 3, 262144));
                try (java.util.zip.GZIPInputStream in = new java.util.zip.GZIPInputStream(
                        new java.io.ByteArrayInputStream(gz))) {
                    byte[] buffer = new byte[8192];
                    int read;
                    while ((read = in.read(buffer)) >= 0) {
                        if (bos.size() + read > MAX_DECOMPRESSED_BYTES) return false;
                        bos.write(buffer, 0, read);
                    }
                }
                data = bos.toByteArray();
            } else if (c.startsWith("XCFG-")) {
                data = Base64.getUrlDecoder().decode(c.substring(5));
            } else {
                return false;
            }
            return data.length <= MAX_DECOMPRESSED_BYTES && saveAndApply(data);
        } catch (IllegalArgumentException | IOException e) {
            return false;
        }
    }

    private static boolean saveAndApply(byte[] data) {
        try {
            Path tmp = configsDir().resolve(".__shared_tmp" + EXT);
            Files.write(tmp, data);
            boolean ok = applyFromPath(tmp);
            try {
                Files.deleteIfExists(tmp);
            } catch (IOException ignored) {
            }
            return ok;
        } catch (IOException e) {
            return false;
        }
    }

    private static boolean applyFromPath(Path src) {
        try {
            Files.copy(src, liveConfig(), StandardCopyOption.REPLACE_EXISTING);
        } catch (IOException e) {
            return false;
        }
        ModuleManager.INSTANCE.loadConfig();
        // ModuleManager.applySnapshot already dispatches state transitions once.
        ModuleManager.INSTANCE.saveConfig();
        return true;
    }

    private static Map<String, Boolean> snapshotEnabled() {
        Map<String, Boolean> map = new HashMap<>();
        for (Module m : ModuleManager.INSTANCE.getModules()) {
            map.put(m.getName(), m.isEnabled());
        }
        return map;
    }

    public static String readClipboard() {
        try {
            return MinecraftClient.getInstance().keyboard.getClipboard();
        } catch (Throwable e) {
            return "";
        }
    }

    public static void writeClipboard(String s) {
        try {
            MinecraftClient.getInstance().keyboard.setClipboard(s == null ? "" : s);
        } catch (Throwable ignored) {
        }
    }

    public static byte[] utf8(String s) {
        return s.getBytes(StandardCharsets.UTF_8);
    }
}
