package dev.nova.client.mixin.visual;

import dev.nova.client.config.NovaSettings;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.entity.Entity;
import net.minecraft.entity.ItemEntity;
import net.minecraft.entity.decoration.ItemFrameEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Environment(EnvType.CLIENT)
@Mixin(Entity.class)
public abstract class EntityIsInvisibleMixin {
   @Inject(method = "isInvisible", at = @At("HEAD"), cancellable = true)
   private void onIsInvisible(CallbackInfoReturnable<Boolean> var1) {
      Entity var2 = (Entity)(Object)this;
      if (var2 instanceof ItemEntity && NovaSettings.A((ItemEntity)var2)) {
         var1.setReturnValue(true);
      }
   }

   @Inject(method = "getName", at = @At("HEAD"), cancellable = true)
   private void onGetName(CallbackInfoReturnable<Text> var1) {
      Entity var2 = (Entity)(Object)this;
      if (var2 instanceof ItemFrameEntity var3) {
         ItemStack var4 = var3.getHeldItemStack();
         if (NovaSettings.G(var4)) {
            var1.setReturnValue(Text.literal("Spawner").styled(var0 -> var0.withColor(Formatting.LIGHT_PURPLE).withItalic(false)));
         }
      }
   }
}
