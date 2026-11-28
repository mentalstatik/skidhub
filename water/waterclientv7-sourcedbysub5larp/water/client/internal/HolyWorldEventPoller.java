package water.client.internal;

import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

public final class HolyWorldEventPoller {
  public static final HolyWorldEventPoller INSTANCE = new HolyWorldEventPoller();
  private final AtomicReference<HolyWorldEventSnapshot> holyWorldEventSnapshots =
      new AtomicReference<>(
          HolyWorldEventSnapshot.computeHolyWorldEventSnapshot("Нет связи с API HolyWorld"));
  private final AtomicReference<HolyWorldMineSnapshot> holyWorldMineSnapshots =
      new AtomicReference<>(
          HolyWorldMineSnapshot.computeHolyWorldMineSnapshot("Нет связи с API HolyWorld"));
  private ScheduledExecutorService scheduledExecutorService;

  private HolyWorldEventPoller() {}

  public synchronized void resetScheduledExecutorService() {
    HolyWorldMine.ensureInitialized();
    if (this.scheduledExecutorService != null) {
      this.scheduledExecutorService.shutdownNow();
      Object value = null;
      this.scheduledExecutorService = (ScheduledExecutorService) value;
    }
  }

  public synchronized void start() {
    HolyWorldMine.ensureInitialized();
    if (this.scheduledExecutorService == null) {
      this.scheduledExecutorService =
          Executors.newSingleThreadScheduledExecutor(
              runnable -> {
                Thread thread = new Thread(runnable, "waterclient-holyworld-events");
                thread.setDaemon(true);
                return thread;
              });
      this.scheduledExecutorService.scheduleWithFixedDelay(
          this::refresh, 0L, 12L, TimeUnit.SECONDS);
    }
  }

  public HolyWorldEventSnapshot getHolyWorldEventSnapshot() {
    return this.holyWorldEventSnapshots.get();
  }

  private void refresh() {
    try {
      long generatedAt = System.currentTimeMillis();
      var jsonPrimitive = HolyWorldApi.INSTANCE.isJsonPrimitive();
      jsonPrimitive.sort(
          Comparator.<HolyWorldEvent>comparingInt(
                  holyWorldEvent -> {
                    String text = holyWorldEvent.rarity();
                    return -computeHashCode(text);
                  })
              .thenComparingInt(HolyWorldEvent::anarchy));
      this.holyWorldEventSnapshots.set(
          new HolyWorldEventSnapshot(List.copyOf(jsonPrimitive), List.of(), generatedAt, true, ""));
      var mines =
          HolyWorldApi.INSTANCE.isJsonPrimitiveAndJsonObject().stream()
              .filter(
                  holyWorldMine -> {
                    String text2 = holyWorldMine.rarity();
                    return matchesString(text2);
                  })
              .toList();
      this.holyWorldMineSnapshots.set(new HolyWorldMineSnapshot(mines, generatedAt, true, ""));
    } catch (HolyWorldApiException failure) {
      String message = failure.getMessage();
      this.set(message);
    } catch (Exception failure2) {
      String simpleName = failure2.getClass().getSimpleName();
      this.set(simpleName);
    }
  }

  public HolyWorldMineSnapshot getHolyWorldMineSnapshot() {
    return this.holyWorldMineSnapshots.get();
  }

  private static boolean matchesString(String text) {
    HolyWorldMine.ensureInitialized();
    if (text == null) {
      return false;
    }
    String text2 = text.toLowerCase(Locale.ROOT);
    return text2.contains("легендарн")
        || text2.contains("мифическ")
        || text2.contains("эпическ")
        || text2.contains("редк");
  }

  public long computeTimestamp(HolyWorldMine holyWorldMine) {
    HolyWorldMine.ensureInitialized();
    return holyWorldMine.refillAtMs() <= 0L
        ? 0L
        : Math.max(0L, (holyWorldMine.refillAtMs() - System.currentTimeMillis()) / 1000L);
  }

  public int getCount() {
    return 0;
  }

  private static int computeHashCode(String text) {
    HolyWorldMine.ensureInitialized();
    if (text == null) {
      return 0;
    }
    byte byteValue;
    switch (text.toUpperCase(Locale.ROOT)) {
      case "MYTHICAL":
        byteValue = 5;
        break;
      case "LEGENDARY":
        byteValue = 4;
        break;
      case "EPIC":
        byteValue = 3;
        break;
      case "RARE":
        byteValue = 2;
        break;
      case "NORMAL":
        byteValue = 1;
        break;
      default:
        byteValue = 0;
    }
    return byteValue;
  }

  private void set(String error) {
    HolyWorldEventSnapshot holyWorldEventSnapshot = this.holyWorldEventSnapshots.get();
    this.holyWorldEventSnapshots.set(
        new HolyWorldEventSnapshot(
            holyWorldEventSnapshot.current(),
            holyWorldEventSnapshot.nearest(),
            holyWorldEventSnapshot.generatedAt(),
            false,
            error));
    HolyWorldMineSnapshot holyWorldMineSnapshot = this.holyWorldMineSnapshots.get();
    this.holyWorldMineSnapshots.set(
        new HolyWorldMineSnapshot(
            holyWorldMineSnapshot.mines(), holyWorldMineSnapshot.generatedAt(), false, error));
  }
}
