package water.client.internal;

import com.mojang.blaze3d.systems.RenderPass;
import java.util.Objects;
import java.util.function.Consumer;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;

@Environment(EnvType.CLIENT)
public interface WorldLayerAccess {
  String elementCodec = "multiPhase";

  Object withRenderPassSetup(Consumer<RenderPass> consumer);

  static WorldLayerAccess computeWorldLayerAccess(Object value2) {
    Objects.requireNonNull(value2, elementCodec);
    return (WorldLayerAccess) value2;
  }
}
