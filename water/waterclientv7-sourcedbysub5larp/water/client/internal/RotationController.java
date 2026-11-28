package water.client.internal;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;

@Environment(EnvType.CLIENT)
public class RotationController {
  private long startTime;
  public long updatedAtMillis = System.currentTimeMillis();

  public void resetUpdatedAtMillis() {
    this.updatedAtMillis = System.currentTimeMillis();
  }

  public boolean matchesTimestamp(long longValue) {
    AlternateMathUtils.ensureInitialized();
    return System.currentTimeMillis() - this.updatedAtMillis > longValue;
  }

  public void updateUpdatedAtMillis(long longValue) {
    this.updatedAtMillis = System.currentTimeMillis() + longValue;
  }

  public void setUpdatedAtMillis(long updatedAtMillis2) {
    this.updatedAtMillis = updatedAtMillis2;
  }

  public boolean matchesDistanceWithDistance(double doubleValue) {
    AlternateMathUtils.ensureInitialized();
    double doubleValue2 = System.currentTimeMillis() - doubleValue;
    return doubleValue2 >= this.startTime;
  }

  public boolean matchesDistance(double doubleValue) {
    AlternateMathUtils.ensureInitialized();
    boolean flag = this.matchesDistanceWithDistance(doubleValue);
    if (flag) {
      this.resetUpdatedAtMillis();
    }
    return flag;
  }

  public long getTimestamp() {
    long longValue = System.currentTimeMillis();
    return longValue - this.startTime;
  }

  public void updateStartTime(long longValue) {
    this.startTime = (System.currentTimeMillis() - longValue);
  }

  public long getTimestampAndCurrentTimeMillis() {
    return System.currentTimeMillis() - this.updatedAtMillis;
  }

  public boolean matchesState() {
    AlternateMathUtils.ensureInitialized();
    return System.currentTimeMillis() - this.updatedAtMillis <= 0L;
  }

  public boolean matchesTimestampWithTimestamp(long longValue) {
    AlternateMathUtils.ensureInitialized();
    return System.currentTimeMillis() - this.updatedAtMillis > longValue;
  }

  public boolean matchesStateAndCurrentTimeMillis() {
    AlternateMathUtils.ensureInitialized();
    return this.updatedAtMillis < System.currentTimeMillis();
  }

  public boolean canResetUpdatedAtMillis(long longValue, boolean flag) {
    AlternateMathUtils.ensureInitialized();
    if (System.currentTimeMillis() - this.updatedAtMillis > longValue) {
      if (flag) {
        this.resetUpdatedAtMillis();
      }
      return true;
    } else {
      return false;
    }
  }

  public boolean canTimestamp(double doubleValue) {
    AlternateMathUtils.ensureInitialized();
    return this.getTimestampForRotationController() >= doubleValue;
  }

  public long getTimestampForRotationController() {
    return System.currentTimeMillis() - this.updatedAtMillis;
  }

  public long computeTimestamp(int intValue) {
    return System.currentTimeMillis() + intValue;
  }

  public long getUpdatedAtMillis() {
    return this.updatedAtMillis;
  }

  public void resetUpdatedAtMillisAndCurrentTimeMillis() {
    this.updatedAtMillis = System.currentTimeMillis();
  }

  public boolean matchesTimestampAndCurrentTimeMillis(long longValue) {
    AlternateMathUtils.ensureInitialized();
    return System.currentTimeMillis() - this.updatedAtMillis >= longValue;
  }

  public boolean canResetUpdatedAtMillis(long longValue) {
    AlternateMathUtils.ensureInitialized();
    if (System.currentTimeMillis() - this.updatedAtMillis >= longValue) {
      this.resetUpdatedAtMillis();
      return true;
    } else {
      return false;
    }
  }

  public boolean matchesTimestampForRotationController(long longValue) {
    AlternateMathUtils.ensureInitialized();
    return System.currentTimeMillis() - this.updatedAtMillis >= longValue;
  }

  public long getStartTime() {
    return this.startTime;
  }

  @Environment(EnvType.CLIENT)
  public static class AimTimer {
    public long startTime;
    public long mc = System.currentTimeMillis();

    public void resetMc() {
      this.mc = System.currentTimeMillis();
    }

    public long getTimestamp() {
      return System.currentTimeMillis() - this.mc;
    }

    public boolean matchesTimestamp(long longValue) {
      AlternateMathUtils.ensureInitialized();
      return System.currentTimeMillis() - this.mc > longValue;
    }

    public boolean matchesAmount(float floatValue) {
      AlternateMathUtils.ensureInitialized();
      long longValue = (long) (floatValue * 1000.0F);
      return System.currentTimeMillis() - this.mc > longValue;
    }

    public boolean matchesDistance(double doubleValue) {
      AlternateMathUtils.ensureInitialized();
      return System.currentTimeMillis() - doubleValue >= this.startTime;
    }

    public boolean canTimestamp(long longValue, boolean flag) {
      AlternateMathUtils.ensureInitialized();
      boolean flag2 = this.getTimestamp() >= longValue;
      if (flag2 && flag) {
        this.resetMc();
      }
      return flag2;
    }

    private long currentTimeMillis() {
      return System.currentTimeMillis();
    }

    public long getTimestampAndCurrentTimeMillis() {
      return this.currentTimeMillis() - this.mc;
    }

    public void setStartTime(long startTime2) {
      this.startTime = startTime2;
    }

    public void setMc(long mc2) {
      this.mc = mc2;
    }
  }

  @Environment(EnvType.CLIENT)
  public static class AttackTimer {
    private long lastMS;

    private AttackTimer() {
      this.resetLastMS();
    }

    public static RotationController.AttackTimer getAttackTimer() {
      return new RotationController.AttackTimer();
    }

    public void resetLastMS() {
      this.lastMS = System.currentTimeMillis();
    }

    public long getTimestamp() {
      long longValue = System.currentTimeMillis();
      return longValue - this.lastMS;
    }

    public boolean canTimestamp(long longValue) {
      AlternateMathUtils.ensureInitialized();
      return this.getTimestamp() >= longValue;
    }

    public boolean canTimestamp(long longValue, boolean flag) {
      AlternateMathUtils.ensureInitialized();
      boolean flag2 = this.getTimestamp() >= longValue;
      if (flag2 && flag) {
        this.resetLastMS();
      }
      return flag2;
    }

    public boolean canTimestamp(double doubleValue) {
      AlternateMathUtils.ensureInitialized();
      return this.getTimestamp() >= doubleValue;
    }

    public boolean canTimestampWithTimestamp(long longValue) {
      AlternateMathUtils.ensureInitialized();
      boolean flag = this.getTimestamp() - longValue >= 0L;
      if (flag) {
        this.resetLastMS();
      }
      return flag;
    }

    public void setLastMS(long lastMS2) {
      this.lastMS = lastMS2;
    }
  }
}
