package dev.larp.addon.mixin;

import dev.larp.addon.hook.MixinHooks;
import net.minecraft.client.render.WorldRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

@Mixin({WorldRenderer.class})
public class WorldRendererMixin {
   public WorldRendererMixin() {
   }

   @ModifyVariable(
      method = {"updateCamera"},
      at = @At("HEAD"),
      argsOnly = true,
      ordinal = 0
   )
   private boolean j(boolean var1) {
      return MixinHooks.j(var1);
   }
}
