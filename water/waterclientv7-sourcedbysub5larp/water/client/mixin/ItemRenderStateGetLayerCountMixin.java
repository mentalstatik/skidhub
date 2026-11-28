package water.client.mixin;

import net.minecraft.client.render.item.ItemRenderState;
import net.minecraft.client.render.item.ItemRenderState.LayerRenderState;
import net.minecraft.item.ItemDisplayContext;
import org.spongepowered.asm.mixin.gen.Accessor;

@org.spongepowered.asm.mixin.Mixin(ItemRenderState.class)
public interface ItemRenderStateGetLayerCountMixin {
  @Accessor("layerCount")
  int water$getLayerCount();

  @Accessor("layers")
  LayerRenderState[] water$getLayers();

  @Accessor("displayContext")
  ItemDisplayContext water$getDisplayContext();
}
