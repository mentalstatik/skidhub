package water.client.internal;

import com.google.gson.JsonObject;
import java.io.File;
import java.util.HashMap;
import java.util.Map.Entry;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import water.client.module.FeatureModule;

@Environment(EnvType.CLIENT)
public final class AlternateConfig implements ConfigSerializable {
  private final String string;
  private final File file;
  public LegacyAnimation legacyAnimation = new LegacySmoothStepAnimation(500);
  public LegacyAnimation primaryLegacyAnimation = new LegacySmoothStepAnimation(300);
  public LegacyAnimation secondaryLegacyAnimation = new LegacySmoothStepAnimation(300);
  public LegacyAnimation tertiaryLegacyAnimation = new LegacySmoothStepAnimation(300);
  public LegacyAnimation quaternaryLegacyAnimation = new LegacySmoothStepAnimation(500);

  public AlternateConfig(String string2) {
    this.string = string2;
    this.file = new File(AlternateConfigManager.getProperty(), string2 + ".json");
    if (!this.file.exists()) {
      try {
        this.file.createNewFile();
      } catch (Exception failure) {
      }
    }
  }

  public File getFile() {
    return this.file;
  }

  public String getString() {
    return this.string;
  }

  @Override
  public JsonObject save() {
    JsonObject jsonObject = new JsonObject();
    JsonObject value2 = new JsonObject();
    for (AlternateModule alternateModule : ClientBootstrap.INSTANCE.manager.alternateModules) {
      value2.add(alternateModule.memberName, alternateModule.getAddProperty());
    }
    jsonObject.add("Features", value2);
    JsonObject value3 = new JsonObject();
    var map = AlternateDragManager.getINSTANCE().getMap();
    for (Entry entry : (java.lang.Iterable<Entry>) (java.lang.Iterable<?>) map.entrySet()) {
      JsonObject value4 = new JsonObject();
      value4.addProperty("x", ((AlternateDragManager.Position) entry.getValue()).getAmount());
      value4.addProperty(
          "y", ((AlternateDragManager.Position) entry.getValue()).getPrimaryAmount());
      value3.add((String) entry.getKey(), value4);
    }
    jsonObject.add("DraggablePositions", value3);
    JsonObject value5 = new JsonObject();
    var mapForFloatValuesByString =
        AlternateDragManager.getINSTANCE().getMapForFloatValuesByString();
    for (Entry entry2 :
        (java.lang.Iterable<Entry>) (java.lang.Iterable<?>) mapForFloatValuesByString.entrySet()) {
      value5.addProperty((String) entry2.getKey(), (Number) entry2.getValue());
    }
    jsonObject.add("DraggableScales", value5);
    return jsonObject;
  }

  @Override
  public void load(JsonObject jsonObject) {
    System.out.println("[Config] Loading config: " + this.string);
    if (jsonObject.has("Features")) {
      JsonObject asJsonObject = jsonObject.getAsJsonObject("Features");
      int index = 0;
      for (AlternateModule alternateModule : ClientBootstrap.INSTANCE.manager.alternateModules) {
        if (alternateModule.enabled) {
          alternateModule.toggle();
        }
        if (asJsonObject.has(alternateModule.memberName)) {
          alternateModule.has(asJsonObject.getAsJsonObject(alternateModule.memberName));
          if (alternateModule.enabled) {
            index++;
            System.out.println("[Config] Module enabled: " + alternateModule.memberName);
          }
        }
      }
      System.out.println("[Config] Total modules enabled: " + index);
    }
    if (jsonObject.has("DraggablePositions")) {
      JsonObject asJsonObject2 = jsonObject.getAsJsonObject("DraggablePositions");
      HashMap hashMap = new HashMap();
      for (String memberName : asJsonObject2.keySet()) {
        JsonObject asJsonObject3 = asJsonObject2.getAsJsonObject(memberName);
        if (asJsonObject3.has("x") && asJsonObject3.has("y")) {
          float asFloat = asJsonObject3.get("x").getAsFloat();
          float asFloat2 = asJsonObject3.get("y").getAsFloat();
          try {
            hashMap.put(memberName, new AlternateDragManager.Position(asFloat, asFloat2));
          } catch (Exception failure) {
            System.out.println("[Config] Failed to load position for: " + memberName);
          }
        }
      }
      AlternateDragManager.getINSTANCE().clear(hashMap);
      System.out.println("[Config] Loaded " + hashMap.size() + " draggable positions");
    }
    if (jsonObject.has("DraggableScales")) {
      JsonObject asJsonObject4 = jsonObject.getAsJsonObject("DraggableScales");
      HashMap hashMap2 = new HashMap();
      for (String memberName2 : asJsonObject4.keySet()) {
        try {
          hashMap2.put(memberName2, asJsonObject4.get(memberName2).getAsFloat());
        } catch (Exception failure2) {
        }
      }
      AlternateDragManager.getINSTANCE().clearForFloatValuesByString(hashMap2);
      System.out.println("[Config] Loaded " + hashMap2.size() + " draggable scales");
    }
    FeatureModule.ensureInitialized();
  }
}
