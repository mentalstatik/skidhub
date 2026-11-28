package water.client.mixin;

import com.mojang.authlib.GameProfile;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.PlayerListEntry;
import net.minecraft.entity.player.SkinTextures;
import net.minecraft.text.Text;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import water.client.module.features.FakeRolesModule;
import water.client.module.features.SkinChangerModule;

@org.spongepowered.asm.mixin.Mixin(PlayerListEntry.class)
public abstract class PlayerListEntryOverrideListEntrySkinMixin {
  @Shadow
  public abstract GameProfile getProfile();

  @Inject(method = "getSkinTextures", at = @At("HEAD"), cancellable = true)
  private void water$overrideListEntrySkin(
      CallbackInfoReturnable<SkinTextures> callbackInfoReturnable) {
    GameProfile profile = this.getProfile();
    if (profile != null && profile.id() != null) {
      SkinTextures session = SkinChangerModule.getSession(profile.id());
      if (session != null) {
        callbackInfoReturnable.setReturnValue(session);
      }
    }
  }

  @Inject(method = "getDisplayName", at = @At("RETURN"), cancellable = true)
  private void water$fakeRoleDisplayName(CallbackInfoReturnable<Text> callbackInfoReturnable) {
    if (FakeRolesModule.isActive()) {
      GameProfile profile = this.getProfile();
      MinecraftClient instance = MinecraftClient.getInstance();
      if (profile != null && profile.id() != null && instance != null && instance.player != null) {
        if (profile.id().equals(instance.player.getUuid())) {
          Text active = FakeRolesModule.isActive(profile.name());
          if (active != null) {
            callbackInfoReturnable.setReturnValue(active);
          }
        }
      }
    }
  }
}
