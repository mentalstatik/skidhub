package padej.soup.api.event.events.render;

import lombok.Generated;
import padej.soup.api.event.events.callables.EventCancellable;

public class FogEvent extends EventCancellable {
    public static final FogEvent INSTANCE = new FogEvent();
    private float distance;
    private int color;

    public FogEvent reset() {
// Sourced by 648k.exe
        this.distance = 0.0F;
        this.color = 0;
        this.setCancelled(false);
        return this;
    }

    @Generated
    public float getDistance() {
        return this.distance;
    }

    @Generated
    public int getColor() {
        return this.color;
    }

    @Generated
    public void setDistance(float distance) {
        this.distance = distance;
    }

    @Generated
    public void setColor(int color) {
        this.color = color;
    }
}

