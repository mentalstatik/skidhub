package water.client.mixin;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.widget.ClickableWidget;
import net.minecraft.client.gui.widget.PressableWidget;
import net.minecraft.text.Text;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import water.client.internal.GlassCommand;
import water.client.internal.GuiColorMath;
import water.client.internal.GuiTransforms;
import water.client.internal.Render2D;

@org.spongepowered.asm.mixin.Mixin(PressableWidget.class)
public abstract class PressableWidgetMixin extends ClickableWidget {
  @Unique private float water$hover;
  @Unique private long water$lastFrame;

  protected PressableWidgetMixin(int x, int y, int width, int height, Text message) {
    super(x, y, width, height, message);
  }

  @Inject(method = "drawButton", at = @At("HEAD"), cancellable = true)
  private void water$glassButton(DrawContext drawContext, CallbackInfo callbackInfo) {
    float width = this.getWidth();
    float height = this.getHeight();
    if (!(width <= 0.0F) && !(height <= 0.0F)) {
      float radiusTopLeft = Math.min(6.0F, Math.min(width, height) / 2.0F);
      boolean flag = this.active && this.isSelected();
      long water$lastFrame2 = System.nanoTime();
      float x;
      if (this.water$lastFrame == 0L) {
        x = 0.0F;
      } else {
        x = Math.min(0.1F, (float) (water$lastFrame2 - this.water$lastFrame) / 1.0E9F);
      }
      this.water$lastFrame = water$lastFrame2;
      this.water$hover =
          (this.water$hover
              + ((flag ? 1.0F : 0.0F) - this.water$hover) * (1.0F - (float) Math.exp(-x * 12.0F)));
      float floatValue2 = this.alpha * (this.active ? 1.0F : 0.5F);
      Render2D.getBatchedBlurRenderer(drawContext);
      drawContext.getMatrices().pushMatrix();
      try {
        float x2 = 1.0F / GuiTransforms.getWindowForGuiTransforms();
        drawContext.getMatrices().scaleLocal(x2, x2);
        if (false) {
          Render2D.applyRender2D(
              new GlassCommand(
                      this.getX(),
                      this.getY(),
                      width,
                      height,
                      radiusTopLeft,
                      radiusTopLeft,
                      radiusTopLeft,
                      radiusTopLeft,
                      -15195602,
                      floatValue2 * 0.0F,
                      4.0F,
                      -1596133377,
                      0.12F,
                      false,
                      0.0F,
                      0.0F,
                      0.5F,
                      0.0F)
                  .withBlurRadius(40.0F));
        }
        int intValue =
            GuiColorMath.clamp(-15656667, floatValue2 * (0.18F + 0.12F * this.water$hover));
        Render2D.applyRender2DWithAmountAmountAmount(
            this.getX(), this.getY(), width, height, radiusTopLeft, intValue);
        x = this.getX();
        float y = this.getY();
        Render2D.applyRender2D(
            x,
            y,
            width,
            height,
            radiusTopLeft,
            0.8F,
            GuiColorMath.clamp(-1641729, floatValue2 * (0.18F + 0.4F * this.water$hover)));
        float floatValue3 = (float) (System.nanoTime() / 1000000L % 8000L / 8000.0);
        if (floatValue3 < 0.18F) {
          float x3 =
              this.getX() + radiusTopLeft + (width - 2.0F * radiusTopLeft) * floatValue3 / 0.18F;
          Render2D.applyRender2DWithAmountAmountAmount(
              x3,
              this.getY() + 1,
              Math.min(12.0F, this.getX() + width - radiusTopLeft - x3),
              1.0F,
              0.5F,
              GuiColorMath.clamp(
                  -1, floatValue2 * 0.22F * (float) Math.sin(floatValue3 / 0.18F * Math.PI)));
        }
      } finally {
        drawContext.getMatrices().popMatrix();
      }
      callbackInfo.cancel();
    } else {
      callbackInfo.cancel();
    }
  }

  public static MatchException computeMatchException(MatchException matchException) {
    return matchException;
  }
}
