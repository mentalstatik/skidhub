package water.client.module.features;

import java.util.Map;
import java.util.Map.Entry;
import java.util.concurrent.ConcurrentHashMap;
import net.minecraft.util.math.BlockPos;
import water.client.internal.ModeSetting;
import water.client.internal.SettingValue;
import water.client.module.FeatureCategory;
import water.client.module.FeatureModule;

public final class BreakAnimationsModule extends FeatureModule {
  public static BreakAnimationsModule INSTANCE;
  private final ModeSetting modeSetting =
      new ModeSetting("Mode", "Smooth", "Smooth", "Pulse", "Instant");
  private final SettingValue<Float> speedSetting = new SettingValue<>("Speed", 1.4F, 0.2F, 4.0F);
  private final SettingValue<Boolean> autoCleanupSetting = new SettingValue<>("Auto Cleanup", true);
  private final Map<Long, BreakAnimationsModule.BreakState> breakStatesByLong =
      new ConcurrentHashMap<>();

  private static final long j = 2500L;

  public BreakAnimationsModule() {
    super("Break Animations", FeatureCategory.RENDER);
    this.addSetting(this.modeSetting);
    this.addSetting(this.speedSetting);
    this.addSetting(this.autoCleanupSetting);
    INSTANCE = this;
  }

  @Override
  public void onDisable() {
    this.breakStatesByLong.clear();
  }

  @Override
  public void onTick() {
    if (this.autoCleanupSetting.getValue()) {
      long longValue = System.currentTimeMillis();
      var iterator = this.breakStatesByLong.entrySet().iterator();
      while (iterator.hasNext()) {
        BreakAnimationsModule.BreakState breakState =
            (BreakAnimationsModule.BreakState) ((Entry) iterator.next()).getValue();
        if (longValue - breakState.updatedAtMillis > j || breakState.count < 0) {
          iterator.remove();
        }
      }
    }
  }

  public static int transform(BlockPos blockPos, int count2) {
    BreakAnimationsModule breakAnimationsModule = INSTANCE;
    if (breakAnimationsModule == null || !breakAnimationsModule.isEnabled() || blockPos == null) {
      return count2;
    }
    if (breakAnimationsModule.modeSetting.equalsIgnoreCase("Instant")) {
      return count2;
    }
    if (count2 < 0) {
      breakAnimationsModule.breakStatesByLong.remove(blockPos.asLong());
      return count2;
    }
    long updatedAtMillis2 = System.currentTimeMillis();
    BreakAnimationsModule.BreakState ifAbsent =
        breakAnimationsModule.breakStatesByLong.computeIfAbsent(
            blockPos.asLong(),
            longValue -> new BreakAnimationsModule.BreakState(count2, updatedAtMillis2));
    ifAbsent.count = count2;
    ifAbsent.updatedAtMillis = updatedAtMillis2;
    float floatValue2 =
        Math.max(
            0.0F,
            Math.min(
                0.25F, (float) (updatedAtMillis2 - ifAbsent.updatedAtMillisTimestamp) / 1000.0F));
    ifAbsent.updatedAtMillisTimestamp = updatedAtMillis2;
    if (breakAnimationsModule.modeSetting.equalsIgnoreCase("Pulse")) {
      float floatValue3 = (float) ((Math.sin(updatedAtMillis2 / 85.0) + 1.0) * 0.5);
      int intValue = Math.round(count2 + floatValue3 * 2.0F - 1.0F);
      return max(intValue);
    }
    float floatValue4 =
        1.0F
            - (float) Math.exp(-9.0F * breakAnimationsModule.speedSetting.getValue() * floatValue2);
    ifAbsent.floatValue = ifAbsent.floatValue + (count2 - ifAbsent.floatValue) * floatValue4;
    if (count2 > ifAbsent.floatValue && count2 - ifAbsent.floatValue < 0.15F) {
      ifAbsent.floatValue = count2;
    }
    int intValue2 = Math.round(ifAbsent.floatValue);
    return max(intValue2);
  }

  private static int max(int intValue) {
    return Math.max(0, Math.min(10, intValue));
  }

  private static final class BreakState {
    float floatValue;
    int count;
    long updatedAtMillis;
    long updatedAtMillisTimestamp;

    BreakState(int floatValue2, long updatedAtMillis2) {
      this.floatValue = floatValue2;
      this.count = floatValue2;
      this.updatedAtMillis = updatedAtMillis2;
      this.updatedAtMillisTimestamp = updatedAtMillis2;
    }
  }
}
