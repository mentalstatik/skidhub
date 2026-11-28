package dev.nova.client.mixin.visual;

import net.minecraft.client.gui.screen.dialog.DialogScreen;
import net.minecraft.dialog.type.Dialog;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(DialogScreen.class)
public interface DialogScreenHooksMixinVariant2 {
   @Accessor("dialog")
   Dialog larpTabs$getDialog();
}
