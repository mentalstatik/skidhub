package water.client.internal;

import java.util.Objects;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.c2s.play.ClientStatusC2SPacket;
import net.minecraft.network.packet.c2s.play.ClientStatusC2SPacket.Mode;
import net.minecraft.network.packet.c2s.play.PlayerActionC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerActionC2SPacket.Action;
import net.minecraft.network.packet.s2c.play.GameJoinS2CPacket;
import net.minecraft.network.packet.s2c.play.PlayerRespawnS2CPacket;
import net.minecraft.util.Hand;

@Environment(EnvType.CLIENT)
public class AdaptiveRotation extends RotationMode implements AlternateMinecraftAccess {
  public static final AdaptiveRotation INSTANCE = new AdaptiveRotation();
  public boolean useItem;
  public boolean releaseItem = true;

  @AlternateSubscribe
  public void onPacket(AlternatePacketEvent alternatePacketEvent) {
    Packet packet = alternatePacketEvent.getPacket();
    SmoothRotation.ensureInitialized();
    Objects.requireNonNull(packet);
    switch (packet) {
      case PlayerActionC2SPacket playerActionC2SPacket when playerActionC2SPacket
          .getAction()
          .equals(Action.RELEASE_USE_ITEM):
        this.releaseItem = true;
        break;
      case ClientStatusC2SPacket clientStatusC2SPacket when clientStatusC2SPacket
          .getMode()
          .equals(Mode.PERFORM_RESPAWN):
        this.releaseItem = true;
        break;
      case PlayerRespawnS2CPacket playerRespawnS2CPacket:
        this.releaseItem = true;
        break;
      case GameJoinS2CPacket gameJoinS2CPacket:
        this.releaseItem = true;
        break;
      default:
    }
  }

  public void updateReleaseItem(Hand hand) {
    SmoothRotation.ensureInitialized();
    if (this.releaseItem) {
      instance.interactionManager.interactItem(instance.player, hand);
      this.releaseItem = false;
    }
    this.useItem = true;
  }

  public void setUseItem(boolean useItem2) {
    this.useItem = useItem2;
  }

  public void setReleaseItem(boolean releaseItem2) {
    this.releaseItem = releaseItem2;
  }

  public boolean isUseItem() {
    return this.useItem;
  }

  public boolean isReleaseItem() {
    return this.releaseItem;
  }
}
