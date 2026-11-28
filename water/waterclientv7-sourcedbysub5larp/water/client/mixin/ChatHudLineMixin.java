package water.client.mixin;

import net.minecraft.client.gui.hud.ChatHudLine;
import org.jetbrains.annotations.NotNull;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import water.client.internal.ChatHeadPlayer;
import water.client.internal.ChatHeads;
import water.client.internal.ChatMessageHeadAccess;

@org.spongepowered.asm.mixin.Mixin(ChatHudLine.class)
public abstract class ChatHudLineMixin implements ChatMessageHeadAccess {
  @Unique @NotNull public ChatHeadPlayer chatheads_headData = ChatHeadPlayer.INSTANCE;

  @Inject(method = "<init>", at = @At("TAIL"), require = 0)
  public void chatheads_setOwnerForFirstLine(CallbackInfo callbackInfo) {
    this.chatheads_headData = ChatHeads.getChatHeadPlayer();
    ChatHeads.updateINSTANCEChatHeadPlayer(ChatHeadPlayer.INSTANCE);
  }

  @NotNull
  @Override
  public ChatHeadPlayer chatheads_getHeadData() {
    return this.chatheads_headData;
  }
}
