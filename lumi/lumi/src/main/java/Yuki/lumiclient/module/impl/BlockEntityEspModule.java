package Yuki.lumiclient.module.impl;

import Yuki.lumiclient.module.Category;
import Yuki.lumiclient.module.Module;
import Yuki.lumiclient.settings.BooleanSetting;
import Yuki.lumiclient.settings.ColorSetting;
import Yuki.lumiclient.settings.IconListSetting;
import Yuki.lumiclient.settings.ModeSetting;
import Yuki.lumiclient.settings.SliderSetting;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import net.minecraft.item.Item;
import net.minecraft.item.Items;
import net.minecraft.block.Block;
import net.minecraft.util.math.BlockPos;
import net.minecraft.block.BlockEntityProvider;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.block.entity.BlockEntityType;
import net.minecraft.block.BlockState;
import net.minecraft.world.chunk.WorldChunk;
import net.minecraft.world.chunk.ChunkSection;
import net.minecraft.util.Identifier;
import net.minecraft.client.MinecraftClient;
import net.minecraft.block.AbstractBlock;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.registry.Registries;

public class BlockEntityEspModule extends Module {
   private static final String OTHER = "other";
   private static final int MAX_ENTRIES = 8192;
   public final IconListSetting blockEntities = new IconListSetting("Block Entities", "Which block-entity types to highlight");
   public final ModeSetting mode = new ModeSetting("Mode", "Box style — hollow outline or translucent fill", "Full", new String[]{"Full", "Outline"});
   public final SliderSetting range = new SliderSetting("Range", "Max distance a block entity is highlighted", (double)128.0F, (double)16.0F, (double)512.0F, (double)8.0F);
   public final SliderSetting highlightAlpha = new SliderSetting("Highlight Alpha", "Box opacity (0-255)", (double)180.0F, (double)0.0F, (double)255.0F, (double)1.0F);
   public final BooleanSetting tracers = new BooleanSetting("Tracers", "Draw lines from the crosshair to each block entity", false);
   public final BooleanSetting showGhosts = new BooleanSetting("Show Ghosts", "Keep entries the server sent but that are gone client-side", true);
   public final ColorSetting ghostTint = new ColorSetting("Ghost Tint", "Color blended into ghost entries", -922791856);
   public final BooleanSetting chunkPackets = new BooleanSetting("Chunk Packets", "Read block entities from chunk-data packets", true);
   public final BooleanSetting beUpdatePackets = new BooleanSetting("BE Update Packets", "Read block entities from block-entity update packets", true);
   public final BooleanSetting worldRescan = new BooleanSetting("World Rescan", "Also snapshot already-loaded chunks when enabled", true);
   private final Map<String, String> aliases = new HashMap();
   private final Map<Long, Cached> cache = new ConcurrentHashMap();

   public BlockEntityEspModule() {
      super("Block Entity Debug", "Highlights block entities from raw packets", Category.RENDER);
      ColorSetting var10000 = this.ghostTint;
      BooleanSetting var10001 = this.showGhosts;
      Objects.requireNonNull(var10001);
      Objects.requireNonNull(var10001);
      var10000.visibleWhen(var10001::get);
      this.type("minecraft:chest", "Chest", Items.CHEST, -22016, true);
      this.type("minecraft:trapped_chest", "Trapped Chest", Items.TRAPPED_CHEST, -65536, true);
      this.type("minecraft:ender_chest", "Ender Chest", Items.ENDER_CHEST, -8912641, true);
      this.type("minecraft:shulker_box", "Shulker Box", Items.SHULKER_BOX, -47873, true);
      this.type("minecraft:barrel", "Barrel", Items.BARREL, -7842560, true);
      this.type("minecraft:mob_spawner", "Spawner", Items.SPAWNER, -16711936, true);
      this.type("minecraft:hopper", "Hopper", Items.HOPPER, -7829368, false);
      this.type("minecraft:furnace", "Furnace", Items.FURNACE, -7566196, false);
      this.alias("minecraft:blast_furnace", "minecraft:furnace");
      this.alias("minecraft:smoker", "minecraft:furnace");
      this.type("minecraft:dispenser", "Dispenser", Items.DISPENSER, -10066330, false);
      this.alias("minecraft:dropper", "minecraft:dispenser");
      this.type("minecraft:brewing_stand", "Brewing Stand", Items.BREWING_STAND, -3372801, false);
      this.type("minecraft:beehive", "Beehive", Items.BEEHIVE, -13312, false);
      this.type("minecraft:enchanting_table", "Enchanting Table", Items.ENCHANTING_TABLE, -7864065, false);
      this.type("minecraft:sign", "Sign", Items.OAK_SIGN, -3355444, false);
      this.alias("minecraft:hanging_sign", "minecraft:sign");
      this.type("minecraft:bed", "Bed", Items.RED_BED, -30584, false);
      this.type("minecraft:skull", "Skull", Items.SKELETON_SKULL, -2236963, false);
      this.type("minecraft:banner", "Banner", Items.WHITE_BANNER, -1118482, false);
      this.type("minecraft:crafter", "Crafter", Items.CRAFTER, -12276993, false);
      this.type("minecraft:vault", "Vault", Items.VAULT, -10496, false);
      this.type("minecraft:trial_spawner", "Trial Spawner", Items.TRIAL_SPAWNER, -16711766, false);
      this.type("other", "Other", Items.BEDROCK, -5592406, true);
   }

   private void type(String id, String label, Item icon, int color, boolean on) {
      this.blockEntities.add(id, label, icon, on, color);
   }

   private void alias(String from, String to) {
      this.aliases.put(from, to);
   }

   private String canonicalKey(String typeId) {
      if (this.blockEntities.get(typeId) != null) {
         return typeId;
      } else {
         String aliased = (String)this.aliases.get(typeId);
         if (aliased != null) {
            return aliased;
         } else {
            int slash = typeId.indexOf(58);
            if (slash >= 0) {
               String path = typeId.substring(slash + 1);
               String full = "minecraft:" + path;
               if (this.blockEntities.get(full) != null) {
                  return full;
               }

               if (this.aliases.containsKey(full)) {
                  return (String)this.aliases.get(full);
               }
            }

            return "other";
         }
      }
   }

   public boolean chunkPacketsEnabled() {
      return (Boolean)this.chunkPackets.get();
   }

   public boolean beUpdatePacketsEnabled() {
      return (Boolean)this.beUpdatePackets.get();
   }

   public void record(BlockPos pos, BlockEntityType<?> type) {
      if (pos != null && type != null) {
         Identifier id = Registries.BLOCK_ENTITY_TYPE.getId(type);
         String key = this.canonicalKey(id != null ? id.toString() : String.valueOf(type));
         this.cache.put(pos.asLong(), new Cached(pos.toImmutable(), key, System.currentTimeMillis()));
         if (this.cache.size() > 8192) {
            this.pruneOldest();
         }
      }

   }

   private void pruneOldest() {
      long oldestTime = Long.MAX_VALUE;
      Long oldestKey = null;

      for(Map.Entry<Long, Cached> e : this.cache.entrySet()) {
         if (((Cached)e.getValue()).lastSeenMs() < oldestTime) {
            oldestTime = ((Cached)e.getValue()).lastSeenMs();
            oldestKey = (Long)e.getKey();
         }
      }

      if (oldestKey != null) {
         this.cache.remove(oldestKey);
      }

   }

   public Collection<Cached> entries() {
      return this.cache.values();
   }

   public void clear() {
      this.cache.clear();
   }

   public int cachedCount() {
      return this.cache.size();
   }

   protected void onEnable() {
      this.cache.clear();
      if ((Boolean)this.worldRescan.get()) {
         this.rescanLoadedChunks();
      }

   }

   protected void onDisable() {
      this.cache.clear();
   }

   public void onTick() {
      MinecraftClient mc = MinecraftClient.getInstance();
      ClientPlayerEntity player = mc.player;
      if (mc.world != null && player != null) {
         double r = (Double)this.range.get();
         double maxSq = r * r;
         double px = player.getX();
         double py = player.getY();
         double pz = player.getZ();
         this.cache.values().removeIf((c) -> {
            BlockPos p = c.pos();
            double dx = (double)p.getX() + (double)0.5F - px;
            double dy = (double)p.getY() + (double)0.5F - py;
            double dz = (double)p.getZ() + (double)0.5F - pz;
            return dx * dx + dy * dy + dz * dz > maxSq;
         });
      }

   }

   private void rescanLoadedChunks() {
      MinecraftClient mc = MinecraftClient.getInstance();
      ClientWorld level = mc.world;
      ClientPlayerEntity player = mc.player;
      if (level != null && player != null) {
         int radius = Math.min(32, (int)Math.ceil((Double)this.range.get() / (double)16.0F) + 2);
         int pcx = player.getChunkPos().x;
         int pcz = player.getChunkPos().z;
         BlockPos.Mutable p = new BlockPos.Mutable();

         for(int cx = pcx - radius; cx <= pcx + radius; ++cx) {
            for(int cz = pcz - radius; cz <= pcz + radius; ++cz) {
               if (level.getChunkManager().isChunkLoaded(cx, cz)) {
                  WorldChunk chunk = level.getChunk(cx, cz);
                  ChunkSection[] sections = chunk.getSectionArray();
                  int minSectionY = chunk.getBottomSectionCoord();
                  int baseX = chunk.getPos().getStartX();
                  int baseZ = chunk.getPos().getStartZ();

                  for(int s = 0; s < sections.length; ++s) {
                     ChunkSection section = sections[s];
                     if (!section.isEmpty() && section.hasAny(AbstractBlock.AbstractBlockState::hasBlockEntity)) {
                        int baseY = minSectionY + s << 4;

                        for(int y = 0; y < 16; ++y) {
                           for(int z = 0; z < 16; ++z) {
                              for(int x = 0; x < 16; ++x) {
                                 BlockState state = section.getBlockState(x, y, z);
                                 if (state.hasBlockEntity()) {
                                    Block var23 = state.getBlock();
                                    if (var23 instanceof BlockEntityProvider) {
                                       BlockEntityProvider eb = (BlockEntityProvider)var23;
                                       p.set(baseX + x, baseY + y, baseZ + z);

                                       try {
                                          BlockEntity be = eb.createBlockEntity(p.toImmutable(), state);
                                          if (be != null) {
                                             this.record(p, be.getType());
                                          }
                                       } catch (Exception var25) {
                                       }
                                    }
                                 }
                              }
                           }
                        }
                     }
                  }
               }
            }
         }
      }

   }

   public static record Cached(BlockPos pos, String typeKey, long lastSeenMs) {
   }
}
