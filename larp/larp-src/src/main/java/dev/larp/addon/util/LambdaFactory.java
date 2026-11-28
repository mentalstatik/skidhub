package dev.larp.addon.util;

import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import meteordevelopment.orbit.listeners.LambdaListener.Factory;

public class LambdaFactory implements Factory {
   public LambdaFactory() {
   }

   @Override
   public Lookup create(Method var1, Class<?> var2) throws InvocationTargetException, IllegalAccessException {
      Object[] var10 = new Object[]{var2, null};
      Lookup var12 = MethodHandles.lookup();
      var10[1] = var12;
      return (Lookup)var1.invoke(null, var10);
   }
}
