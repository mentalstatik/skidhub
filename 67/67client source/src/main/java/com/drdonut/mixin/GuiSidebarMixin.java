package com.drdonut.mixin;

import com.drdonut.SixSevenClient;
import com.drdonut.module.ModuleManager;
import com.drdonut.modules.FakeStats;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.hud.InGameHud;
import net.minecraft.scoreboard.ScoreboardObjective;
import net.minecraft.text.StringVisitable;
import net.minecraft.text.Text;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(InGameHud.class)
public class GuiSidebarMixin {

    @Inject(method = "method_1757", at = @At("HEAD"))
    private void sixsevenclient$beginSidebar(DrawContext guiGraphics, ScoreboardObjective objective, CallbackInfo ci) {
        FakeStats fs = fakeStats();
        if (fs != null) {
            fs.beginSidebar();
        }
    }

    @Redirect(method = "method_1757", at = @At(value = "INVOKE", target = "Lnet/minecraft/class_327;method_27525(Lnet/minecraft/class_5348;)I", ordinal = 0))
    private int sixsevenclient$titleWidth(TextRenderer font, StringVisitable text) {
        return text instanceof Text component ? font.getWidth(protectScoreboardText(component)) : font.getWidth(text);
    }

    @Redirect(method = "method_1757", at = @At(value = "INVOKE", target = "Lnet/minecraft/class_327;method_27525(Lnet/minecraft/class_5348;)I", ordinal = 1))
    private int sixsevenclient$lineWidth(TextRenderer font, StringVisitable text) {
        if (text instanceof Text component) {
            try {
                return font.getWidth(transformLine(component, true));
            } catch (Exception exception) {
            }
        }
        return font.getWidth(text);
    }

    @ModifyArg(method = "method_1757", at = @At(value = "INVOKE", target = "Lnet/minecraft/class_332;method_51439(Lnet/minecraft/class_327;Lnet/minecraft/class_2561;IIIZ)V", ordinal = 0), index = 1)
    private Text sixsevenclient$titleText(Text text) {
        return protectScoreboardText(text);
    }

    @ModifyArg(method = "method_1757", at = @At(value = "INVOKE", target = "Lnet/minecraft/class_332;method_51439(Lnet/minecraft/class_327;Lnet/minecraft/class_2561;IIIZ)V", ordinal = 1), index = 1)
    private Text sixsevenclient$lineText(Text text) {
        try {
            return transformLine(text, false);
        } catch (Exception exception2) {
            return text;
        }
    }

    private static Text transformLine(Text text, boolean widthPass) {
        Text result = text;
        FakeStats fs = fakeStats();
        if (fs != null) {
            result = widthPass ? fs.rewriteForWidth(result) : fs.rewriteForDraw(result);
        }
        return protectScoreboardText(result);
    }

    private static Text protectScoreboardText(Text text) {
        ModuleManager modules = SixSevenClient.modules();
        return modules != null && modules.nameProtect != null && modules.nameProtect.isEnabled() ? modules.nameProtect.censorChat(text) : text;
    }

    private static FakeStats fakeStats() {
        ModuleManager m = SixSevenClient.modules();
        return m != null && m.fakeStats != null && m.fakeStats.isEnabled() ? m.fakeStats : null;
    }
}
