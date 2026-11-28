package water.client.internal;

import java.nio.DoubleBuffer;
import java.util.List;
import java.util.Locale;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.ChatScreen;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.util.Window;
import org.lwjgl.glfw.GLFW;
import org.lwjgl.system.MemoryStack;
import water.client.module.FeatureModule;
import water.client.module.features.WaterModule;

public final class LyricsOverlay implements AutoCloseable {
  public final LocalMusicBridge localMusicBridge;
  public final LyricsOverlay.DragState dragState = new LyricsOverlay.DragState();
  private boolean enabled;
  private boolean dragging;
  private boolean primaryEnabled;
  private float amount;
  private float primaryAmount;
  private long timestamp;
  private volatile List<LyricLine> lyricLines;
  private volatile List<String> strings;
  private final LyricCursor lyricCursor;
  private String msdfFont;
  private int count;
  private String msdfFontString;
  private int commandSuggestionScroll;
  private String string;
  private long updatedAtNanos;

  public LyricsOverlay(LocalMusicBridge localMusicBridge2) {
    this.lyricLines = List.of();
    this.strings = List.of();
    this.lyricCursor = new LyricCursor();
    this.msdfFont = "";
    this.msdfFontString = "Searching lyrics…";
    this.commandSuggestionScroll = Integer.MIN_VALUE;
    SpotifyAuth.ensureInitialized();
    this.string = "";
    this.localMusicBridge = localMusicBridge2;
    FeatureModule.ensureInitialized();
  }

  public boolean dragging() {
    return this.dragging;
  }

  public void draw(
      MusicRenderer musicRenderer,
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      boolean flag) {
    SpotifyAuth.ensureInitialized();
    if (this.dragState.primaryEnabled) {
      this.start(musicRenderer, floatValue, floatValue2, floatValue3, floatValue4, flag);
    } else {
      this.playbackIcon(musicRenderer, floatValue, floatValue2, floatValue3, floatValue4, flag);
    }
  }

  private void playbackIcon(
      MusicRenderer musicRenderer,
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      boolean enabled2) {
    SpotifyAuth.ensureInitialized();
    LyricsOverlay.DragState dragState2 = this.dragState;
    if (dragState2.enabled) {
      this.localMusicBridge.start();
      LocalMusicBridge.PlaybackState playbackState = this.localMusicBridge.state();
      float floatValue5 =
          Math.min(
              dragState2.amount,
              Math.min((floatValue - 16.0F) / 436.0F, (floatValue2 - 16.0F) / 164.0F));
      musicRenderer.hudTransform(floatValue5, dragState2.primaryAmount);
      floatValue /= floatValue5;
      floatValue2 /= floatValue5;
      floatValue3 /= floatValue5;
      floatValue4 /= floatValue5;
      float floatValue6 =
          dragState2.secondaryAmount < 0.0F
              ? (floatValue - 436.0F) / 2.0F
              : dragState2.secondaryAmount / floatValue5;
      float floatValue7 = dragState2.tertiaryAmount / floatValue5;
      floatValue6 = Math.max(8.0F, Math.min(floatValue - 436.0F - 8.0F, floatValue6));
      floatValue7 = Math.max(8.0F, Math.min(floatValue2 - 164.0F - 8.0F, floatValue7));
      boolean flag = false;
      boolean flag2 = false;
      Screen currentScreen = MinecraftClient.getInstance().currentScreen;
      boolean flag3 = currentScreen instanceof MusicHudScreen;
      boolean flag4 = flag3 || currentScreen instanceof ChatScreen;
      float floatValue8 = floatValue6 + 218.0F;
      if (enabled2) {
        if (!this.enabled && flag4) {
          float floatValue9 = floatValue6 + 21.0F;
          float floatValue10 = floatValue7 + 95.0F;
          float floatValue11 = floatValue9;
          float floatValue12 = floatValue4;
          float floatValue13 = floatValue3;
          if (matchesAmount(floatValue13, floatValue12, floatValue11, floatValue10, 394.0F, 18.0F)
              && playbackState.seek()
              && playbackState.duration() > 0L) {
            this.primaryEnabled = true;
          } else {
            floatValue9 = floatValue8 - 67.0F;
            float floatValue14 = floatValue7 + 116.0F;
            float floatValue15 = floatValue9;
            float floatValue16 = floatValue4;
            float floatValue17 = floatValue3;
            if (matchesAmount(floatValue17, floatValue16, floatValue15, floatValue14, 40.0F, 28.0F)
                && playbackState.previous()) {
              this.localMusicBridge.command("previous");
            } else {
              floatValue9 = floatValue8 - 20.0F;
              float floatValue18 = floatValue7 + 116.0F;
              float floatValue19 = floatValue9;
              float floatValue20 = floatValue4;
              float floatValue21 = floatValue3;
              if (matchesAmount(
                      floatValue21, floatValue20, floatValue19, floatValue18, 40.0F, 28.0F)
                  && playbackState.toggle()) {
                this.localMusicBridge.command("toggle");
              } else {
                floatValue9 = floatValue8 + 27.0F;
                float floatValue22 = floatValue7 + 116.0F;
                float floatValue23 = floatValue9;
                float floatValue24 = floatValue4;
                float floatValue25 = floatValue3;
                if (matchesAmount(
                        floatValue25, floatValue24, floatValue23, floatValue22, 40.0F, 28.0F)
                    && playbackState.next()) {
                  this.localMusicBridge.command("next");
                } else if (flag4) {
                  float floatValue26 = floatValue7;
                  float floatValue27 = floatValue6;
                  float floatValue28 = floatValue4;
                  float floatValue29 = floatValue3;
                  if (matchesAmount(
                      floatValue29, floatValue28, floatValue27, floatValue26, 436.0F, 164.0F)) {
                    this.dragging = true;
                    this.amount = (floatValue3 - floatValue6);
                    this.primaryAmount = (floatValue4 - floatValue7);
                  }
                }
              }
            }
          }
        }
      }
      if (enabled2 && flag4) {
        if (this.dragging) {
          float floatValue30 = floatValue - 436.0F - 8.0F;
          floatValue6 = Math.max(8.0F, Math.min(floatValue30, floatValue3 - this.amount));
          floatValue30 = floatValue2 - 164.0F - 8.0F;
          floatValue7 = Math.max(8.0F, Math.min(floatValue30, floatValue4 - this.primaryAmount));
          float floatValue31 = 7.0F / floatValue5;
          float floatValue32 = floatValue / 2.0F;
          float floatValue33 = floatValue2 / 2.0F;
          if (Math.abs(floatValue6 + 218.0F - floatValue32) <= floatValue31) {
            floatValue6 = floatValue32 - 218.0F;
            flag = true;
          }
          if (Math.abs(floatValue7 + 82.0F - floatValue33) <= floatValue31) {
            floatValue7 = floatValue33 - 82.0F;
            flag2 = true;
          }
          dragState2.secondaryAmount = floatValue6 * floatValue5;
          dragState2.tertiaryAmount = floatValue7 * floatValue5;
        }
        if (this.primaryEnabled) {
          this.timestamp =
              ((long)
                  (Math.max(0.0F, Math.min(1.0F, (floatValue3 - floatValue6 - 21.0F) / 394.0F))
                      * (float) playbackState.duration()));
        }
      }
      if (!enabled2) {
        if (this.enabled) {
          if (this.primaryEnabled && flag4) {
            this.localMusicBridge.command("seek:" + this.timestamp);
          }
          if (this.dragging) {
            dragState2.applyDragState();
          }
          this.dragging = false;
          this.primaryEnabled = false;
        }
      }
      if (!flag4) {
        this.dragging = false;
        this.primaryEnabled = false;
      }
      this.enabled = enabled2;
      int intValue = WaterModule.getAlpha() & 16777215 | -436207616;
      if (flag) {
        musicRenderer.rect(
            floatValue / 2.0F - 0.5F / floatValue5,
            0.0F,
            1.0F / floatValue5,
            floatValue2,
            0.0F,
            intValue,
            0);
      }
      if (flag2) {
        musicRenderer.rect(
            0.0F,
            floatValue2 / 2.0F - 0.5F / floatValue5,
            floatValue,
            1.0F / floatValue5,
            0.0F,
            intValue,
            0);
      }
      musicRenderer.album(
          playbackState.cover(),
          playbackState.coverVersion(),
          floatValue6,
          floatValue7,
          436.0F,
          164.0F,
          19.0F);
      musicRenderer.hudLabel(
          playbackState.title().isBlank() ? "Spotify" : playbackState.title(),
          floatValue6 + 21.0F,
          floatValue7 + 22.0F,
          23.0F,
          -1052686,
          true,
          394.0F);
      musicRenderer.hudLabel(
          playbackState.artist(),
          floatValue6 + 21.0F,
          floatValue7 + 52.0F,
          18.0F,
          -4539708,
          true,
          394.0F);
      long longValue;
      if (this.primaryEnabled) {
        longValue = this.timestamp;
      } else {
        longValue = playbackState.progress();
      }
      musicRenderer.hudLabel(
          computeString(longValue),
          floatValue6 + 21.0F,
          floatValue7 + 77.0F,
          14.0F,
          -5460031,
          false,
          70.0F);
      long longValue3 = playbackState.duration();
      String text = computeString(longValue3);
      musicRenderer.hudLabel(
          text,
          floatValue6 + 436.0F - 21.0F - musicRenderer.hudLabelWidth(text, 14.0F, false),
          floatValue7 + 77.0F,
          14.0F,
          -5460031,
          false,
          70.0F);
      musicRenderer.rect(
          floatValue6 + 21.0F, floatValue7 + 99.0F, 394.0F, 6.0F, 3.0F, 1886351750, 0);
      float floatValue34 =
          playbackState.duration() > 0L
              ? Math.max(0.0F, Math.min(1.0F, (float) longValue / (float) playbackState.duration()))
              : 0.0F;
      musicRenderer.rect(
          floatValue6 + 21.0F,
          floatValue7 + 99.0F,
          Math.max(3.0F, 394.0F * floatValue34),
          6.0F,
          3.0F,
          -6435336,
          0);
      musicRenderer.rect(
          floatValue6 + 21.0F + 394.0F * floatValue34 - 6.0F,
          floatValue7 + 96.0F,
          12.0F,
          12.0F,
          6.0F,
          -394500,
          0);
      musicRenderer.playbackIcon(
          0,
          floatValue8 - 57.0F,
          floatValue7 + 120.0F,
          20.0F,
          playbackState.previous() ? -723206 : -2139258221);
      musicRenderer.playbackIcon(
          playbackState.playing() ? 1 : 3,
          floatValue8 - 10.0F,
          floatValue7 + 120.0F,
          20.0F,
          playbackState.toggle() ? -723206 : -2139258221);
      musicRenderer.playbackIcon(
          2,
          floatValue8 + 37.0F,
          floatValue7 + 120.0F,
          20.0F,
          playbackState.next() ? -723206 : -2139258221);
    }
  }

  private void start(
      MusicRenderer musicRenderer,
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      boolean enabled2) {
    SpotifyAuth.ensureInitialized();
    LyricsOverlay.DragState dragState2 = this.dragState;
    if (dragState2.enabled) {
      this.localMusicBridge.start();
      LocalMusicBridge.PlaybackState playbackState = this.localMusicBridge.state();
      float floatValue5 = dragState2.secondaryEnabled ? 270.0F : 172.0F;
      float floatValue6 =
          Math.min(
              dragState2.amount,
              Math.min((floatValue - 16.0F) / 430.0F, (floatValue2 - 16.0F) / floatValue5));
      musicRenderer.hudTransform(floatValue6, dragState2.primaryAmount);
      floatValue /= floatValue6;
      floatValue2 /= floatValue6;
      floatValue3 /= floatValue6;
      floatValue4 /= floatValue6;
      float floatValue7 =
          dragState2.secondaryAmount < 0.0F
              ? (floatValue - 430.0F) / 2.0F
              : dragState2.secondaryAmount / floatValue6;
      float floatValue8 = dragState2.tertiaryAmount / floatValue6;
      floatValue7 = Math.max(8.0F, Math.min(floatValue - 430.0F - 8.0F, floatValue7));
      floatValue8 = Math.max(8.0F, Math.min(floatValue2 - floatValue5 - 8.0F, floatValue8));
      boolean flag = false;
      boolean flag2 = false;
      Screen currentScreen = MinecraftClient.getInstance().currentScreen;
      boolean flag3 = currentScreen instanceof MusicHudScreen;
      boolean flag4 = flag3 || currentScreen instanceof ChatScreen;
      if (enabled2) {
        if (!this.enabled && flag4) {
          float floatValue9 = floatValue7 + 66.0F;
          float floatValue10 = floatValue8 + 82.0F;
          float floatValue11 = floatValue9;
          float floatValue12 = floatValue4;
          float floatValue13 = floatValue3;
          if (matchesAmount(floatValue13, floatValue12, floatValue11, floatValue10, 294.0F, 20.0F)
              && playbackState.seek()
              && playbackState.duration() > 0L) {
            this.primaryEnabled = true;
          } else {
            floatValue9 = floatValue7 + 366.0F;
            float floatValue14 = floatValue8 + 108.0F;
            float floatValue15 = floatValue9;
            float floatValue16 = floatValue4;
            float floatValue17 = floatValue3;
            if (matchesAmount(
                floatValue17, floatValue16, floatValue15, floatValue14, 44.0F, 44.0F)) {
              dragState2.primaryRunnable.run();
              this.dragging = false;
            } else {
              floatValue9 = floatValue7 + 101.0F;
              float floatValue18 = floatValue8 + 108.0F;
              float floatValue19 = floatValue9;
              float floatValue20 = floatValue4;
              float floatValue21 = floatValue3;
              if (matchesAmount(
                      floatValue21, floatValue20, floatValue19, floatValue18, 50.0F, 44.0F)
                  && playbackState.previous()) {
                this.localMusicBridge.command("previous");
              } else {
                floatValue9 = floatValue7 + 190.0F;
                float floatValue22 = floatValue8 + 105.0F;
                float floatValue23 = floatValue9;
                float floatValue24 = floatValue4;
                float floatValue25 = floatValue3;
                if (matchesAmount(
                        floatValue25, floatValue24, floatValue23, floatValue22, 50.0F, 50.0F)
                    && playbackState.toggle()) {
                  this.localMusicBridge.command("toggle");
                } else {
                  floatValue9 = floatValue7 + 279.0F;
                  float floatValue26 = floatValue8 + 108.0F;
                  float floatValue27 = floatValue9;
                  float floatValue28 = floatValue4;
                  float floatValue29 = floatValue3;
                  if (matchesAmount(
                          floatValue29, floatValue28, floatValue27, floatValue26, 50.0F, 44.0F)
                      && playbackState.next()) {
                    this.localMusicBridge.command("next");
                  } else {
                    float floatValue30 = floatValue8;
                    float floatValue31 = floatValue7;
                    float floatValue32 = floatValue4;
                    float floatValue33 = floatValue3;
                    if (matchesAmount(
                        floatValue33,
                        floatValue32,
                        floatValue31,
                        floatValue30,
                        430.0F,
                        floatValue5)) {
                      this.dragging = true;
                      this.amount = (floatValue3 - floatValue7);
                      this.primaryAmount = (floatValue4 - floatValue8);
                    }
                  }
                }
              }
            }
          }
        }
      }
      if (enabled2 && flag4) {
        if (this.dragging) {
          float floatValue34 = floatValue - 430.0F - 8.0F;
          floatValue7 = Math.max(8.0F, Math.min(floatValue34, floatValue3 - this.amount));
          floatValue34 = floatValue2 - floatValue5 - 8.0F;
          floatValue8 = Math.max(8.0F, Math.min(floatValue34, floatValue4 - this.primaryAmount));
          float floatValue35 = 7.0F / floatValue6;
          float floatValue36 = floatValue / 2.0F;
          float floatValue37 = floatValue2 / 2.0F;
          if (Math.abs(floatValue7 + 215.0F - floatValue36) <= floatValue35) {
            floatValue7 = floatValue36 - 215.0F;
            flag = true;
          }
          if (Math.abs(floatValue8 + floatValue5 / 2.0F - floatValue37) <= floatValue35) {
            floatValue8 = floatValue37 - floatValue5 / 2.0F;
            flag2 = true;
          }
          dragState2.secondaryAmount = floatValue7 * floatValue6;
          dragState2.tertiaryAmount = floatValue8 * floatValue6;
        }
        if (this.primaryEnabled) {
          this.timestamp =
              ((long)
                  (Math.max(0.0F, Math.min(1.0F, (floatValue3 - floatValue7 - 66.0F) / 294.0F))
                      * (float) playbackState.duration()));
        }
      }
      if (!enabled2) {
        if (this.enabled) {
          if (this.primaryEnabled && flag4) {
            this.localMusicBridge.command("seek:" + this.timestamp);
          }
          if (this.dragging) {
            dragState2.applyDragState();
          }
          this.dragging = false;
          this.primaryEnabled = false;
        }
      }
      if (!flag4) {
        this.dragging = false;
        this.primaryEnabled = false;
      }
      this.enabled = enabled2;
      int intValue = WaterModule.getAlpha() & 16777215 | -436207616;
      if (flag) {
        musicRenderer.rect(
            floatValue / 2.0F - 0.5F / floatValue6,
            0.0F,
            1.0F / floatValue6,
            floatValue2,
            0.0F,
            intValue,
            0);
      }
      if (flag2) {
        musicRenderer.rect(
            0.0F,
            floatValue2 / 2.0F - 0.5F / floatValue6,
            floatValue,
            1.0F / floatValue6,
            0.0F,
            intValue,
            0);
      }
      musicRenderer.appleGlass(floatValue7, floatValue8, 430.0F, floatValue5, 29.0F, -854534);
      LyricsOverlay lyricsOverlay = this;
      this.updateLyrics(playbackState);
      musicRenderer.albumIcon(
          playbackState.cover(),
          playbackState.coverVersion(),
          floatValue7 + 16.0F,
          floatValue8 + 13.0F,
          68.0F,
          16.0F);
      String text = playbackState.title().isBlank() ? "Spotify" : playbackState.title();
      musicRenderer.hudLabel(
          text, floatValue7 + 96.0F, floatValue8 + 18.0F, 19.0F, -131329, true, 263.0F);
      String text2 = playbackState.artist();
      musicRenderer.hudLabel(
          text2, floatValue7 + 96.0F, floatValue8 + 44.0F, 17.0F, -1342177281, false, 263.0F);
      long longValue;
      if (this.primaryEnabled) {
        longValue = this.timestamp;
      } else {
        longValue = playbackState.progress();
      }
      long longValue2 = longValue;
      musicRenderer.audioIndicator(
          floatValue7 + 381.0F,
          floatValue8 + 25.0F,
          longValue,
          playbackState.title() + "\n" + playbackState.artist());
      musicRenderer.hudLabel(
          computeString(longValue),
          floatValue7 + 18.0F,
          floatValue8 + 87.0F,
          11.0F,
          -1191182337,
          false,
          42.0F);
      long longValue3 = Math.max(0L, playbackState.duration() - longValue);
      String text3 = "−" + computeString(longValue3);
      musicRenderer.hudLabel(
          text3,
          floatValue7 + 412.0F - musicRenderer.hudLabelWidth(text3, 11.0F, false),
          floatValue8 + 87.0F,
          11.0F,
          -1191182337,
          false,
          48.0F);
      float floatValue38 = floatValue7 + 66.0F;
      float floatValue39 = floatValue8 + 91.0F;
      musicRenderer.rect(floatValue38, floatValue39, 294.0F, 6.0F, 3.0F, 956301311, 0);
      float floatValue40 =
          playbackState.duration() > 0L
              ? Math.max(0.0F, Math.min(1.0F, (float) longValue / (float) playbackState.duration()))
              : 0.0F;
      if (playbackState.duration() > 0L) {
        if (floatValue40 > 0.0F) {
          musicRenderer.rect(
              floatValue38,
              floatValue39,
              Math.max(3.0F, (floatValue38 + 294.0F * floatValue40) - floatValue38),
              6.0F,
              3.0F,
              -922746881,
              0);
        }
        musicRenderer.rect(
            (floatValue38 + 294.0F * floatValue40) - 4.0F,
            floatValue39 - 1.0F,
            8.0F,
            8.0F,
            4.0F,
            -1,
            0);
      }
      musicRenderer.appleIcon(
          0,
          floatValue7 + 111.0F,
          floatValue8 + 114.0F,
          36.0F,
          playbackState.previous() ? -167772161 : 1753188246);
      musicRenderer.appleIcon(
          playbackState.playing() ? 1 : 3,
          floatValue7 + 197.0F,
          floatValue8 + 112.0F,
          36.0F,
          playbackState.toggle() ? -1 : 1753188246);
      musicRenderer.appleIcon(
          2,
          floatValue7 + 283.0F,
          floatValue8 + 114.0F,
          36.0F,
          playbackState.next() ? -167772161 : 1753188246);
      musicRenderer.appleIcon(
          4,
          floatValue7 + 372.0F,
          floatValue8 + 114.0F,
          35.0F,
          dragState2.secondaryEnabled ? -1 : -922746881);
      if (dragState2.secondaryEnabled) {
        musicRenderer.rect(
            floatValue7 + 20.0F, floatValue8 + 171.0F, 390.0F, 1.0F, 0.5F, 687865855, 0);
        lyricsOverlay = this;
        this.isBlank(musicRenderer, playbackState, floatValue7, floatValue8, longValue2);
      }
    }
  }

  private void updateLyrics(LocalMusicBridge.PlaybackState playbackState) {
    SpotifyAuth.ensureInitialized();
    String msdfFont2 =
        playbackState.title() + "\n" + playbackState.artist() + "\n" + playbackState.duration();
    if (!msdfFont2.equals(this.msdfFont)) {
      this.msdfFont = msdfFont2;
      this.lyricLines = List.of();
      this.strings = List.of();
      this.lyricCursor.resetTimestamp();
      this.msdfFontString = "Searching lyrics…";
      this.commandSuggestionScroll = Integer.MIN_VALUE;
      this.string = "";
      int count2;
      int intValue = count2 = this.count + 1;
      this.count = count2;
      var completableFuture =
          LyricsProvider.fetchHudLyricsAsync(
              playbackState.title(), playbackState.artist(), playbackState.duration());
      completableFuture.whenComplete(
          (lyrics, throwable) -> {
            MinecraftClient instance = MinecraftClient.getInstance();
            LyricsProvider.Lyrics lyrics2 = lyrics;
            Throwable throwable2 = throwable;
            instance.execute(
                () -> {
                  if (intValue == this.count) {
                    if (throwable2 != null) {
                      this.msdfFontString = "Lyrics unavailable";
                    } else {
                      this.lyricLines = List.copyOf(lyrics2.synced());
                      this.strings = List.copyOf(lyrics2.plain());
                      this.lyricCursor.resetTimestamp();
                      this.msdfFontString =
                          (lyrics2.instrumental()
                              ? "Instrumental"
                              : "No synchronized lyrics found");
                    }
                  }
                });
          });
    }
  }

  private void isBlank(
      MusicRenderer musicRenderer,
      LocalMusicBridge.PlaybackState playbackState,
      float floatValue,
      float floatValue2,
      long longValue) {
    var lyricLines2 = this.lyricLines;
    String text = "";
    String msdfFontString2 = this.msdfFontString;
    SpotifyAuth.ensureInitialized();
    String text2 = "";
    int MIN_VALUE = Integer.MIN_VALUE;
    boolean flag = false;
    long MAX_VALUE = Long.MAX_VALUE;
    if (!lyricLines2.isEmpty()) {
      long longValue2 = Math.max(0L, longValue + 120L);
      int count2 = this.lyricCursor.computeCount(lyricLines2, longValue2);
      int intValue = count2 + 1;
      long longValue3 =
          intValue < lyricLines2.size() ? lyricLines2.get(intValue).timestampMs() : Long.MAX_VALUE;
      MAX_VALUE = longValue3 - longValue2;
      if (count2 < 0) {
        flag = lyricLines2.getFirst().timestampMs() - longValue2 > 2500L;
        msdfFontString2 = flag ? "" : lyricLines2.getFirst().text();
        MIN_VALUE = flag ? -1 : 0;
      } else {
        String text3 = lyricLines2.get(count2).text();
        long longValue4 = longValue2 - lyricLines2.get(count2).timestampMs();
        long longValue5 =
            longValue3 == Long.MAX_VALUE
                ? Long.MAX_VALUE
                : longValue3 - lyricLines2.get(count2).timestampMs();
        long longValue6 =
            Math.max(3000L, Math.min(6500L, 1700L + text3.codePointCount(0, text3.length()) * 72L));
        flag =
            text3.isBlank() || longValue5 >= 7000L && longValue4 > longValue6 && MAX_VALUE > 900L;
        MIN_VALUE = flag ? -1000000 - count2 : count2;
        msdfFontString2 = flag ? "" : text3;
        if (!flag && count2 > 0) {
          text = lyricLines2.get(count2 - 1).text();
        }
      }
      if (intValue < lyricLines2.size()) {
        text2 = lyricLines2.get(intValue).text();
      }
    } else {
      if (!this.strings.isEmpty()) {
        msdfFontString2 = this.strings.getFirst();
        if (this.strings.size() > 1) {
          text2 = this.strings.get(1);
        }
      } else {
        if ("Instrumental".equals(this.msdfFontString)) {
          flag = true;
          msdfFontString2 = "";
          MIN_VALUE = -1;
        }
      }
    }
    if (MIN_VALUE != Integer.MIN_VALUE) {
      if (MIN_VALUE != this.commandSuggestionScroll) {
        String text4;
        if (this.commandSuggestionScroll == Integer.MIN_VALUE) {
          text4 = "";
        } else {
          int commandSuggestionScroll2 = this.commandSuggestionScroll;
          text4 = computeString(lyricLines2, commandSuggestionScroll2);
        }
        this.string = text4;
        this.commandSuggestionScroll = MIN_VALUE;
        this.updatedAtNanos = System.nanoTime();
      }
    }
    long longValue7 = System.nanoTime();
    float floatValue3 = Math.min(1.0F, (float) (longValue7 - this.updatedAtNanos) / 3.2E8F);
    floatValue3 = 1.0F - (1.0F - floatValue3) * (1.0F - floatValue3) * (1.0F - floatValue3);
    if (!text.isBlank()) {
      float floatValue4 = floatValue2 + 184.0F - floatValue3 * 3.0F;
      applyLyricsOverlay(
          musicRenderer, text, floatValue, floatValue4, 12.0F, 1711276031, false, 374.0F);
    }
    if (!this.string.isBlank() && floatValue3 < 1.0F) {
      String string3 = this.string;
      float floatValue5 = floatValue2 + 208.0F - floatValue3 * 11.0F;
      int intValue2 = Math.round(255.0F * (1.0F - floatValue3));
      int intValue3 = computeCount(intValue2);
      applyLyricsOverlay(
          musicRenderer, string3, floatValue, floatValue5, 17.0F, intValue3, true, 386.0F);
    }
    if (flag) {
      musicRenderer.audioIndicator(
          floatValue + 215.0F - 14.5F,
          floatValue2 + 214.0F,
          longValue,
          playbackState.title() + " instrumental");
    } else {
      float floatValue6 = floatValue2 + 219.0F - floatValue3 * 11.0F;
      int intValue4 = Math.round(255.0F * floatValue3);
      int intValue5 = computeCount(intValue4);
      applyLyricsOverlay(
          musicRenderer, msdfFontString2, floatValue, floatValue6, 17.0F, intValue5, true, 386.0F);
    }
    if (!text2.isBlank() && (!flag || MAX_VALUE <= 3200L)) {
      float floatValue7 = floatValue2 + 243.0F - floatValue3 * 4.0F;
      int intValue6 = Math.round(138.0F * floatValue3);
      int intValue7 = computeCount(intValue6);
      applyLyricsOverlay(
          musicRenderer, text2, floatValue, floatValue7, 13.0F, intValue7, false, 374.0F);
    }
  }

  private static String computeString(List list, int commandSuggestionScroll2) {
    SpotifyAuth.ensureInitialized();
    return commandSuggestionScroll2 >= 0 && commandSuggestionScroll2 < list.size()
        ? ((LyricLine) list.get(commandSuggestionScroll2)).text()
        : "";
  }

  private static int computeCount(int intValue) {
    return Math.max(0, Math.min(255, intValue)) << 24 | 16777215;
  }

  private static void applyLyricsOverlay(
      MusicRenderer musicRenderer,
      String text,
      float floatValue,
      float floatValue2,
      float floatValue3,
      int intValue,
      boolean flag,
      float floatValue4) {
    float floatValue5 = Math.min(floatValue4, musicRenderer.hudLabelWidth(text, floatValue3, flag));
    musicRenderer.hudLabel(
        text,
        floatValue + (430.0F - floatValue5) / 2.0F,
        floatValue2,
        floatValue3,
        intValue,
        flag,
        floatValue4);
  }

  public boolean scroll(double doubleValue) {
    MinecraftClient instance = MinecraftClient.getInstance();
    SpotifyAuth.ensureInitialized();
    LyricsOverlay.DragState dragState2 = this.dragState;
    if (dragState2.enabled
        && (instance.currentScreen instanceof ChatScreen
            || instance.currentScreen instanceof MusicHudScreen)
        && doubleValue != 0.0) {
      Window window = instance.getWindow();
      float framebufferWidth = window.getFramebufferWidth();
      float framebufferHeight = window.getFramebufferHeight();
      try (MemoryStack memoryStack = MemoryStack.stackPush()) {
        DoubleBuffer xpos = memoryStack.mallocDouble(1);
        DoubleBuffer ypos = memoryStack.mallocDouble(1);
        GLFW.glfwGetCursorPos(window.getHandle(), xpos, ypos);
        float floatValue = (float) xpos.get(0) * framebufferWidth / window.getWidth();
        float floatValue2 = (float) ypos.get(0) * framebufferHeight / window.getHeight();
        float floatValue3 = dragState2.primaryEnabled ? 430.0F : 436.0F;
        float floatValue4 =
            dragState2.primaryEnabled ? (dragState2.secondaryEnabled ? 270.0F : 172.0F) : 164.0F;
        float floatValue5 =
            Math.min(
                dragState2.amount,
                Math.min(
                    (framebufferWidth - 16.0F) / floatValue3,
                    (framebufferHeight - 16.0F) / floatValue4));
        float floatValue6 = floatValue3 * floatValue5;
        float floatValue7 = floatValue4 * floatValue5;
        float floatValue8 =
            dragState2.secondaryAmount < 0.0F
                ? (framebufferWidth - floatValue6) / 2.0F
                : dragState2.secondaryAmount;
        float tertiaryAmount2 = dragState2.tertiaryAmount;
        floatValue8 =
            Math.max(
                8.0F * floatValue5,
                Math.min(framebufferWidth - floatValue6 - 8.0F * floatValue5, floatValue8));
        tertiaryAmount2 =
            Math.max(
                8.0F * floatValue5,
                Math.min(framebufferHeight - floatValue7 - 8.0F * floatValue5, tertiaryAmount2));
        float floatValue9 = tertiaryAmount2;
        float floatValue10 = floatValue8;
        if (!matchesAmount(
            floatValue, floatValue2, floatValue10, floatValue9, floatValue6, floatValue7)) {
          return false;
        }
        float amount2 =
            Math.max(0.4F, Math.min(1.9F, dragState2.amount + (float) doubleValue * 0.05F));
        float floatValue11 =
            Math.min(
                amount2,
                Math.min(
                    (framebufferWidth - 16.0F) / floatValue3,
                    (framebufferHeight - 16.0F) / floatValue4));
        dragState2.secondaryAmount =
            Math.max(
                8.0F * floatValue11,
                Math.min(
                    framebufferWidth - (floatValue3 + 8.0F) * floatValue11,
                    floatValue8 + (floatValue6 - floatValue3 * floatValue11) / 2.0F));
        dragState2.tertiaryAmount =
            Math.max(
                8.0F * floatValue11,
                Math.min(
                    framebufferHeight - (floatValue4 + 8.0F) * floatValue11,
                    tertiaryAmount2 + (floatValue7 - floatValue4 * floatValue11) / 2.0F));
        dragState2.amount = amount2;
        this.dragging = false;
        this.primaryEnabled = false;
        dragState2.applyDragState();
      }
      return true;
    } else {
      return false;
    }
  }

  private static String computeString(long longValue) {
    long longValue2 = longValue / 1000L;
    return longValue2 / 60L + ":" + String.format(Locale.ROOT, "%02d", longValue2 % 60L);
  }

  private static boolean matchesAmount(
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      float floatValue5,
      float floatValue6) {
    SpotifyAuth.ensureInitialized();
    return floatValue >= floatValue3
        && floatValue <= floatValue3 + floatValue5
        && floatValue2 >= floatValue4
        && floatValue2 <= floatValue4 + floatValue6;
  }

  @Override
  public void close() {
    this.localMusicBridge.close();
  }

  public static final class DragState {
    public boolean enabled = true;
    public boolean primaryEnabled;
    public boolean secondaryEnabled;
    public float amount = 1.0F;
    public float primaryAmount = 1.0F;
    public float secondaryAmount = -1.0F;
    public float tertiaryAmount = 17.0F;
    public Runnable runnable = () -> {};
    public Runnable primaryRunnable = () -> {};

    public void applyDragState() {
      this.runnable.run();
    }
  }
}
