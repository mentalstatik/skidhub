package su.catlean.mixin.render;

import com.mojang.blaze3d.systems.RenderSystem;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.render.GuiRenderer;
import net.minecraft.client.gui.render.pip.PictureInPictureRenderer;
import net.minecraft.client.renderer.feature.FeatureRenderDispatcher;
import net.minecraft.client.renderer.state.gui.GuiRenderState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import su.catlean.event.events.render.Release2DEvent;
import su.catlean.event.events.render.Render2DEvent;
import su.catlean.event.events.render.RenderScreenEvent;

@Mixin({GuiRenderer.class})
public abstract class GuiRendererMixin {
   @Unique
   private static boolean catlean$constructingRenderer;
   @Unique
   private boolean catlean$auxiliaryRenderer;
   @Unique
   private GuiRenderState catlean$renderState;
   @Unique
   private GuiRenderer catlean$renderer;

   public GuiRendererMixin() {
   }

   @Inject(
      method = {"<init>"},
      at = {@At("RETURN")}
   )
   private void catlean$init(GuiRenderState var1, FeatureRenderDispatcher var2, List<PictureInPictureRenderer<?>> var3, CallbackInfo var4) {
      if (catlean$constructingRenderer) {
         this.catlean$auxiliaryRenderer = true;
      } else {
         this.catlean$renderState = new GuiRenderState();
         catlean$constructingRenderer = true;

         try {
            this.catlean$renderer = new GuiRenderer(this.catlean$renderState, var2, var3);
         } finally {
            catlean$constructingRenderer = false;
         }
      }
   }

   @Inject(
      method = {"render"},
      at = {@At("TAIL")}
   )
   private void catlean$render(CallbackInfo var1) {
      if (!this.catlean$auxiliaryRenderer) {
         Minecraft minecraft = Minecraft.getInstance();
         int i = (int)minecraft.mouseHandler.getScaledXPos(minecraft.getWindow());
         int j = (int)minecraft.mouseHandler.getScaledYPos(minecraft.getWindow());
         float f = minecraft.getDeltaTracker().getGameTimeDeltaTicks();
         GuiGraphicsExtractor guigraphicsextractor = new GuiGraphicsExtractor(minecraft, this.catlean$renderState, i, j);
         RenderSystem.getDevice().createCommandEncoder().clearDepthTexture(minecraft.gameRenderer.mainRenderTarget().getDepthTexture(), 1.0);
         if (minecraft.player != null && minecraft.level != null) {
            Render2DEvent.INSTANCE.call(guigraphicsextractor);
         }

         RenderScreenEvent.INSTANCE.call(guigraphicsextractor, i, j, f);
         this.catlean$renderer.render();
         this.catlean$renderer.endFrame();
         Release2DEvent.INSTANCE.call();
      }
   }
}
