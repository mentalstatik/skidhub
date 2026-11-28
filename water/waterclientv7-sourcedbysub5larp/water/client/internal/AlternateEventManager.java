package water.client.internal;

import dev.wateroffline.OfflineReflection;
import java.io.PrintStream;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Objects;
import java.util.concurrent.CopyOnWriteArrayList;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import water.client.module.FeatureModule;

@Environment(EnvType.CLIENT)
public class AlternateEventManager {
  private static final Map<Class<?>, List<AlternateEventManager.Listener>> LISTENERS_BY_CLASS =
      new HashMap<>();

  public static void computeGetClass(Object value2) {
    Method[] declaredMethods = value2.getClass().getDeclaredMethods();
    AlternateEventState.ensureInitialized();
    for (Method method2 : declaredMethods) {
      if (!canParameterTypes(method2)) {
        getName(method2, value2);
      }
    }
    FeatureModule.ensureInitialized();
  }

  public static void unregister(Object value2) {
    AlternateEventState.ensureInitialized();
    for (List list : LISTENERS_BY_CLASS.values()) {
      list.removeIf(
          value3 ->
              ((water.client.internal.AlternateEventManager.Listener) value3)
                  .getObject()
                  .equals(value2));
    }
    remove();
  }

  private static void getName(Method method2, Object value2) {
    AlternateEventState.ensureInitialized();
    try {
      var val$block = method2.getParameterTypes()[0];
      final AlternateEventManager.Listener listener =
          new AlternateEventManager.Listener(
              value2, method2, method2.getAnnotation(AlternateSubscribe.class).value());
      if (!listener.getMethod().isAccessible()) {
        listener.getMethod().setAccessible(true);
      }
      if (LISTENERS_BY_CLASS.containsKey(val$block)) {
        if (!LISTENERS_BY_CLASS.get(val$block).contains(listener)) {
          LISTENERS_BY_CLASS.get(val$block).add(listener);
          getByteValue(val$block);
        }
      } else {
        LISTENERS_BY_CLASS.put(
            val$block,
            new CopyOnWriteArrayList<AlternateEventManager.Listener>() {
              {
                this.add(listener);
              }
            });
      }
      PrintStream out = System.out;
      String simpleName = value2.getClass().getSimpleName();
      String name = method2.getName();
      String simpleName2 = val$block.getSimpleName();
      out.println(
          "[EventManager] Registered: " + simpleName + "." + name + "(" + simpleName2 + ")");
    } catch (Exception failure) {
      System.err.println(
          "Failed to register event handler: "
              + method2.getName()
              + " in "
              + value2.getClass().getName());
      failure.printStackTrace();
    }
  }

  public static void remove() {
    AlternateEventState.ensureInitialized();
    var iterator = LISTENERS_BY_CLASS.entrySet().iterator();
    while (iterator.hasNext()) {
      if (((List) ((Entry) iterator.next()).getValue()).isEmpty()) {
        iterator.remove();
      }
    }
  }

  private static void getByteValue(Class val$block) {
    CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
    AlternateEventState.ensureInitialized();
    for (byte byteValue2 : EventPriorities.BYTES) {
      for (AlternateEventManager.Listener listener : LISTENERS_BY_CLASS.get(val$block)) {
        if (listener.getByteValue() == byteValue2) {
          copyOnWriteArrayList.add(listener);
        }
      }
    }
    LISTENERS_BY_CLASS.put(val$block, copyOnWriteArrayList);
  }

  private static boolean canParameterTypes(Method method2) {
    AlternateEventState.ensureInitialized();
    return method2.getParameterTypes().length != 1
        || !method2.isAnnotationPresent(AlternateSubscribe.class);
  }

  public static void initialize() {}

  public static AlternateCancellableEvent computeGetClass(
      AlternateCancellableEvent alternateCancellableEvent) {
    AlternateEventState.ensureInitialized();
    var list = LISTENERS_BY_CLASS.get(alternateCancellableEvent.getClass());
    if (list != null) {
      if (alternateCancellableEvent instanceof EventCancellation eventCancellation) {
        for (AlternateEventManager.Listener listener :
            (java.lang.Iterable<AlternateEventManager.Listener>) (java.lang.Iterable<?>) list) {
          getMessage(listener, alternateCancellableEvent);
          if (eventCancellation.isEnabled()) {
            break;
          }
        }
      } else {
        for (AlternateEventManager.Listener listener2 :
            (java.lang.Iterable<AlternateEventManager.Listener>) (java.lang.Iterable<?>) list) {
          getMessage(listener2, alternateCancellableEvent);
        }
      }
    }
    return alternateCancellableEvent;
  }

  private static void getMessage(
      AlternateEventManager.Listener listener,
      AlternateCancellableEvent alternateCancellableEvent) {
    AlternateEventState.ensureInitialized();
    try {
      OfflineReflection.invoke(
          listener.getMethod(), listener.getObject(), new Object[] {alternateCancellableEvent});
    } catch (IllegalArgumentException | IllegalAccessException failure) {
      PrintStream err = System.err;
      String name = listener.getMethod().getName();
      String simpleName = listener.getObject().getClass().getSimpleName();
      String message = failure.getMessage();
      err.println("[EventManager] Failed to invoke " + name + " on " + simpleName + ": " + message);
    } catch (InvocationTargetException failure2) {
      Throwable cause = failure2.getCause();
      PrintStream err2 = System.err;
      String name2 = listener.getMethod().getName();
      String simpleName2 = listener.getObject().getClass().getSimpleName();
      String text = cause != null ? cause.getMessage() : failure2.getMessage();
      err2.println(
          "[EventManager] Exception in handler " + name2 + " on " + simpleName2 + ": " + text);
      if (cause != null) {
        cause.printStackTrace();
      }
    }
  }

  @Environment(EnvType.CLIENT)
  private static final class Listener {
    private final Object object;
    private final Method method;
    private final byte byteValue;

    public Listener(Object object2, Method method2, byte byteValue2) {
      this.object = object2;
      this.method = method2;
      this.byteValue = byteValue2;
    }

    public Object getObject() {
      return this.object;
    }

    public Method getMethod() {
      return this.method;
    }

    public byte getByteValue() {
      return this.byteValue;
    }

    @Override
    public boolean equals(Object value2) {
      AlternateEventState.ensureInitialized();
      if (this == value2) {
        return true;
      }
      if (value2 != null && this.getClass() == value2.getClass()) {
        AlternateEventManager.Listener listener = (AlternateEventManager.Listener) value2;
        if (this.byteValue == listener.byteValue) {
          if (this.object.equals(listener.object)) {
            if (this.method.equals(listener.method)) {
              return true;
            }
          }
        }
        return false;
      } else {
        return false;
      }
    }

    @Override
    public int hashCode() {
      AlternateEventState.ensureInitialized();
      Object[] valueArray = new Object[3];
      valueArray[0] = this.object;
      valueArray[1] = this.method;
      valueArray[2] = this.byteValue;
      return Objects.hash(valueArray);
    }
  }
}
