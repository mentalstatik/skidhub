package com.nexonclient.modules;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import com.nexonclient.gui.BlockListScreen;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.block.Block;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.registry.Registries;
import net.minecraft.util.Identifier;

public class BlockListSetting extends Setting<List<BlockListSetting.Target>> {
   public static final int DEFAULT_COLOR = -16711736;

   public BlockListSetting(String name, String description) {
      super(name, description, new ArrayList<>());
   }

   public List<BlockListSetting.Target> targets() {
      return this.getValue();
   }

   public int size() {
      return this.getValue().size();
   }

   public long enabledCount() {
      return this.getValue().stream().filter(t -> t.enabled.get()).count();
   }

   public boolean contains(Block block) {
      return this.find(block) != null;
   }

   public BlockListSetting.Target find(Block block) {
      for (BlockListSetting.Target t : this.getValue()) {
         if (t.block() == block) {
            return t;
         }
      }

      return null;
   }

   public boolean isActive(Block block) {
      BlockListSetting.Target t = this.find(block);
      return t != null && t.enabled.get();
   }

   public int colorFor(Block block) {
      BlockListSetting.Target t = this.find(block);
      return t == null ? -16711736 : t.color.get();
   }

   public BlockListSetting.Target add(Block block, boolean enabled, int color) {
      BlockListSetting.Target target = new BlockListSetting.Target(Registries.BLOCK.getId(block), block, enabled, color);
      this.getValue().add(target);
      return target;
   }

   public void clear() {
      this.getValue().clear();
   }

   @Override
   public void render(DrawContext context, int x, int y, double mouseX, double mouseY) {
      String text = this.size() + " blocks (" + this.enabledCount() + " on)  [edit]";
      context.drawText(MinecraftClient.getInstance().textRenderer, text, x, y, -2032641, false);
   }

   @Override
   public boolean mouseClicked(double mouseX, double mouseY, int button) {
      if (button == 0) {
         MinecraftClient mc = MinecraftClient.getInstance();
         mc.setScreen(new BlockListScreen(this, mc.currentScreen));
         return true;
      } else {
         return false;
      }
   }

   @Override
   public JsonElement toJson() {
      JsonArray array = new JsonArray();

      for (BlockListSetting.Target t : this.getValue()) {
         JsonObject o = new JsonObject();
         o.addProperty("id", t.id().toString());
         o.addProperty("enabled", t.enabled.get());
         o.addProperty("color", t.color.get());
         array.add(o);
      }

      return array;
   }

   @Override
   public void fromJson(JsonElement json) {
      if (json.isJsonArray()) {
         this.clear();

         for (JsonElement element : json.getAsJsonArray()) {
            if (element.isJsonObject() && element.getAsJsonObject().has("id")) {
               JsonObject o = element.getAsJsonObject();
               Identifier id = Identifier.tryParse(o.get("id").getAsString());
               if (id != null && Registries.BLOCK.containsId(id)) {
                  Block block = Registries.BLOCK.get(id);
                  if (block != null && this.find(block) == null) {
                     boolean enabled = !o.has("enabled") || o.get("enabled").getAsBoolean();
                     int color = o.has("color") ? o.get("color").getAsInt() : -16711736;
                     this.add(block, enabled, color);
                  }
               }
            }
         }
      }
   }

   public static final class Target {
      private final Identifier id;
      private final Block block;
      public final BooleanSetting enabled;
      public final ColorSetting color;

      public Target(Identifier id, Block block, boolean enabled, int color) {
         this.id = id;
         this.block = block;
         this.enabled = new BooleanSetting("", enabled);
         this.color = new ColorSetting("", color);
      }

      public Identifier id() {
         return this.id;
      }

      public Block block() {
         return this.block;
      }

      public JsonPrimitive asJsonId() {
         return new JsonPrimitive(this.id.toString());
      }
   }
}
