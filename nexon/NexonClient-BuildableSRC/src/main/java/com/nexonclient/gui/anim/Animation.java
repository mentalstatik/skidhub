package com.nexonclient.gui.anim;

public class Animation {
   private final float durationMs;
   private final Easing easing;
   private float from;
   private float target;
   private long startNanos;

   public Animation(float durationMs, float initial) {
      this(durationMs, initial, Easing.EASE_OUT_CUBIC);
   }

   public Animation(float durationMs, float initial, Easing easing) {
      this.durationMs = durationMs;
      this.easing = easing;
      this.from = initial;
      this.target = initial;
      this.startNanos = System.nanoTime();
   }

   public void setTarget(float target) {
      if (target != this.target) {
         this.from = this.value();
         this.target = target;
         this.startNanos = System.nanoTime();
      }
   }

   public void snapTo(float value) {
      this.from = value;
      this.target = value;
   }

   public float getTarget() {
      return this.target;
   }

   public float value() {
      float t = (float)(System.nanoTime() - this.startNanos) / 1000000.0F / this.durationMs;
      return t >= 1.0F ? this.target : this.from + (this.target - this.from) * this.easing.apply(Math.max(t, 0.0F));
   }

   public boolean isDone() {
      return (float)(System.nanoTime() - this.startNanos) / 1000000.0F >= this.durationMs;
   }
}
