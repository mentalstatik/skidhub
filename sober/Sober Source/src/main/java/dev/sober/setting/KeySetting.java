package dev.sober.setting;

import com.google.gson.JsonElement;
import com.google.gson.JsonPrimitive;
import java.util.function.Supplier;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import net.minecraft.client.util.InputUtil.Type;

public class KeySetting extends Setting<Integer> {
   private final Supplier<KeyBinding> fallback;

   public KeySetting(String name, String description, Supplier<KeyBinding> fallback) {
      super(name, description, -1);
      this.fallback = fallback;
   }

   public KeySetting(String name, String description, int defaultKey) {
      super(name, description, defaultKey);
      this.fallback = null;
   }

   public boolean isPressed() {
      MinecraftClient mc = MinecraftClient.getInstance();
      if (mc.currentScreen != null) {
         return false;
      }

      if (this.value >= 0) {
         return InputUtil.isKeyPressed(mc.getWindow(), this.value);
      }

      KeyBinding binding = this.fallback == null ? null : this.fallback.get();
      return binding != null && binding.isPressed();
   }

   public void bind(int key) {
      this.set(key < 0 ? -1 : key);
   }

   @Override
   public String display() {
      if (this.value >= 0) {
         return Type.KEYSYM.createFromCode(this.value).getLocalizedText().getString();
      }

      KeyBinding binding = this.fallback == null ? null : this.fallback.get();
      return binding == null ? "None" : "Game (" + binding.getBoundKeyLocalizedText().getString() + ")";
   }

   @Override
   public JsonElement save() {
      return new JsonPrimitive(this.value);
   }

   @Override
   public void load(JsonElement element) {
      if (element.isJsonPrimitive()) {
         this.value = element.getAsInt() < 0 ? -1 : element.getAsInt();
      }
   }
}
