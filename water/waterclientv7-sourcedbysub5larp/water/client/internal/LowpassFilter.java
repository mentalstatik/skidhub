package water.client.internal;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.util.math.MathHelper;

@Environment(EnvType.CLIENT)
public class LowpassFilter {
  public float amount = 1.0F;
  public float primaryAmount = 1.0F;

  public void clamp() {
    this.amount = MathHelper.clamp(this.amount, 0.0F, 1.0F);
    this.primaryAmount = MathHelper.clamp(this.primaryAmount, 0.0F, 1.0F);
  }

  public void resetAmount() {
    this.amount = 1.0F;
    this.primaryAmount = 1.0F;
  }
}
