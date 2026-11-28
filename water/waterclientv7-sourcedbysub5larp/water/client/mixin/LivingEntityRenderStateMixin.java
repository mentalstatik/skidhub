package water.client.mixin;

import net.minecraft.client.render.entity.state.LivingEntityRenderState;
import org.spongepowered.asm.mixin.Unique;
import water.client.internal.RevealTintAccess;

@org.spongepowered.asm.mixin.Mixin(LivingEntityRenderState.class)
public abstract class LivingEntityRenderStateMixin implements RevealTintAccess {
  @Unique private int waterclient_revealTint = -1;

  @Override
  public int waterclient$getRevealTint() {
    return this.waterclient_revealTint;
  }

  @Override
  public void waterclient$setRevealTint(int waterclient_revealTint2) {
    this.waterclient_revealTint = waterclient_revealTint2;
  }
}
