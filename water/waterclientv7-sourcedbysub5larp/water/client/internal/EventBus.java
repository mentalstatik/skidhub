package water.client.internal;

import dev.wateroffline.OfflineReflection;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import org.slf4j.Logger;
import water.client.module.FeatureModule;

public final class EventBus {
  private static final EventBus INSTANCE = new EventBus();
  private static final Set<String> STRINGS = ConcurrentHashMap.newKeySet();
  private final Map<Class<?>, CopyOnWriteArrayList<EventBus.Listener>> listenersByClass =
      new ConcurrentHashMap<>();
  private final AtomicInteger atomicInteger = new AtomicInteger();
  private static final String elementCodec = "[EventBus] Failed to register handler {}.{}";

  private EventBus() {}

  public static EventBus getINSTANCE() {
    return INSTANCE;
  }

  public <E extends Event> E isEnabled(E value) {
    List list = this.listenersByClass.get(value.getClass());
    if (list != null && !list.isEmpty()) {
      boolean flag = value instanceof CancellableEvent;
      for (EventBus.Listener listener :
          (java.lang.Iterable<EventBus.Listener>) (java.lang.Iterable<?>) list) {
        CancellableEvent cancellableEvent;
        if (!flag
            || (cancellableEvent = (CancellableEvent) value).isEnabled()
                && listener.priority() == EventPriority.MONITOR
            || !cancellableEvent.isEnabled()) {
          listener.invoke(value);
        }
      }
      return value;
    } else {
      return value;
    }
  }

  private void resort(Class type) {
    var copyOnWriteArrayList = this.listenersByClass.get(type);
    if (copyOnWriteArrayList != null) {
      ArrayList arrayList = new ArrayList(copyOnWriteArrayList);
      arrayList.sort(
          Comparator.<EventBus.Listener>comparingInt(listener -> listener.priority().ordinal())
              .thenComparingInt(EventBus.Listener::order));
      copyOnWriteArrayList.clear();
      copyOnWriteArrayList.addAll(arrayList);
    }
  }

  private MethodHandle bindTo(Object value, Method method) throws Exception {
    method.setAccessible(true);
    Lookup lookup = MethodHandles.lookup();
    return OfflineReflection.unreflect(lookup, method).bindTo(value);
  }

  public void subscribe(Object INSTANCE2) {
    for (Class value = INSTANCE2.getClass();
        value != null && value != Object.class;
        value = value.getSuperclass()) {
      for (Method method : value.getDeclaredMethods()) {
        Subscribe annotation = method.getAnnotation(Subscribe.class);
        Class type;
        if (annotation != null
            && method.getParameterCount() == 1
            && Event.class.isAssignableFrom(type = method.getParameterTypes()[0])) {
          try {
            MethodHandle handle2 = this.bindTo(INSTANCE2, method);
            EventPriority priority2 = annotation.value();
            EventBus.Listener listener =
                new EventBus.Listener(
                    INSTANCE2, handle2, priority2, this.atomicInteger.getAndIncrement());
            this.listenersByClass
                .computeIfAbsent(type, type2 -> new CopyOnWriteArrayList<>())
                .add(listener);
            this.resort(type);
          } catch (Exception failure) {
            ClientLog.logger.error(elementCodec, value.getSimpleName(), method.getName(), failure);
          }
        }
      }
    }
  }

  public void unsubscribe(Object value) {
    for (CopyOnWriteArrayList copyOnWriteArrayList : this.listenersByClass.values()) {
      Object value2 = value;
      copyOnWriteArrayList.removeIf(
          value3 -> ((water.client.internal.EventBus.Listener) value3).owner() == value2);
    }
  }

  public boolean matchesClassValue(Class<? extends Event> type) {
    List list = this.listenersByClass.get(type);
    boolean flag = list != null && !list.isEmpty();
    FeatureModule.ensureInitialized();
    return flag;
  }

  public record Listener(Object owner, MethodHandle handle, EventPriority priority, int order) {
    private static final String elementCodec =
        "[EventBus] Exception in event handler {} for {} (further identical errors suppressed)";

    public void invoke(Event event) {
      try {
        this.handle.invoke(event);
      } catch (Throwable failure) {
        String text =
            this.owner.getClass().getName()
                + "|"
                + event.getClass().getName()
                + "|"
                + failure.getClass().getName();
        if (EventBus.STRINGS.add(text)) {
          Logger logger = ClientLog.logger;
          String text2 = elementCodec;
          Object[] valueArray = new Object[3];
          valueArray[0] = this.owner.getClass().getSimpleName();
          valueArray[1] = event.getClass().getSimpleName();
          valueArray[2] = failure;
          logger.error(text2, valueArray);
        }
      }
    }

    public Object owner() {
      return this.owner;
    }

    public MethodHandle handle() {
      return this.handle;
    }

    public EventPriority priority() {
      return this.priority;
    }

    public int order() {
      return this.order;
    }
  }
}
