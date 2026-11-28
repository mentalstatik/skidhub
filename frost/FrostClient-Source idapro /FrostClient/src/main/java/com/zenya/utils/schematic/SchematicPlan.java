package com.zenya.utils.schematic;

import net.minecraft.block.Block;
import net.minecraft.block.Blocks;
import net.minecraft.item.Item;
import net.minecraft.item.Items;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.nbt.NbtElement;
import net.minecraft.nbt.NbtIo;
import net.minecraft.nbt.NbtList;
import net.minecraft.nbt.NbtSizeTracker;
import net.minecraft.registry.Registries;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

import java.nio.file.Path;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

/**
 * A parsed build plan: every non-air cell of a schematic, in local coordinates.
 *
 * <p>Supports Sponge {@code .schem} v2 and v3 and vanilla structure {@code .nbt}
 * files. Only the block identifier is kept from each palette entry: placement
 * happens through normal right-clicks, which cannot reproduce arbitrary block
 * states, so storing them would promise accuracy the builder cannot deliver.
 */
public final class SchematicPlan {

    /** One block to place, at a position relative to the build origin. */
    public record Cell(BlockPos offset, Block block) {}

    public final int width;
    public final int height;
    public final int length;
    public final List<Cell> cells;
    /** Cells bucketed by local Y, so a layer never needs a full scan. */
    private final List<List<Cell>> byLayer;

    private SchematicPlan(int width, int height, int length, List<Cell> cells) {
        this.width = width;
        this.height = height;
        this.length = length;
        this.cells = List.copyOf(cells);
        List<List<Cell>> layers = new ArrayList<>(Math.max(1, height));
        for (int y = 0; y < Math.max(1, height); y++) layers.add(new ArrayList<>());
        for (Cell cell : this.cells) {
            int y = cell.offset().getY();
            if (y >= 0 && y < layers.size()) layers.get(y).add(cell);
        }
        List<List<Cell>> frozen = new ArrayList<>(layers.size());
        for (List<Cell> layer : layers) frozen.add(List.copyOf(layer));
        this.byLayer = List.copyOf(frozen);
    }

    /**
     * Creates a small in-memory placement plan.  This is used by builders that
     * generate a shape from an in-game selection instead of loading a file.
     */
    public static SchematicPlan create(int width, int height, int length, List<Cell> cells) {
        validateSize(width, height, length);
        if (cells == null || cells.isEmpty()) {
            throw new IllegalArgumentException("The selected area has no empty blocks to place.");
        }
        if (cells.size() > 32_768) {
            throw new IllegalArgumentException("The selected build has more than 32,768 blocks.");
        }
        for (Cell cell : cells) {
            if (cell == null || cell.block() == null || cell.block() == Blocks.AIR
                    || cell.offset().getX() < 0 || cell.offset().getX() >= width
                    || cell.offset().getY() < 0 || cell.offset().getY() >= height
                    || cell.offset().getZ() < 0 || cell.offset().getZ() >= length) {
                throw new IllegalArgumentException("The generated build contains an invalid block.");
            }
        }
        return new SchematicPlan(width, height, length, cells);
    }

    public List<Cell> layer(int y) {
        return y >= 0 && y < byLayer.size() ? byLayer.get(y) : List.of();
    }

    public static SchematicPlan load(Path path) throws Exception {
        if (Files.size(path) > 16L * 1024L * 1024L)
            throw new IllegalArgumentException("Schematic compressed size exceeds 16 MiB.");
        NbtCompound root = NbtIo.readCompressed(path, NbtSizeTracker.of(64L * 1024L * 1024L));
        if (root == null) throw new IllegalArgumentException("Empty schematic file.");
        if (root.getCompound("Regions").isPresent()) return parseLitematic(root);
        // v3 nests everything under "Schematic"; v2 keeps it at the root.
        NbtCompound sponge = root.getCompound("Schematic").orElse(root);
        if (sponge.getList("blocks").isPresent() || root.getList("blocks").isPresent()) {
            return parseStructure(root.getList("blocks").isPresent() ? root : sponge);
        }
        if (sponge.getShort("Width", (short) 0) != 0 || sponge.getInt("Width", 0) != 0) {
            return parseSponge(sponge);
        }
        throw new IllegalArgumentException("Unrecognised schematic format.");
    }

    // ── Litematica .litematic ────────────────────────────────────────────────

    private static SchematicPlan parseLitematic(NbtCompound root) {
        NbtCompound regions = root.getCompoundOrEmpty("Regions");
        Map<BlockPos, Block> merged = new LinkedHashMap<>();
        int minX = Integer.MAX_VALUE, minY = Integer.MAX_VALUE, minZ = Integer.MAX_VALUE;
        int maxX = Integer.MIN_VALUE, maxY = Integer.MIN_VALUE, maxZ = Integer.MIN_VALUE;
        long volume = 0;
        for (String regionName : regions.getKeys()) {
            NbtCompound region = regions.getCompoundOrEmpty(regionName);
            NbtCompound size = region.getCompoundOrEmpty("Size");
            NbtCompound position = region.getCompoundOrEmpty("Position");
            int sx = size.getInt("x", 0), sy = size.getInt("y", 0), sz = size.getInt("z", 0);
            int width = Math.abs(sx), height = Math.abs(sy), length = Math.abs(sz);
            validateSize(width, height, length);
            volume += (long) width * height * length;
            if (volume > 32_768L) throw new IllegalArgumentException("Litematic limit is 32,768 cells.");
            int x0 = position.getInt("x", 0) + (sx < 0 ? sx + 1 : 0);
            int y0 = position.getInt("y", 0) + (sy < 0 ? sy + 1 : 0);
            int z0 = position.getInt("z", 0) + (sz < 0 ? sz + 1 : 0);
            minX = Math.min(minX, x0); minY = Math.min(minY, y0); minZ = Math.min(minZ, z0);
            maxX = Math.max(maxX, x0 + width); maxY = Math.max(maxY, y0 + height); maxZ = Math.max(maxZ, z0 + length);

            NbtList paletteList = region.getListOrEmpty("BlockStatePalette");
            if (paletteList.isEmpty()) throw new IllegalArgumentException("Empty Litematic palette in " + regionName + ".");
            Block[] palette = new Block[paletteList.size()];
            for (int i = 0; i < palette.length; i++)
                palette[i] = blockFromState(paletteList.getCompoundOrEmpty(i).getString("Name", ""));
            int bits = Math.max(2, 32 - Integer.numberOfLeadingZeros(palette.length - 1));
            long[] packed = region.getLongArray("BlockStates")
                    .orElseThrow(() -> new IllegalArgumentException("Missing Litematic block data in " + regionName + "."));
            long expectedWords = ((long) width * height * length * bits + 63L) / 64L;
            if (packed.length != expectedWords) throw new IllegalArgumentException("Invalid Litematic block data in " + regionName + ".");
            for (int i = 0; i < width * height * length; i++) {
                int paletteId = unpackPaletteIndex(packed, bits, i);
                if (paletteId < 0 || paletteId >= palette.length) throw new IllegalArgumentException("Invalid Litematic palette index.");
                Block block = palette[paletteId];
                if (block == null || block == Blocks.AIR) continue;
                BlockPos pos = new BlockPos(x0 + i % width, y0 + i / (width * length), z0 + i / width % length);
                Block previous = merged.putIfAbsent(pos, block);
                if (previous != null && previous != block)
                    throw new IllegalArgumentException("Conflicting Litematic regions at " + pos.toShortString() + ".");
            }
        }
        if (merged.isEmpty()) throw new IllegalArgumentException("Litematic has no placeable blocks.");
        int width = maxX - minX, height = maxY - minY, length = maxZ - minZ;
        validateSize(width, height, length);
        List<Cell> cells = new ArrayList<>(merged.size());
        for (Map.Entry<BlockPos, Block> entry : merged.entrySet())
            cells.add(new Cell(entry.getKey().add(-minX, -minY, -minZ), entry.getValue()));
        cells.sort(Comparator.comparingInt(cell -> cell.offset().getY()));
        return new SchematicPlan(width, height, length, cells);
    }

    /** Decodes Litematica's packed palette values, including word boundaries. */
    public static int unpackPaletteIndex(long[] packed, int bits, int index) {
        long bit = (long) index * bits;
        int word = (int) (bit >>> 6), shift = (int) (bit & 63);
        long value = packed[word] >>> shift;
        if (shift + bits > 64) value |= packed[word + 1] << (64 - shift);
        return (int) (value & ((1L << bits) - 1L));
    }

    private static void validateSize(int width, int height, int length) {
        if (width < 1 || height < 1 || length < 1 || width > 128 || height > 128 || length > 128
                || (long) width * height * length > 32_768L)
            throw new IllegalArgumentException("Limit is 32,768 cells and 128 blocks per side.");
    }

    // ── Sponge .schem ─────────────────────────────────────────────────────────

    private static SchematicPlan parseSponge(NbtCompound sponge) {
        int width = dimension(sponge, "Width");
        int height = dimension(sponge, "Height");
        int length = dimension(sponge, "Length");
        if (width <= 0 || height <= 0 || length <= 0) {
            throw new IllegalArgumentException("Schematic has no volume.");
        }
        validateSize(width, height, length);

        // v3 moves the palette and data into a "Blocks" container.
        NbtCompound container = sponge.getCompound("Blocks").orElse(sponge);
        NbtCompound palette = container.getCompound("Palette")
                .orElseGet(() -> sponge.getCompoundOrEmpty("Palette"));
        byte[] data = container.getByteArray("Data")
                .or(() -> container.getByteArray("BlockData"))
                .or(() -> sponge.getByteArray("BlockData"))
                .orElseThrow(() -> new IllegalArgumentException("Schematic has no block data."));
        if (palette.isEmpty()) throw new IllegalArgumentException("Schematic has no palette.");

        Block[] lookup = new Block[palette.getSize()];
        int highest = -1;
        for (String key : palette.getKeys()) {
            int index = palette.getInt(key, -1);
            if (index < 0) continue;
            if (index >= lookup.length) lookup = grow(lookup, index + 1);
            lookup[index] = blockFromState(key);
            highest = Math.max(highest, index);
        }
        if (highest < 0) throw new IllegalArgumentException("Schematic palette is empty.");

        List<Cell> cells = new ArrayList<>();
        int cursor = 0;
        int expected = width * height * length;
        for (int i = 0; i < expected; i++) {
            if (cursor >= data.length) throw new IllegalArgumentException("Schematic block data ended early.");
            // Palette indices are stored as unsigned LEB128 varints.
            int value = 0;
            int shift = 0;
            while (cursor < data.length) {
                byte b = data[cursor++];
                value |= (b & 0x7F) << shift;
                if ((b & 0x80) == 0) break;
                shift += 7;
                if (shift > 35) throw new IllegalArgumentException("Corrupt block data.");
            }
            if (value < 0 || value >= lookup.length) continue;
            Block block = lookup[value];
            if (block == null || block == Blocks.AIR) continue;
            int y = i / (width * length);
            int remainder = i % (width * length);
            int z = remainder / width;
            int x = remainder % width;
            cells.add(new Cell(new BlockPos(x, y, z), block));
        }
        if (cursor != data.length) throw new IllegalArgumentException("Unexpected trailing schematic block data.");
        if (cells.isEmpty()) throw new IllegalArgumentException("Schematic has no placeable blocks.");
        return new SchematicPlan(width, height, length, cells);
    }

    private static int dimension(NbtCompound source, String key) {
        int asInt = source.getInt(key, 0);
        return asInt != 0 ? asInt : source.getShort(key, (short) 0) & 0xFFFF;
    }

    private static Block[] grow(Block[] source, int size) {
        Block[] larger = new Block[size];
        System.arraycopy(source, 0, larger, 0, source.length);
        return larger;
    }

    // ── vanilla structure .nbt ────────────────────────────────────────────────

    private static SchematicPlan parseStructure(NbtCompound root) {
        NbtList size = root.getListOrEmpty("size");
        if (size.size() < 3) throw new IllegalArgumentException("Structure has no size tag.");
        int width = intAt(size, 0);
        int height = intAt(size, 1);
        int length = intAt(size, 2);
        if (width <= 0 || height <= 0 || length <= 0) {
            throw new IllegalArgumentException("Structure has no volume.");
        }
        validateSize(width, height, length);

        NbtList paletteList = root.getListOrEmpty("palette");
        Block[] palette = new Block[paletteList.size()];
        for (int i = 0; i < paletteList.size(); i++) {
            palette[i] = blockFromState(paletteList.getCompoundOrEmpty(i).getString("Name", ""));
        }

        NbtList blocks = root.getListOrEmpty("blocks");
        List<Cell> cells = new ArrayList<>();
        for (int i = 0; i < blocks.size(); i++) {
            NbtCompound entry = blocks.getCompoundOrEmpty(i);
            int state = entry.getInt("state", -1);
            if (state < 0 || state >= palette.length) continue;
            Block block = palette[state];
            if (block == null || block == Blocks.AIR) continue;
            NbtList pos = entry.getListOrEmpty("pos");
            if (pos.size() < 3) continue;
            int x = intAt(pos, 0), y = intAt(pos, 1), z = intAt(pos, 2);
            if (x < 0 || x >= width || y < 0 || y >= height || z < 0 || z >= length) continue;
            cells.add(new Cell(new BlockPos(x, y, z), block));
        }
        if (cells.isEmpty()) throw new IllegalArgumentException("Structure has no placeable blocks.");
        return new SchematicPlan(width, height, length, cells);
    }

    private static int intAt(NbtList list, int index) {
        NbtElement element = list.get(index);
        return element instanceof net.minecraft.nbt.AbstractNbtNumber number ? number.intValue() : 0;
    }

    // ── shared ────────────────────────────────────────────────────────────────

    /** Takes {@code minecraft:oak_stairs[facing=north]} and returns the block. */
    private static Block blockFromState(String state) {
        if (state == null || state.isBlank()) return null;
        int bracket = state.indexOf('[');
        String id = (bracket < 0 ? state : state.substring(0, bracket)).trim();
        Identifier identifier = Identifier.tryParse(id);
        if (identifier == null) return null;
        Optional<Block> block = Registries.BLOCK.getOptionalValue(identifier);
        return block.orElse(null);
    }

    /**
     * Items still needed to finish the build.
     *
     * @param layer a local Y to restrict the count to, or -1 for the whole plan
     */
    public LinkedHashMap<Item, Integer> remaining(World world, BlockPos origin, int layer) {
        LinkedHashMap<Item, Integer> needed = new LinkedHashMap<>();
        List<Cell> source = layer < 0 ? cells : layer(layer);
        for (Cell cell : source) {
            BlockPos target = origin.add(cell.offset());
            if (world.getBlockState(target).getBlock() == cell.block()) continue;
            Item item = cell.block().asItem();
            if (item == Items.AIR) continue;
            needed.merge(item, 1, Integer::sum);
        }
        return needed;
    }

    /** Total placements still outstanding, cheaper than building the map. */
    public int outstanding(World world, BlockPos origin, int layer) {
        int count = 0;
        for (Cell cell : layer < 0 ? cells : layer(layer)) {
            if (world.getBlockState(origin.add(cell.offset())).getBlock() != cell.block()) count++;
        }
        return count;
    }

    public Map<Item, Integer> totals() {
        LinkedHashMap<Item, Integer> totals = new LinkedHashMap<>();
        for (Cell cell : cells) {
            Item item = cell.block().asItem();
            if (item != Items.AIR) totals.merge(item, 1, Integer::sum);
        }
        return totals;
    }
}
