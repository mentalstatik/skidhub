package com.zenya.module.modules.misc;

import java.util.List;
import java.util.HashSet;
import net.minecraft.util.math.BlockPos;

/** Bounded rectangular selection and adjacent serpentine cells, independent of world state. */
public record AutoMinerArea(int minX, int maxX, int minZ, int maxZ) {
    public static AutoMinerArea fromCorners(List<BlockPos> corners) {
        if (corners.size() != 4) throw new IllegalArgumentException("Select four corners first");
        int minX = corners.stream().mapToInt(BlockPos::getX).min().orElseThrow();
        int maxX = corners.stream().mapToInt(BlockPos::getX).max().orElseThrow();
        int minZ = corners.stream().mapToInt(BlockPos::getZ).min().orElseThrow();
        int maxZ = corners.stream().mapToInt(BlockPos::getZ).max().orElseThrow();
        if (minX == maxX || minZ == maxZ || (long)maxX - minX >= 128 || (long)maxZ - minZ >= 128)
            throw new IllegalArgumentException("Choose a rectangle between 2 and 128 blocks on each side");
        var unique = new HashSet<Long>();
        for (BlockPos p : corners) {
            unique.add(((long)p.getX() << 32) ^ (p.getZ() & 0xffffffffL));
        }
        if (unique.size() != 4) throw new IllegalArgumentException("Each corner must be different");
        return new AutoMinerArea(minX, maxX, minZ, maxZ);
    }
    /** Validate before committing so an invalid fourth click never erases the first three. */
    public static AutoMinerArea appendCorner(List<BlockPos> corners, BlockPos position) {
        if (corners.size() >= 4) throw new IllegalArgumentException("All four corners are already selected");
        if (corners.stream().anyMatch(p -> p.getX() == position.getX() && p.getZ() == position.getZ()))
            throw new IllegalArgumentException("That corner is already selected; click a different X/Z position");
        var next = new java.util.ArrayList<>(corners);
        next.add(position.toImmutable());
        AutoMinerArea area = next.size() == 4 ? fromCorners(next) : null;
        corners.add(position.toImmutable());
        return area;
    }

    public static List<BlockPos> parseCorners(String serialized) {
        var parsed = new java.util.ArrayList<BlockPos>();
        if (serialized == null || serialized.isBlank()) return parsed;
        for (String value : serialized.split(";")) {
            String[] parts = value.split(",");
            if (parts.length != 3) throw new IllegalArgumentException("Invalid saved corner");
            appendCorner(parsed, new BlockPos(Integer.parseInt(parts[0]), Integer.parseInt(parts[1]), Integer.parseInt(parts[2])));
        }
        return parsed;
    }

    public static AutoMinerArea preset(BlockPos corner, int size) {
        if (!java.util.Set.of(8, 13, 16, 20, 24, 48, 72, 96).contains(size)) throw new IllegalArgumentException("Unknown base size");
        return new AutoMinerArea(corner.getX(), corner.getX() + size - 1, corner.getZ(), corner.getZ() + size - 1);
    }

    /**
     * Perimeter-first drill targets. Horizontal passes are inset on Z and
     * vertical passes are inset on X, keeping every 3x3 footprint in bounds.
     */
    public List<BlockPos> drillRoute(int y, boolean east, boolean south) {
        if (maxX - minX < 2 || maxZ - minZ < 2) throw new IllegalArgumentException("Drill areas must be at least 3x3");
        var route = new java.util.ArrayList<BlockPos>();
        int left = minX, right = maxX, top = minZ, bottom = maxZ;
        while (left <= right && top <= bottom) {
            if (right - left >= 2 && bottom - top >= 2) {
                for (int x = left; x <= right; x++) addStep(route, new BlockPos(x, y, top + 1));
                addStep(route, new BlockPos(right - 1, y, top + 1)); // back one before the right turn
                for (int z = top + 2; z <= bottom; z++) addStep(route, new BlockPos(right - 1, y, z));
                addStep(route, new BlockPos(right - 1, y, bottom - 1));
                for (int x = right - 2; x >= left; x--) addStep(route, new BlockPos(x, y, bottom - 1));
                addStep(route, new BlockPos(left + 1, y, bottom - 1));
                for (int z = bottom - 2; z >= top + 3; z--) addStep(route, new BlockPos(left + 1, y, z));
                left += 3; right -= 3; top += 3; bottom -= 3;
                if (left <= right && top <= bottom) {
                    addStep(route, new BlockPos(left - 2, y, top + 1)); // back from the left wall
                    addStep(route, new BlockPos(left - 1, y, top + 1));
                }
            } else {
                for (int z = top; z <= bottom; z++) for (int x = left; x <= right; x++)
                    addStep(route, new BlockPos(x, y, z));
                break;
            }
        }
        if (!east && !south) return List.copyOf(route);
        var oriented = new java.util.ArrayList<BlockPos>(route.size());
        for (BlockPos step : route) {
            int x = east ? maxX - (step.getX() - minX) : step.getX();
            int z = south ? maxZ - (step.getZ() - minZ) : step.getZ();
            oriented.add(new BlockPos(x, step.getY(), z));
        }
        return List.copyOf(oriented);
    }

    private static void addStep(List<BlockPos> route, BlockPos step) {
        if (route.isEmpty() || !route.getLast().equals(step)) route.add(step);
    }

    public static boolean drillAlongX(List<BlockPos> route, int index) {
        BlockPos current = route.get(index);
        if (index + 1 < route.size()) {
            BlockPos next = route.get(index + 1);
            if (next.getX() == current.getX() ^ next.getZ() == current.getZ()) return next.getX() != current.getX();
        }
        if (index > 0) {
            BlockPos previous = route.get(index - 1);
            if (previous.getX() == current.getX() ^ previous.getZ() == current.getZ()) return previous.getX() != current.getX();
        }
        return true;
    }

    public int cells() { return (maxX - minX + 1) * (maxZ - minZ + 1); }
    public boolean contains(BlockPos p) { return p.getX() >= minX && p.getX() <= maxX && p.getZ() >= minZ && p.getZ() <= maxZ; }
    public BlockPos clampInside(BlockPos p, int y) {
        return new BlockPos(Math.max(minX, Math.min(maxX, p.getX())), y,
                Math.max(minZ, Math.min(maxZ, p.getZ())));
    }
    public BlockPos cell(int index, int y, boolean east, boolean south) {
        if (index < 0 || index >= cells()) throw new IllegalArgumentException("Cell outside selection");
        int width = maxX - minX + 1, row = index / width, column = index % width;
        if ((row & 1) != 0) column = width - 1 - column;
        return new BlockPos(east ? maxX - column : minX + column, y, south ? maxZ - row : minZ + row);
    }
}
