package water.client.mixin;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.multiplayer.MultiplayerServerListWidget;
import net.minecraft.client.gui.widget.EntryListWidget;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@org.spongepowered.asm.mixin.Mixin(EntryListWidget.class)
public abstract class EntryListWidgetMixin {
  @Inject(method = "drawMenuListBackground", at = @At("HEAD"), cancellable = true)
  private void water$transparentServerList(DrawContext drawContext, CallbackInfo callbackInfo) {
    if ((Object) this instanceof MultiplayerServerListWidget) {
      callbackInfo.cancel();
    }
  }
}
