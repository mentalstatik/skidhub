package com.zenya.setting;

import net.minecraft.block.Block;
import net.minecraft.block.Blocks;
import net.minecraft.registry.Registries;
import net.minecraft.util.Identifier;

import java.awt.Color;
import java.util.*;
import java.util.List;

public final class BlocksSetting extends Setting<Set<Block>> {

    private final List<Block> availableBlocks;
    private final Map<Block, Color> blockColors = new LinkedHashMap<>();
    private static volatile Map<Block,Color> generatedPalette;
    private long version;

    public BlocksSetting(String name, Block... defaults) {
        super(name, createDefaultSet(defaults));
        this.availableBlocks = Registries.BLOCK.stream()
                .filter(block -> block != Blocks.AIR)
                // Drop blocks that have no item form (fluids, technical blocks, piston-head, etc.).
                // Otherwise the picker grid renders empty "holes" for those entries.
                .filter(block -> !new net.minecraft.item.ItemStack(block).isEmpty())
                .sorted(Comparator.comparing(this::getDisplayName, String.CASE_INSENSITIVE_ORDER))
                .toList();
    }

    private static Color defaultColor(Block block) {
        var palette=generatedPalette;
        if(palette==null){
            synchronized(BlocksSetting.class){
                palette=generatedPalette;
                if(palette==null)generatedPalette=palette=createBrightPalette();
            }
        }
        return palette.getOrDefault(block,new Color(255,72,170));
    }

    /** A deterministic neon/candy palette. RGB collisions are resolved while
     * iterating registry order, so every real block receives its own colour.
     * Brightness never drops below 92%, avoiding the old muddy/dark swatches. */
    private static Map<Block,Color> createBrightPalette(){
        var result=new HashMap<Block,Color>();
        var used=new HashSet<Integer>();
        var blocks=Registries.BLOCK.stream().sorted(Comparator.comparingInt(Registries.BLOCK::getRawId)).toList();
        final double golden=0.6180339887498949;
        for(Block block:blocks){
            int raw=Math.max(0,Registries.BLOCK.getRawId(block));
            Identifier id=Registries.BLOCK.getId(block);
            int hash=mix32(raw*0x9E3779B9^(id==null?0:id.toString().hashCode()));
            float saturation=.74f+((hash>>>8)&255)/255f*.24f;
            float brightness=.92f+((hash>>>17)&255)/255f*.08f;
            int attempt=0,rgb;
            do{
                float hue=(float)(((raw+.5)*golden+((hash&0xffff)/65536.0)*.17+attempt*golden)%1.0);
                rgb=Color.HSBtoRGB(hue,saturation,brightness)&0x00ffffff;
                attempt++;
            }while(!used.add(rgb));
            result.put(block,new Color(rgb));
        }
        return Map.copyOf(result);
    }

    private static int mix32(int value){
        value^=value>>>16;value*=0x7feb352d;value^=value>>>15;value*=0x846ca68b;return value^(value>>>16);
    }

    /** Generated palette used by the previous build, for config migration. */
    private static Color previousGeneratedColor(Block block) {
        int raw = Math.max(0, Registries.BLOCK.getRawId(block));
        Identifier id = Registries.BLOCK.getId(block);
        int hash = 31 * raw + (id == null ? 0 : id.toString().hashCode());
        
        // Use golden ratio to distribute hues evenly across the color wheel
        float hue = (hash * 0.618033988749895f) % 1.0f;
        
        // High saturation for vibrant colors
        float saturation = 0.85f + ((hash >>> 5) % 52) / 256.0f;
        
        // Very high brightness for visibility
        float brightness = 0.88f + ((hash >>> 12) % 42) / 256.0f;
        
        return Color.getHSBColor(hue, Math.min(1.0f, saturation), Math.min(1.0f, brightness));
    }

    /** Previous generated colour, used only to migrate untouched saved defaults. */
    private static Color legacyDefaultColor(Block block) {
        // Old vibrant base system for migration
        Identifier id = Registries.BLOCK.getId(block);
        String path = id == null ? "" : id.getPath();
        int hash = path.hashCode();
        float hue = ((hash & 0x7fffffff) % 360) / 360f;
        float sat = 0.75f + (((hash >>> 8) & 0xff) / 255f) * 0.20f;
        float bri = 0.82f + (((hash >>> 16) & 0xff) / 255f) * 0.15f;
        return Color.getHSBColor(hue, Math.min(0.98f, sat), Math.min(0.98f, bri));
    }

    private static Set<Block> createDefaultSet(Block... defaults) {
        LinkedHashSet<Block> selected = new LinkedHashSet<>();
        if (defaults != null) {
            Collections.addAll(selected, defaults);
            selected.remove(null);
            selected.remove(Blocks.AIR);
        }
        return selected;
    }

    @Override
    public void setValue(Set<Block> value) {
        LinkedHashSet<Block> next = new LinkedHashSet<>();
        if (value != null) {
            for (Block block : value) {
                if (block != null && block != Blocks.AIR) {
                    next.add(block);
                }
            }
        }

        if (next.equals(getValue())) {
            return;
        }
        super.setValue(next);
        version++;
    }

    public boolean contains(Block block) {
        return block != null && getValue().contains(block);
    }

    public void toggle(Block block) {
        if (block == null || block == Blocks.AIR) {
            return;
        }

        LinkedHashSet<Block> next = new LinkedHashSet<>(getValue());
        if (!next.add(block)) {
            next.remove(block);
        } else {
            blockColors.putIfAbsent(block, defaultColor(block));
        }
        setValue(next);
    }

    public Color getColor(Block block) {
        if (block == null) return new Color(239, 68, 68);
        return blockColors.computeIfAbsent(block, BlocksSetting::defaultColor);
    }

    public void setColor(Block block, Color color) {
        if (block == null || color == null) return;
        blockColors.put(block, color);
        version++;
        com.zenya.module.ModuleManager.INSTANCE.onSettingChanged();
    }

    public Map<Block, Color> getColors() {
        return blockColors;
    }

    public void setColors(Map<Block, Color> colors) {
        if (colors == null) return;
        this.blockColors.clear();
        for (Map.Entry<Block, Color> entry : colors.entrySet()) {
            Block block = entry.getKey();
            Color color = entry.getValue();
            Identifier id = block == null ? null : Registries.BLOCK.getId(block);
            if (id != null && color != null) {
                // Migrate old colors to new unique system
                Color oldDefault = legacyDefaultColor(block);
                if (sameRgb(color, oldDefault)||sameRgb(color,previousGeneratedColor(block))) {
                    color = defaultColor(block);
                }
            }
            if (block != null && color != null) this.blockColors.put(block, color);
        }
        version++;
        com.zenya.module.ModuleManager.INSTANCE.onSettingChanged();
    }

    /** Force recalculate all colors with new system */
    public void recalculateAllColors() {
        this.blockColors.clear();
        version++;
        com.zenya.module.ModuleManager.INSTANCE.onSettingChanged();
    }

    private static boolean sameRgb(Color first, Color second) {
        return (first.getRGB() & 0x00FFFFFF) == (second.getRGB() & 0x00FFFFFF);
    }

    public void clear() {
        if (getValue().isEmpty()) {
            return;
        }
        setValue(Collections.emptySet());
    }

    public int size() {
        return getValue().size();
    }

    public long getVersion() {
        return version;
    }

    public Set<Block> getSelectedBlocks() {
        return Collections.unmodifiableSet(getValue());
    }

    public List<Block> getAvailableBlocks() {
        return availableBlocks;
    }

    public List<Block> filter(String query) {
        String normalized = query == null ? "" : query.trim().toLowerCase(Locale.ROOT);
        if (normalized.isEmpty()) {
            return availableBlocks;
        }

        List<Block> filtered = new ArrayList<>();
        for (Block block : availableBlocks) {
            String displayName = getDisplayName(block).toLowerCase(Locale.ROOT);
            Identifier id = Registries.BLOCK.getId(block);
            String idString = id == null ? "" : id.toString().toLowerCase(Locale.ROOT);
            if (displayName.contains(normalized) || idString.contains(normalized)) {
                filtered.add(block);
            }
        }
        return filtered;
    }

    public String getDisplayName(Block block) {
        try {
            return block.getName().getString();
        } catch (Exception ignored) {
            Identifier id = Registries.BLOCK.getId(block);
            return id == null ? "Block" : id.getPath();
        }
    }

    public String getSummary() {
        if (getValue().isEmpty()) {
            return "None";
        }
        return "Blocks";
    }
}
