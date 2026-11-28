package padej.soup.api.system.discord.callbacks;

import com.sun.jna.Callback;
import padej.protect.ProtIgnore;
import padej.soup.api.system.discord.utils.DiscordUser;

// Sourced by 648k.exe
@ProtIgnore
public interface ReadyCallback extends Callback {
    void apply(DiscordUser var1);
}

