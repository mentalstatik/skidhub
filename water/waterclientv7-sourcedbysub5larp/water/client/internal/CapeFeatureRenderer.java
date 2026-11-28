package water.client.internal;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.client.render.command.OrderedRenderCommandQueue;
import net.minecraft.client.render.entity.feature.FeatureRenderer;
import net.minecraft.client.render.entity.feature.FeatureRendererContext;
import net.minecraft.client.render.entity.model.PlayerEntityModel;
import net.minecraft.client.render.entity.state.PlayerEntityRenderState;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.Entity;
import water.client.legacy.module.CustomizationModule;

public class CapeFeatureRenderer
    extends FeatureRenderer<PlayerEntityRenderState, PlayerEntityModel> {
  public CapeFeatureRenderer(
      FeatureRendererContext<PlayerEntityRenderState, PlayerEntityModel> context) {
    super(context);
  }

  public void render(
      MatrixStack matrices,
      OrderedRenderCommandQueue orderedRenderCommandQueue,
      int intValue,
      PlayerEntityRenderState playerEntityRenderState,
      float floatValue,
      float floatValue2) {
    CapeMath capeMath = new CapeMath(playerEntityRenderState);
    float tickProgress =
        MinecraftClient.getInstance().getRenderTickCounter().getTickProgress(false);
    if (!capeMath.matchesState()) {
      if (!capeMath.matchesStateForCapeMath()) {
        MinecraftClient instance = MinecraftClient.getInstance();
        Entity entity;
        if (instance.world != null
            && (entity = instance.world.getEntityById(playerEntityRenderState.id))
                instanceof AbstractClientPlayerEntity) {
          AbstractClientPlayerEntity abstractClientPlayerEntity =
              (AbstractClientPlayerEntity) entity;
          CustomizationModule instanceForINSTANCE = CustomizationModule.getINSTANCEForINSTANCE();
          if (instanceForINSTANCE != null
              && instanceForINSTANCE.isWings(abstractClientPlayerEntity)) {
            return;
          }
        }
        if (capeMath.isEnabled()) {
          matrices.push();
          this.getContextModel().getRootPart().applyTransform(matrices);
          this.getContextModel().body.applyTransform(matrices);
          capeMath.primaryMatchesState();
          if (WaveyCapesClient.INSTANCE == null) {
            WaveyCapesInitializer.INSTANCE.init();
          }
          if (WaveyCapesClient.INSTANCE != null) {
            WaveyCapesClient.INSTANCE
                .getSmoothCapeRenderer()
                .render(capeMath, matrices, orderedRenderCommandQueue, intValue, tickProgress);
          }
          matrices.pop();
        }
      }
    }
  }
}
