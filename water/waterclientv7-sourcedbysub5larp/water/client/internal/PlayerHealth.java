package water.client.internal;

import java.util.ArrayList;
import java.util.Locale;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.hud.ClientBossBar;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.s2c.play.WorldTimeUpdateS2CPacket;
import net.minecraft.scoreboard.ReadableScoreboardScore;
import net.minecraft.scoreboard.Scoreboard;
import net.minecraft.scoreboard.ScoreboardCriterion.RenderType;
import net.minecraft.scoreboard.ScoreboardDisplaySlot;
import net.minecraft.scoreboard.ScoreboardEntry;
import net.minecraft.scoreboard.ScoreboardObjective;
import net.minecraft.scoreboard.Team;
import net.minecraft.util.math.MathHelper;
import water.client.mixin.BossBarHudMixin;
import water.client.module.FeatureModule;

public final class PlayerHealth {
  private static final MinecraftClient instance = MinecraftClient.getInstance();
  private static long timestamp;
  private static long primaryTimestamp;
  private static long updatedAtNanos;
  private static long secondaryTimestamp;
  private static volatile boolean enabled = true;
  private static volatile float amount = 20.0F;
  private static volatile String string;

  private PlayerHealth() {}

  private static String trim(String text) {
    return isWhitespace(text).replace(' ', ' ').trim();
  }

  public static void resetUpdatedAtNanos(Packet<?> packet) {
    if (enabled) {
      resetUpdatedAtNanosForPlayerHealth();
    } else {
      if (packet instanceof WorldTimeUpdateS2CPacket) {
        clamp();
      }
    }
  }

  public static float getHealth(LivingEntity scoreHolder) {
    if (scoreHolder == null) {
      return 0.0F;
    }
    if (scoreHolder instanceof PlayerEntity scoreHolder2
        && instance.player != null
        && scoreHolder2 != instance.player
        && !enabled) {
      float floatValue;
      if ((floatValue = getScore(scoreHolder2)) >= 0.0F) {
        return floatValue;
      }
    }
    float floatValue2 = Math.max(0.0F, scoreHolder.getHealth());
    return floatValue2 + Math.max(0.0F, scoreHolder.getAbsorptionAmount());
  }

  private static int isDigit(String text, String text2) {
    if (text != null && !text.isEmpty()) {
      String text3 = getAppend(text);
      if (text2 != null && !text2.isEmpty()) {
        text3 = text3.replace(text2, " ");
      }
      String text4 = text3.toLowerCase(Locale.ROOT);
      ArrayList arrayList = new ArrayList();
      int intValue = 0;
      while (intValue < text3.length()) {
        int intValue2 = text3.codePointAt(intValue);
        if (matchesCount(intValue2)) {
          arrayList.add(intValue);
        }
        intValue += Character.charCount(intValue2);
      }
      for (String text5 : new String[] {"здоров", "health", "heart", "хп", "hp", "жизн"}) {
        for (int intValue3 = text4.indexOf(text5);
            intValue3 >= 0;
            intValue3 = text4.indexOf(text5, intValue3 + 1)) {
          arrayList.add(intValue3);
        }
      }
      if (arrayList.isEmpty()) {
        return -1;
      }
      intValue = -1;
      int MAX_VALUE = Integer.MAX_VALUE;
      int index = 0;
      while (true) {
        int intValue4;
        int intValue5;
        while (true) {
          if (index >= text3.length()) {
            return intValue;
          }
          if (Character.isDigit(text3.charAt(index))) {
            int intValue6 = index;
            while (index < text3.length() && Character.isDigit(text3.charAt(index))) {
              index++;
            }
            intValue4 = (intValue6 + index) / 2;
            try {
              intValue5 = Integer.parseInt(text3.substring(intValue6, index));
              break;
            } catch (NumberFormatException failure) {
            }
          } else {
            index++;
          }
        }
        for (int intValue7 : (java.lang.Iterable<Integer>) (java.lang.Iterable<?>) arrayList) {
          int intValue8 = Math.abs(intValue4 - intValue7);
          if (intValue8 < MAX_VALUE) {
            MAX_VALUE = intValue8;
            intValue = intValue5;
          }
        }
      }
    } else {
      return -1;
    }
  }

  private static boolean canRenderType(ScoreboardObjective scoreboardObjective) {
    if (scoreboardObjective.getRenderType() == RenderType.HEARTS) {
      return true;
    }
    String text =
        (scoreboardObjective.getName() + " " + scoreboardObjective.getDisplayName().getString())
            .toLowerCase(Locale.ROOT);
    if (!text.contains("health")
        && !text.contains("heart")
        && !text.contains("hp")
        && !text.contains("здоров")
        && !text.contains("хп")
        && !text.contains("жизн")) {
      for (int index = 0; index < text.length(); index++) {
        int intValue = text.codePointAt(index);
        if (matchesCount(intValue)) {
          return true;
        }
      }
      return false;
    } else {
      return true;
    }
  }

  private static String getAppend(String text) {
    StringBuilder builder = new StringBuilder(text.length());
    for (int index = 0; index < text.length(); index++) {
      char character = text.charAt(index);
      if (character == 167 && index + 1 < text.length()) {
        index++;
      } else {
        builder.append(character);
      }
    }
    return builder.toString();
  }

  public static String computeString(float floatValue) {
    if (floatValue >= 100.0F) {
      return Integer.toString((int) floatValue);
    } else {
      return floatValue >= 10.0F
          ? String.format(Locale.ROOT, "%.1f", floatValue)
          : String.format(Locale.ROOT, "%.2f", floatValue);
    }
  }

  public static int getString() {
    if (instance.world == null) {
      return -1;
    }
    Scoreboard scoreboard = instance.world.getScoreboard();
    ScoreboardObjective objectiveForSlot =
        scoreboard.getObjectiveForSlot(ScoreboardDisplaySlot.SIDEBAR);
    if (objectiveForSlot == null) {
      return -1;
    }
    String string2 = objectiveForSlot.getDisplayName().getString();
    String text2 = trim(string2);
    int intValue = isDigitWithStringString(text2, "#");
    if (intValue != -1) {
      return intValue;
    }
    for (ScoreboardEntry scoreboardEntry : scoreboard.getScoreboardEntries(objectiveForSlot)) {
      string2 =
          Team.decorateName(
                  scoreboard.getScoreHolderTeam(scoreboardEntry.owner()), scoreboardEntry.name())
              .getString();
      String text4 = trim(string2);
      int intValue2 = isDigitWithStringString(text4, "#");
      if (intValue2 != -1) {
        return intValue2;
      }
    }
    return -1;
  }

  private static int isDigitWithStringString(String text, String text2) {
    int intValue = text.indexOf(text2);
    if (intValue == -1) {
      return -1;
    }
    int intValue2 = intValue + text2.length();
    StringBuilder builder = new StringBuilder();
    for (int index = intValue2; index < text.length(); index++) {
      char character = text.charAt(index);
      if (Character.isDigit(character)) {
        builder.append(character);
      } else if (!builder.isEmpty()) {
        break;
      }
    }
    if (builder.isEmpty()) {
      return -1;
    }
    try {
      return Integer.parseInt(builder.toString());
    } catch (NumberFormatException failure) {
      return -1;
    }
  }

  public static boolean canNetworkHandler() {
    return "HolyWorld".equals(getNetworkHandlerForString());
  }

  private static String getNetworkHandler() {
    if (instance.getNetworkHandler() != null
        && instance.getNetworkHandler().getServerInfo() != null) {
      String address = instance.getNetworkHandler().getServerInfo().address;
      String text = computeString(address);
      String brand = instance.getNetworkHandler().getBrand();
      String text2 = computeString(brand);
      String brand2 = instance.getNetworkHandler().getBrand();
      String text3 = isWhitespace(brand2);
      if (text2.contains("botfilter") || text3.contains("botfilter")) {
        return "FunTime";
      } else if (text.contains("spooky")
          || text.contains("pookie")
          || text2.contains("spooky")
          || text2.contains("pookie")
          || text3.contains("spookycore")
          || text3.contains("spookytime")
          || text3.contains("pookietime")) {
        return "SpookyTime";
      } else if (text.contains("funtime")
          || text.contains("skytime")
          || text.contains("space-times")
          || text.contains("funsky")) {
        return "CopyTime";
      } else if (text2.contains("holyworld")
          || text3.contains("holyworld")
          || text2.contains("vk.com/idwok")) {
        return "HolyWorld";
      } else if (text.contains("reallyworld")) {
        return "ReallyWorld";
      } else {
        return text.contains("gulpvp") ? "GulPvP" : "Vanilla";
      }
    } else {
      return "Vanilla";
    }
  }

  private static String isWhitespace(String text) {
    if (text != null && !text.isEmpty()) {
      StringBuilder builder = new StringBuilder(text.length());
      boolean flag = false;
      for (int index = 0; index < text.length(); index++) {
        char character = text.charAt(index);
        if (flag) {
          flag = false;
        } else if (character == 167) {
          flag = true;
        } else if (character != 194 && !Character.isWhitespace(character)) {
          builder.append(Character.toLowerCase(character));
        }
      }
      return builder.toString();
    } else {
      return "";
    }
  }

  public static boolean canNetworkHandlerAndNetworkHandler() {
    return "SpookyTime".equals(getNetworkHandlerForString());
  }

  private static float getScore(PlayerEntity scoreHolder) {
    if (instance.world == null) {
      return -1.0F;
    }
    Scoreboard scoreboard = instance.world.getScoreboard();
    ScoreboardObjective objectiveForSlot =
        scoreboard.getObjectiveForSlot(ScoreboardDisplaySlot.BELOW_NAME);
    if (objectiveForSlot != null) {
      ReadableScoreboardScore readableScoreboardScore;
      if (canRenderType(objectiveForSlot)
          && (readableScoreboardScore = scoreboard.getScore(scoreHolder, objectiveForSlot)) != null
          && readableScoreboardScore.getScore() > 0) {
        return readableScoreboardScore.getScore();
      }
    }
    String string2 = scoreHolder.getDisplayName().getString();
    String string3 = scoreHolder.getName().getString();
    int intValue = isDigit(string2, string3);
    return intValue >= 0 ? intValue : -1.0F;
  }

  private static boolean isIntegratedServerRunning() {
    return instance.isIntegratedServerRunning() || instance.isInSingleplayer();
  }

  private static void getNetworkHandler(long secondaryTimestamp2) {
    if (secondaryTimestamp2 - secondaryTimestamp >= 1000L) {
      secondaryTimestamp = secondaryTimestamp2;
      string = getNetworkHandler();
    }
  }

  private static void resetUpdatedAtNanosForPlayerHealth() {
    updatedAtNanos = 0L;
    amount = 20.0F;
  }

  private static void getBossBarHud(long primaryTimestamp2) {
    if (primaryTimestamp2 - primaryTimestamp >= 250L) {
      primaryTimestamp = primaryTimestamp2;
      if (instance.inGameHud != null && instance.inGameHud.getBossBarHud() != null) {
        var map = ((BossBarHudMixin) instance.inGameHud.getBossBarHud()).waterclient_getEvents();
        for (ClientBossBar clientBossBar :
            (java.lang.Iterable<ClientBossBar>) (java.lang.Iterable<?>) map.values()) {
          String string2 = clientBossBar.getName().getString();
          String text = computeString(string2);
          if (text.contains("pvp") || text.contains("пвп")) {
            timestamp = primaryTimestamp2;
            return;
          }
        }
      }
    }
  }

  public static void clamp() {
    long updatedAtNanos2 = System.nanoTime();
    if (updatedAtNanos != 0L) {
      float value = 20.0F * (1.0E9F / (float) Math.max(1L, updatedAtNanos2 - updatedAtNanos));
      amount = MathHelper.clamp(value, 0.0F, 20.0F);
    }
    updatedAtNanos = updatedAtNanos2;
  }

  private static void resetUpdatedAtNanos() {
    timestamp = 0L;
    primaryTimestamp = 0L;
    secondaryTimestamp = 0L;
    enabled = true;
    resetUpdatedAtNanosForPlayerHealth();
    string = "Vanilla";
  }

  public static boolean canNetworkHandlerForPlayerHealth() {
    return "ReallyWorld".equals(getNetworkHandlerForString());
  }

  public static String getNetworkHandlerForString() {
    if (instance.player != null
        && instance.world != null
        && instance.getNetworkHandler() != null
        && !enabled) {
      long longValue = System.currentTimeMillis();
      getNetworkHandler(longValue);
      return string;
    } else {
      return "Vanilla";
    }
  }

  public static boolean canNetworkHandlerAndNetworkHandlerForString() {
    return "GulPvP".equals(getNetworkHandlerForString());
  }

  private static String computeString(String text) {
    return text == null ? "" : text.toLowerCase(Locale.ROOT);
  }

  private static boolean matchesCount(int intValue) {
    return intValue == 9829
        || intValue == 10084
        || intValue == 9825
        || intValue == 10083
        || intValue == 10085
        || intValue == 10086
        || intValue == 10087
        || intValue == 128147
        || intValue == 128148
        || intValue == 128149
        || intValue == 128150
        || intValue == 128151
        || intValue == 128152
        || intValue == 128153
        || intValue == 128154
        || intValue == 128155
        || intValue == 128156
        || intValue == 128157
        || intValue == 129505
        || intValue == 128420
        || intValue == 129293
        || intValue == 129294;
  }

  public static float getNetworkHandlerForAmount() {
    return instance.player != null
            && instance.world != null
            && instance.getNetworkHandler() != null
            && !enabled
        ? amount
        : 20.0F;
  }

  public static boolean canBossBarHud() {
    long longValue = System.currentTimeMillis();
    getBossBarHud(longValue);
    return System.currentTimeMillis() - timestamp <= 500L;
  }

  public static boolean primaryCanNetworkHandler() {
    String text = getNetworkHandlerForString();
    boolean flag = "CopyTime".equals(text) || "SpookyTime".equals(text) || "FunTime".equals(text);
    FeatureModule.ensureInitialized();
    return flag;
  }

  public static boolean secondaryCanNetworkHandler() {
    return "FunTime".equals(getNetworkHandlerForString());
  }

  public static boolean tertiaryCanNetworkHandler() {
    return "Vanilla".equals(getNetworkHandlerForString());
  }

  public static void getNetworkHandlerForInstance() {
    if (instance.player != null && instance.world != null && instance.getNetworkHandler() != null) {
      enabled = isIntegratedServerRunning();
      if (enabled) {
        resetUpdatedAtNanosForPlayerHealth();
        string = "Vanilla";
      } else {
        long longValue = System.currentTimeMillis();
        getNetworkHandler(longValue);
        getBossBarHud(longValue);
      }
    } else {
      resetUpdatedAtNanos();
    }
  }

  static {
    string = "Vanilla";
  }

  public static void ensureInitialized() {}
}
