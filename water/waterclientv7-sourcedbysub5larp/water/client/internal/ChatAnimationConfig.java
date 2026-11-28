package water.client.internal;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public final class ChatAnimationConfig {
  private static ChatAnimationConfig instance;
  private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
  private transient File configFile;
  public boolean enableMessageAnimation = true;
  public boolean enableTextFieldAnimation = true;
  public boolean removeMessageIndicator = true;
  public int fadeTimeMessage = 150;
  public int fadeTimeTextField = 170;

  public void addSuppressed(File configFile2) {
    this.configFile = configFile2;
    if (!configFile2.exists()) {
      this.addSuppressed();
    } else {
      try (FileReader json = new FileReader(configFile2)) {
        ChatAnimationConfig instance2 = GSON.fromJson(json, ChatAnimationConfig.class);
        if (instance2 != null) {
          instance = instance2;
          ChatAnimationConfig chatAnimationConfig = instance;
          chatAnimationConfig.configFile = configFile2;
        }
      } catch (IOException failure) {
        failure.printStackTrace();
      }
    }
  }

  public void addSuppressed() {
    if (this.configFile != null) {
      try {
        try (FileWriter writer = new FileWriter(this.configFile)) {
          GSON.toJson(this, writer);
        }
      } catch (IOException failure) {
        failure.printStackTrace();
      }
    }
  }

  public static ChatAnimationConfig getChatAnimationConfig() {
    if (instance == null) {
      instance = new ChatAnimationConfig();
    }
    return instance;
  }
}
