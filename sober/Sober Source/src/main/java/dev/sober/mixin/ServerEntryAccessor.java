package dev.sober.mixin;

import net.minecraft.client.gui.screen.multiplayer.MultiplayerServerListWidget.ServerEntry;
import net.minecraft.client.gui.screen.world.WorldIcon;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(ServerEntry.class)
public interface ServerEntryAccessor {
   @Accessor("icon")
   WorldIcon sober$icon();

   @Accessor("favicon")
   byte[] sober$favicon();
}
