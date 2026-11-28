package water.client.internal;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.gui.Click;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.input.CharInput;
import net.minecraft.client.input.KeyInput;
import net.minecraft.text.Text;
import water.client.module.features.WaterModule;

public final class SpotifyScreen extends Screen {
  private final Screen screen;
  private String string;
  private int commandSuggestionScroll;
  private int count;
  private long updatedAtNanos;
  private int primaryCount;
  private static final List<SpotifyApi.Track> TRACKS = new ArrayList<>();
  private static final List<String[]> STRINGS = new ArrayList<>();
  private static final List<SpotifyApi.Track> TRACKSList = new ArrayList<>();
  private static volatile String primaryString;
  private static volatile String secondaryString;
  private List<Object> objects;
  private volatile boolean enabled;
  private volatile String text;
  private final ExecutorService executorService;
  private boolean primaryEnabled;
  private String tertiaryString;

  public SpotifyScreen(Screen screen2) {
    super(Text.literal(""));
    this.string = "";
    this.commandSuggestionScroll = 0;
    this.count = -1;
    this.updatedAtNanos = 0L;
    this.primaryCount = 0;
    this.objects = new ArrayList();
    this.enabled = false;
    this.text = "";
    this.executorService =
        Executors.newSingleThreadExecutor(
            runnable -> {
              Thread thread = new Thread(runnable, "spotify-browser");
              thread.setDaemon(true);
              return thread;
            });
    this.primaryEnabled = false;
    this.tertiaryString = "";
    this.screen = screen2;
  }

  private int primaryGetCount() {
    return (this.width - 420) / 2;
  }

  private int secondaryGetCount() {
    return (this.height - 360) / 2;
  }

  private int getCount() {
    return this.secondaryGetCount() + 44 + 28 + 24 + 10;
  }

  private int tertiaryGetCount() {
    return 200;
  }

  private int getCountForSpotifyScreen() {
    return this.tertiaryGetCount() / 22;
  }

  private int max() {
    int size = this.objects.size();
    return Math.max(0, size - this.getCountForSpotifyScreen());
  }

  @Override
  public void init() {
    BlockSelectionController.getFeatureModuleArray();
    String string2 = WaterModule.getString();
    if (string2 != null && !string2.isBlank()) {
      SpotifyAuth.matches(string2);
    }
    if (!SpotifyAuth.isBlank()) {
      this.primaryEnabled = true;
      this.tertiaryString = "";
      this.text = "Enter your Spotify Client ID";
    } else if (!SpotifyAuth.canReadString()) {
      this.text = "Click CONNECT to login";
    } else {
      this.loadQueue();
    }
  }

  private void loadQueue() {
    this.enabled = true;
    this.text = "Loading queue...";
    this.executorService.submit(
        () -> {
          var addAll = SpotifyApi.getAddAll();
          BlockSelectionController.getFeatureModuleArray();
          var list = TRACKS;
          synchronized (TRACKS) {
          }
          boolean flag = false /* VF: Semaphore variable */;
          try {
            flag = true;
            TRACKS.clear();
            TRACKS.addAll(addAll);
            flag = false;
          } finally {
            if (flag) {}
          }
          this.text = (addAll.isEmpty() ? "Queue is empty" : addAll.size() + " tracks");
          this.enabled = false;
          this.client.execute(this::getString);
        });
  }

  private void loadPlaylists() {
    this.enabled = true;
    this.text = "Loading playlists...";
    this.executorService.submit(
        () -> {
          var stringAndString = SpotifyApi.computeStringAndString();
          synchronized (STRINGS) {
            STRINGS.clear();
            STRINGS.addAll(stringAndString);
          }
          this.text = (stringAndString.size() + " playlists");
          this.enabled = false;
          this.client.execute(this::getString);
        });
  }

  private void loadPlaylistTracks(String primaryString2, String secondaryString2) {
    primaryString = primaryString2;
    secondaryString = secondaryString2;
    this.enabled = true;
    this.text = ("Loading " + secondaryString2 + "...");
    this.primaryCount = 2;
    String text3 = secondaryString2;
    String text4 = primaryString2;
    this.executorService.submit(
        () -> {
          var addAll = SpotifyApi.getAddAll(text4);
          synchronized (TRACKSList) {
            TRACKSList.clear();
            TRACKSList.addAll(addAll);
          }
          this.text = (addAll.size() + " tracks in " + text3);
          this.enabled = false;
          this.client.execute(this::getString);
        });
  }

  private void getString() {
    String text2 = this.string.trim().toLowerCase();
    BlockSelectionController.getFeatureModuleArray();
    this.objects = new ArrayList();
    List list;
    switch (this.primaryCount) {
      case 0:
        list = TRACKS;
        break;
      case 1:
        list = STRINGS;
        break;
      case 2:
        list = TRACKSList;
        break;
      default:
        list = new ArrayList();
    }
    List list2 = list;
    synchronized (list2) {
      for (Object value : list2) {
        String text3 =
            value instanceof SpotifyApi.Track track
                ? track.getString()
                : (value instanceof String[] textArray ? textArray[1] : "");
        if (text2.isEmpty() || text3.toLowerCase().contains(text2)) {
          this.objects.add(value);
        }
      }
    }
    int intValue = this.max();
    this.commandSuggestionScroll = Math.max(0, Math.min(intValue, this.commandSuggestionScroll));
  }

  @Override
  public void render(DrawContext drawContext, int intValue, int intValue2, float floatValue) {
    boolean flag;
    BlockSelectionController.getFeatureModuleArray();
    if (this.updatedAtNanos == 0L) {
      this.updatedAtNanos = System.nanoTime();
    }
    long longValue = System.nanoTime();
    float floatValue2 = Math.min(1.0F, (float) (longValue - this.updatedAtNanos) / 1.8E8F);
    float amount = this.computeAmount(floatValue2);
    int x1 = this.primaryGetCount();
    int intValue3 = this.secondaryGetCount();
    int alpha = WaterModule.getAlpha();
    int intValue4 = alpha & 16777215;
    float floatValue3 = x1;
    float floatValue4 = intValue3;
    SpotifyScreen spotifyScreen = this;
    int count2 = this.computeCount(-234353645, amount);
    Immediate2D.drawRoundedRect(
        drawContext, floatValue3, floatValue4, 420.0F, 360.0F, 10.0F, count2);
    floatValue3 = x1;
    float floatValue6 = intValue3;
    int intValue5 = (int) (80.0F * amount);
    spotifyScreen = this;
    int count3 = this.computeCount(intValue4, intValue5);
    Immediate2D.drawOutline(
        drawContext, floatValue3, floatValue6, 420.0F, 360.0F, 10.0F, 1.5F, count3);
    floatValue3 = x1;
    float floatValue8 = intValue3;
    int[] intValues = new int[1];
    intValues[0] = this.computeCount(-871756264, amount);
    Immediate2D.drawRoundedRect(
        drawContext, floatValue3, floatValue8, 10.0F, 10.0F, 0.0F, 0.0F, intValues);
    int y2 = intValue3 + 44 + 1;
    SpotifyScreen spotifyScreen2 = this;
    drawContext.fill(x1, (intValue3 + 44), (x1 + 420), y2, this.computeCount(553648127, amount));
    y2 = intValue3 + 44 - 10;
    int intValue6 = (int) (255.0F * amount);
    spotifyScreen2 = this;
    drawContext.fill(x1, (intValue3 + 10), (x1 + 3), y2, this.computeCount(intValue4, intValue6));
    y2 = intValue3 + 10;
    int intValue7 = (int) (255.0F * amount);
    spotifyScreen2 = this;
    drawContext.drawText(
        this.textRenderer,
        "SPOTIFY",
        (x1 + 10 + 8),
        y2,
        this.computeCount(15659767, intValue7),
        false);
    String text2;
    if (this.primaryEnabled) {
      text2 = "Enter Client ID to connect";
    } else if (!SpotifyAuth.isBlank()) {
      text2 = "Not configured";
    } else if (!SpotifyAuth.canReadString()) {
      text2 = SpotifyAuth.isEnabled() ? "Connecting..." : "Click CONNECT";
    } else {
      text2 = this.text;
    }
    y2 = intValue3 + 25;
    int intValue8 = (int) (180.0F * amount);
    spotifyScreen2 = this;
    drawContext.drawText(
        this.textRenderer, text2, (x1 + 10 + 8), y2, this.computeCount(6320256, intValue8), false);
    if (!SpotifyAuth.canReadString()) {
      if (!this.primaryEnabled) {
        int intValue9 = x1 + 420 - 10 - 80;
        int intValue10 = intValue3 + 22 - 9;
        boolean flag2 =
            this.canFeatureModuleArray(intValue, intValue2, intValue9, intValue10, 80, 18);
        floatValue3 = intValue9;
        float floatValue10 = intValue10;
        int intValue11 = flag2 ? (int) (50.0F * amount) : (int) (20.0F * amount);
        spotifyScreen = this;
        int count4 = this.computeCount(intValue4, intValue11);
        Immediate2D.drawRoundedRect(
            drawContext, floatValue3, floatValue10, 80.0F, 18.0F, 4.0F, count4);
        floatValue3 = intValue9;
        float floatValue12 = intValue10;
        int intValue12 = (int) (150.0F * amount);
        spotifyScreen = this;
        int count5 = this.computeCount(intValue4, intValue12);
        Immediate2D.drawOutline(
            drawContext, floatValue3, floatValue12, 80.0F, 18.0F, 4.0F, 1.0F, count5);
        String text4 = SpotifyAuth.isBlank() ? "CONNECT" : "SETUP";
        TextRenderer textRenderer = this.textRenderer;
        int x = intValue9 + (80 - this.textRenderer.getWidth(text4)) / 2;
        y2 = intValue10 + 5;
        int intValue13 = (int) (220.0F * amount);
        spotifyScreen2 = this;
        drawContext.drawText(
            textRenderer, text4, x, y2, this.computeCount(intValue4, intValue13), false);
      }
    }
    if (this.primaryEnabled) {
      this.drawText(drawContext, x1, intValue3, intValue, intValue2, amount, intValue4);
    } else if (!SpotifyAuth.canReadString()) {
      TextRenderer textRenderer2 = this.textRenderer;
      int x2 = x1 + (420 - this.textRenderer.getWidth("Click CONNECT to login with Spotify")) / 2;
      y2 = intValue3 + 180 - 4;
      int intValue14 = (int) (180.0F * amount);
      spotifyScreen2 = this;
      drawContext.drawText(
          textRenderer2,
          "Click CONNECT to login with Spotify",
          x2,
          y2,
          this.computeCount(6320256, intValue14),
          false);
      this.drawRoundedRect(drawContext, x1, intValue3, intValue, intValue2, amount, intValue4);
    } else {
      this.applyImmediate2D(drawContext, x1, intValue3, intValue, intValue2, amount, intValue4);
      int intValue15 = intValue3 + 44 + 28 + 4;
      int intValue16 = x1 + 10;
      boolean flag3 = !this.string.isEmpty();
      floatValue3 = intValue16;
      float floatValue14 = intValue15;
      spotifyScreen = this;
      int count6 = this.computeCount(-16183784, amount);
      Immediate2D.drawRoundedRect(
          drawContext, floatValue3, floatValue14, 400.0F, 24.0F, 6.0F, count6);
      floatValue3 = intValue16;
      float floatValue16 = intValue15;
      y2 = flag3 ? intValue4 : 822083583;
      int intValue17 = flag3 ? (int) (120.0F * amount) : (int) (50.0F * amount);
      spotifyScreen = this;
      int count7 = this.computeCount(y2, intValue17);
      Immediate2D.drawOutline(
          drawContext, floatValue3, floatValue16, 400.0F, 24.0F, 6.0F, 1.0F, count7);
      String text5;
      if (flag3) {
        text5 = "⌕  " + this.string + "_";
      } else {
        text5 = "⌕  Search...";
      }
      label138:
      {
        y2 = intValue15 + 12 - 4;
        int intValue19 = (int) (200.0F * amount);
        spotifyScreen2 = this;
        drawContext.drawText(
            this.textRenderer,
            text5,
            (intValue16 + 8),
            y2,
            this.computeCount((flag3 ? 15659767 : 6320256), intValue19),
            false);
        int intValue20 = x1 + 10;
        int count8 = this.getCount();
        this.tertiaryGetCount();
        floatValue3 = intValue20;
        float floatValue18 = count8 - 2;
        spotifyScreen = this;
        int count9 = this.computeCount(-1442444784, amount);
        Immediate2D.drawRoundedRect(
            drawContext, floatValue3, floatValue18, 400.0F, 204.0F, 6.0F, count9);
        this.count = -1;
        if (this.enabled) {
          if (this.objects.isEmpty()) {
            TextRenderer textRenderer3 = this.textRenderer;
            String text6 = this.text;
            int x3 = intValue20 + (400 - this.textRenderer.getWidth(this.text)) / 2;
            y2 = count8 + 100 - 4;
            int intValue21 = (int) (180.0F * amount);
            spotifyScreen2 = this;
            drawContext.drawText(
                textRenderer3, text6, x3, y2, this.computeCount(6320256, intValue21), false);
            break label138;
          }
        }
        if (this.objects.isEmpty()) {
          if (this.string.isEmpty()) {
            text2 = "Nothing here yet";
          } else {
            text2 = "No results for \"" + this.string + "\"";
          }
          TextRenderer textRenderer4 = this.textRenderer;
          int x4 = intValue20 + (400 - this.textRenderer.getWidth(text2)) / 2;
          y2 = count8 + 100 - 4;
          int intValue22 = (int) (180.0F * amount);
          spotifyScreen2 = this;
          drawContext.drawText(
              textRenderer4, text2, x4, y2, this.computeCount(6320256, intValue22), false);
        } else {
          int intValue23 = this.commandSuggestionScroll + this.getCountForSpotifyScreen();
          int intValue24 = Math.min(intValue23, this.objects.size());
          for (int commandSuggestionScroll2 = this.commandSuggestionScroll;
              commandSuggestionScroll2 < intValue24;
              commandSuggestionScroll2++) {
            Object value = this.objects.get(commandSuggestionScroll2);
            int intValue25 =
                count8 + (commandSuggestionScroll2 - this.commandSuggestionScroll) * 22;
            boolean flag4 =
                this.canFeatureModuleArray(intValue, intValue2, intValue20, intValue25, 400, 22);
            if (flag4) {
              this.count = commandSuggestionScroll2;
            }
            label125:
            {
              if (value instanceof SpotifyApi.Track track) {
                if (track == this.objects.get(0)) {
                  if (this.primaryCount == 0) {
                    flag = true;
                    break label125;
                  }
                }
              }
              flag = false;
            }
            boolean flag5 = flag;
            if (flag5) {
              floatValue3 = intValue20;
              float floatValue20 = intValue25;
              int intValue26 = (int) (25.0F * amount);
              spotifyScreen = this;
              int count11 = this.computeCount(intValue4, intValue26);
              Immediate2D.drawRoundedRect(
                  drawContext, floatValue3, floatValue20, 400.0F, 21.0F, 4.0F, count11);
              floatValue3 = intValue20;
              float floatValue22 = intValue25;
              int intValue27 = (int) (80.0F * amount);
              spotifyScreen = this;
              int count12 = this.computeCount(intValue4, intValue27);
              Immediate2D.drawOutline(
                  drawContext, floatValue3, floatValue22, 400.0F, 21.0F, 4.0F, 1.0F, count12);
            } else if (flag4) {
              floatValue3 = intValue20;
              float floatValue24 = intValue25;
              spotifyScreen = this;
              int count13 = this.computeCount(369098751, amount);
              Immediate2D.drawRoundedRect(
                  drawContext, floatValue3, floatValue24, 400.0F, 21.0F, 4.0F, count13);
            }
            int x5 = intValue20 + 8;
            if (flag5) {
              y2 = intValue25 + 22 - 5;
              int intValue28 = (int) (255.0F * amount);
              spotifyScreen2 = this;
              drawContext.fill(
                  (intValue20 + 3),
                  (intValue25 + 5),
                  (intValue20 + 5),
                  y2,
                  this.computeCount(intValue4, intValue28));
              x5 = intValue20 + 10;
            }
            String text8 = commandSuggestionScroll2 + 1 + ".";
            y2 = intValue25 + 11 - 4;
            int intValue29 = (int) (160.0F * amount);
            spotifyScreen2 = this;
            drawContext.drawText(
                this.textRenderer, text8, x5, y2, this.computeCount(5267568, intValue29), false);
            x5 += this.textRenderer.getWidth(text8) + 4;
            if (value instanceof String[]) {
              y2 = intValue25 + 11 - 4;
              int intValue30 = (int) (160.0F * amount);
              spotifyScreen2 = this;
              drawContext.drawText(
                  this.textRenderer,
                  ">",
                  (intValue20 + 400 - 14),
                  y2,
                  this.computeCount(intValue4, intValue30),
                  false);
            }
            String text9 =
                value instanceof SpotifyApi.Track track2
                    ? this.textRenderer.trimToWidth(track2.getString(), 400 - x5 - 18)
                    : (value instanceof String[] textArray
                        ? this.textRenderer.trimToWidth(textArray[1], 400 - x5 - 18)
                        : "");
            int intValue31;
            if (flag5) {
              int intValue32 = (int) (255.0F * amount);
              intValue31 = this.computeCount(intValue4, intValue32);
            } else {
              int intValue33 = (int) (220.0F * amount);
              intValue31 = this.computeCount((flag4 ? 15659767 : 10531008), intValue33);
            }
            drawContext.drawText(
                this.textRenderer, text9, x5, intValue25 + 11 - 4, intValue31, false);
          }
          int size = this.objects.size();
          if (size > this.getCountForSpotifyScreen()) {
            float countForSpotifyScreen = this.getCountForSpotifyScreen();
            float floatValue26 =
                Math.max(20.0F, 200.0F * (countForSpotifyScreen / this.objects.size()));
            float floatValue27 = count8;
            floatValue3 = 200.0F - floatValue26;
            float commandSuggestionScroll3 = this.commandSuggestionScroll;
            float floatValue28 =
                floatValue27 + floatValue3 * (commandSuggestionScroll3 / Math.max(1, this.max()));
            floatValue3 = (intValue20 + 400 + 2);
            float floatValue29 = count8;
            spotifyScreen = this;
            int count14 = this.computeCount(318767103, amount);
            Immediate2D.drawRoundedRect(
                drawContext, floatValue3, floatValue29, 3.0F, 200.0F, 1.5F, count14);
            floatValue3 = (intValue20 + 400 + 2);
            float floatValue31 = (int) floatValue28;
            float floatValue32 = (int) floatValue26;
            int intValue34 = (int) (150.0F * amount);
            int count15 = this.computeCount(intValue4, intValue34);
            Immediate2D.drawRoundedRect(
                drawContext, floatValue3, floatValue31, 3.0F, floatValue32, 1.5F, count15);
          }
        }
      }
      this.drawRoundedRect(drawContext, x1, intValue3, intValue, intValue2, amount, intValue4);
    }
  }

  private void applyImmediate2D(
      DrawContext drawContext,
      int intValue,
      int intValue2,
      int intValue3,
      int intValue4,
      float floatValue,
      int intValue5) {
    int intValue6 = intValue2 + 44 + 4;
    BlockSelectionController.getFeatureModuleArray();
    String[] textArray = new String[] {"QUEUE", "PLAYLISTS", null};
    textArray[2] = this.primaryCount == 2 ? secondaryString : "TRACKS";
    for (int index = 0; index < 3; index++) {
      int intValue7 = intValue + 10 + index * 135;
      boolean flag = this.primaryCount == index;
      boolean flag2 =
          this.canFeatureModuleArray(intValue3, intValue4, intValue7, intValue6, 133, 22);
      int intValue8;
      if (flag) {
        int intValue9 = (int) (35.0F * floatValue);
        intValue8 = this.computeCount(intValue5, intValue9);
      } else {
        int intValue10 = flag2 ? (int) (18.0F * floatValue) : (int) (8.0F * floatValue);
        intValue8 = this.computeCount(16777215, intValue10);
      }
      int intValue11 = intValue8;
      int intValue12;
      if (flag) {
        int intValue13 = (int) (150.0F * floatValue);
        intValue12 = this.computeCount(intValue5, intValue13);
      } else {
        int intValue14 = (int) (30.0F * floatValue);
        intValue12 = this.computeCount(16777215, intValue14);
      }
      float floatValue2 = intValue7;
      float floatValue3 = intValue6;
      Immediate2D.drawRoundedRect(
          drawContext, floatValue2, floatValue3, 133.0F, 22.0F, 5.0F, intValue11);
      floatValue2 = intValue7;
      floatValue3 = intValue6;
      Immediate2D.drawOutline(
          drawContext, floatValue2, floatValue3, 133.0F, 22.0F, 5.0F, 1.0F, intValue12);
      String text2 = this.textRenderer.trimToWidth(textArray[index], 125);
      TextRenderer textRenderer = this.textRenderer;
      int x = intValue7 + (133 - this.textRenderer.getWidth(text2)) / 2;
      int color;
      if (flag) {
        int intValue16 = (int) (255.0F * floatValue);
        color = this.computeCount(intValue5, intValue16);
      } else {
        int intValue17 = (int) (200.0F * floatValue);
        color = this.computeCount(10531008, intValue17);
      }
      drawContext.drawText(textRenderer, text2, x, (intValue6 + 11 - 4), color, false);
    }
  }

  private void drawText(
      DrawContext drawContext,
      int intValue,
      int intValue2,
      int intValue3,
      int intValue4,
      float floatValue,
      int intValue5) {
    int y = intValue2 + 180 - 40;
    TextRenderer textRenderer = this.textRenderer;
    int x =
        intValue
            + (420 - this.textRenderer.getWidth("Setup Spotify (free on developer.spotify.com)"))
                / 2;
    int y2 = y - 20;
    int intValue6 = (int) (200.0F * floatValue);
    SpotifyScreen spotifyScreen = this;
    drawContext.drawText(
        textRenderer,
        "Setup Spotify (free on developer.spotify.com)",
        x,
        y2,
        this.computeCount(10531008, intValue6),
        false);
    BlockSelectionController.getFeatureModuleArray();
    y2 = intValue + 10;
    int intValue7 = (int) (255.0F * floatValue);
    drawContext.drawText(
        this.textRenderer,
        "Enter Client ID:",
        y2,
        y,
        this.computeCount(15659767, intValue7),
        false);
    float floatValue2 = intValue + 10;
    float floatValue3 = y + 14;
    int count2 = this.computeCount(-16183784, floatValue);
    Immediate2D.drawRoundedRect(drawContext, floatValue2, floatValue3, 400.0F, 22.0F, 5.0F, count2);
    float floatValue5 = intValue + 10;
    floatValue3 = y + 14;
    int intValue8 = (int) (150.0F * floatValue);
    int count3 = this.computeCount(intValue5, intValue8);
    Immediate2D.drawOutline(
        drawContext, floatValue5, floatValue3, 400.0F, 22.0F, 5.0F, 1.0F, count3);
    String text2;
    if (this.tertiaryString.isEmpty()) {
      text2 = "Paste Client ID here...";
    } else {
      text2 = this.tertiaryString + "_";
    }
    textRenderer = this.textRenderer;
    x = intValue + 10 + 6;
    y2 = y + 19;
    int intValue9 = this.tertiaryString.isEmpty() ? 6320256 : 15659767;
    int intValue10 = (int) (200.0F * floatValue);
    spotifyScreen = this;
    drawContext.drawText(
        textRenderer, text2, x, y2, this.computeCount(intValue9, intValue10), false);
    int intValue11 = y + 46;
    x = intValue + 10;
    boolean flag = this.canFeatureModuleArray(intValue3, intValue4, x, intValue11, 80, 22);
    x = intValue + 420 - 10 - 80;
    this.canFeatureModuleArray(intValue3, intValue4, x, intValue11, 80, 22);
    float floatValue7 = intValue + 10;
    floatValue3 = intValue11;
    int intValue14 = flag ? (int) (50.0F * floatValue) : (int) (20.0F * floatValue);
    int count4 = this.computeCount(intValue5, intValue14);
    Immediate2D.drawRoundedRect(drawContext, floatValue7, floatValue3, 80.0F, 22.0F, 5.0F, count4);
    float floatValue9 = intValue + 10;
    floatValue3 = intValue11;
    int intValue15 = (int) (150.0F * floatValue);
    int count5 = this.computeCount(intValue5, intValue15);
    Immediate2D.drawOutline(
        drawContext, floatValue9, floatValue3, 80.0F, 22.0F, 5.0F, 1.0F, count5);
    x = intValue + 10 + 6;
    y2 = intValue11 + 7;
    int intValue16 = (int) (220.0F * floatValue);
    spotifyScreen = this;
    drawContext.drawText(
        this.textRenderer,
        "SAVE & CONNECT",
        x,
        y2,
        this.computeCount(intValue5, intValue16),
        false);
    textRenderer = this.textRenderer;
    x = intValue + 420 - 10 - this.textRenderer.getWidth("developer.spotify.com →");
    y2 = intValue11 + 7;
    int intValue17 = (int) (160.0F * floatValue);
    spotifyScreen = this;
    drawContext.drawText(
        textRenderer,
        "developer.spotify.com →",
        x,
        y2,
        this.computeCount(6320256, intValue17),
        false);
  }

  private void drawRoundedRect(
      DrawContext drawContext,
      int x1,
      int intValue,
      int intValue2,
      int intValue3,
      float floatValue,
      int intValue4) {
    float floatValue2 = x1;
    float floatValue3 = intValue + 360 - 44;
    int[] intValues = new int[1];
    intValues[0] = this.computeCount(-871756264, floatValue);
    Immediate2D.drawRoundedRect(
        drawContext, floatValue2, floatValue3, 0.0F, 0.0F, 10.0F, 10.0F, intValues);
    int y2 = intValue + 360 - 44 + 1;
    SpotifyScreen spotifyScreen = this;
    drawContext.fill(
        x1, (intValue + 360 - 44), (x1 + 420), y2, this.computeCount(553648127, floatValue));
    int intValue5 = intValue + 360 - 44 + 9;
    SpotifyScreen spotifyScreen2 = this;
    this.applyImmediate2D(
        drawContext,
        (x1 + 10),
        intValue5,
        64,
        "⏮ PREV",
        intValue2,
        intValue3,
        floatValue,
        intValue4);
    BlockSelectionController.getFeatureModuleArray();
    y2 = x1 + 10 + 68;
    this.applyImmediate2D(
        drawContext, y2, intValue5, 80, "⏸ PAUSE", intValue2, intValue3, floatValue, intValue4);
    y2 = x1 + 10 + 152;
    this.applyImmediate2D(
        drawContext, y2, intValue5, 64, "NEXT ⏭", intValue2, intValue3, floatValue, intValue4);
    int intValue8 = x1 + 420 - 10 - 64;
    spotifyScreen2 = this;
    boolean flag = this.canFeatureModuleArray(intValue2, intValue3, intValue8, intValue5, 64, 26);
    floatValue2 = intValue8;
    floatValue3 = intValue5;
    y2 = flag ? 637534207 : 285212671;
    int count2 = this.computeCount(y2, floatValue);
    Immediate2D.drawRoundedRect(drawContext, floatValue2, floatValue3, 64.0F, 26.0F, 6.0F, count2);
    floatValue2 = intValue8;
    floatValue3 = intValue5;
    int count3 = this.computeCount(553648127, floatValue);
    Immediate2D.drawOutline(
        drawContext, floatValue2, floatValue3, 64.0F, 26.0F, 6.0F, 1.0F, count3);
    TextRenderer textRenderer = this.textRenderer;
    int x = intValue8 + (64 - this.textRenderer.getWidth("CLOSE")) / 2;
    y2 = intValue5 + 9;
    int intValue10 = (int) (200.0F * floatValue);
    spotifyScreen = this;
    drawContext.drawText(
        textRenderer, "CLOSE", x, y2, this.computeCount(10531008, intValue10), false);
  }

  private void applyImmediate2D(
      DrawContext drawContext,
      int intValue,
      int intValue2,
      int intValue3,
      String text2,
      int intValue4,
      int intValue5,
      float floatValue,
      int intValue6) {
    BlockSelectionController.getFeatureModuleArray();
    boolean flag =
        this.canFeatureModuleArray(intValue4, intValue5, intValue, intValue2, intValue3, 26);
    float floatValue2 = intValue;
    float floatValue3 = intValue2;
    float floatValue4 = intValue3;
    int intValue7 = flag ? (int) (45.0F * floatValue) : (int) (18.0F * floatValue);
    SpotifyScreen spotifyScreen = this;
    int count2 = this.computeCount(intValue6, intValue7);
    Immediate2D.drawRoundedRect(
        drawContext, floatValue2, floatValue3, floatValue4, 26.0F, 6.0F, count2);
    floatValue2 = intValue;
    floatValue3 = intValue2;
    floatValue4 = intValue3;
    int intValue8 = flag ? (int) (180.0F * floatValue) : (int) (60.0F * floatValue);
    spotifyScreen = this;
    int count3 = this.computeCount(intValue6, intValue8);
    Immediate2D.drawOutline(
        drawContext, floatValue2, floatValue3, floatValue4, 26.0F, 6.0F, 1.0F, count3);
    TextRenderer textRenderer = this.textRenderer;
    int x = intValue + (intValue3 - this.textRenderer.getWidth(text2)) / 2;
    int intValue9 = (int) (220.0F * floatValue);
    drawContext.drawText(
        textRenderer,
        text2,
        x,
        (intValue2 + 13 - 4),
        this.computeCount((flag ? intValue6 : 10531008), intValue9),
        false);
  }

  @Override
  public boolean mouseClicked(Click click, boolean doubled) {
    int intValue = (int) click.x();
    int intValue2 = (int) click.y();
    BlockSelectionController.getFeatureModuleArray();
    int intValue3 = this.primaryGetCount();
    int intValue4 = this.secondaryGetCount();
    if (this.primaryEnabled) {
      if (this.canFeatureModuleArray(
          intValue, intValue2, (intValue3 + 10), ((intValue4 + 180 - 40) + 46), 80, 22)) {
        if (!this.tertiaryString.isBlank()) {
          SpotifyAuth.matches(this.tertiaryString);
          this.primaryEnabled = false;
          this.init();
        }
      }
      return true;
    } else if (!SpotifyAuth.canReadString()) {
      SpotifyScreen spotifyScreen = this;
      if (spotifyScreen.canFeatureModuleArray(
          intValue, intValue2, (intValue3 + 420 - 10 - 80), (intValue4 + 22 - 9), 80, 18)) {
        if (!SpotifyAuth.isBlank()) {
          this.primaryEnabled = true;
          this.tertiaryString = "";
        } else {
          SpotifyAuth.startAuth();
        }
      }
      spotifyScreen = this;
      this.canScreen(intValue, intValue2, intValue3, intValue4);
      return true;
    } else {
      for (int index = 0; index < 3; index++) {
        int intValue5 = intValue3 + 10 + index * 135;
        if (this.canFeatureModuleArray(
            intValue, intValue2, intValue5, (intValue4 + 44 + 4), 133, 22)) {
          if (index == 0) {
            if (this.primaryCount != 0) {
              this.primaryCount = 0;
              this.string = "";
              this.loadQueue();
              return true;
            }
          }
          if (index == 1) {
            if (this.primaryCount != 1) {
              this.primaryCount = 1;
              this.string = "";
              if (STRINGS.isEmpty()) {
                this.loadPlaylists();
              } else {
                this.getString();
              }
              return true;
            }
          }
          if (index == 2) {
            if (this.primaryCount != 2 && primaryString != null) {
              this.primaryCount = 2;
              this.string = "";
              this.getString();
            }
          }
          return true;
        }
      }
      SpotifyScreen spotifyScreen2 = this;
      if (spotifyScreen2.canScreen(intValue, intValue2, intValue3, intValue4)) {
        return true;
      }
      int count2 = this.getCount();
      if (intValue >= (intValue3 + 10)
          && intValue < (intValue3 + 10) + 400
          && intValue2 >= count2) {
        if (intValue2 < count2 + this.tertiaryGetCount()) {
          int intValue6 = (intValue2 - count2) / 22;
          int intValue7 = intValue6 + this.commandSuggestionScroll;
          if (intValue7 >= 0) {
            if (intValue7 < this.objects.size()) {
              Object value = this.objects.get(intValue7);
              if (value instanceof SpotifyApi.Track track) {
                this.executorService.submit(
                    () -> {
                      BlockSelectionController.getFeatureModuleArray();
                      SpotifyApi.canComputeCount(track.tertiaryString);
                      if (primaryString != null) {
                        SpotifyApi.canComputeCount(
                            "spotify:playlist:" + primaryString, track.tertiaryString);
                      }
                      this.client.execute(
                          () -> {
                            this.text = ("Playing: " + track.primaryString);
                            this.loadQueue();
                          });
                    });
              } else if (value instanceof String[] textArray) {
                String text3 = textArray[0];
                String text4 = textArray[1];
                spotifyScreen2 = this;
                this.loadPlaylistTracks(text3, text4);
              }
            }
          }
          return true;
        }
      }
      return super.mouseClicked(click, doubled);
    }
  }

  private boolean canScreen(int intValue, int intValue2, int intValue3, int intValue4) {
    BlockSelectionController.getFeatureModuleArray();
    int intValue5 = intValue4 + 360 - 44 + 9;
    int intValue6 = intValue3 + 420 - 10 - 64;
    int intValue7 = intValue6;
    SpotifyScreen spotifyScreen = this;
    if (spotifyScreen.canFeatureModuleArray(intValue, intValue2, intValue7, intValue5, 64, 26)) {
      this.client.setScreen(this.screen);
      return true;
    } else {
      intValue6 = intValue3 + 10;
      int intValue8 = intValue6;
      spotifyScreen = this;
      if (spotifyScreen.canFeatureModuleArray(intValue, intValue2, intValue8, intValue5, 64, 26)) {
        this.executorService.submit(SpotifyApi::canComputeCountForSpotifyApi);
        return true;
      } else {
        intValue6 = intValue3 + 10 + 68;
        int intValue9 = intValue6;
        spotifyScreen = this;
        if (spotifyScreen.canFeatureModuleArray(
            intValue, intValue2, intValue9, intValue5, 80, 26)) {
          this.executorService.submit(
              (java.util.concurrent.Callable<Boolean>) (SpotifyApi::canComputeCount));
          return true;
        } else {
          intValue6 = intValue3 + 10 + 152;
          int intValue10 = intValue6;
          spotifyScreen = this;
          if (spotifyScreen.canFeatureModuleArray(
              intValue, intValue2, intValue10, intValue5, 64, 26)) {
            this.executorService.submit(SpotifyApi::canComputeCountAndCountWithStringString);
            return true;
          } else {
            return false;
          }
        }
      }
    }
  }

  @Override
  public boolean charTyped(CharInput input) {
    BlockSelectionController.getFeatureModuleArray();
    String text2 = input.asString();
    if (text2 != null && !text2.isEmpty()) {
      if (this.primaryEnabled) {
        this.tertiaryString = (this.tertiaryString + text2);
      } else {
        this.string = (this.string + text2);
        this.getString();
      }
      return true;
    } else {
      return super.charTyped(input);
    }
  }

  @Override
  public boolean keyPressed(KeyInput input) {
    BlockSelectionController.getFeatureModuleArray();
    if (input.getKeycode() != 259) {
      if (input.isEscape()) {
        this.client.setScreen(this.screen);
        return true;
      } else {
        return super.keyPressed(input);
      }
    } else {
      if (this.primaryEnabled) {
        if (!this.tertiaryString.isEmpty()) {
          this.tertiaryString = this.tertiaryString.substring(0, this.tertiaryString.length() - 1);
          return true;
        }
      }
      if (!this.string.isEmpty()) {
        this.string = this.string.substring(0, this.string.length() - 1);
        this.getString();
      }
      return true;
    }
  }

  @Override
  public boolean mouseScrolled(
      double mouseX, double mouseY, double horizontalAmount, double verticalAmount) {
    int intValue = this.primaryGetCount() + 10;
    BlockSelectionController.getFeatureModuleArray();
    int count2 = this.getCount();
    if (mouseX >= intValue && mouseX < intValue + 400 && mouseY >= count2) {
      if (mouseY < count2 + this.tertiaryGetCount()) {
        int intValue2 = this.max();
        this.commandSuggestionScroll =
            Math.max(
                0,
                Math.min(
                    intValue2, this.commandSuggestionScroll + (verticalAmount > 0.0 ? -1 : 1)));
        return true;
      }
    }
    return super.mouseScrolled(mouseX, mouseY, horizontalAmount, verticalAmount);
  }

  @Override
  public boolean shouldPause() {
    return false;
  }

  @Override
  public void renderBackground(
      DrawContext drawContext, int intValue, int intValue2, float floatValue) {}

  private int computeCount(int intValue, float floatValue) {
    return Math.max(0, Math.min(255, (int) ((intValue >> 24 & 0xFF) * floatValue))) << 24
        | intValue & 16777215;
  }

  private int computeCount(int intValue, int intValue2) {
    return Math.max(0, Math.min(255, intValue2)) << 24 | intValue & 16777215;
  }

  private float computeAmount(float floatValue) {
    return 1.0F - (float) Math.pow(1.0F - Math.min(1.0F, floatValue), 3.0);
  }

  private boolean canFeatureModuleArray(
      int intValue, int intValue2, int intValue3, int intValue4, int intValue5, int intValue6) {
    BlockSelectionController.getFeatureModuleArray();
    return intValue >= intValue3
        && intValue <= intValue3 + intValue5
        && intValue2 >= intValue4
        && intValue2 <= intValue4 + intValue6;
  }

  static {
    Object value = null;
    primaryString = (String) value;
    secondaryString = "";
  }
}
