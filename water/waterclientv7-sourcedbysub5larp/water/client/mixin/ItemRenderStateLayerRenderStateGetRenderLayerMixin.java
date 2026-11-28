package water.client.mixin;

import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.item.ItemRenderState.LayerRenderState;
import net.minecraft.client.render.model.json.Transformation;
import org.spongepowered.asm.mixin.gen.Accessor;

@org.spongepowered.asm.mixin.Mixin(LayerRenderState.class)
public interface ItemRenderStateLayerRenderStateGetRenderLayerMixin {
  @Accessor("renderLayer")
  RenderLayer water$getRenderLayer();

  @Accessor("transform")
  Transformation water$getTransform();

  @Accessor("tints")
  int[] water$getTints();
}
