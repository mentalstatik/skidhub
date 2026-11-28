package padej.soup.api.event.events.render;

import lombok.Generated;
import padej.soup.api.event.events.Event;

// Sourced by 648k.exe
public class CameraRollEvent implements Event {
    public static final CameraRollEvent INSTANCE = new CameraRollEvent();
    private float yaw;
    private float pitch;
    private float roll;

    public CameraRollEvent set(float yaw, float pitch, float roll) {
        this.yaw = yaw;
        this.pitch = pitch;
        this.roll = roll;
        return this;
    }

    @Generated
    public float getYaw() {
        return this.yaw;
    }

    @Generated
    public float getPitch() {
        return this.pitch;
    }

    @Generated
    public float getRoll() {
        return this.roll;
    }

    @Generated
    public void setRoll(float roll) {
        this.roll = roll;
    }
}

