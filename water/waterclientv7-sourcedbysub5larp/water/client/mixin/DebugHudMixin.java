package water.client.mixin;

import java.util.List;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.hud.DebugHud;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import water.client.legacy.module.StreamerModeModule;

@org.spongepowered.asm.mixin.Mixin(DebugHud.class)
public abstract class DebugHudMixin {
  @Inject(method = "drawText", at = @At("HEAD"), require = 0)
  private void waterclient_maskCoords(
      DrawContext drawContext, List<String> list, boolean flag, CallbackInfo callbackInfo) {
    if (StreamerModeModule.isEnabledForHideCoordsSetting()) {
      for (int index = 0; index < list.size(); index++) {
        String text = list.get(index);
        String text2 = waterclient_mask(text);
        if (text2 != text) {
          list.set(index, text2);
        }
      }
    }
  }

  private static String waterclient_mask(String text) {
    if (text == null || text.isEmpty()) {
      return text;
    }
    if (text.startsWith("XYZ:")) {
      return "XYZ: # / # / #";
    }
    if (text.startsWith("Block:")) {
      return "Block: # # #";
    }
    if (text.startsWith("Chunk:")) {
      return "Chunk: # # #";
    }
    int intValue = text.indexOf("Targeted Block:");
    return intValue >= 0 ? text.substring(0, intValue) + "Targeted Block: #, #, #" : text;
  }
}
