package dev.nova.client.overlay;

import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Properties;

public final class OverlayWindowState {
   private final Map<String, String> A;

   private OverlayWindowState(Map<String, String> var1) {
      LinkedHashMap var2 = new LinkedHashMap(var1);
      this.A = Collections.unmodifiableMap(var2);
   }

   public static OverlayWindowState A(Properties var0) {
      LinkedHashMap var1 = new LinkedHashMap();
      Iterator var2 = var0.stringPropertyNames().iterator();

      while (true) {
         boolean var3 = var2.hasNext();
         if (!var3) {
            return new OverlayWindowState(var1);
         }

         Object var5 = var2.next();
         String var7 = var0.getProperty((String)var5, "");
         Object var6 = var1.put((String)var5, var7);
      }
   }

   public Map<String, String> A() {
      return this.A;
   }

   @Override
   public boolean equals(Object var1) {
      return var1 instanceof OverlayWindowState && this.A.equals(((OverlayWindowState)var1).A);
   }

   @Override
   public int hashCode() {
      return this.A.hashCode();
   }
}
