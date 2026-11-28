package water.client.mixin;

import com.llamalad7.mixinextras.sugar.Local;
import java.util.function.Supplier;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.texture.NativeImage;
import net.minecraft.client.texture.NativeImageBackedTexture;
import net.minecraft.client.texture.PlayerSkinTextureDownloader;
import net.minecraft.util.AssetInfo.TextureAsset;
import net.minecraft.util.Identifier;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import water.client.internal.ChatHeads;

@org.spongepowered.asm.mixin.Mixin(PlayerSkinTextureDownloader.class)
public abstract class PlayerSkinTextureDownloaderMixin {
  @ModifyArg(
      method = "registerTexture",
      at =
          @At(
              value = "INVOKE",
              target =
                  "Ljava/util/concurrent/CompletableFuture;supplyAsync(Ljava/util/function/Supplier;Ljava/util/concurrent/Executor;)Ljava/util/concurrent/CompletableFuture;"),
      require = 0)
  private static Supplier<?> chatheads_registerBlendedHeadTexture(
      Supplier<?> supplier,
      @Local(argsOnly = true) TextureAsset textureAsset,
      @Local(argsOnly = true) NativeImage nativeImage) {
    return () -> {
      Identifier identifier = textureAsset.texturePath();
      if (identifier.getPath().startsWith("skins/")) {
        MinecraftClient.getInstance()
            .getTextureManager()
            .registerTexture(
                ChatHeads.of(identifier),
                new NativeImageBackedTexture(
                    () -> "Chat Head of " + identifier.getPath(), ChatHeads.getWidth(nativeImage)));
        ChatHeads.IDENTIFIERS.add(identifier);
      }
      return supplier.get();
    };
  }
}
