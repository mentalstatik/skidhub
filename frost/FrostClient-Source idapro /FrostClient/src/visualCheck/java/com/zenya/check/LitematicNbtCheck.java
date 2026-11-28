package com.zenya.check;

import net.minecraft.nbt.NbtCompound;
import net.minecraft.nbt.NbtIo;
import net.minecraft.nbt.NbtSizeTracker;
import java.nio.file.Path;
import java.nio.file.Files;

/** Prints only the structural keys and entity-list sizes of a litematic. */
public final class LitematicNbtCheck {
    public static void main(String[] args) throws Exception {
        if (args.length != 1) throw new IllegalArgumentException("path required");
        NbtCompound root=NbtIo.readCompressed(Path.of(args[0]),NbtSizeTracker.of(64L*1024*1024));
        System.out.println("root="+root.getKeys());
        NbtCompound regions=root.getCompoundOrEmpty("Regions");
        for(String name:regions.getKeys()){
            NbtCompound region=regions.getCompoundOrEmpty(name);
            System.out.println("region="+name+" keys="+region.getKeys());
            for(String key:new String[]{"Entities","entities","TileEntities","BlockEntities","block_entities"})
                System.out.println("  "+key+"="+region.getListOrEmpty(key).size());
        }
        Path copy=Files.createTempFile("frost-nbt-check-",".litematic");
        for(String name:regions.getKeys())regions.getCompoundOrEmpty(name).remove("Entities");
        NbtIo.writeCompressed(root,copy);
        NbtCompound written=NbtIo.readCompressed(copy,NbtSizeTracker.of(64L*1024*1024));
        for(String name:written.getCompoundOrEmpty("Regions").getKeys())
            System.out.println("written Entities="+written.getCompoundOrEmpty("Regions")
                    .getCompoundOrEmpty(name).getListOrEmpty("Entities").size());
        Files.deleteIfExists(copy);
    }
}
