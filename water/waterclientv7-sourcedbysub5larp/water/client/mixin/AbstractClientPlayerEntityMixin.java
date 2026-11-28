package water.client.mixin;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.entity.player.SkinTextures;
import net.minecraft.util.AssetInfo.TextureAsset;
import net.minecraft.util.AssetInfo.TextureAssetInfo;
import net.minecraft.util.Identifier;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import water.client.internal.CapeGradientTexture;
import water.client.legacy.module.CustomizationModule;

@org.spongepowered.asm.mixin.Mixin(AbstractClientPlayerEntity.class)
public class AbstractClientPlayerEntityMixin {
  @Unique
  private static final Identifier WATERCLIENT_CAPE_ASSET_ID =
      Identifier.of("waterclient", "capes/cape");

  @Unique
  private static final Identifier WATERCLIENT_CAPE_TEXTURE =
      Identifier.of("waterclient", "textures/capes/cape.png");

  @Unique
  private static final Identifier VANILLA_ELYTRA_ASSET_ID =
      Identifier.of("minecraft", "entity/equipment/wings/elytra");

  @Unique
  private static final Identifier VANILLA_ELYTRA_TEXTURE =
      Identifier.of("minecraft", "textures/entity/equipment/wings/elytra.png");

  @Unique
  private static final TextureAsset WATERCLIENT_CAPE_ASSET =
      new TextureAssetInfo(WATERCLIENT_CAPE_ASSET_ID, WATERCLIENT_CAPE_TEXTURE);

  @Unique
  private static final TextureAsset VANILLA_ELYTRA_ASSET =
      new TextureAssetInfo(VANILLA_ELYTRA_ASSET_ID, VANILLA_ELYTRA_TEXTURE);

  @Inject(method = "getSkinTextures", at = @At("RETURN"), cancellable = true, require = 0)
  private void waterclient_replaceCape(
      CallbackInfoReturnable<SkinTextures> callbackInfoReturnable) {
    AbstractClientPlayerEntity abstractClientPlayerEntity =
        ((net.minecraft.client.network.AbstractClientPlayerEntity)
            (net.minecraft.client.network.AbstractClientPlayerEntity)
                (net.minecraft.client.network.AbstractClientPlayerEntity)
                    (net.minecraft.client.network.AbstractClientPlayerEntity) (Object) this);
    MinecraftClient instance = MinecraftClient.getInstance();
    if (instance.player != null
        && waterclient_shouldUseCustomCape(abstractClientPlayerEntity, instance.player)) {
      CustomizationModule instanceForINSTANCE = CustomizationModule.getINSTANCEForINSTANCE();
      if (instanceForINSTANCE == null || !instanceForINSTANCE.isWings(abstractClientPlayerEntity)) {
        CapeGradientTexture.computeCount();
        SkinTextures skinTextures = callbackInfoReturnable.getReturnValue();
        if (skinTextures != null) {
          callbackInfoReturnable.setReturnValue(
              new SkinTextures(
                  skinTextures.body(),
                  CapeGradientTexture.getTextureAsset(),
                  skinTextures.elytra() == null ? VANILLA_ELYTRA_ASSET : skinTextures.elytra(),
                  skinTextures.model(),
                  skinTextures.secure()));
        }
      }
    }
  }

  @Unique
  private static boolean waterclient_shouldUseCustomCape(
      AbstractClientPlayerEntity abstractClientPlayerEntity,
      AbstractClientPlayerEntity abstractClientPlayerEntity2) {
    return abstractClientPlayerEntity.getUuid().equals(abstractClientPlayerEntity2.getUuid());
  }
}
