package com.drdonut.modules;

public class EasedFloat {

    private final float durationMillis;

    private final EasingFunction easing;

    private float startValue;

    private float targetValue;

    private long animationStartNanos;

    public EasedFloat(float durationMillis, float initialValue) {
        this(durationMillis, initialValue, EasingFunction.EASE_OUT_CUBIC);
    }

    public EasedFloat(float durationMillis, float initialValue, EasingFunction easing) {
        this.durationMillis = durationMillis;
        this.easing = easing;
        this.startValue = initialValue;
        this.targetValue = initialValue;
        this.animationStartNanos = System.nanoTime();
    }

    public void setTarget(float target) {
        if (target != this.targetValue) {
            this.startValue = this.value();
            this.targetValue = target;
            this.animationStartNanos = System.nanoTime();
        }
    }

    public void snapTo(float newValue) {
        this.startValue = newValue;
        this.targetValue = newValue;
    }

    public float getTarget() {
        return this.targetValue;
    }

    public float value() {
        float progress = (float) (System.nanoTime() - this.animationStartNanos) / 1000000.0F / this.durationMillis;
        return progress >= 1.0F ? this.targetValue : this.startValue + (this.targetValue - this.startValue) * this.easing.apply(Math.max(progress, 0.0F));
    }

    public boolean isDone() {
        return (float) (System.nanoTime() - this.animationStartNanos) / 1000000.0F >= this.durationMillis;
    }
}
