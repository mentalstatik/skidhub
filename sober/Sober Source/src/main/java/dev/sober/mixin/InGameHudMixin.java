package dev.sober.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import dev.sober.modules.CustomCrosshair;
import dev.sober.modules.FakeStats;
import dev.sober.modules.MediaHider;
import dev.sober.modules.NameTags;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.hud.InGameHud;
import net.minecraft.client.render.RenderTickCounter;
import net.minecraft.scoreboard.ScoreboardObjective;
import net.minecraft.text.StringVisitable;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(InGameHud.class)
public abstract class InGameHudMixin {
   @Unique
   private int sober$drawIndex;
   @Unique
   private int sober$widthIndex;

   @WrapOperation(
      method = "renderCrosshair",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/DrawContext;drawGuiTexture(Lcom/mojang/blaze3d/pipeline/RenderPipeline;Lnet/minecraft/util/Identifier;IIII)V"),
      require = 0
   )
   private void sober$crosshair(DrawContext context, RenderPipeline pipeline, Identifier sprite, int x, int y, int width, int height, Operation<Void> original) {
      if (!sprite.getPath().equals("hud/crosshair") || !CustomCrosshair.render(context)) {
         if (!sprite.getPath().startsWith("hud/crosshair_attack_indicator") || !CustomCrosshair.hidesVanillaIndicator()) {
            original.call(new Object[]{context, pipeline, sprite, x, y, width, height});
         }
      }
   }

   @WrapOperation(
      method = "renderCrosshair",
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/DrawContext;drawGuiTexture(Lcom/mojang/blaze3d/pipeline/RenderPipeline;Lnet/minecraft/util/Identifier;IIIIIIII)V"
      ),
      require = 0
   )
   private void sober$crosshairProgress(
      DrawContext context,
      RenderPipeline pipeline,
      Identifier sprite,
      int textureWidth,
      int textureHeight,
      int u,
      int v,
      int x,
      int y,
      int width,
      int height,
      Operation<Void> original
   ) {
      if (!sprite.getPath().startsWith("hud/crosshair_attack_indicator") || !CustomCrosshair.hidesVanillaIndicator()) {
         original.call(new Object[]{context, pipeline, sprite, textureWidth, textureHeight, u, v, x, y, width, height});
      }
   }

   @Inject(method = "renderCrosshair", at = @At("HEAD"), cancellable = true, require = 0)
   private void sober$freeCameraCrosshair(DrawContext context, RenderTickCounter tickCounter, CallbackInfo ci) {
      MinecraftClient client = MinecraftClient.getInstance();
      if (!client.options.getPerspective().isFirstPerson() && CustomCrosshair.showsInFreeCamera()) {
         if (CustomCrosshair.render(context)) {
            ci.cancel();
         }
      }
   }

   @Inject(method = "renderHeldItemTooltip", at = @At("HEAD"), cancellable = true, require = 0)
   private void sober$hideHeldName(DrawContext context, CallbackInfo ci) {
      if (MediaHider.hidesHeldName()) {
         ci.cancel();
      }
   }

   @Inject(method = "renderScoreboardSidebar(Lnet/minecraft/client/gui/DrawContext;Lnet/minecraft/scoreboard/ScoreboardObjective;)V", at = @At("HEAD"))
   private void sober$sidebarStart(DrawContext context, ScoreboardObjective objective, CallbackInfo ci) {
      this.sober$drawIndex = 0;
      this.sober$widthIndex = 0;
      FakeStats.beginSidebar();
   }

   @WrapOperation(
      method = "renderScoreboardSidebar(Lnet/minecraft/client/gui/DrawContext;Lnet/minecraft/scoreboard/ScoreboardObjective;)V",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/DrawContext;drawText(Lnet/minecraft/client/font/TextRenderer;Lnet/minecraft/text/Text;IIIZ)V")
   )
   private void sober$sidebarRole(DrawContext context, TextRenderer renderer, Text text, int x, int y, int color, boolean shadow, Operation<Void> original) {
      int index = this.sober$drawIndex++;
      if (index == 0) {
         original.call(new Object[]{context, renderer, NameTags.decorateText(text), x, y, color, shadow});
      } else {
         int line = (index - 1) / 2 + 1;
         if ((index - 1) % 2 == 1) {
            Text score = FakeStats.applyScore(line, text);
            int shift = score == text ? 0 : renderer.getWidth(text) - renderer.getWidth(score);
            original.call(new Object[]{context, renderer, score, x + shift, y, color, shadow});
         } else {
            original.call(new Object[]{context, renderer, NameTags.decorateText(FakeStats.applyLine(line, text)), x, y, color, shadow});
         }
      }
   }

   @WrapOperation(
      method = "renderScoreboardSidebar(Lnet/minecraft/client/gui/DrawContext;Lnet/minecraft/scoreboard/ScoreboardObjective;)V",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/client/font/TextRenderer;getWidth(Lnet/minecraft/text/StringVisitable;)I")
   )
   private int sober$sidebarWidth(TextRenderer renderer, StringVisitable text, Operation<Integer> original) {
      int index = this.sober$widthIndex++;
      if (text instanceof Text value) {
         return index == 0
            ? (Integer)original.call(new Object[]{renderer, NameTags.decorateText(value)})
            : (Integer)original.call(new Object[]{renderer, NameTags.decorateText(FakeStats.applyLine(index, value))});
      } else {
         return (Integer)original.call(new Object[]{renderer, text});
      }
   }
}
