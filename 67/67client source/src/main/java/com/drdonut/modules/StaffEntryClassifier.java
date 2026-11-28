package com.drdonut.modules;

import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Optional;
import java.util.Map.Entry;
import java.util.regex.Pattern;
import net.minecraft.text.Style;
import net.minecraft.text.Text;
import net.minecraft.text.TextColor;

public final class StaffEntryClassifier {

    public static final String MODE_STAR_RANK;

    public static final String MODE_STAR;

    public static final String MODE_RANK;

    public static final String MODE_NAMES;

    public static final String DEFAULT_SYMBOLS;

    public static final List<String> DEFAULT_RANK_KEYWORDS;

    public static final String DEFAULT_RANK_KEYWORDS_STRING;

    private static final Map<String, String> RANK_LABELS;

    private StaffEntryClassifier() {
    }

    public static PlayerEntry classify(String name, Text displayName, Text prefix, Text suffix, String teamName, boolean vanished, int latency, StaffDetectionConfig config) {
        if (name != null && !name.isEmpty()) {
            boolean nameMatch = config.names().contains(name.toLowerCase(Locale.ROOT));
            Integer markerColor = scanMarker(displayName, config);
            if (markerColor == null) {
                markerColor = scanMarker(prefix, config);
            }
            if (markerColor == null) {
                markerColor = scanMarker(suffix, config);
            }
            boolean hasStar = markerColor != null;
            String combined = plain(displayName) + " " + plain(prefix) + " " + plain(suffix) + " " + (teamName == null ? "" : teamName);
            StaffRank staffRank = deriveRank(stripName(combined, name), config.rankKeywords());
            boolean hasRank = staffRank != null;
            boolean modeMatches = switch(config.mode()) {
                case "Star Only" ->
                    hasStar;
                case "Rank Only" ->
                    hasRank;
                case "Names Only" ->
                    false;
                default ->
                    hasStar || hasRank;
            };
            if (!nameMatch && !modeMatches) {
                return null;
            }
            int color = hasStar ? markerColor : 0;
            String rankLabel = hasRank ? staffRank.label() : "";
            int priority = hasRank ? staffRank.priority() : (hasStar ? 1 : 0);
            return new PlayerEntry(name, rankLabel, color, vanished, latency, priority);
        } else {
            return null;
        }
    }

    static Integer scanMarker(Text styledText, StaffDetectionConfig config) {
        return styledText == null ? null : (Integer) styledText.visit((style, component) -> {
            int index = 0;
            while (index < component.length()) {
                int codePoint = component.codePointAt(index);
                index += Character.charCount(codePoint);
                if (isMarker(codePoint, config)) {
                    TextColor textColor = style.getColor();
                    return Optional.of(textColor != null ? 0xFF000000 | textColor.getRgb() : 0);
                }
            }
            return Optional.empty();
        }, Style.EMPTY).orElse(null);
    }

    private static boolean isMarker(int codePoint, StaffDetectionConfig config) {
        if (config.symbols().indexOf(codePoint) >= 0) {
            return true;
        } else {
            return !config.fontIcons() ? false : codePoint >= 57344 && codePoint <= 63743 || codePoint >= 983040 && codePoint <= 1048573 || codePoint >= 1048576 && codePoint <= 1114109;
        }
    }

    private static StaffRank deriveRank(String rawText, List<String> keywords) {
        String letters = lettersOnly(rawText.toLowerCase(Locale.ROOT));
        if (letters.isEmpty()) {
            return null;
        }
        for (int index = 0; index < keywords.size(); index++) {
            String keyword = keywords.get(index);
            if (!keyword.isEmpty() && letters.contains(keyword)) {
                return new StaffRank(labelFor(keyword), keywords.size() - index);
            }
        }
        return null;
    }

    private static String labelFor(String keyword) {
        String label = RANK_LABELS.get(keyword);
        if (label != null) {
            return label;
        } else {
            return keyword.isEmpty() ? "Staff" : Character.toUpperCase(keyword.charAt(0)) + keyword.substring(1);
        }
    }

    private static String plain(Text text) {
        return text == null ? "" : text.getString();
    }

    private static String lettersOnly(String input) {
        StringBuilder builder = new StringBuilder(input.length());
        for (int index = 0; index < input.length(); index++) {
            char c = input.charAt(index);
            if (c >= 'a' && c <= 'z') {
                builder.append(c);
            }
        }
        return builder.toString();
    }

    private static String stripName(String name, String needle) {
        return needle != null && !needle.isEmpty() ? name.replaceAll("(?i)" + Pattern.quote(needle), " ") : name;
    }

    static {
        DEFAULT_SYMBOLS = "★☆✦✧✪✩✫✬✭✮✯⭐✰❂⚝✴✵✶✷✸✹⍟";
        MODE_NAMES = "Names Only";
        MODE_RANK = "Rank Only";
        MODE_STAR = "Star Only";
        MODE_STAR_RANK = "Star + Rank";
        String[] keywords = new String[] { "coowner", "owner", "manager", "administrator", "admin", "developer", "dev", "srmod", "seniormod", "moderator", "mod", "srhelper", "seniorhelper", "helper", "trialmod", "trial", "builder", "support", "staff" };
        DEFAULT_RANK_KEYWORDS = List.of(keywords);
        DEFAULT_RANK_KEYWORDS_STRING = String.join(", ", DEFAULT_RANK_KEYWORDS);
        Entry[] entries = new Entry[] { Map.entry("coowner", "Co-Owner"), Map.entry("owner", "Owner"), Map.entry("manager", "Manager"), Map.entry("administrator", "Admin"), Map.entry("admin", "Admin"), Map.entry("developer", "Dev"), Map.entry("dev", "Dev"), Map.entry("srmod", "Sr.Mod"), Map.entry("seniormod", "Sr.Mod"), Map.entry("moderator", "Mod"), Map.entry("mod", "Mod"), Map.entry("srhelper", "Sr.Helper"), Map.entry("seniorhelper", "Sr.Helper"), Map.entry("helper", "Helper"), Map.entry("trialmod", "Trial"), Map.entry("trial", "Trial"), Map.entry("builder", "Builder"), Map.entry("support", "Support"), Map.entry("staff", "Staff") };
        RANK_LABELS = Map.ofEntries(entries);
    }
}
