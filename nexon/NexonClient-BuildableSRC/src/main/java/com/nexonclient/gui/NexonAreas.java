package com.nexonclient.gui;

public final class NexonAreas {
   private NexonAreas() {
   }

   public static NexonScreen.Area of(float x, float y, float w, float h) {
      return new NexonScreen.Area(x, y, w, h);
   }
}
