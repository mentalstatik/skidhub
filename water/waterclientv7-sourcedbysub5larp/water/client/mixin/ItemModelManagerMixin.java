package water.client.mixin;

import net.minecraft.client.item.ItemModelManager;
import net.minecraft.client.render.item.ItemRenderState;
import net.minecraft.client.render.item.ItemRenderState.LayerRenderState;
import net.minecraft.item.ItemDisplayContext;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.util.HeldItemContext;
import net.minecraft.world.World;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import water.client.internal.RenderPipelineRegistry;
import water.client.legacy.module.AmbienceModule;

@org.spongepowered.asm.mixin.Mixin(ItemModelManager.class)
public class ItemModelManagerMixin {
  @Inject(method = "clearAndUpdate", at = @At("RETURN"))
  private void water$totemColors(
      ItemRenderState itemRenderState,
      ItemStack itemStack,
      ItemDisplayContext itemDisplayContext,
      World world,
      HeldItemContext heldItemContext,
      int intValue,
      CallbackInfo callbackInfo) {
    if (itemStack.isOf(Items.TOTEM_OF_UNDYING) && itemDisplayContext.isFirstPerson()) {
      AmbienceModule instance = AmbienceModule.isInstance();
      int intValue2 = instance == null ? 0 : instance.isEnabledForTotemGlowSetting();
      if (intValue2 != 0) {
        ItemRenderStateGetLayerCountMixin itemRenderStateGetLayerCountMixin =
            (ItemRenderStateGetLayerCountMixin) itemRenderState;
        LayerRenderState[] layerRenderStateArray =
            itemRenderStateGetLayerCountMixin.water$getLayers();
        for (int index = 0;
            index < itemRenderStateGetLayerCountMixin.water$getLayerCount()
                && index < layerRenderStateArray.length;
            index++) {
          var quads = layerRenderStateArray[index].getQuads();
          if (!quads.isEmpty()) {
            layerRenderStateArray[index].setRenderLayer(
                RenderPipelineRegistry.get(quads.getFirst().sprite().getAtlasId(), intValue2));
          }
        }
      }
    }
  }
}
