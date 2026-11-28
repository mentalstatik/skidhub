package water.client.internal;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.util.math.MatrixStack;

@Environment(EnvType.CLIENT)
public class AlternateWorldRenderEvent extends AlternateCancellableEvent {
  private final MatrixStack matrixStack;
  private final float amount;

  public AlternateWorldRenderEvent(MatrixStack matrixStack2, float amount2) {
    this.matrixStack = matrixStack2;
    this.amount = amount2;
  }

  public MatrixStack getMatrixStack() {
    return this.matrixStack;
  }

  public float getAmount() {
    return this.amount;
  }

  public static void ensureInitialized() {}
}
