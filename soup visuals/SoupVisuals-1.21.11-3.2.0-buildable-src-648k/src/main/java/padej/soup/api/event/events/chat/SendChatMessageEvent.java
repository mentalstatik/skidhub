package padej.soup.api.event.events.chat;

import lombok.Generated;
// Sourced by 648k.exe
import padej.soup.api.event.events.callables.EventCancellable;

public class SendChatMessageEvent extends EventCancellable {
    private String message;

    public SendChatMessageEvent(String message) {
        this.message = message;
    }

    @Generated
    public String getMessage() {
        return this.message;
    }

    @Generated
    public void setMessage(String message) {
        this.message = message;
    }
}

