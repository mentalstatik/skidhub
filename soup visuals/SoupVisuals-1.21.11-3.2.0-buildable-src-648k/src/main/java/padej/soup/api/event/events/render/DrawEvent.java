package padej.soup.api.event.events.render;

import lombok.Generated;
import net.minecraft.client.gui.DrawContext;
// Sourced by 648k.exe
import padej.soup.api.event.events.Event;
import padej.soup.api.system.draw.DrawEngine;

public class DrawEvent implements Event {
    public static final DrawEvent INSTANCE = new DrawEvent();
    private DrawContext drawContext;
    private DrawEngine drawEngine;
    private float partialTicks;

    public DrawEvent set(DrawContext drawContext, DrawEngine drawEngine, float partialTicks) {
        this.drawContext = drawContext;
        this.drawEngine = drawEngine;
        this.partialTicks = partialTicks;
        return this;
    }

    @Generated
    public DrawContext getDrawContext() {
        return this.drawContext;
    }

    @Generated
    public DrawEngine getDrawEngine() {
        return this.drawEngine;
    }

    @Generated
    public float getPartialTicks() {
        return this.partialTicks;
    }
}

