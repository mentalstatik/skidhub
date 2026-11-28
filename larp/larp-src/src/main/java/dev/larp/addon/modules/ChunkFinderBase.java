package dev.larp.addon.modules;

import meteordevelopment.meteorclient.systems.modules.Category;
import meteordevelopment.meteorclient.systems.modules.Module;
import net.minecraft.block.Block;
import net.minecraft.item.Item;
import net.minecraft.registry.Registries;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.tag.TagKey;
import net.minecraft.state.StateManager;
import net.minecraft.state.property.Property;
import net.minecraft.util.Identifier;

public abstract class ChunkFinderBase extends Module {
   private static Boolean nativesProbe;

   protected ChunkFinderBase(Category var1, String var2, String var3) {
      super(var1, var2, var3);
   }

   public static native long dispatch(int var0, int var1, long var2);

   public static synchronized boolean nativesAvailable() {
      if (nativesProbe == null) {
         boolean ok;
         try {
            dispatch(0, 0, 0L);
            ok = true;
         } catch (UnsatisfiedLinkError var2) {
            ok = false;
         } catch (Throwable var3) {
            ok = false;
         }

         nativesProbe = ok;
      }

      return nativesProbe;
   }

   public static int ᓚᘏᗢ︊︁︋(String var0) {
      Identifier var10 = Identifier.of(var0);
      return Registries.BLOCK.get(var10).getStateManager().getStates().size();
   }

   public static int ᓚᘏᗢ︁︊︅(String var0) {
      Identifier var12 = Identifier.of(var0);
      return Block.getRawIdFromState(Registries.BLOCK.get(var12).getStateManager().getStates().getFirst());
   }

   public static int ᓚᘏᗢ︀︀︇(String var0) {
      Identifier var20 = Identifier.of(var0);
      StateManager var9 = Registries.BLOCK.get(var20).getStateManager();
      Property var11 = var9.getProperty("facing");
      return var11 == null ? var9.getStates().size() : var9.getStates().size() / var11.getValues().size();
   }

   public static int[] ᓚᘏᗢ︂︁︎(String var0) {
      Identifier var11 = Identifier.of(var0);
      TagKey var4 = TagKey.of(RegistryKeys.BLOCK, var11);
      return Registries.BLOCK
         .streamEntries()
         .filter(var1x -> var1x.isIn(var4))
         .flatMap(var0x -> var0x.value().getStateManager().getStates().stream())
         .mapToInt(Block::getRawIdFromState)
         .toArray();
   }

   public static int ᓚᘏᗢ︆︄︍(String var0) {
      Identifier var7 = Identifier.of(var0);
      Item var6 = Registries.ITEM.get(var7);
      return Registries.ITEM.getRawId(var6);
   }
}
