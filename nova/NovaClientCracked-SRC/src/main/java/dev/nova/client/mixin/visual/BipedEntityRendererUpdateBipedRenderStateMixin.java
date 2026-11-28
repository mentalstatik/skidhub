package dev.nova.client.mixin.visual;

import dev.nova.client.config.NovaSettings;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.item.ItemModelManager;
import net.minecraft.client.render.entity.BipedEntityRenderer;
import net.minecraft.client.render.entity.state.BipedEntityRenderState;
import net.minecraft.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Environment(EnvType.CLIENT)
@Mixin(BipedEntityRenderer.class)
public abstract class BipedEntityRendererUpdateBipedRenderStateMixin {
   @Inject(method = "updateBipedRenderState", at = @At("TAIL"))
   private static void onUpdateBipedRenderState(LivingEntity var0, BipedEntityRenderState var1, float var2, ItemModelManager var3, CallbackInfo var4) {
      var1.equippedHeadStack = NovaSettings.J(var1.equippedHeadStack);
      var1.equippedChestStack = NovaSettings.J(var1.equippedChestStack);
      var1.equippedLegsStack = NovaSettings.J(var1.equippedLegsStack);
      var1.equippedFeetStack = NovaSettings.J(var1.equippedFeetStack);
   }
}
