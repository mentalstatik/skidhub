package water.client.mixin;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.render.Camera;
import org.spongepowered.asm.mixin.gen.Invoker;

@Environment(EnvType.CLIENT)
@org.spongepowered.asm.mixin.Mixin(Camera.class)
public interface CameraInvokeSetPosMixin {
  @Invoker("setPos")
  void invokeSetPos(double doubleValue, double doubleValue2, double doubleValue3);
}
