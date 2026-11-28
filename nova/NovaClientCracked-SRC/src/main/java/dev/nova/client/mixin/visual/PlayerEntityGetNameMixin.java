package dev.nova.client.mixin.visual;

import dev.nova.client.config.NovaSettings;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.text.Text;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(PlayerEntity.class)
public abstract class PlayerEntityGetNameMixin {
   @Inject(method = "getName", at = @At("HEAD"), cancellable = true)
   private void onGetName(CallbackInfoReturnable<Text> var1) {
      MinecraftClient var2 = MinecraftClient.getInstance();
      PlayerEntity var3 = (PlayerEntity)(Object)this;
      if (var2 != null
         && var2.player != null
         && NovaSettings.ø()
         && NovaSettings.isFakeMediaMasterEnabled()
         && NovaSettings.isFakeMediaUseCustomName()
         && var2.player.getUuid().equals(var3.getUuid())) {
         String var4 = NovaSettings.getFakeMediaCustomName();
         if (var4 != null && !var4.isBlank()) {
            var1.setReturnValue(Text.literal(var4.trim()).withColor(16777215));
         }
      }
   }
}
