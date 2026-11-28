package water.client.legacy.module;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.Camera;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.Vec3d;
import water.client.internal.BooleanSetting;
import water.client.internal.ModeValue;
import water.client.internal.OcclusionCuller;
import water.client.legacy.LegacyCategory;
import water.client.legacy.LegacyModule;
import water.client.legacy.LegacyModuleManager;

public final class OptimizationModule extends LegacyModule {
  private static final int[] COUNT_ARRAY = new int[] {0, 12, 8};
  private static final double[] DISTANCE_ARRAY;
  private static final double[] DISTANCE_ARRAYDistanceArray = new double[] {2304.0, 1024.0, 484.0};
  private static final double[] primaryDISTANCE_ARRAY = new double[] {2304.0, 1296.0, 576.0};
  private static OptimizationModule INSTANCE;
  private final ModeValue modeSetting =
      this.getRunnable(
          new ModeValue(
              "Режим", "Агрессивность оптимизации.", "Средний", "Низкий", "Средний", "Ультра"));
  private final BooleanSetting entityCullingSetting =
      this.getRunnable(
          new BooleanSetting(
              "Куллинг сущностей", "Не рендерить сущностей, полностью скрытых за блоками.", true));
  private final BooleanSetting limitRenderDistanceSetting;

  public static int isEnabled(int intValue) {
    if (isEnabledForINSTANCE()) {
      OptimizationModule optimizationModule = INSTANCE;
      if (optimizationModule.limitRenderDistanceSetting.getValue()) {
        OptimizationModule optimizationModule2 = INSTANCE;
        int intValue2 = COUNT_ARRAY[optimizationModule2.is()];
        return intValue2 > 0 ? Math.min(intValue, intValue2) : intValue;
      }
    }
    return intValue;
  }

  public OptimizationModule() {
    super(
        "Optimization",
        "Поднимает FPS: куллинг сущностей, частиц и тайлов, дистанция, облака.",
        LegacyCategory.UTILS);
    BooleanSetting booleanSetting =
        new BooleanSetting(
            "Ограничение прорисовки", "Средний — до 12 чанков, Ультра — до 8.", true);
    this.limitRenderDistanceSetting =
        this.getRunnable(
            booleanSetting.withVisibility(
                () -> {
                  return this.is() >= 1;
                }));
    INSTANCE = this;
  }

  public static OptimizationModule isInstance() {
    return LegacyModuleManager.getINSTANCE().isInstance(OptimizationModule.class);
  }

  private static boolean isEnabledForINSTANCE() {
    return INSTANCE != null && INSTANCE.isEnabled();
  }

  public static boolean isEnabled(double doubleValue) {
    if (isEnabledForINSTANCE()) {
      OptimizationModule optimizationModule = INSTANCE;
      if (!(doubleValue <= primaryDISTANCE_ARRAY[optimizationModule.is()])) {
        return false;
      }
    }
    return true;
  }

  public static boolean isEnabled(double doubleValue, double doubleValue2, double doubleValue3) {
    if (!isEnabledForINSTANCE()) {
      return true;
    }
    MinecraftClient instance = MinecraftClient.getInstance();
    if (instance.gameRenderer == null) {
      return true;
    }
    Camera camera = instance.gameRenderer.getCamera();
    if (camera == null) {
      return true;
    }
    Vec3d cameraPos = camera.getCameraPos();
    double doubleValue4 = doubleValue - cameraPos.x;
    double doubleValue5 = doubleValue2 - cameraPos.y;
    double doubleValue6 = doubleValue3 - cameraPos.z;
    OptimizationModule optimizationModule = INSTANCE;
    return (doubleValue4 * doubleValue4 + doubleValue5 * doubleValue5 + doubleValue6 * doubleValue6)
        <= DISTANCE_ARRAYDistanceArray[optimizationModule.is()];
  }

  public static double isEnabledForINSTANCE(double doubleValue) {
    double doubleValue2;
    if (isEnabledForINSTANCE()) {
      OptimizationModule optimizationModule = INSTANCE;
      doubleValue2 = doubleValue * DISTANCE_ARRAY[optimizationModule.is()];
    } else {
      doubleValue2 = doubleValue;
    }
    return doubleValue2;
  }

  public static boolean isEnabledAndEnabledForINSTANCE() {
    if (isEnabledForINSTANCE()) {
      OptimizationModule optimizationModule = INSTANCE;
      if (optimizationModule.is() >= 1) {
        return true;
      }
    }
    return false;
  }

  public static boolean isEnabled(
      boolean flag, Entity entity, double doubleValue, double doubleValue2, double doubleValue3) {
    if (flag && isEnabledForINSTANCE()) {
      OptimizationModule optimizationModule = INSTANCE;
      if (optimizationModule.entityCullingSetting.getValue()) {
        OptimizationModule optimizationModule2 = INSTANCE;
        return OcclusionCuller.canId(
            entity, doubleValue, doubleValue2, doubleValue3, optimizationModule2.is());
      }
    }
    return flag;
  }

  public static boolean isEnabled(boolean flag) {
    if (isEnabledForINSTANCE()) {
      OptimizationModule optimizationModule = INSTANCE;
      if (optimizationModule.is() >= 1) {
        return false;
      }
    }
    return flag;
  }

  public static boolean isEnabledAndIs() {
    if (isEnabledForINSTANCE()) {
      OptimizationModule optimizationModule = INSTANCE;
      if (optimizationModule.is() == 2) {
        return true;
      }
    }
    return false;
  }

  private int is() {
    int intValue;
    if (this.modeSetting.is("Ультра")) {
      intValue = 2;
    } else {
      intValue = this.modeSetting.is("Средний") ? 1 : 0;
    }
    return intValue;
  }

  static {
    double[] doubleValues;
    double[] DISTANCE_ARRAY2 = doubleValues = new double[3];
    doubleValues[0] = 1.0;
    DISTANCE_ARRAY2[1] = 0.8;
    DISTANCE_ARRAY2[2] = 0.6;
    DISTANCE_ARRAY = DISTANCE_ARRAY2;
  }

  public static void ensureInitialized() {}
}
