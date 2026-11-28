package dev.celeste.media;

import net.fabricmc.loader.api.FabricLoader;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.time.Instant;
import java.util.Map;
import java.util.Locale;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/**
 * Automatically follows the media session the operating system considers current.
 *
 * <p>This deliberately uses Windows System Media Transport Controls instead of a
 * provider Web API. Spotify, YouTube Music, Amazon Music, browsers and other
 * compatible players therefore work through the user's existing app session,
 * without an additional Celeste login or provider token.</p>
 */
public final class SystemMediaService implements AutoCloseable {
    private static final SystemMediaService INSTANCE = new SystemMediaService();
    private static final String SCRIPT_RESOURCE = "/assets/celeste/system_media.ps1";
    private static final int MAX_ARTWORK_BASE64_CHARS = 7_000_000;

    private final ScheduledExecutorService executor = Executors.newSingleThreadScheduledExecutor(runnable -> {
        Thread thread = new Thread(runnable, "Celeste System Media");
        thread.setDaemon(true);
        return thread;
    });
    private final AtomicReference<MediaPlaybackSnapshot> snapshot = new AtomicReference<>(
        MediaPlaybackSnapshot.empty("Waiting for a system media session")
    );
    private final Path helperPath = FabricLoader.getInstance().getConfigDir()
        .resolve("celeste").resolve("system-media.ps1");

    private boolean initialized;
    private boolean closed;
    private Process process;
    private BufferedReader reader;
    private BufferedWriter writer;

    private SystemMediaService() {
    }

    public static SystemMediaService getInstance() {
        return INSTANCE;
    }

    public synchronized void initialize() {
        if (initialized || closed) {
            return;
        }
        initialized = true;
        if (!isWindows()) {
            snapshot.set(MediaPlaybackSnapshot.empty("Automatic media control currently requires Windows"));
            return;
        }
        executor.scheduleWithFixedDelay(this::pollSafely, 0, 2, TimeUnit.SECONDS);
    }

    public MediaPlaybackSnapshot snapshot() {
        initialize();
        return snapshot.get();
    }

    public CompletableFuture<MediaPlaybackSnapshot> refresh() {
        return command("STATE");
    }

    public CompletableFuture<MediaPlaybackSnapshot> togglePlayback() {
        return command("TOGGLE");
    }

    public CompletableFuture<MediaPlaybackSnapshot> next() {
        return command("NEXT");
    }

    public CompletableFuture<MediaPlaybackSnapshot> previous() {
        return command("PREVIOUS");
    }

    public CompletableFuture<MediaPlaybackSnapshot> toggleShuffle() {
        return command("SHUFFLE");
    }

    private CompletableFuture<MediaPlaybackSnapshot> command(String value) {
        initialize();
        if (closed || !isWindows()) {
            return CompletableFuture.completedFuture(snapshot.get());
        }
        return CompletableFuture.supplyAsync(() -> exchange(value), executor);
    }

    private void pollSafely() {
        try {
            exchange("STATE");
        } catch (RuntimeException ignored) {
            // The scheduled poll must survive player restarts and transient WinRT failures.
        }
    }

    private synchronized MediaPlaybackSnapshot exchange(String command) {
        if (closed) {
            return snapshot.get();
        }
        try {
            ensureProcess();
            writer.write(command);
            writer.newLine();
            writer.flush();

            long deadline = System.nanoTime() + TimeUnit.SECONDS.toNanos(6);
            while (!reader.ready()) {
                if (process == null || !process.isAlive()) {
                    throw new IOException("The Windows media helper stopped unexpectedly");
                }
                if (System.nanoTime() >= deadline) {
                    throw new IOException("The Windows media session did not respond");
                }
                Thread.sleep(10);
            }
            String response = reader.readLine();
            if (response == null || response.isBlank()) {
                throw new IOException("The Windows media session returned no data");
            }
            MediaPlaybackSnapshot parsed = parse(response);
            snapshot.set(parsed);
            return parsed;
        } catch (Exception exception) {
            stopProcess();
            MediaPlaybackSnapshot failed = MediaPlaybackSnapshot.empty(
                exception.getMessage() == null ? "Could not read Windows media" : exception.getMessage()
            );
            snapshot.set(failed);
            return failed;
        }
    }

    private void ensureProcess() throws IOException {
        if (process != null && process.isAlive() && reader != null && writer != null) {
            return;
        }
        Files.createDirectories(helperPath.getParent());
        try (InputStream input = SystemMediaService.class.getResourceAsStream(SCRIPT_RESOURCE)) {
            if (input == null) {
                throw new IOException("Celeste system-media helper is missing");
            }
            Files.copy(input, helperPath, StandardCopyOption.REPLACE_EXISTING);
        }

        ProcessBuilder builder = new ProcessBuilder(
            "powershell.exe", "-NoProfile", "-NonInteractive", "-ExecutionPolicy", "Bypass",
            "-File", helperPath.toAbsolutePath().toString()
        );
        builder.redirectError(ProcessBuilder.Redirect.DISCARD);
        process = builder.start();
        reader = new BufferedReader(new InputStreamReader(process.getInputStream(), StandardCharsets.UTF_8));
        writer = new BufferedWriter(new OutputStreamWriter(process.getOutputStream(), StandardCharsets.UTF_8));
    }

    private MediaPlaybackSnapshot parse(String json) {
        Map<String, Object> value = MiniJson.parseObject(json);
        boolean ok = bool(value.get("ok"));
        boolean available = ok && bool(value.get("available"));
        String message = string(value.get("message"));
        if (!available) {
            return MediaPlaybackSnapshot.empty(message.isBlank() ? "Nothing is playing" : message);
        }
        String artworkKey = string(value.get("artworkKey"));
        String artworkBase64 = string(value.get("artworkBase64"));
        if (artworkBase64.length() > MAX_ARTWORK_BASE64_CHARS) {
            artworkBase64 = "";
        }
        MediaPlaybackSnapshot previous = snapshot.get();
        if (artworkBase64.isBlank()
            && !artworkKey.isBlank()
            && artworkKey.equals(previous.artworkKey())) {
            // The PowerShell bridge emits artwork as a track-change delta. Keep
            // the bounded prior payload through ordinary two-second state polls.
            artworkBase64 = previous.artworkBase64();
        }
        return new MediaPlaybackSnapshot(
            true,
            bool(value.get("playing")),
            bool(value.get("shuffle")),
            bool(value.get("canPrevious")),
            bool(value.get("canToggle")),
            bool(value.get("canNext")),
            bool(value.get("canShuffle")),
            fallback(string(value.get("source")), "System media"),
            string(value.get("sourceId")),
            fallback(string(value.get("title")), "Unknown track"),
            string(value.get("artist")),
            string(value.get("album")),
            artworkKey,
            artworkBase64,
            number(value.get("progressMs")),
            number(value.get("durationMs")),
            message,
            Instant.now()
        );
    }

    private synchronized void stopProcess() {
        if (process != null) {
            try {
                if (writer != null && process.isAlive()) {
                    writer.write("QUIT");
                    writer.newLine();
                    writer.flush();
                }
            } catch (IOException ignored) {
            }
            process.destroy();
        }
        process = null;
        reader = null;
        writer = null;
    }

    @Override
    public synchronized void close() {
        if (closed) {
            return;
        }
        closed = true;
        stopProcess();
        executor.shutdownNow();
        MediaArtwork.getInstance().close();
    }

    private static boolean isWindows() {
        return System.getProperty("os.name", "").toLowerCase(Locale.ROOT).contains("windows");
    }

    private static boolean bool(Object value) {
        return value instanceof Boolean bool && bool;
    }

    private static String string(Object value) {
        return value instanceof String string ? string : "";
    }

    private static long number(Object value) {
        return value instanceof Number number ? number.longValue() : 0L;
    }

    private static String fallback(String value, String fallback) {
        return value == null || value.isBlank() ? fallback : value;
    }
}
