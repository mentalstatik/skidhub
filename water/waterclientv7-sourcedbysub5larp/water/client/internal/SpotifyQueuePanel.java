package water.client.internal;

import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.OpenOption;
import java.nio.file.Path;
import java.nio.file.attribute.FileAttribute;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicBoolean;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.gui.DrawContext;
import water.client.module.features.MusicHUDModule;
import water.client.module.features.WaterModule;

public final class SpotifyQueuePanel {
  public static int x1 = 10;
  public static int y1 = 200;
  public static boolean enabled = true;
  private static boolean primaryEnabled = false;
  private static double distance = 0.0;
  private static double primaryDistance = 0.0;
  private static final List<String[]> STRINGS = new ArrayList<>();
  private static volatile String msdfFont;
  private static volatile String msdfFontString;
  private static volatile int count = 0;
  private static int commandSuggestionScroll = 0;
  private static final ExecutorService EXECUTOR_SERVICE =
      Executors.newSingleThreadExecutor(
          runnable -> {
            Thread thread = new Thread(runnable, "spotify-queue");
            thread.setDaemon(true);
            return thread;
          });
  private static final AtomicBoolean ATOMIC_BOOLEAN = new AtomicBoolean(false);
  private static volatile long updatedAtMillis = 0L;

  private static void getPath() {
    if (ATOMIC_BOOLEAN.compareAndSet(false, true)) {
      getPathForSTRINGS();
    }
  }

  public static void applySpotifyQueuePanel(String msdfFont2, String msdfFont3) {
    HudMarkers.ensureInitialized();
    getPath();
    if (msdfFont3 != null && !msdfFont3.isEmpty()) {
      if (!msdfFont3.equals(msdfFont) || !msdfFont2.equals(msdfFontString)) {
        msdfFont = msdfFont3;
        msdfFontString = msdfFont2;
        synchronized (STRINGS) {
          boolean flag = false;
          for (int index = 0; index < STRINGS.size(); index++) {
            if (STRINGS.get(index)[1].equals(msdfFont3)
                && STRINGS.get(index)[0].equals(msdfFont2)) {
              count = index;
              flag = true;
              break;
            }
          }
          if (!flag) {
            STRINGS.add(new String[] {msdfFont2, msdfFont3});
            count = (STRINGS.size() - 1);
            if (STRINGS.size() > 300) {
              int intValue = STRINGS.size() - 300;
              for (int index2 = 0; index2 < intValue; index2++) {
                STRINGS.remove(0);
              }
              count = Math.max(0, count - intValue);
              commandSuggestionScroll = Math.max(0, commandSuggestionScroll - intValue);
            }
            EXECUTOR_SERVICE.submit(SpotifyQueuePanel::write);
          }
        }
        resetCommandSuggestionScroll();
      }
    }
  }

  private static void resetCommandSuggestionScroll() {
    HudMarkers.ensureInitialized();
    if (count < commandSuggestionScroll) {
      commandSuggestionScroll = Math.max(0, count);
    } else if (count >= commandSuggestionScroll + 12) {
      commandSuggestionScroll = (count - 12 + 1);
    }
  }

  private static int max() {
    synchronized (STRINGS) {
      return Math.max(0, STRINGS.size() - 12);
    }
  }

  public static void drawText(DrawContext drawContext, double doubleValue, double doubleValue2) {
    HudMarkers.ensureInitialized();
    if (enabled) {
      getPath();
      MinecraftClient instance = MinecraftClient.getInstance();
      if (instance != null) {
        TextRenderer textRenderer = instance.textRenderer;
        int alpha = WaterModule.getAlpha();
        int intValue = alpha & 16777215;
        ArrayList arrayList;
        synchronized (STRINGS) {
          arrayList = new ArrayList<>(STRINGS);
        }
        int intValue2 = Math.max(1, Math.min(12, arrayList.size()));
        float floatValue = x1;
        float floatValue2 = y1;
        float floatValue3 = (18 + intValue2 * 13 + 2);
        Immediate2D.drawRoundedRect(
            drawContext, floatValue, floatValue2, 220.0F, floatValue3, 8.0F, -871556572);
        floatValue = x1;
        floatValue2 = y1;
        float floatValue6 = (18 + intValue2 * 13 + 2);
        Immediate2D.drawOutline(
            drawContext,
            floatValue,
            floatValue2,
            220.0F,
            floatValue6,
            8.0F,
            1.0F,
            (1073741824 | intValue));
        drawContext.fill(x1 + 1, y1 + 1, x1 + 220 - 1, y1 + 2, 369098751);
        drawContext.fill(x1, y1, x1 + 220, y1 + 18, 587202559);
        drawContext.fill(x1, y1 + 3, x1 + 3, y1 + 18 - 3, 0xFF000000 | intValue);
        String text =
            "QUEUE  " + (arrayList.isEmpty() ? "play a song" : arrayList.size() + " songs");
        drawContext.drawText(textRenderer, text, x1 + 5 + 5, y1 + 9 - 4, -1117449, false);
        if (arrayList.isEmpty()) {
          drawContext.drawText(
              textRenderer, "Play a song to start", x1 + 5, y1 + 18 + 4, 1442840575, false);
        } else {
          int intValue3 = Math.min(commandSuggestionScroll + 12, arrayList.size());
          for (int index = commandSuggestionScroll; index < intValue3; index++) {
            String[] textArray = (String[]) arrayList.get(index);
            int y12 = y1 + 18 + (index - commandSuggestionScroll) * 13;
            boolean flag = textArray[1].equals(msdfFont) && textArray[0].equals(msdfFontString);
            boolean flag2 =
                doubleValue >= x1
                    && doubleValue < x1 + 220
                    && doubleValue2 >= y12
                    && doubleValue2 < y12 + 13;
            boolean flag3 = index < count;
            if (flag) {
              drawContext.fill(x1, y12, x1 + 220, y12 + 13, 620756992 | intValue);
              drawContext.fill(x1, y12, x1 + 3, y12 + 13, 0xFF000000 | intValue);
            } else if (flag2) {
              drawContext.fill(x1, y12, x1 + 220, y12 + 13, 369098751);
            }
            String text2 = (textArray[0].isEmpty() ? "" : textArray[0] + " - ") + textArray[1];
            String text3 = textRenderer.trimToWidth(text2, 210 - (flag ? 6 : 2));
            drawContext.drawText(
                textRenderer,
                text3,
                x1 + 5 + (flag ? 5 : 2),
                y12 + 6 - 4,
                (flag ? 0xFF000000 | intValue : (flag3 ? -10456960 : -5588020)),
                false);
          }
          if (arrayList.size() > 12) {
            int x12 = x1 + 220 - 3;
            int y13 = y1 + 18;
            int intValue4 = intValue2 * 13;
            float floatValue9 = Math.max(16.0F, intValue4 * (12.0F / arrayList.size()));
            float floatValue10 =
                y13
                    + (intValue4 - floatValue9)
                        * ((float) commandSuggestionScroll / Math.max(1, max()));
            drawContext.fill(x12, y13, x12 + 3, y13 + intValue4, 369098751);
            drawContext.fill(
                x12,
                (int) floatValue10,
                x12 + 3,
                (int) (floatValue10 + floatValue9),
                -2147483648 | intValue);
          }
        }
      }
    }
  }

  public static boolean canUpdateUpdatedAtMillis(
      double doubleValue, double doubleValue2, int intValue) {
    HudMarkers.ensureInitialized();
    if (!enabled) {
      return false;
    }
    ArrayList arrayList;
    synchronized (STRINGS) {
      arrayList = new ArrayList<>(STRINGS);
    }
    int intValue2 = Math.max(1, Math.min(12, arrayList.size()));
    if (doubleValue < x1
        || doubleValue > x1 + 220
        || doubleValue2 < y1
        || doubleValue2 > y1 + (18 + intValue2 * 13 + 2)) {
      return false;
    }
    if (doubleValue2 < y1 + 18) {
      if (intValue == 0) {
        primaryEnabled = true;
        distance = (doubleValue - x1);
        primaryDistance = (doubleValue2 - y1);
      }
      return true;
    } else {
      if (intValue == 0 && doubleValue2 < y1 + 18 + intValue2 * 13) {
        int intValue3 = ((int) doubleValue2 - y1 - 18) / 13 + commandSuggestionScroll;
        if (intValue3 >= 0 && intValue3 < arrayList.size()) {
          String text = ((String[]) arrayList.get(intValue3))[0];
          String text2 = ((String[]) arrayList.get(intValue3))[1];
          String text3 = text;
          text = text2;
          start(text3, text2, intValue3);
          return true;
        }
      }
      return true;
    }
  }

  public static boolean canWindow(double doubleValue, double doubleValue2) {
    HudMarkers.ensureInitialized();
    if (!primaryEnabled) {
      return false;
    }
    x1 = (int) (doubleValue - distance);
    y1 = (int) (doubleValue2 - primaryDistance);
    MinecraftClient instance = MinecraftClient.getInstance();
    if (instance != null) {
      x1 = Math.max(0, Math.min(instance.getWindow().getScaledWidth() - 220, x1));
      y1 = Math.max(0, Math.min(instance.getWindow().getScaledHeight() - 50, y1));
    }
    return true;
  }

  public static void resetPrimaryEnabled() {
    primaryEnabled = false;
  }

  public static boolean isPrimaryEnabled() {
    return primaryEnabled;
  }

  public static boolean matchesDistance(
      double doubleValue, double doubleValue2, double doubleValue3) {
    HudMarkers.ensureInitialized();
    if (!enabled) {
      return false;
    }
    ArrayList arrayList;
    synchronized (STRINGS) {
      arrayList = new ArrayList<>(STRINGS);
    }
    int intValue = Math.max(1, Math.min(12, arrayList.size()));
    if (!(doubleValue < x1)
        && !(doubleValue > x1 + 220)
        && !(doubleValue2 < y1)
        && !(doubleValue2 > y1 + (18 + intValue * 13 + 2))) {
      commandSuggestionScroll =
          Math.max(0, Math.min(max(), commandSuggestionScroll + (doubleValue3 > 0.0 ? -1 : 1)));
      return true;
    } else {
      return false;
    }
  }

  private static void start(String text, String text2, int intValue) {
    HudMarkers.ensureInitialized();
    if (!text2.equals(msdfFont) || !text.equals(msdfFontString)) {
      long updatedAtMillis2 = System.currentTimeMillis();
      if (updatedAtMillis2 - updatedAtMillis >= 500L) {
        updatedAtMillis = updatedAtMillis2;
        int intValue2 = intValue - count;
        if (intValue2 != 0) {
          MusicHUDModule.start(intValue2 > 0 ? "next" : "prev");
        }
      }
    }
  }

  private static Path getPathForRunDirectory() {
    HudMarkers.ensureInitialized();
    MinecraftClient instance = MinecraftClient.getInstance();
    return instance != null && instance.runDirectory != null
        ? instance.runDirectory.toPath().resolve("water_spotify_history.txt")
        : null;
  }

  private static void getPathForSTRINGS() {
    HudMarkers.ensureInitialized();
    try {
      Path path = getPathForRunDirectory();
      if (path != null) {
        LinkOption[] linkOptionArray = new LinkOption[0];
        if (Files.isRegularFile(path, linkOptionArray)) {
          Charset UTF_8 = StandardCharsets.UTF_8;
          var allLines = Files.readAllLines(path, UTF_8);
          synchronized (STRINGS) {
            STRINGS.clear();
            for (String text : (java.lang.Iterable<String>) (java.lang.Iterable<?>) allLines) {
              if (text != null && !text.isBlank()) {
                int intValue = text.indexOf(9);
                if (intValue >= 0) {
                  String text2 = text.substring(0, intValue);
                  String text3 = text.substring(intValue + 1);
                  if (!text3.isEmpty()) {
                    STRINGS.add(new String[] {text2, text3});
                  }
                }
              }
            }
            if (STRINGS.size() > 300) {
              int intValue2 = STRINGS.size() - 300;
              for (int index = 0; index < intValue2; index++) {
                STRINGS.remove(0);
              }
            }
            return;
          }
        }
      }
    } catch (Exception failure) {
    }
  }

  private static void write() {
    HudMarkers.ensureInitialized();
    try {
      Path path = getPathForRunDirectory();
      if (path == null) {
        return;
      }
      ArrayList arrayList;
      synchronized (STRINGS) {
        arrayList = new ArrayList<>(STRINGS);
      }
      Path parent = path.getParent();
      FileAttribute[] fileAttributeArray = new FileAttribute[0];
      Files.createDirectories(parent, fileAttributeArray);
      Charset UTF_8 = StandardCharsets.UTF_8;
      OpenOption[] openOptionArray = new OpenOption[0];
      try (BufferedWriter bufferedWriter = Files.newBufferedWriter(path, UTF_8, openOptionArray)) {
        for (String[] textArray :
            (java.lang.Iterable<String[]>) (java.lang.Iterable<?>) arrayList) {
          String text = textArray[0];
          String text2 = computeString(text);
          String text3 = textArray[1];
          String text4 = computeString(text3);
          bufferedWriter.write(text2);
          bufferedWriter.write(9);
          bufferedWriter.write(text4);
          bufferedWriter.newLine();
        }
      }
    } catch (IOException failure) {
    }
  }

  private static String computeString(String text) {
    HudMarkers.ensureInitialized();
    return text == null ? "" : text.replace('\t', ' ').replace('\n', ' ').replace('\r', ' ');
  }

  static {
    msdfFont = "";
    msdfFontString = "";
  }
}
