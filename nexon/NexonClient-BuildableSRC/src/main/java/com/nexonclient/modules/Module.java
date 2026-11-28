package com.nexonclient.modules;

import java.util.ArrayList;
import java.util.List;

public class Module {
   private String name;
   private final String category;
   private final String description;
   private boolean enabled;
   private boolean maintenance;
   private boolean favorite;
   private final List<Setting<?>> settings = new ArrayList<>();
   public final KeybindSetting keybind = new KeybindSetting("Keybind", -1);
   public boolean keybindWasPressed = false;

   public Module(String name, String category, String description) {
      this.name = name;
      this.category = category;
      this.description = description != null && !description.isBlank() ? description : "Module settings and controls.";
      this.enabled = false;
      this.addSetting(this.keybind);
   }

   public Module(String name, String category) {
      this(name, category, "Module settings and controls.");
   }

   public String getName() {
      return this.name;
   }

   public String getCategory() {
      return this.category;
   }

   public String getDescription() {
      return this.description;
   }

   public boolean isEnabled() {
      return this.enabled;
   }

   public boolean isUnderMaintenance() {
      return this.maintenance;
   }

   public boolean isFavorite() {
      return this.favorite;
   }

   public void setFavorite(boolean favorite) {
      this.favorite = favorite;
   }

   public void setUnderMaintenance(boolean maintenance) {
      this.maintenance = maintenance;
      if (maintenance && this.enabled) {
         this.setEnabled(false);
      }
   }

   public void setEnabled(boolean enabled) {
      if (!enabled || !this.maintenance) {
         if (this.enabled != enabled) {
            this.enabled = enabled;
            if (enabled) {
               this.onEnable();
            } else {
               this.onDisable();
            }
         }
      }
   }

   public List<Setting<?>> getSettings() {
      return List.copyOf(this.settings);
   }

   public <S extends Setting<?>> S addSetting(S setting) {
      this.settings.add(setting);
      return setting;
   }

   protected void onEnable() {
   }

   protected void onDisable() {
   }

   public void onTick() {
   }

   public boolean onKeyPress(int key) {
      return false;
   }

   public void resetSettings() {
      for (Setting<?> s : this.getSettings()) {
         if (s != this.keybind) {
            s.reset();
         }
      }
   }
}
