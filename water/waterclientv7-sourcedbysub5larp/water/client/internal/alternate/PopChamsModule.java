package water.client.internal.alternate;

import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.platform.DepthTestFunction;
import com.mojang.blaze3d.vertex.VertexFormat.DrawMode;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.UUID;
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
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.network.packet.s2c.play.EntityStatusS2CPacket;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.RotationAxis;
import net.minecraft.util.math.Vec3d;
import org.joml.Matrix3f;
import org.joml.Matrix4f;
import org.joml.Vector3f;
import water.client.internal.AlternateBooleanSetting;
import water.client.internal.AlternateColorSetting;
import water.client.internal.AlternateMathUtils;
import water.client.internal.AlternateModeSetting;
import water.client.internal.AlternateModule;
import water.client.internal.AlternateModuleCategory;
import water.client.internal.AlternateNumberSetting;
import water.client.internal.AlternatePacketEvent;
import water.client.internal.AlternateSubscribe;
import water.client.internal.AlternateWorldRenderEvent;
import water.client.internal.ModuleInfo;
import water.client.internal.Renderer2D;
import water.client.internal.WorldLoadEvent;

@ModuleInfo(
    name = "Pop Chams",
    description = "Totem pop effects on enemies",
    category = AlternateModuleCategory.Render,
    bind = -1)
@Environment(EnvType.CLIENT)
public class PopChamsModule extends AlternateModule {
  public static final Map<UUID, Integer> INTEGERS_BY_UUID = new ConcurrentHashMap<>();
  private static final Vector3f v = new Vector3f(0.0F, 0.0F, 1.0F);
  private static final RenderPipeline pipelineWorldTexturedQuadsRenderPipeline;
  private static final Map<String, RenderLayer> RENDER_LAYERS_BY_STRING = new ConcurrentHashMap<>();
  public static final AlternateModeSetting effectSetting =
      new AlternateModeSetting("Effect", "Both", "Particles", "Ring", "Both");
  public static final AlternateModeSetting colorSetting =
      new AlternateModeSetting("Color", "Theme", "Theme", "Custom");
  public static final AlternateColorSetting hueSetting;
  public static final AlternateModeSetting particleShapeSetting =
      new AlternateModeSetting(
          "Particle Shape", "Bloom", "Bloom", "Star", "Heart", "Sakura", "Genshin", "Rhombus");
  public static final AlternateNumberSetting countSetting =
      new AlternateNumberSetting("Count", 28.0F, 8.0F, 64.0F, 1.0F, false);
  public static final AlternateNumberSetting sizeSetting =
      new AlternateNumberSetting("Size", 0.25F, 0.1F, 0.6F, 0.05F, false);
  public static final AlternateNumberSetting ringRadiusSetting =
      new AlternateNumberSetting("Ring Radius", 1.6F, 0.6F, 3.0F, 0.1F, false);
  public static final AlternateBooleanSetting targetHudBadgeSetting =
      new AlternateBooleanSetting("TargetHUD Badge", true);
  private final List<PopChamsModule.ChamsParticle> chamsParticles = new ArrayList<>();
  private final List<PopChamsModule.RingParticle> ringParticles = new ArrayList<>();
  private final BufferAllocator buffer = new BufferAllocator(262144);
  private final Immediate immediate;
  private long updatedAtNanos;

  public PopChamsModule() {
    this.immediate = VertexConsumerProvider.immediate(this.buffer);
    this.updatedAtNanos = System.nanoTime();
    this.addAll(
        effectSetting,
        colorSetting,
        hueSetting,
        particleShapeSetting,
        countSetting,
        sizeSetting,
        ringRadiusSetting,
        targetHudBadgeSetting);
  }

  public static int computeCount(UUID uuid) {
    AspectRatioModule.ensureInitialized();
    Integer intValue = INTEGERS_BY_UUID.get(uuid);
    return intValue == null ? 0 : intValue;
  }

  private static int getRGB() {
    AspectRatioModule.ensureInitialized();
    return colorSetting.equalsIgnoreCase("Custom")
        ? hueSetting.getRGB()
        : Renderer2D.Drawing.getRGBForLEGACY_ANIMATION(1, 1);
  }

  private static RenderLayer layerFor(String text) {
    return RENDER_LAYERS_BY_STRING.computeIfAbsent(
        text,
        text2 -> {
          Identifier id = Identifier.of("waterclient", "textures/world/" + text2 + ".png");
          return RenderLayer.of(
              id.toString(),
              RenderSetup.builder(pipelineWorldTexturedQuadsRenderPipeline)
                  .expectedBufferSize(1024)
                  .translucent()
                  .texture("Sampler0", id)
                  .build());
        });
  }

  @AlternateSubscribe
  public void onPacket(AlternatePacketEvent alternatePacketEvent) {
    AspectRatioModule.ensureInitialized();
    if (this.enabled && instance.world != null && !alternatePacketEvent.matchesState()) {
      if (alternatePacketEvent.getPacket() instanceof EntityStatusS2CPacket entityStatusS2CPacket
          && entityStatusS2CPacket.getStatus() == 35) {
        if (entityStatusS2CPacket.getEntity(instance.world) instanceof PlayerEntity playerEntity
            && playerEntity != instance.player) {
          INTEGERS_BY_UUID.merge(playerEntity.getUuid(), 1, Integer::sum);
          int intValue = getRGB();
          boolean flag = !effectSetting.equalsIgnoreCase("Ring");
          boolean flag2 = !effectSetting.equalsIgnoreCase("Particles");
          if (flag) {
            Vec3d vec3d =
                new Vec3d(
                    playerEntity.getX(),
                    playerEntity.getY() + playerEntity.getHeight() * 0.5,
                    playerEntity.getZ());
            int intValue2 = (int) countSetting.getSettings();
            String text = computeHashCode();
            for (int index = 0; index < intValue2; index++) {
              double doubleValue = Math.random() * Math.PI * 2.0;
              double doubleValue2 = Math.acos(Math.random() * 2.0 - 1.0);
              double applyAlternateMathUtils =
                  AlternateMathUtils.getApplyAlternateMathUtils(0.55F, 1.35F);
              double x = Math.sin(doubleValue2) * Math.cos(doubleValue) * applyAlternateMathUtils;
              double y =
                  Math.abs(Math.cos(doubleValue2)) * applyAlternateMathUtils * 0.85
                      + AlternateMathUtils.getApplyAlternateMathUtils(0.0F, 0.35F);
              double z = Math.sin(doubleValue2) * Math.sin(doubleValue) * applyAlternateMathUtils;
              this.chamsParticles.add(
                  new PopChamsModule.ChamsParticle(
                      vec3d.add(
                          AlternateMathUtils.getApplyAlternateMathUtils(-0.2F, 0.2F),
                          AlternateMathUtils.getApplyAlternateMathUtils(-0.15F, 0.15F),
                          AlternateMathUtils.getApplyAlternateMathUtils(-0.2F, 0.2F)),
                      new Vec3d(x, y, z),
                      AlternateMathUtils.getApplyAlternateMathUtils(0.0F, 360.0F),
                      AlternateMathUtils.getApplyAlternateMathUtils(-220.0F, 220.0F),
                      sizeSetting.getSettings()
                          * AlternateMathUtils.getApplyAlternateMathUtils(0.75F, 1.3F),
                      intValue,
                      text));
            }
          }
          if (flag2) {
            Vec3d vec3d2 =
                new Vec3d(playerEntity.getX(), playerEntity.getY() + 0.06, playerEntity.getZ());
            this.ringParticles.add(
                new PopChamsModule.RingParticle(
                    vec3d2, ringRadiusSetting.getSettings(), intValue, 0L));
            this.ringParticles.add(
                new PopChamsModule.RingParticle(
                    vec3d2, ringRadiusSetting.getSettings() * 0.62F, intValue, 150L));
          }
        }
      }
    }
  }

  private static String computeHashCode() {
    String settings = particleShapeSetting.getSettings();
    AspectRatioModule.ensureInitialized();
    String text;
    switch (settings) {
      case "Star":
        text = "star";
        break;
      case "Heart":
        text = "heart";
        break;
      case "Sakura":
        text = "sakura";
        break;
      case "Genshin":
        text = "genshin";
        break;
      case "Rhombus":
        text = "rhombus";
        break;
      default:
        text = "firefly";
    }
    return text;
  }

  @AlternateSubscribe
  public void onRender(AlternateWorldRenderEvent alternateWorldRenderEvent) {
    AspectRatioModule.ensureInitialized();
    if (!this.chamsParticles.isEmpty() || !this.ringParticles.isEmpty()) {
      MatrixStack matrixStack = alternateWorldRenderEvent.getMatrixStack();
      Vec3d cameraPos = instance.gameRenderer.getCamera().getCameraPos();
      long longValue = System.currentTimeMillis();
      double doubleValue = Math.min((System.nanoTime() - this.updatedAtNanos) / 1.0E9, 0.1);
      this.updatedAtNanos = System.nanoTime();
      this.chamsParticles.removeIf(
          chamsParticle -> {
            AspectRatioModule.ensureInitialized();
            return longValue - chamsParticle.updatedAtMillis > 1300L;
          });
      this.ringParticles.removeIf(
          ringParticle -> {
            AspectRatioModule.ensureInitialized();
            long longValue2 = longValue - ringParticle.updatedAtMillis;
            return longValue2 - ringParticle.timestamp > 1100L;
          });
      matrixStack.push();
      for (PopChamsModule.ChamsParticle chamsParticle2 : this.chamsParticles) {
        chamsParticle2.updatePrimaryVec3D(doubleValue);
        float floatValue =
            Math.min(1.0F, (float) (longValue - chamsParticle2.updatedAtMillis) / 1300.0F);
        float floatValue2 =
            floatValue < 0.08F ? floatValue / 0.08F : 1.0F - (floatValue - 0.08F) / 0.92F;
        if (!(floatValue2 <= 0.01F)) {
          Vec3d vec3d = chamsParticle2.vec3D.subtract(cameraPos);
          matrixStack.push();
          Renderer2D.getMinecraftClient(matrixStack, vec3d.x, vec3d.y, vec3d.z);
          matrixStack.multiply(instance.getEntityRenderDispatcher().camera.getRotation());
          matrixStack.multiply(RotationAxis.POSITIVE_Z.rotationDegrees(chamsParticle2.deg));
          Entry entry = matrixStack.peek();
          String string2 = chamsParticle2.string;
          VertexConsumer buffer2 = this.immediate.getBuffer(layerFor(string2));
          Matrix4f positionMatrix = entry.getPositionMatrix();
          Matrix3f normalMatrix = entry.getNormalMatrix();
          float x = -chamsParticle2.primaryAmount;
          float y = -chamsParticle2.primaryAmount;
          float floatValue3 = chamsParticle2.primaryAmount * 2.0F;
          float floatValue4 = chamsParticle2.primaryAmount * 2.0F;
          int alpha = (int) (floatValue2 * 255.0F);
          int count2 = chamsParticle2.count;
          this.set(
              buffer2, positionMatrix, normalMatrix, x, y, floatValue3, floatValue4, count2, alpha);
          matrixStack.pop();
        }
      }
      for (PopChamsModule.RingParticle ringParticle2 : this.ringParticles) {
        float floatValue5 =
            (float) (longValue - ringParticle2.updatedAtMillis - ringParticle2.timestamp) / 1100.0F;
        if (!(floatValue5 <= 0.0F)) {
          float floatValue6 = Math.min(floatValue5, 1.0F);
          float floatValue7 = Math.min(1.0F, floatValue6 * 6.0F);
          if (!((floatValue7 * (1.0F - floatValue6)) <= 0.01F)) {
            float floatValue8 =
                ringParticle2.amount
                    * 2.0F
                    * (1.0F - (1.0F - floatValue6) * (1.0F - floatValue6) * (1.0F - floatValue6));
            Vec3d vec3d2 = ringParticle2.vec3D.subtract(cameraPos);
            matrixStack.push();
            matrixStack.translate(vec3d2.x, vec3d2.y, vec3d2.z);
            matrixStack.multiply(RotationAxis.POSITIVE_X.rotationDegrees(90.0F));
            Entry entry2 = matrixStack.peek();
            VertexConsumer buffer3 = this.immediate.getBuffer(layerFor("jump"));
            Matrix4f positionMatrix2 = entry2.getPositionMatrix();
            Matrix3f normalMatrix2 = entry2.getNormalMatrix();
            float x2 = -floatValue8 / 2.0F;
            float y2 = -floatValue8 / 2.0F;
            int alpha2 = (int) ((floatValue7 * (1.0F - floatValue6)) * 255.0F);
            int count3 = ringParticle2.count;
            this.set(
                buffer3,
                positionMatrix2,
                normalMatrix2,
                x2,
                y2,
                floatValue8,
                floatValue8,
                count3,
                alpha2);
            matrixStack.pop();
          }
        }
      }
      matrixStack.pop();
      this.immediate.draw();
    }
  }

  @Override
  public void toggle() {
    super.toggle();
    this.clear();
  }

  @AlternateSubscribe
  public void onWorldChange(WorldLoadEvent worldLoadEvent) {
    INTEGERS_BY_UUID.clear();
    this.clear();
  }

  private void clear() {
    this.chamsParticles.clear();
    this.ringParticles.clear();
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
    hueSetting =
        new AlternateColorSetting("Hue")
            .setBooleanValues(
                () -> {
                  AspectRatioModule.ensureInitialized();
                  return !colorSetting.equalsIgnoreCase("Custom");
                });
  }

  @Environment(EnvType.CLIENT)
  private static final class ChamsParticle {
    private Vec3d vec3D;
    private Vec3d primaryVec3D;
    private final float deg;
    private final float amount;
    private final float primaryAmount;
    private final int count;
    private final String string;
    private final long updatedAtMillis = System.currentTimeMillis();

    ChamsParticle(
        Vec3d vec3D2,
        Vec3d primaryVec3D2,
        float deg2,
        float amount2,
        float primaryAmount2,
        int count2,
        String string2) {
      this.vec3D = vec3D2;
      this.primaryVec3D = primaryVec3D2;
      this.deg = deg2;
      this.amount = amount2;
      this.primaryAmount = primaryAmount2;
      this.count = count2;
      this.string = string2;
    }

    void updatePrimaryVec3D(double doubleValue) {
      this.primaryVec3D =
          this.primaryVec3D.multiply(0.94).subtract(0.0, 0.012 * (doubleValue * 60.0), 0.0);
      this.vec3D = this.vec3D.add(this.primaryVec3D.multiply((doubleValue * 60.0) * 0.05));
    }
  }

  @Environment(EnvType.CLIENT)
  private static final class RingParticle {
    private final Vec3d vec3D;
    private final float amount;
    private final int count;
    private final long timestamp;
    private final long updatedAtMillis = System.currentTimeMillis();

    RingParticle(Vec3d vec3D2, float amount2, int count2, long timestamp2) {
      this.vec3D = vec3D2;
      this.amount = amount2;
      this.count = count2;
      this.timestamp = timestamp2;
    }
  }
}
