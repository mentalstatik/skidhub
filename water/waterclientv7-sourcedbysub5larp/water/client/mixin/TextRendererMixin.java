package water.client.mixin;

import net.minecraft.client.font.TextRenderer;
import net.minecraft.text.OrderedText;
import net.minecraft.text.StringVisitable;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import water.client.internal.FakeRoleText;
import water.client.internal.ProtectedNameText;

@org.spongepowered.asm.mixin.Mixin(TextRenderer.class)
public class TextRendererMixin {
  @ModifyVariable(
      method =
          "prepare(Ljava/lang/String;FFIZI)Lnet/minecraft/client/font/TextRenderer$GlyphDrawable;",
      at = @At("HEAD"),
      ordinal = 0,
      argsOnly = true)
  private String water$replacePreparedString(String text) {
    return FakeRoleText.isBlank(ProtectedNameText.isBlank(text));
  }

  @ModifyVariable(
      method =
          "prepare(Lnet/minecraft/text/OrderedText;FFIZZI)Lnet/minecraft/client/font/TextRenderer$GlyphDrawable;",
      at = @At("HEAD"),
      ordinal = 0,
      argsOnly = true)
  private OrderedText water$replacePreparedOrderedText(OrderedText orderedText) {
    return FakeRoleText.canMethod(ProtectedNameText.isBlank(orderedText));
  }

  @ModifyVariable(
      method =
          "drawWithOutline(Lnet/minecraft/text/OrderedText;FFIILorg/joml/Matrix4f;Lnet/minecraft/client/render/VertexConsumerProvider;I)V",
      at = @At("HEAD"),
      ordinal = 0,
      argsOnly = true)
  private OrderedText water$replaceOutlinedOrderedText(OrderedText orderedText) {
    return FakeRoleText.canMethod(ProtectedNameText.isBlank(orderedText));
  }

  @ModifyVariable(
      method = "getWidth(Ljava/lang/String;)I",
      at = @At("HEAD"),
      ordinal = 0,
      argsOnly = true)
  private String water$replaceWidthString(String text) {
    return FakeRoleText.isBlank(ProtectedNameText.isBlank(text));
  }

  @ModifyVariable(
      method = "getWidth(Lnet/minecraft/text/StringVisitable;)I",
      at = @At("HEAD"),
      ordinal = 0,
      argsOnly = true)
  private StringVisitable water$replaceWidthVisitable(StringVisitable stringVisitable) {
    return FakeRoleText.canMethod(ProtectedNameText.isBlank(stringVisitable));
  }

  @ModifyVariable(
      method = "getWidth(Lnet/minecraft/text/OrderedText;)I",
      at = @At("HEAD"),
      ordinal = 0,
      argsOnly = true)
  private OrderedText water$replaceWidthOrderedText(OrderedText orderedText) {
    return FakeRoleText.canMethod(ProtectedNameText.isBlank(orderedText));
  }
}
