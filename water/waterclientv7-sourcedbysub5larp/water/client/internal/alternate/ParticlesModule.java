package water.client.internal.alternate;

import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.platform.DepthTestFunction;
import com.mojang.blaze3d.vertex.VertexFormat.DrawMode;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.client.render.OverlayTexture;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.RenderSetup;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.VertexConsumerProvider.Immediate;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.client.util.BufferAllocator;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.client.util.math.MatrixStack.Entry;
import net.minecraft.entity.Entity;
import net.minecraft.entity.projectile.ArrowEntity;
import net.minecraft.entity.projectile.TridentEntity;
import net.minecraft.entity.projectile.thrown.EnderPearlEntity;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.RotationAxis;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.Heightmap.Type;
import org.joml.Matrix3f;
import org.joml.Matrix4f;
import org.joml.Vector3f;
import water.client.internal.AlternateAttackEntityEvent;
import water.client.internal.AlternateBooleanSetting;
import water.client.internal.AlternateColorUtils;
import water.client.internal.AlternateMathUtils;
import water.client.internal.AlternateModeSetting;
import water.client.internal.AlternateModule;
import water.client.internal.AlternateModuleCategory;
import water.client.internal.AlternateNumberSetting;
import water.client.internal.AlternateSubscribe;
import water.client.internal.AlternateToggleGroupSetting;
import water.client.internal.AlternateWorldRenderEvent;
import water.client.internal.AttackTiming;
import water.client.internal.ModuleInfo;
import water.client.internal.PlayerUtils;
import water.client.internal.Renderer2D;
import water.client.internal.TweenAnimation;
import water.client.internal.TweenEasings;
import water.client.internal.WalkingPlayerUpdateEvent;
import water.client.internal.WorldLoadEvent;
import water.client.module.FeatureModule;

@ModuleInfo(
    name = "Particles",
    description = " ",
    category = AlternateModuleCategory.Render,
    bind = -1)
@Environment(EnvType.CLIENT)
public class ParticlesModule extends AlternateModule {
  public static AlternateToggleGroupSetting spawnOnSetting =
      new AlternateToggleGroupSetting(
          "Spawn On",
          new AlternateBooleanSetting("Attack", true),
          new AlternateBooleanSetting("Throw", true),
          new AlternateBooleanSetting("In World", false));
  public static AlternateModeSetting particleTypeSetting =
      new AlternateModeSetting(
          "Particle Type",
          "Bloom",
          "Bloom",
          "Star",
          "Snow",
          "Heart",
          "Dollar",
          "Triangle",
          "Sakura",
          "Genshin",
          "Rhombus");
  public static AlternateNumberSetting sizeSetting =
      new AlternateNumberSetting("Size", 0.5F, 0.0F, 1.0F, 0.1F, false);
  private long updatedAtNanos;
  private static final RenderPipeline pipelineWorldTexturedQuadsRenderPipeline;
  private static final Map<ParticlesModule.ParticleType, RenderLayer>
      RENDER_LAYERS_BY_PARTICLE_TYPE = new ConcurrentHashMap<>();
  private final List<ParticlesModule.Particle> particles;
  private final List<ParticlesModule.Particle> particlesList;
  private final List<ParticlesModule.Particle> primaryParticles;
  private static final Vector3f v = new Vector3f(0.0F, 0.0F, 1.0F);
  private final BufferAllocator buffer;
  private final Immediate immediate;

  public ParticlesModule() {
    this.updatedAtNanos = System.nanoTime();
    this.particles = new ArrayList<>();
    this.particlesList = new ArrayList<>();
    this.primaryParticles = new ArrayList<>();
    this.buffer = new BufferAllocator(262144);
    this.immediate = VertexConsumerProvider.immediate(this.buffer);
    this.addAll(spawnOnSetting, particleTypeSetting, sizeSetting);
  }

  private void clear() {
    this.particles.clear();
    this.primaryParticles.clear();
    this.particlesList.clear();
  }

  private void computeHashCode(List list, Vec3d vec3d, Vec3d vec3d2) {
    float y = 0.05F + sizeSetting.getSettings() * 0.2F;
    int colorAndCount = AlternateColorUtils.getColorAndCount(list.size() * 100);
    AspectRatioModule.ensureInitialized();
    String settings = particleTypeSetting.getSettings();
    ParticlesModule.ParticleType particleType;
    switch (settings) {
      case "Heart":
        particleType = ParticlesModule.ParticleType.HEART;
        break;
      case "Star":
        particleType = ParticlesModule.ParticleType.STAR;
        break;
      case "Snow":
        particleType = ParticlesModule.ParticleType.SNOW;
        break;
      case "Bloom":
        particleType = ParticlesModule.ParticleType.BLOOM;
        break;
      case "Dollar":
        particleType = ParticlesModule.ParticleType.DOLLAR;
        break;
      case "Triangle":
        particleType = ParticlesModule.ParticleType.TRIANGLE;
        break;
      case "Sakura":
        particleType = ParticlesModule.ParticleType.SAKURA;
        break;
      case "Genshin":
        particleType = ParticlesModule.ParticleType.GEMINI;
        break;
      case "Rhombus":
        particleType = ParticlesModule.ParticleType.SIMS;
        break;
      default:
        particleType = ParticlesModule.ParticleType.BLOOM;
    }
    Vec3d position2 = vec3d.add(0.0, y, 0.0);
    int size2 = list.size();
    double applyAlternateMathUtils = AlternateMathUtils.getApplyAlternateMathUtils(0.0F, 360.0F);
    int rotate2 = (int) AlternateMathUtils.computeDistanceWithDistance(applyAlternateMathUtils);
    list.add(
        new ParticlesModule.Particle(
            particleType, position2, vec3d2, size2, rotate2, colorAndCount, y));
  }

  @AlternateSubscribe
  public void onEvent(AlternateAttackEntityEvent alternateAttackEntityEvent) {
    Entity target = alternateAttackEntityEvent.getTarget();
    AspectRatioModule.ensureInitialized();
    if (spawnOnSetting.isEnabled("Attack")) {
      for (int index2 = 0; index2 < 35; index2++) {
        var particles2 = this.particles;
        Vec3d vec3d =
            new Vec3d(
                target.getX(),
                target.getY()
                    + AlternateMathUtils.getApplyAlternateMathUtils(0.0F, target.getHeight()),
                target.getZ());
        Vec3d vec3d2 =
            new Vec3d(
                AlternateMathUtils.getApplyAlternateMathUtils(-6.0F, 6.0F),
                AlternateMathUtils.getApplyAlternateMathUtils(-6.0F, 6.0F),
                AlternateMathUtils.getApplyAlternateMathUtils(-6.0F, 6.0F));
        this.computeHashCode(particles2, vec3d, vec3d2);
      }
    }
  }

  @AlternateSubscribe
  public void onEvent(WalkingPlayerUpdateEvent walkingPlayerUpdateEvent) {
    AspectRatioModule.ensureInitialized();
    if (spawnOnSetting.isEnabled("Throw")) {
      if (instance.world == null) {
        return;
      }
      for (Entity entity : instance.world.getEntities()) {
        if ((entity instanceof EnderPearlEntity
                || entity instanceof ArrowEntity
                || entity instanceof TridentEntity)
            && (!(entity instanceof TridentEntity tridentEntity) || !tridentEntity.isOnGround())) {
          boolean flag =
              entity.lastX != entity.getX()
                  || entity.lastY != entity.getY()
                  || entity.lastZ != entity.getZ();
          if (flag) {
            Vec3d vec3d = new Vec3d(entity.getX(), entity.getY(), entity.getZ());
            for (int index2 = 0; index2 < 4; index2++) {
              var primaryParticles2 = this.primaryParticles;
              Vec3d vec3d2 =
                  new Vec3d(
                      vec3d.x + MathHelper.nextDouble(Random.create(), -0.2, 0.2),
                      vec3d.y + MathHelper.nextDouble(Random.create(), -0.2, 0.2),
                      vec3d.z + MathHelper.nextDouble(Random.create(), -0.2, 0.2));
              Vec3d vec3d3 =
                  new Vec3d(
                      MathHelper.nextDouble(Random.create(), -1.0, 1.0),
                      MathHelper.nextDouble(Random.create(), -0.3, 0.3),
                      MathHelper.nextDouble(Random.create(), -1.0, 1.0));
              this.computeHashCode(primaryParticles2, vec3d2, vec3d3);
            }
          }
        }
      }
    }
    if (spawnOnSetting.isEnabled("In World")) {
      if (instance.world == null || instance.player == null) {
        return;
      }
      for (int index3 = 0; index3 < 7; index3++) {
        Vec3d pos =
            new Vec3d(instance.player.getX(), instance.player.getY(), instance.player.getZ())
                .add(
                    AlternateMathUtils.getApplyAlternateMathUtils(-12.0F, 12.0F),
                    0.0,
                    AlternateMathUtils.getApplyAlternateMathUtils(-12.0F, 12.0F));
        BlockPos topPosition =
            instance.world.getTopPosition(Type.MOTION_BLOCKING, BlockPos.ofFloored(pos));
        double x = topPosition.getX() + AlternateMathUtils.getApplyAlternateMathUtils(0.0F, 1.0F);
        double z = topPosition.getZ() + AlternateMathUtils.getApplyAlternateMathUtils(0.0F, 1.0F);
        double y =
            instance.player.getY()
                + AlternateMathUtils.getApplyAlternateMathUtils(instance.player.getHeight(), 12.0F);
        Vec3d pos2 = new Vec3d(x, y, z);
        while (!instance.world.isAir(BlockPos.ofFloored(pos2))
            && pos2.y < instance.world.getTopYInclusive()) {
          pos2 = pos2.add(0.0, 1.0, 0.0);
        }
        var particlesList2 = this.particlesList;
        Vec3d vec3d4 =
            new Vec3d(
                instance.player.getVelocity().x
                    + AlternateMathUtils.getApplyAlternateMathUtils(-2.0F, 2.0F),
                AlternateMathUtils.getApplyAlternateMathUtils(),
                instance.player.getVelocity().z
                    + AlternateMathUtils.getApplyAlternateMathUtils(-2.0F, 2.0F));
        this.computeHashCode(particlesList2, pos2, vec3d4);
      }
    }
    var particles2 = this.particles;
    this.removeExpiredParticles(particles2, 2000L);
    var primaryParticles3 = this.primaryParticles;
    this.removeExpiredParticles(primaryParticles3, 2000L);
    var particlesList3 = this.particlesList;
    this.removeExpiredParticles(particlesList3, 4000L);
  }

  @AlternateSubscribe
  public void onEvent(AlternateWorldRenderEvent alternateWorldRenderEvent) {
    MatrixStack matrixStack = alternateWorldRenderEvent.getMatrixStack();
    Vec3d cameraPos = instance.gameRenderer.getCamera().getCameraPos();
    long updatedAtNanos2 = System.nanoTime();
    double doubleValue = Math.min((updatedAtNanos2 - this.updatedAtNanos) / 1.0E9, 0.1);
    this.updatedAtNanos = updatedAtNanos2;
    var particles2 = this.particles;
    Immediate immediate2 = this.immediate;
    ParticlesModule particlesModule = this;
    MatrixStack matrixStack2 = matrixStack;
    List list = particles2;
    this.renderParticle(matrixStack, immediate2, list, 400L, 600L, doubleValue);
    var primaryParticles2 = this.primaryParticles;
    Immediate immediate3 = this.immediate;
    particlesModule = this;
    matrixStack2 = matrixStack;
    list = primaryParticles2;
    this.renderParticle(matrixStack, immediate3, list, 700L, 1200L, doubleValue);
    var particlesList2 = this.particlesList;
    Immediate immediate4 = this.immediate;
    particlesModule = this;
    matrixStack2 = matrixStack;
    list = particlesList2;
    this.renderParticle(matrixStack, immediate4, list, 1500L, 2200L, doubleValue);
    this.immediate.draw();
  }

  private void removeExpiredParticles(List<ParticlesModule.Particle> list, long longValue) {
    list.removeIf(particle -> particle.time().matchesDistanceWithDistance(longValue));
  }

  private void renderParticle(
      MatrixStack matrixStack,
      Immediate immediate2,
      List list,
      long longValue,
      long longValue2,
      double doubleValue) {
    AspectRatioModule.ensureInitialized();
    if (!list.isEmpty()) {
      matrixStack.push();
      for (ParticlesModule.Particle particle :
          (java.lang.Iterable<ParticlesModule.Particle>) (java.lang.Iterable<?>) list) {
        particle.isFullCube(doubleValue);
        boolean flag = !particle.time().matchesDistanceWithDistance(longValue);
        boolean flag2 = particle.time().matchesDistanceWithDistance(longValue2);
        if (flag) {
          particle.animation().isDebug(1.0, 0.4, TweenEasings.QUAD_OUT, true);
        } else if (flag2) {
          particle.animation().isDebug(0.0, 0.4, TweenEasings.QUAD_OUT, true);
        } else {
          particle.animation().isDebug(1.0, 0.4, TweenEasings.QUAD_OUT, true);
        }
        particle.animation.matchesState();
        float amount = particle.animation.getAmount();
        int alpha = (int) (amount * 255.0F);
        if (alpha > 0) {
          int color2 = AlternateColorUtils.getColor(particle.color(), alpha);
          Vec3d vec3d = particle.position();
          float floatValue = (float) vec3d.x;
          float floatValue2 = (float) vec3d.y;
          float floatValue3 = (float) vec3d.z;
          float size2 = particle.size;
          this.renderParticle(
              matrixStack,
              immediate2,
              particle,
              floatValue,
              floatValue2,
              floatValue3,
              size2,
              color2,
              alpha);
        }
      }
      matrixStack.pop();
    }
  }

  private void renderParticle(
      MatrixStack matrixStack,
      Immediate immediate2,
      ParticlesModule.Particle particle,
      float floatValue,
      float floatValue2,
      float floatValue3,
      float size2,
      int intValue,
      int alpha) {
    matrixStack.push();
    AspectRatioModule.ensureInitialized();
    Renderer2D.getMinecraftClient(matrixStack, floatValue, floatValue2, floatValue3);
    matrixStack.multiply(instance.getEntityRenderDispatcher().camera.getRotation());
    matrixStack.multiply(RotationAxis.POSITIVE_Z.rotationDegrees(particle.rotate()));
    RenderLayer ifAbsent =
        RENDER_LAYERS_BY_PARTICLE_TYPE.computeIfAbsent(
            particle.type(),
            particleType -> {
              Identifier id = particleType.texture();
              return RenderLayer.of(
                  id.toString(),
                  RenderSetup.builder(pipelineWorldTexturedQuadsRenderPipeline)
                      .expectedBufferSize(1024)
                      .translucent()
                      .texture("Sampler0", id)
                      .build());
            });
    Entry entry = matrixStack.peek();
    Matrix4f positionMatrix = entry.getPositionMatrix();
    Matrix3f normalMatrix = entry.getNormalMatrix();
    VertexConsumer buffer2 = immediate2.getBuffer(ifAbsent);
    float floatValue4 = -size2;
    float floatValue5 = -size2;
    ParticlesModule particlesModule = this;
    VertexConsumer vertexConsumer = buffer2;
    Matrix4f matrix4f = positionMatrix;
    Matrix3f matrix3f = normalMatrix;
    this.set(
        buffer2,
        positionMatrix,
        normalMatrix,
        floatValue4,
        floatValue5,
        (size2 * 2.0F),
        (size2 * 2.0F),
        intValue,
        alpha);
    if (particle.type == ParticlesModule.ParticleType.BLOOM) {
      floatValue4 = -size2 / 2.0F;
      floatValue5 = -size2 / 2.0F;
      particlesModule = this;
      vertexConsumer = buffer2;
      matrix4f = positionMatrix;
      matrix3f = normalMatrix;
      this.set(
          buffer2,
          positionMatrix,
          normalMatrix,
          floatValue4,
          floatValue5,
          size2,
          size2,
          intValue,
          alpha);
    }
    matrixStack.pop();
  }

  private void set(
      VertexConsumer vertexConsumer,
      Matrix4f matrix,
      Matrix3f matrix3f,
      float x,
      float y,
      float floatValue,
      float floatValue2,
      int intValue,
      int alpha) {
    int red = intValue >> 16 & 0xFF;
    int green = intValue >> 8 & 0xFF;
    int blue = intValue & 0xFF;
    v.set(0.0F, 0.0F, 1.0F);
    matrix3f.transform(v);
    v.normalize();
    vertexConsumer
        .vertex(matrix, x, y, 0.0F)
        .color(red, green, blue, alpha)
        .texture(0.0F, 1.0F)
        .overlay(OverlayTexture.DEFAULT_UV)
        .light(15728880)
        .normal(v.x, v.y, v.z);
    vertexConsumer
        .vertex(matrix, (x + floatValue), y, 0.0F)
        .color(red, green, blue, alpha)
        .texture(1.0F, 1.0F)
        .overlay(OverlayTexture.DEFAULT_UV)
        .light(15728880)
        .normal(v.x, v.y, v.z);
    vertexConsumer
        .vertex(matrix, (x + floatValue), (y + floatValue2), 0.0F)
        .color(red, green, blue, alpha)
        .texture(1.0F, 0.0F)
        .overlay(OverlayTexture.DEFAULT_UV)
        .light(15728880)
        .normal(v.x, v.y, v.z);
    vertexConsumer
        .vertex(matrix, x, (y + floatValue2), 0.0F)
        .color(red, green, blue, alpha)
        .texture(0.0F, 0.0F)
        .overlay(OverlayTexture.DEFAULT_UV)
        .light(15728880)
        .normal(v.x, v.y, v.z);
  }

  @Override
  public void onEnable() {
    super.onEnable();
    this.updatedAtNanos = System.nanoTime();
  }

  @Override
  public void toggle() {
    super.toggle();
    this.updatedAtNanos = System.nanoTime();
    this.clear();
  }

  @AlternateSubscribe
  public void onEvent(WorldLoadEvent worldLoadEvent) {
    this.clear();
  }

  static {
    RenderPipeline pipeline =
        RenderPipeline.builder(RenderPipelines.POSITION_TEX_COLOR_SNIPPET)
            .withLocation(Identifier.of("waterclient", "pipeline/world/textured_quads"))
            .withVertexFormat(VertexFormats.POSITION_TEXTURE_COLOR, DrawMode.QUADS)
            .withCull(false)
            .withDepthTestFunction(DepthTestFunction.LEQUAL_DEPTH_TEST)
            .withDepthWrite(false)
            .withBlend(BlendFunction.LIGHTNING)
            .build();
    pipelineWorldTexturedQuadsRenderPipeline = RenderPipelines.register(pipeline);
  }

  @Environment(EnvType.CLIENT)
  public static class Particle {
    private Box box;
    private final ParticlesModule.ParticleType type;
    private Vec3d position;
    private Vec3d velocity;
    private final int index;
    private final int rotate;
    private final int color;
    private final float size;
    private final double speedMultiplier;
    private final AttackTiming time = new AttackTiming();
    private final TweenAnimation animation = new TweenAnimation();

    public Particle(
        ParticlesModule.ParticleType type2,
        Vec3d position2,
        Vec3d vec3d,
        int index2,
        int rotate2,
        int color2,
        float size2) {
      double doubleValue = size2 / 2.0;
      this.box =
          new Box(
              new Vec3d(
                  position2.x - doubleValue, position2.y - doubleValue, position2.z - doubleValue),
              new Vec3d(
                  position2.x + doubleValue, position2.y + doubleValue, position2.z + doubleValue));
      this.type = type2;
      this.position = position2;
      this.velocity = vec3d.multiply(0.05);
      this.index = index2;
      this.rotate = rotate2;
      this.color = color2;
      this.size = size2;
      this.speedMultiplier = 0.2F;
      this.time.resetStartTime();
    }

    public void isFullCube(double doubleValue) {
      AspectRatioModule.ensureInitialized();
      if (AlternateModule.instance.world != null) {
        double x = this.velocity.x * this.velocity.x;
        x += this.velocity.y * this.velocity.y;
        double doubleValue2 = x + this.velocity.z * this.velocity.z;
        if (doubleValue2 > 1.0E-4) {
          if (PlayerUtils.isFullCube(
              this.position.x, this.position.y, this.position.z + this.velocity.z)) {
            double x2 = this.velocity.x * 1.35F;
            double y = this.velocity.y * 1.35F;
            this.velocity = new Vec3d(x2, y, this.velocity.z * -1.1);
          }
          double y2 = this.position.y + this.velocity.y;
          if (PlayerUtils.isFullCube(this.position.x, y2, this.position.z)) {
            double x3 = this.velocity.x * 1.35F;
            double y3 = this.velocity.y * -1.1;
            this.velocity = new Vec3d(x3, y3, this.velocity.z * 1.35F);
          }
          x = this.position.x + this.velocity.x;
          if (PlayerUtils.isFullCube(x, this.position.y, this.position.z)) {
            double x4 = this.velocity.x * -1.1;
            double y4 = this.velocity.y * 1.35F;
            this.velocity = new Vec3d(x4, y4, this.velocity.z * 1.35F);
          }
        }
        double value2 = Math.pow(0.999, doubleValue * 60.0);
        this.velocity = this.velocity.multiply(value2).subtract(0.0, 2.0E-5, 0.0);
      }
      double doubleValue3 = (doubleValue * 60.0) * this.speedMultiplier;
      double x5 = this.position.x + this.velocity.x * doubleValue3;
      double y5 = this.position.y + this.velocity.y * doubleValue3;
      this.position = new Vec3d(x5, y5, this.position.z + this.velocity.z * doubleValue3);
      double doubleValue4 = this.size / 2.0;
      double x6 = this.position.x - doubleValue4;
      double y6 = this.position.y - doubleValue4;
      Vec3d pos1 = new Vec3d(x6, y6, this.position.z - doubleValue4);
      y6 = this.position.x + doubleValue4;
      double y7 = this.position.y + doubleValue4;
      this.box = new Box(pos1, new Vec3d(y6, y7, this.position.z + doubleValue4));
      FeatureModule.ensureInitialized();
    }

    public Box box() {
      return this.box;
    }

    public ParticlesModule.ParticleType type() {
      return this.type;
    }

    public Vec3d position() {
      return this.position;
    }

    public Vec3d velocity() {
      return this.velocity;
    }

    public int index() {
      return this.index;
    }

    public int rotate() {
      return this.rotate;
    }

    public int color() {
      return this.color;
    }

    public float size() {
      return this.size;
    }

    public double speedMultiplier() {
      return this.speedMultiplier;
    }

    public AttackTiming time() {
      return this.time;
    }

    public TweenAnimation animation() {
      return this.animation;
    }
  }

  @Environment(EnvType.CLIENT)
  enum ParticleType {
    HEART("heart"),
    STAR("star"),
    SNOW("snowflake"),
    BLOOM("firefly"),
    DOLLAR("dollar"),
    TRIANGLE("triangle"),
    SAKURA("sakura"),
    GEMINI("genshin"),
    SIMS("rhombus");
    private final Identifier texture;
    private final boolean rotatable;

    ParticleType(String text) {
      this.texture = Identifier.of("waterclient", "textures/world/" + text + ".png");
      this.rotatable = true;
    }

    public Identifier texture() {
      return this.texture;
    }

    public boolean rotatable() {
      return this.rotatable;
    }
    // Please report this to the Vineflower issue tracker, at
    // https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have
    // the rights to distribute it!)
  }
}
