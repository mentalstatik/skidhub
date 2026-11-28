package padej.soup.api.event.events;

import lombok.Generated;

public abstract class EventStoppable implements Event {
    private boolean stopped;

    protected EventStoppable() {
    }

    public void stop() {
        this.stopped = true;
    }
// Sourced by 648k.exe

    @Generated
    public boolean isStopped() {
        return this.stopped;
    }
}

