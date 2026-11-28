package water.client.mixin;

import java.io.File;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.option.GameOptions;
import net.minecraft.client.session.Session;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import water.client.internal.AccountManager;
import water.client.internal.EventBus;
import water.client.internal.OfflineSession;
import water.client.internal.PlayerHealth;
import water.client.internal.PlayerUpdateEvent;
import water.client.internal.ProfilePanel;

@org.spongepowered.asm.mixin.Mixin(MinecraftClient.class)
public abstract class MinecraftClientSetSessionMixin {
  @Unique private static final String WATERCLIENT_DEFAULTS_MARKER = ".waterclient-defaults-applied";
  @Shadow @Final public GameOptions options;
  @Shadow @Final public File runDirectory;
  @Shadow @Mutable private Session session;

  private void waterclient_setSession(Session session2) {
    this.session = session2;
  }

  @Inject(method = "<init>", at = @At("TAIL"), require = 0)
  private void waterclient_initIas(CallbackInfo callbackInfo) {
    OfflineSession.setSessions(this::waterclient_setSession);
    AccountManager.getGameDir();
  }

  @Inject(method = "close", at = @At("HEAD"), require = 0)
  private void waterclient_closeIas(CallbackInfo callbackInfo) {
    AccountManager.resetEnabled();
  }

  @Inject(method = "isMultiplayerEnabled", at = @At("HEAD"), cancellable = true, require = 0)
  private void waterclient_enableMultiplayer(
      CallbackInfoReturnable<Boolean> callbackInfoReturnable) {
    callbackInfoReturnable.setReturnValue(true);
  }

  @Inject(method = "tick", at = @At("HEAD"), require = 0)
  private void waterclient_preTickEvent(CallbackInfo callbackInfo) {
    PlayerHealth.getNetworkHandlerForInstance();
    ProfilePanel.getINSTANCE().getWindowForMsdfFont();
    EventBus.getINSTANCE().isEnabled(new PlayerUpdateEvent(PlayerUpdateEvent.Phase.PRE));
  }

  @Inject(method = "tick", at = @At("RETURN"), require = 0)
  private void waterclient_postTickEvent(CallbackInfo callbackInfo) {
    EventBus.getINSTANCE().isEnabled(new PlayerUpdateEvent(PlayerUpdateEvent.Phase.POST));
  }
}
