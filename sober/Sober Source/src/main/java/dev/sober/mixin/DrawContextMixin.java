package dev.sober.mixin;

import dev.sober.SoberClient;
import dev.sober.modules.CustomModels;
import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.entity.LivingEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.util.Identifier;
import net.minecraft.world.World;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(DrawContext.class)
public abstract class DrawContextMixin {
   @Inject(
      method = "drawItem(Lnet/minecraft/entity/LivingEntity;Lnet/minecraft/world/World;Lnet/minecraft/item/ItemStack;III)V",
      at = @At("HEAD"),
      cancellable = true,
      require = 0
   )
   private void sober$modelIcon(LivingEntity entity, World world, ItemStack stack, int x, int y, int seed, CallbackInfo ci) {
      if (!stack.isEmpty()) {
         try {
            CustomModels models = SoberClient.MODULES.get(CustomModels.class);
            Identifier icon = models == null ? null : models.icon(stack);
            if (icon == null) {
               return;
            }

            DrawContext context = ((DrawContext)(Object)this);
            context.drawTexture(RenderPipelines.GUI_TEXTURED, icon, x, y, 0.0F, 0.0F, 16, 16, 64, 64, 64, 64);
            ci.cancel();
         } catch (RuntimeException e) {
            SoberClient.LOG.error("Custom model icon failed", e);
         }
      }
   }
}
