package su.catlean.event.bus;

import java.lang.invoke.LambdaMetafactory;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.reflect.Method;
import java.util.function.Consumer;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

public final class Branch {
   @NotNull
   private final Class<?> eventTarget;
   private final byte priority;
   @NotNull
   private Consumer<Object> consumer;
   private Method privateLookupInMethod;

   public Branch(@NotNull Class<?> var1, @NotNull Object var2, @NotNull Method var3) {
      Intrinsics.checkNotNullParameter(var1, "klass");
      Intrinsics.checkNotNullParameter(var2, "obj");
      Intrinsics.checkNotNullParameter(var3, "method");
      super();
      Class oclass = var3.getParameters()[0].getType();
      Intrinsics.checkNotNullExpressionValue(oclass, "getType(...)");
      this.eventTarget = oclass;
      this.priority = var3.getAnnotation(Flow.class).priority();
      Class[] aclass = new Class[]{Class.class, Lookup.class};
      this.privateLookupInMethod = MethodHandles.class.getDeclaredMethod("privateLookupIn", aclass);
      Method method = this.privateLookupInMethod;
      Object[] aobject = new Object[]{var1, MethodHandles.lookup()};
      Object object = method.invoke(null, aobject);
      Intrinsics.checkNotNull(object, "null cannot be cast to non-null type java.lang.invoke.MethodHandles.Lookup");
      Lookup lookup = (Lookup)object;
      MethodType methodtype = MethodType.methodType(void.class, var3.getParameters()[0].getType());
      MethodHandle methodhandle = lookup.findVirtual(var1, var3.getName(), methodtype);
      MethodType methodtype1 = MethodType.methodType(Consumer.class, var1);
      this.consumer = (Consumer)LambdaMetafactory.metafactory(
            lookup, "accept", methodtype1, MethodType.methodType(void.class, Object.class), methodhandle, methodtype
         )
         .getTarget()
         .invoke((Object)var2);
   }

   @NotNull
   public final Class<?> getEventTarget() {
      return this.eventTarget;
   }

   public final byte getPriority() {
      return this.priority;
   }

   public final void call(@NotNull Object var1) {
      Intrinsics.checkNotNullParameter(var1, "event");
      this.consumer.accept(var1);
   }
}
