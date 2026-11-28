package su.catlean.world;

import java.lang.invoke.MethodHandles;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.ai.attributes.AttributeModifier.Operation;

// [body not decompilable by Vineflower — bytecode: raw/bytecode/kc.txt]
public final class kc {
   public static final int[] M;
   public static final int[] o;
   private static String d;

   static {
      long i = xf.a(4197894526238460554L, 1936988830999392769L, MethodHandles.lookup().lookupClass()).a(193331950689546L) ^ 17763615165594L;
      int[] aint = new int[EquipmentSlot.values().length];
      xm.a<"m">(null, -6912774471772456707L, i);

      try {
         aint[EquipmentSlot.HEAD.ordinal()] = 1;
      } catch (NoSuchFieldError nosuchfielderror6) {
      }

      try {
         aint[EquipmentSlot.BODY.ordinal()] = 2;
      } catch (NoSuchFieldError nosuchfielderror5) {
      }

      try {
         aint[EquipmentSlot.LEGS.ordinal()] = 3;
      } catch (NoSuchFieldError nosuchfielderror4) {
      }

      try {
         aint[EquipmentSlot.FEET.ordinal()] = 4;
      } catch (NoSuchFieldError nosuchfielderror3) {
      }

      M = aint;
      aint = new int[Operation.values().length];

      try {
         aint[Operation.ADD_VALUE.ordinal()] = 1;
      } catch (NoSuchFieldError nosuchfielderror2) {
      }

      try {
         aint[Operation.ADD_MULTIPLIED_BASE.ordinal()] = 2;
      } catch (NoSuchFieldError nosuchfielderror1) {
      }

      try {
         aint[Operation.ADD_MULTIPLIED_TOTAL.ordinal()] = 3;
      } catch (NoSuchFieldError nosuchfielderror) {
      }

      o = aint;
   }

   public static void T(String var0) {
      d = var0;
   }

   public static String c() {
      return d;
   }
}
