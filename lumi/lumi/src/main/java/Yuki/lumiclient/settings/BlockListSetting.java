package Yuki.lumiclient.settings;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import net.minecraft.block.Blocks;
import net.minecraft.block.Block;
import net.minecraft.util.Identifier;
import net.minecraft.registry.Registries;

@SuppressWarnings({"unchecked", "rawtypes"})
public class BlockListSetting extends Setting<List> {
   public static final int DEFAULT_COLOR = -16711736;
   private final Set<Identifier> ids = new HashSet();

   public BlockListSetting(String name, String description) {
      super(name, description, new ArrayList());
   }

   @SuppressWarnings("unchecked")
   public List<Target> targets() {
      return (List<Target>)(List<?>)this.value;
   }

   @SuppressWarnings("unchecked")
   public int size() {
      return ((List<Target>)(List<?>)this.value).size();
   }

   @SuppressWarnings("unchecked")
   public long enabledCount() {
      return ((List<Target>)(List<?>)this.value).stream().filter((t) -> (Boolean)t.enabled.get()).count();
   }

   public boolean contains(Identifier id) {
      return this.ids.contains(id);
   }

   @SuppressWarnings("unchecked")
   public Target find(Block block) {
      if (block == null) {
         return null;
      } else {
         Identifier id = Registries.BLOCK.getId(block);
         if (id != null && this.ids.contains(id)) {
            for(Target t : (List<Target>)(List<?>)this.value) {
               if (t.id().equals(id)) {
                  return t;
               }
            }

            return null;
         } else {
            return null;
         }
      }
   }

   public boolean isActive(Block block) {
      Target t = this.find(block);
      return t != null && (Boolean)t.enabled.get();
   }

   public Target add(Block block, boolean enabled, int color) {
      if (block != null && block != Blocks.AIR) {
         Identifier id = Registries.BLOCK.getId(block);
         if (id != null && !this.ids.contains(id)) {
            Target target = new Target(id, block, enabled, color);
            ((List)this.value).add(target);
            this.ids.add(id);
            return target;
         } else {
            return null;
         }
      } else {
         return null;
      }
   }

   public void remove(Target target) {
      if (((List)this.value).remove(target)) {
         this.ids.remove(target.id());
      }

   }

   public void clear() {
      ((List)this.value).clear();
      this.ids.clear();
   }

   public List<Block> searchRegistry(String rawQuery, int limit) {
      String q = rawQuery == null ? "" : rawQuery.trim().toLowerCase(Locale.ROOT);
      List<Block> out = new ArrayList();
      if (!q.isEmpty() && limit > 0) {
         for(Block block : Registries.BLOCK) {
            if (block != Blocks.AIR && block != Blocks.CAVE_AIR && block != Blocks.VOID_AIR) {
               Identifier id = Registries.BLOCK.getId(block);
               if (id != null && !this.ids.contains(id)) {
                  String path = id.getPath().toLowerCase(Locale.ROOT);
                  String ns = id.getNamespace().toLowerCase(Locale.ROOT);
                  String name = displayName(block).toLowerCase(Locale.ROOT);
                  if (path.contains(q) || ns.contains(q) || name.contains(q)) {
                     out.add(block);
                     if (out.size() >= limit) {
                        break;
                     }
                  }
               }
            }
         }

         return out;
      } else {
         return out;
      }
   }

   public static String displayName(Block block) {
      try {
         return block.getName().getString();
      } catch (Throwable var3) {
         Identifier id = Registries.BLOCK.getId(block);
         return id != null ? id.getPath() : "block";
      }
   }

   public void seedDefaults() {
      this.clear();
      this.add(Blocks.DIAMOND_ORE, true, -16711736);
      this.add(Blocks.DEEPSLATE_DIAMOND_ORE, true, -16711736);
      this.add(Blocks.EMERALD_ORE, false, -16711868);
      this.add(Blocks.DEEPSLATE_EMERALD_ORE, false, -16711868);
      this.add(Blocks.ANCIENT_DEBRIS, true, -39356);
      this.add(Blocks.NETHER_GOLD_ORE, false, -10496);
      this.add(Blocks.GOLD_ORE, false, -10496);
      this.add(Blocks.DEEPSLATE_GOLD_ORE, false, -10496);
      this.add(Blocks.IRON_ORE, false, -3618616);
      this.add(Blocks.DEEPSLATE_IRON_ORE, false, -3618616);
      this.add(Blocks.COAL_ORE, false, -12303292);
      this.add(Blocks.DEEPSLATE_COAL_ORE, false, -12303292);
      this.add(Blocks.COPPER_ORE, false, -4689101);
      this.add(Blocks.DEEPSLATE_COPPER_ORE, false, -4689101);
      this.add(Blocks.LAPIS_ORE, false, -12490271);
      this.add(Blocks.DEEPSLATE_LAPIS_ORE, false, -12490271);
      this.add(Blocks.REDSTONE_ORE, false, -65536);
      this.add(Blocks.DEEPSLATE_REDSTONE_ORE, false, -65536);
      this.add(Blocks.SPAWNER, false, -7846657);
      this.add(Blocks.END_PORTAL_FRAME, false, -12255250);
      this.add(Blocks.CHEST, false, -22016);
   }

   public JsonElement toJson() {
      JsonArray arr = new JsonArray();

      @SuppressWarnings("unchecked")
      List<Target> targets = (List<Target>)(List<?>)this.value;
      for(Target t : targets) {
         JsonObject o = new JsonObject();
         o.addProperty("id", t.id().toString());
         o.addProperty("enabled", (Boolean)t.enabled.get());
         o.addProperty("color", (Number)t.color.get());
         arr.add(o);
      }

      return arr;
   }

   public void fromJson(JsonElement element) {
      if (element != null && element.isJsonArray()) {
         this.clear();
         Iterator var2 = element.getAsJsonArray().iterator();

         while(true) {
            JsonObject o;
            Identifier id;
            while(true) {
               if (!var2.hasNext()) {
                  return;
               }

               JsonElement el = (JsonElement)var2.next();
               if (el.isJsonObject()) {
                  o = el.getAsJsonObject();
                  if (o.has("id")) {
                     try {
                        id = Identifier.of(o.get("id").getAsString());
                        break;
                     } catch (Exception var8) {
                     }
                  }
               }
            }

            Block block = (Block)Registries.BLOCK.get(id);
            if (block != null && block != Blocks.AIR) {
               boolean en = !o.has("enabled") || o.get("enabled").getAsBoolean();
               int color = o.has("color") ? o.get("color").getAsInt() : -16711736;
               this.add(block, en, color);
            }
         }
      }
   }

   public static final class Target {
      private final Identifier id;
      private final Block block;
      public final BooleanSetting enabled;
      public final ColorSetting color;

      Target(Identifier id, Block block, boolean enabled, int color) {
         this.id = id;
         this.block = block;
         this.enabled = new BooleanSetting("Enabled", "Highlight this block", enabled);
         this.color = new ColorSetting(BlockListSetting.displayName(block), "Highlight color", color);
      }

      public Identifier id() {
         return this.id;
      }

      public Block block() {
         return this.block;
      }

      public String label() {
         return this.color.getName();
      }
   }
}
