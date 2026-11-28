package water.client.mixin;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.hud.InGameHud;
import net.minecraft.client.render.RenderTickCounter;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import water.client.internal.CustomHotbarModule;
import water.client.internal.GuiTransforms;
import water.client.internal.Render2D;
import water.client.legacy.module.ItemHighlightModule;

@org.spongepowered.asm.mixin.Mixin(InGameHud.class)
public abstract class InGameHudHotbarHighlightBackgroundMixin {
  @Inject(method = "renderHotbarItem", at = @At("HEAD"), require = 0)
  private void waterclient_hotbarHighlightBackground(
      DrawContext drawContext,
      int x1,
      int y1,
      RenderTickCounter renderTickCounter,
      PlayerEntity playerEntity,
      ItemStack itemStack,
      int intValue,
      CallbackInfo callbackInfo) {
    if (drawContext != null && itemStack != null && !itemStack.isEmpty()) {
      ItemHighlightModule instanceForINSTANCE = ItemHighlightModule.getINSTANCEForINSTANCE();
      if (instanceForINSTANCE != null) {
        int enabled = instanceForINSTANCE.isEnabled(itemStack);
        if (enabled != 0) {
          if (CustomHotbarModule.canCustomHotbarModule()) {
            float xy = GuiTransforms.getWindow() / 2.0F;
            drawContext.getMatrices().pushMatrix();
            drawContext.getMatrices().scale(xy);
            Render2D.getBatchedBlurRenderer(drawContext);
            float x = x1;
            float y = y1;
            instanceForINSTANCE.getINSTANCE(x, y, enabled);
            Render2D.flush();
            drawContext.getMatrices().popMatrix();
          } else {
            instanceForINSTANCE.applyItemHighlightModule(drawContext, x1, y1, enabled);
          }
        }
      }
    }
  }
}
