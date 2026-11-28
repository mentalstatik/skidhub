package padej.soup.api.system.discord.callbacks;

import com.sun.jna.Callback;
import padej.protect.ProtIgnore;

@ProtIgnore
public interface DisconnectedCallback extends Callback {
// Sourced by 648k.exe
    void apply(int var1, String var2);
}

