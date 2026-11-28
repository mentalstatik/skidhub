package water.client.internal;

public class CrosshairEditor {
  private boolean enabled;
  private float amount;

  public CrosshairEditor() {
    this.enabled = true;
    this.amount = 1.0F;
  }

  public void resetAmount() {
    this.amount = (this.enabled ? 1.0F : 0.0F);
  }

  public void initialize() {}

  public float getAmount() {
    return this.amount;
  }

  public void setEnabled(boolean enabled2) {
    this.enabled = enabled2;
  }
}
