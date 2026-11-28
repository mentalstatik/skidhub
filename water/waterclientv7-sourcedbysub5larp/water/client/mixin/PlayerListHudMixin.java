package water.client.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.hud.PlayerListHud;
import net.minecraft.client.network.PlayerListEntry;
import net.minecraft.scoreboard.Scoreboard;
import net.minecraft.scoreboard.ScoreboardObjective;
import net.minecraft.text.StringVisitable;
import net.minecraft.text.Text;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import water.client.internal.AnimationUpdate;
import water.client.internal.KeyBindManager;
import water.client.internal.PlayerBadgeText;
import water.client.legacy.module.BetterMinecraftModule;
import water.client.legacy.module.GlobalsModule;

@org.spongepowered.asm.mixin.Mixin(PlayerListHud.class)
public abstract class PlayerListHudMixin implements AnimationUpdate {
  @Unique private static final long WATERCLIENT_TAB_ANIMATION_MS = 300L;
  @Unique private long waterclient_animationStart;
  @Unique private long waterclient_animationDuration;
  @Unique private float waterclient_animationFrom;
  @Unique private float waterclient_animationTarget;
  @Unique private boolean waterclient_visible;
  @Unique private boolean waterclient_scaledForAnimation;

  @Inject(method = "setVisible", at = @At("HEAD"), require = 0)
  private void waterclient_trackVisibility(
      boolean waterclient_visible2, CallbackInfo callbackInfo) {
    if (waterclient_visible2 != this.waterclient_visible) {
      float waterclient_animationFrom2 = this.waterclient_currentScale();
      this.waterclient_visible = waterclient_visible2;
      this.waterclient_animationFrom = waterclient_animationFrom2;
      this.waterclient_animationTarget = waterclient_visible2 ? 1.0F : 0.0F;
      this.waterclient_animationStart = System.currentTimeMillis();
      this.waterclient_animationDuration =
          Math.max(
              1L,
              Math.round(
                  300.0F
                      * Math.abs(
                          this.waterclient_animationTarget - this.waterclient_animationFrom)));
    }
  }

  @Inject(method = "render", at = @At("HEAD"), require = 0)
  private void waterclient_beginTabAnimation(
      DrawContext drawContext,
      int intValue,
      Scoreboard scoreboard,
      ScoreboardObjective scoreboardObjective,
      CallbackInfo callbackInfo) {
    this.waterclient_scaledForAnimation = BetterMinecraftModule.canINSTANCEAndEnabled();
    if (this.waterclient_scaledForAnimation) {
      float x = Math.max(0.01F, Math.min(1.15F, this.waterclient_currentScale()));
      drawContext.getMatrices().pushMatrix();
      drawContext.getMatrices().translate(intValue / 2.0F, 10.0F);
      drawContext.getMatrices().scale(x, x);
      drawContext.getMatrices().translate(-intValue / 2.0F, -10.0F);
    }
  }

  @Inject(method = "render", at = @At("RETURN"), require = 0)
  private void waterclient_endTabAnimation(
      DrawContext drawContext,
      int intValue,
      Scoreboard scoreboard,
      ScoreboardObjective scoreboardObjective,
      CallbackInfo callbackInfo) {
    if (this.waterclient_scaledForAnimation) {
      drawContext.getMatrices().popMatrix();
      this.waterclient_scaledForAnimation = false;
    }
  }

  @WrapOperation(
      method = "render",
      at =
          @At(
              value = "INVOKE",
              target =
                  "Lnet/minecraft/client/font/TextRenderer;getWidth(Lnet/minecraft/text/StringVisitable;)I",
              ordinal = 0),
      require = 0)
  private int waterclient_includeBadgeInFullNameWidth(
      TextRenderer textRenderer,
      StringVisitable stringVisitable,
      Operation<Integer> operation,
      @Local PlayerListEntry playerListEntry) {
    int intValue = operation.call(textRenderer, stringVisitable);
    return !GlobalsModule.isInstanceForInTabSetting()
        ? intValue
        : intValue + PlayerBadgeText.getCount();
  }

  @WrapOperation(
      method = "render",
      at =
          @At(
              value = "INVOKE",
              target =
                  "Lnet/minecraft/client/gui/DrawContext;drawTextWithShadow(Lnet/minecraft/client/font/TextRenderer;Lnet/minecraft/text/Text;III)V"),
      require = 0)
  private void waterclient_drawFullTabName(
      DrawContext drawContext,
      TextRenderer textRenderer,
      Text text,
      int intValue,
      int intValue2,
      int intValue3,
      Operation<Void> operation,
      @Local PlayerListEntry playerListEntry) {
    if (!GlobalsModule.isInstanceForInTabSetting()) {
      operation.call(drawContext, textRenderer, text, intValue, intValue2, intValue3);
    } else {
      operation.call(
          drawContext,
          textRenderer,
          text,
          intValue + PlayerBadgeText.getCount(),
          intValue2,
          intValue3);
      waterclient_hasTabBadge(playerListEntry);
    }
  }

  @Unique
  private static boolean waterclient_hasTabBadge(PlayerListEntry playerListEntry) {
    if (playerListEntry != null && GlobalsModule.isInstanceForInTabSetting()) {
      KeyBindManager INSTANCE = KeyBindManager.INSTANCE;
      playerListEntry.getProfile().name();
      INSTANCE.matchesStateForKeyBindManager();
    }
    return false;
  }

  @Override
  public boolean waterclient_shouldRenderClosingTab() {
    return BetterMinecraftModule.canINSTANCEAndEnabled()
        && !this.waterclient_visible
        && this.waterclient_currentScale() > 0.01F;
  }

  @Unique
  private float waterclient_currentScale() {
    long longValue = Math.max(1L, this.waterclient_animationDuration);
    float floatValue =
        Math.min(
            1.0F,
            (float) (System.currentTimeMillis() - this.waterclient_animationStart)
                / (float) longValue);
    float floatValue2 =
        this.waterclient_animationTarget > this.waterclient_animationFrom
            ? this.waterclient_easeOutBack(floatValue)
            : this.waterclient_easeInBack(floatValue);
    return this.waterclient_animationFrom
        + (this.waterclient_animationTarget - this.waterclient_animationFrom) * floatValue2;
  }

  @Unique
  private float waterclient_easeOutBack(float floatValue) {
    float floatValue2 = floatValue - 1.0F;
    return 1.0F
        + 2.70158F * floatValue2 * floatValue2 * floatValue2
        + 1.70158F * floatValue2 * floatValue2;
  }

  @Unique
  private float waterclient_easeInBack(float floatValue) {
    return 2.70158F * floatValue * floatValue * floatValue - 1.70158F * floatValue * floatValue;
  }
}
