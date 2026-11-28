package water.client.mixin;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.projectile.FireworkRocketEntity;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.Constant;
import org.spongepowered.asm.mixin.injection.ModifyConstant;
import water.client.internal.AlternateEventManager;
import water.client.internal.FireworkBoostEvent;

@Environment(EnvType.CLIENT)
@org.spongepowered.asm.mixin.Mixin(FireworkRocketEntity.class)
public class FireworkRocketEntityMixin {
  @Shadow private LivingEntity shooter;

  @ModifyConstant(method = "tick", constant = @Constant(doubleValue = 1.5))
  private double waterclient$modifyBoost(double doubleValue2) {
    if (this.shooter == null) {
      return doubleValue2;
    }
    MinecraftClient instance = MinecraftClient.getInstance();
    if (instance.player == null) {
      return doubleValue2;
    }
    FireworkBoostEvent fireworkBoostEvent =
        new FireworkBoostEvent(this.shooter, (float) doubleValue2);
    AlternateEventManager.computeGetClass(fireworkBoostEvent);
    return fireworkBoostEvent.getAmount();
  }
}
