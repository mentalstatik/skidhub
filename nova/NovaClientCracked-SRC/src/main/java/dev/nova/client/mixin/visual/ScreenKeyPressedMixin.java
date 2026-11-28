package dev.nova.client.mixin.visual;

import dev.nova.client.core.NovaClientInitializer;
import dev.nova.client.module.media.FakeMediaScreenInspection;
import dev.nova.client.module.stats.VisualStatsScreenDecorator;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.input.KeyInput;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Environment(EnvType.CLIENT)
@Mixin(Screen.class)
public abstract class ScreenKeyPressedMixin {
   @Inject(method = "keyPressed", at = @At("HEAD"), cancellable = true)
   private void onKeyPressed(KeyInput var1, CallbackInfoReturnable<Boolean> var2) {
      if (NovaClientInitializer.A(var1)) {
         var2.setReturnValue(Boolean.TRUE);
      }
   }

   @Inject(method = "render", at = @At("HEAD"))
   private void onRender(DrawContext var1, int var2, int var3, float var4, CallbackInfo var5) {
      VisualStatsScreenDecorator.C((Screen)(Object)this);
   }

   @Inject(method = "render", at = @At("TAIL"))
   private void onRender2(DrawContext var1, int var2, int var3, float var4, CallbackInfo var5) {
      FakeMediaScreenInspection.A((Screen)(Object)this, var1);
   }

   @Inject(method = "renderWithTooltip", at = @At("HEAD"))
   private void onRenderWithTooltip(DrawContext var1, int var2, int var3, float var4, CallbackInfo var5) {
      VisualStatsScreenDecorator.C((Screen)(Object)this);
   }
}
