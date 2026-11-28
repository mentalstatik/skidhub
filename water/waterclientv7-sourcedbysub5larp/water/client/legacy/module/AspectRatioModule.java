package water.client.legacy.module;

import net.minecraft.client.MinecraftClient;
import org.joml.Matrix4f;
import org.joml.Matrix4fc;
import water.client.internal.NumberValue;
import water.client.legacy.LegacyCategory;
import water.client.legacy.LegacyModule;

public class AspectRatioModule extends LegacyModule {
  private static AspectRatioModule INSTANCE;
  private final NumberValue ratioSetting =
      this.getRunnable(
          new NumberValue(
              "Соотношение", "Настройка значения соотношения сторон.", 1.0, 0.1, 2.0, 0.01));

  public AspectRatioModule() {
    super("Aspect Ratio", "Изменяет соотношение сторон проекции мира.", LegacyCategory.VISUALS);
    INSTANCE = this;
  }

  public static void getWindow(Matrix4f matrix4f) {
    AspectRatioModule aspectRatioModule = INSTANCE;
    if (aspectRatioModule != null && aspectRatioModule.isEnabled()) {
      MinecraftClient instance = MinecraftClient.getInstance();
      if (instance != null && instance.getWindow() != null) {
        float framebufferWidth = instance.getWindow().getFramebufferWidth();
        float framebufferHeight = instance.getWindow().getFramebufferHeight();
        if (!(framebufferWidth <= 0.0F) && !(framebufferHeight <= 0.0F)) {
          float floatValue = isEnabled(framebufferWidth, framebufferHeight);
          float floatValue2 = framebufferWidth / framebufferHeight;
          float floatValue3 = floatValue / framebufferHeight;
          if (Float.isFinite(floatValue2)
              && Float.isFinite(floatValue3)
              && !(floatValue3 <= 0.0F)) {
            matrix4f.m00(matrix4f.m00() * (floatValue2 / floatValue3));
          }
        }
      }
    }
  }

  public static AspectRatioModule getINSTANCEForINSTANCE() {
    return INSTANCE;
  }

  public static Matrix4f getWindow(Matrix4fc mat) {
    Matrix4f matrix4f = new Matrix4f(mat);
    getWindow(matrix4f);
    return matrix4f;
  }

  public static float isEnabled(float floatValue, float floatValue2) {
    AspectRatioModule aspectRatioModule = INSTANCE;
    if (aspectRatioModule != null && aspectRatioModule.isEnabled() && !(floatValue2 <= 0.0F)) {
      return floatValue2 * aspectRatioModule.ratioSetting.getFloat();
    } else {
      return floatValue;
    }
  }
}
