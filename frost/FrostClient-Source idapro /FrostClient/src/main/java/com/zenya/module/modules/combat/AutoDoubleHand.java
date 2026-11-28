package com.zenya.module.modules.combat;

import com.zenya.module.Category;
import com.zenya.module.Module;
import com.zenya.setting.Setting;
import com.zenya.utils.PvpInputManager;
import net.minecraft.entity.Entity;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.s2c.play.EntityStatusS2CPacket;

/** Switches to a configured hotbar hand immediately after the local player's totem pops. */
public final class AutoDoubleHand extends Module {
    private final Setting<Boolean> onPop = new Setting<>("On Pop", true);
    private final Setting<Integer> onPopHotbar = new Setting<>("On Pop Hotbar", 1, 1, 9);

    public AutoDoubleHand() {
        super("Auto Double Hand", Category.COMBAT);
        setDescription("Switches to your chosen hotbar slot when your totem pops.");
        addSetting(onPop);
        addSetting(onPopHotbar);
    }

    @Override
    public void onPacketReceive(Packet<?> packet) {
        if (!onPop.getValue() || mc.world == null || mc.player == null
                || !(packet instanceof EntityStatusS2CPacket status) || status.getStatus() != 35) return;
        Entity entity = status.getEntity(mc.world);
        if (entity != mc.player) return;
        int slot = Math.max(0, Math.min(8, onPopHotbar.getValue() - 1));
        PvpInputManager.tapHotbarSlot("auto-double-hand", slot);
    }
}
