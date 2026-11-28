package com.nexonclient.gui;

import java.util.ArrayList;
import java.util.List;

public final class ThemeManager {
   private static final List<Theme> themes = new ArrayList<>();
   private static Theme current = themes.get(0);

   private ThemeManager() {
   }

   public static Theme current() {
      return current;
   }

   public static void select(String name) {
      for (Theme theme : themes) {
         if (theme.getName().equals(name)) {
            current = theme;
            return;
         }
      }
   }

   public static void select(Theme theme) {
      if (themes.contains(theme)) {
         current = theme;
      }
   }

   public static void addCustom(String name, int accent) {
      themes.add(new Theme(name, accent, true));
   }

   public static void removeCustom(String name) {
      themes.removeIf(theme -> theme.isCustom() && theme.getName().equals(name));
   }

   public static List<Theme> all() {
      return new ArrayList<>(themes);
   }

   static {
      themes.add(new Theme("Silver", -4144960, false));
      themes.add(new Theme("Blue", -12490271, false));
      themes.add(new Theme("Green", -12255420, false));
      themes.add(new Theme("Red", -48060, false));
   }
}
