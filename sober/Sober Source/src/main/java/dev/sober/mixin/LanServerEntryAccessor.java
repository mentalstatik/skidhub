package dev.sober.mixin;

import net.minecraft.client.gui.screen.multiplayer.MultiplayerServerListWidget.LanServerEntry;
import net.minecraft.client.network.LanServerInfo;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(LanServerEntry.class)
public interface LanServerEntryAccessor {
   @Accessor("server")
   LanServerInfo sober$server();
}
