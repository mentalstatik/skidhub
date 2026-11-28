package dev.celeste.module.impl.combat;

import dev.celeste.module.ModuleContext;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.registry.tag.ItemTags;

public final class MaceAuraFeature extends CombatFeature {
    private static final int PRIORITY = 80;
    private static final double WEAPON_REACH = 4.675D;
    private PlayerEntity target;

    @Override
    public String name() {
        return "Mace Aura";
    }

    @Override
    public void onStartTick(ModuleContext context) {
        String mode = context.mode("Mode", "Mace only");
        double range = "Weapon only".equals(mode) ? WEAPON_REACH : context.slider("Range", 3.0D);
        double fov = context.slider("FOV", 60.0D);

        if (!holdingValidItem(context, mode)) {
            target = null;
            releaseIntent();
            return;
        }

        target = Targeting.selectPlayer(context.client(), friends, range, fov,
            context.mode("Target", "Distance"));
        boolean fallCheck = context.toggle("Fall check", true);
        boolean autoStunSlam = context.toggle("Auto stun slam", false);

        if (target == null
            || !Targeting.attackReady(context.client(), 0.9D)
            || CombatLoadout.attackSlot(context.client(), target, weaponForMode(mode)) < 0
            || (fallCheck && !Targeting.inMaceSmashWindow(context.client().player))
            || (autoStunSlam && !"Mace only".equals(mode) && !Targeting.inMaceSmashWindow(context.client().player))) {
            target = null;
            releaseIntent();
            return;
        }
        requestRotation(target, PRIORITY);
    }

    @Override
    public void onActionTick(ModuleContext context) {
        PlayerEntity selected = target;
        String mode = context.mode("Mode", "Mace only");
        boolean fallCheck = context.toggle("Fall check", true);
        boolean autoStunSlam = context.toggle("Auto stun slam", false);
        if (selected == null) {
            return;
        }
        if (fallCheck && "Mace only".equals(mode) && !Targeting.inMaceSmashWindow(context.client().player)) {
            return;
        }
        if (autoStunSlam && !"Mace only".equals(mode) && !Targeting.inMaceSmashWindow(context.client().player)) {
            return;
        }
        double range = "Weapon only".equals(mode) ? WEAPON_REACH : context.slider("Range", 3.0D);
        submitCappedAuraAttack(
            PRIORITY,
            selected,
            range,
            0.9D,
            false,
            weaponForMode(mode),
            client -> client.player != null
                && Targeting.inFov(client.player, selected, context.slider("FOV", 60.0D))
                && (!fallCheck || "Weapon only".equals(mode) || Targeting.inMaceSmashWindow(client.player))
        );
    }

    private boolean holdingValidItem(ModuleContext context, String mode) {
        if (context.client().player == null) {
            return false;
        }
        ItemStack held = context.client().player.getMainHandStack();
        return switch (mode) {
            case "Mace only" -> held.isOf(Items.MACE);
            case "Weapon only" -> isWeapon(held);
            case "All items" -> true;
            default -> true;
        };
    }

    private boolean isWeapon(ItemStack stack) {
        return stack.isIn(ItemTags.SWORDS)
            || stack.isIn(ItemTags.AXES)
            || stack.get(net.minecraft.component.DataComponentTypes.PIERCING_WEAPON) != null;
    }

    private CombatLoadout.Weapon weaponForMode(String mode) {
        return switch (mode) {
            case "Mace only" -> CombatLoadout.Weapon.MACE;
            case "Weapon only" -> CombatLoadout.Weapon.CURRENT;
            case "All items" -> CombatLoadout.Weapon.CURRENT;
            default -> CombatLoadout.Weapon.MACE;
        };
    }

    @Override
    protected void clearTarget() {
        target = null;
    }
}
