package water.client.mixin;

import com.llamalad7.mixinextras.sugar.Share;
import com.llamalad7.mixinextras.sugar.ref.LocalRef;
import java.util.UUID;
import net.minecraft.client.network.ClientPlayNetworkHandler;
import net.minecraft.client.network.PlayerListEntry;
import net.minecraft.network.message.SignedMessage;
import net.minecraft.network.packet.s2c.play.ChatMessageS2CPacket;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import water.client.internal.ChatHeads;

@org.spongepowered.asm.mixin.Mixin(ClientPlayNetworkHandler.class)
public abstract class ClientPlayNetworkHandlerCaptureSenderInfoMixin {
  @Shadow
  @Nullable
  public abstract PlayerListEntry getPlayerListEntry(UUID uuid);

  @Inject(
      method = "onChatMessage",
      at =
          @At(
              value = "INVOKE",
              target =
                  "Lnet/minecraft/client/network/message/MessageHandler;onChatMessage(Lnet/minecraft/network/message/SignedMessage;Lcom/mojang/authlib/GameProfile;Lnet/minecraft/network/message/MessageType$Parameters;)V"),
      require = 0)
  public void chatheads_captureSenderInfo(
      ChatMessageS2CPacket chatMessageS2CPacket,
      CallbackInfo callbackInfo,
      @Share("senderInfo") LocalRef<PlayerListEntry> localRef) {
    PlayerListEntry playerListEntry = this.getPlayerListEntry(chatMessageS2CPacket.sender());
    localRef.set(playerListEntry);
  }

  @ModifyArg(
      method = "onChatMessage",
      at =
          @At(
              value = "INVOKE",
              target =
                  "Lnet/minecraft/client/network/message/MessageHandler;onChatMessage(Lnet/minecraft/network/message/SignedMessage;Lcom/mojang/authlib/GameProfile;Lnet/minecraft/network/message/MessageType$Parameters;)V"),
      index = 0,
      require = 0)
  public SignedMessage chatheads_rememberSenderInfo(
      SignedMessage signedMessage, @Share("senderInfo") LocalRef<PlayerListEntry> localRef) {
    ChatHeads.applyChatHeads(signedMessage, localRef.get());
    return signedMessage;
  }
}
