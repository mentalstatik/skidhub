package su.catlean.model;

import kotlin.jvm.functions.Function0;

public final class tg implements Runnable {
   final int I;
   final Function0 U;

   public tg(int var1, Function0 var2) {
      this.I = var1;
      this.U = var2;
   }

   @Override
   public final void run() {
      Thread.sleep(this.I);
      this.U.invoke();
   }
}
