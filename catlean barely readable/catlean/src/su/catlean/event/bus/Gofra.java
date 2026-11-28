package su.catlean.event.bus;

import java.lang.reflect.Method;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class Gofra {
   @NotNull
   public static final Gofra INSTANCE = new Gofra();
   @NotNull
   private static final ConcurrentHashMap<Object, List<Branch>> cachedBranches = new ConcurrentHashMap<>();
   @NotNull
   private static final ConcurrentHashMap<Object, List<Branch>> branches = new ConcurrentHashMap<>();

   private Gofra() {
   }

   @Nullable
   public final Unit drain(@NotNull Object var1) {
      Intrinsics.checkNotNullParameter(var1, "event");
      List list1 = branches.get(var1.getClass());
      Unit unit;
      if (list1 != null) {
         List list = list1;
         boolean flag = false;
         Iterable iterable = list;
         boolean flag1 = false;

         for (Object object : iterable) {
            Branch branch = (Branch)object;
            boolean flag2 = false;
            branch.call(var1);
         }

         unit = Unit.INSTANCE;
      } else {
         unit = null;
      }

      return unit;
   }

   public final void plugAll(@NotNull Object... var1) {
      Intrinsics.checkNotNullParameter(var1, "listeners");
      Object[] aobject = var1;
      boolean flag = false;
      int i = 0;

      for (int j = var1.length; i < j; i++) {
         Object object = aobject[i];
         boolean flag1 = false;
         INSTANCE.plug(object);
      }
   }

   public final void plug(@NotNull Object var1) {
      Intrinsics.checkNotNullParameter(var1, "obj");
      Iterable iterable = this.getBranches(var1);
      boolean flag = false;

      for (Object object : iterable) {
         Branch branch = (Branch)object;
         boolean flag1 = false;
         Gofra gofra = INSTANCE;
         Object object1 = branches.computeIfAbsent(branch.getEventTarget(), Gofra::plug$lambda$0$1);
         Intrinsics.checkNotNullExpressionValue(object1, "computeIfAbsent(...)");
         gofra.insert((List<Branch>)object1, branch);
      }
   }

   public final void unplug(@NotNull Object var1) {
      Intrinsics.checkNotNullParameter(var1, "obj");
      Iterable iterable = this.getBranches(var1);
      boolean flag = false;

      for (Object object : iterable) {
         Branch branch = (Branch)object;
         boolean flag1 = false;
         List list = branches.get(branch.getEventTarget());
         if (list != null) {
            list.remove(branch);
         }
      }
   }

   private final void insert(List<Branch> var1, Branch var2) {
      boolean flag = false;
      int i = 0;
      Iterator iterator = var1.iterator();

      int k;
      while (true) {
         if (!iterator.hasNext()) {
            k = -1;
            break;
         }

         Object object = iterator.next();
         Branch branch = (Branch)object;
         boolean flag1 = false;
         if (var2.getPriority() > branch.getPriority()) {
            k = i;
            break;
         }

         i++;
      }

      int j = k;
      boolean flag2 = false;
      j = j == -1 ? var1.size() : j;
      var1.add(j, var2);
   }

   private final List<Branch> getBranches(Object var1) {
      Object object = cachedBranches.computeIfAbsent(var1, Gofra::getBranches$lambda$1);
      Intrinsics.checkNotNullExpressionValue(object, "computeIfAbsent(...)");
      return (List<Branch>)object;
   }

   private final void getBranchesRecursive(List<Branch> var1, Class<?> var2, Object var3) {
      Method[] amethod1 = var2.getDeclaredMethods();
      Intrinsics.checkNotNullExpressionValue(amethod1, "getDeclaredMethods(...)");
      Method[] amethod = amethod1;
      int i = 0;

      for (int j = amethod.length; i < j; i++) {
         Method method = amethod[i];
         if (method.isAnnotationPresent(Flow.class)) {
            Intrinsics.checkNotNull(method);
            var1.add(new Branch(var2, var3, method));
         }
      }

      if (var2.getSuperclass() != null) {
         Class oclass = var2.getSuperclass();
         Intrinsics.checkNotNullExpressionValue(oclass, "getSuperclass(...)");
         this.getBranchesRecursive(var1, oclass, var3);
      }
   }

   private static final List plug$lambda$0$0(Object var0) {
      Intrinsics.checkNotNullParameter(var0, "it");
      return new CopyOnWriteArrayList();
   }

   private static final List plug$lambda$0$1(Function1 var0, Object var1) {
      return (List<Branch>)var0.invoke(var1);
   }

   private static final List getBranches$lambda$0(Object var0, Object var1) {
      Intrinsics.checkNotNullParameter(var1, "it");
      CopyOnWriteArrayList copyonwritearraylist = new CopyOnWriteArrayList();
      boolean flag = false;
      INSTANCE.getBranchesRecursive(copyonwritearraylist, var0.getClass(), var0);
      return copyonwritearraylist;
   }

   private static final List getBranches$lambda$1(Function1 var0, Object var1) {
      return (List<Branch>)var0.invoke(var1);
   }
}
