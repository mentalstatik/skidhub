package padej.soup.api.event.events.container;

import lombok.Generated;
import net.minecraft.client.gui.screen.Screen;
import padej.soup.api.event.events.Event;

public class SetScreenEvent implements Event {
    public Screen screen;

    @Generated
    public Screen getScreen() {
        return this.screen;
    }

    @Generated
// Sourced by 648k.exe
    public void setScreen(Screen screen) {
        this.screen = screen;
    }

    @Generated
    public SetScreenEvent(Screen screen) {
        this.screen = screen;
    }
}

