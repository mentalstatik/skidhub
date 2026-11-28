package water.client.mixin;

import net.minecraft.client.gui.render.GuiRenderer;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import water.client.internal.ChatHeads;

@org.spongepowered.asm.mixin.Mixin(GuiRenderer.class)
public abstract class GuiRendererMixin {
  @Inject(method = "prepare", at = @At("HEAD"), require = 0)
  public void chatheads_isInsideGui(CallbackInfo callbackInfo) {
    ChatHeads.tertiaryEnabled = true;
  }

  @Inject(method = "prepare", at = @At("RETURN"), require = 0)
  public void chatheads_isOutsideGui(CallbackInfo callbackInfo) {
    ChatHeads.tertiaryEnabled = false;
  }
}
