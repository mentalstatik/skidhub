package water.client.internal;

import com.mojang.blaze3d.pipeline.RenderPipeline;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.gui.ScreenRect;
import net.minecraft.client.gui.render.state.SimpleGuiElementRenderState;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.texture.TextureSetup;
import org.joml.Matrix3x2f;

final class ImageRenderState implements SimpleGuiElementRenderState {
  private final Matrix3x2f matrix;
  private final ImageTexture imageTexture;
  private final ScreenRect scissorArea;
  private final boolean setup;
  private final List<ImageVertexLayout> imageVertexLayouts = new ArrayList<>(16);
  private float amount;
  private float primaryAmount;
  private float rainGradient;
  private float rainGradientAmount;
  private final boolean enabled;

  ImageRenderState(
      Matrix3x2f mat, ImageTexture imageTexture2, ScreenRect scissorArea2, boolean setup2) {
    this(mat, imageTexture2, scissorArea2, setup2, false);
  }

  ImageRenderState(
      Matrix3x2f mat,
      ImageTexture imageTexture2,
      ScreenRect scissorArea2,
      boolean setup2,
      boolean enabled2) {
    this.amount = Float.MAX_VALUE;
    this.primaryAmount = Float.MAX_VALUE;
    this.rainGradient = -3.4028235E38F;
    this.rainGradientAmount = -3.4028235E38F;
    this.enabled = enabled2;
    this.matrix = new Matrix3x2f(mat);
    this.imageTexture = imageTexture2;
    this.scissorArea = scissorArea2;
    this.setup = setup2;
  }

  void add(ImageVertexLayout imageVertexLayout) {
    this.imageVertexLayouts.add(imageVertexLayout);
    this.updateAmount(imageVertexLayout);
  }

  private void updateAmount(float floatValue, float floatValue2) {
    this.amount = Math.min(this.amount, floatValue);
    this.primaryAmount = Math.min(this.primaryAmount, floatValue2);
    this.rainGradient = Math.max(this.rainGradient, floatValue);
    this.rainGradientAmount = Math.max(this.rainGradientAmount, floatValue2);
  }

  @Override
  public ScreenRect bounds() {
    ImageRenderer.ensureInitialized();
    if (this.imageVertexLayouts.isEmpty()) {
      return new ScreenRect(0, 0, 1, 1);
    }
    int sameAxis = (int) Math.floor(this.amount);
    int otherAxis = (int) Math.floor(this.primaryAmount);
    int width = Math.max(1, (int) Math.ceil(this.rainGradient - this.amount));
    int height = Math.max(1, (int) Math.ceil(this.rainGradientAmount - this.primaryAmount));
    ScreenRect screenRect = new ScreenRect(sameAxis, otherAxis, width, height);
    ScreenRect other = screenRect.transformEachVertex(this.matrix);
    if (this.scissorArea == null) {
      screenRect = other;
    } else {
      screenRect = this.scissorArea.intersection(other);
    }
    return screenRect;
  }

  @Override
  public RenderPipeline pipeline() {
    return this.enabled
        ? ImageRenderer.pipelineImageAdditiveRenderPipeline
        : ImageRenderer.pipelineImageRenderPipeline;
  }

  @Override
  public ScreenRect scissorArea() {
    return this.scissorArea;
  }

  @Override
  public TextureSetup textureSetup() {
    return this.imageTexture.setup(this.setup);
  }

  @Override
  public void setupVertices(VertexConsumer setupVertices2) {
    ImageRenderer.ensureInitialized();
    for (ImageVertexLayout imageVertexLayout : this.imageVertexLayouts) {
      int intValue = ImageRenderer.getImageRenderer().reserve(imageVertexLayout);
      if (intValue >= 0) {
        float amount2 = imageVertexLayout.amount;
        float primaryAmount2 = imageVertexLayout.primaryAmount;
        float floatValue = imageVertexLayout.amount + imageVertexLayout.intensity;
        float floatValue2 = imageVertexLayout.primaryAmount + imageVertexLayout.intensityAmount;
        float v = imageVertexLayout.v;
        float u = imageVertexLayout.u;
        ImageRenderState imageRenderState = this;
        VertexConsumer vertexConsumer = setupVertices2;
        ImageVertexLayout imageVertexLayout2 = imageVertexLayout;
        this.isFinite(
            setupVertices2, imageVertexLayout, amount2, primaryAmount2, u, v, 0, 0, intValue);
        float vAmount = imageVertexLayout.vAmount;
        float u2 = imageVertexLayout.u;
        imageRenderState = this;
        vertexConsumer = setupVertices2;
        imageVertexLayout2 = imageVertexLayout;
        this.isFinite(
            setupVertices2, imageVertexLayout, amount2, floatValue2, u2, vAmount, 0, 255, intValue);
        float vAmount2 = imageVertexLayout.vAmount;
        float uAmount = imageVertexLayout.uAmount;
        imageRenderState = this;
        vertexConsumer = setupVertices2;
        imageVertexLayout2 = imageVertexLayout;
        this.isFinite(
            setupVertices2,
            imageVertexLayout,
            floatValue,
            floatValue2,
            uAmount,
            vAmount2,
            255,
            255,
            intValue);
        float v2 = imageVertexLayout.v;
        float uAmount2 = imageVertexLayout.uAmount;
        imageRenderState = this;
        vertexConsumer = setupVertices2;
        imageVertexLayout2 = imageVertexLayout;
        this.isFinite(
            setupVertices2,
            imageVertexLayout,
            floatValue,
            primaryAmount2,
            uAmount2,
            v2,
            255,
            0,
            intValue);
      }
    }
  }

  private void isFinite(
      VertexConsumer vertexConsumer,
      ImageVertexLayout imageVertexLayout,
      float floatValue,
      float floatValue2,
      float u,
      float v,
      int red,
      int green,
      int intValue) {
    ImageVertexLayout imageVertexLayout2 = imageVertexLayout;
    float x = isFinite(imageVertexLayout, floatValue, floatValue2);
    imageVertexLayout2 = imageVertexLayout;
    float y = isFiniteWithImageVertexLayoutAmountAmount(imageVertexLayout, floatValue, floatValue2);
    vertexConsumer
        .vertex(this.matrix, x, y)
        .texture(u, v)
        .color(red, green, 255, 255)
        .lineWidth(intValue + 1);
  }

  private void updateAmount(ImageVertexLayout imageVertexLayout) {
    float amount2 = imageVertexLayout.amount;
    float primaryAmount2 = imageVertexLayout.primaryAmount;
    float floatValue = imageVertexLayout.amount + imageVertexLayout.intensity;
    float floatValue2 = imageVertexLayout.primaryAmount + imageVertexLayout.intensityAmount;
    ImageVertexLayout imageVertexLayout2 = imageVertexLayout;
    float floatValue3 = isFinite(imageVertexLayout, amount2, primaryAmount2);
    ImageVertexLayout imageVertexLayout4 = imageVertexLayout;
    float floatValue4 =
        isFiniteWithImageVertexLayoutAmountAmount(imageVertexLayout, amount2, primaryAmount2);
    ImageRenderState imageRenderState = this;
    this.updateAmount(floatValue3, floatValue4);
    imageVertexLayout2 = imageVertexLayout;
    float floatValue6 = isFinite(imageVertexLayout, amount2, floatValue2);
    imageVertexLayout4 = imageVertexLayout;
    floatValue4 =
        isFiniteWithImageVertexLayoutAmountAmount(imageVertexLayout, amount2, floatValue2);
    imageRenderState = this;
    this.updateAmount(floatValue6, floatValue4);
    imageVertexLayout2 = imageVertexLayout;
    float floatValue8 = isFinite(imageVertexLayout, floatValue, floatValue2);
    imageVertexLayout4 = imageVertexLayout;
    floatValue4 =
        isFiniteWithImageVertexLayoutAmountAmount(imageVertexLayout, floatValue, floatValue2);
    imageRenderState = this;
    this.updateAmount(floatValue8, floatValue4);
    imageVertexLayout2 = imageVertexLayout;
    float floatValue10 = isFinite(imageVertexLayout, floatValue, primaryAmount2);
    imageVertexLayout4 = imageVertexLayout;
    floatValue4 =
        isFiniteWithImageVertexLayoutAmountAmount(imageVertexLayout, floatValue, primaryAmount2);
    imageRenderState = this;
    this.updateAmount(floatValue10, floatValue4);
  }

  private static float isFinite(
      ImageVertexLayout imageVertexLayout, float floatValue, float floatValue2) {
    ImageRenderer.ensureInitialized();
    float secondaryAmount = imageVertexLayout.secondaryAmount;
    if (secondaryAmount != 0.0F && Float.isFinite(secondaryAmount)) {
      double doubleValue = Math.toRadians(secondaryAmount);
      float floatValue3 = floatValue - imageVertexLayout.tertiaryAmount;
      float floatValue4 = floatValue2 - imageVertexLayout.quaternaryAmount;
      return imageVertexLayout.tertiaryAmount
          + (float) (floatValue3 * Math.cos(doubleValue) - floatValue4 * Math.sin(doubleValue));
    } else {
      return floatValue;
    }
  }

  private static float isFiniteWithImageVertexLayoutAmountAmount(
      ImageVertexLayout imageVertexLayout, float floatValue, float floatValue2) {
    ImageRenderer.ensureInitialized();
    float secondaryAmount = imageVertexLayout.secondaryAmount;
    if (secondaryAmount != 0.0F && Float.isFinite(secondaryAmount)) {
      double doubleValue = Math.toRadians(secondaryAmount);
      float floatValue3 = floatValue - imageVertexLayout.tertiaryAmount;
      float floatValue4 = floatValue2 - imageVertexLayout.quaternaryAmount;
      return imageVertexLayout.quaternaryAmount
          + (float) (floatValue3 * Math.sin(doubleValue) + floatValue4 * Math.cos(doubleValue));
    } else {
      return floatValue2;
    }
  }
}
