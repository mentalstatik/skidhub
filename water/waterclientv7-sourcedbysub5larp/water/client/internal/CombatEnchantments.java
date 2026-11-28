package water.client.internal;

import it.unimi.dsi.fastutil.objects.Object2IntArrayMap;
import it.unimi.dsi.fastutil.objects.Object2IntMap;
import it.unimi.dsi.fastutil.objects.Object2IntMap.Entry;
import java.util.Set;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.ItemEnchantmentsComponent;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.entry.RegistryEntry;

public class CombatEnchantments {
  public static boolean canEnchantmentEntries(ItemStack itemStack, RegistryKey<?> key) {
    CombatText.ensureInitialized();
    if (itemStack.isEmpty()) {
      return false;
    }
    Object2IntArrayMap object2IntArrayMap = new Object2IntArrayMap();
    getEnchantmentEntries(itemStack, object2IntArrayMap);
    RegistryKey key2 = key;
    Object2IntMap object2IntMap = object2IntArrayMap;
    return matchesKey(object2IntMap, key2);
  }

  private static boolean matchesKey(Object2IntMap object2IntMap, RegistryKey key) {
    CombatText.ensureInitialized();
    for (Object value : object2IntMap.keySet()) {
      if (((RegistryEntry) value).matchesKey(key)) {
        return true;
      }
    }
    return false;
  }

  public static void getEnchantmentEntries(ItemStack itemStack, Object2IntMap object2IntMap) {
    CombatText.ensureInitialized();
    object2IntMap.clear();
    if (!itemStack.isEmpty()) {
      Set set;
      if (itemStack.getItem() == Items.ENCHANTED_BOOK) {
        ItemEnchantmentsComponent itemEnchantmentsComponent =
            itemStack.get(DataComponentTypes.STORED_ENCHANTMENTS);
        set =
            itemEnchantmentsComponent == null
                ? Set.of()
                : itemEnchantmentsComponent.getEnchantmentEntries();
      } else {
        set = itemStack.getEnchantments().getEnchantmentEntries();
      }
      for (Object value : set) {
        object2IntMap.put(((Entry) value).getKey(), ((Entry) value).getIntValue());
      }
    }
  }
}
