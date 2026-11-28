package water.client.internal;

public final class FreezeProfiler {
  private static volatile long updatedAtNanos;
  private static volatile Thread thread;
  private static volatile boolean enabled = false;

  private FreezeProfiler() {}

  public static void startWatchdogAndNanoTime() {
    updatedAtNanos = System.nanoTime();
    if (thread == null) {
      thread = Thread.currentThread();
    }
    if (!enabled) {
      enabled = true;
      startWatchdog();
    }
  }

  private static void startWatchdog() {
    Thread thread2 =
        new Thread(
            () -> {
              long longValue = -1L;
              while (true) {
                try {
                  Thread.sleep(100L);
                } catch (InterruptedException failure) {
                  return;
                }
                Thread thread3 = thread;
                if (thread3 != null) {
                  long longValue2 = (System.nanoTime() - updatedAtNanos) / 1000000L;
                  if (longValue2 > 400L) {
                    StackTraceElement[] stackTrace = thread3.getStackTrace();
                    StringBuilder builder = new StringBuilder();
                    builder
                        .append("[FREEZE-PROF] render thread stuck ~")
                        .append(longValue2)
                        .append("ms:\n");
                    int intValue = Math.min(stackTrace.length, 20);
                    for (int index = 0; index < intValue; index++) {
                      builder.append("    at ").append(stackTrace[index]).append('\n');
                    }
                    ClientLog.logger.warn(builder.toString());
                    longValue = longValue2;
                  } else if (longValue > 0L) {
                    ClientLog.logger.warn("[FREEZE-PROF] recovered after ~{}ms freeze", longValue);
                    longValue = -1L;
                  }
                }
              }
            },
            "waterclient-freeze-profiler");
    thread2.setDaemon(true);
    thread2.start();
  }

  static {
    updatedAtNanos = System.nanoTime();
  }
}
