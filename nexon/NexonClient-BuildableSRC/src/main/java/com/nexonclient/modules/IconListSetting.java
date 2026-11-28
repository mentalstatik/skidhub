package com.nexonclient.modules;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.nexonclient.gui.IconListScreen;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.item.Item;

public class IconListSetting extends Setting<List<IconListSetting.Entry>> {
   private final Map<String, IconListSetting.Entry> byKey = new LinkedHashMap<>();

   public IconListSetting(String name, String description) {
      super(name, description, new ArrayList<>());
   }

   public IconListSetting.Entry add(String key, String label, Item icon, boolean enabled, int color) {
      IconListSetting.Entry entry = new IconListSetting.Entry(key, label, icon, enabled, color);
      this.getValue().add(entry);
      this.byKey.put(key, entry);
      return entry;
   }

   public List<IconListSetting.Entry> entries() {
      return this.getValue();
   }

   public IconListSetting.Entry get(String key) {
      return this.byKey.get(key);
   }

   public boolean isEnabled(String key) {
      IconListSetting.Entry e = this.byKey.get(key);
      return e != null && e.enabled.get();
   }

   public int color(String key) {
      IconListSetting.Entry e = this.byKey.get(key);
      return e == null ? -1 : e.color.get();
   }

   public int size() {
      return this.getValue().size();
   }

   public long enabledCount() {
      return this.getValue().stream().filter(e -> e.enabled.get()).count();
   }

   @Override
   public void render(DrawContext context, int x, int y, double mouseX, double mouseY) {
      String text = this.size() + " entries (" + this.enabledCount() + " on)  [edit]";
      context.drawText(MinecraftClient.getInstance().textRenderer, text, x, y, -2032641, false);
   }

   @Override
   public boolean mouseClicked(double mouseX, double mouseY, int button) {
      if (button == 0) {
         MinecraftClient mc = MinecraftClient.getInstance();
         mc.setScreen(new IconListScreen(this, mc.currentScreen));
         return true;
      } else {
         return false;
      }
   }

   @Override
   public JsonElement toJson() {
      JsonArray array = new JsonArray();

      for (IconListSetting.Entry e : this.getValue()) {
         JsonObject o = new JsonObject();
         o.addProperty("key", e.key());
         o.addProperty("enabled", e.enabled.get());
         o.addProperty("color", e.color.get());
         array.add(o);
      }

      return array;
   }

   @Override
   public void fromJson(JsonElement json) {
      if (json.isJsonArray()) {
         for (JsonElement element : json.getAsJsonArray()) {
            if (element.isJsonObject()) {
               JsonObject o = element.getAsJsonObject();
               IconListSetting.Entry entry = this.byKey.get(o.get("key").getAsString());
               if (entry != null) {
                  if (o.has("enabled")) {
                     entry.enabled.setValue(o.get("enabled").getAsBoolean());
                  }

                  if (o.has("color")) {
                     entry.color.setValue(o.get("color").getAsInt());
                  }
               }
            }
         }
      }
   }

   public static final class Entry {
      private final String key;
      private final String label;
      private final Item icon;
      public final BooleanSetting enabled;
      public final ColorSetting color;

      public Entry(String key, String label, Item icon, boolean enabled, int color) {
         this.key = key;
         this.label = label;
         this.icon = icon;
         this.enabled = new BooleanSetting(label, enabled);
         this.color = new ColorSetting(label, color);
      }

      public String key() {
         return this.key;
      }

      public String label() {
         return this.label;
      }

      public Item icon() {
         return this.icon;
      }
   }
}
