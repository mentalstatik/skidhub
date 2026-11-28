package water.client.module.features;

import dev.wateroffline.OfflineSupport;
import java.awt.Color;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.text.Text;
import net.minecraft.util.math.Vec3d;
import water.client.internal.LyricLine;
import water.client.internal.LyricTextLayout;
import water.client.internal.LyricsAnimation;
import water.client.internal.LyricsProvider;
import water.client.internal.SettingValue;
import water.client.module.FeatureCategory;
import water.client.module.FeatureModule;

public final class SpotifyLyricModule extends FeatureModule {
  private static SpotifyLyricModule INSTANCE;
  private final SettingValue<SpotifyLyricModule.AnimationMode> animationSetting =
      new SettingValue<>("Animation", SpotifyLyricModule.AnimationMode.LyricFlow);
  private final SettingValue<Color> colorSetting =
      new SettingValue<>("Color", new Color(80, 220, 255));
  private final SettingValue<Boolean> smartSplitSetting = new SettingValue<>("Smart Split", true);
  private final SettingValue<Float> maxLinesSetting;
  private final SettingValue<Float> displayTimeSSetting;
  private final SettingValue<Float> minDistanceSetting;
  private final SettingValue<Float> maxDistanceSetting;
  private final SettingValue<Float> arcSpreadSetting;
  private final SettingValue<Float> floatHeightSetting;
  private final SettingValue<Float> offsetMsSetting;
  private final List<LyricsAnimation> lyricsAnimations;
  private List<LyricLine> lyricLines;
  private List<LyricLine> lyricLinesList;
  private String msdfFont;
  private int count;
  private int commandSuggestionScroll;
  private long timestamp;
  private long primaryTimestamp;
  private boolean enabled;
  private boolean primaryEnabled;
  private Object object;

  public SpotifyLyricModule() {
    super("Spotify Lyric", FeatureCategory.CLIENT);
    WaterModule.ensureInitialized();
    this.maxLinesSetting = new SettingValue<>("Max Lines", 3.0F, 1.0F, 6.0F);
    this.displayTimeSSetting = new SettingValue<>("Display Time (s)", 6.0F, 2.0F, 15.0F);
    this.minDistanceSetting = new SettingValue<>("Min Distance", 2.0F, 1.2F, 4.0F);
    this.maxDistanceSetting = new SettingValue<>("Max Distance", 4.5F, 2.0F, 7.0F);
    this.arcSpreadSetting = new SettingValue<>("Arc Spread", 70.0F, 20.0F, 85.0F);
    this.floatHeightSetting = new SettingValue<>("Float Height", 0.5F, 0.1F, 2.0F);
    this.offsetMsSetting = new SettingValue<>("Offset (ms)", 0.0F, -5000.0F, 5000.0F);
    this.lyricsAnimations = new ArrayList<>();
    this.lyricLines = List.of();
    this.lyricLinesList = List.of();
    this.msdfFont = "";
    this.timestamp = -1L;
    INSTANCE = this;
    for (SettingValue settingValue :
        List.of(
            this.animationSetting,
            this.colorSetting,
            this.smartSplitSetting,
            this.maxLinesSetting,
            this.displayTimeSSetting,
            this.minDistanceSetting,
            this.maxDistanceSetting,
            this.arcSpreadSetting,
            this.floatHeightSetting,
            this.offsetMsSetting)) {
      this.addSetting(settingValue);
    }
  }

  public static boolean isEnabledForINSTANCE() {
    WaterModule.ensureInitialized();
    return INSTANCE != null && INSTANCE.isEnabled();
  }

  @Override
  public void onEnable() {
    OfflineSupport.notifyUnavailable(this.getName());
  }

  @Override
  public void onDisable() {
    this.clear();
    MusicHUDModule.isEnabledAndOnDisable();
  }

  private void clear() {
    this.count = (this.count + 1);
    this.msdfFont = "";
    this.lyricLines = List.of();
    this.lyricLinesList = List.of();
    this.lyricsAnimations.clear();
    this.commandSuggestionScroll = 0;
    this.timestamp = -1L;
    Object object2 = null;
    this.object = object2;
  }

  @Override
  public void onTick() {
    WaterModule.ensureInitialized();
    MusicHUDModule.PlaybackSnapshot start = MusicHUDModule.getStart();
    if (instance.world != this.object) {
      this.lyricsAnimations.clear();
      this.timestamp = -1L;
      this.object = instance.world;
    }
    String msdfFont2 = (start.title() + "\n" + start.artist()).toLowerCase(Locale.ROOT);
    if (!msdfFont2.equals(this.msdfFont)) {
      this.msdfFont = msdfFont2;
      int intValue = ++this.count;
      this.lyricLines = List.of();
      this.lyricLinesList = List.of();
      this.lyricsAnimations.clear();
      this.commandSuggestionScroll = 0;
      this.timestamp = -1L;
      if (!start.title().isBlank()) {
        String text = start.artist();
        String text2 = start.title();
        var completableFuture = LyricsProvider.fetchLyricsAsync(text2, text);
        completableFuture.thenAccept(
            list -> {
              List list2 = (java.util.List) list;
              instance.execute(
                  () -> {
                    WaterModule.ensureInitialized();
                    if (this.isEnabled()) {
                      if (intValue == this.count) {
                        this.lyricLines = List.copyOf(list2);
                        this.getAppend();
                        if (this.lyricLines.isEmpty() && instance.player != null) {
                          instance.player.sendMessage(
                              Text.literal("[Spotify Lyric] No synchronized lyrics found."), true);
                        }
                        return;
                      }
                    }
                  });
            });
      }
    }
    if (this.enabled != this.smartSplitSetting.getValue()) {
      this.getAppend();
    }
    this.primaryEnabled = start.playing();
    this.primaryTimestamp =
        Math.max(0L, start.position() + Math.round(this.offsetMsSetting.getValue()));
    if (instance.player != null && instance.world != null && !this.lyricLinesList.isEmpty()) {
      if (this.timestamp < 0L
          || this.primaryTimestamp < this.timestamp
          || this.primaryTimestamp - this.timestamp > 1500L) {
        this.lyricsAnimations.clear();
        this.commandSuggestionScroll = 0;
      }
      for (;
          this.commandSuggestionScroll < this.lyricLinesList.size()
              && this.lyricLinesList.get(this.commandSuggestionScroll).timestampMs()
                  <= this.primaryTimestamp;
          this.commandSuggestionScroll++) {
        LyricLine lyricLine = this.lyricLinesList.get(this.commandSuggestionScroll);
        long longValue = Math.round(this.displayTimeSSetting.getValue() * 1000.0F);
        if (longValue > 0L && this.primaryTimestamp < lyricLine.timestampMs() + longValue) {
          this.spawn(lyricLine, longValue);
        }
      }
      this.lyricsAnimations.removeIf(
          lyricsAnimation -> {
            return lyricsAnimation.matchesTimestamp(this.primaryTimestamp);
          });
      this.timestamp = this.primaryTimestamp;
    }
  }

  private void getAppend() {
    WaterModule.ensureInitialized();
    boolean value = this.smartSplitSetting.getValue();
    this.enabled = value;
    List list;
    if (this.enabled) {
      list = LyricTextLayout.getAppend(this.lyricLines);
    } else {
      list = this.lyricLines;
    }
    this.lyricLinesList = list;
    this.lyricsAnimations.clear();
    this.commandSuggestionScroll = 0;
    this.timestamp = -1L;
  }

  private void spawn(LyricLine lyricLine, long longValue) {
    ThreadLocalRandom threadLocalRandom = ThreadLocalRandom.current();
    Vec3d eyePos = instance.player.getEyePos();
    Vec3d vec3d = null;
    WaterModule.ensureInitialized();
    double doubleValue = -1.0;
    double doubleValue2 = this.minDistanceSetting.getValue().floatValue();
    double doubleValue3 = doubleValue2 + 0.1;
    double doubleValue4 = Math.max(doubleValue3, this.maxDistanceSetting.getValue().floatValue());
    for (int index = 0; index < 16; index++) {
      doubleValue3 = instance.gameRenderer.getCamera().getYaw();
      double doubleValue5 = -this.arcSpreadSetting.getValue();
      double doubleValue6 =
          Math.toRadians(
              doubleValue3
                  + threadLocalRandom.nextDouble(
                      doubleValue5, this.arcSpreadSetting.getValue().floatValue()));
      double doubleValue7 = threadLocalRandom.nextDouble(doubleValue2, doubleValue4);
      Vec3d vec =
          eyePos.add(
              -Math.sin(doubleValue6) * doubleValue7,
              threadLocalRandom.nextDouble(-0.25, 0.55),
              Math.cos(doubleValue6) * doubleValue7);
      double doubleValue8 =
          this.lyricsAnimations.stream()
              .mapToDouble(lyricsAnimation -> lyricsAnimation.getVec3D().distanceTo(vec))
              .min()
              .orElse(100.0);
      if (doubleValue8 > doubleValue) {
        vec3d = vec;
        doubleValue = doubleValue8;
      }
    }
    while (true) {
      int size = this.lyricsAnimations.size();
      if (size < Math.round(this.maxLinesSetting.getValue())) {
        var lyricsAnimations2 = this.lyricsAnimations;
        String text = lyricLine.text();
        long longValue2 = lyricLine.timestampMs();
        lyricsAnimations2.add(
            new LyricsAnimation(
                text, vec3d, longValue2, longValue, this.floatHeightSetting.getValue()));
        return;
      }
      this.lyricsAnimations.removeFirst();
    }
  }

  @Override
  public void onRender(MatrixStack matrixStack, float floatValue) {
    WaterModule.ensureInitialized();
    if (instance.player != null && instance.world != null) {
      for (LyricsAnimation lyricsAnimation : this.lyricsAnimations) {
        lyricsAnimation.clamp(
            matrixStack,
            instance.gameRenderer.getCamera(),
            instance.textRenderer,
            this.animationSetting.getValue().name(),
            this.colorSetting.getValue().getRGB(),
            this.primaryTimestamp);
      }
    }
  }

  public enum AnimationMode {
    LyricFlow,
    Typewriter,
    PopScale,
    KineticSlide,
    Fade;
  }
}
