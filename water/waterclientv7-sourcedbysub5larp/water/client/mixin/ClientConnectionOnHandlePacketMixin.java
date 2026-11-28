package water.client.mixin;

import dev.wateroffline.OfflineReflection;
import io.netty.channel.ChannelFutureListener;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import net.minecraft.network.ClientConnection;
import net.minecraft.network.listener.PacketListener;
import net.minecraft.network.packet.Packet;
import net.minecraft.text.Text;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import water.client.module.FeatureModule;
import water.client.module.ModuleManager;

@org.spongepowered.asm.mixin.Mixin(ClientConnection.class)
public class ClientConnectionOnHandlePacketMixin {
  @Inject(method = "handlePacket", at = @At("HEAD"), cancellable = true)
  private static void onHandlePacket(
      Packet<?> packet, PacketListener packetListener, CallbackInfo callbackInfo) {
    try {
      FeatureModule string = ModuleManager.INSTANCE.computeString("RTP Home Reset");
      if (string != null && string.isEnabled() && containsBlockedText(packet)) {
        callbackInfo.cancel();
        return;
      }
      ModuleManager.INSTANCE.isEnabled(packet);
    } catch (Exception failure) {
    }
  }

  private static boolean containsBlockedText(Object value2) {
    if (value2 == null) {
      return false;
    }
    for (Method method2 : value2.getClass().getDeclaredMethods()) {
      if (method2.getParameterCount() == 0) {
        try {
          method2.setAccessible(true);
          Object value3 = OfflineReflection.invoke(method2, value2, new Object[0]);
          if (value3 instanceof Text text) {
            if (isBlocked(text.getString())) {
              return true;
            }
            if (isBlocked(text.getString())) {
              return true;
            }
          }
          if (value3 instanceof String text2 && isBlocked(text2)) {
            return true;
          }
        } catch (Throwable failure) {
        }
      }
    }
    for (Class value4 = value2.getClass(); value4 != null; value4 = value4.getSuperclass()) {
      for (Field field : value4.getDeclaredFields()) {
        try {
          field.setAccessible(true);
          Object value5 = OfflineReflection.get(field, value2);
          if (value5 instanceof Text text3 && isBlocked(text3.getString())) {
            return true;
          }
          if (value5 instanceof String text4 && isBlocked(text4)) {
            return true;
          }
        } catch (Throwable failure2) {
        }
      }
    }
    return false;
  }

  private static boolean isBlocked(String text) {
    if (text == null) {
      return false;
    }
    String text2 = text.toLowerCase();
    return text2.contains("home deleted")
        || text2.contains("home set")
        || text2.contains("teleported to a random location")
        || text2.contains("teleported to your home");
  }

  @Inject(
      method =
          "send(Lnet/minecraft/network/packet/Packet;Lio/netty/channel/ChannelFutureListener;Z)V",
      at = @At("HEAD"),
      cancellable = true)
  private void onSend(
      Packet<?> packet,
      ChannelFutureListener channelFutureListener,
      boolean flag,
      CallbackInfo callbackInfo) {
    try {
      ModuleManager.INSTANCE.isEnabledForFeatureModules(packet);
    } catch (Exception failure) {
    }
  }

  @Unique
  private static Throwable computeThrowable(Throwable throwable) {
    return throwable;
  }

  @Unique
  private static Throwable computeThrowableWithThrowable(Throwable throwable) {
    return throwable;
  }
}
