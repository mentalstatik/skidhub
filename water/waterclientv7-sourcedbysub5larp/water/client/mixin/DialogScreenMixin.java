package water.client.mixin;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.gui.screen.dialog.DialogScreen;
import net.minecraft.dialog.type.Dialog;
import org.spongepowered.asm.mixin.gen.Accessor;

@Environment(EnvType.CLIENT)
@org.spongepowered.asm.mixin.Mixin(DialogScreen.class)
public interface DialogScreenMixin {
  @Accessor("dialog")
  Dialog anubis$dialog();
}
