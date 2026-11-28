package com.zenya.utils.schematic.addon;

import fi.dy.masa.litematica.schematic.LitematicaSchematic;
import fi.dy.masa.litematica.schematic.placement.SchematicPlacement;
import fi.dy.masa.litematica.data.DataManager;
import net.minecraft.util.math.BlockPos;
import java.io.IOException;
import java.nio.file.*;
import java.util.*;

/** Typed Litematica API adapter; loaded only when the optional mod is installed. */
public final class LitematicaBridge {
    private record Source(LitematicaSchematic schematic, BlockPos minimum) {}
    private static final Map<SchematicPlan, Source> sources = new WeakHashMap<>();
    private static SchematicPlacement preview;

    public static SchematicPlan load(Path file) throws IOException {
        if (Files.size(file) > 16L * 1024 * 1024) throw new IOException("Schematic exceeds 16 MiB.");
        // Bound decompression and dimensions before the API allocates block containers.
        var root=net.minecraft.nbt.NbtIo.readCompressed(file,net.minecraft.nbt.NbtSizeTracker.of(64L*1024*1024));
        var regions=root.getCompoundOrEmpty("Regions");
        long checkedVolume=0;
        for(String name:regions.getKeys()){
            var region=regions.getCompoundOrEmpty(name);var size=region.getCompoundOrEmpty("Size");
            int w=size.getInt("x",0),h=size.getInt("y",0),l=size.getInt("z",0);
            SchematicPlan.validateSize(Math.abs(w),Math.abs(h),Math.abs(l));
            checkedVolume+=(long)Math.abs(w)*Math.abs(h)*Math.abs(l);
            if(checkedVolume>16_777_216L)throw new IOException("Limit: 16,777,216 region cells.");
        }
        // Litematica instantiates every saved entity while reading a file. Some
        // community schematics contain tens of thousands of dropped-item
        // snapshots, which can freeze the client before an in-memory cleanup is
        // possible. Build the preview from a temporary NBT copy with only those
        // entity lists removed. The source file and all block-entity data stay
        // untouched.
        Path previewFile=Files.createTempFile(file.getParent(),".frost-preview-",".litematic");
        LitematicaSchematic schematic;
        try{
            for(String name:regions.getKeys())regions.getCompoundOrEmpty(name).remove("Entities");
            net.minecraft.nbt.NbtIo.writeCompressed(root,previewFile);
            schematic=LitematicaSchematic.createFromFile(previewFile.getParent(),previewFile.getFileName().toString());
        }finally{
            Files.deleteIfExists(previewFile);
        }
        if (schematic == null) throw new IOException("Litematica could not read this file. Check its format/version.");
        // Schematics downloaded from build communities can contain huge lists
        // of dropped-item/entity snapshots. They are not part of a block build
        // and previewing them can create hundreds of thousands of client-side
        // entities. Strip only the in-memory preview copy; block entities and
        // the original .litematic file remain untouched.
        for(String regionName:new ArrayList<>(schematic.getAreaPositions().keySet())){
            var entities=schematic.getEntityListForRegion(regionName);
            if(entities!=null)entities.clear();
        }
        int minX=Integer.MAX_VALUE,minY=minX,minZ=minX,maxX=Integer.MIN_VALUE,maxY=maxX,maxZ=maxX;
        long volume=0;
        for (String name : schematic.getAreaPositions().keySet()) {
            var p=schematic.getSubRegionPosition(name); var s=schematic.getAreaSize(name);
            int x=RegionBounds.minimum(p.getX(),s.getX()),y=RegionBounds.minimum(p.getY(),s.getY()),z=RegionBounds.minimum(p.getZ(),s.getZ());
            int w=Math.abs(s.getX()),h=Math.abs(s.getY()),l=Math.abs(s.getZ());
            SchematicPlan.validateSize(w,h,l);
            volume+=(long)w*h*l;
            if(volume>16_777_216L) throw new IOException("Limit: 16,777,216 region cells.");
            minX=Math.min(minX,x);minY=Math.min(minY,y);minZ=Math.min(minZ,z);
            maxX=Math.max(maxX,RegionBounds.maximumExclusive(p.getX(),s.getX()));maxY=Math.max(maxY,RegionBounds.maximumExclusive(p.getY(),s.getY()));maxZ=Math.max(maxZ,RegionBounds.maximumExclusive(p.getZ(),s.getZ()));
        }
        if(volume==0) throw new IOException("Schematic has no regions.");
        SchematicPlan.validateSize(Math.subtractExact(maxX,minX),Math.subtractExact(maxY,minY),Math.subtractExact(maxZ,minZ));
        Map<BlockPos,SchematicPlan.Cell> cells=new LinkedHashMap<>();
        for(String name : new TreeSet<>(schematic.getAreaPositions().keySet())) {
            var p=schematic.getSubRegionPosition(name);var s=schematic.getAreaSize(name);
            var container=schematic.getSubRegionContainer(name);
            if(container==null) throw new IOException("Missing block data for region "+name);
            var offset=p.add(Math.min(0,s.getX()+1),Math.min(0,s.getY()+1),Math.min(0,s.getZ()+1)).subtract(new BlockPos(minX,minY,minZ));
            for(int y=0;y<Math.abs(s.getY());y++) for(int z=0;z<Math.abs(s.getZ());z++) for(int x=0;x<Math.abs(s.getX());x++) {
                var state=container.get(x,y,z);if(state.isAir())continue;
                var pos=offset.add(x,y,z);var prior=cells.putIfAbsent(pos,new SchematicPlan.Cell(pos,state));
                if(prior!=null&&!prior.state().equals(state))throw new IOException("Conflicting overlapping regions at "+pos.toShortString());
            }
        }
        if(cells.isEmpty())throw new IOException("Schematic contains no blocks.");
        var sorted=new ArrayList<>(cells.values());sorted.sort(Comparator.comparingInt(c->c.offset().getY()));
        var plan=new SchematicPlan(sorted,Math.subtractExact(maxX,minX),Math.subtractExact(maxY,minY),Math.subtractExact(maxZ,minZ));
        sources.put(plan,new Source(schematic,new BlockPos(minX,minY,minZ)));
        return plan;
    }
    public static boolean show(SchematicPlan plan,BlockPos origin) {
        clear();var source=sources.get(plan);if(source==null)return false;
        preview=SchematicPlacement.createFor(source.schematic(),origin.subtract(source.minimum()),"Frost · Base preview",true,true);
        DataManager.getSchematicPlacementManager().addSchematicPlacement(preview,false);
        return true;
    }
    public static void clear() {
        if(preview!=null)DataManager.getSchematicPlacementManager().removeSchematicPlacement(preview);
        preview=null;
    }
}
