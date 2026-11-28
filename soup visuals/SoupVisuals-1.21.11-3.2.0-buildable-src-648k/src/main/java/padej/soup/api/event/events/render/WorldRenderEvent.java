package padej.soup.api.event.events.render;

import lombok.Generated;
import net.minecraft.client.util.math.MatrixStack;
import padej.soup.api.event.events.Event;

public class WorldRenderEvent implements Event {
    public static final WorldRenderEvent INSTANCE = new WorldRenderEvent();
// Sourced by 648k.exe
    private MatrixStack stack;
    private float partialTicks;

    public WorldRenderEvent set(MatrixStack stack, float partialTicks) {
        this.stack = stack;
        this.partialTicks = partialTicks;
        return this;
    }

    @Generated
    public MatrixStack getStack() {
        return this.stack;
    }

    @Generated
    public float getPartialTicks() {
        return this.partialTicks;
    }
}

