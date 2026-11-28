package com.drdonut.modules;

import com.drdonut.module.Category;
import com.drdonut.module.Module;
import java.nio.charset.StandardCharsets;
import java.util.Locale;
import java.util.Objects;
import net.minecraft.client.MinecraftClient;
import net.minecraft.text.MutableText;
import net.minecraft.text.Text;

public class FakeStats extends Module {

    private static final int GRAY;

    private static final int GREEN;

    private static final String[] MONEY_KEYS;

    private static final String[] SHARD_KEYS;

    private static final String[] KILL_KEYS;

    private static final String[] DEATH_KEYS;

    private static final String[] PLAYTIME_KEYS;

    public final TextSetting money = this.addSetting(new TextSetting("Money", "Your fake balance (1m, 67k, 250000). Wired to FakePay. Blank = off.", "1m", 32, "e.g. 1m, 250k"));

    public final NumberSetting moneyLine = this.addSetting(new NumberSetting("Money Line", "Which sidebar line is money (count from the top). 0 = auto by name.", 1.0, 0.0, 15.0, 1.0).withLabel(FakeStats::lineLabel));

    public final TextSetting shards = this.addSetting(new TextSetting("Shards", "Fake shard count. Blank = off.", "", 32, "e.g. 9,999"));

    public final NumberSetting shardsLine = this.addSetting(new NumberSetting("Shards Line", "Which sidebar line is shards. 0 = auto by name.", 2.0, 0.0, 15.0, 1.0).withLabel(FakeStats::lineLabel));

    public final TextSetting kills = this.addSetting(new TextSetting("Kills", "Fake kill count. Blank = off.", "", 32, "e.g. 1,000"));

    public final NumberSetting killsLine = this.addSetting(new NumberSetting("Kills Line", "Which sidebar line is kills. 0 = auto by name.", 3.0, 0.0, 15.0, 1.0).withLabel(FakeStats::lineLabel));

    public final TextSetting deaths = this.addSetting(new TextSetting("Deaths", "Fake death count. Blank = off.", "", 32, "e.g. 0"));

    public final NumberSetting deathsLine = this.addSetting(new NumberSetting("Deaths Line", "Which sidebar line is deaths. 0 = auto by name.", 4.0, 0.0, 15.0, 1.0).withLabel(FakeStats::lineLabel));

    public final TextSetting playtime = this.addSetting(new TextSetting("Playtime", "Fake playtime, any text. Blank = off.", "", 32, "e.g. 365d 12h"));

    public final NumberSetting playtimeLine = this.addSetting(new NumberSetting("Playtime Line", "Which sidebar line is playtime. 0 = auto by name.", 5.0, 0.0, 15.0, 1.0).withLabel(FakeStats::lineLabel));

    public final BoolSetting sidebar = this.addSetting(new BoolSetting("Sidebar", "Rewrite the server scoreboard (leaderboard) on the right.", true));

    public final BoolSetting balanceCommand = this.addSetting(new BoolSetting("Balance Command", "Intercept /bal & /balance to show your fake balance.", true));

    public final BoolSetting deductOnPay = this.addSetting(new BoolSetting("Deduct On Pay", "FakePay subtracts what you pay from Money.", true));

    private String lastMoneyText;

    private double liveBalance;

    private int widthIndex;

    private int drawIndex;

    public FakeStats() {
        super("FakeStats", "Fake balance + editable leaderboard, wired to FakePay", Category.MISC);
        this.moneyLine.visibleWhen(() -> this.sidebar.get() && !this.money.get().isBlank());
        this.shardsLine.visibleWhen(() -> this.sidebar.get() && !this.shards.get().isBlank());
        this.killsLine.visibleWhen(() -> this.sidebar.get() && !this.kills.get().isBlank());
        this.deathsLine.visibleWhen(() -> this.sidebar.get() && !this.deaths.get().isBlank());
        this.playtimeLine.visibleWhen(() -> this.sidebar.get() && !this.playtime.get().isBlank());
    }

    @Override
    protected void onEnable() {
        this.lastMoneyText = null;
        this.syncFromSetting();
    }

    private static String lineLabel(double lineNumber) {
        return (int) lineNumber == 0 ? "Auto" : "Line " + (int) lineNumber;
    }

    private void syncFromSetting() {
        String moneyText = this.money.get();
        if (!Objects.equals(moneyText, this.lastMoneyText)) {
            this.lastMoneyText = moneyText;
            double parsed = NumberTextFormatter.parseNumber(moneyText);
            this.liveBalance = Double.isNaN(parsed) ? 0.0 : Math.max(0.0, parsed);
        }
    }

    public double getLiveBalance() {
        this.syncFromSetting();
        return this.liveBalance;
    }

    public void deduct(double amount) {
        this.syncFromSetting();
        this.liveBalance = Math.max(0.0, this.liveBalance - Math.max(0.0, amount));
    }

    public void beginSidebar() {
        this.widthIndex = 0;
        this.drawIndex = 0;
    }

    public Text rewriteForWidth(Text line) {
        return this.rewriteLine(line, true);
    }

    public Text rewriteForDraw(Text line) {
        return this.rewriteLine(line, false);
    }

    private Text rewriteLine(Text line, boolean forWidth) {
        if (this.isEnabled() && this.sidebar.get()) {
            String plainText = stripCodes(line.getString());
            if (plainText.isBlank()) {
                return line;
            }
            int lineIndex = forWidth ? this.widthIndex++ : this.drawIndex++;
            return this.applyOverride(lineIndex, plainText.toLowerCase(Locale.ROOT), line);
        } else {
            return line;
        }
    }

    private Text applyOverride(int lineIndex, String lowerText, Text line) {
        if (!this.money.get().isBlank() && matches(this.moneyLine, lineIndex, lowerText, MONEY_KEYS)) {
            return NumberTextFormatter.replaceLastNumber(line, NumberTextFormatter.formatShort(this.getLiveBalance()));
        } else if (!this.shards.get().isBlank() && matches(this.shardsLine, lineIndex, lowerText, SHARD_KEYS)) {
            return NumberTextFormatter.replaceLastNumber(line, this.shards.get().trim());
        } else if (!this.kills.get().isBlank() && matches(this.killsLine, lineIndex, lowerText, KILL_KEYS)) {
            return NumberTextFormatter.replaceLastNumber(line, this.kills.get().trim());
        } else if (!this.deaths.get().isBlank() && matches(this.deathsLine, lineIndex, lowerText, DEATH_KEYS)) {
            return NumberTextFormatter.replaceLastNumber(line, this.deaths.get().trim());
        } else {
            return !this.playtime.get().isBlank() && matches(this.playtimeLine, lineIndex, lowerText, PLAYTIME_KEYS) ? NumberTextFormatter.replaceFromFirstNumber(line, this.playtime.get().trim()) : line;
        }
    }

    private static boolean matches(NumberSetting setting, int lineIndex, String lowerText, String[] keys) {
        int configuredLine = setting.getInt();
        return configuredLine > 0 ? lineIndex + 1 == configuredLine : containsAny(lowerText, keys);
    }

    private static boolean containsAny(String text, String[] keys) {
        for (String key : keys) {
            if (text.contains(key)) {
                return true;
            }
        }
        return false;
    }

    public boolean tryInterceptBalance(String message) {
        if (this.isEnabled() && this.balanceCommand.get()) {
            String[] parts = message.trim().split("\\s+");
            if (parts.length == 0) {
                return false;
            }
            String command = parts[0];
            if (command.startsWith("/")) {
                command = command.substring(1);
            }
            if (!command.equalsIgnoreCase("bal") && !command.equalsIgnoreCase("balance")) {
                return false;
            }
            MinecraftClient client = MinecraftClient.getInstance();
            if (client.player == null) {
                return false;
            }
            if (parts.length >= 2 && !parts[1].equalsIgnoreCase(client.player.getGameProfile().name())) {
                return false;
            }
            String balanceText = NumberTextFormatter.formatShort(this.getLiveBalance());
            MutableText mutableText = Text.empty().append(Text.literal("You have ").withColor(11184810)).append(Text.literal(balanceText).withColor(5635925));
            client.player.sendMessage(mutableText, false);
            client.player.sendMessage(mutableText, true);
            return true;
        } else {
            return false;
        }
    }

    private static String stripCodes(String text) {
        return text == null ? "" : text.replaceAll("(?i)§[0-9A-FK-OR]", "");
    }

    static {
        GREEN = 5635925;
        GRAY = 11184810;
        MONEY_KEYS = new String[] { "money", "balance", "coins", "cash" };
        SHARD_KEYS = new String[] { "shard" };
        KILL_KEYS = new String[] { "kill" };
        DEATH_KEYS = new String[] { "death" };
        PLAYTIME_KEYS = new String[] { "playtime", "play time", "time played", "played" };
    }
}
