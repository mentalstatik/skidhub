package com.drdonut.modules;

public enum EasingFunction {

    LINEAR {

        @Override
        public float apply(float v) {
            return v;
        }
    }
    , EASE_OUT_CUBIC {

        @Override
        public float apply(float v) {
            float t = 1.0F - v;
            return 1.0F - t * t * t;
        }
    }
    , EASE_IN_OUT_QUAD {

        @Override
        public float apply(float v) {
            return v < 0.5F ? 2.0F * v * v : 1.0F - (float) Math.pow(-2.0F * v + 2.0F, 2.0) / 2.0F;
        }
    }
    ;

    public abstract float apply(float x);
}
