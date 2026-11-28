package com.nexonclient.modules;

import com.google.gson.JsonElement;
import java.util.function.BooleanSupplier;
import net.minecraft.client.gui.DrawContext;

public abstract class Setting<T> {
   private final String name;
   private final String description;
   protected T value;
   private final T defaultValue;
   private BooleanSupplier visibility = () -> true;

   public Setting(String name, String description, T defaultValue) {
      this.name = name;
      this.description = description != null && !description.isBlank() ? description : "Module setting.";
      this.value = defaultValue;
      this.defaultValue = defaultValue;
   }

   public void reset() {
      if (this.defaultValue instanceof Boolean || this.defaultValue instanceof Number || this.defaultValue instanceof String) {
         this.setValue(this.defaultValue);
      }
   }

   public Setting(String name, T defaultValue) {
      this(name, "Module setting.", defaultValue);
   }

   public String getName() {
      return this.name;
   }

   public String getDescription() {
      return this.description;
   }

   public T getValue() {
      return this.value;
   }

   public void setValue(T v) {
      this.value = v;
   }

   public void visibleWhen(BooleanSupplier condition) {
      this.visibility = condition;
   }

   public boolean isVisible() {
      return this.visibility.getAsBoolean();
   }

   public abstract void render(DrawContext var1, int var2, int var3, double var4, double var6);

   public abstract boolean mouseClicked(double var1, double var3, int var5);

   public void mouseMoved(double mouseX, double mouseY) {
   }

   public void mouseDragged(double mouseX, double mouseY, int button, double deltaX, double deltaY) {
   }

   public void mouseReleased(double mouseX, double mouseY, int button) {
   }

   public boolean charTyped(char chr, int modifiers) {
      return false;
   }

   public boolean keyPressed(int keyCode, int scanCode, int modifiers) {
      return false;
   }

   public void blur() {
   }

   public JsonElement toJson() {
      return null;
   }

   public void fromJson(JsonElement json) {
   }
}
