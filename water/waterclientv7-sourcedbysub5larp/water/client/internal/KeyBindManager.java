package water.client.internal;

import java.net.http.HttpClient;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ScheduledExecutorService;

public final class KeyBindManager {
  private ScheduledExecutorService scheduledExecutorService = null;

  private final HttpClient httpClient = null;

  public static final KeyBindManager INSTANCE = new KeyBindManager();

  private final Set<String> strings = new HashSet<>();

  private KeyBindManager() {}

  public synchronized void initialize() {}

  public synchronized void initializeForKeyBindManager() {}

  public boolean matchesState() {
    return false;
  }

  public List<String> getList() {
    return new ArrayList<>();
  }

  public void primaryInitialize() {}

  public boolean matchesStateForKeyBindManager() {
    return false;
  }

  public boolean matchesString(String text) {
    return false;
  }
}
