package com.drdonut.modules;

import com.drdonut.SixSevenClient;
import com.drdonut.module.Category;
import com.drdonut.module.Module;
import java.nio.charset.StandardCharsets;
import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.client.MinecraftClient;

public class AutoTpa extends Module {

    public final ModeSetting mode = this.addSetting(new ModeSetting("Mode", "Which request to send.", "TPA", "TPA", "TPAHere"));

    public final TextSetting target = this.addSetting(new TextSetting("Target", "Player to send the request to.", "", 32, "Steve"));

    public final NumberSetting delay = this.addSetting(new NumberSetting("Delay", "Time between requests — lower is faster.", 2000.0, 250.0, 10000.0, 50.0, "ms"));

    public final NumberSetting humanize = this.addSetting(new NumberSetting("Humanize", "Random +/- swing on each delay so the timing isn't a fixed, bot-like interval. 0 = off.", 25.0, 0.0, 60.0, 5.0, "%"));

    public final BoolSetting notify = this.addSetting(new BoolSetting("Notify", "Show a notification each time a request is sent.", false));

    private long nextSendAtMs = -1L;

    private String lastSent;

    public AutoTpa() {
        super("AutoTPA", "Spams TPA requests at a target on a humanized timer.", Category.MISC);
    }

    @Override
    protected void onEnable() {
        if (this.target.get().trim().isEmpty()) {
            SixSevenClient.notifications().pushInfo("AutoTPA · set a Target first");
        }
        this.lastSent = null;
        this.nextSendAtMs = 0L;
    }

    @Override
    protected void onDisable() {
        this.nextSendAtMs = -1L;
    }

    @Override
    public void onTick() {
        if (this.nextSendAtMs >= 0L) {
            MinecraftClient client = MinecraftClient.getInstance();
            if (client.player != null && client.player.networkHandler != null && System.currentTimeMillis() >= this.nextSendAtMs) {
                String targetName = this.target.get().trim();
                if (targetName.isEmpty()) {
                    this.nextSendAtMs = this.scheduleNext();
                } else {
                    String command = (this.mode.is("TPAHere") ? "tpahere " : "tpa ") + targetName;
                    client.player.networkHandler.sendChatCommand(command);
                    this.lastSent = command;
                    if (this.notify.get()) {
                        SixSevenClient.notifications().pushInfo("AutoTPA · /" + command);
                    }
                    this.nextSendAtMs = this.scheduleNext();
                }
            }
        }
    }

    public String lastSent() {
        return this.lastSent;
    }

    private long scheduleNext() {
        double baseDelayMs = this.delay.get();
        double humanizeRatio = this.humanize.get() / 100.0;
        double jitterFactor = humanizeRatio <= 0.0 ? 1.0 : 1.0 + (ThreadLocalRandom.current().nextDouble() * 2.0 - 1.0) * humanizeRatio;
        long delayMs = Math.max(0L, Math.round(baseDelayMs * jitterFactor));
        return System.currentTimeMillis() + delayMs;
    }
}
