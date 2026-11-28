package water.client.mixin;

import com.mojang.authlib.exceptions.MinecraftClientHttpException;
import com.mojang.authlib.minecraft.UserApiService;
import com.mojang.authlib.yggdrasil.response.KeyPairResponse;
import net.minecraft.client.session.ProfileKeysImpl;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@org.spongepowered.asm.mixin.Mixin(ProfileKeysImpl.class)
public abstract class ProfileKeysImplMixin {
  @Redirect(
      method = "fetchKeyPair",
      at =
          @At(
              value = "INVOKE",
              target =
                  "Lcom/mojang/authlib/minecraft/UserApiService;getKeyPair()Lcom/mojang/authlib/yggdrasil/response/KeyPairResponse;"),
      require = 0)
  private KeyPairResponse waterclient_skipUnauthorizedProfileKeyFetch(
      UserApiService userApiService) {
    try {
      return userApiService.getKeyPair();
    } catch (MinecraftClientHttpException failure) {
      if (failure.getStatus() == 401) {
        return null;
      } else {
        throw failure;
      }
    }
  }

  @Unique
  private static MinecraftClientHttpException computeMinecraftClientHttpException(
      MinecraftClientHttpException minecraftClientHttpException) {
    return minecraftClientHttpException;
  }
}
