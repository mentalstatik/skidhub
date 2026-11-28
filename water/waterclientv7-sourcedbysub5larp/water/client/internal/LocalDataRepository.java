package water.client.internal;

import com.google.gson.Gson;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public final class LocalDataRepository {
  private static boolean enabled = false;

  private static volatile String primaryString = "";

  private static volatile String string = "";

  private static final Gson gson = new Gson();

  private static volatile List<String> strings = new ArrayList<>();
  private static volatile List<String> stringsList = new ArrayList<>();
  private static volatile Set<String> stringsSet = new HashSet<>();

  private static volatile JsonObject jsonObject = new JsonObject();
  private static volatile Map<String, JsonObject> jsonObjectsByString = new HashMap<>();

  private LocalDataRepository() {}

  public static synchronized void initialize() {}

  public static void initializeForLocalDataRepository() {}

  public static List<String> getList() {
    return new ArrayList<>();
  }

  public static List<String> getListForLocalDataRepository() {
    return new ArrayList<>();
  }

  public static boolean matchesState() {
    return false;
  }

  public static void primaryInitialize() {}

  public static JsonObject getJsonObject() {
    return new JsonObject();
  }

  public static Map<String, JsonObject> getMap() {
    return new HashMap<>();
  }

  public static void secondaryInitialize() {}

  public static void tertiaryInitialize() {}

  public static void quaternaryInitialize() {}

  public static void ensureInitialized() {}
}
