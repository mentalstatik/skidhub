package water.client.mixin;

import net.minecraft.client.render.RenderSetup;
import net.minecraft.util.Identifier;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import water.client.module.features.CustomGlintModule;

@org.spongepowered.asm.mixin.Mixin(RenderSetup.class)
public class RenderSetupMixin {
  @ModifyArg(
      method = "resolveTextures",
      at =
          @At(
              value = "INVOKE",
              target =
                  "Lnet/minecraft/client/texture/TextureManager;getTexture(Lnet/minecraft/util/Identifier;)Lnet/minecraft/client/texture/AbstractTexture;"),
      index = 0)
  private Identifier water$glintTexture(Identifier identifier) {
    return CustomGlintModule.isEnabled(identifier);
  }
}
