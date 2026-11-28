package com.zenya.module.modules.misc;

import com.google.gson.JsonObject;
import com.zenya.module.Category;
import com.zenya.module.Module;
import com.zenya.setting.Setting;

import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.StandardCharsets;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;

/** Discord Rich Presence using Discord's local IPC protocol (no token or native dependency). */
public final class DiscordRPC extends Module {
    private static final String APPLICATION_ID = "1537177599745200278";
    private static final String OWNER = "frost-discord-rpc";

    private final Setting<Boolean> showModules = new Setting<>("Show Enabled Modules", true);
    private final Setting<Boolean> showFps = new Setting<>("Show FPS", false);
    private final Setting<Boolean> showDimension = new Setting<>("Show Dimension", false);
    private volatile String cachedDetails = "Playing Frost Client", cachedState = "In the main menu";
    private int refreshTicks;
    private final Setting<Boolean> showServer = new Setting<>("Show Server", false);
    private final Setting<Boolean> showSessionTime = new Setting<>("Show Session Time", true);
    private final Setting<String> largeImageKey = new Setting<>("Large Image Key", "frost");
    private final Setting<String> largeImageText = new Setting<>("Large Image Text", "Frost Client");

    private final AtomicBoolean running = new AtomicBoolean(false);
    private volatile RandomAccessFile pipe;
    private Thread worker;
    private long sessionStarted;

    public DiscordRPC() {
        super("Discord RPC", Category.CLIENT);
        setDescription("Shows Frost Client activity on your Discord profile.");
        addSetting(showModules); addSetting(showFps); addSetting(showDimension);
        addSetting(showServer);
        addSetting(showSessionTime);
        addSetting(largeImageKey);
        addSetting(largeImageText);
    }

    @Override
    public void onEnable() {
        sessionStarted = System.currentTimeMillis() / 1000L;
        refreshTicks = 0;
        refreshActivity();
        if (!running.compareAndSet(false, true)) return;
        worker = new Thread(this::runLoop, OWNER);
        worker.setDaemon(true);
        worker.start();
    }

    @Override
    public void onDisable() {
        running.set(false);
        try {
            RandomAccessFile current = pipe;
            if (current != null) writeFrame(current, 1, clearPayload().toString());
        } catch (Exception ignored) {
        }
        closePipe();
        if (worker != null) worker.interrupt();
        worker = null;
    }

    private void runLoop() {
        while (running.get()) {
            try {
                RandomAccessFile connection = connect();
                pipe = connection;
                writeFrame(connection, 0, handshake().toString());
                while (running.get() && pipe == connection) {
                    writeFrame(connection, 1, activityPayload().toString());
                    Thread.sleep(5000L);
                }
            } catch (InterruptedException ignored) {
                Thread.currentThread().interrupt();
                break;
            } catch (Exception ignored) {
                closePipe();
                if (!running.get()) break;
                try {
                    Thread.sleep(3000L);
                } catch (InterruptedException interrupted) {
                    Thread.currentThread().interrupt();
                    break;
                }
            }
        }
        closePipe();
    }

    private RandomAccessFile connect() throws IOException {
        IOException last = null;
        for (int index = 0; index < 10; index++) {
            try {
                return new RandomAccessFile("\\\\.\\pipe\\discord-ipc-" + index, "rw");
            } catch (IOException error) {
                last = error;
            }
        }
        throw last == null ? new IOException("Discord IPC pipe unavailable") : last;
    }

    private JsonObject handshake() {
        JsonObject root = new JsonObject();
        root.addProperty("v", 1);
        root.addProperty("client_id", APPLICATION_ID);
        return root;
    }

    private JsonObject activityPayload() {
        JsonObject activity = new JsonObject();
        activity.addProperty("details", cachedDetails);
        activity.addProperty("state", cachedState);

        if (showSessionTime.getValue()) {
            JsonObject timestamps = new JsonObject();
            timestamps.addProperty("start", sessionStarted);
            activity.add("timestamps", timestamps);
        }

        String imageKey = clean(largeImageKey.getValue(), 32);
        if (!imageKey.isBlank()) {
            JsonObject assets = new JsonObject();
            assets.addProperty("large_image", imageKey);
            String imageText = clean(largeImageText.getValue(), 128);
            if (!imageText.isBlank()) assets.addProperty("large_text", imageText);
            activity.add("assets", assets);
        }

        JsonObject args = new JsonObject();
        args.addProperty("pid", ProcessHandle.current().pid());
        args.add("activity", activity);
        JsonObject root = command("SET_ACTIVITY");
        root.add("args", args);
        return root;
    }

    private JsonObject clearPayload() {
        JsonObject args = new JsonObject();
        args.addProperty("pid", ProcessHandle.current().pid());
        args.add("activity", null);
        JsonObject root = command("SET_ACTIVITY");
        root.add("args", args);
        return root;
    }

    private JsonObject command(String command) {
        JsonObject root = new JsonObject();
        root.addProperty("cmd", command);
        root.addProperty("nonce", UUID.randomUUID().toString());
        return root;
    }

    @Override public void onTick() { if (++refreshTicks >= 20) { refreshTicks = 0; refreshActivity(); } }
    private void refreshActivity() {
        cachedDetails = details();
        java.util.List<String> parts = new java.util.ArrayList<>();
        parts.add(state());
        if (showModules.getValue()) parts.add(com.zenya.module.ModuleManager.INSTANCE.getModules().stream().filter(com.zenya.module.Module::isEnabled).count() + " modules on");
        if (showFps.getValue()) parts.add(mc.getCurrentFps() + " FPS");
        if (showDimension.getValue() && mc.world != null) parts.add(mc.world.getRegistryKey().getValue().getPath());
        cachedState = clean(String.join(" | ", parts), 128);
    }

    private String details() {
        return "Playing Frost Client";
    }

    private String state() {
        if (mc.world == null) return "In the main menu";
        if (mc.isInSingleplayer()) return "Singleplayer • Minecraft 1.21.11";
        if (showServer.getValue() && mc.getCurrentServerEntry() != null) {
            return clean(mc.getCurrentServerEntry().address, 96);
        }
        return "Multiplayer • Minecraft 1.21.11";
    }

    private static String clean(String value, int max) {
        if (value == null) return "";
        String cleaned = value.replace('\n', ' ').replace('\r', ' ').trim();
        return cleaned.length() <= max ? cleaned : cleaned.substring(0, max);
    }

    private static synchronized void writeFrame(RandomAccessFile target, int opcode, String json) throws IOException {
        byte[] payload = json.getBytes(StandardCharsets.UTF_8);
        ByteBuffer header = ByteBuffer.allocate(8).order(ByteOrder.LITTLE_ENDIAN);
        header.putInt(opcode).putInt(payload.length);
        target.write(header.array());
        target.write(payload);
    }

    private void closePipe() {
        RandomAccessFile current = pipe;
        pipe = null;
        if (current != null) {
            try {
                current.close();
            } catch (IOException ignored) {
            }
        }
    }
}
