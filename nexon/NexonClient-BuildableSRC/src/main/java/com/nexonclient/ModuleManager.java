package com.nexonclient;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.nexonclient.modules.BlockListSetting;
import com.nexonclient.modules.IconListSetting;
import com.nexonclient.modules.Module;
import com.nexonclient.modules.Setting;
import com.nexonclient.modules.client.ChatMacroModule;
import com.nexonclient.modules.client.JumpCirclesModule;
import com.nexonclient.modules.combat.AimAssistModule;
import com.nexonclient.modules.combat.AnchorMacroModule;
import com.nexonclient.modules.combat.AntiKnockbackModule;
import com.nexonclient.modules.combat.AntiTrapModuleWrapper;
import com.nexonclient.modules.combat.AutoClickerModule;
import com.nexonclient.modules.combat.AutoCrystalModule;
import com.nexonclient.modules.combat.AutoInventoryTotemModule;
import com.nexonclient.modules.combat.AutoPotModule;
import com.nexonclient.modules.combat.AutoTotemModule;
import com.nexonclient.modules.combat.BurrowModule;
import com.nexonclient.modules.combat.CriticalsModule;
import com.nexonclient.modules.combat.DoubleAnchorModule;
import com.nexonclient.modules.combat.ElytraSwapModule;
import com.nexonclient.modules.combat.FastUseModule;
import com.nexonclient.modules.combat.HitBoxModule;
import com.nexonclient.modules.combat.HoverTotemModule;
import com.nexonclient.modules.combat.KillAuraModule;
import com.nexonclient.modules.combat.MaceBomberModule;
import com.nexonclient.modules.combat.MaceSwapModule;
import com.nexonclient.modules.combat.NoFallModule;
import com.nexonclient.modules.combat.ReachModule;
import com.nexonclient.modules.combat.ShieldBreakerModule;
import com.nexonclient.modules.combat.SurroundModule;
import com.nexonclient.modules.combat.TriggerbotModule;
import com.nexonclient.modules.combat.VelocityModule;
import com.nexonclient.modules.misc.ActivitySensorModule;
import com.nexonclient.modules.misc.ArmorTrimHiderModule;
import com.nexonclient.modules.misc.AutoTpaModule;
import com.nexonclient.modules.misc.BlockNotifierModule;
import com.nexonclient.modules.misc.CoordSnapperModule;
import com.nexonclient.modules.misc.FakePayModule;
import com.nexonclient.modules.misc.FakeRolesModule;
import com.nexonclient.modules.misc.FakeScoreboardModule;
import com.nexonclient.modules.misc.FakeStatsModule;
import com.nexonclient.modules.misc.GambleRiggerModule;
import com.nexonclient.modules.misc.KeyStrokesModule;
import com.nexonclient.modules.misc.NameProtectModule;
import com.nexonclient.modules.misc.RadarModule;
import com.nexonclient.modules.misc.SilentHomeSetModule;
import com.nexonclient.modules.misc.SkinProtectModule;
import com.nexonclient.modules.misc.SpawnerProtectModule;
import com.nexonclient.modules.misc.StaffDetectorModule;
import com.nexonclient.modules.misc.SusChunkFinderModuleWrapper;
import com.nexonclient.modules.misc.SwingSpeedModule;
import com.nexonclient.modules.misc.WeatherNotifierModule;
import com.nexonclient.modules.render.AmethystEspModule;
import com.nexonclient.modules.render.BlockEntityEspModule;
import com.nexonclient.modules.render.BlockEspModule;
import com.nexonclient.modules.render.CustomFovModule;
import com.nexonclient.modules.render.ESPModule;
import com.nexonclient.modules.render.FreecamModuleWrapper;
import com.nexonclient.modules.render.FreelookModuleWrapper;
import com.nexonclient.modules.render.FullbrightModule;
import com.nexonclient.modules.render.HoleESPModule;
import com.nexonclient.modules.render.HudModule;
import com.nexonclient.modules.render.NameTagsModuleWrapper;
import com.nexonclient.modules.render.PlayerESPModuleWrapper;
import com.nexonclient.modules.render.RegionMapModule;
import com.nexonclient.modules.render.SpawnerBeamModule;
import com.nexonclient.modules.render.SpawnerNametagsModule;
import com.nexonclient.modules.render.SpotifyHUDModule;
import com.nexonclient.modules.render.StaffHudModule;
import com.nexonclient.modules.render.StorageESPModule;
import com.nexonclient.modules.render.TargetHudModule;
import com.nexonclient.modules.render.TrajectoriesModule;
import com.nexonclient.modules.render.ZoomModule;
import com.nexonclient.modules.visuals.AmbientParticlesModule;
import com.nexonclient.modules.visuals.CrystalParticlesModule;
import com.nexonclient.modules.visuals.CustomGlintModule;
import com.nexonclient.modules.visuals.FakeElytraModule;
import com.nexonclient.modules.visuals.HitBubblesModule;
import com.nexonclient.modules.visuals.HitParticlesModule;
import com.nexonclient.modules.visuals.MotionBlurModule;
import com.nexonclient.modules.visuals.TotemParticlesModule;
import com.nexonclient.modules.visuals.TrailsModule;
import java.io.Reader;
import java.io.Writer;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Stream;

public final class ModuleManager {
   private static final Path CONFIG = NexonClient.configDirectory().resolve("modules.json");
   private static final Path PROFILES = NexonClient.configDirectory().resolve("profiles");
   private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
   private static final Set<String> MAINTENANCE = Set.of("Burrow", "Fake Roles", "Fake Stats", "Spawner Protect", "Gamble Rigger");
   private final List<Module> modules = new ArrayList<>();

   public ModuleManager() {
      this.registerDefaults();

      for (Module module : this.modules) {
         module.setUnderMaintenance(MAINTENANCE.contains(module.getName()));
      }

      this.load();
   }

   private void registerDefaults() {
      this.addModule(new AntiTrapModuleWrapper());
      this.addModule(new AutoCrystalModule());
      this.addModule(new AutoTotemModule());
      this.addModule(new TriggerbotModule());
      this.addModule(new HitBoxModule());
      this.addModule(new ShieldBreakerModule());
      this.addModule(new FastUseModule());
      this.addModule(new CriticalsModule());
      this.addModule(new VelocityModule());
      this.addModule(new KillAuraModule());
      this.addModule(new AimAssistModule());
      this.addModule(new AutoClickerModule());
      this.addModule(new AutoPotModule());
      this.addModule(new ReachModule());
      this.addModule(new NoFallModule());
      this.addModule(new SurroundModule());
      this.addModule(new AntiKnockbackModule());
      this.addModule(new BurrowModule());
      this.addModule(new StaffDetectorModule());
      this.addModule(new SwingSpeedModule());
      this.addModule(new FakePayModule());
      this.addModule(new KeyStrokesModule());
      this.addModule(new RadarModule());
      this.addModule(new FakeScoreboardModule());
      this.addModule(new SilentHomeSetModule());
      this.addModule(new ZoomModule());
      this.addModule(new CustomFovModule());
      this.addModule(new AnchorMacroModule());
      this.addModule(new DoubleAnchorModule());
      this.addModule(new AutoInventoryTotemModule());
      this.addModule(new ElytraSwapModule());
      this.addModule(new HoverTotemModule());
      this.addModule(new MaceSwapModule());
      this.addModule(new MaceBomberModule());
      this.addModule(new AutoTpaModule());
      this.addModule(new WeatherNotifierModule());
      this.addModule(new CoordSnapperModule());
      this.addModule(new NameProtectModule());
      this.addModule(new SkinProtectModule());
      this.addModule(new FakeRolesModule());
      this.addModule(new FakeStatsModule());
      this.addModule(new ArmorTrimHiderModule());
      this.addModule(new CustomGlintModule());
      this.addModule(new FakeElytraModule());
      this.addModule(new SpawnerProtectModule());
      this.addModule(new GambleRiggerModule());
      this.addModule(new RegionMapModule());
      this.addModule(new HitParticlesModule());
      this.addModule(new HitBubblesModule());
      this.addModule(new TotemParticlesModule());
      this.addModule(new CrystalParticlesModule());
      this.addModule(new AmbientParticlesModule());
      this.addModule(new TrailsModule());
      this.addModule(new MotionBlurModule());
      this.addModule(new ChatMacroModule());
      this.addModule(new JumpCirclesModule());
      this.addModule(new StorageESPModule());
      this.addModule(new FreecamModuleWrapper());
      this.addModule(new FreelookModuleWrapper());
      this.addModule(new BlockEspModule());
      this.addModule(new FullbrightModule());
      this.addModule(new ESPModule());
      this.addModule(new PlayerESPModuleWrapper());
      this.addModule(new HoleESPModule());
      this.addModule(new AmethystEspModule());
      this.addModule(new NameTagsModuleWrapper());
      this.addModule(new SusChunkFinderModuleWrapper());
      this.addModule(new BlockEntityEspModule());
      this.addModule(new SpawnerNametagsModule());
      this.addModule(new SpawnerBeamModule());
      this.addModule(new ActivitySensorModule());
      this.addModule(new BlockNotifierModule());
      this.addModule(new TrajectoriesModule());
      this.addModule(new SpotifyHUDModule());
      this.addModule(new HudModule());
      this.addModule(new TargetHudModule());
      this.addModule(new StaffHudModule());
   }

   private void addModule(Module module) {
      this.modules.add(module);
   }

   public List<Module> getModules() {
      return List.copyOf(this.modules);
   }

   public List<Module> getModules(String category) {
      return this.modules.stream().filter(m -> m.getCategory().equals(category)).toList();
   }

   public Optional<Module> find(String name) {
      return this.modules.stream().filter(m -> m.getName().equals(name)).findFirst();
   }

   public void toggleModule(String name) {
      this.find(name).ifPresent(module -> this.setEnabled(module, !module.isEnabled()));
   }

   public void setEnabled(Module module, boolean enabled) {
      if (!enabled || !module.isUnderMaintenance()) {
         module.setEnabled(enabled);
         System.out.println("[Nexon Client] Module " + module.getName() + (enabled ? " enabled" : " disabled"));
         this.save();
      }
   }

   public void load() {
      if (Files.exists(CONFIG)) {
         try (Reader reader = Files.newBufferedReader(CONFIG)) {
            this.apply(JsonParser.parseReader(reader));
         } catch (Exception var6) {
            System.out.println("[Nexon Client] Could not load modules.json: " + var6.getMessage());
         }
      }
   }

   private void apply(JsonElement root) {
      if (root.isJsonArray()) {
         for (JsonElement element : root.getAsJsonArray()) {
            if (element.isJsonObject()) {
               JsonObject object = element.getAsJsonObject();
               String name = object.has("name") ? object.get("name").getAsString() : "";
               this.find(name).ifPresent(module -> {
                  if (object.has("settings") && object.get("settings").isJsonArray()) {
                     for (JsonElement settingElement : object.getAsJsonArray("settings")) {
                        if (settingElement.isJsonObject()) {
                           JsonObject settingObject = settingElement.getAsJsonObject();
                           String settingName = settingObject.has("name") ? settingObject.get("name").getAsString() : "";
                           JsonElement valueElement = settingObject.get("value");
                           if (valueElement != null && !valueElement.isJsonNull()) {
                              for (Setting<?> setting : module.getSettings()) {
                                 if (setting.getName().equals(settingName)) {
                                    applySettingValue(setting, valueElement);
                                    break;
                                 }
                              }
                           }
                        }
                     }
                  }

                  if (object.has("favorite")) {
                     module.setFavorite(object.get("favorite").getAsBoolean());
                  }

                  if (object.has("enabled")) {
                     module.setEnabled(object.get("enabled").getAsBoolean());
                  }
               });
            }
         }
      }
   }

   private static void applySettingValue(Setting<?> setting, JsonElement value) {
      if (!(setting instanceof BlockListSetting) && !(setting instanceof IconListSetting)) {
         Object current = setting.getValue();
         if (current instanceof Boolean) {
            ((Setting<Boolean>)setting).setValue(value.getAsBoolean());
         } else if (current instanceof Float) {
            ((Setting<Float>)setting).setValue(value.getAsFloat());
         } else if (current instanceof Integer) {
            ((Setting<Integer>)setting).setValue(value.getAsInt());
         } else if (current instanceof String) {
            ((Setting<String>)setting).setValue(value.getAsString());
         }
      } else {
         setting.fromJson(value);
      }
   }

   public void save() {
      try {
         Files.createDirectories(CONFIG.getParent());
         this.write(CONFIG);
      } catch (Exception var2) {
         System.out.println("[Nexon Client] Could not save modules.json: " + var2.getMessage());
      }
   }

   private void write(Path path) throws Exception {
      try (Writer writer = Files.newBufferedWriter(path)) {
         GSON.toJson((JsonElement)this.serialize(), writer);
      }
   }

   private JsonArray serialize() {
      JsonArray array = new JsonArray();

      for (Module module : this.modules) {
         JsonObject object = new JsonObject();
         object.addProperty("name", module.getName());
         object.addProperty("category", module.getCategory());
         object.addProperty("description", module.getDescription());
         object.addProperty("enabled", module.isEnabled());
         object.addProperty("favorite", module.isFavorite());
         JsonArray settingsArray = new JsonArray();

         for (Setting<?> setting : module.getSettings()) {
            JsonObject settingObject = new JsonObject();
            settingObject.addProperty("name", setting.getName());
            if (!(setting instanceof BlockListSetting) && !(setting instanceof IconListSetting)) {
               Object value = setting.getValue();
               if (value instanceof Boolean b) {
                  settingObject.addProperty("value", b);
               } else if (value instanceof Float f) {
                  settingObject.addProperty("value", f);
               } else if (value instanceof Integer i) {
                  settingObject.addProperty("value", i);
               } else if (value instanceof String str) {
                  settingObject.addProperty("value", str);
               } else {
                  settingObject.addProperty("value", String.valueOf(value));
               }
            } else {
               settingObject.add("value", setting.toJson());
            }

            settingsArray.add(settingObject);
         }

         object.add("settings", settingsArray);
         array.add(object);
      }

      return array;
   }

   public static String cleanProfileName(String raw) {
      if (raw == null) {
         return null;
      } else {
         String name = raw.replaceAll("[^A-Za-z0-9 _-]", "").replaceAll("\\s+", " ").trim();
         if (name.length() > 32) {
            name = name.substring(0, 32).trim();
         }

         return name.isEmpty() ? null : name;
      }
   }

   public List<ModuleManager.Profile> listProfiles() {
      List<ModuleManager.Profile> profiles = new ArrayList<>();
      if (!Files.isDirectory(PROFILES)) {
         return profiles;
      } else {
         try (Stream<Path> stream = Files.list(PROFILES)) {
            stream.filter(p -> p.getFileName().toString().endsWith(".json")).forEach(p -> {
               String file = p.getFileName().toString();
               long modified = 0L;

               try {
                  modified = Files.getLastModifiedTime(p).toMillis();
               } catch (Exception var6) {
               }

               profiles.add(new ModuleManager.Profile(file.substring(0, file.length() - 5), modified));
            });
         } catch (Exception var7) {
            System.out.println("[Nexon Client] Could not list profiles: " + var7.getMessage());
         }

         profiles.sort((a, b) -> Long.compare(b.modified(), a.modified()));
         return profiles;
      }
   }

   public boolean saveProfile(String rawName) {
      String name = cleanProfileName(rawName);
      if (name == null) {
         return false;
      } else {
         try {
            Files.createDirectories(PROFILES);
            this.write(PROFILES.resolve(name + ".json"));
            return true;
         } catch (Exception var4) {
            System.out.println("[Nexon Client] Could not save profile " + name + ": " + var4.getMessage());
            return false;
         }
      }
   }

   public boolean loadProfile(String rawName) {
      String name = cleanProfileName(rawName);
      if (name == null) {
         return false;
      } else {
         Path path = PROFILES.resolve(name + ".json");
         if (!Files.exists(path)) {
            return false;
         } else {
            try (Reader reader = Files.newBufferedReader(path)) {
               this.apply(JsonParser.parseReader(reader));
            } catch (Exception var9) {
               System.out.println("[Nexon Client] Could not load profile " + name + ": " + var9.getMessage());
               return false;
            }

            this.save();
            return true;
         }
      }
   }

   public boolean deleteProfile(String rawName) {
      String name = cleanProfileName(rawName);
      if (name == null) {
         return false;
      } else {
         try {
            return Files.deleteIfExists(PROFILES.resolve(name + ".json"));
         } catch (Exception var4) {
            System.out.println("[Nexon Client] Could not delete profile " + name + ": " + var4.getMessage());
            return false;
         }
      }
   }

   public static Path profilesDirectory() {
      return PROFILES;
   }

   public void disableAll() {
      for (Module module : this.modules) {
         module.setEnabled(false);
      }
   }

   public void disableAllAndSave() {
      this.disableAll();
      this.save();
   }

   public record Profile(String name, long modified) {
   }
}
