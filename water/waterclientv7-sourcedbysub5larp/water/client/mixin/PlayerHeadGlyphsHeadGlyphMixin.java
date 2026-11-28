package water.client.mixin;

import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import water.client.internal.ChatHeads;

@org.spongepowered.asm.mixin.Mixin(targets = "net/minecraft/client/font/PlayerHeadGlyphs$HeadGlyph")
public abstract class PlayerHeadGlyphsHeadGlyphMixin {
  @ModifyArg(
      method = {"draw", "draw"},
      at =
          @At(
              value = "INVOKE",
              target =
                  "Lnet/minecraft/client/font/PlayerHeadGlyphs$HeadGlyph;drawInternal(Lorg/joml/Matrix4f;Lnet/minecraft/client/render/VertexConsumer;IFFFFFIFFIIII)V",
              ordinal = 0),
      index = 3,
      require = 0)
  public float leftHead(float floatValue) {
    return !ChatHeads.tertiaryEnabled
        ? floatValue
        : floatValue + ChatHeads.chatHeadsOptions.threeDeeNess();
  }

  @ModifyArg(
      method = {"draw", "draw"},
      at =
          @At(
              value = "INVOKE",
              target =
                  "Lnet/minecraft/client/font/PlayerHeadGlyphs$HeadGlyph;drawInternal(Lorg/joml/Matrix4f;Lnet/minecraft/client/render/VertexConsumer;IFFFFFIFFIIII)V",
              ordinal = 0),
      index = 4,
      require = 0)
  public float rightHead(float floatValue) {
    return !ChatHeads.tertiaryEnabled
        ? floatValue
        : floatValue + ChatHeads.chatHeadsOptions.threeDeeNess();
  }

  @ModifyArg(
      method = {"draw", "draw"},
      at =
          @At(
              value = "INVOKE",
              target =
                  "Lnet/minecraft/client/font/PlayerHeadGlyphs$HeadGlyph;drawInternal(Lorg/joml/Matrix4f;Lnet/minecraft/client/render/VertexConsumer;IFFFFFIFFIIII)V",
              ordinal = 1),
      index = 4,
      require = 0)
  public float rightHat(float floatValue) {
    return !ChatHeads.tertiaryEnabled
        ? floatValue
        : floatValue + 2.0F * ChatHeads.chatHeadsOptions.threeDeeNess();
  }

  @ModifyArg(
      method = {"draw", "draw"},
      at =
          @At(
              value = "INVOKE",
              target =
                  "Lnet/minecraft/client/font/PlayerHeadGlyphs$HeadGlyph;drawInternal(Lorg/joml/Matrix4f;Lnet/minecraft/client/render/VertexConsumer;IFFFFFIFFIIII)V",
              ordinal = 1),
      index = 5,
      require = 0)
  public float topHat(float floatValue) {
    return !ChatHeads.tertiaryEnabled
        ? floatValue
        : floatValue - ChatHeads.chatHeadsOptions.threeDeeNess();
  }

  @ModifyArg(
      method = {"draw", "draw"},
      at =
          @At(
              value = "INVOKE",
              target =
                  "Lnet/minecraft/client/font/PlayerHeadGlyphs$HeadGlyph;drawInternal(Lorg/joml/Matrix4f;Lnet/minecraft/client/render/VertexConsumer;IFFFFFIFFIIII)V",
              ordinal = 1),
      index = 6,
      require = 0)
  public float bottomHat(float floatValue) {
    return !ChatHeads.tertiaryEnabled
        ? floatValue
        : floatValue + ChatHeads.chatHeadsOptions.threeDeeNess();
  }
}
