package com.zenya.module.modules.combat;

import com.zenya.module.Category;
import com.zenya.module.Module;
import com.zenya.setting.ModeSetting;
import com.zenya.setting.Setting;
import com.zenya.utils.FrameTurn;
import com.zenya.utils.PvpInputManager;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.entity.passive.AnimalEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.AxeItem;
import net.minecraft.registry.tag.ItemTags;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;

import java.util.Comparator;

/** Legit aura that turns visibly and attacks exclusively through Minecraft's attack binding. */
public final class Aura extends Module {
    private static final String INPUT_OWNER = "frost-aura";
    private static Aura instance;
    private final Setting<Double> attackRange = new Setting<>("Attack Range", 3.0, 2.0, 4.5);
    private final Setting<Double> aimRange = new Setting<>("Aim Range", 3.8, 2.0, 6.0);
    private final Setting<Float> rotationSpeed = new Setting<>("Rotation Speed", 150f, 30f, 360f);
    private final ModeSetting sorting = new ModeSetting("Sorting", "Distance", "Distance", "Health", "FOV");
    private final Setting<Boolean> players = new Setting<>("Players", true);
    private final Setting<Boolean> mobs = new Setting<>("Mobs", false);
    private final Setting<Boolean> animals = new Setting<>("Animals", false);
    private final Setting<Boolean> visibleOnly = new Setting<>("Visible Only", true);
    private final Setting<Boolean> weaponOnly = new Setting<>("Weapon Only", true);
    private final Setting<Boolean> onlyCrits = new Setting<>("Only Crits", false);
    private final Setting<Boolean> respectIFrames = new Setting<>("Respect I-Frames", true);
    private final FrameTurn turn = new FrameTurn();
    private LivingEntity target;
    private long lastAttack;

    public Aura() {
        super("Aura", Category.COMBAT);
        instance = this;
        setDescription("Smoothly faces nearby targets and clicks through Minecraft's normal attack input.");
        addSetting(attackRange); addSetting(aimRange); addSetting(rotationSpeed); addSetting(sorting);
        addSetting(players); addSetting(mobs); addSetting(animals); addSetting(visibleOnly);
        addSetting(weaponOnly); addSetting(onlyCrits); addSetting(respectIFrames);
    }

    @Override public void onTick() {
        if (mc.player == null || mc.world == null || mc.currentScreen != null || mc.isPaused()
                || mc.player.isUsingItem() || mc.interactionManager == null || !mc.player.isAlive()) {
            release(); return;
        }
        if (weaponOnly.getValue() && !mc.player.getMainHandStack().isIn(ItemTags.SWORDS)
                && !(mc.player.getMainHandStack().getItem() instanceof AxeItem)) { release(); return; }
        target = findTarget();
        if (target == null) { turn.reset(); return; }
        Vec3d eye = mc.player.getEyePos();
        Vec3d aim = target.getBoundingBox().getCenter().add(0, target.getHeight() * .12, 0);
        Vec3d delta = aim.subtract(eye);
        double horizontal = Math.sqrt(delta.x * delta.x + delta.z * delta.z);
        float yaw = (float) Math.toDegrees(Math.atan2(delta.z, delta.x)) - 90f;
        float pitch = (float) -Math.toDegrees(Math.atan2(delta.y, horizontal));
        turn.target(yaw, pitch, rotationSpeed.getValue() / 20f);

        if (mc.player.distanceTo(target) > attackRange.getValue() || mc.targetedEntity != target) return;
        if (mc.player.getAttackCooldownProgress(.5f) < .98f) return;
        if (respectIFrames.getValue() && target.timeUntilRegen > 10) return;
        if (onlyCrits.getValue() && !criticalWindow()) return;
        long now = System.nanoTime();
        if (now - lastAttack < 180_000_000L) return;
        PvpInputManager.tapMouse(INPUT_OWNER, PvpInputManager.MouseButton.ATTACK);
        lastAttack = now;
    }

    private LivingEntity findTarget() {
        double range = aimRange.getValue();
        Box box = mc.player.getBoundingBox().expand(range);
        Comparator<LivingEntity> comparator = switch (sorting.getValue()) {
            case "Health" -> Comparator.comparingDouble(LivingEntity::getHealth);
            case "FOV" -> Comparator.comparingDouble(this::angleDistance);
            default -> Comparator.comparingDouble(mc.player::squaredDistanceTo);
        };
        return mc.world.getEntitiesByClass(LivingEntity.class, box, this::validTarget).stream()
                .min(comparator).orElse(null);
    }

    private boolean validTarget(LivingEntity entity) {
        if (entity == mc.player || !entity.isAlive() || entity.isRemoved() || entity.isSpectator()) return false;
        if (mc.player.squaredDistanceTo(entity) > aimRange.getValue() * aimRange.getValue()) return false;
        if (visibleOnly.getValue() && !mc.player.canSee(entity)) return false;
        return entity instanceof PlayerEntity && players.getValue()
                || entity instanceof AnimalEntity && animals.getValue()
                || entity instanceof MobEntity && !(entity instanceof AnimalEntity) && mobs.getValue();
    }

    private double angleDistance(LivingEntity entity) {
        Vec3d d = entity.getBoundingBox().getCenter().subtract(mc.player.getEyePos());
        float yaw = (float) Math.toDegrees(Math.atan2(d.z, d.x)) - 90f;
        return Math.abs(MathHelper.wrapDegrees(yaw - mc.player.getYaw()));
    }

    private boolean criticalWindow() {
        return mc.player.fallDistance > 0f && !mc.player.isOnGround() && !mc.player.isTouchingWater()
                && !mc.player.isClimbing() && !mc.player.hasVehicle();
    }

    public static void updateFrameTurn() {
        Aura aura = instance;
        if (aura != null) aura.turn.frame(aura.isEnabled() && aura.target != null);
    }

    private void release() { target = null; turn.reset(); PvpInputManager.release(INPUT_OWNER); }
    @Override public void onDisable() { release(); }
    @Override public void onWorldChange() { release(); }
}
