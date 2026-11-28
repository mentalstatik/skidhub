package dev.sober.mixin.feature;

import com.mojang.blaze3d.systems.RenderPass;
import dev.sober.util.FractionalGuiScale;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.ScreenRect;
import net.minecraft.client.gui.render.GuiRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(GuiRenderer.class)
public abstract class GuiScissorMixin {
   @Inject(method = "enableScissor(Lnet/minecraft/client/gui/ScreenRect;Lcom/mojang/blaze3d/systems/RenderPass;)V", at = @At("HEAD"), cancellable = true)
   private void sober$fractionalScissor(ScreenRect rect, RenderPass pass, CallbackInfo ci) {
      MinecraftClient mc = MinecraftClient.getInstance();
      double scale = FractionalGuiScale.uncorrectedScale(mc);
      if (!(scale <= 0.0)) {
         int height = mc.getWindow().getFramebufferHeight();
         int left = (int)Math.round(rect.getLeft() * scale);
         int bottom = (int)Math.round(height - rect.getBottom() * scale);
         int width = Math.max(0, (int)Math.round(rect.width() * scale));
         int tall = Math.max(0, (int)Math.round(rect.height() * scale));
         pass.enableScissor(left, bottom, width, tall);
         ci.cancel();
      }
   }
}
