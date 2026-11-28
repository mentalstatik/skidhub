package su.catlean.mixin.render;

import java.util.Collection;
import net.minecraft.client.DeltaTracker;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.Hud;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.scores.Objective;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import su.catlean.event.events.render.CrosshairRenderEvent;
import su.catlean.event.events.render.HotBarRenderEventPost;
import su.catlean.event.events.render.HotBarRenderEventPre;
import su.catlean.event.events.render.ItemNameRenderEvent;
import su.catlean.event.events.render.NauseaRenderEvent;
import su.catlean.event.events.render.RenderPortalOverlayEvent;
import su.catlean.event.events.render.RenderVignetteOverlayEvent;
import su.catlean.event.events.render.ScoreBoardRenderEvent;
import su.catlean.event.events.render.StatusEffectsRenderEvent;

@Mixin({Hud.class})
public abstract class GuiMixin {
   public GuiMixin() {
   }

   @Inject(
      at = {@At("HEAD")},
      method = {"extractSelectedItemName"},
      cancellable = true
   )
   public void renderHeldItemTooltipHook(GuiGraphicsExtractor var1, CallbackInfo var2) {
      if (ItemNameRenderEvent.INSTANCE.call()) {
         var2.cancel();
      }
   }

   @Inject(
      method = {"displayScoreboardSidebar(Lnet/minecraft/client/gui/GuiGraphicsExtractor;Lnet/minecraft/world/scores/Objective;)V"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void renderScoreboardSidebarHook(GuiGraphicsExtractor var1, Objective var2, CallbackInfo var3) {
      if (ScoreBoardRenderEvent.INSTANCE.call()) {
         var3.cancel();
      }
   }

   @Inject(
      method = {"extractVignette"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void renderVignetteOverlayHook(GuiGraphicsExtractor var1, Entity var2, CallbackInfo var3) {
      if (RenderVignetteOverlayEvent.INSTANCE.call()) {
         var3.cancel();
      }
   }

   @Inject(
      method = {"extractPortalOverlay"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void renderPortalOverlayHook(GuiGraphicsExtractor var1, float var2, CallbackInfo var3) {
      if (RenderPortalOverlayEvent.INSTANCE.call()) {
         var3.cancel();
      }
   }

   @Inject(
      method = {"extractEffects"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void renderStatusEffectOverlayHook(GuiGraphicsExtractor var1, DeltaTracker var2, CallbackInfo var3) {
      Collection collection = Minecraft.getInstance().player.getActiveEffects();
      if (!collection.isEmpty() && Minecraft.getInstance().gui.screen() == null && StatusEffectsRenderEvent.INSTANCE.call()) {
         var3.cancel();
      }
   }

   @Inject(
      method = {"extractConfusionOverlay"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void renderNauseaOverlayHook(GuiGraphicsExtractor var1, float var2, CallbackInfo var3) {
      if (NauseaRenderEvent.INSTANCE.call()) {
         var3.cancel();
      }
   }

   @Inject(
      method = {"extractCrosshair"},
      at = {@At("HEAD")},
      cancellable = true
   )
   public void renderCrosshair(GuiGraphicsExtractor var1, DeltaTracker var2, CallbackInfo var3) {
      if (CrosshairRenderEvent.INSTANCE.call()) {
         var3.cancel();
      }
   }

   @Inject(
      method = {"extractItemHotbar"},
      at = {@At("HEAD")},
      cancellable = true
   )
   public void renderHotbarHookPre(GuiGraphicsExtractor var1, DeltaTracker var2, CallbackInfo var3) {
      HotBarRenderEventPre.INSTANCE.call();
   }

   @Inject(
      method = {"extractItemHotbar"},
      at = {@At("RETURN")},
      cancellable = true
   )
   public void renderHotbarHookPost(GuiGraphicsExtractor var1, DeltaTracker var2, CallbackInfo var3) {
      HotBarRenderEventPost.INSTANCE.call();
   }
}
