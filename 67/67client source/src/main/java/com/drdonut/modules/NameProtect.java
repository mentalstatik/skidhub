package com.drdonut.modules;

import com.drdonut.module.Category;
import com.drdonut.module.Module;
import com.mojang.authlib.GameProfile;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Map.Entry;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayNetworkHandler;
import net.minecraft.client.network.PlayerListEntry;
import net.minecraft.text.MutableText;
import net.minecraft.text.PlainTextContent;
import net.minecraft.text.Text;
import net.minecraft.text.TextContent;
import net.minecraft.text.TranslatableTextContent;

public class NameProtect extends Module {

    public final TextSetting ownName = this.addSetting(new TextSetting("Your Alias", "What your own name is replaced with", "You", 16, "You"));

    public final ModeSetting style = this.addSetting(new ModeSetting("Others", "How other players' names are replaced", "Aliases", "Aliases", "Blank", "Player #"));

    public final BoolSetting selfOnly = this.addSetting(new BoolSetting("Self Only", "Only hide your own name, leave others alone", false));

    private static final int SEEN_CAP;

    private final LinkedHashMap<String, String> seen = new LinkedHashMap<String, String>(16, 0.75F, true) {

        @Override
        protected boolean removeEldestEntry(Entry<String, String> entry) {
            return this.size() > 256;
        }
    };

    private String cacheSig = null;

    private Map<String, String> cachedTargets = Map.of();

    private Pattern cachedPattern = null;

    private ClientPlayNetworkHandler lastConnection = null;

    public NameProtect() {
        super("NameProtect", "Hides player names in clips", Category.MISC);
    }

    private String selfName() {
        MinecraftClient client = MinecraftClient.getInstance();
        return client.player == null ? null : client.player.getGameProfile().name();
    }

    private boolean isSelf(String text) {
        String selfName = this.selfName();
        return selfName != null && selfName.equalsIgnoreCase(text);
    }

    public String styledFor(String name) {
        if (!this.isSelf(name)) {
            if (this.style.is("Blank")) {
                return "";
            } else {
                return this.style.is("Player #") ? "Player " + (Math.floorMod(name.toLowerCase(Locale.ROOT).hashCode(), 99) + 1) : "Player";
            }
        } else {
            String alias = this.ownName.get();
            return alias != null && !alias.isBlank() ? alias : "You";
        }
    }

    private Map<String, String> buildTargets() {
        Map<String, String> targets = new LinkedHashMap<>();
        MinecraftClient client = MinecraftClient.getInstance();
        ClientPlayNetworkHandler clientPlayNetworkHandler = client.getNetworkHandler();
        if (clientPlayNetworkHandler != this.lastConnection) {
            this.seen.clear();
            this.lastConnection = clientPlayNetworkHandler;
        }
        String selfName = this.selfName();
        if (selfName != null && !selfName.isEmpty()) {
            this.seen.put(selfName.toLowerCase(Locale.ROOT), selfName);
            targets.put(selfName, this.styledFor(selfName));
        }
        boolean flag = !this.selfOnly.get();
        if (clientPlayNetworkHandler != null) {
            for (PlayerListEntry entry : clientPlayNetworkHandler.getPlayerList()) {
                GameProfile gameProfile = entry.getProfile();
                String name = gameProfile == null ? null : gameProfile.name();
                if (name != null && !name.isEmpty()) {
                    this.seen.put(name.toLowerCase(Locale.ROOT), name);
                    if (flag) {
                        targets.putIfAbsent(name, this.styledFor(name));
                    }
                }
            }
        }
        if (flag) {
            for (String name : new ArrayList<>(this.seen.values())) {
                targets.putIfAbsent(name, this.styledFor(name));
            }
        }
        targets.entrySet().removeIf(entry -> entry.getKey().equalsIgnoreCase(entry.getValue()));
        return targets;
    }

    private void ensureCache() {
        MinecraftClient client = MinecraftClient.getInstance();
        int age = client.player == null ? -1 : client.player.age;
        String signature = age + "|" + this.selfOnly.get() + "|" + this.style.get() + "|" + this.ownName.get();
        if (!signature.equals(this.cacheSig)) {
            this.cacheSig = signature;
            this.cachedTargets = this.buildTargets();
            this.cachedPattern = buildPattern(this.cachedTargets);
        }
    }

    private static Pattern buildPattern(Map<String, String> targets) {
        if (targets.isEmpty()) {
            return null;
        }
        List<String> names = new ArrayList<>(targets.keySet());
        names.sort((left, right) -> Integer.compare(right.length(), left.length()));
        StringBuilder pattern = new StringBuilder("(?i)(?<![A-Za-z0-9_])(");
        for (int index = 0; index < names.size(); index++) {
            if (index > 0) {
                pattern.append((char) 124);
            }
            pattern.append(Pattern.quote(names.get(index)));
        }
        pattern.append(")(?![A-Za-z0-9_])");
        return Pattern.compile(pattern.toString());
    }

    public String replacementForDisplay(String display) {
        if (display != null && !display.isEmpty()) {
            this.ensureCache();
            if (this.cachedPattern == null) {
                return null;
            }
            String rewritten = this.replaceNames(display);
            return rewritten.equals(display) ? null : rewritten;
        } else {
            return null;
        }
    }

    public Text censorChat(Text text) {
        if (text == null) {
            return null;
        }
        this.ensureCache();
        return this.cachedPattern == null ? text : this.rewrite(text);
    }

    private Text rewrite(Text text) {
        TextContent textContent = text.getContent();
        MutableText mutableText;
        if (textContent instanceof PlainTextContent plainTextContent) {
            mutableText = MutableText.of(PlainTextContent.of(this.replaceNames(plainTextContent.string())));
        } else if (textContent instanceof TranslatableTextContent translatableTextContent) {
            Object[] object = translatableTextContent.getArgs();
            Object[] rewritten = new Object[object.length];
            for (int index = 0; index < object.length; index++) {
                Object arg = object[index];
                if (arg instanceof Text nestedText) {
                    rewritten[index] = this.rewrite(nestedText);
                } else if (arg instanceof String stringArg) {
                    rewritten[index] = this.replaceNames(stringArg);
                } else {
                    rewritten[index] = arg;
                }
            }
            mutableText = MutableText.of(new TranslatableTextContent(translatableTextContent.getKey(), translatableTextContent.getFallback(), rewritten));
        } else {
            mutableText = MutableText.of(textContent);
        }
        mutableText.setStyle(text.getStyle());
        for (Text sibling : text.getSiblings()) {
            mutableText.append(this.rewrite(sibling));
        }
        return mutableText;
    }

    private String replaceNames(String name) {
        if (name != null && !name.isEmpty() && this.cachedPattern != null) {
            Matcher matcher = this.cachedPattern.matcher(name);
            if (!matcher.find()) {
                return name;
            }
            StringBuilder rewritten = new StringBuilder(name.length());
            int cursor = 0;
            while (matcher.find()) {
                String match = matcher.group(1);
                String replacement = this.aliasFor(match);
                rewritten.append(name, cursor, matcher.start());
                rewritten.append(replacement != null ? replacement : match);
                cursor = matcher.end();
            }
            rewritten.append(name, cursor, name.length());
            return rewritten.toString();
        } else {
            return name;
        }
    }

    private String aliasFor(String name) {
        String replacement = this.cachedTargets.get(name);
        if (replacement != null) {
            return replacement;
        }
        for (Entry<String, String> entry : this.cachedTargets.entrySet()) {
            if (entry.getKey().equalsIgnoreCase(name)) {
                return entry.getValue();
            }
        }
        return null;
    }

    static {
        SEEN_CAP = 256;
    }
}
