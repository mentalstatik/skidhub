package water.client.mixin;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.ingame.HandledScreen;
import net.minecraft.screen.slot.Slot;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import water.client.internal.EventBus;
import water.client.internal.SlotRenderEvent;
import water.client.legacy.module.BetterMinecraftModule;

@org.spongepowered.asm.mixin.Mixin(HandledScreen.class)
public abstract class HandledScreenTrackInventoryOpenMixin {
  @Shadow protected int x;
  @Shadow protected int y;
  @Shadow @Nullable protected Slot focusedSlot;
  @Unique private boolean waterclient_panelAnimated;

  @Inject(method = "init", at = @At("TAIL"), require = 0)
  private void waterclient_trackInventoryOpen(CallbackInfo callbackInfo) {
    BetterMinecraftModule.resetUpdatedAtMillis();
  }

  @Inject(method = "render", at = @At("HEAD"), require = 0)
  private void waterclient_animatePanel(
      DrawContext drawContext,
      int intValue,
      int intValue2,
      float floatValue,
      CallbackInfo callbackInfo) {
    this.waterclient_panelAnimated = BetterMinecraftModule.canINSTANCEAndInstance();
    if (this.waterclient_panelAnimated) {
      drawContext.getMatrices().pushMatrix();
      drawContext
          .getMatrices()
          .translate(0.0F, BetterMinecraftModule.canINSTANCEAndCurrentTimeMillis());
    }
  }

  @Inject(method = "render", at = @At("TAIL"), require = 0)
  private void waterclient_endPanelAnimation(
      DrawContext drawContext,
      int intValue,
      int intValue2,
      float floatValue,
      CallbackInfo callbackInfo) {
    if (this.waterclient_panelAnimated) {
      this.waterclient_panelAnimated = false;
      drawContext.getMatrices().popMatrix();
    }
    EventBus.getINSTANCE()
        .isEnabled(new SlotRenderEvent(drawContext, this.x, this.y, this.focusedSlot));
  }
}
