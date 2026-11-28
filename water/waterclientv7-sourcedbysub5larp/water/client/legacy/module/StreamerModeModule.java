package water.client.legacy.module;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.minecraft.client.network.PlayerListEntry;
import net.minecraft.text.Text;
import water.client.internal.BooleanSetting;
import water.client.internal.ChatMessageEvent;
import water.client.internal.LegacySetting;
import water.client.internal.ModeValue;
import water.client.internal.ModuleLookup;
import water.client.internal.MultiSelectValue;
import water.client.internal.PartyManager;
import water.client.internal.PartyMember;
import water.client.internal.PlayerHealth;
import water.client.internal.SeparatorSetting;
import water.client.internal.ServerRanks;
import water.client.internal.Subscribe;
import water.client.internal.TextSetting;
import water.client.legacy.LegacyCategory;
import water.client.legacy.LegacyModule;

public final class StreamerModeModule extends LegacyModule {
  private static StreamerModeModule INSTANCE;
  private final SeparatorSetting nameSetting = new SeparatorSetting("Ник");
  private final MultiSelectValue hideWhoSetting =
      new MultiSelectValue(
          "Кого скрывать",
          "Какие имена маскировать",
          new String[] {"Себя", "Друзей", "Пати"},
          "Себя",
          "Друзей",
          "Пати");
  private final TextSetting protectedValueSetting;
  private final SeparatorSetting coordsSetting;
  private final BooleanSetting hideCoordsSetting;
  private final SeparatorSetting rankSetting;
  private final ModeValue customRankSetting;
  private Pattern pattern;
  private long updatedAtMillis;
  private static final long o = 400L;

  public StreamerModeModule() {
    super(
        "Streamer Mode",
        "Скрывает ваш ник, ники друзей/пати и координаты в отображаемом тексте.",
        LegacyCategory.UTILS);
    TextSetting textSetting =
        new TextSetting("Заменять имена на", "Текст для подмены скрываемых имён")
            .setString("Protected")
            .computeTextSetting(32);
    this.protectedValueSetting =
        textSetting.computeTextSetting(
            () -> {
              OptimizationModule.ensureInitialized();
              return !this.hideWhoSetting.unmodifiableList().isEmpty();
            });
    this.coordsSetting = new SeparatorSetting("Координаты");
    this.hideCoordsSetting =
        new BooleanSetting(
            "Скрыть координаты", "Маскировать координаты в HUD и F3 (#, #, #).", true);
    this.rankSetting = new SeparatorSetting("Ранг ReallyWorld");
    this.customRankSetting =
        new ModeValue(
                "Кастомный ранг",
                "Показывать выбранный донат ReallyWorld вместо своего (только у вас).",
                "Выкл",
                getSTRINGS())
            .computeModeValue(PlayerHealth::canNetworkHandlerForPlayerHealth);
    LegacySetting[] legacySettingArray = new LegacySetting[7];
    legacySettingArray[0] = this.nameSetting;
    legacySettingArray[1] = this.hideWhoSetting;
    legacySettingArray[2] = this.protectedValueSetting;
    legacySettingArray[3] = this.coordsSetting;
    legacySettingArray[4] = this.hideCoordsSetting;
    legacySettingArray[5] = this.rankSetting;
    legacySettingArray[6] = this.customRankSetting;
    this.setRunnable(legacySettingArray);
    INSTANCE = this;
  }

  private String getStringForProtectedValueSetting() {
    OptimizationModule.ensureInitialized();
    String value = this.protectedValueSetting.getValue();
    return value != null && !value.isEmpty() ? value : "Protected";
  }

  private static void isBlank(List list, String headAccessory, String headAccessory2) {
    OptimizationModule.ensureInitialized();
    if (headAccessory != null && !headAccessory.isBlank()) {
      if (headAccessory2 == null || !headAccessory.equalsIgnoreCase(headAccessory2)) {
        for (String text : (java.lang.Iterable<String>) (java.lang.Iterable<?>) list) {
          if (text.equalsIgnoreCase(headAccessory)) {
            return;
          }
        }
        list.add(headAccessory);
      }
    }
  }

  public static boolean isEnabledForINSTANCE() {
    OptimizationModule.ensureInitialized();
    return INSTANCE != null && INSTANCE.isEnabled();
  }

  public static Text isEnabled(Text displayName) {
    OptimizationModule.ensureInitialized();
    if (!isEnabledForINSTANCE()) {
      return displayName;
    }
    StreamerModeModule streamerModeModule = INSTANCE;
    String selected = streamerModeModule.customRankSetting.getSelected();
    return selected != null && !selected.isEmpty() && !selected.equals("Выкл")
        ? ServerRanks.matchesState(displayName, selected)
        : displayName;
  }

  public static Text getGameProfile(Text text) {
    OptimizationModule.ensureInitialized();
    if (isEnabledForINSTANCE() && text != null) {
      StreamerModeModule streamerModeModule = INSTANCE;
      String selected = streamerModeModule.customRankSetting.getSelected();
      if (selected != null && !selected.isEmpty() && !selected.equals("Выкл")) {
        String text2 =
            INSTANCE.instance.player != null && INSTANCE.instance.player.getGameProfile() != null
                ? INSTANCE.instance.player.getGameProfile().name()
                : null;
        return text2 != null
                && !text2.isBlank()
                && ServerRanks.isWhitespace(text.getString(), text2)
            ? ServerRanks.matchesState(text, selected)
            : text;
      } else {
        return text;
      }
    } else {
      return text;
    }
  }

  @Subscribe
  public void onTextFactory(ChatMessageEvent chatMessageEvent) {
    OptimizationModule.ensureInitialized();
    String string = chatMessageEvent.getString();
    if (string != null && !string.isEmpty()) {
      Pattern blankForPattern = this.isBlankForPattern();
      if (blankForPattern != null) {
        Matcher matcher = blankForPattern.matcher(string);
        String text =
            matcher.replaceAll(Matcher.quoteReplacement(this.getStringForProtectedValueSetting()));
        if (!text.equals(string)) {
          chatMessageEvent.setString(text);
        }
      }
    }
  }

  private static String[] getSTRINGS() {
    var strings = ServerRanks.getSTRINGS();
    OptimizationModule.ensureInitialized();
    String[] textArray = new String[strings.size() + 1];
    textArray[0] = "Выкл";
    for (int index = 0; index < strings.size(); index++) {
      textArray[index + 1] = strings.get(index);
    }
    return textArray;
  }

  private Set getProfile() {
    OptimizationModule.ensureInitialized();
    var list = ModuleLookup.emptyList();
    if (!list.isEmpty()
        && this.instance.player != null
        && this.instance.player.networkHandler != null) {
      HashSet hashSet = new HashSet();
      for (Object value : list) {
        if (value != null && !((String) value).isBlank()) {
          hashSet.add(((String) value).toLowerCase(Locale.ROOT));
        }
      }
      HashSet hashSet2 = new HashSet();
      for (PlayerListEntry playerListEntry : this.instance.player.networkHandler.getPlayerList()) {
        String text;
        if (playerListEntry.getProfile() != null
            && playerListEntry.getProfile().name() != null
            && hashSet.contains(
                (text = playerListEntry.getProfile().name()).toLowerCase(Locale.ROOT))) {
          hashSet2.add(text);
        }
      }
      return hashSet2;
    } else {
      return Set.of();
    }
  }

  private Pattern isBlank() {
    OptimizationModule.ensureInitialized();
    String text =
        this.instance.getSession() != null ? this.instance.getSession().getUsername() : null;
    String text2 =
        this.instance.player != null && this.instance.player.getGameProfile() != null
            ? this.instance.player.getGameProfile().name()
            : null;
    ArrayList arrayList = new ArrayList();
    if (this.hideWhoSetting.isSelected("Себя")) {
      Object value = null;
      List list = arrayList;
      String text3 = text;
      String headAccessory = (String) value;
      isBlank(list, text, headAccessory);
      Object value2 = null;
      list = arrayList;
      text3 = text2;
      String headAccessory3 = (String) value2;
      isBlank(list, text2, headAccessory3);
    }
    if (this.hideWhoSetting.isSelected("Друзей")) {
      for (String headAccessory5 :
          (java.lang.Iterable<String>) (java.lang.Iterable<?>) this.getProfile()) {
        List list4 = arrayList;
        isBlank(list4, headAccessory5, (text != null ? text : text2));
      }
    }
    if (this.hideWhoSetting.isSelected("Пати")) {
      for (PartyMember partyMember : PartyManager.INSTANCE.getPartyState().getPartyMembers()) {
        String text4 = partyMember.name();
        List list5 = arrayList;
        isBlank(list5, text4, (text != null ? text : text2));
      }
    }
    if (arrayList.isEmpty()) {
      return null;
    }
    arrayList.sort(Comparator.comparingInt(String::length).reversed());
    StringBuilder builder = new StringBuilder("(?i)(?<![A-Za-z0-9_])(");
    for (int index = 0; index < arrayList.size(); index++) {
      if (index > 0) {
        builder.append('|');
      }
      builder.append(Pattern.quote((String) arrayList.get(index)));
    }
    builder.append(")(?![A-Za-z0-9_])");
    return Pattern.compile(builder.toString());
  }

  private Pattern isBlankForPattern() {
    OptimizationModule.ensureInitialized();
    long updatedAtMillis2 = System.currentTimeMillis();
    if (updatedAtMillis2 - this.updatedAtMillis < o) {
      return this.pattern;
    } else {
      this.updatedAtMillis = updatedAtMillis2;
      this.pattern = this.isBlank();
      return this.pattern;
    }
  }

  public static boolean isEnabledForHideCoordsSetting() {
    OptimizationModule.ensureInitialized();
    if (isEnabledForINSTANCE()) {
      StreamerModeModule streamerModeModule = INSTANCE;
      if (streamerModeModule.hideCoordsSetting.getValue()) {
        return true;
      }
    }
    return false;
  }
}
