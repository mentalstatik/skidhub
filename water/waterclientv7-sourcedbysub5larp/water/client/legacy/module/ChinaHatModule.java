package water.client.legacy.module;

import java.awt.Color;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.client.option.Perspective;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.VertexConsumerProvider.Immediate;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.client.util.math.MatrixStack.Entry;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import org.joml.Matrix4f;
import water.client.internal.BooleanSetting;
import water.client.internal.ClientPaletteBuffer;
import water.client.internal.ColorSetting;
import water.client.internal.GlStateSnapshot;
import water.client.internal.ModeValue;
import water.client.internal.ModuleLookup;
import water.client.internal.RenderThreadChecks;
import water.client.internal.SeparatorSetting;
import water.client.internal.WorldRenderEvent;
import water.client.internal.WorldRenderLayers;
import water.client.legacy.LegacyCategory;
import water.client.legacy.LegacyModule;
import water.client.legacy.LegacyModuleManager;

public class ChinaHatModule extends LegacyModule {
  private static final int rGB = new Color(16, 16, 16, 75).getRGB();
  private static ChinaHatModule INSTANCE;
  private final ModeValue renderModeSetting =
      this.getRunnable(
          new ModeValue(
              "Режим отображения",
              "На ком рисовать шляпу.",
              "Только себя",
              "Только себя",
              "Себя и друзей",
              "Всех"));
  private final SeparatorSetting colorSetting = this.getRunnable(new SeparatorSetting("Цвет"));
  private final ModeValue colorModeSetting =
      this.getRunnable(
          new ModeValue("Режим цвета", "Режим цвета шляпы.", "Радуга", "Радуга", "Клиент", "Свой"));
  private final BooleanSetting secondColorSetting =
      this.getRunnable(
          new BooleanSetting("Второй цвет", "Использовать второй цвет в режиме «Свой».", false));
  private final ColorSetting primaryColorSetting =
      this.getRunnable(
          new ColorSetting("Цвет", "Основной цвет шляпы.", new Color(255, 255, 255, 255)));
  private final ColorSetting color2Setting =
      this.getRunnable(
          new ColorSetting(
              "Цвет 2",
              "Второй цвет шляпы.",
              new Color(GlStateSnapshot.computeCount(-1, rGB, 0.7F), true)));
  private final Map<Integer, ChinaHatModule.PlayerTransform> playerTransformsByInteger =
      new HashMap<>();

  public ChinaHatModule() {
    super("China Hat", "Рисует китайскую шляпу-конус на игроках.", LegacyCategory.VISUALS);
    INSTANCE = this;
    this.secondColorSetting.withVisibility(
        () -> {
          return this.colorModeSetting.is("Свой");
        });
    this.primaryColorSetting.computeColorSetting(
        () -> {
          return this.colorModeSetting.is("Свой");
        });
    this.color2Setting.computeColorSetting(
        () -> {
          if (this.colorModeSetting.is("Свой")) {
            if (this.secondColorSetting.getValue()) {
              return true;
            }
          }
          return false;
        });
  }

  public static ChinaHatModule getINSTANCEForINSTANCE() {
    ChinaHatModule instance = LegacyModuleManager.getINSTANCE().isInstance(ChinaHatModule.class);
    return instance != null ? instance : INSTANCE;
  }

  private static int computeCount(int intValue, float value) {
    int intValue2 = (int) ((System.currentTimeMillis() / Math.max(1, 8) + intValue) % 360L);
    int intValue3 = RenderThreadChecks.HSBtoRGB(intValue2, 1.0F, 1.0F);
    return GlStateSnapshot.computeCount(
        intValue3 >>> 16 & 0xFF,
        intValue3 >>> 8 & 0xFF,
        intValue3 & 0xFF,
        Math.round(MathHelper.clamp(value, 0.0F, 1.0F) * 255.0F));
  }

  private static int computeCount(int intValue, int intValue2, int rGB2) {
    int intValue3 = (int) ((System.currentTimeMillis() / Math.max(1, 8) + intValue) % 360L);
    intValue3 = intValue3 >= 180 ? 360 - intValue3 : intValue3;
    return GlStateSnapshot.computeCount(intValue2, rGB2, intValue3 / 180.0F);
  }

  @Override
  protected void onDisable() {
    this.playerTransformsByInteger.clear();
  }

  private boolean canEquippedStack(AbstractClientPlayerEntity abstractClientPlayerEntity) {
    return !abstractClientPlayerEntity.getEquippedStack(EquipmentSlot.HEAD).isEmpty();
  }

  public void getCamera(WorldRenderEvent worldRenderEvent) {
    if (this.instance.player != null && this.instance.world != null) {
      float amount = worldRenderEvent.getAmount();
      Vec3d vec3d =
          worldRenderEvent.getCamera() != null
              ? worldRenderEvent.getCamera().getCameraPos()
              : this.instance.gameRenderer.getCamera().getCameraPos();
      MatrixStack matrixStack = worldRenderEvent.getMatrixStack();
      Immediate entityVertexConsumers =
          this.instance.getBufferBuilders().getEntityVertexConsumers();
      VertexConsumer buffer = entityVertexConsumers.getBuffer(WorldRenderLayers.layer);
      long longValue = System.currentTimeMillis();
      boolean flag = false;
      for (PlayerEntity playerEntity : this.instance.world.getPlayers()) {
        AbstractClientPlayerEntity abstractClientPlayerEntity;
        if (playerEntity instanceof AbstractClientPlayerEntity
            && this.is(abstractClientPlayerEntity = (AbstractClientPlayerEntity) playerEntity)
            && !abstractClientPlayerEntity.isInvisible()
            && !abstractClientPlayerEntity.isSpectator()
            && !abstractClientPlayerEntity.isBaby()
            && (abstractClientPlayerEntity != this.instance.player
                || this.instance.options.getPerspective() != Perspective.FIRST_PERSON)) {
          ChinaHatModule.PlayerTransform playerTransform;
          if ((playerTransform =
                  this.playerTransformsByInteger.get(abstractClientPlayerEntity.getId()))
              != null) {
            ChinaHatModule.PlayerTransform playerTransform2 = playerTransform;
            if (longValue - playerTransform2.time <= 250L) {
              Vec3d lerpedPos = abstractClientPlayerEntity.getLerpedPos(amount);
              matrixStack.push();
              matrixStack.translate(
                  lerpedPos.x - vec3d.x, lerpedPos.y - vec3d.y, lerpedPos.z - vec3d.z);
              matrixStack.multiplyPositionMatrix(playerTransform.matrix);
              this.translate(matrixStack, buffer, abstractClientPlayerEntity);
              matrixStack.pop();
              flag = true;
            }
          }
        }
      }
      if (flag) {
        entityVertexConsumers.draw(WorldRenderLayers.layer);
      }
    }
  }

  private void computeCount(Entry matrix2, VertexConsumer vertexConsumer, float floatValue) {
    float[] floatValues = new float[16];
    float[] floatValues2 = new float[16];
    float[] floatValues3 = new float[16];
    float[] floatValues4 = new float[16];
    float[] floatValues5 = new float[16];
    float[] floatValues6 = new float[16];
    boolean flag = false;
    for (int index = 0; index <= 144; index++) {
      float floatValue2 = index / 144.0F;
      float value = floatValue2 * 6.2831855F;
      float floatValue3 = MathHelper.sin(value);
      float floatValue4 = -MathHelper.cos(value);
      int intValue = (int) (floatValue2 * 720.0F);
      int countForColorModeSetting = this.computeCountForColorModeSetting(intValue, 1.0F);
      for (int index2 = 0; index2 < 16; index2++) {
        float value2 = 6.2831855F * index2 / 16.0F;
        float floatValue5 = MathHelper.cos(value2);
        float floatValue6 = MathHelper.sin(value2);
        floatValues4[index2] =
            (floatValue3 * floatValue) + 0.010000001F * floatValue5 * floatValue3;
        floatValues5[index2] = 0.0F + 0.010000001F * floatValue6;
        floatValues6[index2] =
            (floatValue4 * floatValue) + 0.010000001F * floatValue5 * floatValue4;
      }
      if (flag) {
        for (int index3 = 0; index3 < 16; index3++) {
          int index4 = (index3 + 1) % 16;
          vertexConsumer
              .vertex(matrix2, floatValues[index3], floatValues2[index3], floatValues3[index3])
              .color(countForColorModeSetting);
          vertexConsumer
              .vertex(matrix2, floatValues[index4], floatValues2[index4], floatValues3[index4])
              .color(countForColorModeSetting);
          vertexConsumer
              .vertex(matrix2, floatValues4[index4], floatValues5[index4], floatValues6[index4])
              .color(countForColorModeSetting);
          vertexConsumer
              .vertex(matrix2, floatValues4[index3], floatValues5[index3], floatValues6[index3])
              .color(countForColorModeSetting);
        }
      }
      System.arraycopy(floatValues4, 0, floatValues, 0, 16);
      System.arraycopy(floatValues5, 0, floatValues2, 0, 16);
      System.arraycopy(floatValues6, 0, floatValues3, 0, 16);
      flag = true;
    }
  }

  private void translate(
      MatrixStack matrixStack,
      VertexConsumer vertexConsumer,
      AbstractClientPlayerEntity abstractClientPlayerEntity) {
    matrixStack.push();
    matrixStack.translate(0.0F, this.getAbilities(abstractClientPlayerEntity), 0.0F);
    Entry matrix2 = matrixStack.peek();
    float floatValue = Math.max(0.3F, abstractClientPlayerEntity.getWidth()) * 1.0F;
    int countForColorModeSetting = this.computeCountForColorModeSetting(0, 1.0F);
    for (int index = 0; index < 144; index++) {
      float floatValue2 = index / 144.0F;
      float floatValue3 = (index + 1) / 144.0F;
      float value = floatValue2 * 6.2831855F;
      float value2 = floatValue3 * 6.2831855F;
      float x = MathHelper.sin(value) * floatValue;
      float z = -MathHelper.cos(value) * floatValue;
      float x2 = MathHelper.sin(value2) * floatValue;
      float z2 = -MathHelper.cos(value2) * floatValue;
      int intValue = (int) (floatValue2 * 720.0F);
      ChinaHatModule chinaHatModule = this;
      int countForColorModeSetting2 = this.computeCountForColorModeSetting(intValue, 0.5F);
      int intValue2 = (int) (floatValue3 * 720.0F);
      chinaHatModule = this;
      int countForColorModeSetting3 = this.computeCountForColorModeSetting(intValue2, 0.5F);
      vertexConsumer.vertex(matrix2, x, 0.0F, z).color(countForColorModeSetting2);
      vertexConsumer.vertex(matrix2, x2, 0.0F, z2).color(countForColorModeSetting3);
      vertexConsumer.vertex(matrix2, 0.0F, 0.3F, 0.0F).color(countForColorModeSetting);
      vertexConsumer.vertex(matrix2, 0.0F, 0.3F, 0.0F).color(countForColorModeSetting);
    }
    this.computeCount(matrix2, vertexConsumer, floatValue);
    matrixStack.pop();
  }

  private int computeCountForColorModeSetting(int intValue, float floatValue) {
    if (this.colorModeSetting.is("Радуга")) {
      return computeCount(intValue, floatValue);
    }
    int intValue2;
    int color;
    if (this.colorModeSetting.is("Клиент")) {
      int[] counT_ARRAY = ClientPaletteBuffer.getCOUNT_ARRAY();
      if (counT_ARRAY != null && counT_ARRAY.length >= 2) {
        return GlStateSnapshot.computeCount(computeCount(intValue, counT_ARRAY), floatValue);
      }
      InterfaceModule instanceForINSTANCE = InterfaceModule.getINSTANCEForINSTANCE();
      if (instanceForINSTANCE != null) {
        color = instanceForINSTANCE.computeCountForInterfaceModule();
        intValue2 =
            instanceForINSTANCE.isClientColorForSecondColorSetting()
                ? instanceForINSTANCE.computeCountAndComputeCountAndComputeCountAndComputeAmount()
                : color;
      } else {
        color = -1;
        intValue2 = GlStateSnapshot.computeCount(-1, rGB, 0.7F);
      }
    } else {
      color = this.primaryColorSetting.getColor();
      int intValue3;
      if (this.secondColorSetting.getValue()) {
        intValue3 = this.color2Setting.getColor();
      } else {
        intValue3 = this.primaryColorSetting.getColor();
      }
      intValue2 = intValue3;
    }
    if (color == intValue2) {
      return GlStateSnapshot.computeCount(color, floatValue);
    }
    return GlStateSnapshot.computeCount(computeCount(intValue, color, intValue2), floatValue);
  }

  private float getAbilities(AbstractClientPlayerEntity abstractClientPlayerEntity) {
    boolean flying = abstractClientPlayerEntity.getAbilities().flying;
    boolean swimming = abstractClientPlayerEntity.isSwimming();
    boolean flag = this.canEquippedStack(abstractClientPlayerEntity);
    if (abstractClientPlayerEntity.isInSneakingPose() && !flying && !swimming) {
      return flag ? 0.39F : 0.28F;
    } else {
      return flag ? 0.49F : 0.38F;
    }
  }

  private static int computeCount(int intValue, int[] intValues) {
    int length = intValues.length;
    int intValue2 = (int) ((System.currentTimeMillis() / Math.max(1, 8) + intValue) % 360L);
    float floatValue = intValue2 / 360.0F * length;
    int index = (int) floatValue % length;
    int index2 = (index + 1) % length;
    int intValue3 = intValues[index] | 0xFF000000;
    int rGB2 = intValues[index2] | 0xFF000000;
    return GlStateSnapshot.computeCount(
            intValue3, rGB2, floatValue - (float) Math.floor(floatValue))
        | 0xFF000000;
  }

  public boolean is(AbstractClientPlayerEntity abstractClientPlayerEntity) {
    if (this.instance.player == null) {
      return false;
    }
    if (this.renderModeSetting.is("Всех")) {
      return true;
    }
    if (this.renderModeSetting.is("Себя и друзей")) {
      boolean flag;
      if (abstractClientPlayerEntity != this.instance.player) {
        abstractClientPlayerEntity.getName().getString();
        ModuleLookup.matchesState();
        flag = false;
      } else {
        flag = true;
      }
      return flag;
    } else {
      return abstractClientPlayerEntity == this.instance.player;
    }
  }

  public void applyChinaHatModule(int intValue, Matrix4f matrix2) {
    this.playerTransformsByInteger.put(
        intValue, new ChinaHatModule.PlayerTransform(matrix2, System.currentTimeMillis()));
  }

  public record PlayerTransform(Matrix4f matrix, long time) {
    public Matrix4f matrix() {
      return this.matrix;
    }

    public long time() {
      return this.time;
    }
  }
}
