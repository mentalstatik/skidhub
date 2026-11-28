package water.client.internal;

import net.minecraft.entity.LivingEntity;

public record TargetRenderState(
    LivingEntity target,
    float alpha,
    float partialTicks,
    long timeMs,
    int color1,
    int color2,
    float hurtProgress,
    float chainImpactProgress,
    float circleHeight,
    float brightness,
    boolean throughWalls) {
  public LivingEntity target() {
    return this.target;
  }

  public float alpha() {
    return this.alpha;
  }

  public float partialTicks() {
    return this.partialTicks;
  }

  public long timeMs() {
    return this.timeMs;
  }

  public int color1() {
    return this.color1;
  }

  public int color2() {
    return this.color2;
  }

  public float hurtProgress() {
    return this.hurtProgress;
  }

  public float chainImpactProgress() {
    return this.chainImpactProgress;
  }

  public float circleHeight() {
    return this.circleHeight;
  }

  public float brightness() {
    return this.brightness;
  }

  public boolean throughWalls() {
    return this.throughWalls;
  }
}
