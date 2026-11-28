package water.client.mixin;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.world.ClientWorld;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import water.client.internal.AlternateClientTickEvent;
import water.client.internal.AlternateEventManager;
import water.client.internal.ClientBootstrap;
import water.client.internal.WorldLoadEvent;
import water.client.module.features.FreecamModule;

@Environment(EnvType.CLIENT)
@org.spongepowered.asm.mixin.Mixin(MinecraftClient.class)
public abstract class MinecraftClientUpdateFreecamPerDisplayedFrameMixin {
  @Inject(method = "render", at = @At("HEAD"))
  private void water$updateFreecamPerDisplayedFrame(boolean flag, CallbackInfo callbackInfo) {
    FreecamModule INSTANCE = FreecamModule.INSTANCE;
    if (INSTANCE != null && INSTANCE.isEnabled()) {
      INSTANCE.isPressedAndNanoTime();
    }
  }

  @Inject(method = "tick", at = @At("HEAD"))
  private void initRenderer(CallbackInfo callbackInfo) {
    if (ClientBootstrap.isPrimaryEnabled()) {
      ClientBootstrap.resetGlRenderBackend();
    }
  }

  @Inject(method = "tick", at = @At("TAIL"))
  private void publishClientTick(CallbackInfo callbackInfo) {
    if (ClientBootstrap.isPrimaryEnabled()) {
      MinecraftClient minecraftClient =
          ((net.minecraft.client.MinecraftClient)
              (net.minecraft.client.MinecraftClient)
                  (net.minecraft.client.MinecraftClient)
                      (net.minecraft.client.MinecraftClient) (Object) this);
      if (!minecraftClient.isPaused()) {
        ClientPlayerEntity player = minecraftClient.player;
        ClientWorld world = minecraftClient.world;
        if (player != null && world != null) {
          AlternateEventManager.computeGetClass(new AlternateClientTickEvent(minecraftClient));
        }
      }
    }
  }

  @Inject(method = "joinWorld", at = @At("TAIL"))
  public void loadWorld(CallbackInfo callbackInfo) {
    AlternateEventManager.computeGetClass(new WorldLoadEvent());
  }
}
