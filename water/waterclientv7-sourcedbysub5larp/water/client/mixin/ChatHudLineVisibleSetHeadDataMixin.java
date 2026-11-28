package water.client.mixin;

import net.minecraft.client.gui.hud.ChatHudLine.Visible;
import org.jetbrains.annotations.NotNull;
import org.spongepowered.asm.mixin.Unique;
import water.client.internal.ChatHeadPlayer;
import water.client.internal.ChatMessageHeadAccess;

@org.spongepowered.asm.mixin.Mixin(Visible.class)
public abstract class ChatHudLineVisibleSetHeadDataMixin implements ChatMessageHeadAccess {
  @Unique @NotNull public ChatHeadPlayer chatheads_headData = ChatHeadPlayer.INSTANCE;

  @Override
  public void chatheads_setHeadData(@NotNull ChatHeadPlayer chatheads_headData2) {
    this.chatheads_headData = chatheads_headData2;
  }

  @NotNull
  @Override
  public ChatHeadPlayer chatheads_getHeadData() {
    return this.chatheads_headData;
  }
}
