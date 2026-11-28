package com.drdonut.modules;

import com.drdonut.SixSevenClient;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Locale;
import net.fabricmc.loader.api.FabricLoader;

public final class SpotifyBridge {

    private final Path artPath = FabricLoader.getInstance().getConfigDir().resolve("sixsevenclient_art.img");

    private volatile SpotifyPlaybackState playbackState = SpotifyPlaybackState.EMPTY;

    private Process bridgeProcess;

    private BufferedWriter commandWriter;

    private volatile boolean stopped;

    private int restartAttempts;

    public SpotifyPlaybackState state() {
        return this.playbackState;
    }

    public Path artPath() {
        return this.artPath;
    }

    public void start() {
        if (!System.getProperty("os.name", "").toLowerCase(Locale.ROOT).contains("win")) {
            SixSevenClient.LOGGER.info("SpotifyHUD bridge disabled (not Windows)");
        } else {
            Thread thread = new Thread(this::runBridge, "67client-spotify-bridge");
            thread.setDaemon(true);
            thread.start();
        }
    }

    public synchronized void stop() {
        this.stopped = true;
        if (this.bridgeProcess != null) {
            this.bridgeProcess.destroy();
        }
    }

    private void runBridge() {
        while (!this.stopped && this.restartAttempts < 4) {
            try {
                Path scriptPath = this.extractScript();
                String[] command = new String[] { "powershell.exe", "-NoProfile", "-NonInteractive", "-ExecutionPolicy", "Bypass", "-File", scriptPath.toString(), this.artPath.toString() };
                ProcessBuilder processBuilder = new ProcessBuilder(command);
                processBuilder.redirectErrorStream(false);
                synchronized (this) {
                    if (this.stopped) {
                        return;
                    }
                    this.bridgeProcess = processBuilder.start();
                    this.commandWriter = new BufferedWriter(new OutputStreamWriter(this.bridgeProcess.getOutputStream(), StandardCharsets.UTF_8));
                }
                String line;
                try (BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(this.bridgeProcess.getInputStream(), StandardCharsets.UTF_8))) {
                    while ((line = bufferedReader.readLine()) != null) {
                        this.parseLine(line.trim());
                    }
                }
                this.bridgeProcess.waitFor();
            } catch (Exception exception) {
                SixSevenClient.LOGGER.warn("Spotify bridge died: {}", exception.toString());
            }
            this.playbackState = SpotifyPlaybackState.EMPTY;
            this.restartAttempts++;
        }
    }

    private Path extractScript() throws Exception {
        Path configDir = FabricLoader.getInstance().getConfigDir();
        Files.createDirectories(configDir);
        Path scriptPath = configDir.resolve("sixsevenclient_smtc_bridge.ps1");
        try (InputStream inputStream = SpotifyBridge.class.getClassLoader().getResourceAsStream("assets/sixsevenclient/spotify/smtc_bridge.ps1")) {
            if (inputStream == null) {
                throw new IllegalStateException("bridge script missing from mod resources");
            }
            Files.write(scriptPath, inputStream.readAllBytes());
        }
        return scriptPath;
    }

    private void parseLine(String line) {
        if (!line.isEmpty() && line.startsWith("{")) {
            try {
                JsonObject json = JsonParser.parseString(line).getAsJsonObject();
                if (!json.has("active") || !json.get("active").getAsBoolean()) {
                    this.playbackState = SpotifyPlaybackState.EMPTY;
                    return;
                }
                this.playbackState = new SpotifyPlaybackState(true, json.get("title").getAsString(), json.get("artist").getAsString(), json.get("posMs").getAsLong(), json.get("durMs").getAsLong(), json.get("playing").getAsBoolean(), json.has("canSeek") && json.get("canSeek").getAsBoolean(), json.has("artV") ? json.get("artV").getAsInt() : 0, json.has("vol") ? json.get("vol").getAsInt() : -1, System.nanoTime());
            } catch (Exception ignored) {
            }
        }
    }

    private synchronized void send(String command) {
        if (this.commandWriter != null) {
            try {
                this.commandWriter.write(command);
                this.commandWriter.newLine();
                this.commandWriter.flush();
            } catch (Exception error) {
                SixSevenClient.LOGGER.warn("Spotify bridge command failed: {}", error.toString());
            }
        }
    }

    public void next() {
        this.send("NEXT");
    }

    public void previous() {
        this.send("PREV");
    }

    public void togglePlay() {
        this.send("PLAYPAUSE");
    }

    public void seekTo(long positionMs) {
        this.send("SEEK " + Math.max(0L, positionMs));
        SpotifyPlaybackState state = this.playbackState;
        if (state.active()) {
            this.playbackState = new SpotifyPlaybackState(true, state.title(), state.artist(), positionMs, state.durMs(), state.playing(), state.canSeek(), state.artVersion(), state.volume(), System.nanoTime());
        }
    }

    public void setVolume(int volume) {
        int clamped = Math.clamp(volume, 0, 100);
        this.send("VOLUME " + clamped);
        SpotifyPlaybackState state = this.playbackState;
        if (state.active()) {
            this.playbackState = new SpotifyPlaybackState(true, state.title(), state.artist(), state.posMs(), state.durMs(), state.playing(), state.canSeek(), state.artVersion(), clamped, state.receivedNanos());
        }
    }
}
