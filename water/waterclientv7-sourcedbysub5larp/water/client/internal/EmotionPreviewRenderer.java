package water.client.internal;

import com.mojang.blaze3d.textures.GpuTextureView;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.render.SpecialGuiElementRenderer;
import net.minecraft.client.gui.render.state.GuiRenderState;
import net.minecraft.client.render.DiffuseLighting.Type;
import net.minecraft.client.render.VertexConsumerProvider.Immediate;
import net.minecraft.client.render.command.RenderDispatcher;
import net.minecraft.client.render.entity.EntityRenderManager;
import net.minecraft.client.render.entity.EntityRenderer;
import net.minecraft.client.render.entity.state.EntityRenderState;
import net.minecraft.client.render.entity.state.LivingEntityRenderState;
import net.minecraft.client.render.state.CameraRenderState;
import net.minecraft.client.util.math.MatrixStack;
import org.joml.Matrix3x2f;
import org.joml.Quaternionf;

public final class EmotionPreviewRenderer extends SpecialGuiElementRenderer<EmotionPreviewState> {
  private static final String elementCodec = "waterclient emotion previews";

  public EmotionPreviewRenderer(Immediate vertexConsumers) {
    super(vertexConsumers);
  }

  @Override
  public Class<EmotionPreviewState> getElementClass() {
    return EmotionPreviewState.class;
  }

  @Override
  protected String getName() {
    return elementCodec;
  }

  @Override
  protected float getYOffset(int intValue, int intValue2) {
    return intValue / 2.0F;
  }

  protected void blitTexture(
      EmotionPreviewState emotionPreviewState, GuiRenderState guiRenderState) {
    GpuTextureView textureView =
        ((water.client.mixin.SpecialGuiElementRendererMixin)
                (water.client.mixin.SpecialGuiElementRendererMixin)
                    (water.client.mixin.SpecialGuiElementRendererMixin)
                        (water.client.mixin.SpecialGuiElementRendererMixin) (Object) this)
            .waterclient_textureView();
    if (textureView != null) {
      Matrix3x2f right = new Matrix3x2f(emotionPreviewState.pose());
      GuiTransforms.getWindow(right);
      SectorMaskRenderer.getSectorMaskRenderer()
          .submit(
              guiRenderState,
              right,
              new SectorMaskCommand(
                  emotionPreviewState.x,
                  emotionPreviewState.y,
                  emotionPreviewState.tertiaryAmount,
                  emotionPreviewState.innerRadius,
                  emotionPreviewState.outerRadius,
                  emotionPreviewState.emotions.size(),
                  emotionPreviewState.gapRadians,
                  emotionPreviewState.corner,
                  0.8F,
                  emotionPreviewState.hoverIndex,
                  emotionPreviewState.hoverGrow,
                  emotionPreviewState.hoverShrink,
                  emotionPreviewState.hoverZoom,
                  emotionPreviewState.ringRadius,
                  emotionPreviewState.cellWidth,
                  emotionPreviewState.cellHeight,
                  emotionPreviewState.columns,
                  emotionPreviewState.rows,
                  emotionPreviewState.alpha,
                  textureView),
              emotionPreviewState.scissorArea());
    }
  }

  protected void render(EmotionPreviewState emotionPreviewState, MatrixStack matrices) {
    MinecraftClient instance = MinecraftClient.getInstance();
    if (instance.player != null && !emotionPreviewState.emotions.isEmpty()) {
      instance.gameRenderer.getDiffuseLighting().setShaderLights(Type.ENTITY_IN_UI);
      EntityRenderManager entityRenderDispatcher = instance.getEntityRenderDispatcher();
      EntityRenderer renderer = entityRenderDispatcher.getRenderer(instance.player);
      RenderDispatcher entityRenderDispatcher2 = instance.gameRenderer.getEntityRenderDispatcher();
      Quaternionf quaternion = new Quaternionf().rotateZ(3.1415927F);
      float floatValue = emotionPreviewState.columns * emotionPreviewState.quaternaryAmount;
      float floatValue2 = emotionPreviewState.rows * emotionPreviewState.quinaryAmount;
      for (int index = 0; index < emotionPreviewState.emotions.size(); index++) {
        int intValue = index % emotionPreviewState.columns;
        int intValue2 = index / emotionPreviewState.columns;
        float x = (intValue + 0.5F) * emotionPreviewState.quaternaryAmount - floatValue * 0.5F;
        float y = (intValue2 + 0.5F) * emotionPreviewState.quinaryAmount - floatValue2 * 0.5F;
        Emotion emotion = emotionPreviewState.emotions.get(index);
        EmotionAnimator.quaternaryInitialize();
        EntityRenderState renderState;
        try {
          renderState = renderer.getAndUpdateRenderState(instance.player, 1.0F);
        } catch (RuntimeException failure) {
          continue;
        } finally {
          EmotionAnimator.quinaryInitialize();
        }
        renderState.light = 15728880;
        renderState.outlineColor = 0;
        renderState.shadowPieces.clear();
        if (renderState instanceof LivingEntityRenderState livingEntityRenderState) {
          livingEntityRenderState.bodyYaw = 180.0F;
          livingEntityRenderState.relativeHeadYaw = 0.0F;
          livingEntityRenderState.pitch = 0.0F;
          livingEntityRenderState.width =
              livingEntityRenderState.width / livingEntityRenderState.baseScale;
          livingEntityRenderState.height =
              livingEntityRenderState.height / livingEntityRenderState.baseScale;
          livingEntityRenderState.baseScale = 1.0F;
        }
        float height = renderState.height;
        CameraRenderState cameraState = new CameraRenderState();
        cameraState.orientation = new Quaternionf().rotateY(3.1415927F);
        matrices.push();
        matrices.translate(x, y, 0.0F);
        matrices.scale(
            emotionPreviewState.primaryAmount,
            emotionPreviewState.primaryAmount,
            emotionPreviewState.primaryAmount);
        matrices.translate(0.0F, height * 0.5F + emotionPreviewState.secondaryAmount, 0.0F);
        matrices.multiply(quaternion);
        entityRenderDispatcher.render(
            renderState, cameraState, 0.0, 0.0, 0.0, matrices, entityRenderDispatcher2.getQueue());
        entityRenderDispatcher2.render();
        matrices.pop();
      }
    }
  }
}
