package water.client.mixin;

import net.minecraft.client.render.item.ItemRenderState;
import net.minecraft.client.render.item.ItemRenderState.LayerRenderState;
import org.spongepowered.asm.mixin.gen.Accessor;

@org.spongepowered.asm.mixin.Mixin(ItemRenderState.class)
public interface ItemRenderStateMixin {
  @Accessor("layers")
  LayerRenderState[] waterclient_getLayers();

  @Accessor("layerCount")
  int waterclient_getActiveLayerCount();
}
