package com.nexonclient.modules;

import com.google.gson.JsonElement;

public class ButtonSetting extends BooleanSetting {
   private final Runnable action;

   public ButtonSetting(String name, String description, Runnable action) {
      super(name, description, false);
      this.action = action;
   }

   public void press() {
      this.setValue(Boolean.FALSE);
      this.action.run();
   }

   public void poll() {
      if (this.get()) {
         this.press();
      }
   }

   @Override
   public void fromJson(JsonElement json) {
      this.setValue(Boolean.FALSE);
   }
}
