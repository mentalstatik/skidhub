package com.zenya.mixin;

import com.zenya.utils.VanillaAdvancementToasts;
import net.minecraft.advancement.AdvancementEntry;
import net.minecraft.advancement.AdvancementFrame;
import net.minecraft.client.toast.AdvancementToast;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.Constant;
import org.spongepowered.asm.mixin.injection.ModifyConstant;

/** Content-only substitution; all visuals and animation remain AdvancementToast's vanilla code. */
@Mixin(AdvancementToast.class)
public abstract class AdvancementToastMixin {
    @Shadow @Final private AdvancementEntry advancement;

    @Redirect(method = "draw", at = @At(value = "INVOKE", target = "Lnet/minecraft/advancement/AdvancementFrame;getToastText()Lnet/minecraft/text/Text;"))
    private Text frost$chunkFinderHeading(AdvancementFrame frame) {
        if (advancement.id().getNamespace().equals("zenya")
                && advancement.id().getPath().startsWith(VanillaAdvancementToasts.CHUNK_FINDER_PREFIX)) {
            return Text.literal("ChunkFinder").formatted(Formatting.LIGHT_PURPLE);
        }
        return frame.getToastText();
    }

    /** Vanilla hard-codes task toast headings yellow; recolor only Frost's chunk toast. */
    @ModifyConstant(method = "draw", constant = @Constant(intValue = -256))
    private int frost$chunkFinderHeadingColor(int vanillaYellow) {
        if (advancement.id().getNamespace().equals("zenya")
                && advancement.id().getPath().startsWith(VanillaAdvancementToasts.CHUNK_FINDER_PREFIX)) {
            return 0xFFC060FF;
        }
        return vanillaYellow;
    }
}
