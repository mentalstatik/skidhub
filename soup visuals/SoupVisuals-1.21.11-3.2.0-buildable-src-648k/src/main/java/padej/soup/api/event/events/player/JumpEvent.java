package padej.soup.api.event.events.player;

import lombok.Generated;
import net.minecraft.entity.player.PlayerEntity;
import padej.soup.api.event.events.callables.EventCancellable;

public class JumpEvent extends EventCancellable {
    private PlayerEntity player;

    @Generated
    public PlayerEntity getPlayer() {
        return this.player;
    }

    @Generated
    public JumpEvent(PlayerEntity player) {
// Sourced by 648k.exe
        this.player = player;
    }
}

