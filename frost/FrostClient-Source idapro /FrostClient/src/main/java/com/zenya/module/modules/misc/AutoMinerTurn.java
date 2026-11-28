package com.zenya.module.modules.misc;

/** Tunnel Base Finder's damped speed curve without random camera offsets. */
public final class AutoMinerTurn {
    public static float speed(float error, float previous, float configuredSpeed) {
        float curve = Math.min(1f, Math.abs(error) / 28f);
        float desired = Math.min(2f, configuredSpeed * (.18f + .42f * curve));
        return (Math.abs(previous) + (desired - Math.abs(previous)) * .10f) * .965f;
    }
    public static float step(float error, float speed) {
        return Math.copySign(Math.min(Math.abs(error), Math.max(.035f, speed)), error);
    }
}
