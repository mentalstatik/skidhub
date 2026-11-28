package water.client.module.features;

import java.awt.Color;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.render.Camera;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.Entity;
import net.minecraft.entity.projectile.thrown.EnderPearlEntity;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import org.joml.Matrix3x2fStack;
import water.client.internal.ProtectedNameText;
import water.client.internal.SettingValue;
import water.client.internal.StorageRenderer;
import water.client.internal.WorldToScreen;
import water.client.module.FeatureCategory;
import water.client.module.FeatureModule;

public final class PearlESPModule extends FeatureModule {
  public static PearlESPModule INSTANCE;
  private final SettingValue<Double> alphaSetting = new SettingValue<>("Alpha", 180.0, 0.0, 255.0);
  private final SettingValue<Boolean> tracersSetting = new SettingValue<>("Tracers", true);
  private final SettingValue<Double> tracerWidthSetting =
      new SettingValue<>("Tracer Width", 0.5, 0.1, 2.0);
  private final SettingValue<Boolean> showOwnerSetting = new SettingValue<>("Show Owner", true);
  private final SettingValue<Color> colorSetting =
      new SettingValue<>("Color", new Color(148, 0, 211));
  private StorageRenderer.Batch batch;
  private StorageRenderer.Batch primaryBatch;

  public PearlESPModule() {
    super("Pearl ESP", FeatureCategory.RENDER);
    INSTANCE = this;
    this.addSetting(this.alphaSetting);
    this.addSetting(this.tracersSetting);
    this.addSetting(this.tracerWidthSetting);
    this.addSetting(this.showOwnerSetting);
    this.addSetting(this.colorSetting);
  }

  @Override
  public void onEnable() {
    this.batch = StorageRenderer.getBatch();
    this.primaryBatch = StorageRenderer.getBatch();
  }

  @Override
  public void onDisable() {
    if (this.batch != null) {
      this.batch.close();
      Object value = null;
      this.batch = (StorageRenderer.Batch) value;
    }
    if (this.primaryBatch != null) {
      this.primaryBatch.close();
      Object value2 = null;
      this.primaryBatch = (StorageRenderer.Batch) value2;
    }
  }

  public static void lerp(DrawContext drawContext, float delta) {
    PearlESPModule pearlESPModule = INSTANCE;
    if (pearlESPModule != null && pearlESPModule.isEnabled()) {
      if (pearlESPModule.showOwnerSetting.getValue()) {
        if (instance.world != null && instance.player != null && !instance.options.hudHidden) {
          Camera camera = StorageRenderer.getCamera();
          if (camera == null) {
            return;
          }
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
                    Color value = pearlESPModule.colorSetting.getValue();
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
          return;
        }
        return;
      }
    }
  }

  @Override
  public void onRender(MatrixStack matrixStack, float delta) {
    if (instance.world != null && instance.player != null) {
      Camera camera = StorageRenderer.getCamera();
      if (camera != null) {
        if (this.batch == null) {
          this.batch = StorageRenderer.getBatch();
        }
        if (this.primaryBatch == null) {
          this.primaryBatch = StorageRenderer.getBatch();
        }
        Vec3d methods = StorageRenderer.getMethods(camera);
        Vec3d vec3d = StorageRenderer.normalize(camera);
        Vec3d vec = StorageRenderer.normalizeWithCamera(camera);
        StorageRenderer.normalize(vec3d, vec);
        int intValue = Math.max(0, Math.min(255, (int) Math.round(this.alphaSetting.getValue())));
        Color value = this.colorSetting.getValue();
        Color color = new Color(value.getRed(), value.getGreen(), value.getBlue(), intValue);
        boolean flag = false;
        for (Entity entity : instance.world.getEntities()) {
          if (entity instanceof EnderPearlEntity) {
            flag = true;
            break;
          }
        }
        if (flag) {
          Vec3d vec3d2 = StorageRenderer.normalize(StorageRenderer.getCamera()).multiply(0.1);
          this.batch.begin(matrixStack);
          for (Entity entity2 : instance.world.getEntities()) {
            if (entity2 instanceof EnderPearlEntity enderPearlEntity) {
              double doubleValue =
                  MathHelper.lerp(delta, enderPearlEntity.lastRenderX, enderPearlEntity.getX())
                      - methods.x;
              double doubleValue2 =
                  MathHelper.lerp(delta, enderPearlEntity.lastRenderY, enderPearlEntity.getY())
                      - methods.y;
              double doubleValue3 =
                  MathHelper.lerp(delta, enderPearlEntity.lastRenderZ, enderPearlEntity.getZ())
                      - methods.z;
              this.batch.addFilledBox(
                  doubleValue - 0.25,
                  doubleValue2 - 0.25,
                  doubleValue3 - 0.25,
                  doubleValue + 0.25,
                  doubleValue2 + 0.25,
                  doubleValue3 + 0.25,
                  color);
            }
          }
          this.batch.flush();
          if (this.tracersSetting.getValue()) {
            float floatValue = this.tracerWidthSetting.getValue().floatValue();
            this.primaryBatch.begin(matrixStack);
            for (Entity entity3 : instance.world.getEntities()) {
              if (entity3 instanceof EnderPearlEntity enderPearlEntity2) {
                double x =
                    MathHelper.lerp(delta, enderPearlEntity2.lastRenderX, enderPearlEntity2.getX())
                        - methods.x;
                double y =
                    MathHelper.lerp(delta, enderPearlEntity2.lastRenderY, enderPearlEntity2.getY())
                        - methods.y;
                double z =
                    MathHelper.lerp(delta, enderPearlEntity2.lastRenderZ, enderPearlEntity2.getZ())
                        - methods.z;
                Vec3d vec3d3 = new Vec3d(x, y + enderPearlEntity2.getHeight() / 2.0, z);
                Vec3d vec3D = StorageRenderer.computeVec3D(vec3d3);
                this.primaryBatch.addTracer(
                    vec3d2, vec3D, y, y + enderPearlEntity2.getHeight(), value, floatValue);
              }
            }
            this.primaryBatch.flush();
          }
        }
      }
    }
  }
}
