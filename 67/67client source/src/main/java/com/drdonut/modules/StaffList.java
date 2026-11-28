package com.drdonut.modules;

import com.drdonut.SixSevenClient;
import com.drdonut.module.Category;
import com.drdonut.module.Module;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.sound.PositionedSoundInstance;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;
import net.minecraft.text.Text;

public class StaffList extends Module {

    public final ModeSetting detectBy = this.addSetting(new ModeSetting("Detect By", "How staff are recognised: the DonutSMP coloured star, a text rank prefix, or both", "Star + Rank", "Star + Rank", "Star Only", "Rank Only", "Names Only"));

    public final TextSetting staffNames = this.addSetting(new TextSetting("Staff Names", "Extra known staff usernames (comma-separated) — always shown when online", "", 220, "e.g. Notch, jeb_"));

    public final TextSetting rankKeywords = this.addSetting(new TextSetting("Rank Keywords", "Words in a name tag that mark staff (comma-separated), most senior first", StaffEntryClassifier.DEFAULT_RANK_KEYWORDS_STRING, 256, "owner, admin, mod…"));

    public final TextSetting starSymbols = this.addSetting(new TextSetting("Star Symbols", "Marker glyphs that mean 'staff'. Paste the server's star here if detection misses", "★☆✦✧✪✩✫✬✭✮✯⭐✰❂⚝✴✵✶✷✸✹⍟", 96, "★ ✦ ⭐"));

    public final BoolSetting fontIcons = this.addSetting(new BoolSetting("Font Icons", "Also treat custom resource-pack icons (private-use glyphs) as staff stars", true));

    public final BoolSetting showRank = this.addSetting(new BoolSetting("Show Rank", "Show each staff member's rank label when the server exposes one", true));

    public final BoolSetting showPing = this.addSetting(new BoolSetting("Show Ping", "Show each staff member's latency", false));

    public final BoolSetting vanished = this.addSetting(new BoolSetting("Vanished Staff", "Include soft-vanished staff (spectator / hidden from tab), marked separately", true));

    public final NumberSetting maxRows = this.addSetting(new NumberSetting("Max Rows", "Most staff rows to show before collapsing into a '+N more' line", 6.0, 1.0, 20.0, 1.0));

    public final ModeSetting alerts = this.addSetting(new ModeSetting("Alerts", "Announce when a new staff member appears in your tab", "Toast", "Toast", "Chat", "Off"));

    public final BoolSetting alertSound = this.addSetting(new BoolSetting("Alert Sound", "Play a bell when a staff alert fires", true));

    public final StaffListScanner tracker = new StaffListScanner(this);

    public StaffList() {
        super("StaffList", "Lists online staff on the HUD (DonutSMP coloured-star detection)", Category.MISC);
        this.rankKeywords.visibleWhen(this::usesRank);
        this.starSymbols.visibleWhen(this::usesStar);
        this.fontIcons.visibleWhen(this::usesStar);
        this.alertSound.visibleWhen(() -> !this.alerts.is("Off"));
    }

    private boolean usesStar() {
        return this.detectBy.is("Star + Rank") || this.detectBy.is("Star Only");
    }

    private boolean usesRank() {
        return this.detectBy.is("Star + Rank") || this.detectBy.is("Rank Only");
    }

    @Override
    protected void onEnable() {
        this.tracker.reset();
    }

    @Override
    protected void onDisable() {
        this.tracker.clear();
    }

    @Override
    public void onTick() {
        this.tracker.tick();
    }

    public List<PlayerEntry> staff() {
        return this.tracker.current();
    }

    public StaffDetectionConfig detectConfig() {
        List keywords = parseKeywords(this.rankKeywords.get());
        return new StaffDetectionConfig(this.detectBy.get(), parseNames(this.staffNames.get()), keywords.isEmpty() ? StaffEntryClassifier.DEFAULT_RANK_KEYWORDS : keywords, this.starSymbols.get(), this.fontIcons.get(), this.vanished.get());
    }

    public void onStaffAppear(PlayerEntry playerEntry) {
        MinecraftClient client = MinecraftClient.getInstance();
        if (client.player != null && !this.alerts.is("Off")) {
            String rankLabel = playerEntry.rankLabel().isEmpty() ? "Staff" : playerEntry.rankLabel();
            String vanishedSuffix = playerEntry.vanished() ? " (vanished)" : "";
            if (this.alerts.is("Toast")) {
                if (SixSevenClient.notifications() != null) {
                    SixSevenClient.notifications().pushInfo(rankLabel + " " + playerEntry.name() + " online" + vanishedSuffix);
                }
            } else if (this.alerts.is("Chat")) {
                client.player.sendMessage(Text.literal("§d[67] §f" + rankLabel + " §b" + playerEntry.name() + "§7 is online" + vanishedSuffix), false);
            }
            if (this.alertSound.get()) {
                client.getSoundManager().play(PositionedSoundInstance.ui((SoundEvent) SoundEvents.field_14793.comp_349(), 1.5F, 0.6F));
            }
        }
    }

    private static Set<String> parseNames(String name) {
        HashSet names = new HashSet();
        for (String token : name.split("[,\\s]+")) {
            if (!token.isEmpty()) {
                names.add(token.toLowerCase(Locale.ROOT));
            }
        }
        return names;
    }

    private static List<String> parseKeywords(String keywordsText) {
        ArrayList<String> keywords = new ArrayList<>();
        for (String token : keywordsText.split("[,\\s]+")) {
            String query = token.trim().toLowerCase(Locale.ROOT);
            if (!query.isEmpty()) {
                keywords.add(query);
            }
        }
        return keywords;
    }
}
