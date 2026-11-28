package dev.celeste.module.impl.combat;

import dev.celeste.action.ActionScheduler;
import dev.celeste.friend.FriendManager;
import dev.celeste.module.ModuleContext;
import dev.celeste.module.impl.combat.CombatFeature;
import dev.celeste.rotation.Rotation;
import dev.celeste.rotation.RotationManager;
import dev.celeste.rotation.RotationTask;
import dev.celeste.rotation.MoveFixMode;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.hit.EntityHitResult;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.math.Vec3d;

public final class AnchorAuraFeature extends CombatFeature {
    private static final int PRIORITY = 90;
    
    private double anchorRange = 6.0D;
    private boolean anchorToPlayers = true;
    private boolean anchorToMobs = false;
    private boolean anchorBehind = false;
    private double anchorOffsetY = 0.0D;
    private double anchorOffsetXZ = 0.0D;
    private boolean anchorLockOnTarget = true;
    
    private LivingEntity anchoredTarget = null;
    private long anchorStartAge = Long.MIN_VALUE;

    @Override
    public String name() {
        return "Anchor Aura";
    }

    @Override
    public void onStartTick(ModuleContext context) {
        MinecraftClient client = context.client();
        if (client.player == null || client.world == null) {
            clearAnchor();
            return;
        }

        // Find best target to anchor to
        LivingEntity target = findAnchorTarget(client);
        if (target == null) {
            clearAnchor();
            return;
        }

        // If we're supposed to lock on target and already have one, keep it if still valid
        if (anchorLockOnTarget && anchoredTarget != null && anchoredTarget.isAlive() && 
                client.player.squaredDistanceTo(anchoredTarget) <= anchorRange * anchorRange &&
                isValidTarget(client, anchoredTarget)) {
            target = anchoredTarget;
        } else {
            anchoredTarget = target;
            anchorStartAge = client.player.age;
        }

        // Request rotation to anchor position
        Vec3d anchorPos = calculateAnchorPosition(client.player, target);
        if (anchorPos != null) {
            Rotation targetRotation = Rotation.lookingAt(client.player, anchorPos);
            RotationManager.getInstance().submit(RotationTask.builder(this, targetRotation)
                    .priority(PRIORITY)
                    .lifetimeTicks(1)
                    .smoothing(10.0F, 10.0F) // Smooth but responsive
                    .sensitivityQuantized(true)
                    .moveFix(MoveFixMode.STRICT)
                    .build());
        }
    }

    @Override
    public void onActionTick(ModuleContext context) {
        // Anchor Aura doesn't need action tick - it works purely through rotation requests
     }

    private void clearAnchor() {
        anchoredTarget = null;
        anchorStartAge = Long.MIN_VALUE;
     }
 
     @Override
     protected void clearTarget() {
         super.clearTarget();
         clearAnchor();
     }
 
     private LivingEntity findAnchorTarget(MinecraftClient client) {
        if (client.player == null || client.world == null) {
            return null;
        }

        double rangeSq = anchorRange * anchorRange;
        
        // Check players first if enabled
        if (anchorToPlayers) {
            for (PlayerEntity player : client.world.getPlayers()) {
                if (player != client.player && 
                    player.isAlive() && 
                    !FriendManager.getInstance().isFriend(player) &&
                    client.player.squaredDistanceTo(player) <= rangeSq) {
                    return player;
                }
            }
        }

        // Check mobs if enabled
        if (anchorToMobs) {
            for (LivingEntity entity : client.world.getNonSpectatingEntities(LivingEntity.class,
                    client.player.getBoundingBox().expand(anchorRange))) {
                if (entity != client.player && 
                    entity.isAlive() && 
                    !(entity instanceof PlayerEntity) &&
                    client.player.squaredDistanceTo(entity) <= rangeSq) {
                    return entity;
                }
            }
        }

        return null;
    }

    private boolean isValidTarget(MinecraftClient client, LivingEntity target) {
        if (target == null || !target.isAlive()) {
            return false;
        }
        if (target instanceof PlayerEntity player) {
            return !FriendManager.getInstance().isFriend(player);
        }
        return target != client.player;
    }

    private Vec3d calculateAnchorPosition(PlayerEntity player, LivingEntity target) {
        if (player == null || target == null) {
            return null;
        }

        Vec3d targetPos = target.getBoundingBox().getCenter();
        Vec3d playerPos = player.getBoundingBox().getCenter();

        // Calculate base position (target position)
        Vec3d anchorPos = targetPos;

        // Apply offsets
        if (anchorOffsetXZ != 0.0D || anchorOffsetY != 0.0D) {
            // Calculate direction from target to player
            Vec3d toPlayer = playerPos.subtract(targetPos);
            if (toPlayer.lengthSquared() < 1.0E-8D) {
                toPlayer = new Vec3d(1.0D, 0.0D, 0.0D); // Default direction
            }
            toPlayer = toPlayer.normalize();

            Vec3d offset;
            if (anchorBehind) {
                // Offset behind target (away from player)
                offset = toPlayer.multiply(-anchorOffsetXZ);
            } else {
                // Offset to the side (simplified)
                Vec3d up = new Vec3d(0.0D, 1.0D, 0.0D);
                Vec3d right = toPlayer.crossProduct(up).normalize();
                offset = right.multiply(anchorOffsetXZ);
            }

            // Apply Y offset
            offset = offset.add(0.0D, anchorOffsetY, 0.0D);
            
            anchorPos = anchorPos.add(offset);
        }

        return anchorPos;
    }
}
