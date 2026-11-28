package dev.sober.event.impl;

import dev.sober.event.Event;
import dev.sober.event.EventType;
import net.minecraft.client.gui.DrawContext;

public final class Render2DEvent extends Event {
   public static final EventType<Render2DEvent> TYPE = new EventType<>("Render2DEvent");
   public DrawContext graphics;
   public float partialTick;
   private static final Render2DEvent INSTANCE = new Render2DEvent();

   private Render2DEvent() {
   }

   public static void dispatch(DrawContext graphics, float partialTick) {
      if (TYPE.hasPreListeners()) {
         INSTANCE.graphics = graphics;
         INSTANCE.partialTick = partialTick;
         TYPE.dispatch(INSTANCE);
         INSTANCE.graphics = null;
      }
   }
}
