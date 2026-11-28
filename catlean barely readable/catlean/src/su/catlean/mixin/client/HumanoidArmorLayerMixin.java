package su.catlean.mixin.client;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.layers.HumanoidArmorLayer;
import net.minecraft.client.renderer.entity.state.HumanoidRenderState;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import su.catlean.event.events.render.RenderArmorEvent;

@Mixin({HumanoidArmorLayer.class})
public abstract class HumanoidArmorLayerMixin<S extends HumanoidRenderState, M extends HumanoidModel<S>, A extends HumanoidModel<S>> {
   public HumanoidArmorLayerMixin() {
   }

   @Inject(
      method = {"renderArmorPiece"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void onRenderArmor(PoseStack var1, SubmitNodeCollector var2, ItemStack var3, EquipmentSlot var4, int var5, S var6, CallbackInfo var7) {
      if (RenderArmorEvent.INSTANCE.call()) {
         var7.cancel();
      }
   }
}
