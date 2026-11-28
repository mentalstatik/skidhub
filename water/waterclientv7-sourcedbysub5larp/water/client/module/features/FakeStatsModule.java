package water.client.module.features;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import java.util.Optional;
import java.util.Random;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.minecraft.scoreboard.ScoreAccess;
import net.minecraft.scoreboard.ScoreHolder;
import net.minecraft.scoreboard.Scoreboard;
import net.minecraft.scoreboard.ScoreboardCriterion;
import net.minecraft.scoreboard.ScoreboardCriterion.RenderType;
import net.minecraft.scoreboard.ScoreboardDisplaySlot;
import net.minecraft.scoreboard.ScoreboardEntry;
import net.minecraft.scoreboard.ScoreboardObjective;
import net.minecraft.scoreboard.Team;
import net.minecraft.scoreboard.number.BlankNumberFormat;
import net.minecraft.text.MutableText;
import net.minecraft.text.Style;
import net.minecraft.text.Text;
import water.client.internal.SettingValue;
import water.client.module.FeatureCategory;
import water.client.module.FeatureModule;

public final class FakeStatsModule extends FeatureModule {
  private static FakeStatsModule INSTANCE;
  private final SettingValue<String> moneySetting = new SettingValue<>("Money", "0");
  private final SettingValue<String> shardsSetting = new SettingValue<>("Shards", "0");
  private final SettingValue<String> killsSetting = new SettingValue<>("Kills", "0");
  private final SettingValue<String> deathsSetting = new SettingValue<>("Deaths", "0");
  private final SettingValue<String> playtimeSetting = new SettingValue<>("Playtime", "0m");
  private final Random random = new Random();
  private ScoreboardObjective objectiveForSlot;
  private String name;
  private ScoreboardObjective objective;
  private FakeStatsModule.FakeValues fakeValues;
  private Object object;
  private String msdfFont;
  private boolean enabled;
  private long updatedAtMillis;

  public static FakeStatsModule getINSTANCE() {
    return INSTANCE;
  }

  public FakeStatsModule() {
    super("FakeStats", FeatureCategory.DONUT);
    this.msdfFont = "";
    this.updatedAtMillis = 0L;
    INSTANCE = this;
    this.addSetting(this.moneySetting);
    this.addSetting(this.shardsSetting);
    this.addSetting(this.killsSetting);
    this.addSetting(this.deathsSetting);
    this.addSetting(this.playtimeSetting);
  }

  @Override
  public void onEnable() {
    this.object = instance.world;
    Object value2 = null;
    this.objectiveForSlot = (ScoreboardObjective) value2;
    Object value3 = null;
    this.name = (String) value3;
    Object value4 = null;
    this.objective = (ScoreboardObjective) value4;
    this.msdfFont = "";
    this.setValue();
    this.computeString();
    this.enabled = true;
  }

  @Override
  public void onDisable() {
    Object object2 = null;
    this.object = object2;
    this.msdfFont = "";
    this.enabled = false;
    SpawnerProtectModule.ensureInitialized();
    ScoreboardObjective objectiveForSlot2 = this.objectiveForSlot;
    ScoreboardObjective objective2 = this.objective;
    Object value2 = null;
    this.objectiveForSlot = (ScoreboardObjective) value2;
    Object value3 = null;
    this.name = (String) value3;
    Object value4 = null;
    this.objective = (ScoreboardObjective) value4;
    if (instance.world != null) {
      Scoreboard scoreboard = instance.world.getScoreboard();
      try {
        if (objective2 != null) {
          scoreboard.removeObjective(objective2);
        }
        if (objectiveForSlot2 != null && scoreboard.getObjectives().contains(objectiveForSlot2)) {
          scoreboard.setObjectiveSlot(ScoreboardDisplaySlot.SIDEBAR, objectiveForSlot2);
        }
      } catch (Exception failure) {
      }
    }
  }

  @Override
  public void onTick() {
    SpawnerProtectModule.ensureInitialized();
    if (instance.world == null) {
      this.objectiveForSlot = null;
      this.name = null;
      this.objective = null;
      this.object = null;
      this.msdfFont = "";
    } else {
      if (instance.world != this.object) {
        this.objectiveForSlot = null;
        this.name = null;
        this.objective = null;
        this.msdfFont = "";
        this.object = instance.world;
        this.enabled = true;
      }
      this.captureOriginalScoreboard();
      if (this.objectiveForSlot != null) {
        Scoreboard scoreboard = instance.world.getScoreboard();
        if (!scoreboard.getObjectives().contains(this.objectiveForSlot)) {
          this.objectiveForSlot = null;
          this.captureOriginalScoreboard();
          if (this.objectiveForSlot == null) {
            return;
          }
        }
        ScoreboardObjective objectiveForSlot2 = this.objectiveForSlot;
        FakeStatsModule.ScoreboardSnapshot append = this.getAppend(scoreboard, objectiveForSlot2);
        this.computeStringForMoneySetting();
        if (!append.signature().equals(this.msdfFont) || this.objective == null) {
          this.enabled = true;
        }
        this.copy(scoreboard, append);
        if (this.objective != null
            && scoreboard.getObjectiveForSlot(ScoreboardDisplaySlot.SIDEBAR) != this.objective) {
          scoreboard.setObjectiveSlot(ScoreboardDisplaySlot.SIDEBAR, this.objective);
        }
      }
    }
  }

  private void setValue() {
    SettingValue moneySetting2 = this.moneySetting;
    long timestamp = this.computeTimestamp(10000L, 5000000000L);
    FakeStatsModule fakeStatsModule = this;
    moneySetting2.setValue(this.computeString(timestamp));
    moneySetting2 = this.shardsSetting;
    long timestamp2 = this.computeTimestamp(0L, 2500000L);
    fakeStatsModule = this;
    moneySetting2.setValue(this.computeString(timestamp2));
    this.killsSetting.setValue(String.valueOf(this.computeTimestamp(0L, 2000L)));
    this.deathsSetting.setValue(String.valueOf(this.computeTimestamp(0L, 1000L)));
    moneySetting2 = this.playtimeSetting;
    long timestamp3 = this.computeTimestamp(0L, 15552000L);
    fakeStatsModule = this;
    moneySetting2.setValue(this.computeStringWithTimestamp(timestamp3));
  }

  private void computeString() {
    String value2 = this.moneySetting.getValue();
    String string = this.computeString(value2, "0");
    String value3 = this.shardsSetting.getValue();
    value2 = this.computeString(value3, "0");
    String value4 = this.killsSetting.getValue();
    value3 = this.computeString(value4, "0");
    String value5 = this.deathsSetting.getValue();
    value4 = this.computeString(value5, "0");
    String value6 = this.playtimeSetting.getValue();
    this.fakeValues =
        new FakeStatsModule.FakeValues(
            string, value2, value3, value4, this.computeString(value6, "0m"));
    this.enabled = true;
  }

  private void computeStringForMoneySetting() {
    SpawnerProtectModule.ensureInitialized();
    String value2 = this.moneySetting.getValue();
    String string = this.computeString(value2, "0");
    String value3 = this.shardsSetting.getValue();
    value2 = this.computeString(value3, "0");
    String value4 = this.killsSetting.getValue();
    value3 = this.computeString(value4, "0");
    String value5 = this.deathsSetting.getValue();
    value4 = this.computeString(value5, "0");
    String value6 = this.playtimeSetting.getValue();
    FakeStatsModule.FakeValues fakeValues2 =
        new FakeStatsModule.FakeValues(
            string, value2, value3, value4, this.computeString(value6, "0m"));
    if (this.fakeValues != null) {
      FakeStatsModule.FakeValues fakeValues3 = this.fakeValues;
      String string2 = fakeValues3.getString();
      if (string2.equals(fakeValues2.getString())) {
        return;
      }
    }
    this.fakeValues = fakeValues2;
    this.enabled = true;
  }

  private void captureOriginalScoreboard() {
    SpawnerProtectModule.ensureInitialized();
    if (instance.world != null) {
      Scoreboard scoreboard = instance.world.getScoreboard();
      ScoreboardObjective objectiveForSlot2 =
          scoreboard.getObjectiveForSlot(ScoreboardDisplaySlot.SIDEBAR);
      if (objectiveForSlot2 != null && !"water_fake_stats".equals(objectiveForSlot2.getName())) {
        this.objectiveForSlot = objectiveForSlot2;
        this.name = objectiveForSlot2.getName();
      } else {
        if (this.objectiveForSlot != null) {
          var objectives = scoreboard.getObjectives();
          if (objectives.contains(this.objectiveForSlot)) {
            return;
          }
        }
        if (this.name != null) {
          ScoreboardObjective nullableObjective = scoreboard.getNullableObjective(this.name);
          if (nullableObjective != null
              && !"water_fake_stats".equals(nullableObjective.getName())) {
            this.objectiveForSlot = nullableObjective;
            return;
          }
        }
        for (ScoreboardObjective objectiveForSlot3 : scoreboard.getObjectives()) {
          if (!"water_fake_stats".equals(objectiveForSlot3.getName())) {
            this.objectiveForSlot = objectiveForSlot3;
            this.name = objectiveForSlot3.getName();
            return;
          }
        }
      }
    }
  }

  private FakeStatsModule.ScoreboardSnapshot getAppend(
      Scoreboard scoreboard, ScoreboardObjective objective2) {
    ArrayList lines2 = new ArrayList();
    ArrayList<ScoreboardEntry> arrayList =
        new ArrayList<>(scoreboard.getScoreboardEntries(objective2));
    SpawnerProtectModule.ensureInitialized();
    arrayList.removeIf(ScoreboardEntry::hidden);
    arrayList.sort(Comparator.comparingInt(ScoreboardEntry::value).reversed());
    if (arrayList.size() > 15) {
      arrayList = new ArrayList<>(arrayList.subList(0, 15));
    }
    for (ScoreboardEntry scoreboardEntry :
        (java.lang.Iterable<ScoreboardEntry>) (java.lang.Iterable<?>) arrayList) {
      int score2 = scoreboardEntry.value();
      lines2.add(new FakeStatsModule.ScoreLine(score2, this.copy(scoreboard, scoreboardEntry)));
    }
    MutableText title2 =
        objective2.getDisplayName() != null
            ? objective2.getDisplayName().copy()
            : Text.literal("Donut SMP");
    StringBuilder builder = new StringBuilder(title2.getString());
    for (FakeStatsModule.ScoreLine scoreLine :
        (java.lang.Iterable<FakeStatsModule.ScoreLine>) (java.lang.Iterable<?>) lines2) {
      builder
          .append('\n')
          .append(scoreLine.score())
          .append(':')
          .append(scoreLine.text().getString());
    }
    StringBuilder builder2 = builder.append('\n');
    String text2;
    if (this.fakeValues != null) {
      FakeStatsModule.FakeValues fakeValues2 = this.fakeValues;
      text2 = fakeValues2.getString();
    } else {
      text2 = "";
    }
    builder2.append(text2);
    return new FakeStatsModule.ScoreboardSnapshot(title2, lines2, builder.toString());
  }

  private Text copy(Scoreboard scoreboard, ScoreboardEntry scoreboardEntry) {
    SpawnerProtectModule.ensureInitialized();
    if (scoreboardEntry.display() != null) {
      return scoreboardEntry.display().copy();
    }
    MutableText name2 =
        scoreboardEntry.name() != null
            ? scoreboardEntry.name().copy()
            : Text.literal(scoreboardEntry.owner());
    Team scoreHolderTeam = scoreboard.getScoreHolderTeam(scoreboardEntry.owner());
    return Team.decorateName(scoreHolderTeam, name2).copy();
  }

  private void copy(Scoreboard scoreboard, FakeStatsModule.ScoreboardSnapshot scoreboardSnapshot) {
    SpawnerProtectModule.ensureInitialized();
    if (this.enabled) {
      if (this.fakeValues != null) {
        long updatedAtMillis2 = System.currentTimeMillis();
        if (updatedAtMillis2 - this.updatedAtMillis < 500L) {
          return;
        }
        this.updatedAtMillis = updatedAtMillis2;
        ScoreboardObjective nullableObjective = scoreboard.getNullableObjective("water_fake_stats");
        if (nullableObjective != null) {
          scoreboard.removeObjective(nullableObjective);
        }
        this.objective =
            scoreboard.addObjective(
                "water_fake_stats",
                ScoreboardCriterion.DUMMY,
                scoreboardSnapshot.title().copy(),
                RenderType.INTEGER,
                true,
                BlankNumberFormat.INSTANCE);
        scoreboard.setObjectiveSlot(ScoreboardDisplaySlot.SIDEBAR, this.objective);
        var list = scoreboardSnapshot.lines();
        int index = 0;
        for (int index2 = 0; index2 < list.size(); index2++) {
          FakeStatsModule.ScoreLine scoreLine = list.get(index2);
          ScoreHolder scoreHolder = ScoreHolder.fromName("fake_stats_line_" + index2);
          ScoreAccess orCreateScore = scoreboard.getOrCreateScore(scoreHolder, this.objective);
          orCreateScore.setScore(list.size() - index2);
          String text2 = scoreLine.text().getString().trim();
          boolean flag = text2.matches(".*\\d.*");
          if (flag) {
            Text text3 = scoreLine.text();
            orCreateScore.setDisplayText(this.isDigit(text3, index));
            index++;
          } else {
            orCreateScore.setDisplayText(scoreLine.text().copy());
          }
          orCreateScore.setNumberFormat(BlankNumberFormat.INSTANCE);
        }
        this.msdfFont = scoreboardSnapshot.signature();
        this.enabled = false;
        return;
      }
    }
  }

  private Text isDigit(Text text2, int index) {
    SpawnerProtectModule.ensureInitialized();
    String[] textArray = new String[5];
    textArray[0] = this.fakeValues.money();
    textArray[1] = this.fakeValues.shards();
    textArray[2] = this.fakeValues.kills();
    textArray[3] = this.fakeValues.deaths();
    textArray[4] = this.fakeValues.playtime();
    if (index >= 5) {
      return text2.copy();
    }
    String string = textArray[index];
    List list = this.collectSegments(text2);
    String string2 = text2.getString();
    int intValue = -1;
    for (int index2 = 0; index2 < string2.length(); index2++) {
      char character = string2.charAt(index2);
      if (Character.isDigit(character)
          || character == '-'
              && index2 + 1 < string2.length()
              && Character.isDigit(string2.charAt(index2 + 1))) {
        intValue = index2;
        break;
      }
    }
    if (intValue >= 0) {
      MutableText mutableText = Text.empty();
      MutableText mutableText2 = mutableText;
      this.setStyle(mutableText, list, intValue);
      mutableText2 = Text.literal(string);
      mutableText.append(mutableText2.setStyle(this.style(list, intValue)));
      return mutableText;
    }
    MutableText mutableText4 = Text.empty();
    for (FakeStatsModule.StyledValue styledValue :
        (java.lang.Iterable<FakeStatsModule.StyledValue>) (java.lang.Iterable<?>) list) {
      mutableText4.append(Text.literal(styledValue.value()).setStyle(styledValue.style()));
    }
    return mutableText4;
  }

  private List collectSegments(Text text2) {
    ArrayList arrayList = new ArrayList();
    text2.visit(
        (style2, value2) -> {
          SpawnerProtectModule.ensureInitialized();
          if (!value2.isEmpty()) {
            arrayList.add(new FakeStatsModule.StyledValue(value2, style2));
          }
          return Optional.empty();
        },
        Style.EMPTY);
    return arrayList;
  }

  private void setStyle(MutableText mutableText, List list, int intValue) {
    int intValue2 = Math.max(0, intValue);
    SpawnerProtectModule.ensureInitialized();
    for (FakeStatsModule.StyledValue styledValue :
        (java.lang.Iterable<FakeStatsModule.StyledValue>) (java.lang.Iterable<?>) list) {
      if (intValue2 <= 0) {
        return;
      }
      String text2 = styledValue.value();
      int intValue3 = Math.min(text2.length(), intValue2);
      mutableText.append(Text.literal(text2.substring(0, intValue3)).setStyle(styledValue.style()));
      intValue2 -= intValue3;
    }
  }

  private Style style(List list, int intValue) {
    int intValue2 = Math.max(0, intValue);
    SpawnerProtectModule.ensureInitialized();
    Style EMPTY = Style.EMPTY;
    for (FakeStatsModule.StyledValue styledValue :
        (java.lang.Iterable<FakeStatsModule.StyledValue>) (java.lang.Iterable<?>) list) {
      if (!styledValue.value().isEmpty()) {
        EMPTY = styledValue.style();
      }
      if (intValue2 < styledValue.value().length()) {
        return styledValue.style();
      }
      intValue2 -= styledValue.value().length();
    }
    return EMPTY;
  }

  private long computeTimestamp(long longValue, long longValue2) {
    SpawnerProtectModule.ensureInitialized();
    if (longValue >= longValue2) {
      return longValue;
    }
    return longValue + (long) Math.floor(this.random.nextDouble() * (longValue2 - longValue + 1L));
  }

  private String computeString(long longValue) {
    SpawnerProtectModule.ensureInitialized();
    long longValue2 = Math.abs(longValue);
    if (longValue2 < 1000L) {
      return Long.toString(longValue);
    } else if (longValue2 < 1000000L) {
      double doubleValue = longValue / 1000.0;
      return this.format(doubleValue, "K");
    } else if (longValue2 < 1000000000L) {
      double doubleValue2 = longValue / 1000000.0;
      return this.format(doubleValue2, "M");
    } else {
      double doubleValue3 = longValue / 1.0E9;
      return this.format(doubleValue3, "B");
    }
  }

  private String format(double doubleValue, String text2) {
    SpawnerProtectModule.ensureInitialized();
    return String.format(
        Locale.US,
        (doubleValue >= 100.0 ? "%.0f%s" : (doubleValue >= 10.0 ? "%.1f%s" : "%.2f%s")),
        doubleValue,
        text2);
  }

  private String computeStringWithTimestamp(long longValue) {
    long longValue2 = longValue / 3600L;
    long longValue3 = longValue2 / 24L;
    SpawnerProtectModule.ensureInitialized();
    long longValue4 = longValue2 % 24L;
    long longValue5 = longValue % 3600L / 60L;
    if (longValue3 > 0L) {
      return String.format(Locale.US, "%dd %dh", longValue3, longValue4);
    } else {
      return longValue2 > 0L
          ? String.format(Locale.US, "%dh %dm", longValue2, longValue5)
          : String.format(Locale.US, "%dm", longValue5);
    }
  }

  private String computeString(String text2, String text3) {
    SpawnerProtectModule.ensureInitialized();
    if (text2 == null) {
      return text3;
    }
    String text4 = text2.trim();
    return text4.isEmpty() ? text3 : text4;
  }

  public Text getString(Text footer) {
    SpawnerProtectModule.ensureInitialized();
    if (this.fakeValues == null) {
      return footer;
    }
    String string = footer.getString();
    Pattern pattern = Pattern.compile("(\\$\\s*)([0-9][0-9.,]*[KkMmBbTt]?)");
    Matcher matcher = pattern.matcher(string);
    if (!matcher.find()) {
      return footer;
    }
    String text2 = string.substring(0, matcher.start(2));
    String string2 = text2 + this.fakeValues.money() + string.substring(matcher.end(2));
    List list = this.collectSegments(footer);
    Style style2 =
        list.isEmpty() ? Style.EMPTY : ((FakeStatsModule.StyledValue) list.get(0)).style();
    return Text.literal(string2).setStyle(style2);
  }

  private record FakeValues(
      String money, String shards, String kills, String deaths, String playtime) {
    private String getString() {
      return this.money
          + "|"
          + this.shards
          + "|"
          + this.kills
          + "|"
          + this.deaths
          + "|"
          + this.playtime;
    }

    public String money() {
      return this.money;
    }

    public String shards() {
      return this.shards;
    }

    public String kills() {
      return this.kills;
    }

    public String deaths() {
      return this.deaths;
    }

    public String playtime() {
      return this.playtime;
    }
  }

  private record ScoreLine(int score, Text text) {
    public int score() {
      return this.score;
    }

    public Text text() {
      return this.text;
    }
  }

  private record ScoreboardSnapshot(
      Text title, List<FakeStatsModule.ScoreLine> lines, String signature) {
    public Text title() {
      return this.title;
    }

    public List<FakeStatsModule.ScoreLine> lines() {
      return this.lines;
    }

    public String signature() {
      return this.signature;
    }
  }

  private record StyledValue(String value, Style style) {
    public String value() {
      return this.value;
    }

    public Style style() {
      return this.style;
    }
  }
}
