package dev.sober.modules;

import com.google.gson.JsonElement;
import com.google.gson.JsonParser;
import com.mojang.serialization.DynamicOps;
import com.mojang.serialization.JsonOps;
import dev.sober.SoberClient;
import dev.sober.module.Category;
import dev.sober.module.Module;
import dev.sober.setting.BoolSetting;
import dev.sober.setting.EnumSetting;
import dev.sober.setting.Setting;
import dev.sober.setting.StringSetting;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.Map.Entry;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.ingame.CreativeInventoryScreen;
import net.minecraft.client.gui.screen.ingame.InventoryScreen;
import net.minecraft.client.network.PlayerListEntry;
import net.minecraft.entity.Entity;
import net.minecraft.text.MutableText;
import net.minecraft.text.Style;
import net.minecraft.text.Text;
import net.minecraft.text.TextCodecs;

public class NameTags extends Module {
   private static volatile NameTags instance;
   private static volatile String cachedFrom = "";
   private static volatile String cachedTo = "";
   private static volatile Pattern cachedPattern;
   private static final String DEV_REFERENCE = "ArchivePedro";
   private final Setting<Boolean> showOwn = this.add(new BoolSetting("Show Own", "Shows your own name tag above your head in third person (F5).", true));
   private final Setting<String> customName = this.add(
         new StringSetting(
            "Custom Name",
            "Replaces your real name everywhere on your screen: name tag, chat, tab list and scoreboard. Only you see it. Turns the module on automatically.",
            ""
         )
      )
      .onChanged(this::nameChanged);
   private final Setting<NameTags.FakeRole> fakeRole;
   private final Setting<String> copyFrom;
   private final Setting<String> devIcon;
   private final Setting<String> staffIcon;
   private final Setting<String> copyIcon;
   private String decodedFrom;
   private Text decoded;
   private int ticks;
   private boolean warned;

   public NameTags() {
      super("Name Tags", "Shows your own name tag and lets you change the name you see for yourself.", Category.VISUALS);
      this.group("Fake Role");
      this.fakeRole = this.add(
            new EnumSetting<>(
               "Fake Role",
               "Puts a DonutSMP role icon in front of your own name tag: Developer is the purple icon, Staff the green one. Copy takes the icon of any player in the tab list. Only you see it.",
               NameTags.FakeRole.None
            )
         )
         .onChanged(v -> {
            if (v != NameTags.FakeRole.None && !this.isActive()) {
               this.setEnabled(true);
            }

            this.warned = false;
         });
      this.copyFrom = this.add(new StringSetting("Copy From", "Player in the tab list whose role icon gets copied.", ""))
         .visible(() -> this.fakeRole.get() == NameTags.FakeRole.Copy);
      this.devIcon = this.add(new StringSetting("Dev Icon", "", "", true)).visible(() -> false);
      this.staffIcon = this.add(new StringSetting("Staff Icon", "", "", true)).visible(() -> false);
      this.copyIcon = this.add(new StringSetting("Copy Icon", "", "", true)).visible(() -> false);
      instance = this;
   }

   public static String customName() {
      return instance == null ? "" : instance.customName.get();
   }

   public static void setCustomName(String name) {
      if (instance != null) {
         instance.customName.set(name == null ? "" : name);
      }
   }

   private void nameChanged(String value) {
      if (value != null && !value.isBlank() && !this.isActive()) {
         this.setEnabled(true);
      }

      refreshChat();
   }

   @Override
   public void onEnable() {
      refreshChat();
   }

   @Override
   public void onDisable() {
      refreshChat();
   }

   private static void refreshChat() {
      MinecraftClient mc = MinecraftClient.getInstance();
      if (mc != null) {
         mc.execute(() -> {
            if (mc.inGameHud != null) {
               mc.inGameHud.getChatHud().reset();
            }
         });
      }
   }

   @Override
   public void onTick() {
      if (++this.ticks % 40 == 0 && mc.getNetworkHandler() != null) {
         this.learn();
         if (this.fakeRole.get() != NameTags.FakeRole.None && this.icon() == null && !this.warned && this.ticks > 200) {
            this.warned = true;

            String who = switch ((NameTags.FakeRole)this.fakeRole.get()) {
               case Developer -> "ArchivePedro";
               case Copy -> this.copyFrom.get().isBlank() ? "the player in Copy From" : this.copyFrom.get().trim();
               default -> "a staff member";
            };
            this.warning("No role icon saved yet. It gets copied from the tab list as soon as %s is online once.", who);
         }
      }
   }

   private void learn() {
      Hud hud = SoberClient.MODULES.get(Hud.class);
      Set<String> staff = new HashSet<>();
      if (hud != null) {
         for (String part : hud.staffNames.get().split(",")) {
            String name = part.trim().toLowerCase(Locale.ROOT);
            if (!name.isEmpty() && !name.equalsIgnoreCase("ArchivePedro")) {
               staff.add(name);
            }
         }
      }

      String copyName = this.copyFrom.get().trim();
      Map<String, Integer> counts = new HashMap<>();
      Map<String, Text> prefixes = new HashMap<>();
      String devKey = null;

      for (PlayerListEntry entry : mc.getNetworkHandler().getPlayerList()) {
         Text display = entry.getDisplayName();
         if (display != null) {
            String name = entry.getProfile().name();
            Text[] parts = split(display, name);
            if (parts != null) {
               Text prefix = parts[0];
               String key = prefix.getString();
               if (!key.isBlank()) {
                  if (name.equalsIgnoreCase("ArchivePedro")) {
                     devKey = key;
                     store(this.devIcon, prefix);
                  } else if (staff.contains(name.toLowerCase(Locale.ROOT))) {
                     counts.merge(key, 1, Integer::sum);
                     prefixes.putIfAbsent(key, prefix);
                  }

                  if (this.fakeRole.get() == NameTags.FakeRole.Copy && !copyName.isEmpty() && name.equalsIgnoreCase(copyName)) {
                     store(this.copyIcon, prefix);
                  }
               }
            }
         }
      }

      String best = null;
      int bestCount = 0;

      for (Entry<String, Integer> count : counts.entrySet()) {
         if (!count.getKey().equals(devKey) && count.getValue() > bestCount) {
            best = count.getKey();
            bestCount = count.getValue();
         }
      }

      if (best != null) {
         store(this.staffIcon, prefixes.get(best));
      }
   }

   private static void store(Setting<String> setting, Text prefix) {
      String json = encode(prefix);
      if (!json.isEmpty() && !json.equals(setting.get())) {
         setting.set(json);
      }
   }

   private static DynamicOps<JsonElement> ops() {
      MinecraftClient mc = MinecraftClient.getInstance();
      return (DynamicOps<JsonElement>)(mc.world != null ? mc.world.getRegistryManager().getOps(JsonOps.INSTANCE) : JsonOps.INSTANCE);
   }

   private static String encode(Text text) {
      try {
         return TextCodecs.CODEC.encodeStart(ops(), text).result().<String>map(JsonElement::toString).orElse("");
      } catch (RuntimeException e) {
         return "";
      }
   }

   private Text icon() {
      String json = switch ((NameTags.FakeRole)this.fakeRole.get()) {
         case Developer -> (String)this.devIcon.get();
         case Staff -> (String)this.staffIcon.get();
         case Copy -> (String)this.copyIcon.get();
         default -> "";
      };
      if (json.isEmpty()) {
         return null;
      }

      if (json.equals(this.decodedFrom)) {
         return this.decoded;
      }

      this.decodedFrom = json;

      try {
         this.decoded = (Text)TextCodecs.CODEC.parse(ops(), JsonParser.parseString(json)).result().orElse(null);
      } catch (RuntimeException e) {
         this.decoded = null;
      }

      return this.decoded;
   }

   public static Text decorate(Entity entity, Text displayName) {
      MinecraftClient mc = MinecraftClient.getInstance();
      if (displayName != null && entity == mc.player) {
         NameTags module = instance;
         if (module != null && module.isActive() && module.fakeRole.get() != NameTags.FakeRole.None) {
            Text icon = module.icon();
            if (icon == null) {
               return displayName;
            }

            Text[] parts = split(displayName, mc.player.getGameProfile().name());
            return (Text)(parts == null ? Text.empty().append(icon.copy()).append(displayName) : join(parts, icon));
         } else {
            return displayName;
         }
      } else {
         return displayName;
      }
   }

   public static boolean isOwn(PlayerListEntry entry) {
      MinecraftClient mc = MinecraftClient.getInstance();
      return entry != null && mc.player != null && entry.getProfile().id().equals(mc.player.getUuid());
   }

   public static Text decorateText(Text text) {
      NameTags module = instance;
      if (module != null && text != null && module.isActive() && module.fakeRole.get() != NameTags.FakeRole.None) {
         MinecraftClient mc = MinecraftClient.getInstance();
         if (mc.player == null) {
            return text;
         }

         String name = mc.player.getGameProfile().name();
         if (!containsName(text.getString(), name)) {
            return text;
         }

         Text icon = module.icon();
         if (icon == null) {
            return text;
         }

         Text[] parts = split(text, name);
         return parts == null ? text : join(parts, icon);
      } else {
         return text;
      }
   }

   private static Text join(Text[] parts, Text icon) {
      MutableText out = Text.empty();
      if (!iconOnly(parts[0].getString())) {
         out.append(parts[0]);
      }

      return out.append(icon.copy()).append(parts[1]);
   }

   private static boolean iconOnly(String text) {
      int i = 0;

      while (i < text.length()) {
         int cp = text.codePointAt(i);
         boolean icon = Character.isWhitespace(cp) || cp >= 57344 && cp <= 63743 || cp >= 983040;
         if (!icon) {
            return false;
         }

         i += Character.charCount(cp);
      }

      return true;
   }

   private static boolean containsName(String text, String name) {
      if (name != null && !name.isEmpty()) {
         int length = name.length();

         for (int i = 0; i + length <= text.length(); i++) {
            if (text.regionMatches(true, i, name, 0, length)) {
               boolean before = i == 0 || !isNameChar(text.charAt(i - 1));
               boolean after = i + length == text.length() || !isNameChar(text.charAt(i + length));
               if (before && after) {
                  return true;
               }
            }
         }

         return false;
      } else {
         return false;
      }
   }

   private static boolean isNameChar(char c) {
      return c == '_' || c >= 'a' && c <= 'z' || c >= 'A' && c <= 'Z' || c >= '0' && c <= '9';
   }

   static Text[] split(Text text, String name) {
      if (name != null && !name.isEmpty()) {
         String lower = name.toLowerCase(Locale.ROOT);
         if (!text.getString().toLowerCase(Locale.ROOT).contains(lower)) {
            return null;
         }

         List<Text> siblings = text.getSiblings();
         String own = text.copyContentOnly().getString();
         if (!siblings.isEmpty() && !own.toLowerCase(Locale.ROOT).contains(lower)) {
            int index = -1;

            for (int i = 0; i < siblings.size(); i++) {
               if (siblings.get(i).getString().toLowerCase(Locale.ROOT).contains(lower)) {
                  index = i;
                  break;
               }
            }

            if (index >= 0) {
               MutableText prefix = text.copyContentOnly().setStyle(text.getStyle());

               for (int i = 0; i < index; i++) {
                  prefix.append(siblings.get(i).copy());
               }

               MutableText rest = Text.empty().setStyle(text.getStyle());
               Text[] inner = split(siblings.get(index), name);
               if (inner != null && !inner[0].getString().isEmpty()) {
                  prefix.append(inner[0]);
                  rest.append(inner[1]);
               } else {
                  rest.append(siblings.get(index).copy());
               }

               for (int i = index + 1; i < siblings.size(); i++) {
                  rest.append(siblings.get(i).copy());
               }

               return new Text[]{prefix, rest};
            }
         }

         List<Style> styles = new ArrayList<>();
         List<String> strings = new ArrayList<>();
         text.visit((stylex, string) -> {
            styles.add(stylex);
            strings.add(string);
            return Optional.empty();
         }, Style.EMPTY);
         MutableText prefix = Text.empty();
         MutableText rest = Text.empty();
         boolean found = false;

         for (int i = 0; i < strings.size(); i++) {
            String s = strings.get(i);
            Style style = styles.get(i);
            if (found) {
               rest.append(Text.literal(s).setStyle(style));
            } else {
               int at = s.toLowerCase(Locale.ROOT).indexOf(lower);
               if (at < 0) {
                  prefix.append(Text.literal(s).setStyle(style));
               } else {
                  if (at > 0) {
                     prefix.append(Text.literal(s.substring(0, at)).setStyle(style));
                  }

                  rest.append(Text.literal(s.substring(at)).setStyle(style));
                  found = true;
               }
            }
         }

         return found ? new Text[]{prefix, rest} : null;
      } else {
         return null;
      }
   }

   public static boolean showOwnTag(Entity entity) {
      NameTags module = instance;
      MinecraftClient mc = MinecraftClient.getInstance();
      if (module == null || !module.isActive() || !module.showOwn.get() || entity != mc.player) {
         return false;
      } else if (!MinecraftClient.isHudEnabled() || mc.options.getPerspective().isFirstPerson()) {
         return false;
      } else {
         return !(mc.currentScreen instanceof InventoryScreen) && !(mc.currentScreen instanceof CreativeInventoryScreen)
            ? !entity.isInvisibleTo(mc.player)
            : false;
      }
   }

   private static boolean containsIgnoreCase(String text, String part) {
      int length = part.length();

      for (int i = 0; i + length <= text.length(); i++) {
         if (text.regionMatches(true, i, part, 0, length)) {
            return true;
         }
      }

      return false;
   }

   public static String replace(String text) {
      NameTags module = instance;
      if (module != null && text != null && !text.isEmpty() && module.isActive()) {
         String to = module.customName.get().trim();
         if (to.isEmpty()) {
            return text;
         }

         MinecraftClient mc = MinecraftClient.getInstance();
         if (mc != null && mc.getSession() != null) {
            String from = mc.getSession().getUsername();
            if (from != null && !from.isEmpty() && !from.equals(to) && containsIgnoreCase(text, from)) {
               Pattern pattern = cachedPattern;
               if (pattern == null || !from.equals(cachedFrom) || !to.equals(cachedTo)) {
                  pattern = Pattern.compile("(?<![A-Za-z0-9_])" + Pattern.quote(from) + "(?![A-Za-z0-9_])", 2);
                  cachedFrom = from;
                  cachedTo = to;
                  cachedPattern = pattern;
               }

               try {
                  return pattern.matcher(text).replaceAll(Matcher.quoteReplacement(to));
               } catch (RuntimeException e) {
                  SoberClient.LOG.debug("Name replace failed", e);
                  return text;
               }
            } else {
               return text;
            }
         } else {
            return text;
         }
      } else {
         return text;
      }
   }

   public enum FakeRole {
      None,
      Developer,
      Staff,
      Copy;
   }
}
