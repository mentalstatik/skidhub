package com.zenya.utils;

import net.minecraft.client.MinecraftClient;
import net.minecraft.util.math.MathHelper;

/** Tick-selected angles, integrated once per camera frame with real elapsed time. */
public final class FrameTurn {
    private float yaw, pitch, limit, yawSpeed, pitchSpeed;
    private float response=8f,acceleration=10f;
    private long requested, last;
    public void target(float yaw, float pitch, float degreesPerTick) {
        target(yaw,pitch,degreesPerTick,8f,10f);
    }
    public void target(float yaw,float pitch,float degreesPerTick,float response,float acceleration) {
        this.yaw=yaw;this.pitch=MathHelper.clamp(pitch,-90,90);limit=degreesPerTick*20;
        this.response=MathHelper.clamp(response,3f,18f);
        this.acceleration=MathHelper.clamp(acceleration,4f,20f);
        requested=System.nanoTime();
    }
    public void reset(){requested=last=0;yawSpeed=pitchSpeed=0;}
    public void frame(boolean active) {
        var mc=MinecraftClient.getInstance();long now=System.nanoTime();
        if(!active || mc.player==null || mc.currentScreen!=null || mc.isPaused() || now-requested>150_000_000L){reset();return;}
        float dt=last==0?1f/120:Math.min(.05f,(now-last)/1e9f);last=now;
        float dy=MathHelper.wrapDegrees(yaw-mc.player.getYaw()),dp=pitch-mc.player.getPitch();
        float blend=1-(float)Math.exp(-acceleration*dt);
        yawSpeed+=(MathHelper.clamp(dy*response,-limit,limit)-yawSpeed)*blend;
        pitchSpeed+=(MathHelper.clamp(dp*response,-limit,limit)-pitchSpeed)*blend;
        if(yawSpeed*dy<0)yawSpeed=0;if(pitchSpeed*dp<0)pitchSpeed=0;
        mc.player.setYaw(mc.player.getYaw()+Math.copySign(Math.min(Math.abs(dy),Math.abs(yawSpeed*dt)),dy));
        mc.player.setPitch(mc.player.getPitch()+Math.copySign(Math.min(Math.abs(dp),Math.abs(pitchSpeed*dt)),dp));
    }
}
