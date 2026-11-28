package com.zenya.utils.schematic.addon;

public final class SmoothRotation {
    private double yawVelocity;
    private double pitchVelocity;

    public void reset() {
        this.pitchVelocity = 0.0;
        this.yawVelocity = 0.0;
    }

    public static double wrap(double degrees) {
        return degrees - Math.floor((degrees + 180.0) / 360.0) * 360.0;
    }

    public double[] step(double yaw, double pitch, double targetYaw, double targetPitch, double dt, double speed, double response) {
        dt = Math.max(0.0, Math.min(dt, 0.1));
        int steps = Math.max(1, (int)Math.ceil(dt / 0.005));
        double h = dt / (double)steps;
        for (int i = 0; i < steps; ++i) {
            double ey = SmoothRotation.wrap(targetYaw - yaw);
            double ep = targetPitch - pitch;
            this.yawVelocity += (response * response * ey - 2.0 * response * this.yawVelocity) * h;
            this.pitchVelocity += (response * response * ep - 2.0 * response * this.pitchVelocity) * h;
            double magnitude = Math.hypot(this.yawVelocity, this.pitchVelocity);
            if (magnitude > speed) {
                this.yawVelocity *= speed / magnitude;
                this.pitchVelocity *= speed / magnitude;
            }
            double dy = this.yawVelocity * h;
            double dp = this.pitchVelocity * h;
            if (dy * ey > 0.0 && Math.abs(dy) > Math.abs(ey)) {
                dy = ey;
                this.yawVelocity = 0.0;
            }
            if (dp * ep > 0.0 && Math.abs(dp) > Math.abs(ep)) {
                dp = ep;
                this.pitchVelocity = 0.0;
            }
            yaw += dy;
            pitch = Math.max(-90.0, Math.min(90.0, pitch + dp));
        }
        // Minecraft accepts equivalent yaw values outside this interval, but
        // letting repeated builder turns accumulate into 900+ degrees makes
        // later interpolation and diagnostics look erratic. Keep the camera
        // on the shortest equivalent angle after every step.
        return new double[]{wrap(yaw), pitch};
    }
}
