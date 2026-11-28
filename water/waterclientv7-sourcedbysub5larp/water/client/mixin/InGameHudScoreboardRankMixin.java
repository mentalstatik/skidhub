package water.client.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.hud.InGameHud;
import net.minecraft.text.Text;
import org.spongepowered.asm.mixin.injection.At;
import water.client.legacy.module.StreamerModeModule;

@org.spongepowered.asm.mixin.Mixin(InGameHud.class)
public abstract class InGameHudScoreboardRankMixin {
  @WrapOperation(
      method = "renderScoreboardSidebar",
      at =
          @At(
              value = "INVOKE",
              target =
                  "Lnet/minecraft/client/gui/DrawContext;drawText(Lnet/minecraft/client/font/TextRenderer;Lnet/minecraft/text/Text;IIIZ)V"),
      require = 0)
  private void waterclient_scoreboardRank(
      DrawContext drawContext,
      TextRenderer textRenderer,
      Text displayName,
      int intValue,
      int intValue2,
      int intValue3,
      boolean flag,
      Operation<Void> operation) {
    operation.call(
        drawContext,
        textRenderer,
        StreamerModeModule.isEnabled(displayName),
        intValue,
        intValue2,
        intValue3,
        flag);
  }
}
