package water.client.internal;

public class Stopwatch {
  private long updatedAtMillis;

  public Stopwatch() {
    this.resetUpdatedAtMillis();
  }

  public void resetUpdatedAtMillis() {
    this.updatedAtMillis = System.currentTimeMillis();
  }

  public long getUpdatedAtMillis() {
    return this.updatedAtMillis;
  }

  public boolean matchesDistanceWithDistance(double doubleValue) {
    double doubleValue2 = System.currentTimeMillis() - doubleValue;
    return doubleValue2 >= this.updatedAtMillis;
  }

  public boolean matchesDistance(double doubleValue) {
    boolean flag = this.matchesDistanceWithDistance(doubleValue);
    if (flag) {
      this.resetUpdatedAtMillis();
    }
    return flag;
  }

  public Stopwatch computeStopwatch(long longValue) {
    this.updatedAtMillis = (System.currentTimeMillis() - longValue);
    return this;
  }

  public long getTimestamp() {
    long longValue = System.currentTimeMillis();
    return longValue - this.updatedAtMillis;
  }
}
