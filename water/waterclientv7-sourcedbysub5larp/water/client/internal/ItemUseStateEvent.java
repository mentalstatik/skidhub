package water.client.internal;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;

@Environment(EnvType.CLIENT)
public class ItemUseStateEvent extends AlternateCancellableEvent {
  byte type;

  public byte getType() {
    return this.type;
  }

  public void setType(byte type2) {
    this.type = type2;
  }

  public ItemUseStateEvent(byte type2) {
    this.type = type2;
  }
}
