package water.client.internal;

final class DragSpring {
  private long lastUpdateNanos;
  float position;
  float target;
  float response;

  DragSpring(float amount2, float primaryAmount2, float secondaryAmount2) {
    this.position = amount2;
    this.target = primaryAmount2;
    this.response = secondaryAmount2;
    this.lastUpdateNanos = System.nanoTime();
  }

  float advance() {
    long updatedAtNanos2 = System.nanoTime();
    float floatValue = Math.min((float) (updatedAtNanos2 - this.lastUpdateNanos) / 1.0E9F, 0.05F);
    this.lastUpdateNanos = updatedAtNanos2;
    float floatValue2 = Math.clamp(this.response * 2.0F, 0.0F, 0.999F);
    float floatValue3 = 1.0F - (float) Math.pow(1.0F - floatValue2, floatValue * 100.0F);
    this.position = this.position + (this.target - this.position) * floatValue3;
    return this.position;
  }

  void snapTo(float amount2) {
    this.position = amount2;
    this.lastUpdateNanos = System.nanoTime();
  }

  void setTarget(float primaryAmount2) {
    this.target = primaryAmount2;
  }

  void resetResponse() {
    this.response = 0.04F;
  }

  void setBooleanTarget(boolean flag) {
    this.target = flag ? 1.0F : 0.0F;
  }

  float getTarget() {
    return this.target;
  }
}
