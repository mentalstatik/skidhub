package water.client.internal;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;

@Environment(EnvType.CLIENT)
public enum LegacyAnimationDirection {
  FORWARDS,
  BACKWARDS;

  public LegacyAnimationDirection opposite() {
    LegacyAnimation.ensureInitialized();
    return this == FORWARDS ? BACKWARDS : FORWARDS;
  }
}
