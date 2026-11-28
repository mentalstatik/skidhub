package com.drdonut.mixin;

import com.drdonut.SixSevenClient;
import com.drdonut.module.ModuleManager;
import net.minecraft.client.gui.hud.ChatHud;
import net.minecraft.text.Text;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

@Mixin(ChatHud.class)
public class ChatComponentMixin {

    @ModifyVariable(method = "method_44811(Lnet/minecraft/class_2561;Lnet/minecraft/class_7469;Lnet/minecraft/class_7591;)V", at = @At("HEAD"), argsOnly = true, ordinal = 0)
    private Text sixsevenclient$censorChat(Text component) {
        ModuleManager modules = SixSevenClient.modules();
        if (modules == null) {
            return component;
        } else {
            return modules.nameProtect != null && modules.nameProtect.isEnabled() ? modules.nameProtect.censorChat(component) : component;
        }
    }
}
