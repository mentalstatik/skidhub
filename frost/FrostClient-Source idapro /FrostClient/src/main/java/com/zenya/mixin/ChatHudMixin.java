package com.zenya.mixin;

import net.minecraft.client.gui.hud.ChatHud;
import net.minecraft.text.Text;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.gui.DrawContext;

@Mixin(ChatHud.class)
public class ChatHudMixin {
    private double frost$oldBackgroundOpacity;
    private boolean frost$changedOpacity;

    @Inject(method = "render(Lnet/minecraft/client/gui/DrawContext;Lnet/minecraft/client/font/TextRenderer;IIIZZ)V", at = @At("HEAD"))
    private void frost$betterChat(DrawContext context, TextRenderer renderer, int ticks, int mouseX, int mouseY,
                                  boolean focused, boolean indicators, CallbackInfo ci) {
        if (!com.zenya.module.modules.render.BetterGame.customChat()) return;
        MinecraftClient client = MinecraftClient.getInstance();
        com.zenya.module.modules.render.BetterGame.renderChat(context,
                ChatHud.getWidth(client.options.getChatWidth().getValue()),
                ((ChatHud)(Object)this).getVisibleLineCount(), focused);
        frost$oldBackgroundOpacity = client.options.getTextBackgroundOpacity().getValue();
        client.options.getTextBackgroundOpacity().setValue(0.0);
        frost$changedOpacity = true;
    }

    @Inject(method = "render(Lnet/minecraft/client/gui/DrawContext;Lnet/minecraft/client/font/TextRenderer;IIIZZ)V", at = @At("RETURN"))
    private void frost$restoreChatOpacity(DrawContext context, TextRenderer renderer, int ticks, int mouseX, int mouseY,
                                          boolean focused, boolean indicators, CallbackInfo ci) {
        if (!frost$changedOpacity) return;
        MinecraftClient.getInstance().options.getTextBackgroundOpacity().setValue(frost$oldBackgroundOpacity);
        frost$changedOpacity = false;
    }

    @ModifyVariable(method = "addMessage",
            at = @At("HEAD"), ordinal = 0, argsOnly = true)
    private Text modifyChatMessage(Text message) {
        return message;
    }
}
