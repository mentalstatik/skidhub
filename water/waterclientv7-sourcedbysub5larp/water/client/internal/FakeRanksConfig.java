package water.client.internal;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.OpenOption;
import java.nio.file.Path;
import java.nio.file.attribute.FileAttribute;
import net.fabricmc.loader.api.FabricLoader;

public class FakeRanksConfig {
  private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
  private static final Path PATH;
  public boolean enabled = true;
  public boolean guiEnabled = true;
  public boolean skinStealEnabled = true;
  public boolean chatPrefixEnabled = true;
  public boolean nametagEnabled = true;
  public boolean mediaEnabled = true;
  public boolean tierTagsEnabled = true;
  public boolean smoothGuiAnimations = false;
  public boolean blossomHidden = true;
  public String customName = "";
  public FakeRank rank = FakeRank.NONE;
  public StaffBadge staffBadge = StaffBadge.NONE;

  public static FakeRanksConfig getAddSuppressed() {
    Path path = PATH;
    LinkOption[] linkOptionArray = new LinkOption[0];
    if (Files.notExists(path, linkOptionArray)) {
      FakeRanksConfig fakeRanksConfig = new FakeRanksConfig();
      fakeRanksConfig.getParent();
      return fakeRanksConfig;
    }
    try {
      Path path2 = PATH;
      try (BufferedReader json = Files.newBufferedReader(path2)) {
        FakeRanksConfig fakeRanksConfig2 = GSON.fromJson(json, FakeRanksConfig.class);
        return fakeRanksConfig2 == null ? new FakeRanksConfig() : fakeRanksConfig2;
      }
    } catch (IOException | RuntimeException failure) {
      return new FakeRanksConfig();
    }
  }

  public void getParent() {
    try {
      Path parent = PATH.getParent();
      FileAttribute[] fileAttributeArray = new FileAttribute[0];
      Files.createDirectories(parent, fileAttributeArray);
      parent = PATH;
      OpenOption[] openOptionArray = new OpenOption[0];
      Path path2 = parent;
      try (BufferedWriter writer = Files.newBufferedWriter(path2, openOptionArray)) {
        GSON.toJson(this, writer);
      }
    } catch (IOException failure) {
    }
  }

  static {
    PATH = FabricLoader.getInstance().getConfigDir().resolve("fakeranks.json");
  }
}
