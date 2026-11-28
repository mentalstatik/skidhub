package water.client.mixin;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.hud.InGameHud;
import net.minecraft.client.gui.hud.PlayerListHud;
import net.minecraft.client.render.RenderTickCounter;
import net.minecraft.scoreboard.Scoreboard;
import net.minecraft.scoreboard.ScoreboardDisplaySlot;
import net.minecraft.scoreboard.ScoreboardObjective;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import water.client.internal.AnimationUpdate;

@org.spongepowered.asm.mixin.Mixin(InGameHud.class)
public abstract class InGameHudRenderClosingTabListMixin {
  @Shadow @Final private MinecraftClient client;
  @Shadow @Final private PlayerListHud playerListHud;

  @Inject(method = "renderPlayerList", at = @At("TAIL"), require = 0)
  private void waterclient_renderClosingTabList(
      DrawContext context, RenderTickCounter renderTickCounter, CallbackInfo callbackInfo) {
    PlayerListHud playerListHud2 = this.playerListHud;
    if (playerListHud2 instanceof AnimationUpdate
        && ((AnimationUpdate) playerListHud2).waterclient_shouldRenderClosingTab()) {
      if (this.client.world != null && !this.client.options.playerListKey.isPressed()) {
        Scoreboard scoreboard = this.client.world.getScoreboard();
        ScoreboardObjective objectiveForSlot =
            scoreboard.getObjectiveForSlot(ScoreboardDisplaySlot.LIST);
        this.playerListHud.render(
            context, context.getScaledWindowWidth(), scoreboard, objectiveForSlot);
      }
    }
  }
}
