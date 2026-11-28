package com.zenya.mixin;

import com.zenya.module.modules.render.HotbarHider;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.hud.InGameHud;
import net.minecraft.client.render.RenderTickCounter;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

/**
 * Swaps the stack the hotbar draws, without touching the inventory.
 *
 * <p>Vanilla numbers the hotbar draws through the {@code seed} argument: slots
 * 0-8 arrive as seeds 1-9 and the offhand as the seed after them, which is how
 * this identifies the slot without needing the loop index.
 */
@Mixin(InGameHud.class)
public class HotbarHiderMixin {

    @ModifyVariable(method = "renderHotbarItem", at = @At("HEAD"), argsOnly = true, require = 0)
    private ItemStack frost$disguiseHotbarItem(ItemStack stack, DrawContext context, int x, int y,
                                               RenderTickCounter tickCounter, PlayerEntity player,
                                               ItemStack original, int seed) {
        if (player == null || !HotbarHider.active()) return stack;
        int slot = seed >= 1 && seed <= 9 ? seed - 1 : -1;
        boolean selected = slot >= 0 && slot == player.getInventory().getSelectedSlot();
        return HotbarHider.disguise(stack, slot, selected);
    }
}
