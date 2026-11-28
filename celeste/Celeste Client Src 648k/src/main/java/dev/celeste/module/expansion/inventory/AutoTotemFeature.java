package dev.celeste.module.expansion.inventory;

import dev.celeste.action.ActionScheduler;
import dev.celeste.module.ModuleContext;
import dev.celeste.module.ModuleFeature;
import net.minecraft.item.Items;
import net.minecraft.screen.slot.SlotActionType;

/** Cyemer AutoTotem rebuilt as one validated offhand swap per scheduler tick. */
final class AutoTotemFeature implements ModuleFeature {
    private static final int PRIORITY = 250;
    private int lastActionAge = Integer.MIN_VALUE / 2;
    private InventorySupport.ClickIntent intent;

    @Override
    public String name() {
        return "Auto Totem";
    }

    @Override
    public void onStartTick(ModuleContext context) {
        intent = null;
        var client = context.client();
        if (!InventorySupport.stationaryInventoryClickAllowed(client) || client.player.getOffHandStack().isOf(Items.TOTEM_OF_UNDYING)
            || (!client.player.getOffHandStack().isEmpty() && !context.toggle("Replace offhand", false))
            || client.player.age - lastActionAge < Math.max(1, (int) Math.round(context.slider("Delay", 2.0D)))) {
            return;
        }
        int source = InventorySupport.findPlayerSlotId(client, 0, 35,
            stack -> stack.isOf(Items.TOTEM_OF_UNDYING));
        intent = InventorySupport.captureClick(client, source, stack -> stack.isOf(Items.TOTEM_OF_UNDYING));
    }

    @Override
    public void onActionTick(ModuleContext context) {
        InventorySupport.ClickIntent selected = intent;
        if (selected == null) return;
        ActionScheduler.getInstance().submit(this, PRIORITY, client -> {
            if (!context.module().enabled() || client.player == null
                || !InventorySupport.stationaryInventoryClickAllowed(client)
                || client.player.getOffHandStack().isOf(Items.TOTEM_OF_UNDYING)
                || (!client.player.getOffHandStack().isEmpty() && !context.toggle("Replace offhand", false))) return;
            if (InventorySupport.executeClick(client, selected, 40, SlotActionType.SWAP)) {
                lastActionAge = client.player.age;
            }
        });
    }

    @Override
    public void onDisable(ModuleContext context) {
        intent = null;
        lastActionAge = Integer.MIN_VALUE / 2;
    }
}
