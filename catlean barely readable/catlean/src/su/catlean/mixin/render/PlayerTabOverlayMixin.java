package su.catlean.mixin.render;

import net.minecraft.client.gui.components.PlayerTabOverlay;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArgs;
import org.spongepowered.asm.mixin.injection.invoke.arg.Args;
import su.catlean.event.events.network.PlayerListSizeEvent;

@Mixin({PlayerTabOverlay.class})
public class PlayerTabOverlayMixin {
   public PlayerTabOverlayMixin() {
   }

   @ModifyArgs(
      method = {"getPlayerInfos"},
      at = @At(
         value = "INVOKE",
         target = "Ljava/util/stream/Stream;limit(J)Ljava/util/stream/Stream;"
      )
   )
   private void collectPlayerEntriesHook(Args var1) {
      if (PlayerListSizeEvent.INSTANCE.call()) {
         var1.set(0, 1000L);
      }
   }
}
