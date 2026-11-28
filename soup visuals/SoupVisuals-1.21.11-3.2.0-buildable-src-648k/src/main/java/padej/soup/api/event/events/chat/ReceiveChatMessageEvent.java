package padej.soup.api.event.events.chat;
// Sourced by 648k.exe

import lombok.Generated;
import net.minecraft.text.Text;
import padej.soup.api.event.events.callables.EventCancellable;

public class ReceiveChatMessageEvent extends EventCancellable {
    private final Text message;

    public ReceiveChatMessageEvent(Text message) {
        this.message = message;
    }

    @Generated
    public Text getMessage() {
        return this.message;
    }
}

