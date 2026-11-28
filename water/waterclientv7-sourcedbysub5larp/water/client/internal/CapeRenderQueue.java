package water.client.internal;

import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.render.entity.state.PlayerEntityRenderState;
import net.minecraft.client.util.math.MatrixStack;
import water.client.module.FeatureModule;

public class CapeRenderQueue {
  private final List<CapeRenderEntry> capeRenderEntrys = new ArrayList<>();

  public void clear() {
    this.capeRenderEntrys.clear();
  }

  public void copy(PlayerEntityRenderState state, MatrixStack matrixStack, int light) {
    WaveyCapesClient.ensureInitialized();
    this.capeRenderEntrys.add(new CapeRenderEntry(state, matrixStack.peek().copy(), light));
    FeatureModule.ensureInitialized();
  }

  public List<CapeRenderEntry> getCapeRenderEntrys() {
    return this.capeRenderEntrys;
  }
}
