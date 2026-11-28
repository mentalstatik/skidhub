package dev.sober.module;

public enum Category {
   BASE_FINDING("Base Finding"),
   DONUT("Donut"),
   COMBAT("Combat"),
   VISUALS("Visuals"),
   MOVEMENT("AC OFF"),
   CLIENT("Client"),
   CONFIG("Config");

   public final String title;

   Category(String title) {
      this.title = title;
   }
}
