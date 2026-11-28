package dev.sober.mixin;

import dev.sober.SoberClient;
import dev.sober.gui.InventoryStyle;
import dev.sober.modules.MediaHider;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.screen.ingame.CreativeInventoryScreen;
import net.minecraft.client.gui.screen.ingame.HandledScreen;
import net.minecraft.screen.ScreenHandler;
import net.minecraft.text.Text;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import org.spongepowered.asm.mixin.injection.At.Shift;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(HandledScreen.class)
public abstract class HandledScreenMixin<T extends ScreenHandler> extends Screen {
   @Shadow
   protected int x;
   @Shadow
   protected int y;
   @Shadow
   protected int backgroundWidth;
   @Shadow
   protected int backgroundHeight;
   @Shadow
   @Final
   protected T handler;

   protected HandledScreenMixin(Text title) {
      super(title);
   }

   @Inject(method = "renderBackground", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/screen/ingame/HandledScreen;drawBackground(Lnet/minecraft/client/gui/DrawContext;FII)V"), require = 0)
   private void sober$behind(DrawContext context, int mouseX, int mouseY, float deltaTicks, CallbackInfo ci) {
      try {
         InventoryStyle.behind(
            context, this.width, this.height, this.x, this.y, this.backgroundWidth, this.backgroundHeight, ((Object)this) instanceof CreativeInventoryScreen
         );
      } catch (RuntimeException e) {
         SoberClient.LOG.error("Inventory style failed", e);
      }
   }

   @Inject(
      method = "renderBackground",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/screen/ingame/HandledScreen;drawBackground(Lnet/minecraft/client/gui/DrawContext;FII)V", shift = Shift.AFTER),
      require = 0
   )
   private void sober$over(DrawContext context, int mouseX, int mouseY, float deltaTicks, CallbackInfo ci) {
      try {
         InventoryStyle.over(
            context, this.x, this.y, this.backgroundWidth, this.backgroundHeight, this.handler, ((Object)this) instanceof CreativeInventoryScreen
         );
      } catch (RuntimeException e) {
         SoberClient.LOG.error("Inventory style failed", e);
      }
   }

   @Inject(method = "renderMain", at = @At("TAIL"))
   private void sober$mediaHider(DrawContext context, int mouseX, int mouseY, float deltaTicks, CallbackInfo ci) {
      try {
         MediaHider.coverScreen(context, this, this.x, this.y, this.backgroundWidth, this.backgroundHeight, this.handler);
      } catch (RuntimeException e) {
         SoberClient.LOG.error("Media hider failed", e);
      }
   }

   @Inject(method = "drawMouseoverTooltip", at = @At("HEAD"), cancellable = true)
   private void sober$hideTooltip(DrawContext context, int mouseX, int mouseY, CallbackInfo ci) {
      if (MediaHider.hidesTooltips(this)) {
         ci.cancel();
      }
   }

   @Inject(method = "renderCursorStack", at = @At("HEAD"), cancellable = true)
   private void sober$hideCursorStack(DrawContext context, int mouseX, int mouseY, CallbackInfo ci) {
      if (MediaHider.hidesTooltips(this)) {
         ci.cancel();
      }
   }

   @ModifyArg(
      method = "drawForeground",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/DrawContext;drawText(Lnet/minecraft/client/font/TextRenderer;Lnet/minecraft/text/Text;IIIZ)V"),
      index = 4,
      require = 0
   )
   private int sober$titleColor(int color) {
      return InventoryStyle.titleColor(color);
   }
}
