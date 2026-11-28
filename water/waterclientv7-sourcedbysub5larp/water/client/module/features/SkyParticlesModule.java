package water.client.module.features;

import java.awt.Color;
import java.util.ArrayList;
import java.util.Random;
import net.minecraft.client.render.Camera;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import org.joml.Quaternionf;
import org.joml.Vector3f;
import water.client.internal.ColoredWorldMesh;
import water.client.internal.ParticleFxRenderer;
import water.client.internal.SettingValue;
import water.client.internal.WorldToScreen;
import water.client.module.FeatureCategory;
import water.client.module.FeatureModule;

public final class SkyParticlesModule extends FeatureModule {
  private final SettingValue<Integer> countSetting = new SettingValue<>("Count", 28, 1, 64);
  private final SettingValue<Double> radiusSetting = new SettingValue<>("Radius", 12.0, 4.0, 24.0);
  private final SettingValue<Double> starScaleSetting =
      new SettingValue<>("Star Scale", 1.0, 0.4, 2.0);
  private final SettingValue<Color> starColorSetting =
      new SettingValue<>("Star Color", new Color(151, 202, 255));
  private final SettingValue<Double> flySecondsSetting =
      new SettingValue<>("Fly Seconds", 3.0, 1.0, 8.0);
  private final SettingValue<Double> stopSecondsSetting =
      new SettingValue<>("Stop Seconds", 5.0, 1.0, 12.0);
  private final ArrayList<SkyParticlesModule.Particle> particles = new ArrayList<>();
  private final Random random = new Random();
  private ColoredWorldMesh coloredWorldMesh;
  private ParticleFxRenderer particleFxRenderer;
  private Object object;
  private int born;

  public SkyParticlesModule() {
    super("Sky Particles", FeatureCategory.RENDER);
    this.addSetting(this.countSetting);
    this.addSetting(this.radiusSetting);
    this.addSetting(this.starScaleSetting);
    this.addSetting(this.starColorSetting);
    this.addSetting(this.flySecondsSetting);
    this.addSetting(this.stopSecondsSetting);
  }

  @Override
  public void onEnable() {
    this.particles.clear();
    this.object = null;
    this.born = 0;
  }

  @Override
  public void onDisable() {
    this.particles.clear();
    this.object = null;
    if (this.coloredWorldMesh != null) {
      this.coloredWorldMesh.close();
      this.coloredWorldMesh = null;
    }
    if (this.particleFxRenderer != null) {
      this.particleFxRenderer.close();
      this.particleFxRenderer = null;
    }
  }

  @Override
  public void onTick() {
    if (instance.world != null && instance.player != null) {
      if (this.object != instance.world) {
        this.object = instance.world;
        this.particles.clear();
        this.born = 0;
      }
      this.born++;
      Vec3d entityPos = instance.player.getEntityPos();
      double value = this.radiusSetting.getValue();
      this.particles.removeIf(
          particle ->
              (this.born - particle.born) / 20.0 > particle.fly + particle.hold
                  || particle.origin.squaredDistanceTo(entityPos)
                      > (value + 12.0) * (value + 12.0));
      while (this.particles.size() > this.countSetting.getValue()) {
        this.particles.removeLast();
      }
      for (int index = 0;
          index < 2 && this.particles.size() < this.countSetting.getValue();
          index++) {
        double doubleValue = this.random.nextDouble() * Math.PI * 2.0;
        double doubleValue2 = 3.0 + this.random.nextDouble() * (value - 3.0);
        Vec3d pos =
            entityPos.add(
                Math.cos(doubleValue) * doubleValue2,
                2.0 + this.random.nextDouble() * 8.0,
                Math.sin(doubleValue) * doubleValue2);
        if (instance.world.getBlockState(BlockPos.ofFloored(pos)).isAir()) {
          this.particles.add(
              new SkyParticlesModule.Particle(
                  pos,
                  new Vec3d(
                      this.random.nextDouble() - 0.5,
                      0.15 + this.random.nextDouble() * 0.2,
                      this.random.nextDouble() - 0.5),
                  this.born,
                  this.flySecondsSetting.getValue(),
                  this.stopSecondsSetting.getValue(),
                  this.random.nextDouble() * Math.PI * 2.0,
                  0.1F + this.random.nextFloat() * 0.09F));
        }
      }
    }
  }

  @Override
  public void onRender(MatrixStack matrixStack, float floatValue) {
    if (instance.world != null
        && instance.player != null
        && this.object == instance.world
        && !this.particles.isEmpty()) {
      if (this.coloredWorldMesh == null) {
        this.coloredWorldMesh = new ColoredWorldMesh(false);
      }
      if (this.particleFxRenderer == null) {
        this.particleFxRenderer = new ParticleFxRenderer();
      }
      Camera camera = instance.gameRenderer.getCamera();
      Vec3d cameraPos = camera.getCameraPos();
      this.coloredWorldMesh.begin(matrixStack);
      this.particleFxRenderer.begin(matrixStack, WorldToScreen.mat);
      Color value = this.starColorSetting.getValue();
      for (SkyParticlesModule.Particle particle : this.particles) {
        double doubleValue = Math.max(0.0, (this.born - 1 + floatValue - particle.born) / 20.0);
        double doubleValue2 = Math.min(doubleValue, particle.fly);
        double value2 =
            doubleValue2
                - doubleValue2 * doubleValue2 / particle.fly
                + doubleValue2 * doubleValue2 * doubleValue2 / (3.0 * particle.fly * particle.fly);
        Vec3d vec3d = particle.origin.add(particle.velocity.multiply(value2)).subtract(cameraPos);
        if (!(vec3d.lengthSquared() < 2.25)) {
          double doubleValue3 =
              Math.min(1.0, doubleValue / 0.6)
                  * Math.min(
                      1.0, Math.max(0.0, (particle.fly + particle.hold - doubleValue) / 0.8));
          double doubleValue4 = 0.78 + 0.22 * Math.sin(doubleValue * 2.2 + particle.phase);
          float scalar =
              (float)
                  Math.min(
                      particle.size * this.starScaleSetting.getValue(), vec3d.length() * 0.018);
          Quaternionf quat =
              new Quaternionf()
                  .rotateY((float) (particle.phase + value2 * 0.35))
                  .rotateZ((float) (particle.phase * 0.7 + value2 * 0.2))
                  .rotateX(0.35F);
          Color color =
              new Color(
                  (value.getRed() + 255) / 2,
                  (value.getGreen() + 255) / 2,
                  (value.getBlue() + 255) / 2,
                  (int) (doubleValue3 * doubleValue4 * 255.0));
          Color color2 =
              new Color(value.getRed(), value.getGreen(), value.getBlue(), color.getAlpha());
          for (int index = 0; index < 10; index++) {
            double doubleValue5 = index * Math.PI / 5.0 - 1.5707963267948966;
            double doubleValue6 = (index + 1) * Math.PI / 5.0 - 1.5707963267948966;
            float floatValue2 = index % 2 == 0 ? 1.0F : 0.43F;
            float floatValue3 = index % 2 == 0 ? 0.43F : 1.0F;
            Vector3f vector3f =
                new Vector3f(
                        (float) Math.cos((doubleValue5 + doubleValue6) / 2.0) * 0.55F,
                        (float) Math.sin((doubleValue5 + doubleValue6) / 2.0) * 0.55F,
                        0.83F)
                    .rotate(quat);
            float floatValue4 =
                0.55F + 0.45F * Math.max(0.0F, vector3f.dot(new Vector3f(-0.3F, 0.6F, 0.74F)));
            Color color3 =
                new Color(
                    (int) (color.getRed() * floatValue4),
                    (int) (color.getGreen() * floatValue4),
                    (int) (color.getBlue() * floatValue4),
                    color.getAlpha());
            this.rotate(vec3d, quat, scalar, 0.0F, 0.0F, 0.24F, color);
            this.rotate(
                vec3d,
                quat,
                scalar,
                (float) Math.cos(doubleValue5) * floatValue2,
                (float) Math.sin(doubleValue5) * floatValue2,
                0.0F,
                color);
            this.rotate(
                vec3d,
                quat,
                scalar,
                (float) Math.cos(doubleValue6) * floatValue3,
                (float) Math.sin(doubleValue6) * floatValue3,
                0.0F,
                color3);
            this.rotate(vec3d, quat, scalar, 0.0F, 0.0F, -0.24F, color2);
            this.rotate(
                vec3d,
                quat,
                scalar,
                (float) Math.cos(doubleValue6) * floatValue3,
                (float) Math.sin(doubleValue6) * floatValue3,
                0.0F,
                color2);
            this.rotate(
                vec3d,
                quat,
                scalar,
                (float) Math.cos(doubleValue5) * floatValue2,
                (float) Math.sin(doubleValue5) * floatValue2,
                0.0F,
                color);
          }
          this.particleFxRenderer.orb(
              vec3d.x, vec3d.y, vec3d.z, scalar * 2.8F, camera.getRotation(), color.getRGB());
        }
      }
      this.coloredWorldMesh.flush(true);
      this.particleFxRenderer.flush(false, false);
    }
  }

  private void rotate(
      Vec3d vec3d, Quaternionf quat, float scalar, float x, float y, float z, Color color) {
    Vector3f vector3f = new Vector3f(x, y, z).rotate(quat).mul(scalar);
    this.coloredWorldMesh.vertex(
        vec3d.x + vector3f.x, vec3d.y + vector3f.y, vec3d.z + vector3f.z, color);
  }

  private record Particle(
      Vec3d origin, Vec3d velocity, int born, double fly, double hold, double phase, float size) {}
}
