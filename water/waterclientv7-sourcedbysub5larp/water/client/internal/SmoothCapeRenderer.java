package water.client.internal;

import java.util.function.IntUnaryOperator;
import net.minecraft.client.model.ModelPart;
import net.minecraft.client.render.OverlayTexture;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.command.OrderedRenderCommandQueue;
import net.minecraft.client.render.entity.state.PlayerEntityRenderState;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.client.util.math.MatrixStack.Entry;
import net.minecraft.entity.PlayerLikeEntity;
import net.minecraft.util.math.RotationAxis;
import org.joml.Matrix4f;
import org.joml.Vector4f;
import water.client.legacy.module.BetterMinecraftModule;

public class SmoothCapeRenderer {
  private final ModelPart[] modelPartArray;
  private static VanillaCapeRenderer vanillaCapeRenderer;
  private static final String elementCodec =
      "[WaveyCapes] Cape simulation failed and was disabled for this session";
  private static final long f = 360L;

  public SmoothCapeRenderer() {
    IntUnaryOperator intUnaryOperator = intValue -> 0;
    IntUnaryOperator intUnaryOperator2 = intValue2 -> intValue2;
    this.modelPartArray = CapeModel.getApplyAsInt(intUnaryOperator, intUnaryOperator2);
  }

  private static CapePhysics getTransform(Matrix4f matrix4f, CapePhysics capePhysics) {
    Vector4f vector4f =
        matrix4f.transform(
            new Vector4f(capePhysics.x, capePhysics.y, capePhysics.z, capePhysics.w));
    return new CapePhysics(vector4f.x, vector4f.y, vector4f.z, vector4f.w);
  }

  private double computeCapeVector(CapeVector capeVector, CapeVector capeVector2) {
    CapeVector capeVectorWithCapeVector = capeVector2.computeCapeVectorWithCapeVector(capeVector);
    return Math.toDegrees(Math.atan2(capeVectorWithCapeVector.x, capeVectorWithCapeVector.y))
        + 180.0;
  }

  private boolean canSimulation(CapeMath capeMath) {
    WaveyCapesClient.ensureInitialized();
    if (WaveyCapes.enabled) {
      return false;
    }
    CapeSimulation simulation = ((CapeHolder) capeMath.getPlayerLikeEntity()).getSimulation();
    return simulation != null && !simulation.empty();
  }

  private CapeRenderer matchesState(CapeMath capeMath) {
    WaveyCapesClient.ensureInitialized();
    for (CapePlayerExtension capePlayerExtension :
        CapeExtensionRegistry.getCapePlayerExtensions()) {
      if (capePlayerExtension.matchesState()) {
        return capePlayerExtension.getCapeRenderer();
      }
    }
    return capeMath.getIdentifier() != null && capeMath.isEnabled() ? vanillaCapeRenderer : null;
  }

  private void getPositionMatrix(
      MatrixStack matrixStack,
      VertexConsumer vertexConsumer,
      CapeMath capeMath,
      float floatValue,
      int uv) {
    float floatValue2 = CapeExtensionRegistry.getFloatValues().get();
    WaveyCapesClient.ensureInitialized();
    capeMath.isPrimaryEnabled();
    Matrix4f[] matrix4fArray = new Matrix4f[16];
    CapeVector[] capeVectorArray = new CapeVector[16];
    CapeVector[] capeVectorArray2 = new CapeVector[16];
    for (int index = 0; index < 16; index++) {
      this.canSimulation(matrixStack, capeMath, floatValue, index);
      matrix4fArray[index] = new Matrix4f(matrixStack.peek().getPositionMatrix());
      Matrix4f matrix4f = matrix4fArray[Math.max(index - 1, 0)];
      Matrix4f matrix4f2 = matrix4fArray[Math.max(index - 1, 0)];
      Matrix4f matrix4f3 = matrix4fArray[index];
      CapeVector capeVector = new CapeVector(0.3125F, index * 0.0625F, -0.0625F);
      CapeVector capeVector2 = new CapeVector(-0.3125F, index * 0.0625F, -0.0625F);
      CapeVector capeVector3 = new CapeVector(0.3125F, (index + 1) * 0.0625F, -0.0625F);
      boolean flag = uv == 15728880;
      CapeVector capeVector4 = capeVector3;
      CapeVector capeVector5 = capeVector2;
      capeVectorArray[index] =
          getTransform(matrix4f, matrix4f2, matrix4f3, capeVector, capeVector2, capeVector3, flag);
      Matrix4f matrix4f8 = matrix4fArray[Math.max(index - 1, 0)];
      matrix4f2 = matrix4fArray[Math.max(index - 1, 0)];
      matrix4f3 = matrix4fArray[index];
      capeVector = new CapeVector(0.3125F, (index + 1) * 0.0625F, 0.0F);
      capeVector2 = new CapeVector(-0.3125F, (index + 1) * 0.0625F, 0.0F);
      capeVector3 = new CapeVector(0.3125F, index * 0.0625F, 0.0F);
      flag = uv == 15728880;
      capeVector4 = capeVector3;
      capeVector5 = capeVector2;
      capeVectorArray2[index] =
          getTransform(matrix4f8, matrix4f2, matrix4f3, capeVector, capeVector2, capeVector3, flag);
      matrixStack.pop();
    }
    for (int index2 = 0; index2 < 16; index2++) {
      if (index2 == 0) {
        Matrix4f matrix4f13 = matrix4fArray[0];
        Matrix4f matrix4f14 = matrix4fArray[0];
        Matrix4f matrix4f15 = matrix4fArray[0];
        CapeVector capeVector18 = new CapeVector(0.3125F, 0.0F, 0.0F);
        CapeVector capeVector19 = new CapeVector(-0.3125F, 0.0F, 0.0F);
        CapeVector capeVector20 = new CapeVector(0.3125F, 0.0F, 0.0625F);
        CapeVector capeVector27 =
            getTransform(
                matrix4f13,
                matrix4f14,
                matrix4f15,
                capeVector18,
                capeVector19,
                capeVector20,
                (uv == 15728880));
        matrix4f14 = matrix4fArray[0];
        float z = capeVector27.z;
        float y = capeVector27.y;
        float x = capeVector27.x;
        int DEFAULT_UV = OverlayTexture.DEFAULT_UV;
        CapeVertices.applyCapeVertices(
            vertexConsumer,
            matrix4f14,
            0.3125F,
            0.0F,
            0.0F,
            0.171875F,
            0.03125F,
            DEFAULT_UV,
            uv,
            x,
            y,
            z,
            floatValue2);
        matrix4f14 = matrix4fArray[0];
        float z2 = capeVector27.z;
        float y2 = capeVector27.y;
        float x2 = capeVector27.x;
        int DEFAULT_UV2 = OverlayTexture.DEFAULT_UV;
        CapeVertices.applyCapeVertices(
            vertexConsumer,
            matrix4f14,
            -0.3125F,
            0.0F,
            0.0F,
            0.015625F,
            0.03125F,
            DEFAULT_UV2,
            uv,
            x2,
            y2,
            z2,
            floatValue2);
        matrix4f14 = matrix4fArray[0];
        float z3 = capeVector27.z;
        float y3 = capeVector27.y;
        float x3 = capeVector27.x;
        int DEFAULT_UV3 = OverlayTexture.DEFAULT_UV;
        CapeVertices.applyCapeVertices(
            vertexConsumer,
            matrix4f14,
            -0.3125F,
            0.0F,
            -0.0625F,
            0.015625F,
            0.0F,
            DEFAULT_UV3,
            uv,
            x3,
            y3,
            z3,
            floatValue2);
        matrix4f14 = matrix4fArray[0];
        float z4 = capeVector27.z;
        float y4 = capeVector27.y;
        float x4 = capeVector27.x;
        int DEFAULT_UV4 = OverlayTexture.DEFAULT_UV;
        CapeVertices.applyCapeVertices(
            vertexConsumer,
            matrix4f14,
            0.3125F,
            0.0F,
            -0.0625F,
            0.171875F,
            0.0F,
            DEFAULT_UV4,
            uv,
            x4,
            y4,
            z4,
            floatValue2);
      }
      if (index2 == 15) {
        Matrix4f matrix4f22 = matrix4fArray[index2];
        Matrix4f matrix4f23 = matrix4fArray[index2];
        Matrix4f matrix4f24 = matrix4fArray[index2];
        CapeVector capeVector28 = new CapeVector(0.3125F, 1.0F, -0.0625F);
        CapeVector capeVector29 = new CapeVector(-0.3125F, 1.0F, -0.0625F);
        CapeVector capeVector30 = new CapeVector(0.3125F, 1.0F, 0.0F);
        CapeVector capeVector37 =
            getTransform(
                matrix4f22,
                matrix4f23,
                matrix4f24,
                capeVector28,
                capeVector29,
                capeVector30,
                (uv == 15728880));
        matrix4f23 = matrix4fArray[index2];
        float z5 = capeVector37.z;
        float y5 = capeVector37.y;
        float x5 = capeVector37.x;
        int DEFAULT_UV5 = OverlayTexture.DEFAULT_UV;
        CapeVertices.applyCapeVertices(
            vertexConsumer,
            matrix4f23,
            0.3125F,
            1.0F,
            -0.0625F,
            0.328125F,
            0.0F,
            DEFAULT_UV5,
            uv,
            x5,
            y5,
            z5,
            floatValue2);
        matrix4f23 = matrix4fArray[index2];
        float z6 = capeVector37.z;
        float y6 = capeVector37.y;
        float x6 = capeVector37.x;
        int DEFAULT_UV6 = OverlayTexture.DEFAULT_UV;
        CapeVertices.applyCapeVertices(
            vertexConsumer,
            matrix4f23,
            -0.3125F,
            1.0F,
            -0.0625F,
            0.171875F,
            0.0F,
            DEFAULT_UV6,
            uv,
            x6,
            y6,
            z6,
            floatValue2);
        matrix4f23 = matrix4fArray[index2];
        float z7 = capeVector37.z;
        float y7 = capeVector37.y;
        float x7 = capeVector37.x;
        int DEFAULT_UV7 = OverlayTexture.DEFAULT_UV;
        CapeVertices.applyCapeVertices(
            vertexConsumer,
            matrix4f23,
            -0.3125F,
            1.0F,
            0.0F,
            0.171875F,
            0.03125F,
            DEFAULT_UV7,
            uv,
            x7,
            y7,
            z7,
            floatValue2);
        matrix4f23 = matrix4fArray[index2];
        float z8 = capeVector37.z;
        float y8 = capeVector37.y;
        float x8 = capeVector37.x;
        int DEFAULT_UV8 = OverlayTexture.DEFAULT_UV;
        CapeVertices.applyCapeVertices(
            vertexConsumer,
            matrix4f23,
            0.3125F,
            1.0F,
            0.0F,
            0.328125F,
            0.03125F,
            DEFAULT_UV8,
            uv,
            x8,
            y8,
            z8,
            floatValue2);
      }
      float v = 0.03125F * (index2 + 1);
      float v2 = v + 0.03125F;
      Matrix4f matrix4f31 = matrix4fArray[index2];
      Matrix4f matrix4f32 = matrix4fArray[index2];
      Matrix4f matrix4f33 = matrix4fArray[Math.max(index2 - 1, 0)];
      CapeVector capeVector38 = new CapeVector(-0.3125F, (index2 + 1) * 0.0625F, 0.0F);
      CapeVector capeVector39 = new CapeVector(-0.3125F, (index2 + 1) * 0.0625F, -0.0625F);
      CapeVector capeVector40 = new CapeVector(-0.3125F, index2 * 0.0625F, 0.0F);
      boolean flag4 = uv == 15728880;
      CapeVector capeVector41 = capeVector40;
      CapeVector capeVector42 = capeVector39;
      CapeVector capeVector49 =
          getTransform(
              matrix4f31, matrix4f32, matrix4f33, capeVector38, capeVector39, capeVector40, flag4);
      matrix4f32 = matrix4fArray[index2];
      float y9 = (index2 + 1) * 0.0625F;
      float z9 = capeVector49.z;
      float y10 = capeVector49.y;
      float x9 = capeVector49.x;
      int DEFAULT_UV9 = OverlayTexture.DEFAULT_UV;
      CapeVertices.applyCapeVertices(
          vertexConsumer,
          matrix4f32,
          -0.3125F,
          y9,
          0.0F,
          0.0F,
          v2,
          DEFAULT_UV9,
          uv,
          x9,
          y10,
          z9,
          floatValue2);
      matrix4f32 = matrix4fArray[index2];
      float y11 = (index2 + 1) * 0.0625F;
      float z10 = capeVector49.z;
      float y12 = capeVector49.y;
      float x10 = capeVector49.x;
      int DEFAULT_UV10 = OverlayTexture.DEFAULT_UV;
      CapeVertices.applyCapeVertices(
          vertexConsumer,
          matrix4f32,
          -0.3125F,
          y11,
          -0.0625F,
          0.015625F,
          v2,
          DEFAULT_UV10,
          uv,
          x10,
          y12,
          z10,
          floatValue2);
      matrix4f32 = matrix4fArray[Math.max(index2 - 1, 0)];
      float y13 = index2 * 0.0625F;
      float z11 = capeVector49.z;
      float y14 = capeVector49.y;
      float x11 = capeVector49.x;
      int DEFAULT_UV11 = OverlayTexture.DEFAULT_UV;
      CapeVertices.applyCapeVertices(
          vertexConsumer,
          matrix4f32,
          -0.3125F,
          y13,
          -0.0625F,
          0.015625F,
          v,
          DEFAULT_UV11,
          uv,
          x11,
          y14,
          z11,
          floatValue2);
      matrix4f32 = matrix4fArray[Math.max(index2 - 1, 0)];
      float y15 = index2 * 0.0625F;
      float z12 = capeVector49.z;
      float y16 = capeVector49.y;
      float x12 = capeVector49.x;
      int DEFAULT_UV12 = OverlayTexture.DEFAULT_UV;
      CapeVertices.applyCapeVertices(
          vertexConsumer,
          matrix4f32,
          -0.3125F,
          y15,
          0.0F,
          0.0F,
          v,
          DEFAULT_UV12,
          uv,
          x12,
          y16,
          z12,
          floatValue2);
      matrix4f31 = matrix4fArray[index2];
      matrix4f32 = matrix4fArray[index2];
      matrix4f33 = matrix4fArray[Math.max(index2 - 1, 0)];
      capeVector38 = new CapeVector(0.3125F, (index2 + 1) * 0.0625F, -0.0625F);
      capeVector39 = new CapeVector(0.3125F, (index2 + 1) * 0.0625F, 0.0F);
      capeVector40 = new CapeVector(0.3125F, index2 * 0.0625F, -0.0625F);
      flag4 = uv == 15728880;
      capeVector41 = capeVector40;
      capeVector42 = capeVector39;
      capeVector49 =
          getTransform(
              matrix4f31, matrix4f32, matrix4f33, capeVector38, capeVector39, capeVector40, flag4);
      matrix4f32 = matrix4fArray[index2];
      float y17 = (index2 + 1) * 0.0625F;
      float z13 = capeVector49.z;
      float y18 = capeVector49.y;
      float x13 = capeVector49.x;
      int DEFAULT_UV13 = OverlayTexture.DEFAULT_UV;
      CapeVertices.applyCapeVertices(
          vertexConsumer,
          matrix4f32,
          0.3125F,
          y17,
          -0.0625F,
          0.171875F,
          v2,
          DEFAULT_UV13,
          uv,
          x13,
          y18,
          z13,
          floatValue2);
      matrix4f32 = matrix4fArray[index2];
      float y19 = (index2 + 1) * 0.0625F;
      float z14 = capeVector49.z;
      float y20 = capeVector49.y;
      float x14 = capeVector49.x;
      int DEFAULT_UV14 = OverlayTexture.DEFAULT_UV;
      CapeVertices.applyCapeVertices(
          vertexConsumer,
          matrix4f32,
          0.3125F,
          y19,
          0.0F,
          0.1875F,
          v2,
          DEFAULT_UV14,
          uv,
          x14,
          y20,
          z14,
          floatValue2);
      matrix4f32 = matrix4fArray[Math.max(index2 - 1, 0)];
      float y21 = index2 * 0.0625F;
      float z15 = capeVector49.z;
      float y22 = capeVector49.y;
      float x15 = capeVector49.x;
      int DEFAULT_UV15 = OverlayTexture.DEFAULT_UV;
      CapeVertices.applyCapeVertices(
          vertexConsumer,
          matrix4f32,
          0.3125F,
          y21,
          0.0F,
          0.1875F,
          v,
          DEFAULT_UV15,
          uv,
          x15,
          y22,
          z15,
          floatValue2);
      matrix4f32 = matrix4fArray[Math.max(index2 - 1, 0)];
      float y23 = index2 * 0.0625F;
      float z16 = capeVector49.z;
      float y24 = capeVector49.y;
      float x16 = capeVector49.x;
      int DEFAULT_UV16 = OverlayTexture.DEFAULT_UV;
      CapeVertices.applyCapeVertices(
          vertexConsumer,
          matrix4f32,
          0.3125F,
          y23,
          -0.0625F,
          0.171875F,
          v,
          DEFAULT_UV16,
          uv,
          x16,
          y24,
          z16,
          floatValue2);
      CapeVector capeVector56 =
          capeVectorArray[index2]
              .clone()
              .computeCapeVector(capeVectorArray[Math.max(index2 - 1, 0)])
              .getCapeVector();
      CapeVector capeVector57 =
          capeVectorArray[index2]
              .clone()
              .computeCapeVector(capeVectorArray[Math.min(index2 + 1, 15)])
              .getCapeVector();
      matrix4f32 = matrix4fArray[Math.max(index2 - 1, 0)];
      float y25 = index2 * 0.0625F;
      float z17 = capeVector56.z;
      float y26 = capeVector56.y;
      float x17 = capeVector56.x;
      int DEFAULT_UV17 = OverlayTexture.DEFAULT_UV;
      CapeVertices.applyCapeVertices(
          vertexConsumer,
          matrix4f32,
          0.3125F,
          y25,
          -0.0625F,
          0.171875F,
          v,
          DEFAULT_UV17,
          uv,
          x17,
          y26,
          z17,
          floatValue2);
      matrix4f32 = matrix4fArray[Math.max(index2 - 1, 0)];
      float y27 = index2 * 0.0625F;
      float z18 = capeVector56.z;
      float y28 = capeVector56.y;
      float x18 = capeVector56.x;
      int DEFAULT_UV18 = OverlayTexture.DEFAULT_UV;
      CapeVertices.applyCapeVertices(
          vertexConsumer,
          matrix4f32,
          -0.3125F,
          y27,
          -0.0625F,
          0.015625F,
          v,
          DEFAULT_UV18,
          uv,
          x18,
          y28,
          z18,
          floatValue2);
      matrix4f32 = matrix4fArray[index2];
      float y29 = (index2 + 1) * 0.0625F;
      float z19 = capeVector57.z;
      float y30 = capeVector57.y;
      float x19 = capeVector57.x;
      int DEFAULT_UV19 = OverlayTexture.DEFAULT_UV;
      CapeVertices.applyCapeVertices(
          vertexConsumer,
          matrix4f32,
          -0.3125F,
          y29,
          -0.0625F,
          0.015625F,
          v2,
          DEFAULT_UV19,
          uv,
          x19,
          y30,
          z19,
          floatValue2);
      matrix4f32 = matrix4fArray[index2];
      float y31 = (index2 + 1) * 0.0625F;
      float z20 = capeVector57.z;
      float y32 = capeVector57.y;
      float x20 = capeVector57.x;
      int DEFAULT_UV20 = OverlayTexture.DEFAULT_UV;
      CapeVertices.applyCapeVertices(
          vertexConsumer,
          matrix4f32,
          0.3125F,
          y31,
          -0.0625F,
          0.171875F,
          v2,
          DEFAULT_UV20,
          uv,
          x20,
          y32,
          z20,
          floatValue2);
      capeVector56 =
          capeVectorArray2[index2]
              .clone()
              .computeCapeVector(capeVectorArray2[Math.max(index2 - 1, 0)])
              .getCapeVector();
      capeVector57 =
          capeVectorArray2[index2]
              .clone()
              .computeCapeVector(capeVectorArray2[Math.min(index2 + 1, 15)])
              .getCapeVector();
      matrix4f32 = matrix4fArray[Math.max(index2 - 1, 0)];
      float y33 = index2 * 0.0625F;
      float z21 = capeVector56.z;
      float y34 = capeVector56.y;
      float x21 = capeVector56.x;
      int DEFAULT_UV21 = OverlayTexture.DEFAULT_UV;
      CapeVertices.applyCapeVertices(
          vertexConsumer,
          matrix4f32,
          0.3125F,
          y33,
          0.0F,
          0.1875F,
          v,
          DEFAULT_UV21,
          uv,
          x21,
          y34,
          z21,
          floatValue2);
      matrix4f32 = matrix4fArray[Math.max(index2 - 1, 0)];
      float y35 = index2 * 0.0625F;
      float z22 = capeVector56.z;
      float y36 = capeVector56.y;
      float x22 = capeVector56.x;
      int DEFAULT_UV22 = OverlayTexture.DEFAULT_UV;
      CapeVertices.applyCapeVertices(
          vertexConsumer,
          matrix4f32,
          -0.3125F,
          y35,
          0.0F,
          0.34375F,
          v,
          DEFAULT_UV22,
          uv,
          x22,
          y36,
          z22,
          floatValue2);
      matrix4f32 = matrix4fArray[index2];
      float y37 = (index2 + 1) * 0.0625F;
      float z23 = capeVector57.z;
      float y38 = capeVector57.y;
      float x23 = capeVector57.x;
      int DEFAULT_UV23 = OverlayTexture.DEFAULT_UV;
      CapeVertices.applyCapeVertices(
          vertexConsumer,
          matrix4f32,
          -0.3125F,
          y37,
          0.0F,
          0.34375F,
          v2,
          DEFAULT_UV23,
          uv,
          x23,
          y38,
          z23,
          floatValue2);
      matrix4f32 = matrix4fArray[index2];
      float y39 = (index2 + 1) * 0.0625F;
      float z24 = capeVector57.z;
      float y40 = capeVector57.y;
      float x24 = capeVector57.x;
      int DEFAULT_UV24 = OverlayTexture.DEFAULT_UV;
      CapeVertices.applyCapeVertices(
          vertexConsumer,
          matrix4f32,
          0.3125F,
          y39,
          0.0F,
          0.1875F,
          v2,
          DEFAULT_UV24,
          uv,
          x24,
          y40,
          z24,
          floatValue2);
    }
  }

  private float canINSTANCE(int intValue, boolean flag) {
    if (!BetterMinecraftModule.canINSTANCEAndEnabledForBetterMinecraftModule()) {
      return 0.0F;
    }
    long longValue = (long) (System.currentTimeMillis() / (flag ? 9.0 : 3.0) * 0.5) % f;
    float floatValue = (intValue + 1) / 16.0F;
    return (float) (Math.sin(Math.toRadians(floatValue * 360.0F - (float) longValue)) * 3.5);
  }

  private static MatrixStack copy(Entry entry) {
    MatrixStack matrixStack = new MatrixStack();
    matrixStack.peek().copy(entry);
    return matrixStack;
  }

  private void canSimulation(
      MatrixStack matrixStack, CapeMath capeMath, float floatValue, int commandSuggestionScroll) {
    WaveyCapesClient.ensureInitialized();
    if (WaveyCapesClient.config.capeMovement != CapeMovement.VANILLA) {
      SmoothCapeRenderer smoothCapeRenderer = this;
      if (smoothCapeRenderer.canSimulation(capeMath)) {
        smoothCapeRenderer = this;
        this.translate(matrixStack, capeMath, floatValue, commandSuggestionScroll);
        return;
      }
    }
    PlayerEntityRenderState playerEntityRenderState = capeMath.getPlayerEntityRenderState();
    matrixStack.push();
    matrixStack.translate(0.0, 0.0, 0.125);
    PlayerLikeEntity playerLikeEntity = capeMath.getPlayerLikeEntity();
    RotationAxis ROTATION_AXIS = CapeRotationAxes.ROTATION_AXIS;
    float floatValue2 =
        6.0F + playerEntityRenderState.field_53537 / 2.0F + playerEntityRenderState.field_53536;
    boolean submergedInWater = playerLikeEntity.isSubmergedInWater();
    matrixStack.multiply(
        ROTATION_AXIS.rotationDegrees(
            floatValue2 + this.canINSTANCE(commandSuggestionScroll, submergedInWater)));
    matrixStack.multiply(
        CapeRotationAxes.primaryROTATION_AXIS.rotationDegrees(
            playerEntityRenderState.field_53538 / 2.0F));
    matrixStack.multiply(
        CapeRotationAxes.ROTATION_AXISRotationAxis.rotationDegrees(
            180.0F - playerEntityRenderState.field_53538 / 2.0F));
  }

  private static CapeVector getTransform(
      Matrix4f matrix4f,
      Matrix4f matrix4f2,
      Matrix4f matrix4f3,
      CapeVector capeVector,
      CapeVector capeVector2,
      CapeVector capeVector3,
      boolean flag) {
    CapePhysics capePhysics = new CapePhysics(capeVector.x, capeVector.y, capeVector.z, 1.0F);
    CapeVector capeVector4 = getTransform(matrix4f, capePhysics).getCapeVector();
    CapePhysics capePhysics2 = new CapePhysics(capeVector2.x, capeVector2.y, capeVector2.z, 1.0F);
    CapeVector capeVector5 = getTransform(matrix4f2, capePhysics2).getCapeVector();
    CapePhysics capePhysics3 = new CapePhysics(capeVector3.x, capeVector3.y, capeVector3.z, 1.0F);
    CapeVector capeVector6 = getTransform(matrix4f3, capePhysics3).getCapeVector();
    WaveyCapesClient.ensureInitialized();
    capeVector5.computeCapeVectorWithCapeVector(capeVector4);
    capeVector6.computeCapeVectorWithCapeVector(capeVector4);
    capeVector5.computeCapeVectorForCapeVector(capeVector6);
    capeVector5.computeAmount();
    return flag ? capeVector5.computeCapeVector(-1.0F) : capeVector5;
  }

  private void translate(
      MatrixStack matrixStack, CapeMath capeMath, float floatValue, int commandSuggestionScroll) {
    PlayerLikeEntity playerLikeEntity = capeMath.getPlayerLikeEntity();
    WaveyCapesClient.ensureInitialized();
    CapeSimulation simulation = ((CapeHolder) playerLikeEntity).getSimulation();
    matrixStack.push();
    matrixStack.translate(0.0, 0.0, 0.125);
    float floatValue2 =
        simulation.getPoints().get(commandSuggestionScroll).getLerpX(floatValue)
            - simulation.getPoints().get(0).getLerpX(floatValue);
    if (floatValue2 > 0.0F) {
      floatValue2 = 0.0F;
    }
    float floatValue3 =
        simulation.getPoints().get(0).getLerpY(floatValue)
            - commandSuggestionScroll
            - simulation.getPoints().get(commandSuggestionScroll).getLerpY(floatValue);
    float floatValue4 =
        simulation.getPoints().get(0).getLerpZ(floatValue)
            - simulation.getPoints().get(commandSuggestionScroll).getLerpZ(floatValue);
    SmoothCapeRenderer smoothCapeRenderer = this;
    float points = this.getPoints(floatValue, commandSuggestionScroll, simulation);
    boolean submergedInWater = playerLikeEntity.isSubmergedInWater();
    smoothCapeRenderer = this;
    float floatValue5 = this.canINSTANCE(commandSuggestionScroll, submergedInWater);
    matrixStack.multiply(CapeRotationAxes.ROTATION_AXIS.rotationDegrees(6.0F + floatValue5));
    matrixStack.multiply(CapeRotationAxes.primaryROTATION_AXIS.rotationDegrees(0.0F));
    matrixStack.multiply(CapeRotationAxes.ROTATION_AXISRotationAxis.rotationDegrees(180.0F));
    matrixStack.translate(-floatValue4 / 16.0F, floatValue3 / 16.0F, floatValue2 / 16.0F);
    matrixStack.translate(0.0, 0.03, -0.03);
    matrixStack.translate(
        0.0F, commandSuggestionScroll * 1.0F / 16.0F, commandSuggestionScroll * 0 / 16);
    matrixStack.multiply(CapeRotationAxes.ROTATION_AXIS.rotationDegrees(-points));
    matrixStack.translate(
        0.0F, -commandSuggestionScroll * 1.0F / 16.0F, -commandSuggestionScroll * 0 / 16);
    matrixStack.translate(0.0, -0.03, 0.03);
  }

  private boolean canSimulationForLogger(CapeMath capeMath) {
    WaveyCapesClient.ensureInitialized();
    CapeHolder capeHolder = (CapeHolder) capeMath.getPlayerLikeEntity();
    if (capeHolder == null) {
      return false;
    }
    if (WaveyCapes.enabled) {
      return true;
    }
    try {
      capeHolder.getSimulationAndCanClass();
    } catch (Throwable failure) {
      WaveyCapes.enabled = true;
      WaveyCapes.logger.error(elementCodec, failure);
    }
    return true;
  }

  public void render(
      CapeMath capeMath,
      MatrixStack matrices,
      OrderedRenderCommandQueue orderedRenderCommandQueue,
      int intValue,
      float floatValue) {
    WaveyCapesClient.ensureInitialized();
    SmoothCapeRenderer smoothCapeRenderer = this;
    CapeRenderer capeRenderer = this.matchesState(capeMath);
    if (capeRenderer != null) {
      smoothCapeRenderer = this;
      if (smoothCapeRenderer.canSimulationForLogger(capeMath)) {
        RenderLayer renderType = capeRenderer.getRenderType(capeMath);
        if (renderType != null) {
          boolean flag;
          if (WaveyCapes.config.capeStyle == CapeStyle.SMOOTH) {
            capeRenderer.vanillaUvValues();
            flag = true;
          } else {
            flag = false;
          }
          boolean flag2 = flag;
          int uv = intValue;
          float floatValue2 = floatValue;
          CapeMath capeMath2 = capeMath;
          orderedRenderCommandQueue.submitCustom(
              matrices,
              renderType,
              (entry, vertices) -> {
                WaveyCapesClient.ensureInitialized();
                MatrixStack matrices2 = copy(entry);
                if (flag2) {
                  this.getPositionMatrix(matrices2, vertices, capeMath2, floatValue2, uv);
                } else {
                  ModelPart[] modelPartArray2 = this.modelPartArray;
                  for (int index = 0; index < 16; index++) {
                    ModelPart modelPart = modelPartArray2[index];
                    this.canSimulation(matrices2, capeMath2, floatValue2, index);
                    capeRenderer.render(
                        capeMath2,
                        index,
                        modelPart,
                        matrices2,
                        vertices,
                        uv,
                        OverlayTexture.DEFAULT_UV);
                    matrices2.pop();
                  }
                }
              });
        }
      }
    }
  }

  private float getPoints(
      float floatValue, int commandSuggestionScroll, CapeSimulation capeSimulation) {
    if (commandSuggestionScroll == 15) {
      return this.getPoints(floatValue, (commandSuggestionScroll - 1), capeSimulation);
    } else {
      CapeVector lerpXWithAmount =
          capeSimulation.getPoints().get(commandSuggestionScroll).getLerpXWithAmount(floatValue);
      CapeVector lerpXWithAmount2 =
          capeSimulation
              .getPoints()
              .get(commandSuggestionScroll + 1)
              .getLerpXWithAmount(floatValue);
      return (float) this.computeCapeVector(lerpXWithAmount, lerpXWithAmount2);
    }
  }

  static {
    vanillaCapeRenderer = new VanillaCapeRenderer();
  }
}
