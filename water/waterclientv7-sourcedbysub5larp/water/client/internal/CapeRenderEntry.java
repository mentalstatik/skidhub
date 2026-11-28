package water.client.internal;

import net.minecraft.client.render.entity.state.PlayerEntityRenderState;
import net.minecraft.client.util.math.MatrixStack.Entry;

public record CapeRenderEntry(PlayerEntityRenderState state, Entry pose, int light) {
  public PlayerEntityRenderState state() {
    return this.state;
  }

  public Entry pose() {
    return this.pose;
  }

  public int light() {
    return this.light;
  }
}
