package water.client.internal;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;

@Environment(EnvType.CLIENT)
public final class RenderProfiler {
  private static final RenderProfiler INSTANCE = new RenderProfiler();
  private final Object object = new Object();
  private long updatedAtNanos = 0L;
  private long waterclient_animationDuration = 0L;
  private int count = 0;
  private int primaryCount = 0;
  private int secondaryCount = 0;
  private int tertiaryCount = 0;

  private RenderProfiler() {}

  public static RenderProfiler getINSTANCE() {
    return INSTANCE;
  }

  public void updateUpdatedAtNanos(int intValue, int intValue2) {
    if (intValue > 0 && intValue2 > 0) {
      long updatedAtNanos2 = System.nanoTime();
      synchronized (this.object) {
        this.updatedAtNanos = updatedAtNanos2;
        this.count = 0;
        this.primaryCount = 0;
      }
    }
  }

  public void updateCount(int intValue) {
    if (intValue < 0) {
      intValue = 0;
    }
    synchronized (this.object) {
      this.count++;
      this.primaryCount += intValue;
    }
  }

  public void resetUpdatedAtNanos() {
    long updatedAtNanos2 = System.nanoTime();
    synchronized (this.object) {
      if (this.updatedAtNanos <= 0L) {
        this.updatedAtNanos = updatedAtNanos2;
        this.waterclient_animationDuration = 0L;
        this.secondaryCount = this.count;
        this.tertiaryCount = this.primaryCount;
        this.count = 0;
        this.primaryCount = 0;
      } else {
        this.waterclient_animationDuration = Math.max(0L, updatedAtNanos2 - this.updatedAtNanos);
        this.secondaryCount = this.count;
        this.tertiaryCount = this.primaryCount;
        this.updatedAtNanos = updatedAtNanos2;
        this.count = 0;
        this.primaryCount = 0;
      }
    }
  }

  public RenderProfiler.FrameStats getFrameStats() {
    synchronized (this.object) {
      return new RenderProfiler.FrameStats(
          this.waterclient_animationDuration, this.secondaryCount, this.tertiaryCount);
    }
  }

  @Environment(EnvType.CLIENT)
  public record FrameStats(long frameDurationNanos, int drawCalls, int triangles) {
    public FrameStats(long frameDurationNanos, int drawCalls, int triangles) {
      frameDurationNanos = Math.max(0L, frameDurationNanos);
      drawCalls = Math.max(0, drawCalls);
      triangles = Math.max(0, triangles);
      this.frameDurationNanos = frameDurationNanos;
      this.drawCalls = drawCalls;
      this.triangles = triangles;
    }

    public double frameTimeMillis() {
      return this.frameDurationNanos / 1000000.0;
    }

    public double framesPerSecond() {
      return this.frameDurationNanos > 0L ? 1.0E9 / this.frameDurationNanos : 0.0;
    }
  }
}
