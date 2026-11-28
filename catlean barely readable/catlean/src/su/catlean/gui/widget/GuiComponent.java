package su.catlean.gui.widget;

import java.lang.invoke.MethodHandles;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import org.jetbrains.annotations.NotNull;
import su.catlean.module.Module;

public abstract class GuiComponent {
   private static Module[] v;

   public GuiComponent() {
   }

   public abstract void W(@NotNull GuiGraphicsExtractor var1, long var2, float var4, float var5, float var6, float var7);

   public abstract boolean j(float var1, long var2, float var4, int var5);

   public static void l(Module[] var0) {
      v = var0;
   }

   public static Module[] e() {
      return v;
   }

   static {
      long i = xf.a(3976728799492601487L, -2941765089199748388L, MethodHandles.lookup().lookupClass()).a(78691457665346L) ^ 119345632592060L;
      if (xm.a<"m">(9123933327149519800L, i) == null) {
         xm.a<"m">(new Module[4], 9207750993625044486L, i);
      }
   }
}
