package water.client.mixin;

import java.util.function.Consumer;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.screen.multiplayer.ConnectScreen;
import net.minecraft.client.gui.screen.multiplayer.MultiplayerScreen;
import net.minecraft.client.gui.screen.multiplayer.MultiplayerServerListWidget;
import net.minecraft.client.gui.screen.multiplayer.MultiplayerServerListWidget.Entry;
import net.minecraft.client.gui.screen.multiplayer.MultiplayerServerListWidget.ServerEntry;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.client.network.ServerAddress;
import net.minecraft.client.network.ServerInfo;
import net.minecraft.client.network.ServerInfo.ServerType;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import water.client.internal.AccountButton;
import water.client.internal.AccountServerList;
import water.client.internal.AccountSessionStore;

@org.spongepowered.asm.mixin.Mixin(MultiplayerScreen.class)
public abstract class MultiplayerScreenMixin extends Screen {
  @Shadow protected MultiplayerServerListWidget serverListWidget;
  @Shadow private ButtonWidget buttonEdit;
  @Shadow private ButtonWidget buttonDelete;

  protected MultiplayerScreenMixin(Text title) {
    super(title);
  }

  @Inject(method = "init", at = @At("TAIL"), require = 0)
  private void waterclient_addShortcutButtons(CallbackInfo callbackInfo) {
    MultiplayerScreen screen =
        ((net.minecraft.client.gui.screen.multiplayer.MultiplayerScreen)
            (net.minecraft.client.gui.screen.multiplayer.MultiplayerScreen)
                (net.minecraft.client.gui.screen.multiplayer.MultiplayerScreen)
                    (net.minecraft.client.gui.screen.multiplayer.MultiplayerScreen) (Object) this);
    int index = 0;
    AccountSessionStore.ensureInitialized();
    for (AccountServerList.Server server : AccountServerList.emptyList()) {
      Identifier identifier =
          Identifier.of("ias", "textures/gui/server_shortcuts/" + server.icon() + ".png");
      int x = 8 + index++ * 20;
      String string = server.name();
      Consumer consumer =
          value2 ->
              ConnectScreen.connect(
                  screen,
                  this.client,
                  new ServerAddress(server.address(), 25565),
                  new ServerInfo(server.name(), server.address(), ServerType.OTHER),
                  false,
                  null);
      AccountButton drawableElement = new AccountButton(x, string, consumer);
      this.addDrawableChild(drawableElement);
    }
  }

  @Inject(method = "updateButtonActivationStates", at = @At("TAIL"), require = 0)
  private void waterclient_protectPinnedServerControls(CallbackInfo callbackInfo) {
    if (this.serverListWidget != null) {
      Entry selectedOrNull = this.serverListWidget.getSelectedOrNull();
      if (selectedOrNull instanceof ServerEntry serverEntry
          && "mc.breakproject.pro".equalsIgnoreCase(serverEntry.getServer().address)) {
        if (this.buttonEdit != null) {
          this.buttonEdit.active = false;
        }
        if (this.buttonDelete != null) {
          this.buttonDelete.active = false;
        }
      }
    }
  }
}
