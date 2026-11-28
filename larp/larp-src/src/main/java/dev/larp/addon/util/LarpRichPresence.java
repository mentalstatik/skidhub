package dev.larp.addon.util;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import meteordevelopment.discordipc.RichPresence;

public final class LarpRichPresence extends RichPresence {
   public LarpRichPresence() {
   }

   @Override
   public JsonObject toJson() {
      JsonObject var7 = super.toJson();
      JsonArray var8 = new JsonArray();
      JsonObject var16 = button("get larp addon", "https://discord.gg/larpaddon");
      var8.add(var16);
      JsonObject var19 = button("view source code", "https://bigrat.monster");
      var8.add(var19);
      var7.add("buttons", var8);
      return var7;
   }

   private static JsonObject button(String var0, String var1) {
      JsonObject var2 = new JsonObject();
      var2.addProperty("label", var0);
      var2.addProperty("url", var1);
      return var2;
   }
}
