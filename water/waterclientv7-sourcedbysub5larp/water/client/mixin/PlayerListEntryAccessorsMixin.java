package water.client.mixin;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.network.PlayerListEntry;

@Environment(EnvType.CLIENT)
@org.spongepowered.asm.mixin.Mixin(PlayerListEntry.class)
public abstract class PlayerListEntryAccessorsMixin {}
