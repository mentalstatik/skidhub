package su.catlean.mixin.render;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.gui.screens.inventory.MenuAccess;
import net.minecraft.network.chat.Component;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.Slot;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import su.catlean.event.events.render.RenderToolTipEvent;
import su.catlean.event.events.render.SlotRenderEvent;

@Mixin({AbstractContainerScreen.class})
public abstract class AbstractContainerScreenMixin<T extends AbstractContainerMenu> extends Screen implements MenuAccess<T> {
   @Shadow
   @Nullable
   protected Slot hoveredSlot;
   @Shadow
   protected int leftPos;
   @Shadow
   protected int topPos;

   protected AbstractContainerScreenMixin(Component var1) {
      super(var1);
   }

   @Inject(
      method = {"extractRenderState"},
      at = {@At("TAIL")}
   )
   private void renderHook(GuiGraphicsExtractor var1, int var2, int var3, float var4, CallbackInfo var5) {
      if (this.hoveredSlot != null && !this.hoveredSlot.getItem().isEmpty() && Minecraft.getInstance().player.inventoryMenu.getCarried().isEmpty()) {
         RenderToolTipEvent.INSTANCE.call(this.hoveredSlot.getItem(), var1, var2, var3);
      }
   }

   @Inject(
      method = {"extractSlot(Lnet/minecraft/client/gui/GuiGraphicsExtractor;Lnet/minecraft/world/inventory/Slot;II)V"},
      at = {@At("HEAD")}
   )
   protected void drawSlotHook(GuiGraphicsExtractor var1, Slot var2, int var3, int var4, CallbackInfo var5) {
      SlotRenderEvent.INSTANCE.setSlot(var2);
      SlotRenderEvent.INSTANCE.setContext(var1);
      SlotRenderEvent.INSTANCE.call();
   }
}
