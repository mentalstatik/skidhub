package water.client.internal;

public final class HotbarSlotTracker {
  private int count;
  private int primaryCount;

  public HotbarSlotTracker() {
    this.count = -1;
  }

  public void resetCount() {
    this.count = -1;
    this.primaryCount = 0;
  }

  public void updateCount(int intValue, int count2) {
    intValue &= 511;
    InputSuppression.ensureInitialized();
    int intValue2 = intValue & ~this.primaryCount;
    if (this.count < 0) {
      if ((intValue & 1 << count2) != 0) {
        this.count = count2;
      } else if (intValue != 0) {
        this.count = Integer.numberOfTrailingZeros(intValue);
      }
    } else {
      if ((intValue & 1 << this.count) == 0 && intValue2 != 0) {
        this.count =
            ((intValue2 & 1 << count2) != 0 ? count2 : Integer.numberOfTrailingZeros(intValue2));
      }
    }
    this.primaryCount = intValue;
  }

  public int computeCount(int intValue) {
    InputSuppression.ensureInitialized();
    int intValue2;
    if (this.count >= 0) {
      intValue2 = this.count;
    } else {
      intValue2 = intValue;
    }
    return intValue2;
  }
}
