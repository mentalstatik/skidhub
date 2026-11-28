package su.catlean;

import su.catlean.annotation.ExcludeCommon
import su.catlean.api.IPasteable
import su.catlean.event.bus.Flow
import su.catlean.event.events.client.InitEvent
import su.catlean.event.events.client.PostTitleScreenInitEvent
import su.catlean.gui.FirstLaunchScreen
@ExcludeCommon
public object CatLean : IPasteable {
   public open fun onInitializeClient() {
      val i: Long = a xor 73265733473129L;
      val j: Long = a xor 73265733473129L xor 130839468153914L;
      val k: Long = a xor 73265733473129L xor 50932502118993L;
      val k1: Long = i xor 61009254286890L;
      val l: Int = (int)((i xor 61009254286890L) ushr 48);
      val i1: Int = (int)(((i xor 61009254286890L) shl 16) ushr 32);
      val j1: Int = (int)((k1 shl 48) ushr 48);
      o0.F(this, k);
      yx.F(this, j);
      hp.h.w((char)l, i1, j1);
   }

   @Flow
   private fun W(event: InitEvent) {
      val i: Long = a xor 60490071899458L xor 138203564850057L;
      val j: Long = a xor 60490071899458L xor 116121274712312L;
      PreLaunch.INSTANCE.c();
      l5.R(this, j);
      t9.a.x(i);
   }

   @Flow
   private fun s(event: PostTitleScreenInitEvent) {
      val i: Long = a xor 57345816925957L;
      val j: Long = a xor 57345816925957L xor 86947603127945L;
      val k: Long = a xor 57345816925957L xor 46362641176393L;

      try {
         if (ys.L()) {
            lz.B(j).gui.setScreen(new FirstLaunchScreen(k));
         }
      } catch (numberformatexception: NumberFormatException) {
         throw xm.a<"m">(numberformatexception, -8374438410551777857L, i);
      }
   }

   @JvmStatic
   fun a(var0: NumberFormatException): NumberFormatException {
      return var0;
   }
}
