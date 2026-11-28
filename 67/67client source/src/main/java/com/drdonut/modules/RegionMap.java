package com.drdonut.modules;

import com.drdonut.module.Category;
import com.drdonut.module.Module;
import java.nio.charset.StandardCharsets;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;

public class RegionMap extends Module {

    public static final int GRID_SIZE;

    private static final double CELL_WORLD_SIZE;

    private static final double WORLD_ORIGIN_OFFSET;

    private static final String[] REGION_TYPE_NAMES;

    private static final int[] REGION_TYPE_COLORS;

    private static final int[][] REGION_CELL_DATA;

    private static final int[] CELL_REGION_IDS;

    private static final int[] CELL_REGION_TYPES;

    public final NumberSetting opacity = this.addSetting(new NumberSetting("Opacity", "Region cell fill opacity.", 90.0, 10.0, 100.0, 5.0, "%"));

    public final BoolSetting gridLines = this.addSetting(new BoolSetting("Grid Lines", "Draw the accent lines between region cells.", true));

    public final BoolSetting cellNumbers = this.addSetting(new BoolSetting("Cell Numbers", "Show each region's ID number in its cell.", true));

    public final BoolSetting legend = this.addSetting(new BoolSetting("Legend", "Show the region-type colour legend below the grid.", true));

    public RegionMap() {
        super("RegionMap", "DonutSMP server region map on the HUD.", Category.RENDER);
    }

    private static int rgb(int red, int green, int blue) {
        return red << 16 | green << 8 | blue;
    }

    public boolean hasData() {
        return true;
    }

    public int mapSize() {
        return 9;
    }

    public int regionTypeCount() {
        return REGION_TYPE_NAMES.length;
    }

    public String regionTypeName(int typeIndex) {
        return typeIndex >= 0 && typeIndex < REGION_TYPE_NAMES.length ? REGION_TYPE_NAMES[typeIndex] : "";
    }

    public int regionTypeRgb(int typeIndex) {
        return typeIndex >= 0 && typeIndex < REGION_TYPE_COLORS.length ? REGION_TYPE_COLORS[typeIndex] : 16777215;
    }

    public int regionTypeAt(int cellIndex) {
        return cellIndex >= 0 && cellIndex < CELL_REGION_TYPES.length ? CELL_REGION_TYPES[cellIndex] : -1;
    }

    public int regionIdAt(int cellIndex) {
        return cellIndex >= 0 && cellIndex < CELL_REGION_IDS.length ? CELL_REGION_IDS[cellIndex] : -1;
    }

    public int[] worldToGrid(double worldX, double worldZ) {
        int gridX = (int) Math.floor((worldX + 225000.0) / 50000.0);
        int gridZ = (int) Math.floor((worldZ + 225000.0) / 50000.0);
        return new int[] { gridX, gridZ };
    }

    public double[] worldToCellPosition(double worldX, double worldZ) {
        double cellX = (worldX + 225000.0) % 50000.0 / 50000.0;
        double cellZ = (worldZ + 225000.0) % 50000.0 / 50000.0;
        if (cellX < 0.0) {
            cellX++;
        }
        if (cellZ < 0.0) {
            cellZ++;
        }
        return new double[] { Math.clamp(cellX, 0.0, 1.0), Math.clamp(cellZ, 0.0, 1.0) };
    }

    public int regionIdAtWorld(double worldX, double worldZ) {
        int[] grid = this.worldToGrid(worldX, worldZ);
        return grid[0] >= 0 && grid[0] < 9 && grid[1] >= 0 && grid[1] < 9 ? this.regionIdAt(grid[1] * 9 + grid[0]) : -1;
    }

    public int regionTypeAtWorld(double worldX, double worldZ) {
        int[] grid = this.worldToGrid(worldX, worldZ);
        return grid[0] >= 0 && grid[0] < 9 && grid[1] >= 0 && grid[1] < 9 ? this.regionTypeAt(grid[1] * 9 + grid[0]) : -1;
    }

    public int currentRegionId() {
        ClientPlayerEntity player = MinecraftClient.getInstance().player;
        return player == null ? -1 : this.regionIdAtWorld(player.getX(), player.getZ());
    }

    static {
        WORLD_ORIGIN_OFFSET = 225000.0;
        CELL_WORLD_SIZE = 50000.0;
        GRID_SIZE = 9;
        String[] typeNames = new String[] { "EU-C", "EU-W", "NA-E", "NA-W", "Asia", "Oce" };
        REGION_TYPE_NAMES = typeNames;
        int[] typeColors = new int[] { rgb(159, 206, 99), rgb(0, 166, 99), rgb(79, 173, 234), rgb(47, 110, 186), rgb(245, 194, 66), rgb(252, 136, 3) };
        REGION_TYPE_COLORS = typeColors;
        int[][] cellData = new int[][] { { 82, 5 }, { 100, 3 }, { 101, 3 }, { 102, 3 }, { 103, 2 }, { 104, 2 }, { 105, 2 }, { 106, 2 }, { 91, 2 }, { 83, 5 }, { 44, 3 }, { 75, 3 }, { 42, 3 }, { 41, 2 }, { 40, 2 }, { 39, 2 }, { 38, 2 }, { 92, 2 }, { 84, 5 }, { 45, 3 }, { 14, 3 }, { 13, 3 }, { 12, 2 }, { 11, 2 }, { 10, 2 }, { 37, 2 }, { 93, 2 }, { 85, 5 }, { 46, 5 }, { 74, 5 }, { 3, 3 }, { 2, 2 }, { 1, 2 }, { 25, 2 }, { 36, 2 }, { 94, 2 }, { 86, 4 }, { 47, 4 }, { 72, 4 }, { 71, 4 }, { 5, 2 }, { 4, 2 }, { 24, 2 }, { 35, 2 }, { 95, 2 }, { 87, 4 }, { 51, 1 }, { 17, 1 }, { 9, 0 }, { 8, 0 }, { 7, 0 }, { 23, 0 }, { 34, 0 }, { 96, 2 }, { 88, 4 }, { 54, 1 }, { 18, 1 }, { 61, 0 }, { 62, 0 }, { 21, 0 }, { 22, 0 }, { 33, 0 }, { 97, 0 }, { 89, 0 }, { 26, 1 }, { 27, 0 }, { 28, 0 }, { 29, 0 }, { 30, 0 }, { 59, 0 }, { 32, 0 }, { 98, 0 }, { 90, 0 }, { 107, 1 }, { 108, 1 }, { 109, 1 }, { 110, 1 }, { 111, 1 }, { 112, 1 }, { 113, 1 }, { 99, 0 } };
        REGION_CELL_DATA = cellData;
        CELL_REGION_IDS = new int[81];
        CELL_REGION_TYPES = new int[81];
        for (int cellIndex = 0; cellIndex < REGION_CELL_DATA.length && cellIndex < CELL_REGION_IDS.length; cellIndex++) {
            if (REGION_CELL_DATA[cellIndex].length >= 2) {
                CELL_REGION_IDS[cellIndex] = REGION_CELL_DATA[cellIndex][0];
                CELL_REGION_TYPES[cellIndex] = Math.min(REGION_CELL_DATA[cellIndex][1], REGION_TYPE_NAMES.length - 1);
            } else {
                CELL_REGION_TYPES[cellIndex] = -1;
            }
        }
    }
}
