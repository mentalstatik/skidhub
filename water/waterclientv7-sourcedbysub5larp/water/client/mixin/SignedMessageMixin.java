package water.client.mixin;

import net.minecraft.client.network.PlayerListEntry;
import net.minecraft.network.message.SignedMessage;
import org.spongepowered.asm.mixin.Unique;
import water.client.internal.ChatLineOwnerAccess;

@org.spongepowered.asm.mixin.Mixin(SignedMessage.class)
public abstract class SignedMessageMixin implements ChatLineOwnerAccess {
  @Unique private PlayerListEntry chatheads_owner;

  @Override
  public void chatheads_setOwner(PlayerListEntry chatheads_owner2) {
    this.chatheads_owner = chatheads_owner2;
  }

  @Override
  public PlayerListEntry chatheads_getOwner() {
    return this.chatheads_owner;
  }
}
