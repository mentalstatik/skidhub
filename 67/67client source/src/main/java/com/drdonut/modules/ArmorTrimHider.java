package com.drdonut.modules;

import com.drdonut.module.Category;
import com.drdonut.module.Module;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import net.minecraft.client.MinecraftClient;
import net.minecraft.item.ItemStack;
import net.minecraft.item.equipment.trim.ArmorTrim;
import net.minecraft.item.equipment.trim.ArmorTrimMaterial;
import net.minecraft.item.equipment.trim.ArmorTrimPattern;
import net.minecraft.registry.DynamicRegistryManager;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.entry.RegistryEntry;
import org.jetbrains.annotations.Nullable;

public class ArmorTrimHider extends Module {

    public final ModeSetting mode = this.addSetting(new ModeSetting("Mode", "Hide wipes worn trims; Random gives every piece a random one", "Hide", "Hide", "Random"));

    public final BoolSetting ownArmor = this.addSetting(new BoolSetting("Own Armor", "Also affect your own worn armor (F5 / inventory)", true));

    private DynamicRegistryManager cachedAccess;

    private final List<RegistryEntry<ArmorTrimMaterial>> materials = new ArrayList<>();

    private final List<RegistryEntry<ArmorTrimPattern>> patterns = new ArrayList<>();

    public ArmorTrimHider() {
        super("ArmorTrimHider", "Hides or randomizes worn armor trims", Category.MISC);
    }

    public boolean affectsOwn() {
        return this.ownArmor.get();
    }

    @Nullable
    public ArmorTrim mapTrim(ItemStack stack, @Nullable ArmorTrim armorTrim) {
        if (this.mode.is("Random")) {
            ArmorTrim replacement = this.randomTrim(stack);
            return replacement != null ? replacement : armorTrim;
        } else {
            return null;
        }
    }

    @Nullable
    private ArmorTrim randomTrim(ItemStack stack) {
        MinecraftClient client = MinecraftClient.getInstance();
        if (client.world == null) {
            return null;
        }
        DynamicRegistryManager registryManager = client.world.getRegistryManager();
        if (registryManager != this.cachedAccess) {
            this.rebuildCache(registryManager);
        }
        if (!this.materials.isEmpty() && !this.patterns.isEmpty()) {
            Random random = new Random(stack.getItem().getTranslationKey().hashCode());
            RegistryEntry materialEntry = this.materials.get(random.nextInt(this.materials.size()));
            RegistryEntry patternEntry = this.patterns.get(random.nextInt(this.patterns.size()));
            return new ArmorTrim(materialEntry, patternEntry);
        } else {
            return null;
        }
    }

    private void rebuildCache(DynamicRegistryManager registryManager) {
        this.cachedAccess = registryManager;
        this.materials.clear();
        this.patterns.clear();
        try {
            registryManager.getOrThrow(RegistryKeys.field_42083).streamEntries().forEach(this.materials::add);
            registryManager.getOrThrow(RegistryKeys.field_42082).streamEntries().forEach(this.patterns::add);
        } catch (Exception exception) {
            this.materials.clear();
            this.patterns.clear();
        }
    }

    @Override
    protected void onDisable() {
        this.cachedAccess = null;
        this.materials.clear();
        this.patterns.clear();
    }
}
