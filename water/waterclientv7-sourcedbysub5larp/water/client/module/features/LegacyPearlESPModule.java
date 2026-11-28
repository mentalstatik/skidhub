package water.client.module.features;

import java.awt.Color;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.render.Camera;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.Entity;
import net.minecraft.entity.projectile.thrown.EnderPearlEntity;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import org.joml.Matrix3x2fStack;
import org.lwjgl.opengl.GL11;
import water.client.internal.ProtectedNameText;
import water.client.internal.SettingValue;
import water.client.internal.StorageRenderer;
import water.client.internal.WorldToScreen;
import water.client.module.FeatureCategory;
import water.client.module.FeatureModule;

public final class LegacyPearlESPModule extends FeatureModule {
  public static LegacyPearlESPModule INSTANCE;
  private final SettingValue<Double> alphaSetting = new SettingValue<>("Alpha", 180.0, 0.0, 255.0);
  private final SettingValue<Boolean> tracersSetting = new SettingValue<>("Tracers", true);
  private final SettingValue<Double> tracerWidthSetting =
      new SettingValue<>("Tracer Width", 1.5, 0.5, 5.0);
  private final SettingValue<Boolean> playerNameSetting = new SettingValue<>("Player Name", true);
  private final SettingValue<Color> colorSetting =
      new SettingValue<>("Color", new Color(148, 0, 211));
  private final List<double[]> list = new CopyOnWriteArrayList<>();

  public LegacyPearlESPModule() {
    super("Pearl ESP", FeatureCategory.RENDER);
    INSTANCE = this;
    this.addSetting(this.alphaSetting);
    this.addSetting(this.tracersSetting);
    this.addSetting(this.tracerWidthSetting);
    this.addSetting(this.playerNameSetting);
    this.addSetting(this.colorSetting);
  }

  public static void lerp(DrawContext drawContext, float delta) {
    LegacyPearlESPModule legacyPearlEsp = INSTANCE;
    if (legacyPearlEsp != null
        && legacyPearlEsp.isEnabled()
        && legacyPearlEsp.playerNameSetting.getValue()) {
      if (instance.world != null && instance.player != null && !instance.options.hudHidden) {
        Camera camera = StorageRenderer.getCamera();
        if (camera != null) {
          StorageRenderer.getMethods(camera);
          for (Entity entity : instance.world.getEntities()) {
            if (entity instanceof EnderPearlEntity enderPearlEntity
                && enderPearlEntity.getOwner() != null) {
              String blank =
                  ProtectedNameText.isBlank(enderPearlEntity.getOwner().getName().getString());
              if (!blank.isEmpty()) {
                double doubleValue =
                    MathHelper.lerp(delta, enderPearlEntity.lastRenderX, enderPearlEntity.getX());
                double doubleValue2 =
                    MathHelper.lerp(delta, enderPearlEntity.lastRenderY, enderPearlEntity.getY())
                        + 0.5;
                double doubleValue3 =
                    MathHelper.lerp(delta, enderPearlEntity.lastRenderZ, enderPearlEntity.getZ());
                WorldToScreen.ScreenBounds screenBounds = new WorldToScreen.ScreenBounds();
                if (WorldToScreen.canWindow(
                        WorldToScreen.matMatrix4F,
                        WorldToScreen.mat,
                        doubleValue,
                        doubleValue2,
                        doubleValue3,
                        screenBounds)
                    && screenBounds.enabled
                    && !(screenBounds.z < 0.0)
                    && !(screenBounds.z > 1.0)
                    && !(screenBounds.distance <= 0.0)) {
                  float x =
                      (float)
                          (0.5
                              * instance.getWindow().getScaledWidth()
                              * 0.025
                              / screenBounds.distance);
                  if (Float.isFinite(x) && !(x <= 0.0F)) {
                    Matrix3x2fStack matrices = drawContext.getMatrices();
                    matrices.pushMatrix();
                    matrices.translate((float) screenBounds.x, (float) screenBounds.y);
                    matrices.scale(x, x);
                    Color value = legacyPearlEsp.colorSetting.getValue();
                    int color =
                        0xFF000000 | value.getRed() << 16 | value.getGreen() << 8 | value.getBlue();
                    int width = instance.textRenderer.getWidth(blank);
                    drawContext.drawText(
                        instance.textRenderer, blank, -(width / 2), -4, color, true);
                    matrices.popMatrix();
                  }
                }
              }
            }
          }
        }
      }
    }
  }

  @Override
  public void onRender(MatrixStack matrixStack, float delta) {
    if (instance.world != null && instance.player != null) {
      Camera camera = StorageRenderer.getCamera();
      if (camera != null) {
        Vec3d methods = StorageRenderer.getMethods(camera);
        Vec3d vec3d = StorageRenderer.normalize(camera);
        Vec3d vec = StorageRenderer.normalizeWithCamera(camera);
        StorageRenderer.normalize(vec3d, vec);
        Vec3d vec3d2 = StorageRenderer.normalize(StorageRenderer.getCamera()).multiply(0.1);
        int intValue = Math.max(0, Math.min(255, (int) Math.round(this.alphaSetting.getValue())));
        Color value = this.colorSetting.getValue();
        Color color = new Color(value.getRed(), value.getGreen(), value.getBlue(), intValue);
        Color color2 = new Color(value.getRed(), value.getGreen(), value.getBlue(), 255);
        boolean flag = false;
        for (Entity entity : instance.world.getEntities()) {
          if (entity instanceof EnderPearlEntity) {
            flag = true;
            break;
          }
        }
        if (flag) {
          matrixStack.push();
          GL11.glDisable(2929);
          try {
            StorageRenderer.RenderContext renderContext =
                StorageRenderer.computeRenderContext(matrixStack);
            for (Entity entity2 : instance.world.getEntities()) {
              if (entity2 instanceof EnderPearlEntity enderPearlEntity) {
                double x =
                    MathHelper.lerp(delta, enderPearlEntity.lastRenderX, enderPearlEntity.getX())
                        - methods.x;
                double y =
                    MathHelper.lerp(delta, enderPearlEntity.lastRenderY, enderPearlEntity.getY())
                        - methods.y;
                double z =
                    MathHelper.lerp(delta, enderPearlEntity.lastRenderZ, enderPearlEntity.getZ())
                        - methods.z;
                renderContext.addFilledBox(
                    x - 0.25, y - 0.25, z - 0.25, x + 0.25, y + 0.25, z + 0.25, color);
                renderContext.addOutlineBox(
                    x - 0.25, y - 0.25, z - 0.25, x + 0.25, y + 0.25, z + 0.25, color2);
                if (this.tracersSetting.getValue()) {
                  Vec3d vec3d3 = new Vec3d(x, y + enderPearlEntity.getHeight() / 2.0, z);
                  renderContext.addTracer(
                      color2,
                      vec3d2,
                      vec3d3,
                      y,
                      y + enderPearlEntity.getHeight(),
                      this.tracerWidthSetting.getValue().floatValue());
                }
              }
            }
            renderContext.getPositionMatrix();
          } finally {
            GL11.glEnable(2929);
          }
          matrixStack.pop();
        }
      }
    }
  }
}
