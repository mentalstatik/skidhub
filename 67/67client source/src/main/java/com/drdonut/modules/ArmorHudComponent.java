package com.drdonut.modules;

import java.nio.charset.StandardCharsets;
import java.util.function.BooleanSupplier;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.Registries;
import net.minecraft.util.Identifier;

public class ArmorHudComponent extends HudComponent {

    private static final EquipmentSlot[] ARMOR_SLOTS;

    private static final float SLOT_SIZE;

    private static final float HORIZONTAL_PADDING;

    private static final float SLOT_SPACING;

    private static final float DURABILITY_BAR_HEIGHT;

    private final ThemeManager themes;

    public ArmorHudComponent(ThemeManager themeManager, BooleanSupplier booleanSupplier) {
        super("armor", 0.5F, 0.8F, booleanSupplier);
        this.themes = themeManager;
    }

    @Override
    public float measureWidth(NanoVGRenderer renderer) {
        return 14.0F + ARMOR_SLOTS.length * 22.0F + (ARMOR_SLOTS.length - 1) * 6.0F;
    }

    @Override
    public float measureHeight(NanoVGRenderer renderer) {
        return 38.0F;
    }

    @Override
    public void render(NanoVGRenderer renderer, float mouseX, float mouseY, float width, float height) {
        ClientTheme clientTheme = this.themes.current();
        ClientPlayerEntity client = MinecraftClient.getInstance().player;
        if (client != null) {
            renderer.rectGradient(mouseX, mouseY, width, height, 9.0F, clientTheme.background(), clientTheme.backgroundTo(), true);
            float slotX = mouseX + 7.0F;
            for (EquipmentSlot equipmentSlot : ARMOR_SLOTS) {
                ItemStack stack = client.getEquippedStack(equipmentSlot);
                float slotY = mouseY + 4.0F;
                if (stack.isEmpty()) {
                    renderer.rectOutline(slotX, slotY, 22.0F, 22.0F, 5.0F, 1.0F, ArgbColorMath.withAlpha(clientTheme.textDisabled(), 0.5F));
                } else {
                    Identifier id = Registries.ITEM.getId(stack.getItem());
                    int textureId = NanoVGImageManager.fromResource(Identifier.of(id.getNamespace(), "textures/item/" + id.getPath() + ".png"));
                    if (textureId > 0) {
                        renderer.imagePattern(textureId, slotX, slotY, 22.0F, 22.0F, slotX, slotY, 22.0F, 22.0F, 1.0F);
                    } else {
                        renderer.rect(slotX, slotY, 22.0F, 22.0F, 5.0F, ArgbColorMath.withAlpha(clientTheme.accent(), 0.3F));
                    }
                    if (stack.isDamageable()) {
                        float durabilityFraction = 1.0F - (float) stack.getDamage() / stack.getMaxDamage();
                        int color = ArgbColorMath.lerp(-1684147, -11671924, durabilityFraction);
                        float barY = slotY + 22.0F + 3.0F;
                        renderer.rect(slotX, barY, 22.0F, 3.0F, 1.5F, ArgbColorMath.withAlpha(-16777216, 0.45F));
                        renderer.rect(slotX, barY, Math.max(3.0F, 22.0F * durabilityFraction), 3.0F, 1.5F, color);
                    }
                }
                slotX += 28.0F;
            }
        }
    }

    static {
        DURABILITY_BAR_HEIGHT = 3.0F;
        SLOT_SPACING = 6.0F;
        HORIZONTAL_PADDING = 7.0F;
        SLOT_SIZE = 22.0F;
        ARMOR_SLOTS = new EquipmentSlot[] { EquipmentSlot.field_6169, EquipmentSlot.field_6174, EquipmentSlot.field_6172, EquipmentSlot.field_6166 };
    }
}
