package dev.sober.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import dev.sober.gui.ScreenStyle;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.multiplayer.MultiplayerServerListWidget.ServerEntry;
import net.minecraft.util.Identifier;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(ServerEntry.class)
public abstract class ServerEntryMixin {
   @WrapOperation(method = "render", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/DrawContext;fill(IIIII)V"), require = 0)
   private void sober$overlay(DrawContext context, int x1, int y1, int x2, int y2, int color, Operation<Void> original) {
      if (ScreenStyle.screens() && x2 - x1 == 32 && y2 - y1 == 32) {
         ScreenStyle.serverIconOverlay(context, x1, y1);
      } else {
         original.call(new Object[]{context, x1, y1, x2, y2, color});
      }
   }

   @WrapOperation(
      method = "render",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/DrawContext;drawGuiTexture(Lcom/mojang/blaze3d/pipeline/RenderPipeline;Lnet/minecraft/util/Identifier;IIII)V"),
      require = 0
   )
   private void sober$sprites(DrawContext context, RenderPipeline pipeline, Identifier sprite, int x, int y, int width, int height, Operation<Void> original) {
      String path = sprite.getPath();
      if (ScreenStyle.screens() && width == 32 && path.startsWith("server_list/") && (path.contains("join") || path.contains("move_"))) {
         ScreenStyle.serverIconSprite(context, x, y, path);
      } else {
         original.call(new Object[]{context, pipeline, sprite, x, y, width, height});
      }
   }
}
