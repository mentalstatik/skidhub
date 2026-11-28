package water.client.mixin;

import java.util.List;
import net.minecraft.client.gui.render.state.GuiRenderState;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import water.client.internal.GuiLayerSerialAccess;
import water.client.internal.LegacyClickGuiScreen;

@org.spongepowered.asm.mixin.Mixin(GuiRenderState.class)
public abstract class GuiRenderStateMixin implements GuiLayerSerialAccess {
  @Unique private int waterclient_layerSerial;
  @Shadow private int blurLayer;
  @Shadow @Final private List<?> rootLayers;

  @Inject(method = "applyBlur", at = @At("HEAD"), cancellable = true, require = 0)
  private void waterclient_mergeDuplicateBlurMark(CallbackInfo callbackInfo) {
    if (this.blurLayer != Integer.MAX_VALUE) {
      this.blurLayer = this.rootLayers.size() - 1;
      LegacyClickGuiScreen.initialize();
      callbackInfo.cancel();
    }
  }

  @Override
  public int waterclient_getLayerSerial() {
    return this.waterclient_layerSerial;
  }

  @Inject(method = "createNewRootLayer", at = @At("RETURN"), require = 0)
  private void waterclient_trackNextStratum(CallbackInfo callbackInfo) {
    this.waterclient_layerSerial++;
  }

  @Inject(method = "goUpLayer", at = @At("RETURN"), require = 0)
  private void waterclient_trackUpLayer(CallbackInfo callbackInfo) {
    this.waterclient_layerSerial++;
  }

  @Inject(method = "clear", at = @At("HEAD"), require = 0)
  private void waterclient_resetLayerSerial(CallbackInfo callbackInfo) {
    this.waterclient_layerSerial = 0;
  }
}
