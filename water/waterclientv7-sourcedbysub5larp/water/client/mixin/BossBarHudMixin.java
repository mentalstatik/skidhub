package water.client.mixin;

import java.util.Map;
import java.util.UUID;
import net.minecraft.client.gui.hud.BossBarHud;
import net.minecraft.client.gui.hud.ClientBossBar;
import org.spongepowered.asm.mixin.gen.Accessor;

@org.spongepowered.asm.mixin.Mixin(BossBarHud.class)
public interface BossBarHudMixin {
  @Accessor("bossBars")
  Map<UUID, ClientBossBar> waterclient_getEvents();
}
