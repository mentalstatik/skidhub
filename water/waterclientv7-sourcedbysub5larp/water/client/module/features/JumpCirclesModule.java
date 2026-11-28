package water.client.module.features;

import java.awt.Color;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.render.Camera;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.util.math.Vec3d;
import org.joml.Quaternionf;
import water.client.internal.ParticleFxRenderer;
import water.client.internal.SettingValue;
import water.client.internal.StorageRenderer;
import water.client.internal.WorldToScreen;
import water.client.module.FeatureCategory;
import water.client.module.FeatureModule;

public final class JumpCirclesModule extends FeatureModule {
  private ParticleFxRenderer particleFxRenderer;
  private ClientWorld clientWorld;
  private final SettingValue<Float> lifetimeSSetting =
      new SettingValue<>("Lifetime (s)", 1.5F, 0.1F, 5.0F);
  private final SettingValue<Float> startRadiusSetting =
      new SettingValue<>("Start Radius", 0.55F, 0.1F, 3.0F);
  private final SettingValue<Float> endRadiusSetting =
      new SettingValue<>("End Radius", 1.8F, 0.2F, 6.0F);
  private final SettingValue<Float> lineWidthSetting =
      new SettingValue<>("Line Width", 2.0F, 0.5F, 6.0F);
  private final SettingValue<Color> colorSetting =
      new SettingValue<>("Color", new Color(120, 220, 255, 255));
  private final SettingValue<Boolean> glowModeSetting = new SettingValue<>("Glow Mode", false);
  private final SettingValue<Boolean> glowFilledSetting = new SettingValue<>("Glow Filled", false);
  private final List<JumpCirclesModule.Circle> circles = new ArrayList<>();
  private boolean onGround = true;
  private double x = 0.0;
  private double y = 0.0;
  private double z = 0.0;

  public JumpCirclesModule() {
    super("JumpCircles", FeatureCategory.RENDER);
    this.addSetting(this.lifetimeSSetting);
    this.addSetting(this.startRadiusSetting);
    this.addSetting(this.endRadiusSetting);
    this.addSetting(this.lineWidthSetting);
    this.addSetting(this.colorSetting);
    this.addSetting(this.glowModeSetting);
    this.addSetting(this.glowFilledSetting);
  }

  @Override
  public void onEnable() {
    this.circles.clear();
    this.onGround = instance.player == null || instance.player.isOnGround();
    this.clientWorld = instance.world;
  }

  @Override
  public void onDisable() {
    this.circles.clear();
    this.clientWorld = null;
    if (this.particleFxRenderer != null) {
      this.particleFxRenderer.close();
      this.particleFxRenderer = null;
    }
  }

  @Override
  public void onTick() {
    if (instance.player != null && instance.world != null) {
      if (this.clientWorld != instance.world) {
        this.circles.clear();
        this.clientWorld = instance.world;
        this.onGround = instance.player.isOnGround();
      }
      if (this.y == 0.0 && instance.player.isOnGround()) {
        this.x = instance.player.getX();
        this.y = instance.player.getY();
        this.z = instance.player.getZ();
      }
      boolean onGround2 = instance.player.isOnGround();
      if (onGround2) {
        this.x = instance.player.getX();
        this.y = instance.player.getY();
        this.z = instance.player.getZ();
      }
      if (this.onGround && !onGround2 && instance.player.getVelocity().y > 0.0) {
        if (this.circles.size() >= 24) {
          this.circles.remove(0);
        }
        this.circles.add(
            new JumpCirclesModule.Circle(
                this.x, this.y + 0.02, this.z, System.currentTimeMillis()));
      }
      this.onGround = onGround2;
      long longValue = System.currentTimeMillis();
      long longValue2 = (long) (this.lifetimeSSetting.getValue() * 1000.0F);
      var iterator = this.circles.iterator();
      while (iterator.hasNext()) {
        if (longValue - iterator.next().timestamp >= longValue2) {
          iterator.remove();
        }
      }
    } else {
      this.circles.clear();
      this.clientWorld = null;
    }
  }

  @Override
  public void onRender(MatrixStack matrixStack, float floatValue) {
    if (instance.world != null
        && instance.player != null
        && this.clientWorld == instance.world
        && !this.circles.isEmpty()) {
      Camera camera = StorageRenderer.getCamera();
      if (camera != null) {
        if (this.particleFxRenderer == null) {
          this.particleFxRenderer = new ParticleFxRenderer();
        }
        Vec3d methods = StorageRenderer.getMethods(camera);
        long longValue = System.currentTimeMillis();
        Color value = this.colorSetting.getValue();
        Quaternionf quat = new Quaternionf().rotateX(1.5707964F);
        for (JumpCirclesModule.Circle circle : this.circles) {
          float intensity =
              (float) (longValue - circle.timestamp) / (this.lifetimeSSetting.getValue() * 1000.0F);
          if (!(intensity < 0.0F) && !(intensity >= 1.0F)) {
            float floatValue2 =
                this.startRadiusSetting.getValue()
                    + (this.endRadiusSetting.getValue() - this.startRadiusSetting.getValue())
                        * (1.0F - (1.0F - intensity) * (1.0F - intensity));
            float floatValue3 = Math.min(1.0F, intensity * 12.0F) * (1.0F - intensity * intensity);
            int argb = Math.round(value.getAlpha() * floatValue3) << 24 | value.getRGB() & 16777215;
            this.particleFxRenderer.begin(matrixStack, WorldToScreen.mat, intensity);
            this.particleFxRenderer.liquidAppearance(
                0.065F + this.lineWidthSetting.getValue() * 0.018F,
                this.glowModeSetting.getValue(),
                this.glowFilledSetting.getValue());
            this.particleFxRenderer.orb(
                circle.x - methods.x,
                circle.distance - methods.y + 0.015,
                circle.z - methods.z,
                floatValue2,
                quat,
                argb);
            this.particleFxRenderer.flushLiquidRing();
          }
        }
      }
    }
  }

  private static final class Circle {
    final double x;
    final double distance;
    final double z;
    final long timestamp;

    Circle(double x2, double distance2, double z2, long timestamp2) {
      this.x = x2;
      this.distance = distance2;
      this.z = z2;
      this.timestamp = timestamp2;
    }
  }
}
