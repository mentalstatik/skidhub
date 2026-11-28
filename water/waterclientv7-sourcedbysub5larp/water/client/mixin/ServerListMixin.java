package water.client.mixin;

import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import net.minecraft.client.network.ServerInfo;
import net.minecraft.client.network.ServerInfo.ServerType;
import net.minecraft.client.option.ServerList;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@org.spongepowered.asm.mixin.Mixin(ServerList.class)
public abstract class ServerListMixin {
  @Unique private static final String WATERCLIENT_PINNED_NAME = "BreakProject";
  @Unique private static final String WATERCLIENT_PINNED_ADDRESS = "mc.breakproject.pro";
  @Shadow @Final private List<ServerInfo> servers;
  @Shadow @Final private List<ServerInfo> hiddenServers;

  @Shadow
  public abstract void saveFile();

  @Inject(method = "loadFile", at = @At("TAIL"), require = 0)
  private void waterclient_pinBreakProject(CallbackInfo callbackInfo) {
    ServerInfo serverInfo = null;
    boolean flag = false;
    Iterator iterator = this.servers.iterator();
    while (iterator.hasNext()) {
      ServerInfo serverInfo2 = (ServerInfo) iterator.next();
      if (waterclient_isPinned(serverInfo2)) {
        if (serverInfo == null) {
          serverInfo = serverInfo2;
        } else {
          iterator.remove();
          flag = true;
        }
      }
    }
    iterator = this.hiddenServers.iterator();
    while (iterator.hasNext()) {
      ServerInfo serverInfo3 = (ServerInfo) iterator.next();
      if (waterclient_isPinned(serverInfo3)) {
        iterator.remove();
        if (serverInfo == null) {
          serverInfo = serverInfo3;
        }
        flag = true;
      }
    }
    if (serverInfo == null) {
      serverInfo = new ServerInfo("BreakProject", "mc.breakproject.pro", ServerType.OTHER);
      flag = true;
    }
    if (!"BreakProject".equals(serverInfo.name)
        || !"mc.breakproject.pro".equals(serverInfo.address)) {
      serverInfo.name = "BreakProject";
      serverInfo.address = "mc.breakproject.pro";
      flag = true;
    }
    if (this.servers.isEmpty() || this.servers.getFirst() != serverInfo) {
      this.servers.remove(serverInfo);
      this.servers.addFirst(serverInfo);
      flag = true;
    }
    if (flag) {
      this.saveFile();
    }
  }

  @Inject(
      method = "add(Lnet/minecraft/client/network/ServerInfo;Z)V",
      at = @At("HEAD"),
      cancellable = true,
      require = 0)
  private void waterclient_preventDuplicate(
      ServerInfo serverInfo, boolean flag, CallbackInfo callbackInfo) {
    if (waterclient_isPinned(serverInfo)
        && this.servers.stream().anyMatch(ServerListMixin::waterclient_isPinned)) {
      callbackInfo.cancel();
    }
  }

  @Inject(method = "remove", at = @At("HEAD"), cancellable = true, require = 0)
  private void waterclient_preventRemoval(ServerInfo serverInfo, CallbackInfo callbackInfo) {
    if (waterclient_isPinned(serverInfo)) {
      callbackInfo.cancel();
    }
  }

  @Inject(method = "swapEntries", at = @At("HEAD"), cancellable = true, require = 0)
  private void waterclient_preventMove(
      int commandSuggestionScroll, int commandSuggestionScroll2, CallbackInfo callbackInfo) {
    if (waterclient_isPinned(this.servers.get(commandSuggestionScroll))
        || waterclient_isPinned(this.servers.get(commandSuggestionScroll2))) {
      callbackInfo.cancel();
    }
  }

  @Inject(method = "set", at = @At("HEAD"), cancellable = true, require = 0)
  private void waterclient_preventEdit(
      int commandSuggestionScroll, ServerInfo serverInfo, CallbackInfo callbackInfo) {
    if (waterclient_isPinned(this.servers.get(commandSuggestionScroll))) {
      callbackInfo.cancel();
    }
  }

  private static boolean waterclient_isPinned(ServerInfo serverInfo) {
    if (serverInfo != null && serverInfo.address != null) {
      String text = serverInfo.address.trim().toLowerCase(Locale.ROOT);
      return "mc.breakproject.pro".equals(text) || "mc.breakproject.pro:25565".equals(text);
    } else {
      return false;
    }
  }
}
