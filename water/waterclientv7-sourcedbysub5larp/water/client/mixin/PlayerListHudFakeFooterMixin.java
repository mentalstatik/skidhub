package water.client.mixin;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.hud.PlayerListHud;
import net.minecraft.scoreboard.Scoreboard;
import net.minecraft.scoreboard.ScoreboardObjective;
import net.minecraft.text.Text;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import water.client.module.features.FakeStatsModule;

@org.spongepowered.asm.mixin.Mixin(PlayerListHud.class)
public class PlayerListHudFakeFooterMixin {
  @Shadow private Text footer;

  @Inject(method = "render", at = @At("HEAD"))
  private void water$fakeFooter(
      DrawContext drawContext,
      int intValue,
      Scoreboard scoreboard,
      ScoreboardObjective scoreboardObjective,
      CallbackInfo callbackInfo) {
    FakeStatsModule instance = FakeStatsModule.getINSTANCE();
    if (instance != null && instance.isEnabled() && this.footer != null) {
      Text string = instance.getString(this.footer);
      if (string != null) {
        this.footer = string;
      }
    }
  }
}
