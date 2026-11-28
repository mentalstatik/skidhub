package com.zenya.setting;

import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;

import java.awt.Color;
import java.util.*;
import java.util.List;

public final class StorageBlocksSetting extends Setting<Set<String>> {

    private final List<Entry> options;
    private final Map<String, Color> colors = new LinkedHashMap<>();
    private final Map<String, Setting<Color>> colorSettings = new LinkedHashMap<>();

    public StorageBlocksSetting(String name, Entry... options) {
        super(name, new LinkedHashSet<>());
        this.options = List.of(options);
        Set<Integer> usedColors = new HashSet<>();
        int index = 0;
        for (Entry entry : options) {
            Color color = entry.defaultColor();
            // Some historical entries shared a color. Give every selectable
            // storage block a stable, individually identifiable default.
            boolean sharedSpawnerRed = entry.value().contains("spawner");
            while (!sharedSpawnerRed && !usedColors.add(color.getRGB() & 0x00FFFFFF)) {
                float hue = Math.floorMod(entry.value().hashCode() + index * 47, 360) / 360.0f;
                int rgb = Color.HSBtoRGB(hue, 0.44f, 0.82f);
                color = new Color((rgb >> 16) & 255, (rgb >> 8) & 255, rgb & 255, entry.defaultColor().getAlpha());
                index++;
            }
            if (sharedSpawnerRed) usedColors.add(color.getRGB() & 0x00FFFFFF);
            colors.put(entry.value(), color);
            index++;
        }
    }

    public static StorageBlocksSetting createDefault(String name) {
        return new StorageBlocksSetting(name,
                new Entry("minecraft:chest", "Chest", new ItemStack(Items.CHEST), new Color(150,85,3)),
                new Entry("minecraft:trapped_chest", "Trapped Chest", new ItemStack(Items.TRAPPED_CHEST), new Color(224, 93, 68)),
                new Entry("minecraft:ender_chest", "Ender Chest", new ItemStack(Items.ENDER_CHEST), new Color(155, 93, 229)),
                new Entry("minecraft:spawner", "Spawner", new ItemStack(Items.SPAWNER), new Color(255, 52, 52)),
                new Entry("minecraft:trial_spawner", "Trial Spawner", new ItemStack(Items.TRIAL_SPAWNER), new Color(255, 52, 52)),
                new Entry("minecraft:shulker_box", "Shulker Box", new ItemStack(Items.SHULKER_BOX), new Color(192, 96, 203)),
                new Entry("minecraft:furnace", "Furnace", new ItemStack(Items.FURNACE), new Color(137, 162, 228)),
                new Entry("minecraft:barrel", "Barrel", new ItemStack(Items.BARREL), new Color(200, 137, 75)),
                new Entry("minecraft:dispenser", "Dispenser", new ItemStack(Items.DISPENSER), new Color(116, 145, 220)),
                new Entry("minecraft:dropper", "Dropper", new ItemStack(Items.DROPPER), new Color(105, 132, 210)),
                new Entry("minecraft:hopper", "Hopper", new ItemStack(Items.HOPPER), new Color(144, 238, 144)),
                new Entry("minecraft:piston", "Piston", new ItemStack(Items.PISTON), new Color(214, 168, 75)),
                new Entry("minecraft:sticky_piston", "Sticky Piston", new ItemStack(Items.STICKY_PISTON), new Color(118, 196, 66)),
                new Entry("minecraft:crafter", "Crafter", new ItemStack(Items.CRAFTER), new Color(245, 158, 11)),
                new Entry("minecraft:smoker", "Smoker", new ItemStack(Items.SMOKER), new Color(146, 169, 232)),
                new Entry("minecraft:blast_furnace", "Blast Furnace", new ItemStack(Items.BLAST_FURNACE), new Color(96, 122, 201)),
                new Entry("minecraft:note_block", "Note Block", new ItemStack(Items.NOTE_BLOCK), new Color(166, 90, 70)),
                new Entry("minecraft:diamond_block", "Diamond Block", new ItemStack(Items.DIAMOND_BLOCK), new Color(85, 255, 255)),
                new Entry("minecraft:beacon", "Beacon", new ItemStack(Items.BEACON), new Color(110, 255, 255)),
                new Entry("minecraft:observer", "Observer", new ItemStack(Items.OBSERVER), new Color(153, 175, 232)),
                new Entry("minecraft:repeater", "Repeater", new ItemStack(Items.REPEATER), new Color(255, 0, 0)),
                new Entry("minecraft:redstone_wire", "Redstone Dust", new ItemStack(Items.REDSTONE), new Color(255, 0, 0)),
                new Entry("minecraft:redstone_block", "Redstone Block", new ItemStack(Items.REDSTONE_BLOCK), new Color(255, 0, 0)),
                new Entry("minecraft:white_shulker_box", "White Shulker Box", new ItemStack(Items.WHITE_SHULKER_BOX), new Color(224, 224, 224)),
                new Entry("minecraft:orange_shulker_box", "Orange Shulker Box", new ItemStack(Items.ORANGE_SHULKER_BOX), new Color(216, 127, 51)),
                new Entry("minecraft:magenta_shulker_box", "Magenta Shulker Box", new ItemStack(Items.MAGENTA_SHULKER_BOX), new Color(178, 76, 216)),
                new Entry("minecraft:light_blue_shulker_box", "Light Blue Shulker Box", new ItemStack(Items.LIGHT_BLUE_SHULKER_BOX), new Color(102, 153, 216)),
                new Entry("minecraft:yellow_shulker_box", "Yellow Shulker Box", new ItemStack(Items.YELLOW_SHULKER_BOX), new Color(229, 229, 51)),
                new Entry("minecraft:lime_shulker_box", "Lime Shulker Box", new ItemStack(Items.LIME_SHULKER_BOX), new Color(127, 204, 25)),
                new Entry("minecraft:pink_shulker_box", "Pink Shulker Box", new ItemStack(Items.PINK_SHULKER_BOX), new Color(242, 127, 165)),
                new Entry("minecraft:gray_shulker_box", "Gray Shulker Box", new ItemStack(Items.GRAY_SHULKER_BOX), new Color(91, 116, 190)),
                new Entry("minecraft:light_gray_shulker_box", "Light Gray Shulker Box", new ItemStack(Items.LIGHT_GRAY_SHULKER_BOX), new Color(164, 184, 235)),
                new Entry("minecraft:cyan_shulker_box", "Cyan Shulker Box", new ItemStack(Items.CYAN_SHULKER_BOX), new Color(76, 127, 153)),
                new Entry("minecraft:purple_shulker_box", "Purple Shulker Box", new ItemStack(Items.PURPLE_SHULKER_BOX), new Color(127, 63, 178)),
                new Entry("minecraft:blue_shulker_box", "Blue Shulker Box", new ItemStack(Items.BLUE_SHULKER_BOX), new Color(51, 76, 178)),
                new Entry("minecraft:brown_shulker_box", "Brown Shulker Box", new ItemStack(Items.BROWN_SHULKER_BOX), new Color(102, 76, 51)),
                new Entry("minecraft:green_shulker_box", "Green Shulker Box", new ItemStack(Items.GREEN_SHULKER_BOX), new Color(102, 127, 51)),
                new Entry("minecraft:red_shulker_box", "Red Shulker Box", new ItemStack(Items.RED_SHULKER_BOX), new Color(153, 51, 51)),
                new Entry("minecraft:black_shulker_box", "Black Shulker Box", new ItemStack(Items.BLACK_SHULKER_BOX), new Color(25, 25, 25)),
                new Entry("minecraft:brewing_stand", "Brewing Stand", new ItemStack(Items.BREWING_STAND), new Color(206, 198, 184)),
                new Entry("minecraft:chiseled_bookshelf", "Chiseled Bookshelf", new ItemStack(Items.CHISELED_BOOKSHELF), new Color(149, 104, 70)),
                new Entry("minecraft:decorated_pot", "Decorated Pot", new ItemStack(Items.DECORATED_POT), new Color(147, 89, 61)),
                new Entry("minecraft:jukebox", "Jukebox", new ItemStack(Items.JUKEBOX), new Color(117, 68, 46)),
                new Entry("minecraft:lectern", "Lectern", new ItemStack(Items.LECTERN), new Color(142, 96, 59)),
                new Entry("minecraft:composter", "Composter", new ItemStack(Items.COMPOSTER), new Color(131, 97, 56)),
                new Entry("minecraft:beehive", "Beehive", new ItemStack(Items.BEEHIVE), new Color(213, 167, 65)),
                new Entry("minecraft:bee_nest", "Bee Nest", new ItemStack(Items.BEE_NEST), new Color(207, 165, 70)),
                new Entry("minecraft:vault", "Vault", new ItemStack(Items.VAULT), new Color(119, 149, 218))
        );
    }

    public List<Entry> getOptions() {
        return options;
    }

    public Entry findEntry(String value) {
        for (Entry entry : options) {
            if (entry.value().equalsIgnoreCase(value)) {
                return entry;
            }
        }
        return null;
    }

    public Set<String> getSelected() {
        return getValue();
    }

    public boolean isSelected(String value) {
        return getValue().contains(value);
    }

    public List<Entry> getSelectedEntries() {
        List<Entry> out = new ArrayList<>();
        for (Entry entry : options) {
            if (isSelected(entry.value())) {
                out.add(entry);
            }
        }
        return out;
    }

    public void toggle(String value) {
        Entry entry = findEntry(value);
        if (entry == null) {
            return;
        }
        LinkedHashSet<String> next = new LinkedHashSet<>(getValue());
        if (next.contains(entry.value())) {
            next.remove(entry.value());
        } else {
            next.add(entry.value());
        }
        setValue(next);
    }

    public Color getColor(String value) {
        Color c = colors.get(value);
        if (c != null) return c;
        Entry e = findEntry(value);
        return e != null ? e.defaultColor() : Color.WHITE;
    }

    public void setColor(String value, Color color) {
        if (findEntry(value) == null || color == null) {
            return;
        }
        colors.put(value, color);
        com.zenya.module.ModuleManager.INSTANCE.onSettingChanged();
    }

    /**
     * Returns a thin {@link Setting} wrapper around a single entry's colour. Used to feed
     * the existing colour-picker UI (which expects a {@code Setting<Color>}) — writes go
     * straight back into our internal colour map, reads always pull the live value.
     */
    public Setting<Color> colorSettingFor(String value) {
        return colorSettings.computeIfAbsent(value, key -> new Setting<Color>(labelFor(key), getColor(key)) {
            @Override
            public Color getValue() {
                return getColor(value);
            }

            @Override
            public void setValue(Color color) {
                setColor(value, color);
            }
        });
    }

    private String labelFor(String value) {
        Entry e = findEntry(value);
        return e != null ? e.label() : value;
    }

    /**
     * Returns an unmodifiable snapshot of the color map for serialization.
     */
    public Map<String, Color> getColorsSnapshot() {
        return new LinkedHashMap<>(colors);
    }

    /**
     * Restores colors loaded from config. Unknown keys are ignored.
     */
    public void restoreColors(Map<String, Color> loaded) {
        if (loaded == null) return;
        for (Map.Entry<String, Color> entry : loaded.entrySet()) {
            if (findEntry(entry.getKey()) != null && entry.getValue() != null) {
                Color color = entry.getValue();
                // Only replace the old shipped purple. User-picked spawner
                // colours remain untouched.
                if (entry.getKey().contains("spawner") && sameRgb(color, new Color(138, 126, 166))) {
                    color = new Color(255, 52, 52);
                }
                color = migrateIcyDefault(entry.getKey(), color);
                colors.put(entry.getKey(), color);
            }
        }
    }

    private Color migrateIcyDefault(String id, Color loaded) {
        Entry option = findEntry(id);
        // These were Frost's shipped defaults, not user-picked colours. Keep
        // existing installations in sync with the updated storage palette.
        if (option != null && ((id.equals("minecraft:chest")
                &&(sameRgb(loaded,new Color(210,139,38))||sameRgb(loaded,new Color(156,91,0))))
                || (id.equals("minecraft:hopper") && sameRgb(loaded, new Color(128, 154, 227))))) {
            return option.defaultColor();
        }
        Color oldDefault = switch (id) {
            case "minecraft:chest" -> new Color(210, 139, 38);
            case "minecraft:furnace" -> new Color(139, 149, 165);
            case "minecraft:dispenser" -> new Color(111, 134, 166);
            case "minecraft:dropper" -> new Color(102, 116, 145);
            case "minecraft:hopper" -> new Color(82, 183, 136);
            case "minecraft:smoker" -> new Color(124, 135, 151);
            case "minecraft:blast_furnace" -> new Color(88, 98, 112);
            case "minecraft:observer" -> new Color(100, 100, 100);
            case "minecraft:gray_shulker_box" -> new Color(76, 76, 76);
            case "minecraft:light_gray_shulker_box" -> new Color(153, 153, 153);
            case "minecraft:vault" -> new Color(105, 137, 144);
            default -> null;
        };
        return oldDefault != null && option != null && sameRgb(loaded, oldDefault)
                ? option.defaultColor() : loaded;
    }

    private static boolean sameRgb(Color first, Color second) {
        return (first.getRGB() & 0x00FFFFFF) == (second.getRGB() & 0x00FFFFFF);
    }

    public record Entry(String value, String label, ItemStack icon, Color defaultColor) {
    }
}
