package dev.sober.setting;

import com.google.gson.JsonElement;
import com.google.gson.JsonPrimitive;
import java.util.function.Predicate;
import net.minecraft.item.Item;
import net.minecraft.item.Items;
import net.minecraft.registry.Registries;
import net.minecraft.util.Identifier;

public class ItemSetting extends Setting<Item> {
   private final Predicate<Item> filter;

   public ItemSetting(String name, String description, Item defaultValue) {
      this(name, description, defaultValue, item -> true);
   }

   public ItemSetting(String name, String description, Item defaultValue, Predicate<Item> filter) {
      super(name, description, defaultValue);
      this.filter = filter;
   }

   public boolean accepts(Item item) {
      return this.filter.test(item);
   }

   public boolean setFromId(String text) {
      String id = text.trim().toLowerCase().replace(' ', '_');
      if (id.isEmpty()) {
         return false;
      }

      Identifier identifier = Identifier.tryParse(id.contains(":") ? id : "minecraft:" + id);
      if (identifier != null && Registries.ITEM.containsId(identifier)) {
         Item item = (Item)Registries.ITEM.get(identifier);
         if (item == Items.AIR && !id.endsWith("air")) {
            return false;
         }

         if (!this.filter.test(item)) {
            return false;
         }

         this.set(item);
         return true;
      } else {
         return false;
      }
   }

   protected Item validate(Item newValue) {
      return this.filter.test(newValue) ? newValue : null;
   }

   public String id() {
      return Registries.ITEM.getId(this.value).getPath();
   }

   @Override
   public String display() {
      return this.value.getName().getString();
   }

   @Override
   public JsonElement save() {
      return new JsonPrimitive(Registries.ITEM.getId(this.value).toString());
   }

   @Override
   public void load(JsonElement element) {
      if (element.isJsonPrimitive()) {
         Identifier id = Identifier.tryParse(element.getAsString());
         if (id != null && Registries.ITEM.containsId(id)) {
            Item item = (Item)Registries.ITEM.get(id);
            if (this.filter.test(item)) {
               this.value = item;
            }
         }
      }
   }
}
