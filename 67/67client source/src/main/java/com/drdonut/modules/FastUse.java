package com.drdonut.modules;

import com.drdonut.mixin.MinecraftAccessor;
import com.drdonut.module.Category;
import com.drdonut.module.Module;
import net.minecraft.client.MinecraftClient;
import net.minecraft.item.Item;
import net.minecraft.item.Items;

public class FastUse extends Module {

    public final ModeSetting items = this.addSetting(new ModeSetting("Items", "What to speed up", "All", "All", "Pearls", "XP Bottles"));

    public FastUse() {
        super("FastUse", "Removes item use cooldowns", Category.MISC);
    }

    @Override
    public void onTick() {
        MinecraftClient client = MinecraftClient.getInstance();
        if (client.player != null && this.appliesTo(client)) {
            ((MinecraftAccessor) client).sixsevenclient$setRightClickDelay(0);
        }
    }

    private boolean appliesTo(MinecraftClient client) {
        if (this.items.is("All")) {
            return true;
        }
        Item item = this.items.is("Pearls") ? Items.field_8634 : Items.field_8287;
        return client.player.getMainHandStack().isOf(item) || client.player.getOffHandStack().isOf(item);
    }
}
