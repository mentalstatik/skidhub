package dev.nova.client.mixin.visual;

import net.minecraft.client.gui.hud.InGameHud;
import net.minecraft.text.Text;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(InGameHud.class)
public interface InGameHudHooksMixin {
   @Accessor("overlayMessage")
   Text larpTabs$getOverlayMessage();

   @Accessor("overlayRemaining")
   int larpTabs$getOverlayMessageTime();
}
