package water.client.mixin;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.render.Camera;
import net.minecraft.client.render.GameRenderer;
import org.spongepowered.asm.mixin.gen.Invoker;

@Environment(EnvType.CLIENT)
@org.spongepowered.asm.mixin.Mixin(GameRenderer.class)
public interface GameRendererInvokeGetFovMixin {
  @Invoker("getFov")
  float invokeGetFov(Camera camera, float floatValue, boolean flag);
}
