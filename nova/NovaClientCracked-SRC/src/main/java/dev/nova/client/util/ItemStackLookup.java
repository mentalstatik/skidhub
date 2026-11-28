package dev.nova.client.util;

import dev.nova.client.config.NovaSettings;
import java.util.List;

public final class ItemStackLookup {
   private static final ItemStackLookup A;

   public static ItemStackLookup J() {
      return A;
   }

   public boolean H() {
      return NovaSettings.D();
   }

   public String C() {
      return NovaSettings.getFakeSkeletonSpawnerSourceId();
   }

   public void A(String var1) {
      String var2 = NovaSettings.I(var1);
   }

   public String D() {
      return NovaSettings.getFakeSkeletonSpawnerItemName();
   }

   public int B() {
      return NovaSettings.getFakeSkeletonSpawnerCount();
   }

   public boolean G() {
      return NovaSettings.recoveredHelper();
   }

   public List<String> E() {
      return List.of();
   }

   public boolean A() {
      return false;
   }

   public String I() {
      return "minecraft:air";
   }

   public String F() {
      return "minecraft:air";
   }

   static {
      ItemStackLookup var0 = new ItemStackLookup();
      A = var0;
   }
}
