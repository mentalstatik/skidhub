package water.client.mixin;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.ingame.HandledScreen;
import net.minecraft.screen.ScreenHandler;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@org.spongepowered.asm.mixin.Mixin(HandledScreen.class)
public abstract class HandledScreenMixin {
  @Shadow @Final protected ScreenHandler handler;

  @Inject(method = "render", at = @At("TAIL"), require = 0)
  private void waterclient_renderGhostSlots(
      DrawContext drawContext,
      int intValue,
      int intValue2,
      float floatValue,
      CallbackInfo callbackInfo) {
    try {
      MinecraftClient instance = MinecraftClient.getInstance();
      if (instance.player != null) {
        ;
      }
    } catch (Throwable failure) {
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
