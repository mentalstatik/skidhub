package water.client.mixin;

import com.mojang.blaze3d.pipeline.RenderPipeline;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.hud.InGameHud;
import net.minecraft.client.render.RenderTickCounter;
import net.minecraft.util.Identifier;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import water.client.internal.CustomHotbarModule;

@org.spongepowered.asm.mixin.Mixin(InGameHud.class)
public abstract class InGameHudMixin {
  @Shadow @Final private static Identifier HOTBAR_TEXTURE;
  @Shadow @Final private static Identifier HOTBAR_SELECTION_TEXTURE;
  @Shadow @Final private static Identifier HOTBAR_OFFHAND_LEFT_TEXTURE;
  @Shadow @Final private static Identifier HOTBAR_OFFHAND_RIGHT_TEXTURE;

  @Inject(method = "renderHotbar", at = @At("HEAD"), require = 0)
  private void waterclient_renderCustomHotbar(
      DrawContext drawContext, RenderTickCounter renderTickCounter, CallbackInfo callbackInfo) {
    CustomHotbarModule instance = CustomHotbarModule.isInstance();
    if (instance != null && instance.isEnabled()) {
      instance.getMatrices(drawContext);
    }
  }

  @Redirect(
      method = "renderHotbar",
      at =
          @At(
              value = "INVOKE",
              target =
                  "Lnet/minecraft/client/gui/DrawContext;drawGuiTexture(Lcom/mojang/blaze3d/pipeline/RenderPipeline;Lnet/minecraft/util/Identifier;IIII)V"),
      require = 0)
  private void waterclient_replaceHotbarSprites(
      DrawContext drawContext,
      RenderPipeline pipeline,
      Identifier sprite,
      int x,
      int y,
      int width,
      int height) {
    if (!CustomHotbarModule.canCustomHotbarModule() || !isHotbarFrame(sprite)) {
      drawContext.drawGuiTexture(pipeline, sprite, x, y, width, height);
    }
  }

  private static boolean isHotbarFrame(Identifier identifier) {
    return HOTBAR_TEXTURE.equals(identifier)
        || HOTBAR_SELECTION_TEXTURE.equals(identifier)
        || HOTBAR_OFFHAND_LEFT_TEXTURE.equals(identifier)
        || HOTBAR_OFFHAND_RIGHT_TEXTURE.equals(identifier);
  }
}
