package com.nexonclient.modules;

import com.nexonclient.gui.RoundedRectRenderer;
import java.util.function.DoubleFunction;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;

public class SliderSetting extends Setting<Float> {
   private final float min;
   private final float max;
   private final float step;
   private final String suffix;
   private float value;
   private DoubleFunction<String> labelFn;
   private static final int TRACK_W = 80;
   private static final int TRACK_H = 8;
   private int lastTrackX = -1;
   private int lastTrackY = -1;
   private boolean dragging = false;

   public SliderSetting(String name, float min, float max, float defaultValue) {
      this(name, "Module setting.", min, max, defaultValue, 0.1F, "");
   }

   public SliderSetting(String name, String description, float min, float max, float defaultValue) {
      this(name, description, min, max, defaultValue, 0.1F, "");
   }

   public SliderSetting(String name, String description, float min, float max, float defaultValue, float step) {
      this(name, description, min, max, defaultValue, step, "");
   }

   public SliderSetting(String name, String description, float min, float max, float defaultValue, float step, String suffix) {
      super(name, description, defaultValue);
      this.min = min;
      this.max = max;
      this.step = step;
      this.suffix = suffix;
      this.value = this.clamp(defaultValue);
   }

   public SliderSetting(String name, float min, float max, float defaultValue, float step) {
      this(name, "Module setting.", min, max, defaultValue, step, "");
   }

   public SliderSetting(String name, float min, float max, float defaultValue, float step, String suffix) {
      this(name, "Module setting.", min, max, defaultValue, step, suffix);
   }

   public SliderSetting withLabel(DoubleFunction<String> labelFn) {
      this.labelFn = labelFn;
      return this;
   }

   public String formatValue() {
      if (this.labelFn != null) {
         return this.labelFn.apply(this.value);
      } else {
         double d = this.value;
         String str;
         if (this.step >= 1.0 && d == Math.floor(d)) {
            str = Long.toString((long)d);
         } else {
            str = String.valueOf(Math.round(d * 100.0) / 100.0);
         }

         return str + this.suffix;
      }
   }

   private float clamp(float v) {
      return Math.max(this.min, Math.min(this.max, v));
   }

   public Float getValue() {
      return this.value;
   }

   public void setValue(Float v) {
      this.value = this.clamp(v);
   }

   public float getMin() {
      return this.min;
   }

   public float getMax() {
      return this.max;
   }

   public float getStep() {
      return this.step;
   }

   public float getFloat() {
      return this.value;
   }

   public int getInt() {
      return Math.round(this.value);
   }

   @Override
   public void render(DrawContext context, int x, int y, double mouseX, double mouseY) {
      MinecraftClient client = MinecraftClient.getInstance();
      float t = (this.value - this.min) / (this.max - this.min);
      int trackY = y + 4;
      this.lastTrackX = x;
      this.lastTrackY = trackY;
      RoundedRectRenderer.fillRounded(context, x, trackY, 80, 8, 4, 1075255063);
      int fillW = (int)(80.0F * t);
      RoundedRectRenderer.fillRounded(context, x, trackY, fillW, 8, 4, -16718337);
      int knobSize = 8;
      int knobX = x + fillW - knobSize / 2;
      int knobY = trackY - (knobSize - 8) / 2;
      RoundedRectRenderer.fillRounded(context, knobX, knobY, knobSize, knobSize, knobSize / 2, -1);
      String valStr = this.formatValue();
      context.drawText(client.textRenderer, valStr, x + 80 + 4, trackY - 2, -2032641, false);
   }

   @Override
   public boolean mouseClicked(double mouseX, double mouseY, int button) {
      if (button != 0 || this.lastTrackX < 0) {
         return false;
      } else if (!this.isOverTrack(mouseX, mouseY)) {
         return false;
      } else {
         this.dragging = true;
         this.updateFromMouse(mouseX);
         return true;
      }
   }

   @Override
   public void mouseDragged(double mouseX, double mouseY, int button, double deltaX, double deltaY) {
      if (this.dragging) {
         this.updateFromMouse(mouseX);
      }
   }

   @Override
   public void mouseReleased(double mouseX, double mouseY, int button) {
      this.dragging = false;
   }

   private boolean isOverTrack(double mouseX, double mouseY) {
      return mouseY >= this.lastTrackY - 4 && mouseY <= this.lastTrackY + 8 + 4 && mouseX >= this.lastTrackX - 2 && mouseX <= this.lastTrackX + 80 + 2;
   }

   private void updateFromMouse(double mouseX) {
      float t = (float)((mouseX - this.lastTrackX) / 80.0);
      t = Math.max(0.0F, Math.min(1.0F, t));
      float snapped = this.min + t * (this.max - this.min);
      if (this.step > 0.0F) {
         snapped = Math.round(snapped / this.step) * this.step;
      }

      this.setValue(snapped);
   }
}
