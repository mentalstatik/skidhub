package dev.sober.render;

import dev.sober.modules.CustomAccessories;
import net.minecraft.client.render.command.OrderedRenderCommandQueue;
import net.minecraft.client.render.entity.feature.FeatureRenderer;
import net.minecraft.client.render.entity.feature.FeatureRendererContext;
import net.minecraft.client.render.entity.model.PlayerEntityModel;
import net.minecraft.client.render.entity.state.PlayerEntityRenderState;
import net.minecraft.client.util.math.MatrixStack;

public class AccessoryFeature extends FeatureRenderer<PlayerEntityRenderState, PlayerEntityModel> {
   public AccessoryFeature(FeatureRendererContext<PlayerEntityRenderState, PlayerEntityModel> context) {
      super(context);
   }

   public void render(MatrixStack matrices, OrderedRenderCommandQueue queue, int light, PlayerEntityRenderState state, float limbAngle, float limbDistance) {
      CustomAccessories.render((PlayerEntityModel)this.getContextModel(), state, matrices, queue, light, limbAngle, limbDistance);
   }
}
