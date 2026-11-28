package water.client.mixin;

import net.minecraft.scoreboard.ScoreboardEntry;
import net.minecraft.text.Text;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import water.client.internal.FakeRanksInitializer;

@org.spongepowered.asm.mixin.Mixin(ScoreboardEntry.class)
public abstract class ScoreboardEntryMixin {
  @Inject(method = "name", at = @At("RETURN"), cancellable = true, require = 0)
  private void fakeranks$name(CallbackInfoReturnable<Text> callbackInfoReturnable) {
    ScoreboardEntry scoreboardEntry =
        ((net.minecraft.scoreboard.ScoreboardEntry)
            (net.minecraft.scoreboard.ScoreboardEntry)
                (net.minecraft.scoreboard.ScoreboardEntry)
                    (net.minecraft.scoreboard.ScoreboardEntry) (Object) this);
    String session = FakeRanksInitializer.FAKE_RANK_FORMATTER.getSession();
    if (FakeRanksInitializer.FAKE_RANK_FORMATTER.isEnabled()) {
      Text text = callbackInfoReturnable.getReturnValue();
      if (scoreboardEntry.owner().equals(session) || text.getString().equals(session)) {
        callbackInfoReturnable.setReturnValue(FakeRanksInitializer.FAKE_RANK_FORMATTER.copy());
      }
    }
  }
}
