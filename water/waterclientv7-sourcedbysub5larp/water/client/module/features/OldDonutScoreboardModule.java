package water.client.module.features;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.UUID;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.network.PlayerListEntry;
import net.minecraft.scoreboard.Scoreboard;
import net.minecraft.scoreboard.ScoreboardDisplaySlot;
import net.minecraft.scoreboard.ScoreboardEntry;
import net.minecraft.scoreboard.ScoreboardObjective;
import net.minecraft.scoreboard.Team;
import net.minecraft.text.MutableText;
import net.minecraft.text.Style;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;
import water.client.internal.SettingValue;
import water.client.module.FeatureCategory;
import water.client.module.FeatureModule;

public final class OldDonutScoreboardModule extends FeatureModule {
  public static OldDonutScoreboardModule INSTANCE;
  private final SettingValue<Boolean> hideVanillaSetting = new SettingValue<>("Hide Vanilla", true);
  private final SettingValue<Double> scaleSetting = new SettingValue<>("Scale", 1.0, 0.5, 3.0);
  private final SettingValue<Integer> settingValue = new SettingValue<>("X", -1, -1, 3000);
  private final SettingValue<Integer> primarySettingValue = new SettingValue<>("Y", -1, -1, 3000);
  private int count;
  private long updatedAtMillis;
  private static final long o = 60000L;

  public OldDonutScoreboardModule() {
    super("Old Donut Scoreboard", FeatureCategory.DONUT);
    this.addSetting(this.hideVanillaSetting);
    this.addSetting(this.scaleSetting);
    this.addSetting(this.settingValue);
    this.addSetting(this.primarySettingValue);
    INSTANCE = this;
  }

  public static boolean isEnabledForINSTANCE() {
    SpawnerProtectModule.ensureInitialized();
    OldDonutScoreboardModule oldDonutScoreboardModule = INSTANCE;
    if (oldDonutScoreboardModule != null && oldDonutScoreboardModule.isEnabled()) {
      if (oldDonutScoreboardModule.hideVanillaSetting.getValue()) {
        return true;
      }
    }
    return false;
  }

  public static void isEnabled(DrawContext drawContext) {
    SpawnerProtectModule.ensureInitialized();
    OldDonutScoreboardModule oldDonutScoreboardModule = INSTANCE;
    if (oldDonutScoreboardModule != null && oldDonutScoreboardModule.isEnabled()) {
      oldDonutScoreboardModule.getMatrices(drawContext);
    }
  }

  private void getMatrices(DrawContext drawContext) {
    SpawnerProtectModule.ensureInitialized();
    MinecraftClient instance = MinecraftClient.getInstance();
    if (instance != null
        && instance.player != null
        && instance.world != null
        && instance.textRenderer != null) {
      OldDonutScoreboardModule.ScoreboardValues scoreboard = this.getScoreboard(instance);
      ArrayList arrayList = new ArrayList(8);
      arrayList.add(Text.empty());
      String string2 = scoreboard.string;
      String string3 = computeString(string2);
      arrayList.add(statRow("$", "Money", string3, 65280, true));
      String primaryString2 = scoreboard.primaryString;
      String string4 = computeString(primaryString2);
      arrayList.add(statRow("★", "Shards", string4, 10813692, false));
      String secondaryString2 = scoreboard.secondaryString;
      String string5 = computeString(secondaryString2);
      arrayList.add(statRow("⚔", "Kills", string5, 16711680, false));
      String tertiaryString2 = scoreboard.tertiaryString;
      String string6 = computeString(tertiaryString2);
      arrayList.add(statRow("☠", "Deaths", string6, 16546163, false));
      String quaternaryString2 = scoreboard.quaternaryString;
      String string7 = computeString(quaternaryString2);
      arrayList.add(statRow("⌚", "Playtime", string7, 16766464, false));
      arrayList.add(Text.empty());
      String quinaryString2 = scoreboard.quinaryString;
      String text = computeString(quinaryString2);
      arrayList.add(footerRow(text));
      MutableText text2 = donutTitle();
      int width = instance.textRenderer.getWidth(text2);
      for (Text text3 : (java.lang.Iterable<Text>) (java.lang.Iterable<?>) arrayList) {
        width = Math.max(width, instance.textRenderer.getWidth(text3));
      }
      int x2 = width + 6;
      int y2 = 11 + arrayList.size() * 9 + 2;
      float x = Math.max(0.5F, Math.min(3.0F, this.scaleSetting.getValue().floatValue()));
      int intValue = Math.round(x2 * x);
      int intValue2 = Math.round(y2 * x);
      int intValue3;
      if (this.settingValue.getValue() < 0) {
        intValue3 = drawContext.getScaledWindowWidth() - intValue - 2;
      } else {
        intValue3 = this.settingValue.getValue();
      }
      int x3 = intValue3;
      int intValue4;
      if (this.primarySettingValue.getValue() < 0) {
        intValue4 = (drawContext.getScaledWindowHeight() - intValue2) / 2;
      } else {
        intValue4 = this.primarySettingValue.getValue();
      }
      drawContext.getMatrices().pushMatrix();
      drawContext.getMatrices().translate(x3, intValue4);
      drawContext.getMatrices().scale(x, x);
      drawContext.fill(0, 0, x2, 11, Integer.MIN_VALUE);
      drawContext.fill(0, 11, x2, y2, 1610612736);
      drawContext.drawText(
          instance.textRenderer,
          text2,
          (x2 - instance.textRenderer.getWidth(text2)) / 2,
          2,
          -1,
          false);
      byte y3 = 12;
      for (Text text4 : (java.lang.Iterable<Text>) (java.lang.Iterable<?>) arrayList) {
        drawContext.drawText(instance.textRenderer, text4, 3, y3, -1, false);
        y3 += 9;
      }
      drawContext.getMatrices().popMatrix();
    }
  }

  private OldDonutScoreboardModule.ScoreboardValues getScoreboard(MinecraftClient minecraftClient) {
    SpawnerProtectModule.ensureInitialized();
    OldDonutScoreboardModule.ScoreboardValues scoreboardValues =
        new OldDonutScoreboardModule.ScoreboardValues();
    try {
      Scoreboard scoreboard = minecraftClient.world.getScoreboard();
      ScoreboardObjective objectiveForSlot =
          scoreboard.getObjectiveForSlot(ScoreboardDisplaySlot.SIDEBAR);
      if (objectiveForSlot == null) {
        String quinaryString2 = String.valueOf(this.getLatency(minecraftClient));
        scoreboardValues.quinaryString = quinaryString2;
        return scoreboardValues;
      }
      var scoreboardEntries = scoreboard.getScoreboardEntries(objectiveForSlot);
      ArrayList arrayList = new ArrayList(scoreboardEntries);
      arrayList.sort(Comparator.comparingInt(ScoreboardEntry::value).reversed());
      boolean[] flags = new boolean[5];
      int index = 0;
      for (ScoreboardEntry scoreboardEntry :
          (java.lang.Iterable<ScoreboardEntry>) (java.lang.Iterable<?>) arrayList) {
        String append = this.getAppend(scoreboard, scoreboardEntry);
        if (!append.isEmpty()) {
          String text = append.toLowerCase();
          if (!flags[0]) {
            String[] textArray = new String[] {"$", "money", "balance", "coins", "bal"};
            if (isLetter(append, text, textArray)) {
              String string2 = isDigitWithString(append);
              scoreboardValues.string = string2;
              flags[0] = true;
              index++;
              continue;
            }
          }
          if (!flags[1]) {
            String[] textArray2 = new String[] {"*", "shard", "nirmata", "gem"};
            if (isLetter(append, text, textArray2)) {
              String primaryString2 = isDigitWithString(append);
              scoreboardValues.primaryString = primaryString2;
              flags[1] = true;
              index++;
              continue;
            }
          }
          if (!flags[2]) {
            String[] textArray3 = new String[] {"kill"};
            if (isLetter(append, text, textArray3)) {
              String secondaryString2 = isDigitWithString(append);
              scoreboardValues.secondaryString = secondaryString2;
              flags[2] = true;
              index++;
              continue;
            }
          }
          if (!flags[3]) {
            String[] textArray4 = new String[] {"death"};
            if (isLetter(append, text, textArray4)) {
              String tertiaryString2 = isDigitWithString(append);
              scoreboardValues.tertiaryString = tertiaryString2;
              flags[3] = true;
              index++;
              continue;
            }
          }
          if (!flags[4]) {
            String[] textArray5 = new String[] {"playtime", "play time", "time played", "uptime"};
            if (isLetter(append, text, textArray5)) {
              String quaternaryString2 = matches(append);
              scoreboardValues.quaternaryString = quaternaryString2;
              flags[4] = true;
              index++;
            }
          }
        }
      }
      if (index < 3) {
        List list = arrayList;
        this.getFirst(scoreboard, list, scoreboardValues, flags);
      }
      String quinaryString3 = String.valueOf(this.getLatency(minecraftClient));
      scoreboardValues.quinaryString = quinaryString3;
    } catch (Throwable failure) {
      String quinaryString4 = String.valueOf(this.getLatency(minecraftClient));
      scoreboardValues.quinaryString = quinaryString4;
    }
    return scoreboardValues;
  }

  private void getFirst(
      Scoreboard scoreboard,
      List list,
      OldDonutScoreboardModule.ScoreboardValues scoreboardValues,
      boolean[] flags) {
    ArrayList arrayList = new ArrayList();
    SpawnerProtectModule.ensureInitialized();
    for (ScoreboardEntry scoreboardEntry :
        (java.lang.Iterable<ScoreboardEntry>) (java.lang.Iterable<?>) list) {
      String append = this.getAppend(scoreboard, scoreboardEntry);
      if (!append.isEmpty()) {
        if (!looksLikeSeparator(append)) {
          arrayList.add(append);
        }
      }
    }
    byte byteValue;
    label62:
    {
      if (!arrayList.isEmpty()) {
        Object first = arrayList.getFirst();
        String text = (String) first;
        if (!isDigit(text)) {
          byteValue = 1;
          break label62;
        }
      }
      byteValue = 0;
    }
    byte byteValue2 = byteValue;
    String[] textArray = new String[5];
    for (int index = 0;
        index + byteValue2 < arrayList.size() && index < textArray.length;
        index++) {
      textArray[index] = (String) arrayList.get(index + byteValue2);
    }
    if (!flags[0] && textArray[0] != null) {
      String text2 = textArray[0];
      String string2 = isDigitWithString(text2);
      scoreboardValues.string = string2;
    }
    if (!flags[1] && textArray[1] != null) {
      String text3 = textArray[1];
      String primaryString2 = isDigitWithString(text3);
      scoreboardValues.primaryString = primaryString2;
    }
    if (!flags[2] && textArray[2] != null) {
      String text4 = textArray[2];
      String secondaryString2 = isDigitWithString(text4);
      scoreboardValues.secondaryString = secondaryString2;
    }
    if (!flags[3] && textArray[3] != null) {
      String text5 = textArray[3];
      String tertiaryString2 = isDigitWithString(text5);
      scoreboardValues.tertiaryString = tertiaryString2;
    }
    if (!flags[4] && textArray[4] != null) {
      String text6 = textArray[4];
      String quaternaryString2 = matches(text6);
      scoreboardValues.quaternaryString = quaternaryString2;
    }
  }

  private String getAppend(Scoreboard scoreboard, ScoreboardEntry scoreboardEntry) {
    SpawnerProtectModule.ensureInitialized();
    Text name = scoreboardEntry.name();
    if (name == null) {
      name = Text.literal(scoreboardEntry.owner() == null ? "" : scoreboardEntry.owner());
    }
    Text text = name;
    try {
      Team scoreHolderTeam = scoreboard.getScoreHolderTeam(scoreboardEntry.owner());
      if (scoreHolderTeam != null) {
        text = scoreHolderTeam.decorateName(name);
      }
    } catch (Throwable failure) {
    }
    String string2 = text.getString();
    return getAppend(string2);
  }

  private int getLatency(MinecraftClient minecraftClient) {
    int latencyForPlayer = this.getLatencyForPlayer(minecraftClient);
    SpawnerProtectModule.ensureInitialized();
    long updatedAtMillis2 = System.currentTimeMillis();
    if (latencyForPlayer > 0) {
      this.count = latencyForPlayer;
      this.updatedAtMillis = updatedAtMillis2;
      return latencyForPlayer;
    }
    if (this.count > 0) {
      if (updatedAtMillis2 - this.updatedAtMillis < o) {
        return this.count;
      }
    }
    return 0;
  }

  private int getLatencyForPlayer(MinecraftClient minecraftClient) {
    SpawnerProtectModule.ensureInitialized();
    if (minecraftClient.player != null && minecraftClient.getNetworkHandler() != null) {
      try {
        UUID uuid = minecraftClient.player.getUuid();
        String string2 = minecraftClient.player.getName().getString();
        PlayerListEntry playerListEntry =
            minecraftClient.getNetworkHandler().getPlayerListEntry(uuid);
        if (playerListEntry != null && playerListEntry.getLatency() > 0) {
          return playerListEntry.getLatency();
        }
        for (PlayerListEntry playerListEntry2 :
            minecraftClient.getNetworkHandler().getPlayerList()) {
          if (playerListEntry2 != null && playerListEntry2.getProfile() != null) {
            if (uuid.equals(playerListEntry2.getProfile().id())
                && playerListEntry2.getLatency() > 0) {
              return playerListEntry2.getLatency();
            }
            if (string2.equals(playerListEntry2.getProfile().name())
                && playerListEntry2.getLatency() > 0) {
              return playerListEntry2.getLatency();
            }
          }
        }
        for (PlayerListEntry playerListEntry3 :
            minecraftClient.getNetworkHandler().getPlayerList()) {
          if (playerListEntry3 != null && playerListEntry3.getLatency() > 0) {
            return playerListEntry3.getLatency();
          }
        }
      } catch (Throwable failure) {
      }
      return 0;
    } else {
      return 0;
    }
  }

  private static MutableText statRow(
      String string2, String text, String string3, int rgbColor, boolean bold) {
    return Text.empty()
        .append(Text.literal(string2).setStyle(Style.EMPTY.withColor(rgbColor).withBold(bold)))
        .append(Text.literal(" " + text + " ").formatted(Formatting.GRAY))
        .append(Text.literal(string3).styled(style -> style.withColor(rgbColor)));
  }

  private static MutableText footerRow(String text) {
    return Text.empty()
        .append(Text.literal("EU Central ").styled(style -> style.withColor(11184810)))
        .append(Text.literal("(" + text + "ms)").styled(style2 -> style2.withColor(42751)));
  }

  private static MutableText donutTitle() {
    int[] intValues = new int[] {32252, 35068, 37628, 40444, 43260, 46076, 48892, 51708, 54524};
    SpawnerProtectModule.ensureInitialized();
    MutableText mutableText = Text.empty();
    for (int index = 0; index < "Donut SMP".length(); index++) {
      int rgbColor = intValues[Math.min(index, 8)];
      mutableText.append(
          Text.literal(String.valueOf("Donut SMP".charAt(index)))
              .styled(style -> style.withColor(rgbColor).withBold(true)));
    }
    return mutableText;
  }

  private static boolean isLetter(String text, String text2, String... textArray) {
    int length = textArray.length;
    SpawnerProtectModule.ensureInitialized();
    for (int index = 0; index < length; index++) {
      String text3 = textArray[index];
      if (text3 != null && !text3.isEmpty()) {
        if (text.contains(text3)) {
          return true;
        }
        if (isLetter(text3) && text2.contains(text3.toLowerCase())) {
          return true;
        }
      }
    }
    return false;
  }

  private static boolean isLetter(String text) {
    SpawnerProtectModule.ensureInitialized();
    for (int index = 0; index < text.length(); index++) {
      if (Character.isLetter(text.charAt(index))) {
        return true;
      }
    }
    return false;
  }

  private static boolean looksLikeSeparator(String text) {
    SpawnerProtectModule.ensureInitialized();
    String text2 = getAppend(text);
    return text2.isEmpty()
        || text2
            .chars()
            .allMatch(
                intValue -> {
                  SpawnerProtectModule.ensureInitialized();
                  return intValue == 32
                      || intValue == 45
                      || intValue == 95
                      || intValue == 46
                      || intValue == 42;
                });
  }

  private static boolean isDigit(String text) {
    SpawnerProtectModule.ensureInitialized();
    for (int index = 0; index < text.length(); index++) {
      if (Character.isDigit(text.charAt(index))) {
        return true;
      }
    }
    return false;
  }

  private static String isDigitWithString(String text) {
    SpawnerProtectModule.ensureInitialized();
    String text2 = getAppend(text);
    if (text2.isEmpty()) {
      return "0";
    }
    String[] textArray = text2.split("\\s+");
    for (int index = textArray.length - 1; index >= 0; index--) {
      String text3 = textArray[index];
      if (isDigit(text3)) {
        return textArray[index];
      }
    }
    for (int index2 = textArray.length - 1; index2 >= 0; index2--) {
      if (!textArray[index2].isEmpty()) {
        return textArray[index2];
      }
    }
    return "0";
  }

  private static String matches(String text) {
    SpawnerProtectModule.ensureInitialized();
    String text2 = getAppend(text);
    if (text2.isEmpty()) {
      return "0";
    }
    String[] textArray = text2.split("\\s+");
    ArrayList arrayList = new ArrayList();
    for (int index = textArray.length - 1; index >= 0; index--) {
      String text3 = textArray[index];
      if (!text3.matches("\\d+[dhmsy]") && !text3.matches("\\d+")) {
        break;
      }
      arrayList.add(0, text3);
    }
    String text4;
    if (!arrayList.isEmpty()) {
      text4 = String.join(" ", arrayList);
    } else {
      text4 = isDigitWithString(text2);
    }
    return text4;
  }

  private static String getAppend(String text) {
    SpawnerProtectModule.ensureInitialized();
    if (text == null) {
      return "";
    }
    StringBuilder builder = new StringBuilder(text.length());
    for (int index = 0; index < text.length(); index++) {
      char character = text.charAt(index);
      if (character == 167) {
        index++;
      } else {
        int type = Character.getType(character);
        if (type != 15
            && type != 16
            && type != 19
            && character != 8203
            && character != 8204
            && character != 8205
            && character != '\ufeff') {
          builder.append(character);
        } else {
          builder.append(' ');
        }
      }
    }
    return builder.toString().trim();
  }

  private static String computeString(String text) {
    SpawnerProtectModule.ensureInitialized();
    return text != null && !text.isEmpty() ? text : "0";
  }

  private static final class ScoreboardValues {
    private String string;
    private String primaryString;
    private String secondaryString;
    private String tertiaryString;
    private String quaternaryString;
    private String quinaryString;

    private ScoreboardValues() {
      this.string = "0";
      this.primaryString = "0";
      this.secondaryString = "0";
      this.tertiaryString = "0";
      this.quaternaryString = "0";
      this.quinaryString = "0";
    }
  }
}
