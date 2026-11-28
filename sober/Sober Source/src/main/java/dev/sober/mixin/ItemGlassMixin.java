package dev.sober.mixin;

import com.llamalad7.mixinextras.sugar.Local;
import dev.sober.modules.Glass;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.item.ItemRenderer;
import net.minecraft.item.ItemDisplayContext;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

@Mixin(ItemRenderer.class)
public abstract class ItemGlassMixin {
   @ModifyVariable(method = "renderItem", at = @At("HEAD"), argsOnly = true, require = 0)
   private static RenderLayer sober$glass(RenderLayer layer, @Local(argsOnly = true) ItemDisplayContext displayContext) {
      return Glass.item(layer, displayContext);
   }
}
