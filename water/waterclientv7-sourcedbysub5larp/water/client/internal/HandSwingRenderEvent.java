package water.client.internal;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.Hand;

@Environment(EnvType.CLIENT)
public class HandSwingRenderEvent extends AlternateCancellableEvent {
  private MatrixStack matrices;
  private Hand hand;
  private float swingProgress;
  private float equipProgress;

  public HandSwingRenderEvent(MatrixStack matrices2, Hand hand2, float swingProgress2) {
    this(matrices2, hand2, swingProgress2, 0.0F);
  }

  public HandSwingRenderEvent(
      MatrixStack matrices2, Hand hand2, float swingProgress2, float equipProgress2) {
    this.matrices = matrices2;
    this.hand = hand2;
    this.swingProgress = swingProgress2;
    this.equipProgress = equipProgress2;
  }

  public MatrixStack getMatrices() {
    return this.matrices;
  }

  public Hand getHand() {
    return this.hand;
  }

  public float getSwingProgress() {
    return this.swingProgress;
  }

  public float getEquipProgress() {
    return this.equipProgress;
  }

  public void setMatrices(MatrixStack matrices2) {
    this.matrices = matrices2;
  }

  public void setHand(Hand hand2) {
    this.hand = hand2;
  }

  public void setSwingProgress(float swingProgress2) {
    this.swingProgress = swingProgress2;
  }

  public void setEquipProgress(float equipProgress2) {
    this.equipProgress = equipProgress2;
  }
}
