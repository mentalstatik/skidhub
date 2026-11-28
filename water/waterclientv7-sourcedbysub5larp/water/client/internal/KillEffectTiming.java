package water.client.internal;

import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.client.MinecraftClient;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.util.math.Vec3d;

public final class KillEffectTiming {
  public void initialize() {}

  public void clamp(Vec3d vec3d) {
    EntityPoseStack.ensureInitialized();
    MinecraftClient instance = MinecraftClient.getInstance();
    if (instance.world != null && vec3d != null) {
      ThreadLocalRandom threadLocalRandom = ThreadLocalRandom.current();
      float floatValue = 1.9F / Math.max(9.6F, 1.0F) * 0.7F;
      int intValue = Math.clamp(22L, 0, 32);
      for (int index = 0; index < intValue; index++) {
        instance.world.addParticleClient(
            ParticleTypes.END_ROD,
            vec3d.x,
            vec3d.y,
            vec3d.z,
            threadLocalRandom.nextDouble(-floatValue, floatValue),
            threadLocalRandom.nextDouble(-floatValue * 0.25, floatValue * 0.55) - 0.012F,
            threadLocalRandom.nextDouble(-floatValue, floatValue));
      }
    }
  }

  public void initializeForKillEffectTiming() {}
}
