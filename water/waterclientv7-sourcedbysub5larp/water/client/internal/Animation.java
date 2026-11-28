package water.client.internal;

public class Animation implements AnimationEquation {
  public final AnimationTimer animationTimer = new AnimationTimer();
  protected int count;
  protected double distance;
  protected AnimationDirection animationDirection = AnimationDirection.FORWARDS;

  public void resetUpdatedAtMillis() {
    this.animationTimer.resetUpdatedAtMillis();
  }

  public void initialize() {}

  public boolean matchesTimestamp() {
    return this.animationTimer.matchesTimestamp(this.count);
  }

  public Animation getAnimation() {
    this.distance = 1.0;
    return this;
  }

  private double getTimestamp() {
    return this.count <= 0
        ? 1.0
        : Math.min(1.0, Math.max(0.0, (double) this.animationTimer.getTimestamp() / this.count));
  }

  protected double matchesState() {
    double doubleValue;
    if (this.matchesTimestamp()) {
      doubleValue = this.distance;
    } else {
      doubleValue = this.calculation(this.getTimestamp()) * this.distance;
    }
    return doubleValue;
  }

  public Double matchesStateAndTimestamp() {
    double doubleValue = (1.0 - this.calculation(this.getTimestamp())) * this.distance;
    return this.animationDirection == AnimationDirection.FORWARDS
        ? this.matchesState()
        : (this.matchesTimestamp() ? 0.0 : doubleValue);
  }

  public boolean matchesState(AnimationDirection animationDirection2) {
    return this.animationDirection == animationDirection2 && this.matchesTimestamp();
  }

  public Animation setCount(int count2) {
    this.count = count2;
    return this;
  }

  public AnimationDirection getAnimationDirection() {
    return this.animationDirection;
  }

  public boolean matchesAnimationDirection(AnimationDirection animationDirection2) {
    return this.animationDirection == animationDirection2;
  }

  public void applyAnimation(AnimationDirection animationDirection2) {
    if (this.animationDirection != animationDirection2) {
      this.animationDirection = animationDirection2;
      this.getTimestampForAnimationTimer();
    }
  }

  private void getTimestampForAnimationTimer() {
    this.animationTimer.setUpdatedAtMillis(
        System.currentTimeMillis()
            - (this.count - Math.min(this.count, this.animationTimer.getTimestamp())));
  }
}
