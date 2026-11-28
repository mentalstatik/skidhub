package water.client.internal;

import java.util.List;

public final class LyricCursor {
  private long timestamp;
  private int count;

  public LyricCursor() {
    this.timestamp = -1L;
    this.count = -1;
  }

  public void resetTimestamp() {
    this.timestamp = -1L;
    this.count = -1;
  }

  public int computeCount(List<LyricLine> list, long longValue) {
    if (this.timestamp >= 0L) {
      if (longValue < this.timestamp) {
        if (this.timestamp - longValue <= 1500L) {
          longValue = this.timestamp;
        }
      }
    }
    int intValue = 0;
    int size = list.size();
    while (intValue < size) {
      int intValue2 = intValue + size >>> 1;
      if (list.get(intValue2).timestampMs() <= longValue) {
        intValue = intValue2 + 1;
      } else {
        size = intValue2;
      }
    }
    this.count = (intValue - 1);
    this.timestamp = longValue;
    return this.count;
  }
}
