package water.client.internal;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.List;

public final class MacroManager {
  private static MacroManager INSTANCE;
  private final List<Macro> macros = new ArrayList<>();

  private MacroManager() {
    this.getAsJsonObject();
  }

  public int getCount() {
    return this.macros.size();
  }

  private void getAsJsonObject() {
    this.macros.clear();
    JsonObject asJsonObject = RepositoryStorage.getAsJsonObject("macros");
    if (asJsonObject.has("macros")) {
      for (JsonElement jsonElement : asJsonObject.getAsJsonArray("macros")) {
        JsonObject asJsonObject2 = jsonElement.getAsJsonObject();
        this.macros.add(
            new Macro(
                asJsonObject2.get("name").getAsString(),
                asJsonObject2.get("message").getAsString(),
                asJsonObject2.get("key").getAsInt()));
      }
    }
  }

  public static MacroManager getMacroManager() {
    if (INSTANCE == null) {
      INSTANCE = new MacroManager();
    }
    return INSTANCE;
  }

  private void addProperty() {
    JsonObject jsonElement = new JsonObject();
    JsonArray value = new JsonArray();
    for (Macro macro : this.macros) {
      JsonObject element = new JsonObject();
      element.addProperty("name", macro.name());
      element.addProperty("message", macro.message());
      element.addProperty("key", macro.key());
      value.add(element);
    }
    jsonElement.add("macros", value);
    RepositoryStorage.createDirectories("macros", jsonElement);
  }

  public List<String> getList() {
    return this.macros.stream().map(Macro::name).toList();
  }

  public void clear() {
    this.macros.clear();
    this.addProperty();
  }

  public void addMacroAndSave(String name, String message, int key) {
    this.macros.removeIf(macro -> macro.name().equalsIgnoreCase(name));
    this.macros.add(new Macro(name, message, key));
    this.addProperty();
  }

  public List<Macro> getListForMacroManager() {
    return new ArrayList<>(this.macros);
  }

  public void deleteMacroAndSave(String text) {
    this.macros.removeIf(macro -> macro.name().equalsIgnoreCase(text));
    this.addProperty();
  }
}
