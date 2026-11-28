package dev.sober.mixin;

import net.minecraft.client.gui.render.GuiRenderer;
import net.minecraft.client.render.Camera;
import net.minecraft.client.render.GameRenderer;
import net.minecraft.client.render.fog.FogRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin(GameRenderer.class)
public interface GameRendererAccessor {
   @Invoker("getFov")
   float sober$getFov(Camera var1, float var2, boolean var3);

   @Accessor("fogRenderer")
   FogRenderer sober$getFogRenderer();

   @Invoker("shouldRenderBlockOutline")
   boolean sober$shouldRenderBlockOutline();

   @Accessor("guiRenderer")
   GuiRenderer sober$getGuiRenderer();
}
