package com.nexonclient.mixin;

import com.nexonclient.NexonClient;
import com.nexonclient.gui.HudFrame;
import com.nexonclient.gui.Notifications;
import com.nexonclient.modules.render.FreecamModule;
import com.nexonclient.modules.render.RegionMapModule;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.hud.InGameHud;
import net.minecraft.client.render.RenderTickCounter;
import net.minecraft.util.Identifier;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({InGameHud.class})
public class HudOverlayMixin {
   private static final Identifier CROSSHAIR = Identifier.ofVanilla("hud/crosshair");

   @Inject(
      method = {"render(Lnet/minecraft/client/gui/DrawContext;Lnet/minecraft/client/render/RenderTickCounter;)V"},
      at = {@At("TAIL")}
   )
   private void nexon$renderOverlays(DrawContext context, RenderTickCounter tickCounter, CallbackInfo ci) {
      if (NexonClient.moduleManager != null) {
         MinecraftClient client = MinecraftClient.getInstance();
         float dt = HudFrame.begin();
         if (FreecamModule.isActive() && !client.options.getPerspective().isFirstPerson() && !client.options.hudHidden) {
            int cx = context.getScaledWindowWidth() / 2;
            int cy = context.getScaledWindowHeight() / 2;
            context.drawGuiTexture(RenderPipelines.CROSSHAIR, CROSSHAIR, cx - 7, cy - 7, 15, 15);
         }

         RegionMapModule regionMap = (RegionMapModule)NexonClient.moduleManager.find("Region Map").orElse(null);
         if (regionMap != null && regionMap.isEnabled()) {
            regionMap.render(context);
         }

         if (!client.options.hudHidden) {
            Notifications.render(context, dt);
         }
      }
   }
}
