package water.client.mixin;

import net.minecraft.client.MinecraftClient;
import net.minecraft.util.crash.CrashReport;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import water.client.internal.CrashReports;

@org.spongepowered.asm.mixin.Mixin(MinecraftClient.class)
public class MinecraftClientOnCrashMixin {
  @Inject(
      method = "printCrashReport(Lnet/minecraft/util/crash/CrashReport;)V",
      at = @At("HEAD"),
      require = 0)
  private void waterclient_onCrash(CrashReport crashReport, CallbackInfo callbackInfo) {
    try {
      crashReport.getMessage();
      crashReport.getCause();
      CrashReports.initialize();
    } catch (Throwable failure) {
    }
  }
}
