package com.nexonclient.modules.misc;

import com.nexonclient.modules.ModeSetting;
import java.util.List;
import java.util.function.Supplier;

public class SchematicFileSetting extends ModeSetting {
   private final Supplier<List<String>> source;

   public SchematicFileSetting(String name, String description, Supplier<List<String>> source) {
      super(name, description, new String[0], "");
      this.source = source;
   }

   @Override
   public String[] getModes() {
      List<String> files = this.source.get();
      return files.isEmpty() ? new String[]{""} : files.toArray(new String[0]);
   }

   @Override
   public String get() {
      return this.getValue().isEmpty() ? "none" : this.getValue();
   }
}
