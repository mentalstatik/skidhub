package water.client.mixin;

import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.Entity;
import net.minecraft.text.Text;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import water.client.module.features.AutoFlyModule;
import water.client.module.features.FakeRolesModule;
import water.client.module.features.FreeLookModule;
import water.client.module.features.FreecamModule;
import water.client.module.features.NameProtectModule;
import water.client.module.features.SpawnerProtectModule;

@org.spongepowered.asm.mixin.Mixin(Entity.class)
public class EntityOnChangeLookDirectionMixin {
  @Inject(method = "changeLookDirection", at = @At("HEAD"), cancellable = true)
  private void onChangeLookDirection(
      double doubleValue, double doubleValue2, CallbackInfo callbackInfo) {
    Entity entity =
        ((net.minecraft.entity.Entity)
            (net.minecraft.entity.Entity)
                (net.minecraft.entity.Entity) (net.minecraft.entity.Entity) (Object) this);
    if (entity == MinecraftClient.getInstance().player) {
      if (FreecamModule.INSTANCE != null && FreecamModule.INSTANCE.isEnabled()) {
        FreecamModule.INSTANCE.clamp(
            doubleValue * 0.15 * FreecamModule.INSTANCE.getSecondaryAmount(),
            doubleValue2 * 0.15 * FreecamModule.INSTANCE.getSecondaryAmount());
        callbackInfo.cancel();
      } else {
        if (FreeLookModule.INSTANCE != null
            && FreeLookModule.INSTANCE.isEnabledForFreeLookModule()) {
          FreeLookModule.INSTANCE.isEnabled(doubleValue, doubleValue2);
          callbackInfo.cancel();
        }
      }
    }
  }

  @Inject(method = "isSneaking", at = @At("HEAD"), cancellable = true)
  private void onIsSneaking(CallbackInfoReturnable<Boolean> callbackInfoReturnable) {
    if (!SpawnerProtectModule.isEnabledForINSTANCE() && !AutoFlyModule.isEnabledForINSTANCE()) {
      if ((FreecamModule.INSTANCE != null && FreecamModule.INSTANCE.isEnabled())
          && (Object) this == MinecraftClient.getInstance().player) {
        callbackInfoReturnable.setReturnValue(FreecamModule.INSTANCE.isSneak());
      }
    }
  }

  @Inject(method = "shouldRender(D)Z", at = @At("HEAD"), cancellable = true)
  private void onShouldRender(
      double doubleValue, CallbackInfoReturnable<Boolean> callbackInfoReturnable) {
    if (FreecamModule.INSTANCE != null
        && FreecamModule.INSTANCE.isEnabled()
        && doubleValue < 25600.0) {
      callbackInfoReturnable.setReturnValue(true);
    }
  }

  @Inject(method = "getDisplayName", at = @At("RETURN"), cancellable = true)
  private void onGetDisplayName(CallbackInfoReturnable<Text> callbackInfoReturnable) {
    if (FakeRolesModule.isActive()) {
      Text append = FakeRolesModule.getAppend(callbackInfoReturnable.getReturnValue());
      if (append != callbackInfoReturnable.getReturnValue()) {
        callbackInfoReturnable.setReturnValue(append);
        return;
      }
    }
    if (NameProtectModule.instance != null
        && NameProtectModule.instance.isEnabled()
        && MinecraftClient.getInstance().getSession() != null) {
      String username = MinecraftClient.getInstance().getSession().getUsername();
      if (username != null) {
        Text text = callbackInfoReturnable.getReturnValue();
        if (text != null) {
          String string = text.getString();
          if (string.contains(username)) {
            callbackInfoReturnable.setReturnValue(
                Text.literal(string.replace(username, NameProtectModule.instance.getFakeName())));
          }
        }
      }
    }
  }

  @Inject(method = "getName", at = @At("RETURN"), cancellable = true)
  private void onGetName(CallbackInfoReturnable<Text> callbackInfoReturnable) {
    if (FakeRolesModule.isActive()) {
      Text append = FakeRolesModule.getAppend(callbackInfoReturnable.getReturnValue());
      if (append != callbackInfoReturnable.getReturnValue()) {
        callbackInfoReturnable.setReturnValue(append);
        return;
      }
    }
    if (NameProtectModule.instance != null
        && NameProtectModule.instance.isEnabled()
        && MinecraftClient.getInstance().getSession() != null) {
      String username = MinecraftClient.getInstance().getSession().getUsername();
      if (username != null) {
        Text text = callbackInfoReturnable.getReturnValue();
        if (text != null) {
          String string = text.getString();
          if (string.contains(username)) {
            callbackInfoReturnable.setReturnValue(
                Text.literal(string.replace(username, NameProtectModule.instance.getFakeName())));
          }
        }
      }
    }
  }
}
