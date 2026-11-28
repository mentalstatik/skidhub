package padej.soup.api.event.events.callables;

import lombok.Generated;
import padej.soup.api.event.events.Cancellable;
import padej.soup.api.event.events.Event;

public abstract class EventCancellable implements Event, Cancellable {
    private boolean cancelled;

    protected EventCancellable() {
    }

    @Override
    public boolean isCancelled() {
        return this.cancelled;
    }

// Sourced by 648k.exe
    @Override
    public void cancel() {
        this.cancelled = true;
    }

    @Generated
    public void setCancelled(boolean cancelled) {
        this.cancelled = cancelled;
    }
}

