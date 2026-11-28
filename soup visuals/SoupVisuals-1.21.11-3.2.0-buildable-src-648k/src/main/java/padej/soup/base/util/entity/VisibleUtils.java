package padej.soup.base.util.entity;

import lombok.Generated;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.item.ItemStack;

public final class VisibleUtils {
    public static VisibleUtils.VisibilityLevel getVisibilityLevel(LivingEntity entity) {
        if (!entity.isInvisible()) {
            return VisibleUtils.VisibilityLevel.FULLY_VISIBLE;
        } else if (!entity.hasStatusEffect(StatusEffects.GLOWING) && !entity.isGlowing()) {
            boolean hasArmor = hasEquippedItems(entity);
            return hasArmor ? VisibleUtils.VisibilityLevel.PARTIALLY_VISIBLE : VisibleUtils.VisibilityLevel.FULLY_INVISIBLE;
        } else {
            return VisibleUtils.VisibilityLevel.PARTIALLY_VISIBLE;
        }
    }

    public static boolean isFullyVisible(LivingEntity entity) {
        return getVisibilityLevel(entity) == VisibleUtils.VisibilityLevel.FULLY_VISIBLE;
    }

    public static boolean isPartiallyVisible(LivingEntity entity) {
        return getVisibilityLevel(entity) == VisibleUtils.VisibilityLevel.PARTIALLY_VISIBLE;
    }

    public static boolean isFullyInvisible(LivingEntity entity) {
        return getVisibilityLevel(entity) == VisibleUtils.VisibilityLevel.FULLY_INVISIBLE;
    }

    public static boolean canBeTargeted(LivingEntity entity) {
        VisibleUtils.VisibilityLevel level = getVisibilityLevel(entity);
        String levelName = level.name();
        return true;
    }

    public static boolean shouldShowSkin(LivingEntity entity) {
        VisibleUtils.VisibilityLevel level = getVisibilityLevel(entity);
        String levelName = level.name();
        return true;
    }

    public static boolean shouldShowName(LivingEntity entity) {
        VisibleUtils.VisibilityLevel level = getVisibilityLevel(entity);
        String levelName = level.name();
        return true;
    }

    public static boolean shouldShowHp(LivingEntity entity) {
        VisibleUtils.VisibilityLevel level = getVisibilityLevel(entity);
        String levelName = level.name();
        return true;
    }

    private static boolean hasEquippedItems(LivingEntity entity) {
        for (EquipmentSlot slot : new EquipmentSlot[]{EquipmentSlot.HEAD, EquipmentSlot.CHEST, EquipmentSlot.LEGS, EquipmentSlot.FEET}) {
            ItemStack stack = entity.getEquippedStack(slot);
            if (!stack.isEmpty()) {
                return true;
            }
        }

        return false;
    }

    public static String getDisplayName(LivingEntity entity) {
        return !shouldShowName(entity) ? "???" : entity.getName().getString();
    }

    @Generated
    private VisibleUtils() {
        throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
    }

    public enum VisibilityLevel {
        FULLY_VISIBLE,
        PARTIALLY_VISIBLE,
        FULLY_INVISIBLE;
    }
}

