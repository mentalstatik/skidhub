package dev.sober.event;

@FunctionalInterface
public interface Listener<E extends Event> {
   void invoke(E var1);
}
