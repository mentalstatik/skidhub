package water.client.module;

import java.awt.Color;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.nio.file.CopyOption;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.OpenOption;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.nio.file.attribute.FileAttribute;
import java.util.ArrayList;
import java.util.Base64;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map.Entry;
import java.util.Set;
import java.util.function.Consumer;
import java.util.function.Predicate;
import net.minecraft.block.Block;
import net.minecraft.block.Blocks;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.EntityType;
import net.minecraft.network.packet.Packet;
import net.minecraft.registry.Registries;
import net.minecraft.util.Identifier;
import water.client.WaterRuntime;
import water.client.internal.AnchorMacroModule;
import water.client.internal.AtomicConfigFiles;
import water.client.internal.AutoHitCrystalModule;
import water.client.internal.AutoLogModule;
import water.client.internal.BlockSelectionSetting;
import water.client.internal.CombatAssistModule;
import water.client.internal.ConfigAliases;
import water.client.internal.CoordinateSnapperModule;
import water.client.internal.DeferredCombatAction;
import water.client.internal.DiscordRpcModule;
import water.client.internal.DoubleAnchorModule;
import water.client.internal.EntitySelectionSetting;
import water.client.internal.FavoriteModules;
import water.client.internal.FpsFixModule;
import water.client.internal.HoverTotemModule;
import water.client.internal.HudMarkers;
import water.client.internal.InstantAutoCrystalModule;
import water.client.internal.KeyActivatedModule;
import water.client.internal.MultiSelectionSetting;
import water.client.internal.OriginalLightChunkModule;
import water.client.internal.SettingValue;
import water.client.internal.SingleAnchorModule;
import water.client.internal.TextValueSetting;
import water.client.internal.TpaHereBotModule;
import water.client.internal.UnavailableModule;
import water.client.module.features.AntiTrapModule;
import water.client.module.features.AutoDoubleHandModule;
import water.client.module.features.AutoFlyModule;
import water.client.module.features.AutoMineModule;
import water.client.module.features.AutoSellModule;
import water.client.module.features.AutoTPAModule;
import water.client.module.features.AutoToolModule;
import water.client.module.features.AutoTotemModule;
import water.client.module.features.BlockESPModule;
import water.client.module.features.BoneDropperModule;
import water.client.module.features.ByteChunkBetaModule;
import water.client.module.features.ChatMacroModule;
import water.client.module.features.ConfigShareModule;
import water.client.module.features.CosmeticsModule;
import water.client.module.features.CrystalMacroModule;
import water.client.module.features.CustomGlintModule;
import water.client.module.features.ExtraESPModule;
import water.client.module.features.FakeSpawnerModule;
import water.client.module.features.FakeStatsModule;
import water.client.module.features.FakeTierModule;
import water.client.module.features.FastPlaceModule;
import water.client.module.features.FreeLookModule;
import water.client.module.features.FreecamModule;
import water.client.module.features.FriendsModule;
import water.client.module.features.FullBrightModule;
import water.client.module.features.FutureDebugV2Module;
import water.client.module.features.GambleRigModule;
import water.client.module.features.HitboxModule;
import water.client.module.features.HoleESPModule;
import water.client.module.features.HomeMethodModule;
import water.client.module.features.HomeSetterModule;
import water.client.module.features.HudModule;
import water.client.module.features.JumpCirclesModule;
import water.client.module.features.LightDebugModule;
import water.client.module.features.LinoZoomModule;
import water.client.module.features.LowFireModule;
import water.client.module.features.MusicHUDModule;
import water.client.module.features.NameProtectModule;
import water.client.module.features.NameTagsModule;
import water.client.module.features.NoRenderModule;
import water.client.module.features.OGChunkFinderModule;
import water.client.module.features.OldDonutScoreboardModule;
import water.client.module.features.PearlESPModule;
import water.client.module.features.PlayerDetectorModule;
import water.client.module.features.PlayerESPModule;
import water.client.module.features.ShieldBreakerModule;
import water.client.module.features.SkinChangerModule;
import water.client.module.features.SkyParticlesModule;
import water.client.module.features.SpawnerNotifierModule;
import water.client.module.features.SpawnerProtectModule;
import water.client.module.features.SpearSwapModule;
import water.client.module.features.SprintModule;
import water.client.module.features.StaffDetectorModule;
import water.client.module.features.StorageESPModule;
import water.client.module.features.SwingSpeedModule;
import water.client.module.features.SwordBotModule;
import water.client.module.features.TriggerbotModule;
import water.client.module.features.ViewBobbingModule;
import water.client.module.features.WaterModule;
import water.client.module.features.WeatherNotifierModule;

public class ModuleManager {
  private String string;
  public static final ModuleManager INSTANCE = new ModuleManager();
  private final List<FeatureModule> featureModules;
  private boolean enabled;
  private boolean primaryEnabled;
  private boolean secondaryEnabled;
  private int count;
  private boolean tertiaryEnabled;
  private final FavoriteModules<FeatureModule> favoriteModules;

  public ModuleManager() {
    this.string = "default";
    this.featureModules = new ArrayList<>();
    this.enabled = false;
    this.primaryEnabled = false;
    this.count = 0;
    this.tertiaryEnabled = false;
    this.favoriteModules = new FavoriteModules<>();
  }

  public void init() {
    FeatureCategory.ensureInitialized();
    if (!this.enabled) {
      this.featureModules.add(new WaterModule());
      this.featureModules.add(new HudModule());
      this.featureModules.add(new MusicHUDModule());
      this.featureModules.add(new ConfigShareModule());
      this.featureModules.add(new FriendsModule());
      this.featureModules.add(new UnavailableModule("Elytra Swap", FeatureCategory.COMBAT));
      this.featureModules.add(new AutoTotemModule());
      this.featureModules.add(new ShieldBreakerModule());
      this.featureModules.add(new AnchorMacroModule());
      this.featureModules.add(new UnavailableModule("Mace Swap", FeatureCategory.COMBAT));
      this.featureModules.add(new TriggerbotModule());
      this.featureModules.add(new HoverTotemModule());
      this.featureModules.add(new DoubleAnchorModule());
      this.featureModules.add(new SingleAnchorModule());
      this.featureModules.add(new AutoDoubleHandModule());
      this.featureModules.add(new CrystalMacroModule());
      this.featureModules.add(new HitboxModule());
      this.featureModules.add(new SpearSwapModule());
      this.featureModules.add(new DiscordRpcModule());
      this.featureModules.add(new StorageESPModule());
      this.featureModules.add(new ExtraESPModule());
      this.featureModules.add(new FakeSpawnerModule());
      this.featureModules.add(new FreecamModule());
      this.featureModules.add(new FullBrightModule());
      this.featureModules.add(new CustomGlintModule());
      this.featureModules.add(new LinoZoomModule());
      this.featureModules.add(new LowFireModule());
      this.featureModules.add(new ViewBobbingModule());
      this.featureModules.add(new PlayerESPModule());
      this.featureModules.add(new HoleESPModule());
      this.featureModules.add(new NoRenderModule());
      this.featureModules.add(new JumpCirclesModule());
      this.featureModules.add(new SkyParticlesModule());
      this.featureModules.add(new CosmeticsModule());
      this.featureModules.add(new FpsFixModule());
      this.featureModules.add(new LightDebugModule());
      this.featureModules.add(new SpawnerNotifierModule());
      this.featureModules.add(new FutureDebugV2Module());
      this.featureModules.add(new OriginalLightChunkModule());
      this.featureModules.add(new ByteChunkBetaModule());
      this.featureModules.add(new AutoMineModule());
      this.featureModules.add(new AutoFlyModule());
      this.featureModules.add(new PearlESPModule());
      this.featureModules.add(new OGChunkFinderModule());
      this.featureModules.add(new SwingSpeedModule());
      this.featureModules.add(new NameTagsModule());
      this.featureModules.add(new AutoToolModule());
      this.featureModules.add(new SprintModule());
      this.featureModules.add(new NameProtectModule());
      this.featureModules.add(new FreeLookModule());
      this.featureModules.add(new SkinChangerModule());
      this.featureModules.add(new HomeSetterModule());
      this.featureModules.add(new WeatherNotifierModule());
      this.featureModules.add(new CoordinateSnapperModule());
      this.featureModules.add(new FastPlaceModule());
      this.featureModules.add(new AutoLogModule());
      this.featureModules.add(new AutoTPAModule());
      this.featureModules.add(new ChatMacroModule());
      this.featureModules.add(new HomeMethodModule());
      this.featureModules.add(new StaffDetectorModule());
      this.featureModules.add(new PlayerDetectorModule());
      this.featureModules.add(new OldDonutScoreboardModule());
      this.featureModules.add(new GambleRigModule());
      this.featureModules.add(new FakeTierModule());
      this.featureModules.add(new AntiTrapModule());
      this.featureModules.add(new SpawnerProtectModule());
      this.featureModules.add(new FakeStatsModule());
      this.featureModules.add(new BoneDropperModule());
      this.featureModules.add(new AutoSellModule());
      this.featureModules.add(new AutoHitCrystalModule());
      try {
        Path path =
            MinecraftClient.getInstance().runDirectory.toPath().resolve("water_active_config.txt");
        LinkOption[] linkOptionArray = new LinkOption[0];
        if (Files.exists(path, linkOptionArray)) {
          Charset UTF_8 = StandardCharsets.UTF_8;
          this.string = Files.readString(path, UTF_8).trim();
        }
      } catch (Exception failure) {
        System.err.println("[WaterConfig] active profile: " + failure.getMessage());
      }
      this.featureModules.removeIf(
          featureModule -> {
            FeatureCategory.ensureInitialized();
            return featureModule.getCategory() == FeatureCategory.COMBAT
                && !(featureModule instanceof SingleAnchorModule);
          });
      this.featureModules.addAll(CombatAssistModule.of());
      this.featureModules.add(new SwordBotModule());
      this.featureModules.add(
          new CombatAssistModule(new TpaHereBotModule(), FeatureCategory.DONUT));
      this.enabled = true;
      this.startsWith();
      this.isEnabled();
    }
  }

  public void write() {
    FeatureCategory.ensureInitialized();
    if (this.enabled) {
      if (!this.primaryEnabled) {
        if (this.count > 0) {
          this.tertiaryEnabled = true;
          return;
        }
        this.writeForFeatureModules();
        return;
      }
    }
  }

  public void resetCount() {
    this.count = (this.count + 1);
  }

  public void writeForModuleManager() {
    FeatureCategory.ensureInitialized();
    if (this.count > 0) {
      this.count = (this.count - 1);
    }
    if (this.count == 0) {
      if (this.tertiaryEnabled) {
        this.tertiaryEnabled = false;
        this.writeForFeatureModules();
      }
    }
  }

  public synchronized void writeForFeatureModules() {
    FeatureCategory.ensureInitialized();
    if (this.enabled) {
      if (!this.primaryEnabled) {
        if (!this.secondaryEnabled) {
          Path get = this.resolveForString();
          Path path = get.resolveSibling(get.getFileName().toString() + ".tmp");
          try {
            Path parent = get.getParent();
            FileAttribute[] fileAttributeArray = new FileAttribute[0];
            Files.createDirectories(parent, fileAttributeArray);
            Charset UTF_8 = StandardCharsets.UTF_8;
            OpenOption[] openOptionArray = new OpenOption[0];
            try (BufferedWriter bufferedWriter =
                Files.newBufferedWriter(path, UTF_8, openOptionArray)) {
              bufferedWriter.write("WATER_CONFIG_V2");
              bufferedWriter.newLine();
              for (FeatureModule featureModule : this.featureModules) {
                bufferedWriter.write("MODULE");
                bufferedWriter.write(9);
                String elementCodec = featureModule.getName();
                bufferedWriter.write(this.encodeToString(elementCodec));
                bufferedWriter.write(9);
                bufferedWriter.write(Integer.toString(featureModule.getKeyBind()));
                bufferedWriter.write(9);
                int intValue =
                    featureModule instanceof KeyActivatedModule keyActivatedModule
                        ? keyActivatedModule.getCount()
                        : 0;
                bufferedWriter.write(Integer.toString(intValue));
                bufferedWriter.write(9);
                bufferedWriter.write(Boolean.toString(featureModule.isConfiguredEnabled()));
                bufferedWriter.newLine();
                for (SettingValue settingValue : featureModule.getSettings()) {
                  String string2 = this.getString(settingValue);
                  if (string2 != null) {
                    bufferedWriter.write("SETTING");
                    bufferedWriter.write(9);
                    String elementCodec2 = featureModule.getName();
                    bufferedWriter.write(this.encodeToString(elementCodec2));
                    bufferedWriter.write(9);
                    String name = settingValue.getName();
                    bufferedWriter.write(this.encodeToString(name));
                    bufferedWriter.write(9);
                    bufferedWriter.write(this.encodeToString(string2));
                    bufferedWriter.newLine();
                  }
                }
              }
              for (HudModule.Element SPOTIFY_HUD : HudModule.Element.values()) {
                int[] ifAbsentForELEMENTS = HudModule.computeIfAbsentForELEMENTS(SPOTIFY_HUD);
                bufferedWriter.write("HUDPOS");
                bufferedWriter.write(9);
                bufferedWriter.write(SPOTIFY_HUD.name());
                bufferedWriter.write(9);
                bufferedWriter.write(Integer.toString(ifAbsentForELEMENTS[0]));
                bufferedWriter.write(9);
                bufferedWriter.write(Integer.toString(ifAbsentForELEMENTS[1]));
                bufferedWriter.write(9);
                bufferedWriter.write(
                    Float.toString(HudModule.getOrDefaultForFLOAT_VALUES_BY_ELEMENT(SPOTIFY_HUD)));
                bufferedWriter.newLine();
              }
              for (FeatureModule featureModule2 : this.featureModules) {
                if (featureModule2 instanceof BlockESPModule blockESPModule) {
                  var map = blockESPModule.getMap();
                  for (Entry entry :
                      (java.lang.Iterable<Entry>) (java.lang.Iterable<?>) map.entrySet()) {
                    Identifier id = Registries.BLOCK.getId((Block) entry.getKey());
                    if (id != null) {
                      Color color = (Color) entry.getValue();
                      bufferedWriter.write("BLOCKCOLOR");
                      bufferedWriter.write(9);
                      String text = id.toString();
                      bufferedWriter.write(this.encodeToString(text));
                      bufferedWriter.write(9);
                      bufferedWriter.write(
                          color.getRed()
                              + ","
                              + color.getGreen()
                              + ","
                              + color.getBlue()
                              + ","
                              + color.getAlpha());
                      bufferedWriter.newLine();
                    }
                  }
                }
              }
              for (FeatureModule featureModule3 : this.featureModules) {
                if (featureModule3 instanceof StorageESPModule storageESPModule) {
                  var map2 = storageESPModule.getMap();
                  for (Entry entry2 :
                      (java.lang.Iterable<Entry>) (java.lang.Iterable<?>) map2.entrySet()) {
                    Identifier id2 = Registries.BLOCK.getId((Block) entry2.getKey());
                    if (id2 != null) {
                      Color color2 = (Color) entry2.getValue();
                      bufferedWriter.write("STORAGECOLOR");
                      bufferedWriter.write(9);
                      String text2 = id2.toString();
                      bufferedWriter.write(this.encodeToString(text2));
                      bufferedWriter.write(9);
                      bufferedWriter.write(
                          color2.getRed()
                              + ","
                              + color2.getGreen()
                              + ","
                              + color2.getBlue()
                              + ","
                              + color2.getAlpha());
                      bufferedWriter.newLine();
                    }
                  }
                }
              }
              for (FeatureModule featureModule4 : this.featureModules) {
                if (featureModule4 instanceof ExtraESPModule extraESPModule) {
                  var map3 = extraESPModule.getMap();
                  for (Entry entry3 :
                      (java.lang.Iterable<Entry>) (java.lang.Iterable<?>) map3.entrySet()) {
                    Identifier id3 = Registries.BLOCK.getId((Block) entry3.getKey());
                    if (id3 != null) {
                      Color color3 = (Color) entry3.getValue();
                      bufferedWriter.write("EXTRACOLOR");
                      bufferedWriter.write(9);
                      String text3 = id3.toString();
                      bufferedWriter.write(this.encodeToString(text3));
                      bufferedWriter.write(9);
                      bufferedWriter.write(
                          color3.getRed()
                              + ","
                              + color3.getGreen()
                              + ","
                              + color3.getBlue()
                              + ","
                              + color3.getAlpha());
                      bufferedWriter.newLine();
                    }
                  }
                }
              }
            }
            AtomicConfigFiles.readString(path, get, ModuleManager::validConfig);
          } catch (Throwable failure) {
            System.err.println("[WaterConfig] save failed: " + failure.getMessage());
            try {
              Files.deleteIfExists(path);
            } catch (IOException failure2) {
            }
          }
          return;
        }
      }
    }
  }

  public void startsWith() {
    FeatureCategory.ensureInitialized();
    Path get = this.resolveForString();
    if (AtomicConfigFiles.matchesPath(get)) {
      this.secondaryEnabled = false;
      this.primaryEnabled = true;
      try {
        var list = AtomicConfigFiles.readString(get, ModuleManager::validConfig).lines().toList();
        HashSet hashSet = new HashSet();
        for (String text : (java.lang.Iterable<String>) (java.lang.Iterable<?>) list) {
          if (ConfigAliases.canComputeString(text, hashSet)
              && text != null
              && !text.isBlank()
              && !"WATER_CONFIG_V2".equals(text)) {
            if (text.startsWith("MODULE\t")) {
              this.setCount(text);
            } else if (text.startsWith("SETTING\t")) {
              this.computeStringWithString(text);
            } else if (text.startsWith("HUDPOS\t")) {
              this.resetTertiaryEnabled(text);
            } else if (text.startsWith("BLOCKCOLOR\t")) {
              this.getDecoder(text);
            } else if (text.startsWith("STORAGECOLOR\t")) {
              this.getDecoderForBLOCK(text);
            } else if (text.startsWith("EXTRACOLOR\t")) {
              this.getDecoderForFeatureModules(text);
            } else {
              this.setCountWithString(text);
            }
          }
        }
      } catch (Throwable failure) {
        this.secondaryEnabled = true;
        System.err.println(
            "[WaterConfig] load failed; preserving existing file: " + failure.getMessage());
      } finally {
        this.primaryEnabled = false;
      }
    }
  }

  private static boolean validConfig(String text) {
    FeatureCategory.ensureInitialized();
    return text != null && !text.isBlank()
        ? text.lines()
            .anyMatch(
                text2 -> {
                  FeatureCategory.ensureInitialized();
                  return text2.startsWith("MODULE\t")
                      ? text2.split("\t", -1).length == 5
                      : !text2.startsWith("SETTING\t")
                          && text2.matches("[^:]+:-?\\d+:-?\\d+:(true|false)");
                })
        : false;
  }

  private void isEnabled() {
    FeatureCategory.ensureInitialized();
    for (FeatureModule featureModule : this.featureModules) {
      if (featureModule != null && featureModule.isEnabled()) {
        if (featureModule instanceof DiscordRpcModule) {
          try {
            featureModule.onEnable();
          } catch (Throwable failure) {
            WaterRuntime.logger.warn("Could not restore Discord RPC", failure);
          }
        } else {
          this.favoriteModules.applyFavoriteModules(featureModule);
        }
      }
    }
  }

  public void remove(FeatureModule featureModule) {
    this.favoriteModules.remove(featureModule);
  }

  private void resetTertiaryEnabled(String text) {
    FeatureCategory.ensureInitialized();
    try {
      String[] textArray = text.split("\t");
      if (textArray.length < 4) {
        return;
      }
      HudModule.Element SPOTIFY_HUD = HudModule.Element.valueOf(textArray[1]);
      int intValue = Integer.parseInt(textArray[2]);
      int intValue2 = Integer.parseInt(textArray[3]);
      HudModule.resetTertiaryEnabled(SPOTIFY_HUD, intValue, intValue2);
      HudModule.isFinite(
          SPOTIFY_HUD, textArray.length >= 5 ? Float.parseFloat(textArray[4]) : 1.0F);
    } catch (Exception failure) {
    }
  }

  private void getDecoder(String text) {
    FeatureCategory.ensureInitialized();
    try {
      String[] textArray = text.split("\t");
      if (textArray.length < 3) {
        return;
      }
      String text2 = textArray[1];
      String decoderWithString = this.getDecoderWithString(text2);
      String[] textArray2 = textArray[2].split(",");
      if (textArray2.length < 4) {
        return;
      }
      int intValue = Integer.parseInt(textArray2[0].trim());
      int intValue2 = Integer.parseInt(textArray2[1].trim());
      int intValue3 = Integer.parseInt(textArray2[2].trim());
      int intValue4 = Integer.parseInt(textArray2[3].trim());
      Identifier id = Identifier.tryParse(decoderWithString);
      if (id == null) {
        return;
      }
      Block block = Registries.BLOCK.get(id);
      if (block == null || block == Blocks.AIR) {
        return;
      }
      for (FeatureModule featureModule : this.featureModules) {
        if (featureModule instanceof BlockESPModule blockESPModule) {
          var map = blockESPModule.getMap();
          map.put(block, new Color(intValue, intValue2, intValue3, intValue4));
          blockESPModule.clear(map);
        }
      }
    } catch (Exception failure) {
    }
  }

  private void getDecoderForBLOCK(String text) {
    FeatureCategory.ensureInitialized();
    try {
      String[] textArray = text.split("\t");
      if (textArray.length < 3) {
        return;
      }
      String text2 = textArray[1];
      String decoderWithString = this.getDecoderWithString(text2);
      String[] textArray2 = textArray[2].split(",");
      if (textArray2.length < 4) {
        return;
      }
      int intValue = Integer.parseInt(textArray2[0].trim());
      int intValue2 = Integer.parseInt(textArray2[1].trim());
      int intValue3 = Integer.parseInt(textArray2[2].trim());
      int intValue4 = Integer.parseInt(textArray2[3].trim());
      Identifier id = Identifier.tryParse(decoderWithString);
      if (id == null) {
        return;
      }
      Block val$block = Registries.BLOCK.get(id);
      if (val$block == null || val$block == Blocks.AIR) {
        return;
      }
      for (FeatureModule featureModule : this.featureModules) {
        if (featureModule instanceof StorageESPModule storageESPModule) {
          storageESPModule.resetTertiaryEnabled(
              val$block, new Color(intValue, intValue2, intValue3, intValue4));
        }
      }
    } catch (Exception failure) {
    }
  }

  private void getDecoderForFeatureModules(String text) {
    FeatureCategory.ensureInitialized();
    try {
      String[] textArray = text.split("\t");
      if (textArray.length < 3) {
        return;
      }
      String text2 = textArray[1];
      String decoderWithString = this.getDecoderWithString(text2);
      String[] textArray2 = textArray[2].split(",");
      if (textArray2.length < 4) {
        return;
      }
      int intValue = Integer.parseInt(textArray2[0].trim());
      int intValue2 = Integer.parseInt(textArray2[1].trim());
      int intValue3 = Integer.parseInt(textArray2[2].trim());
      int intValue4 = Integer.parseInt(textArray2[3].trim());
      Identifier id = Identifier.tryParse(decoderWithString);
      if (id == null) {
        return;
      }
      Block block = Registries.BLOCK.get(id);
      if (block == null || block == Blocks.AIR) {
        return;
      }
      for (FeatureModule featureModule : this.featureModules) {
        if (featureModule instanceof ExtraESPModule extraESPModule) {
          var map = extraESPModule.getMap();
          map.put(block, new Color(intValue, intValue2, intValue3, intValue4));
          extraESPModule.clear(map);
        }
      }
    } catch (Exception failure) {
    }
  }

  public String getString() {
    return this.string;
  }

  public void isBlank(String text) {
    FeatureCategory.ensureInitialized();
    this.string = (text != null && !text.isBlank() ? text.trim() : "default");
    try {
      Path path =
          MinecraftClient.getInstance().runDirectory.toPath().resolve("water_active_config.txt");
      String string3 = this.string;
      Charset UTF_8 = StandardCharsets.UTF_8;
      OpenOption[] openOptionArray = new OpenOption[0];
      Files.writeString(path, string3, UTF_8, openOptionArray);
    } catch (Exception failure) {
      System.err.println("[WaterConfig] active profile save: " + failure.getMessage());
    }
  }

  public boolean isPrimaryEnabled() {
    return this.primaryEnabled;
  }

  public List<FeatureModule> getFeatureModules() {
    return this.featureModules;
  }

  public List<FeatureModule> getFeatureCategory(FeatureCategory featureCategory) {
    ArrayList arrayList = new ArrayList();
    FeatureCategory.ensureInitialized();
    for (FeatureModule featureModule : this.featureModules) {
      try {
        if (featureModule != null && featureModule.getCategory() == featureCategory) {
          arrayList.add(featureModule);
        }
      } catch (Throwable failure) {
      }
    }
    FeatureModule.ensureInitialized();
    return arrayList;
  }

  public FeatureModule computeString(String text) {
    FeatureCategory.ensureInitialized();
    if (text != null && !text.isBlank()) {
      if (text.equalsIgnoreCase("Tuff Chunk Finder")) {
        text = "Tuff Chunk V2";
      }
      for (FeatureModule featureModule : this.featureModules) {
        try {
          if (featureModule != null) {
            String elementCodec = featureModule.getName();
            if (elementCodec != null
                && ConfigAliases.computeString(elementCodec)
                    .equals(ConfigAliases.computeString(text))) {
              return featureModule;
            }
          }
        } catch (Throwable failure) {
        }
      }
      return null;
    } else {
      return null;
    }
  }

  public Path resolve() {
    return this.resolveForString();
  }

  public boolean isRegularFile(Path path) {
    FeatureCategory.ensureInitialized();
    if (path != null) {
      LinkOption[] linkOptionArray = new LinkOption[0];
      if (Files.isRegularFile(path, linkOptionArray)) {
        Path path2 = this.resolveForString();
        try {
          Path parent = path2.getParent();
          FileAttribute[] fileAttributeArray = new FileAttribute[0];
          Files.createDirectories(parent, fileAttributeArray);
          CopyOption[] copyOptionArray = new CopyOption[] {StandardCopyOption.REPLACE_EXISTING};
          Files.copy(path, path2, copyOptionArray);
          this.startsWith();
          return true;
        } catch (Throwable failure) {
          System.err.println("[WaterConfig] apply failed: " + failure.getMessage());
          return false;
        }
      }
    }
    return false;
  }

  public void onTick() {
    FeatureCategory.ensureInitialized();
    MinecraftClient instance = MinecraftClient.getInstance();
    HudMarkers.INSTANCE.clear(instance.world);
    if (instance.player != null && instance.world != null) {
      var favoriteModules2 = this.favoriteModules;
      Predicate<FeatureModule> predicate = FeatureModule::isEnabled;
      Consumer consumer =
          value -> {
            try {
              ((water.client.module.FeatureModule) value).onEnable();
            } catch (Throwable failure) {
              WaterRuntime.logger.error(
                  "Failed to restore module {} after joining the world",
                  ((water.client.module.FeatureModule) value).getName(),
                  failure);
              FeatureModule featureModule = (water.client.module.FeatureModule) value;
              this.resetPrimaryEnabled(featureModule);
            }
          };
      favoriteModules2.remove(predicate, consumer);
      boolean flag =
          this.featureModules.stream()
              .anyMatch(
                  featureModule2 -> {
                    FeatureCategory.ensureInitialized();
                    return featureModule2 instanceof CrystalMacroModule
                        && featureModule2.isEnabled();
                  });
      for (FeatureModule featureModule3 : this.featureModules) {
        if (featureModule3.isEnabled()) {
          if (flag
              && (featureModule3 instanceof InstantAutoCrystalModule
                  || featureModule3 instanceof AutoHitCrystalModule
                  || featureModule3 instanceof TriggerbotModule)) {
            if (featureModule3 instanceof KeyActivatedModule keyActivatedModule) {
              DeferredCombatAction.updatePendingAction(keyActivatedModule);
            }
          } else {
            try {
              featureModule3.onTick();
            } catch (Throwable failure2) {
              WaterRuntime.logger.error(
                  "Module {} stopped after a tick error", featureModule3.getName(), failure2);
              this.resetPrimaryEnabled(featureModule3);
            }
          }
        }
      }
    }
  }

  public void isEnabled(MatrixStack matrixStack, float capturedTickDelta) {
    FeatureCategory.ensureInitialized();
    for (FeatureModule featureModule : this.featureModules) {
      if (featureModule.isEnabled()
          && !(featureModule instanceof ExtraESPModule)
          && !(featureModule instanceof StorageESPModule)) {
        try {
          featureModule.onRender(matrixStack, capturedTickDelta);
        } catch (Throwable failure) {
          this.resetPrimaryEnabled(featureModule);
        }
      }
    }
    Class<ExtraESPModule> value = ExtraESPModule.class;
    this.isEnabled(value, matrixStack, capturedTickDelta);
    Class<StorageESPModule> value2 = StorageESPModule.class;
    this.isEnabled(value2, matrixStack, capturedTickDelta);
  }

  private void isEnabled(Class type, MatrixStack matrixStack, float floatValue) {
    FeatureCategory.ensureInitialized();
    for (FeatureModule featureModule : this.featureModules) {
      if (featureModule.isEnabled() && type.isInstance(featureModule)) {
        try {
          featureModule.onRender(matrixStack, floatValue);
        } catch (Throwable failure) {
          this.resetPrimaryEnabled(featureModule);
        }
      }
    }
  }

  private void resetPrimaryEnabled(FeatureModule featureModule) {
    try {
      featureModule.resetPrimaryEnabled();
      featureModule.onDisable();
      this.writeForFeatureModules();
    } catch (Throwable failure) {
    }
  }

  public void isEnabled(Packet<?> packet) {
    FeatureCategory.ensureInitialized();
    for (FeatureModule featureModule : this.featureModules) {
      if (featureModule.isEnabled()) {
        featureModule.onPacketReceive(packet);
      }
    }
  }

  public boolean isEnabledForFeatureModules(Packet<?> packet) {
    FeatureCategory.ensureInitialized();
    for (FeatureModule featureModule : this.featureModules) {
      if (featureModule.isEnabled()) {
        try {
          featureModule.onPacketSend(packet);
        } catch (Exception failure) {
        }
      }
    }
    return false;
  }

  private Path resolveForString() {
    String text;
    label17:
    {
      FeatureCategory.ensureInitialized();
      if (this.string != null) {
        if (!this.string.isBlank()) {
          text = this.string;
          break label17;
        }
      }
      text = "default";
    }
    String text3 = text.equals("default") ? "water_config.txt" : "water_config_" + text + ".txt";
    return MinecraftClient.getInstance().runDirectory.toPath().resolve(text3);
  }

  private void setCount(String text) {
    FeatureCategory.ensureInitialized();
    String[] textArray = text.split("\t", 5);
    if (textArray.length >= 5) {
      String text2 = textArray[1];
      FeatureModule string2 = this.computeString(this.getDecoderWithString(text2));
      if (string2 != null) {
        try {
          string2.setKeyBind(Integer.parseInt(textArray[2]));
          if (string2 instanceof KeyActivatedModule keyActivatedModule) {
            keyActivatedModule.setCount(Integer.parseInt(textArray[3]));
          }
          string2.updateEnabledForModuleSettings(Boolean.parseBoolean(textArray[4]));
        } catch (Exception failure) {
        }
      }
    }
  }

  private void computeStringWithString(String text) {
    FeatureCategory.ensureInitialized();
    String[] textArray = text.split("\t", 4);
    if (textArray.length >= 4) {
      String text2 = textArray[1];
      FeatureModule string2 = this.computeString(this.getDecoderWithString(text2));
      if (string2 != null) {
        String text4 = textArray[2];
        text2 = this.getDecoderWithString(text4);
        ModuleManager moduleManager = this;
        SettingValue settingValues = this.getSettingValues(string2, text2);
        if (settingValues != null) {
          text4 = textArray[3];
          text2 = this.getDecoderWithString(text4);
          moduleManager = this;
          this.setValue(settingValues, text2);
        }
      }
    }
  }

  private void setCountWithString(String text) {
    FeatureCategory.ensureInitialized();
    String[] textArray = text.split(":", 4);
    if (textArray.length >= 2) {
      FeatureModule string2 = this.computeString(textArray[0]);
      if (string2 != null) {
        try {
          if (textArray.length >= 2) {
            string2.setKeyBind(Integer.parseInt(textArray[1]));
          }
          if (textArray.length >= 3 && string2 instanceof KeyActivatedModule keyActivatedModule) {
            keyActivatedModule.setCount(Integer.parseInt(textArray[2]));
          }
          if (textArray.length >= 4) {
            string2.updateEnabledForModuleSettings(Boolean.parseBoolean(textArray[3]));
          }
        } catch (Exception failure) {
        }
      }
    }
  }

  private SettingValue getSettingValues(FeatureModule featureModule, String headAccessory) {
    FeatureCategory.ensureInitialized();
    for (SettingValue settingValue : featureModule.getSettings()) {
      if (settingValue.matchesName(headAccessory)) {
        return settingValue;
      }
    }
    return null;
  }

  private String getString(SettingValue settingValue) {
    FeatureCategory.ensureInitialized();
    Object value = settingValue.getValue();
    if (settingValue instanceof BlockSelectionSetting blockSelectionSetting) {
      return this.getAppend(blockSelectionSetting);
    } else if (settingValue instanceof EntitySelectionSetting entitySelectionSetting) {
      return this.getAppend(entitySelectionSetting);
    } else if (settingValue instanceof MultiSelectionSetting multiSelectionSetting) {
      var value2 = multiSelectionSetting.getValue();
      return this.getAppend(value2);
    } else if (settingValue instanceof TextValueSetting textValueSetting) {
      return textValueSetting.getString();
    } else if (value instanceof Boolean flag) {
      return Boolean.toString(flag);
    } else if (value instanceof Float floatValue) {
      return Float.toString(floatValue);
    } else if (value instanceof Integer intValue) {
      return Integer.toString(intValue);
    } else if (value instanceof Double doubleValue) {
      return Double.toString(doubleValue);
    } else if (value instanceof String text) {
      return text;
    } else {
      return value instanceof Color color
          ? color.getRed() + "," + color.getGreen() + "," + color.getBlue() + "," + color.getAlpha()
          : null;
    }
  }

  private void setValue(SettingValue settingValue, String value) {
    FeatureCategory.ensureInitialized();
    Object value2 = settingValue.getValue();
    try {
      if (settingValue instanceof BlockSelectionSetting blockSelectionSetting) {
        blockSelectionSetting.setValue(this.isBlankForBLOCK(value));
        return;
      }
      if (settingValue instanceof EntitySelectionSetting entitySelectionSetting) {
        entitySelectionSetting.setValue(this.isBlankForENTITY_TYPE(value));
        return;
      }
      if (settingValue instanceof MultiSelectionSetting multiSelectionSetting) {
        multiSelectionSetting.setValue(this.isBlankWithString(value));
        return;
      }
      if (settingValue instanceof TextValueSetting textValueSetting) {
        textValueSetting.setValue(value);
        return;
      }
      if (value2 instanceof Boolean) {
        settingValue.setValue(Boolean.parseBoolean(value));
        return;
      }
      if (value2 instanceof Float) {
        settingValue.setValue(Float.parseFloat(value));
        return;
      }
      if (value2 instanceof Integer) {
        settingValue.setValue(Math.round(Float.parseFloat(value)));
        return;
      }
      if (value2 instanceof Double) {
        settingValue.setValue(Double.parseDouble(value));
        return;
      }
      if (value2 instanceof String) {
        settingValue.setValue(value);
        return;
      }
      if (value2 instanceof Color color) {
        Color startsWith2 = this.getStartsWith(value, color);
        if (startsWith2 != null) {
          settingValue.setValue(startsWith2);
        }
      }
    } catch (Exception failure) {
    }
  }

  private Color getStartsWith(String text, Color color) {
    FeatureCategory.ensureInitialized();
    if (text == null) {
      return color;
    }
    String text2 = text.trim();
    if (text2.isEmpty()) {
      return color;
    }
    try {
      if (text2.startsWith("#")) {
        String text3 = text2.substring(1).trim();
        long longValue = Long.parseLong(text3, 16);
        if (text3.length() == 6) {
          return new Color(
              (int) (longValue >> 16 & 255L),
              (int) (longValue >> 8 & 255L),
              (int) (longValue & 255L),
              color == null ? 255 : color.getAlpha());
        }
        if (text3.length() == 8) {
          return new Color(
              (int) (longValue >> 16 & 255L),
              (int) (longValue >> 8 & 255L),
              (int) (longValue & 255L),
              (int) (longValue >> 24 & 255L));
        }
      }
      if (text2.startsWith("java.awt.Color")) {
        text2 =
            text2
                .replace("java.awt.Color", "")
                .replace("[", "")
                .replace("]", "")
                .replace("r=", "")
                .replace("g=", "")
                .replace("b=", "")
                .replace("a=", "");
      }
      String[] textArray = text2.split(",");
      if (textArray.length >= 3) {
        int intValue = Integer.parseInt(textArray[0].trim());
        ModuleManager moduleManager = this;
        int intValue2 = this.max(intValue);
        int intValue3 = Integer.parseInt(textArray[1].trim());
        moduleManager = this;
        int intValue4 = this.max(intValue3);
        int intValue5 = Integer.parseInt(textArray[2].trim());
        moduleManager = this;
        int intValue6 = this.max(intValue5);
        int intValue7;
        if (textArray.length >= 4) {
          int intValue8 = Integer.parseInt(textArray[3].trim());
          moduleManager = this;
          intValue7 = this.max(intValue8);
        } else {
          intValue7 = color == null ? 255 : color.getAlpha();
        }
        return new Color(intValue2, intValue4, intValue6, intValue7);
      }
    } catch (Exception failure) {
    }
    return color;
  }

  private int max(int intValue) {
    return Math.max(0, Math.min(255, intValue));
  }

  private String getAppend(BlockSelectionSetting blockSelectionSetting) {
    StringBuilder builder = new StringBuilder();
    FeatureCategory.ensureInitialized();
    for (Block value : blockSelectionSetting.unmodifiableSet()) {
      Identifier id = Registries.BLOCK.getId(value);
      if (id != null) {
        if (!builder.isEmpty()) {
          builder.append(',');
        }
        builder.append(id);
      }
    }
    return builder.toString();
  }

  private Set isBlankForBLOCK(String text) {
    FeatureCategory.ensureInitialized();
    LinkedHashSet linkedHashSet = new LinkedHashSet();
    if (text != null && !text.isBlank()) {
      for (String text2 : text.split(",")) {
        String id = text2.trim();
        if (!id.isEmpty()) {
          Identifier id2 = Identifier.tryParse(id);
          if (id2 != null) {
            Block block = Registries.BLOCK.get(id2);
            if (block != null) {
              linkedHashSet.add(block);
            }
          }
        }
      }
      return linkedHashSet;
    } else {
      return linkedHashSet;
    }
  }

  private String getAppend(EntitySelectionSetting entitySelectionSetting) {
    StringBuilder builder = new StringBuilder();
    FeatureCategory.ensureInitialized();
    for (EntityType value : entitySelectionSetting.unmodifiableSet()) {
      Identifier id = Registries.ENTITY_TYPE.getId(value);
      if (id != null) {
        if (!builder.isEmpty()) {
          builder.append(',');
        }
        builder.append(id);
      }
    }
    return builder.toString();
  }

  private Set isBlankForENTITY_TYPE(String text) {
    FeatureCategory.ensureInitialized();
    LinkedHashSet linkedHashSet = new LinkedHashSet();
    if (text != null && !text.isBlank()) {
      for (String text2 : text.split(",")) {
        String id = text2.trim();
        if (!id.isEmpty()) {
          Identifier id2 = Identifier.tryParse(id);
          if (id2 != null && Registries.ENTITY_TYPE.containsId(id2)) {
            linkedHashSet.add(Registries.ENTITY_TYPE.get(id2));
          }
        }
      }
      return linkedHashSet;
    } else {
      return linkedHashSet;
    }
  }

  private String getAppend(Set set) {
    StringBuilder builder = new StringBuilder();
    FeatureCategory.ensureInitialized();
    for (String text : (java.lang.Iterable<String>) (java.lang.Iterable<?>) set) {
      if (text != null && !text.isEmpty()) {
        if (!builder.isEmpty()) {
          builder.append(',');
        }
        builder.append(text);
      }
    }
    return builder.toString();
  }

  private Set isBlankWithString(String text) {
    FeatureCategory.ensureInitialized();
    LinkedHashSet linkedHashSet = new LinkedHashSet();
    if (text != null && !text.isBlank()) {
      for (String text2 : text.split(",")) {
        String text3 = text2.trim();
        if (!text3.isEmpty()) {
          linkedHashSet.add(text3);
        }
      }
      return linkedHashSet;
    } else {
      return linkedHashSet;
    }
  }

  private String encodeToString(String text) {
    return Base64.getEncoder().encodeToString(text.getBytes(StandardCharsets.UTF_8));
  }

  private String getDecoderWithString(String text) {
    FeatureCategory.ensureInitialized();
    if (text != null && !text.isEmpty()) {
      try {
        return new String(Base64.getDecoder().decode(text), StandardCharsets.UTF_8);
      } catch (IllegalArgumentException failure) {
        return text;
      }
    } else {
      return "";
    }
  }

  public static void ensureInitialized() {}
}
