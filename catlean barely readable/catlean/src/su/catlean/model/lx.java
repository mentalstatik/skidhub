package su.catlean.model;

import it.unimi.dsi.fastutil.longs.Long2ByteOpenHashMap;
import java.lang.invoke.MethodHandles;

public final class lx extends ThreadLocal {
   private static final long a = xf.a(-1030876504027631823L, -2487502418807864962L, MethodHandles.lookup().lookupClass()).a(203577793276433L);

   lx() {
   }

   protected iz I(long var1) {
      var1 = a ^ var1;
      long i = var1 ^ 100990072351671L;
      return new iz(new Long2ByteOpenHashMap(), qh.K().get(), i);
   }

   @Override
   public Object initialValue() {
      long i = a ^ 117676362330922L;
      long j = i ^ 58175326919193L;
      return this.I(j);
   }
}
