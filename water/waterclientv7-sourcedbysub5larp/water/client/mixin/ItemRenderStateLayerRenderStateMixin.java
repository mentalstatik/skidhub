package water.client.mixin;

import net.minecraft.client.render.item.ItemRenderState.Glint;
import net.minecraft.client.render.item.ItemRenderState.LayerRenderState;
import net.minecraft.client.render.item.model.special.SpecialModelRenderer;
import net.minecraft.client.render.model.json.Transformation;
import org.spongepowered.asm.mixin.gen.Accessor;

@org.spongepowered.asm.mixin.Mixin(LayerRenderState.class)
public interface ItemRenderStateLayerRenderStateMixin {
  @Accessor("glint")
  Glint waterclient_getFoilType();

  @Accessor("useLight")
  boolean waterclient_getUsesBlockLight();

  @Accessor("specialModelType")
  SpecialModelRenderer<Object> waterclient_getSpecialRenderer();

  @Accessor("transform")
  Transformation waterclient_getItemTransform();

  @Accessor("tints")
  int[] waterclient_getTintLayers();
}
