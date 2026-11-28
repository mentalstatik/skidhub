package dev.nova.client.loader;

import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.security.MessageDigest;
import java.util.HashSet;
import java.util.HexFormat;
import java.util.Set;
import java.util.jar.JarFile;

/** Verifies packaged file hashes locally; this is an integrity check, not an authenticity signature. */
public final class JavaIntegrityLoader {
    private static final String MANIFEST = "META-INF/nova/java-integrity.sha256";
    private JavaIntegrityLoader() {}

    public static synchronized boolean verifyStartup() {
        try {
            Path artifact = Path.of(JavaIntegrityLoader.class.getProtectionDomain()
                .getCodeSource().getLocation().toURI());
            if (Files.isDirectory(artifact)) {
                System.err.println("JAVA_LOADER_DEVELOPMENT_CLASSES: packaged integrity check applies to the built JAR");
                return true;
            }
            try (JarFile jar = new JarFile(artifact.toFile())) {
                var manifest = jar.getJarEntry(MANIFEST);
                if (manifest == null) throw new SecurityException("Missing Java integrity manifest");
                String records;
                try (InputStream input = jar.getInputStream(manifest)) {
                    records = new String(input.readAllBytes(), StandardCharsets.UTF_8);
                }
                Set<String> verified = new HashSet<>();
                for (String record : records.split("\\R")) {
                    if (record.isBlank()) continue;
                    if (record.length() < 67 || !record.substring(64, 66).equals("  "))
                        throw new SecurityException("Malformed Java integrity entry");
                    String name = record.substring(66);
                    if (!verified.add(name)) throw new SecurityException("Duplicate integrity entry");
                    var entry = jar.getJarEntry(name);
                    if (entry == null || entry.isDirectory()) throw new SecurityException("Missing entry: " + name);
                    byte[] actual;
                    try (InputStream input = jar.getInputStream(entry)) {
                        actual = MessageDigest.getInstance("SHA-256").digest(input.readAllBytes());
                    }
                    if (!MessageDigest.isEqual(actual, HexFormat.of().parseHex(record.substring(0,64))))
                        throw new SecurityException("Modified entry: " + name);
                }
                var entries = jar.entries();
                while (entries.hasMoreElements()) {
                    var entry = entries.nextElement();
                    if (!entry.isDirectory() && !entry.getName().equals(MANIFEST) && !verified.contains(entry.getName()))
                        throw new SecurityException("Unlisted entry: " + entry.getName());
                }
                if (verified.isEmpty()) throw new SecurityException("Empty Java integrity manifest");
                System.err.println("JAVA_LOADER_VERIFIED entries=" + verified.size());
                return true;
            }
        } catch (Exception exception) {
            System.err.println("JAVA_LOADER_REJECTED reason=" + exception.getMessage());
            return false;
        }
    }
}
