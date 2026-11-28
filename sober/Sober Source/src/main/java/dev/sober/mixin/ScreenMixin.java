package dev.sober.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import dev.sober.gui.Backdrop;
import dev.sober.gui.ScreenStyle;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import org.joml.Matrix3x2fStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Screen.class)
public abstract class ScreenMixin {
   @Shadow
   protected MinecraftClient client;
   @Shadow
   public int width;
   @Shadow
   public int height;
   @Unique
   private long sober$openedAt;

   private boolean sober$menu() {
      return this.client != null && this.client.world == null && ScreenStyle.screens();
   }

   @Inject(method = "init(II)V", at = @At("TAIL"), require = 0)
   private void sober$opened(int width, int height, CallbackInfo ci) {
      if (this.sober$openedAt == 0L) {
         this.sober$openedAt = System.nanoTime();
      }
   }

   @WrapOperation(
      method = "renderWithTooltip",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/screen/Screen;render(Lnet/minecraft/client/gui/DrawContext;IIF)V"),
      require = 0
   )
   private void sober$intro(Screen screen, DrawContext context, int mouseX, int mouseY, float delta, Operation<Void> original) {
      float p = ScreenStyle.intro(this.sober$openedAt, this.client, screen);
      if (p >= 1.0F) {
         original.call(new Object[]{screen, context, mouseX, mouseY, delta});
      } else {
         Matrix3x2fStack matrices = context.getMatrices();
         matrices.pushMatrix();
         matrices.translate(0.0F, 10.0F * (1.0F - p));

         try {
            original.call(new Object[]{screen, context, mouseX, mouseY, delta});
         } finally {
            matrices.popMatrix();
         }

         context.createNewRootLayer();
         ScreenStyle.introVeil(context, this.width, this.height, p);
      }
   }

   @Inject(method = "renderPanoramaBackground", at = @At("HEAD"), cancellable = true, require = 0)
   private void sober$backdrop(DrawContext context, float deltaTicks, CallbackInfo ci) {
      if (this.sober$menu() && !ScreenStyle.vanillaPlus()) {
         ScreenStyle.backdrop(context, this.width, this.height);
         if (Backdrop.requestMenu(this.client)) {
            try {
               context.createNewRootLayer();
               context.applyBlur();
            } catch (IllegalStateException var5) {
            }
         }

         ci.cancel();
      }
   }

   @Inject(method = "applyBlur", at = @At("HEAD"), cancellable = true, require = 0)
   private void sober$blur(DrawContext context, CallbackInfo ci) {
      if (this.sober$menu() && !ScreenStyle.vanillaPlus()) {
         ci.cancel();
      }
   }

   @Inject(method = "renderDarkening(Lnet/minecraft/client/gui/DrawContext;IIII)V", at = @At("HEAD"), cancellable = true, require = 0)
   private void sober$darkening(DrawContext context, int x, int y, int w, int h, CallbackInfo ci) {
      if (this.sober$menu()) {
         ScreenStyle.darkening(context, x, y, w, h);
         ci.cancel();
      }
   }
}
