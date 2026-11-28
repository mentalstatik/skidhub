package dev.larp.addon.scan;

import dev.larp.addon.util.IntList;
import java.util.IdentityHashMap;
import java.util.Map;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.entity.BeehiveBlockEntity;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.EntityType;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.ChunkSectionPos;
import net.minecraft.world.Heightmap;
import net.minecraft.world.LightType;
import net.minecraft.world.Heightmap.Type;
import net.minecraft.world.biome.Biome;
import net.minecraft.world.chunk.ChunkNibbleArray;
import net.minecraft.world.chunk.ChunkSection;
import net.minecraft.world.chunk.WorldChunk;
import net.minecraft.world.chunk.light.ChunkLightingView;

public final class ChunkCapture {
   public String[] states;
   public String[] entities;
   public final String[] biomes;
   private final Map<Object, Integer> biomeIds;

   public ChunkCapture(ClientWorld var1) {
      IdentityHashMap var3 = new IdentityHashMap();
      this.biomeIds = var3;
      Registry<Biome> var8 = var1.getRegistryManager().getOrThrow(RegistryKeys.BIOME);
      String[] var15 = new String[var8.size()];
      this.biomes = var15;
      var8.streamEntries().forEach(var2x -> {
         Biome var18 = (Biome)var2x.value();
         int var8x = var8.getRawId(var18);
         this.biomeIds.put(var2x.value(), var8x);
         String var28 = var2x.registryKey().getValue().toString();
         StringBuilder var12 = new StringBuilder(var28);
         var2x.streamTags().forEach(var1x -> var12.append(';').append(var1x.id()));
         String[] var10000 = this.biomes;
         String var30 = var12.toString();
         var10000[var8x] = var30;
      });
   }

   public void prepare() {
      String[] var37 = new String[Block.STATE_IDS.size()];
      this.states = var37;

      for (BlockState var15 : Block.STATE_IDS) {
         Block var66 = var15.getBlock();
         String var57 = Registries.BLOCK.getId(var66).toString();
         StringBuilder var16 = new StringBuilder(var57);
         StringBuilder var18 = var16.append(';');
         String var55;
         if (var15.isAir()) {
            var55 = "air=true";
         } else {
            var55 = "air=false";
         }

         var18.append(var55);
         var15.getEntries().forEach((var1x, var2) -> var16.append(';').append(var1x.getName()).append('=').append(var2));
         var15.streamTags().forEach(var1x -> var16.append(';').append(var1x.id()));
         this.states[Block.getRawIdFromState(var15)] = var16.toString();
      }

      String[] var52 = new String[Registries.ENTITY_TYPE.size()];
      this.entities = var52;

      for (EntityType var33 : Registries.ENTITY_TYPE) {
         this.entities[Registries.ENTITY_TYPE.getRawId(var33)] = Registries.ENTITY_TYPE.getId(var33).toString();
      }
   }

   public ChunkSnapshot capture(ClientWorld var1, WorldChunk var2) {
      ChunkSection[] var27 = var2.getSectionArray();
      ChunkSection[] var30 = new ChunkSection[var27.length];
      int[][] var33 = new int[var27.length][64];
      byte[][] var36 = new byte[var27.length][];
      int var39 = var2.getPos().x;
      int var42 = var2.getPos().z;
      int var44 = var2.getBottomSectionCoord();
      ChunkLightingView var48 = var1.getChunkManager().getLightingProvider().get(LightType.BLOCK);

      for (int var21 = 0; var21 < var27.length; var21++) {
         if (var27[var21] != null) {
            var30[var21] = var27[var21].copy();

            for (int var161 = 0; var161 < 4; var161++) {
               for (int var164 = 0; var164 < 4; var164++) {
                  for (int var166 = 0; var166 < 4; var166++) {
                     var33[var21][var161 * 16 + var164 * 4 + var166] = this.biomeIds.getOrDefault(var30[var21].getBiome(var166, var161, var164).value(), -1);
                  }
               }
            }
         }

         ChunkNibbleArray var85 = var48.getLightSection(ChunkSectionPos.from(var39, var44 + var21, var42));
         if (var85 != null) {
            var36[var21] = (byte[])var85.asByteArray().clone();
         }
      }

      int[] var52 = new int[256];
      Heightmap var54 = var2.getHeightmap(Type.MOTION_BLOCKING);

      for (int var23 = 0; var23 < 16; var23++) {
         for (int var24 = 0; var24 < 16; var24++) {
            var52[var23 * 16 + var24] = var54.get(var24, var23);
         }
      }

      IntList var60 = new IntList();

      for (BlockEntity var70 : var2.getBlockEntities().values()) {
         BlockPos var124 = var70.getPos();
         var60.add(Block.getRawIdFromState(var2.getBlockState(var124)));
         int var105;
         if (var70 instanceof BeehiveBlockEntity) {
            var105 = ((BeehiveBlockEntity)var70).getBeeCount();
         } else {
            var105 = -1;
         }

         var60.add(var105);
      }

      int[] var159 = var60.array();
      return new ChunkSnapshot(var39, var42, var44, var30, var52, var159, var33, var36);
   }
}
