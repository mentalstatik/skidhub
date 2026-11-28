package water.client.module.features;

import java.nio.DoubleBuffer;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.util.Window;
import net.minecraft.text.Text;
import org.lwjgl.glfw.GLFW;
import org.lwjgl.system.MemoryStack;
import water.client.WaterRuntime;
import water.client.internal.BooleanValueSetting;
import water.client.internal.ClickGuiScreen;
import water.client.internal.LegacyClickGuiScreen;
import water.client.internal.LocalMusicBridge;
import water.client.internal.LyricsOverlay;
import water.client.internal.ModeSetting;
import water.client.internal.MusicHudScreen;
import water.client.internal.MusicRenderer;
import water.client.internal.SettingValue;
import water.client.internal.SpotifyQueuePanel;
import water.client.internal.SpotifyScreen;
import water.client.module.FeatureCategory;
import water.client.module.FeatureModule;
import water.client.module.ModuleManager;

public final class MusicHUDModule extends FeatureModule {
  private static MusicHUDModule INSTANCE;
  private final SettingValue<Float> scaleSetting = new SettingValue<>("Scale", 1.0F, 0.4F, 1.9F);
  private final SettingValue<Float> opacitySetting =
      new SettingValue<>("Opacity", 1.0F, 0.1F, 1.0F);
  private final ModeSetting styleSetting =
      new ModeSetting("Style", "Old", "Old", "Apple Liquid Glass");
  private final SettingValue<Boolean> lyricsSetting = new SettingValue<>("Lyrics", false);
  private LocalMusicBridge localMusicBridge;
  private LyricsOverlay lyricsOverlay;
  private MusicRenderer musicRenderer;
  private String msdfFont;
  private static long updatedAtNanos;
  private static final long i = 30000000000L;

  public MusicHUDModule() {
    super("Music HUD", FeatureCategory.CLIENT);
    this.msdfFont = "";
    INSTANCE = this;
    this.addSetting(this.styleSetting);
    this.addSetting(this.lyricsSetting);
    this.addSetting(this.scaleSetting);
    this.addSetting(this.opacitySetting);
    this.addSetting(
        new BooleanValueSetting(
            "Edit HUD",
            "Move or resize music card",
            () ->
                MinecraftClient.getInstance()
                    .setScreen(new MusicHudScreen(MinecraftClient.getInstance().currentScreen))));
  }

  public static boolean isEnabledForINSTANCE() {
    WaterModule.ensureInitialized();
    return INSTANCE != null && INSTANCE.isEnabled();
  }

  private void start() {
    WaterModule.ensureInitialized();
    if (this.localMusicBridge == null) {
      this.localMusicBridge = new LocalMusicBridge();
      this.lyricsOverlay = new LyricsOverlay(this.localMusicBridge);
      this.lyricsOverlay.dragState.runnable = this::resetCount;
      this.localMusicBridge.start();
    }
  }

  @Override
  public void onEnable() {
    this.start();
  }

  @Override
  public void onTick() {
    this.start();
    WaterModule.ensureInitialized();
    LocalMusicBridge.PlaybackState playbackState = this.localMusicBridge.state();
    String msdfFont2 =
        playbackState.available() ? playbackState.artist() + "\n" + playbackState.title() : "";
    if (!msdfFont2.equals(this.msdfFont)) {
      this.msdfFont = msdfFont2;
      SpotifyQueuePanel.applySpotifyQueuePanel(
          playbackState.artist(), playbackState.available() ? playbackState.title() : "");
    }
  }

  @Override
  public void onDisable() {
    WaterModule.ensureInitialized();
    if (!SpotifyLyricModule.isEnabledForINSTANCE()) {
      if (this.localMusicBridge != null) {
        this.localMusicBridge.close();
        Object value = null;
        this.localMusicBridge = (LocalMusicBridge) value;
        Object value2 = null;
        this.lyricsOverlay = (LyricsOverlay) value2;
      }
      if (this.musicRenderer != null) {
        this.musicRenderer.close();
        Object value3 = null;
        this.musicRenderer = (MusicRenderer) value3;
      }
    }
  }

  private static boolean matchesStateForStyleSetting() {
    WaterModule.ensureInitialized();
    if (INSTANCE != null) {
      MusicHUDModule musicHUDModule = INSTANCE;
      if (musicHUDModule.styleSetting.equalsIgnoreCase("Apple Liquid Glass")) {
        return true;
      }
    }
    return false;
  }

  private static float matchesState() {
    return matchesStateForStyleSetting() ? 430.0F : 436.0F;
  }

  private static float matchesStateForLyricsSetting() {
    WaterModule.ensureInitialized();
    float floatValue;
    if (matchesStateForStyleSetting()) {
      MusicHUDModule musicHUDModule = INSTANCE;
      floatValue = musicHUDModule.lyricsSetting.getValue() ? 270.0F : 172.0F;
    } else {
      floatValue = 164.0F;
    }
    return floatValue;
  }

  private static float max() {
    WaterModule.ensureInitialized();
    Window window = MinecraftClient.getInstance().getWindow();
    float floatValue;
    if (INSTANCE == null) {
      floatValue = 1.0F;
    } else {
      MusicHUDModule musicHUDModule = INSTANCE;
      floatValue = musicHUDModule.scaleSetting.getValue();
    }
    return Math.max(
        0.05F,
        Math.min(
            floatValue,
            Math.min(
                (window.getFramebufferWidth() - 16.0F) / matchesState(),
                (window.getFramebufferHeight() - 16.0F) / matchesStateForLyricsSetting())));
  }

  public static float getWindow() {
    return max() / MinecraftClient.getInstance().getWindow().getScaleFactor();
  }

  public static void setScale(float floatValue) {
    WaterModule.ensureInitialized();
    if (INSTANCE != null) {
      MusicHUDModule musicHUDModule = INSTANCE;
      musicHUDModule.scaleSetting.setValue(
          Math.clamp(
              floatValue * MinecraftClient.getInstance().getWindow().getScaleFactor(), 0.4F, 1.9F));
    }
  }

  public static int round() {
    return Math.round(matchesState() * getWindow());
  }

  public static int roundAndMatchesState() {
    return Math.round(matchesStateForLyricsSetting() * getWindow());
  }

  private void resetCount() {
    if (this.lyricsOverlay != null) {
      Window window = MinecraftClient.getInstance().getWindow();
      float scaleFactor = window.getScaleFactor();
      ModuleManager INSTANCE2 = ModuleManager.INSTANCE;
      INSTANCE2.resetCount();
      try {
        HudModule.Element SPOTIFY_HUD = HudModule.Element.SPOTIFY_HUD;
        int intValue = Math.round(this.lyricsOverlay.dragState.secondaryAmount / scaleFactor);
        HudModule.resetTertiaryEnabled(
            SPOTIFY_HUD,
            intValue,
            Math.round(this.lyricsOverlay.dragState.tertiaryAmount / scaleFactor));
        this.scaleSetting.setValue(this.lyricsOverlay.dragState.amount);
      } finally {
        INSTANCE2.writeForModuleManager();
      }
    }
  }

  public static void resetCountForINSTANCE() {
    WaterModule.ensureInitialized();
    if (INSTANCE != null) {
      MusicHUDModule musicHUDModule = INSTANCE;
      musicHUDModule.resetCount();
    }
  }

  public static void renderHudForLogger() {
    WaterModule.ensureInitialized();
    try {
      renderHud();
    } catch (Throwable failure) {
      long updatedAtNanos2 = System.nanoTime();
      if (updatedAtNanos2 - updatedAtNanos > i) {
        updatedAtNanos = updatedAtNanos2;
        WaterRuntime.logger.warn("Music HUD rendering failed", failure);
      }
    }
  }

  private static void renderHud() {
    WaterModule.ensureInitialized();
    if (isEnabledForINSTANCE()) {
      MinecraftClient instance2 = MinecraftClient.getInstance();
      if (instance2.player != null
          && !instance2.getDebugHud().shouldShowDebugHud()
          && !(instance2.currentScreen instanceof ClickGuiScreen)
          && !(instance2.currentScreen instanceof LegacyClickGuiScreen)) {
        MusicHUDModule musicHUDModule = INSTANCE;
        musicHUDModule.start();
        MusicHUDModule musicHUDModule2 = INSTANCE;
        if (musicHUDModule2.musicRenderer == null) {
          MusicHUDModule musicHUDModule3 = INSTANCE;
          MusicRenderer musicRenderer2 = new MusicRenderer();
          musicHUDModule3.musicRenderer = musicRenderer2;
        }
        Window window = instance2.getWindow();
        float scaleFactor = window.getScaleFactor();
        int[] ifAbsentForELEMENTS =
            HudModule.computeIfAbsentForELEMENTS(HudModule.Element.SPOTIFY_HUD);
        MusicHUDModule musicHUDModule4 = INSTANCE;
        LyricsOverlay.DragState dragState = musicHUDModule4.lyricsOverlay.dragState;
        MusicHUDModule musicHUDModule5 = INSTANCE;
        if (!musicHUDModule5.lyricsOverlay.dragging()) {
          dragState.secondaryAmount = ifAbsentForELEMENTS[0] * scaleFactor;
          dragState.tertiaryAmount = ifAbsentForELEMENTS[1] * scaleFactor;
        }
        MusicHUDModule musicHUDModule6 = INSTANCE;
        dragState.amount = musicHUDModule6.scaleSetting.getValue();
        MusicHUDModule musicHUDModule7 = INSTANCE;
        dragState.primaryAmount = musicHUDModule7.opacitySetting.getValue();
        try (MemoryStack memoryStack = MemoryStack.stackPush()) {
          DoubleBuffer xpos = memoryStack.mallocDouble(1);
          DoubleBuffer ypos = memoryStack.mallocDouble(1);
          GLFW.glfwGetCursorPos(window.getHandle(), xpos, ypos);
          float floatValue = (float) xpos.get(0) * window.getFramebufferWidth() / window.getWidth();
          float floatValue2 =
              (float) ypos.get(0) * window.getFramebufferHeight() / window.getHeight();
          MusicHUDModule musicHUDModule8 = INSTANCE;
          musicHUDModule8.lyricsOverlay.dragState.primaryEnabled = matchesStateForStyleSetting();
          MusicHUDModule musicHUDModule9 = INSTANCE;
          MusicHUDModule musicHUDModule10 = INSTANCE;
          musicHUDModule9.lyricsOverlay.dragState.secondaryEnabled =
              musicHUDModule10.lyricsSetting.getValue();
          MusicHUDModule musicHUDModule11 = INSTANCE;
          musicHUDModule11.lyricsOverlay.dragState.primaryRunnable =
              () -> {
                WaterModule.ensureInitialized();
                MusicHUDModule musicHUDModule12 = INSTANCE;
                MusicHUDModule musicHUDModule13 = INSTANCE;
                musicHUDModule12.lyricsSetting.setValue(!musicHUDModule13.lyricsSetting.getValue());
              };
          MusicHUDModule musicHUDModule14 = INSTANCE;
          musicHUDModule14.musicRenderer.frame(
              musicRenderer3 -> {
                WaterModule.ensureInitialized();
                MusicHUDModule musicHUDModule15 = INSTANCE;
                musicHUDModule15.lyricsOverlay.draw(
                    musicRenderer3,
                    window.getFramebufferWidth(),
                    window.getFramebufferHeight(),
                    floatValue,
                    floatValue2,
                    GLFW.glfwGetMouseButton(window.getHandle(), 0) == 1);
              });
        }
      }
    }
  }

  public static boolean isEnabled(double doubleValue, double doubleValue2) {
    return isEnabled(doubleValue, doubleValue2, 0);
  }

  public static boolean isEnabled(double doubleValue, double doubleValue2, int intValue) {
    WaterModule.ensureInitialized();
    if (!isEnabledForINSTANCE()) {
      return false;
    } else {
      int[] ifAbsentForELEMENTS =
          HudModule.computeIfAbsentForELEMENTS(HudModule.Element.SPOTIFY_HUD);
      if (doubleValue < ifAbsentForELEMENTS[0]
          || doubleValue2 < ifAbsentForELEMENTS[1]
          || doubleValue > ifAbsentForELEMENTS[0] + round()
          || doubleValue2 > ifAbsentForELEMENTS[1] + roundAndMatchesState()) {
        return false;
      } else if (intValue == 1) {
        MinecraftClient.getInstance()
            .setScreen(new MusicHudScreen(MinecraftClient.getInstance().currentScreen));
        return true;
      } else {
        return intValue == 0;
      }
    }
  }

  public static boolean isEnabled(double doubleValue) {
    WaterModule.ensureInitialized();
    if (isEnabledForINSTANCE()) {
      MusicHUDModule musicHUDModule = INSTANCE;
      if (musicHUDModule.lyricsOverlay != null) {
        MusicHUDModule musicHUDModule2 = INSTANCE;
        return musicHUDModule2.lyricsOverlay.scroll(doubleValue);
      }
    }
    return false;
  }

  public static void setScreen() {
    MinecraftClient instance2 = MinecraftClient.getInstance();
    instance2.setScreen(new SpotifyScreen(instance2.currentScreen));
  }

  public static void start(String text) {
    WaterModule.ensureInitialized();
    if (INSTANCE != null) {
      MusicHUDModule musicHUDModule = INSTANCE;
      musicHUDModule.start();
      MusicHUDModule musicHUDModule2 = INSTANCE;
      if (!musicHUDModule2.localMusicBridge.command(text.equals("prev") ? "previous" : text)
          && instance.player != null) {
        instance.player.sendMessage(
            Text.literal("This control is unavailable in the current Spotify session."), false);
      }
    }
  }

  public static MusicHUDModule.PlaybackSnapshot getStart() {
    WaterModule.ensureInitialized();
    if (INSTANCE == null) {
      return new MusicHUDModule.PlaybackSnapshot("", "", false, 0L);
    }
    MusicHUDModule musicHUDModule = INSTANCE;
    musicHUDModule.start();
    MusicHUDModule musicHUDModule2 = INSTANCE;
    LocalMusicBridge.PlaybackState playbackState = musicHUDModule2.localMusicBridge.state();
    return new MusicHUDModule.PlaybackSnapshot(
        playbackState.available() ? playbackState.title() : "",
        playbackState.available() ? playbackState.artist() : "",
        playbackState.playing(),
        playbackState.progress());
  }

  public static void isEnabledAndOnDisable() {
    WaterModule.ensureInitialized();
    if (INSTANCE != null && !INSTANCE.isEnabled()) {
      INSTANCE.onDisable();
    }
  }

  public record PlaybackSnapshot(String title, String artist, boolean playing, long position) {
    public String title() {
      return this.title;
    }

    public String artist() {
      return this.artist;
    }

    public boolean playing() {
      return this.playing;
    }

    public long position() {
      return this.position;
    }
  }
}
