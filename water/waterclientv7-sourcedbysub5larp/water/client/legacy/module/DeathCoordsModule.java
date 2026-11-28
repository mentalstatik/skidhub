package water.client.legacy.module;

import java.util.Locale;
import net.minecraft.network.packet.s2c.play.DeathMessageS2CPacket;
import net.minecraft.text.ClickEvent.CopyToClipboard;
import net.minecraft.text.MutableText;
import net.minecraft.text.Text;
import water.client.internal.PacketEvent;
import water.client.internal.Subscribe;
import water.client.legacy.LegacyCategory;
import water.client.legacy.LegacyModule;

public final class DeathCoordsModule extends LegacyModule {
  public DeathCoordsModule() {
    super("Death Coords", "Выводит координаты смерти в чат.", LegacyCategory.UTILS);
  }

  @Subscribe
  private void onPacket(PacketEvent packetEvent) {
    OptimizationModule.ensureInitialized();
    if (packetEvent.matchesState() && this.instance.player != null && this.instance.world != null) {
      if (packetEvent.getPacket() instanceof DeathMessageS2CPacket) {
        String string =
            String.format(
                Locale.ROOT,
                "%.0f %.0f %.0f",
                this.instance.player.getX(),
                this.instance.player.getY(),
                this.instance.player.getZ());
        MutableText message =
            Text.literal(string).styled(style -> style.withClickEvent(new CopyToClipboard(string)));
        this.instance.player.sendMessage(message, false);
      }
    }
  }
}
