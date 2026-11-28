package water.client.internal;

import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.client.particle.ParticleManager;
import net.minecraft.client.world.ClientWorld;
import water.client.module.FeatureCategory;
import water.client.module.FeatureModule;

public final class FpsFixModule extends FeatureModule {
  private static FpsFixModule INSTANCE;
  private int count = 986;
  private int primaryCount = 986;
  private long timestamp;
  private long primaryTimestamp;
  private ParticleManager particleManager;
  private ClientWorld clientWorld;
  private static final String elementCodec = "FPS Fix";

  public FpsFixModule() {
    super(elementCodec, FeatureCategory.RENDER);
    INSTANCE = this;
  }

  public static boolean isEnabledForINSTANCE() {
    return INSTANCE != null && INSTANCE.isEnabled();
  }

  public static int isEnabled(int intValue) {
    if (!isEnabledForINSTANCE()) {
      return intValue;
    }
    long longValue = System.nanoTime();
    if (longValue >= INSTANCE.timestamp) {
      ThreadLocalRandom threadLocalRandom = ThreadLocalRandom.current();
      if (longValue >= INSTANCE.primaryTimestamp) {
        INSTANCE.primaryCount =
            threadLocalRandom.nextInt(8) == 0
                ? threadLocalRandom.nextInt(730, 891)
                : threadLocalRandom.nextInt(950, 1041);
        INSTANCE.primaryTimestamp = longValue + threadLocalRandom.nextLong(900L, 2401L) * 1000000L;
      }
      int intValue2 =
          (int) Math.round((INSTANCE.primaryCount - INSTANCE.count) * 0.3)
              + threadLocalRandom.nextInt(-9, 10);
      INSTANCE.count = Math.clamp(INSTANCE.count + intValue2, 720, 1060);
      INSTANCE.timestamp = longValue + threadLocalRandom.nextLong(180L, 351L) * 1000000L;
    }
    return INSTANCE.count;
  }

  @Override
  public void onEnable() {
    this.count = 986;
    this.primaryCount = 986;
    long longValue = System.nanoTime();
    this.timestamp = longValue + 300000000L;
    this.primaryTimestamp = longValue + 1000000000L;
    this.clearParticles();
  }

  @Override
  public void onDisable() {
    this.particleManager = null;
    this.clientWorld = null;
  }

  @Override
  public void onTick() {
    if (this.particleManager != instance.particleManager || this.clientWorld != instance.world) {
      this.clearParticles();
    }
  }

  private void clearParticles() {
    this.particleManager = instance.particleManager;
    this.clientWorld = instance.world;
    if (this.particleManager != null) {
      this.particleManager.clearParticles();
    }
  }
}
