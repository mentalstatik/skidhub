package dev.nova.client.config;

import dev.nova.client.auth.AuthenticationState;
import dev.nova.client.core.CasinoRiggerClient;
import dev.nova.client.module.spawner.FakeSkeletonSpawner;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.Serializable;
import java.lang.reflect.Field;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Properties;
import java.util.Set;
import java.util.Map.Entry;
import java.util.concurrent.ConcurrentHashMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.block.AbstractSkullBlock;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.ShulkerBoxBlock;
import net.minecraft.block.SkullBlock.SkullType;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.block.entity.MobSpawnerBlockEntity;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.ContainerComponent;
import net.minecraft.component.type.EquippableComponent;
import net.minecraft.component.type.ItemEnchantmentsComponent;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.ItemEntity;
import net.minecraft.entity.EquipmentSlot.Type;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.item.ItemConvertible;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.registry.Registries;
import net.minecraft.scoreboard.Scoreboard;
import net.minecraft.scoreboard.ScoreboardDisplaySlot;
import net.minecraft.scoreboard.ScoreboardEntry;
import net.minecraft.scoreboard.ScoreboardObjective;
import net.minecraft.screen.ScreenHandler;
import net.minecraft.screen.slot.Slot;
import net.minecraft.sound.BlockSoundGroup;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvent;
import net.minecraft.text.MutableText;
import net.minecraft.text.Style;
import net.minecraft.text.Text;
import net.minecraft.text.TextColor;
import net.minecraft.util.Formatting;
import net.minecraft.util.Hand;
import net.minecraft.util.Identifier;
import net.minecraft.util.collection.DefaultedList;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.World;
import net.minecraft.world.chunk.WorldChunk;

@Environment(EnvType.CLIENT)
public final class NovaSettings {
   public static final int Ó = 65280;
   private static final String £ = "\ud83d\udcf9";
   private static final int Ô = 16711808;
   private static final int M = 3974394;
   private static final int Å = 12105912;
   private static final Path Î = FabricLoader.getInstance().getConfigDir().resolve("larp-tabs.properties");
   private static final Map<Block, Block> N = new HashMap<>();
   private static final Map<Item, Item> ª = new HashMap<>();
   private static final Map<Identifier, Identifier> U = new HashMap<>();
   private static final Map<String, String> Í = Map.of(
      "minecraft:gilded_blackstone",
      "838K",
      "minecraft:elytra",
      "292M",
      "minecraft:diamond_block",
      "51K",
      "minecraft:netherite_block",
      "53.3M",
      "minecraft:netherite_ingot",
      "5.7M",
      "minecraft:ancient_debris",
      "1.8M",
      "minecraft:enchanted_golden_apple",
      "1M",
      "minecraft:dragon_head",
      "54M"
   );
   private static final Map<String, String> Ï = new ConcurrentHashMap<>();
   private static final Map<String, String> f = new ConcurrentHashMap<>();
   private static final Map<String, String> Â = new HashMap<>();
   private static final Map<Long, Long> ù = new HashMap<>();
   private static final Map<Long, Integer> Ì = new HashMap<>();
   private static final Map<Long, Integer> h = new HashMap<>();
   private static final Map<Long, MobSpawnerBlockEntity> á = new HashMap<>();
   private static final Map<Long, Integer> O = new HashMap<>();
   private static final Map<Long, ItemStack> G = new HashMap<>();
   private static final Map<Long, Long> µ = new HashMap<>();
   private static final Map<Long, Integer> õ = new HashMap<>();
   private static final Map<Long, Long> é = new HashMap<>();
   private static final Map<Long, Integer> X = new HashMap<>();
   private static final Map<Long, Integer> T = new HashMap<>();
   private static final Map<Long, NovaSettings.LootdropSwap> Ò = new HashMap<>();
   private static boolean ü;
   private static String sourceId = "minecraft:stone";
   private static String targetId = "minecraft:gilded_blackstone";
   private static String fakeBalance = "";
   private static String fakeBalanceExact = "0";
   private static String Ê = "";
   private static String ¢ = "";
   private static boolean æ = false;
   private static String fakeStatsName = "Nova";
   private static String fakeStatsShards = "67";
   private static String fakeStatsKills = "67";
   private static String fakeStatsDeaths = "67";
   private static String fakeStatsPlaytime = "6h 7m";
   private static String fakeStatsTeam = "Nova";
   private static String fakeStatsRegion = "Nova";
   private static boolean fakeStatsShowMoney = true;
   private static boolean fakeStatsShowShards = true;
   private static boolean fakeStatsShowKills = true;
   private static boolean fakeStatsShowDeaths = true;
   private static boolean fakeStatsShowPlaytime = true;
   private static String fakeMediaCustomName = "YourName";
   private static int fakeMediaPlusCount = 1;
   private static String fakeSkeletonSpawnerItemName = "§dSpawner";
   private static String fakeSkeletonSpawnerSourceId = "minecraft:cobblestone";
   private static int fakeSkeletonSpawnerCount = 1;
   private static int themeIndex;
   private static String s = "Ready.";
   private static boolean enabled = true;
   private static boolean overlayEnabled;
   private static boolean fakeBalanceEnabled = true;
   private static boolean fakeBalanceOverlayEnabled;
   private static boolean fakePayEnabled;
   private static boolean fakeStatsEnabled;
   private static boolean donutVisualStatsEnabled = false;
   private static boolean balUpdaterEnabled;
   private static boolean fakeMediaEnabled = true;
   private static boolean fakeMediaMasterEnabled = true;
   private static boolean fakeMediaUseCustomName = true;
   private static boolean fakeMediaBadgeEnabled = true;
   private static boolean fakeMediaShowPluses = true;
   private static boolean fakeMediaGameProfileEnabled = true;
   private static boolean fakeMediaPlayerListEnabled = true;
   private static boolean fakeMediaChatReplacementEnabled = true;
   private static boolean profileBlurEnabled;
   private static boolean fakeSkeletonSpawnerEnabled;
   private static boolean fakeSkeletonSpawnerEnchantGlint;
   private static boolean solidSchematicEnabled;
   private static boolean hideSnowLayer;
   private static String schematicFilePath = "";
   private static boolean riggingEnabled;
   private static boolean paperRigEnabled;
   private static boolean fiftyRigEnabled;
   private static boolean blackjackRigEnabled;
   private static NovaSettings.RigMode Ù = NovaSettings.RigMode.OFF;
   private static String riggingUiSection = "SETTINGS";
   private static String riggingMenuKey = "Unbound";
   private static String riggingOverlayKey = "Unbound";
   private static String riggingModeUpKey = "Unbound";
   private static String riggingModeDownKey = "Unbound";
   private static String riggingAllOffKey = "Unbound";
   private static boolean rigPaperWinnerHost = true;
   private static boolean rigPaperMultiItem = true;
   private static boolean rigPaperEditingHost = true;
   private static String rigPaperKey = "Unbound";
   private static String rigPaperSideKey = "Unbound";
   private static String rigPaperHostSuffix = "Host";
   private static String rigPaperViewerSuffix = "Viewer";
   private static final String[] d = new String[9];
   private static final String[] x = new String[9];
   private static boolean rigFiftyWinnerFirst = true;
   private static String rigFiftyKey = "Unbound";
   private static String rigFiftyWinnerKey = "Unbound";
   private static String rigFiftyQuickKey = "Unbound";
   private static String rigFiftyFirstItem = "minecraft:paper";
   private static String rigFiftySecondItem = "minecraft:stone";
   private static boolean rigRussianArmed = false;
   private static String rigRussianArmKey = "Unbound";
   private static String rigRussianTriggerItem = "minecraft:lever";
   private static String rigRussianNormalItem = "minecraft:paper";
   private static int rigFortyWinnerIndex = 0;
   private static String rigFortyKey = "Unbound";
   private static String rigFortyWinnerKey = "Unbound";
   private static String recoveredState = "minecraft:paper";
   private static String rigFortySecondItem = "minecraft:stone";
   private static String rigFortyMiddleItem = "minecraft:gold_nugget";
   private static int rigBlackjackImportedCount = 0;
   private static String rigBlackjackPendingForce = "None";
   private static String rigBlackjackKey = "Unbound";
   private static String rigBlackjackClearKey = "Unbound";
   private static final String[] y = new String[10];
   private static String v;
   private static long ß;
   private static final Map<String, String> Þ;
   private static volatile String q = null;
   private static volatile long g = 0L;
   private static final Pattern H = Pattern.compile("\\$\\s*[0-9][0-9,]*(?:\\.[0-9]+)?\\s*[KMBTQ]?");

   static {
      for (int var0 = 0; var0 < 9; var0++) {
         d[var0] = "Slot " + (var0 + 1);
         x[var0] = "Slot " + (var0 + 1);
      }

      for (int var1 = 0; var1 < 10; var1++) {
         y[var1] = "Unbound";
      }

      Þ = new HashMap<>();
   }

   private NovaSettings() {
   }

   public static void ā() {
      Properties var0 = new Properties();
      if (Files.exists(Î)) {
         try {
            Throwable var1 = null;
            Object var2 = null;

            try {
               BufferedReader var3 = Files.newBufferedReader(Î);

               try {
                  var0.load(var3);
                  sourceId = var0.getProperty("source_id", sourceId);
                  targetId = var0.getProperty("target_id", targetId);
                  fakeBalance = var0.getProperty("fake_balance", fakeBalance);
                  fakeBalanceExact = var0.getProperty("fake_balance_exact", fakeBalanceExact);
                  fakeStatsName = var0.getProperty("fake_stats_name", fakeStatsName);
                  fakeStatsShards = var0.getProperty("fake_stats_shards", fakeStatsShards);
                  fakeStatsKills = var0.getProperty("fake_stats_kills", fakeStatsKills);
                  fakeStatsDeaths = var0.getProperty("fake_stats_deaths", fakeStatsDeaths);
                  fakeStatsPlaytime = var0.getProperty("fake_stats_playtime", fakeStatsPlaytime);
                  fakeStatsTeam = var0.getProperty("fake_stats_team", fakeStatsTeam);
                  fakeStatsRegion = var0.getProperty("fake_stats_region", fakeStatsRegion);
                  fakeStatsShowMoney = Boolean.parseBoolean(var0.getProperty("fake_stats_show_money", Boolean.toString(fakeStatsShowMoney)));
                  fakeStatsShowShards = Boolean.parseBoolean(var0.getProperty("fake_stats_show_shards", Boolean.toString(fakeStatsShowShards)));
                  fakeStatsShowKills = Boolean.parseBoolean(var0.getProperty("fake_stats_show_kills", Boolean.toString(fakeStatsShowKills)));
                  fakeStatsShowDeaths = Boolean.parseBoolean(var0.getProperty("fake_stats_show_deaths", Boolean.toString(fakeStatsShowDeaths)));
                  fakeStatsShowPlaytime = Boolean.parseBoolean(var0.getProperty("fake_stats_show_playtime", Boolean.toString(fakeStatsShowPlaytime)));
                  fakeMediaCustomName = var0.getProperty("fake_media_custom_name", fakeMediaCustomName);
                  fakeMediaPlusCount = E(A(var0.getProperty("fake_media_plus_count"), fakeMediaPlusCount));
                  fakeSkeletonSpawnerItemName = var0.getProperty("fake_skeleton_spawner_item_name", fakeSkeletonSpawnerItemName);
                  fakeSkeletonSpawnerSourceId = var0.getProperty("fake_skeleton_spawner_source_id", fakeSkeletonSpawnerSourceId);
                  fakeSkeletonSpawnerCount = A(var0.getProperty("fake_skeleton_spawner_count"), fakeSkeletonSpawnerCount);
                  themeIndex = A(var0.getProperty("theme_index"), themeIndex);
                  enabled = Boolean.parseBoolean(var0.getProperty("enabled", Boolean.toString(enabled)));
                  overlayEnabled = Boolean.parseBoolean(var0.getProperty("overlay_enabled", Boolean.toString(overlayEnabled)));
                  fakeBalanceEnabled = Boolean.parseBoolean(var0.getProperty("fake_balance_enabled", Boolean.toString(fakeBalanceEnabled)));
                  fakeBalanceOverlayEnabled = Boolean.parseBoolean(
                     var0.getProperty("fake_balance_overlay_enabled", Boolean.toString(fakeBalanceOverlayEnabled))
                  );
                  fakePayEnabled = Boolean.parseBoolean(var0.getProperty("fake_pay_enabled", Boolean.toString(fakePayEnabled)));
                  fakeStatsEnabled = Boolean.parseBoolean(var0.getProperty("fake_stats_enabled", Boolean.toString(fakeStatsEnabled)));
                  donutVisualStatsEnabled = Boolean.parseBoolean(var0.getProperty("donut_visual_stats_enabled", Boolean.toString(donutVisualStatsEnabled)));
                  balUpdaterEnabled = Boolean.parseBoolean(var0.getProperty("bal_updater_enabled", Boolean.toString(balUpdaterEnabled)));
                  fakeMediaEnabled = Boolean.parseBoolean(var0.getProperty("fake_media_enabled", Boolean.toString(fakeMediaEnabled)));
                  fakeMediaMasterEnabled = Boolean.parseBoolean(var0.getProperty("fake_media_master_enabled", Boolean.toString(fakeMediaMasterEnabled)));
                  fakeMediaUseCustomName = Boolean.parseBoolean(var0.getProperty("fake_media_use_custom_name", Boolean.toString(fakeMediaUseCustomName)));
                  fakeMediaBadgeEnabled = Boolean.parseBoolean(var0.getProperty("fake_media_badge_enabled", Boolean.toString(fakeMediaBadgeEnabled)));
                  fakeMediaGameProfileEnabled = Boolean.parseBoolean(
                     var0.getProperty("fake_media_game_profile_enabled", Boolean.toString(fakeMediaGameProfileEnabled))
                  );
                  fakeMediaPlayerListEnabled = Boolean.parseBoolean(
                     var0.getProperty("fake_media_player_list_enabled", Boolean.toString(fakeMediaPlayerListEnabled))
                  );
                  fakeMediaChatReplacementEnabled = Boolean.parseBoolean(
                     var0.getProperty("fake_media_chat_replacement_enabled", Boolean.toString(fakeMediaChatReplacementEnabled))
                  );
                  fakeMediaShowPluses = Boolean.parseBoolean(var0.getProperty("fake_media_show_pluses", Boolean.toString(fakeMediaShowPluses)));
                  profileBlurEnabled = Boolean.parseBoolean(var0.getProperty("profile_blur_enabled", Boolean.toString(profileBlurEnabled)));
                  fakeSkeletonSpawnerEnabled = Boolean.parseBoolean(
                     var0.getProperty("fake_skeleton_spawner_enabled", Boolean.toString(fakeSkeletonSpawnerEnabled))
                  );
                  fakeSkeletonSpawnerEnchantGlint = Boolean.parseBoolean(
                     var0.getProperty("fake_skeleton_spawner_enchant_glint", Boolean.toString(fakeSkeletonSpawnerEnchantGlint))
                  );
                  solidSchematicEnabled = Boolean.parseBoolean(var0.getProperty("solid_schematic_enabled", Boolean.toString(solidSchematicEnabled)));
                  hideSnowLayer = Boolean.parseBoolean(var0.getProperty("hide_snow_layer", Boolean.toString(hideSnowLayer)));
                  schematicFilePath = var0.getProperty("schematic_file_path", schematicFilePath);
                  riggingEnabled = Boolean.parseBoolean(var0.getProperty("rigging_enabled", Boolean.toString(riggingEnabled)));
                  paperRigEnabled = Boolean.parseBoolean(var0.getProperty("paper_rig_enabled", Boolean.toString(paperRigEnabled)));
                  fiftyRigEnabled = Boolean.parseBoolean(var0.getProperty("fifty_rig_enabled", Boolean.toString(fiftyRigEnabled)));
                  blackjackRigEnabled = Boolean.parseBoolean(var0.getProperty("blackjack_rig_enabled", Boolean.toString(blackjackRigEnabled)));
                  Ù = F(var0.getProperty("rigging_mode"));
                  riggingUiSection = L(var0.getProperty("rigging_ui_section", riggingUiSection));
                  riggingMenuKey = V(var0.getProperty("rigging_menu_key", riggingMenuKey));
                  riggingOverlayKey = V(var0.getProperty("rigging_overlay_key", riggingOverlayKey));
                  riggingModeUpKey = V(var0.getProperty("rigging_mode_up_key", riggingModeUpKey));
                  riggingModeDownKey = V(var0.getProperty("rigging_mode_down_key", riggingModeDownKey));
                  riggingAllOffKey = V(var0.getProperty("rigging_all_off_key", riggingAllOffKey));
                  rigPaperWinnerHost = Boolean.parseBoolean(var0.getProperty("rig_paper_winner_host", Boolean.toString(rigPaperWinnerHost)));
                  rigPaperMultiItem = Boolean.parseBoolean(var0.getProperty("rig_paper_multi_item", Boolean.toString(rigPaperMultiItem)));
                  rigPaperEditingHost = Boolean.parseBoolean(var0.getProperty("rig_paper_editing_host", Boolean.toString(rigPaperEditingHost)));
                  rigPaperKey = V(var0.getProperty("rig_paper_key", rigPaperKey));
                  rigPaperSideKey = V(var0.getProperty("rig_paper_side_key", rigPaperSideKey));
                  rigPaperHostSuffix = G(var0.getProperty("rig_paper_host_suffix"), rigPaperHostSuffix);
                  rigPaperViewerSuffix = G(var0.getProperty("rig_paper_viewer_suffix"), rigPaperViewerSuffix);
                  rigFiftyWinnerFirst = Boolean.parseBoolean(var0.getProperty("rig_fifty_winner_first", Boolean.toString(rigFiftyWinnerFirst)));
                  rigFiftyKey = V(var0.getProperty("rig_fifty_key", rigFiftyKey));
                  rigFiftyWinnerKey = V(var0.getProperty("rig_fifty_winner_key", rigFiftyWinnerKey));
                  rigFiftyQuickKey = V(var0.getProperty("rig_fifty_quick_key", rigFiftyQuickKey));
                  rigFiftyFirstItem = G(var0.getProperty("rig_fifty_first_item"), rigFiftyFirstItem);
                  rigFiftySecondItem = G(var0.getProperty("rig_fifty_second_item"), rigFiftySecondItem);
                  rigRussianArmed = Boolean.parseBoolean(var0.getProperty("rig_russian_armed", Boolean.toString(rigRussianArmed)));
                  rigRussianArmKey = V(var0.getProperty("rig_russian_arm_key", rigRussianArmKey));
                  rigRussianTriggerItem = G(var0.getProperty("rig_russian_trigger_item"), rigRussianTriggerItem);
                  rigRussianNormalItem = G(var0.getProperty("rig_russian_normal_item"), rigRussianNormalItem);
                  rigFortyWinnerIndex = Math.max(0, Math.min(2, A(var0.getProperty("rig_forty_winner_index"), rigFortyWinnerIndex)));
                  rigFortyKey = V(var0.getProperty("rig_forty_key", rigFortyKey));
                  rigFortyWinnerKey = V(var0.getProperty("rig_forty_winner_key", rigFortyWinnerKey));
                  recoveredState = G(var0.getProperty("rig_forty_first_item"), recoveredState);
                  rigFortySecondItem = G(var0.getProperty("rig_forty_second_item"), rigFortySecondItem);
                  rigFortyMiddleItem = G(var0.getProperty("rig_forty_middle_item"), rigFortyMiddleItem);
                  rigBlackjackImportedCount = Math.max(0, Math.min(10, A(var0.getProperty("rig_blackjack_imported_count"), rigBlackjackImportedCount)));
                  rigBlackjackPendingForce = G(var0.getProperty("rig_blackjack_pending_force"), rigBlackjackPendingForce);
                  rigBlackjackKey = V(var0.getProperty("rig_blackjack_key", rigBlackjackKey));
                  rigBlackjackClearKey = V(var0.getProperty("rig_blackjack_clear_key", rigBlackjackClearKey));

                  for (int var4 = 0; var4 < 9; var4++) {
                     d[var4] = G(var0.getProperty("rig_paper_host_slot_" + var4), d[var4]);
                     x[var4] = G(var0.getProperty("rig_paper_viewer_slot_" + var4), x[var4]);
                  }

                  for (int var19 = 0; var19 < 10; var19++) {
                     y[var19] = V(var0.getProperty("rig_blackjack_force_key_" + var19, y[var19]));
                  }

                  B(var0);

                  for (String var5 : var0.stringPropertyNames()) {
                     if (var5.startsWith("swap.") && var5.endsWith(".source")) {
                        String var7 = var5.substring("swap.".length(), var5.length() - ".source".length());
                        String var8 = var0.getProperty(var5);
                        String var9 = var0.getProperty("swap." + var7 + ".target");
                        if (var9 != null) {
                           E(var8, var9);
                        }
                     }
                  }

                  for (String var20 : var0.stringPropertyNames()) {
                     if (var20.startsWith("custom_worth.")) {
                        String var22 = var20.substring("custom_worth.".length());
                        String var23 = var0.getProperty(var20);
                        if (var23 != null && !var23.isBlank()) {
                           f.put(var22, var23.trim());
                        }
                     }
                  }

                  T();
                  x();
               } finally {
                  if (var3 != null) {
                     var3.close();
                  }
               }
            } catch (Throwable var17) {
               if (var1 == null) {
                  var1 = var17;
               } else if (var1 != var17) {
                  var1.addSuppressed(var17);
               }

               throw dev.nova.client.util.ReconstructedExceptions.<IOException>rethrow(var1);
            }
         } catch (IOException var18) {
            s = "Could not load config: " + var18.getMessage();
         }
      }

      if (U.isEmpty()) {
         B(sourceId, targetId);
      }

      æ = true;
      x();
      fakePayEnabled = false;
   }

   public static String B(String var0, String var1) {
      String var2 = E(var0, var1);
      g();
      return var2;
   }

   public static String Ę() {
      U.clear();
      N.clear();
      ª.clear();
      s = "Cleared all fake lootdrop swaps.";
      g();
      return s;
   }

   public static String W(String var0) {
      Identifier var1 = S(var0);
      if (var1 != null && U.containsKey(var1)) {
         U.remove(var1);
         if (Registries.BLOCK.containsId(var1)) {
            N.remove(Registries.BLOCK.get(var1));
         }

         if (Registries.ITEM.containsId(var1)) {
            ª.remove(Registries.ITEM.get(var1));
         }

         s = "Removed " + var1 + ".";
         g();
         return s;
      } else {
         s = "That lootdrop swap was not found.";
         return s;
      }
   }

   public static String À() {
      enabled = !enabled;
      s = "Fake lootdrop is " + (enabled ? "ON" : "OFF") + ".";
      g();
      return s;
   }

   public static String h() {
      overlayEnabled = !overlayEnabled;
      s = "Overlay is " + (overlayEnabled ? "ON" : "OFF") + ".";
      g();
      return s;
   }

   private static String E(String var0, String var1) {
      Identifier var2 = S(var0);
      Identifier var3 = S(var1);
      if (var2 != null && var3 != null) {
         boolean var4 = false;
         if (Registries.BLOCK.containsId(var2) && Registries.BLOCK.containsId(var3)) {
            N.put((Block)Registries.BLOCK.get(var2), (Block)Registries.BLOCK.get(var3));
            var4 = true;
         }

         if (Registries.ITEM.containsId(var2) && Registries.ITEM.containsId(var3)) {
            ª.put((Item)Registries.ITEM.get(var2), (Item)Registries.ITEM.get(var3));
            var4 = true;
         }

         if (!var4) {
            s = "Source or fake ID was not found.";
            return s;
         } else {
            sourceId = var2.toString();
            targetId = var3.toString();
            U.put(var2, var3);
            s = "Locked in: " + sourceId + " -> " + targetId;
            return s;
         }
      } else {
         s = "Use item IDs like minecraft:stone.";
         return s;
      }
   }

   public static BlockState A(BlockState var0) {
      if (!AuthenticationState.isAuthenticated()) {
         return null;
      }

      if (hideSnowLayer && var0 != null && var0.isOf(Blocks.SNOW)) {
         return Blocks.AIR.getDefaultState();
      }

      BlockState var1 = D(var0);
      if (var1 != null) {
         return var1;
      }

      if (!enabled) {
         return null;
      }

      Block var2 = N.get(var0.getBlock());
      return var2 != null && var2 != var0.getBlock() ? var2.getDefaultState() : null;
   }

   public static SkullType E(BlockState var0) {
      if (!AuthenticationState.isAuthenticated()) {
         return null;
      }

      if (!enabled) {
         return null;
      }

      Block var1 = N.get(var0.getBlock());
      return var1 instanceof AbstractSkullBlock var2 ? var2.getSkullType() : null;
   }

   public static boolean G(BlockState var0) {
      return false;
   }

   public static BlockState B(BlockState var0) {
      return var0;
   }

   public static BlockState F(BlockState var0) {
      if (!AuthenticationState.isAuthenticated()) {
         return var0;
      }

      if (var0 == null) {
         return null;
      }

      if (hideSnowLayer && var0.isOf(Blocks.SNOW)) {
         return Blocks.AIR.getDefaultState();
      }

      if (!enabled) {
         return var0;
      }

      Block var1 = N.get(var0.getBlock());
      return var1 != null && var1 != var0.getBlock() ? var1.getDefaultState() : var0;
   }

   public static boolean H(BlockPos var0) {
      return false;
   }

   public static boolean ĩ() {
      return false;
   }

   public static void A(BlockPos var0, ItemStack var1) {
   }

   public static void B(BlockPos var0, ItemStack var1, int var2) {
   }

   public static void A(ClientPlayerEntity var0, Hand var1, BlockPos var2, ItemStack var3, int var4) {
   }

   public static void A(ClientPlayerEntity var0) {
   }

   public static void F(BlockPos var0) {
   }

   public static void C(BlockPos var0) {
   }

   public static boolean A(BlockPos var0) {
      return false;
   }

   public static boolean D(BlockPos var0) {
      return false;
   }

   public static void I(BlockPos var0) {
   }

   public static void A(ClientPlayerEntity var0, World var1, BlockPos var2) {
   }

   private static void A(World var0, BlockPos var1, Item var2) {
      if (var0 == null || var1 == null || var2 == null) {
         ;
      }
   }

   public static void A(World var0) {
   }

   public static boolean A(ItemEntity var0) {
      return false;
   }

   public static boolean A(World var0, Entity var1, double var2, double var4, double var6) {
      return false;
   }

   private static int B(PlayerInventory var0, int var1, Item var2, int var3) {
      if (var0 != null && var2 != null && var3 > 0) {
         int var4 = var3;
         if (var1 >= 0 && var1 < 36) {
            var4 = A(var0, var1, var2, var4);
         }

         for (int var5 = 0; var5 < 36 && var4 > 0; var5++) {
            if (var5 != var1) {
               var4 = A(var0, var5, var2, var4);
            }
         }

         var0.markDirty();
         return Math.max(0, var4);
      } else {
         return Math.max(0, var3);
      }
   }

   private static int A(PlayerInventory var0, int var1, Item var2, int var3) {
      if (var3 > 0 && var1 >= 0 && var1 < 36) {
         ItemStack var4 = var0.getStack(var1);
         if (var4 == null || var4.isEmpty()) {
            int var8 = Math.min(64, var3);
            var0.setStack(var1, new ItemStack(var2, var8));
            return var3 - var8;
         }

         if (!var4.isOf(var2)) {
            return var3;
         }

         int var5 = Math.max(1, var4.getMaxCount());
         int var6 = Math.max(0, var5 - var4.getCount());
         if (var6 <= 0) {
            return var3;
         }

         int var7 = Math.min(var6, var3);
         var4.increment(var7);
         var0.setStack(var1, var4);
         return var3 - var7;
      } else {
         return var3;
      }
   }

   public static int A(BlockPos var0, int var1) {
      return 0;
   }

   public static int A(ClientPlayerEntity var0, Hand var1, BlockPos var2, ItemStack var3) {
      return 0;
   }

   public static void A(World var0, BlockPos var1, BlockState var2) {
   }

   public static Set<BlockPos> G() {
      return Collections.emptySet();
   }

   public static void B(World var0) {
   }

   public static int G(BlockPos var0) {
      return 0;
   }

   public static long J(BlockPos var0) {
      return 0L;
   }

   public static int E(BlockPos var0) {
      return 0;
   }

   public static int B(BlockPos var0) {
      return 0;
   }

   public static void A(BlockPos var0, ItemStack var1, int var2) {
   }

   private static void B(World var0, BlockPos var1) {
      if (var0 != null && var1 != null && fakeSkeletonSpawnerEnabled) {
         WorldChunk var2 = var0.getWorldChunk(var1);
         if (var2.getBlockEntity(var1) instanceof MobSpawnerBlockEntity var5) {
            var5.setEntityType(EntityType.SKELETON, Random.create(var1.asLong()));
            á.put(var1.asLong(), var5);
         } else {
            MobSpawnerBlockEntity var4 = á.computeIfAbsent(
               var1.asLong(), var1x -> new MobSpawnerBlockEntity(var1.toImmutable(), Blocks.SPAWNER.getDefaultState())
            );
            var4.cancelRemoval();
            var4.setWorld(var0);
            var4.setCachedState(Blocks.SPAWNER.getDefaultState());
            var4.setEntityType(EntityType.SKELETON, Random.create(var1.asLong()));
            var2.addBlockEntity(var4);
         }
      }
   }

   private static void A(World var0, BlockPos var1) {
      if (var1 != null) {
         long var3 = var1.asLong();
         MobSpawnerBlockEntity var5 = á.remove(var3);
         BlockEntity var2;
         if (var0 != null && (var2 = var0.getBlockEntity(var1)) != null && var2 == var5) {
            var0.removeBlockEntity(var1);
         }
      }
   }

   private static BlockState D(BlockState var0) {
      if (fakeSkeletonSpawnerEnabled && var0 != null) {
         Identifier var1 = Đ();
         if (var1 == null) {
            return null;
         } else {
            Item var2 = (Item)Registries.ITEM.get(var1);
            if (!(var2 instanceof BlockItem var3)) {
               return null;
            } else {
               Block var4 = var3.getBlock();
               return var0.isOf(var4) && var4 != Blocks.SPAWNER ? Blocks.SPAWNER.getDefaultState() : null;
            }
         }
      } else {
         return null;
      }
   }

   public static ItemStack J(ItemStack var0) {
      if (!AuthenticationState.isAuthenticated()) {
         return var0;
      }

      if (G(var0)) {
         return C(var0);
      }

      if (!enabled) {
         return var0;
      }

      Item var1 = ª.get(var0.getItem());
      return var1 != null && var1 != var0.getItem() ? A(var0, var1) : var0;
   }

   public static boolean A(ItemStack var0) {
      if (!AuthenticationState.isAuthenticated() || !enabled || var0 == null || var0.isEmpty()) {
         return false;
      } else {
         return G(var0) ? true : ª.containsKey(var0.getItem());
      }
   }

   public static ItemStack Q(ItemStack var0) {
      return !A(var0) ? var0 : J(var0);
   }

   public static Text D(ItemStack var0) {
      if (!A(var0)) {
         return (Text)(var0 == null ? Text.empty() : var0.toHoverableText());
      }

      if (G(var0)) {
         return y();
      }

      Item var1 = H(var0);
      return (Text)(var1 == null ? Text.empty() : var1.getName());
   }

   private static Item H(ItemStack var0) {
      if (var0 != null && !var0.isEmpty()) {
         Item var1 = ª.get(var0.getItem());
         if (var1 != null) {
            return var1;
         } else {
            return G(var0) ? ď() : null;
         }
      } else {
         return null;
      }
   }

   public static ItemStack M(ItemStack var0) {
      if (!AuthenticationState.isAuthenticated()) {
         return var0;
      }

      if (G(var0)) {
         return C(var0);
      }

      if (!enabled) {
         return var0;
      }

      Item var1 = ª.get(var0.getItem());
      return var1 != null && var1 != var0.getItem() ? A(var0, var1) : var0;
   }

   private static ItemStack A(ItemStack var0, Item var1) {
      int var3 = Math.max(1, var0.getCount());
      ItemStack var4 = new ItemStack(var1, var3);
      ItemEnchantmentsComponent var5 = (ItemEnchantmentsComponent)var0.get(DataComponentTypes.ENCHANTMENTS);
      if (var5 != null) {
         var4.set(DataComponentTypes.ENCHANTMENTS, var5);
      }

      if (var1 == Items.ELYTRA) {
         var4.set(DataComponentTypes.ENCHANTMENT_GLINT_OVERRIDE, Boolean.TRUE);
      } else {
         Boolean var2;
         if ((var2 = (Boolean)var0.get(DataComponentTypes.ENCHANTMENT_GLINT_OVERRIDE)) != null) {
            var4.set(DataComponentTypes.ENCHANTMENT_GLINT_OVERRIDE, var2);
         } else if (var0.hasGlint()) {
            var4.set(DataComponentTypes.ENCHANTMENT_GLINT_OVERRIDE, Boolean.TRUE);
         }
      }

      return var4;
   }

   private static String A(Item var0) {
      if (var0 == null) {
         return null;
      }

      Identifier var1 = Registries.ITEM.getId(var0);
      if (var1 == null) {
         return null;
      }

      String var2 = var1.toString();
      String var3 = f.get(var2);
      if (var3 != null && !var3.isBlank()) {
         return var3;
      }

      String var4 = Í.get(var2);
      return var4 != null && !var4.isBlank() ? var4 : Ï.get(var2);
   }

   public static String F(String var0, String var1) {
      if (var0 != null && !var0.isBlank()) {
         String var2 = var0.trim();
         if (var1 != null && !var1.isBlank()) {
            f.put(var2, var1.trim());
            s = "Set worth: " + var2 + " = " + var1.trim();
         } else {
            f.remove(var2);
            s = "Cleared custom worth for " + var2 + ".";
         }

         g();
         return s;
      } else {
         s = "Invalid item ID.";
         return s;
      }
   }

   public static String M(String var0) {
      return var0 == null ? null : f.get(var0.trim());
   }

   public static boolean I(ItemStack var0) {
      return var0 != null && !var0.isEmpty() ? ª.containsKey(var0.getItem()) : false;
   }

   public static BigDecimal E(ItemStack var0) {
      if (AuthenticationState.isAuthenticated() && enabled && var0 != null && !var0.isEmpty()) {
         ItemStack var1 = M(var0);
         if (var1 == var0 && !ª.containsKey(var0.getItem())) {
            return null;
         }

         String var2 = A(var1.getItem());
         if (var2 == null) {
            return null;
         }

         BigDecimal var3 = B(var2);
         return var3.signum() <= 0 ? null : var3.multiply(BigDecimal.valueOf(Math.max(1, var0.getCount())));
      } else {
         return null;
      }
   }

   public static SoundEvent A(World var0, double var1, double var3, double var5, SoundCategory var7, SoundEvent var8) {
      if (AuthenticationState.isAuthenticated() && enabled && var0 != null && var8 != null) {
         if (var7 != SoundCategory.PLAYERS) {
            return null;
         }

         MinecraftClient var9 = MinecraftClient.getInstance();
         if (var9 == null) {
            return null;
         }

         ClientPlayerEntity var10 = var9.player;
         if (var10 == null) {
            return null;
         }

         double var11 = var10.getX() - var1;
         double var13 = var10.getY() - var3;
         double var15 = var10.getZ() - var5;
         if (var11 * var11 + var13 * var13 + var15 * var15 > 4.0) {
            return null;
         }

         EquipmentSlot[] var20;
         int var19 = (var20 = EquipmentSlot.values()).length;

         for (int var18 = 0; var18 < var19; var18++) {
            EquipmentSlot var17 = var20[var18];
            if (var17.getType() == Type.HUMANOID_ARMOR) {
               ItemStack var21 = var10.getEquippedStack(var17);
               if (var21 != null && !var21.isEmpty()) {
                  EquippableComponent var22 = (EquippableComponent)var21.get(DataComponentTypes.EQUIPPABLE);
                  if (var22 != null) {
                     SoundEvent var23 = (SoundEvent)var22.equipSound().value();
                     if (var23 == var8) {
                        ItemStack var24 = M(var21);
                        if (var24 != var21 && var24 != null) {
                           EquippableComponent var25 = (EquippableComponent)var24.get(DataComponentTypes.EQUIPPABLE);
                           if (var25 != null) {
                              SoundEvent var26 = (SoundEvent)var25.equipSound().value();
                              if (var26 != null && var26 != var23) {
                                 return var26;
                              }
                           }
                        }
                     }
                  }
               }
            }
         }

         return null;
      } else {
         return null;
      }
   }

   public static String A(List<Text> var0) {
      if (AuthenticationState.isAuthenticated() && enabled && var0 != null && !var0.isEmpty()) {
         boolean var1 = false;

         for (Text var2 : var0) {
            String var4 = var2.getString().toLowerCase(Locale.ROOT);
            if (var4.contains("click to sell") || var4.contains("sell items") || var4.contains("sell all")) {
               var1 = true;
               break;
            }
         }

         if (!var1) {
            return null;
         }

         MinecraftClient var13 = MinecraftClient.getInstance();
         if (var13 != null && var13.player != null) {
            ScreenHandler var14 = var13.player.currentScreenHandler;
            if (var14 == null) {
               return null;
            }

            BigDecimal var15 = BigDecimal.ZERO;
            boolean var5 = false;
            DefaultedList var6 = var14.slots;
            int var7 = var6.size() - 36;

            for (int var8 = 0; var8 < var7; var8++) {
               Slot var9 = (Slot)var6.get(var8);
               if (var9 != null) {
                  ItemStack var10 = var9.getStack();
                  if (var10 != null && !var10.isEmpty()) {
                     String var11 = var10.getName() == null ? "" : var10.getName().getString().toLowerCase(Locale.ROOT);
                     if (!var11.contains("click to sell") && !var11.contains("sell items") && !var11.contains("sell all")) {
                        BigDecimal var12 = L(var10);
                        if (var12 != null && var12.signum() > 0) {
                           var15 = var15.add(var12);
                           var5 = true;
                        }
                     }
                  }
               }
            }

            if (var5 && var15.signum() > 0) {
               String var16 = D(var15);
               q = var16;
               g = System.currentTimeMillis() + 15000L;
               return var16;
            } else {
               return null;
            }
         } else {
            return null;
         }
      } else {
         return null;
      }
   }

   public static void A(Slot var0) {
      if (var0 != null) {
         ItemStack var1 = var0.getStack();
         if (var1 != null && !var1.isEmpty()) {
            Text var2 = var1.getName();
            String var3 = var2 == null ? "" : var2.getString().toLowerCase(Locale.ROOT);
            if (var3.contains("click to sell") || var3.contains("sell items") || var3.contains("sell all")) {
               MinecraftClient var4 = MinecraftClient.getInstance();
               if (var4 != null && var4.player != null) {
                  ScreenHandler var5 = var4.player.currentScreenHandler;
                  if (var5 != null) {
                     BigDecimal var6 = BigDecimal.ZERO;
                     boolean var7 = false;
                     DefaultedList var8 = var5.slots;
                     int var9 = var8.size() - 36;

                     for (int var10 = 0; var10 < var9; var10++) {
                        Slot var11 = (Slot)var8.get(var10);
                        if (var11 != null) {
                           ItemStack var12 = var11.getStack();
                           if (var12 != null && !var12.isEmpty()) {
                              String var13 = var12.getName() == null ? "" : var12.getName().getString().toLowerCase(Locale.ROOT);
                              if (!var13.contains("click to sell") && !var13.contains("sell items") && !var13.contains("sell all")) {
                                 BigDecimal var14 = P(var12);
                                 if (var14 == null) {
                                    var14 = E(var12);
                                 }

                                 if (var14 == null) {
                                    var14 = B(var12);
                                 }

                                 if (var14 == null) {
                                    var14 = K(var12);
                                 }

                                 if (var14 != null && var14.signum() > 0) {
                                    var6 = var6.add(var14);
                                    var7 = true;
                                 }
                              }
                           }
                        }
                     }

                     if (var7 && var6.signum() > 0) {
                        q = D(var6);
                        g = System.currentTimeMillis() + 5000L;
                     }
                  }
               }
            }
         }
      }
   }

   public static Text A(Text var0, boolean var1) {
      if (AuthenticationState.isAuthenticated() && enabled && var0 != null) {
         String var2 = var0.getString();
         if (var2 != null && !var2.isBlank()) {
            boolean var3 = var2.contains("$") && H.matcher(var2).find();
            if (var3) {
               System.out
                  .println(
                     "[LarpTabs][sell] "
                        + (var1 ? "action" : "chat")
                        + " msg=["
                        + var2
                        + "] pending="
                        + q
                        + " until="
                        + (g - System.currentTimeMillis())
                        + "ms"
                  );
            }

            if (q != null && System.currentTimeMillis() <= g) {
               Matcher var4 = H.matcher(var2);
               if (!var4.find()) {
                  return var0;
               }

               int var5 = var4.start();
               int var6 = var4.end();
               String var7 = var2.substring(0, var5);
               String var8 = var2.substring(var6);
               String var9 = q;
               return Text.empty()
                  .append(Text.literal(var7).fillStyle(var0.getStyle()))
                  .append(Text.literal("$").withColor(65280))
                  .append(Text.literal(" " + var9 + var8).fillStyle(var0.getStyle()));
            } else {
               return var0;
            }
         } else {
            return var0;
         }
      } else {
         return var0;
      }
   }

   public static BigDecimal L(ItemStack var0) {
      if (var0 != null && !var0.isEmpty()) {
         BigDecimal var1 = N(var0);
         if (var1 != null) {
            return var1;
         }

         BigDecimal var2 = P(var0);
         if (var2 == null) {
            var2 = E(var0);
         }

         if (var2 == null) {
            var2 = B(var0);
         }

         if (var2 == null) {
            var2 = K(var0);
         }

         return var2;
      } else {
         return null;
      }
   }

   public static BigDecimal N(ItemStack var0) {
      if (var0 != null && !var0.isEmpty()) {
         Item var1 = var0.getItem();
         if (!(var1 instanceof BlockItem)) {
            return null;
         }

         if (!(((BlockItem)var1).getBlock() instanceof ShulkerBoxBlock)) {
            return null;
         }

         ContainerComponent var2 = (ContainerComponent)var0.get(DataComponentTypes.CONTAINER);
         if (var2 == null) {
            return null;
         }

         BigDecimal var3 = BigDecimal.ZERO;
         boolean var4 = false;

         for (ItemStack var5 : var2.iterateNonEmpty()) {
            BigDecimal var7 = P(var5);
            if (var7 == null) {
               var7 = E(var5);
            }

            if (var7 == null) {
               var7 = B(var5);
            }

            if (var7 == null) {
               var7 = K(var5);
            }

            if (var7 != null && var7.signum() > 0) {
               var3 = var3.add(var7);
               var4 = true;
            }
         }

         return var4 && var3.signum() > 0 ? var3.multiply(BigDecimal.valueOf(Math.max(1, var0.getCount()))) : null;
      } else {
         return null;
      }
   }

   public static BigDecimal P(ItemStack var0) {
      if (var0 == null || var0.isEmpty()) {
         return null;
      }

      if (!G(var0)) {
         return null;
      }

      int var1 = Math.max(1, var0.getCount());
      return BigDecimal.valueOf(1000L).multiply(BigDecimal.valueOf(var1));
   }

   public static BigDecimal K(ItemStack var0) {
      if (var0 != null && !var0.isEmpty()) {
         String var1 = "minecraft:" + Registries.ITEM.getId(var0.getItem()).getPath();
         String var2 = Ï.get(var1);
         if (var2 != null && !var2.isBlank()) {
            BigDecimal var3 = B(var2);
            return var3.signum() <= 0 ? null : var3.multiply(BigDecimal.valueOf(Math.max(1, var0.getCount())));
         } else {
            return null;
         }
      } else {
         return null;
      }
   }

   public static BigDecimal B(ItemStack var0) {
      if (var0 != null && !var0.isEmpty()) {
         String var1 = A(var0.getItem());
         if (var1 == null) {
            return null;
         }

         BigDecimal var2 = B(var1);
         return var2.signum() <= 0 ? null : var2.multiply(BigDecimal.valueOf(Math.max(1, var0.getCount())));
      } else {
         return null;
      }
   }

   public static String A(BigDecimal var0) {
      return "$" + D(var0);
   }

   public static void A(Map<String, String> var0) {
      Ï.clear();
      if (var0 != null) {
         Ï.putAll(var0);
      }
   }

   public static boolean G(ItemStack var0) {
      return FakeSkeletonSpawner.D().F(var0);
   }

   public static ItemStack C(ItemStack var0) {
      return FakeSkeletonSpawner.D().G(var0);
   }

   public static Text y() {
      return Text.literal(getFakeSkeletonSpawnerItemName());
   }

   private static Item ď() {
      Identifier var0 = S(fakeSkeletonSpawnerSourceId);
      return var0 != null && Registries.ITEM.containsId(var0) ? (Item)Registries.ITEM.get(var0) : null;
   }

   public static List<Text> A(int var0) {
      ArrayList var1 = new ArrayList();

      for (Object var2 : FakeSkeletonSpawner.D().H(var0)) {
         Text var4 = (Text)var2;
         if (!var4.getString().trim().toLowerCase(Locale.ROOT).startsWith("worth:")) {
            var1.add(var4);
         }
      }

      return var1;
   }

   public static BlockSoundGroup C(BlockState var0) {
      if (!AuthenticationState.isAuthenticated()) {
         return null;
      }

      if (ü) {
         return null;
      }

      BlockState var1 = A(var0);
      if (var1 == null) {
         return null;
      }

      ü = true;

      try {
         return var1.getSoundGroup();
      } finally {
         ü = false;
      }
   }

   public static SoundEvent A(World var0, BlockPos var1, SoundCategory var2, SoundEvent var3) {
      if (!AuthenticationState.isAuthenticated()) {
         return var3;
      }

      if (var0 != null && var1 != null && var3 != null) {
         long var5 = System.currentTimeMillis();
         NovaSettings.LootdropSwap var7 = Ò.get(var1.asLong());
         if (var7 != null) {
            if (var7.component2() >= var5) {
               return var7.component1();
            }

            Ò.remove(var1.asLong());
         }

         NovaSettings.LootdropSwap var8 = null;
         double var9 = Double.MAX_VALUE;
         long var11 = Long.MIN_VALUE;

         for (Entry var13 : Ò.entrySet()) {
            NovaSettings.LootdropSwap var4 = (NovaSettings.LootdropSwap)var13.getValue();
            double var15;
            double var17;
            BlockPos var19;
            double var20;
            double var22;
            if (var4.component2() >= var5
               && Math.sqrt(
                     var22 = (var20 = (var19 = BlockPos.fromLong((Long)var13.getKey())).getX() - var1.getX()) * var20
                        + (var17 = var19.getY() - var1.getY()) * var17
                        + (var15 = var19.getZ() - var1.getZ()) * var15
                  )
                  <= 16.0
               && (var22 < var9 || var22 == var9 && var4.component2() > var11)) {
               var9 = var22;
               var11 = var4.component2();
               var8 = var4;
            }
         }

         if (var8 != null) {
            return var8.component1();
         }

         BlockState var24 = var0.getBlockState(var1);
         if (var24 != null && !var24.isAir()) {
            BlockState var25 = A(var24);
            if (var25 == null) {
               return var3;
            }

            SoundEvent var26 = var25.getSoundGroup().getPlaceSound();
            return var26 == null ? var3 : var26;
         } else {
            return var3;
         }
      } else {
         return var3;
      }
   }

   public static void A(BlockPos var0, BlockState var1) {
      if (var0 != null && var1 != null && !var1.isAir()) {
         BlockState var2 = A(var1);
         if (var2 != null) {
            SoundEvent var3 = var2.getSoundGroup().getPlaceSound();
            if (var3 != null) {
               Ò.put(var0.asLong(), new NovaSettings.LootdropSwap(var3, System.currentTimeMillis() + 2200L));
               if (Ò.size() > 256) {
                  long var4 = System.currentTimeMillis();
                  Ò.entrySet().removeIf(var2x -> var2x.getValue().component2() < var4);
               }
            }
         }
      }
   }

   public static List<String> e() {
      return U.entrySet().stream().map(var0 -> var0.getKey() + " -> " + var0.getValue()).sorted().collect(Collectors.toList());
   }

   public static Set<String> û() {
      HashSet var0 = new HashSet();

      for (Identifier var1 : U.values()) {
         if (var1 != null && "minecraft".equals(var1.getNamespace())) {
            var0.add(var1.getPath());
         }
      }

      return var0;
   }

   public static List<NovaSettings.BlockSwap> ñ() {
      return U.entrySet()
         .stream()
         .map(var0 -> new NovaSettings.BlockSwap(var0.getKey().toString(), var0.getValue().toString()))
         .sorted((var0, var1) -> var0.component1().compareTo(var1.component1()))
         .collect(Collectors.toList());
   }

   public static String getSourceId() {
      return sourceId;
   }

   public static String getTargetId() {
      return targetId;
   }

   public static String l() {
      return Ģ();
   }

   public static String L() {
      BigDecimal var0 = B(A());
      return "$" + C(var0);
   }

   public static String Q(String var0) {
      T(var0);
      fakeBalanceOverlayEnabled = true;
      g();
      return "Local fake /bal preview set to " + fakeBalance;
   }

   public static String D(String var0) {
      return A(var0, true);
   }

   public static String O(String var0) {
      return A(var0, false);
   }

   public static String Į() {
      fakeBalanceOverlayEnabled = !fakeBalanceOverlayEnabled;
      g();
      return "Fake /bal overlay is " + (fakeBalanceOverlayEnabled ? "ON" : "OFF") + ".";
   }

   public static String R() {
      fakeBalanceEnabled = !fakeBalanceEnabled;
      g();
      return "Fake /bal is " + (fakeBalanceEnabled ? "ON" : "OFF") + ".";
   }

   public static String ċ() {
      fakePayEnabled = !fakePayEnabled;
      CasinoRiggerClient var0 = CasinoRiggerClient.getInstance();
      if (var0 != null) {
         var0.I(fakePayEnabled);
      }

      g();
      return "Fake pay is " + (fakePayEnabled ? "ON" : "OFF") + ".";
   }

   public static void setFakePayEnabled() {
      fakePayEnabled = false;
   }

   public static String a() {
      fakeStatsEnabled = !fakeStatsEnabled;
      g();
      return "Fake stats are " + (fakeStatsEnabled ? "ON" : "OFF") + ".";
   }

   public static String Ï() {
      donutVisualStatsEnabled = !donutVisualStatsEnabled;
      g();
      return "DonutSMP visual stats are " + (donutVisualStatsEnabled ? "ON" : "OFF") + ".";
   }

   public static String Ā() {
      balUpdaterEnabled = !balUpdaterEnabled;
      g();
      return "Bal updater is " + (balUpdaterEnabled ? "ON" : "OFF") + ".";
   }

   public static String Ě() {
      fakeMediaEnabled = !fakeMediaEnabled;
      g();
      return "Fake media is " + (fakeMediaEnabled ? "ON" : "OFF") + ".";
   }

   public static String H() {
      fakeMediaMasterEnabled = !fakeMediaMasterEnabled;
      g();
      return "Fake media master is " + (fakeMediaMasterEnabled ? "ON" : "OFF") + ".";
   }

   public static String ï() {
      fakeMediaUseCustomName = !fakeMediaUseCustomName;
      g();
      return "Fake media custom name is " + (fakeMediaUseCustomName ? "ON" : "OFF") + ".";
   }

   public static String Ĩ() {
      if (!fakeMediaBadgeEnabled) {
         fakeMediaBadgeEnabled = true;
         fakeMediaPlusCount = 1;
      } else if (getFakeMediaPlusCount() < 3) {
         fakeMediaPlusCount = getFakeMediaPlusCount() + 1;
      } else {
         fakeMediaPlusCount = 1;
         fakeMediaBadgeEnabled = false;
      }

      g();
      return fakeMediaBadgeEnabled ? "Media badge pluses: " + Æ() + "." : "Media badge is OFF.";
   }

   public static String ð() {
      Z();
      fakeMediaPlusCount = getFakeMediaPlusCount() % 3 + 1;
      g();
      return "Media badge pluses: " + Æ() + ".";
   }

   public static String V() {
      Z();
      fakeMediaShowPluses = !fakeMediaShowPluses;
      g();
      return fakeMediaShowPluses ? "Media badge pluses are ON." : "Media badge icon-only mode is ON.";
   }

   public static String o() {
      fakeMediaGameProfileEnabled = !fakeMediaGameProfileEnabled;
      g();
      return "Game profile replacement is " + (fakeMediaGameProfileEnabled ? "ON" : "OFF") + ".";
   }

   public static String á() {
      fakeMediaPlayerListEnabled = !fakeMediaPlayerListEnabled;
      g();
      return "Player list replacement is " + (fakeMediaPlayerListEnabled ? "ON" : "OFF") + ".";
   }

   public static String Ë() {
      fakeMediaChatReplacementEnabled = !fakeMediaChatReplacementEnabled;
      g();
      return "Chat replacement is " + (fakeMediaChatReplacementEnabled ? "ON" : "OFF") + ".";
   }

   public static String ė() {
      profileBlurEnabled = !profileBlurEnabled;
      g();
      return "Profile blur is " + (profileBlurEnabled ? "ON" : "OFF") + ".";
   }

   public static String J(String var0) {
      fakeMediaCustomName = G(var0, "YourName");
      g();
      return "Fake media name saved.";
   }

   public static synchronized void A(String var0, boolean var1, boolean var2, boolean var3, boolean var4, boolean var5, boolean var6, boolean var7) {
      fakeMediaCustomName = G(var0, "YourName");
      fakeMediaEnabled = var1;
      fakeMediaMasterEnabled = var2;
      fakeMediaUseCustomName = var3;
      fakeMediaBadgeEnabled = var4;
      fakeMediaGameProfileEnabled = var5;
      fakeMediaPlayerListEnabled = var6;
      fakeMediaChatReplacementEnabled = var7;
      if (fakeMediaBadgeEnabled && fakeMediaPlusCount < 1) {
         fakeMediaPlusCount = 1;
      }

      g();
      System.out
         .println(
            "[FakeMediaUI][TEMP] synchronized legacy controls with shared visual profile name="
               + fakeMediaCustomName
               + " enabled="
               + fakeMediaEnabled
               + " badge="
               + fakeMediaBadgeEnabled
               + " pluses="
               + fakeMediaPlusCount
         );
   }

   public static String þ() {
      fakeSkeletonSpawnerEnabled = !fakeSkeletonSpawnerEnabled;
      g();
      return "Fake skeleton spawner is " + (fakeSkeletonSpawnerEnabled ? "ON" : "OFF") + ".";
   }

   public static String H(String var0, String var1) {
      fakeSkeletonSpawnerItemName = G(var0, "§dSpawner");
      fakeSkeletonSpawnerCount = Math.max(1, A(var1, fakeSkeletonSpawnerCount));
      g();
      return "Fake skeleton spawner saved.";
   }

   public static String I(String var0) {
      Identifier var1 = S(var0);
      if (var1 != null && Registries.ITEM.containsId(var1)) {
         fakeSkeletonSpawnerSourceId = var1.toString();
         fakeSkeletonSpawnerEnabled = true;
         g();
         return "Fake skelly item set to " + fakeSkeletonSpawnerSourceId + ".";
      } else {
         return "Use a real item ID like minecraft:spawner.";
      }
   }

   public static String Ä() {
      fakeSkeletonSpawnerEnchantGlint = !fakeSkeletonSpawnerEnchantGlint;
      g();
      return "Spawner enchant glint is " + (fakeSkeletonSpawnerEnchantGlint ? "ON" : "OFF") + ".";
   }

   public static String ĝ() {
      solidSchematicEnabled = !solidSchematicEnabled;
      g();
      return "Solid schematic is " + (solidSchematicEnabled ? "ON" : "OFF") + ".";
   }

   public static String à() {
      hideSnowLayer = !hideSnowLayer;
      g();
      return "Hide snow layer is " + (hideSnowLayer ? "ON" : "OFF") + ".";
   }

   public static String U(String var0) {
      schematicFilePath = var0 == null ? "" : var0.trim();
      g();
      return "Schematic path saved.";
   }

   public static String C() {
      riggingEnabled = !riggingEnabled;
      g();
      return "Rigging is " + (riggingEnabled ? "ON" : "OFF") + ".";
   }

   public static String ì() {
      paperRigEnabled = !paperRigEnabled;
      g();
      return "Paper rig is " + (paperRigEnabled ? "ON" : "OFF") + ".";
   }

   public static String i() {
      fiftyRigEnabled = !fiftyRigEnabled;
      g();
      return "50/50 rig is " + (fiftyRigEnabled ? "ON" : "OFF") + ".";
   }

   public static String İ() {
      blackjackRigEnabled = !blackjackRigEnabled;
      g();
      return "Blackjack rig is " + (blackjackRigEnabled ? "ON" : "OFF") + ".";
   }

   public static NovaSettings.RigMode î() {
      return Ù;
   }

   public static String A(NovaSettings.RigMode var0) {
      Ù = var0 == null ? NovaSettings.RigMode.OFF : var0;
      g();
      return "Rigging placeholder mode set to " + Ù.A() + ".";
   }

   public static String Ó() {
      return A(NovaSettings.RigMode.OFF);
   }

   public static String getRiggingUiSection() {
      return riggingUiSection;
   }

   public static void A(String var0) {
      String var1 = L(var0);
      if (!var1.equals(riggingUiSection)) {
         riggingUiSection = var1;
         g();
      }
   }

   public static String getRiggingMenuKey() {
      return riggingMenuKey;
   }

   public static String getRiggingOverlayKey() {
      return riggingOverlayKey;
   }

   public static String getRiggingModeUpKey() {
      return riggingModeUpKey;
   }

   public static String getRiggingModeDownKey() {
      return riggingModeDownKey;
   }

   public static String P() {
      riggingMenuKey = K(riggingMenuKey);
      g();
      return "Menu key placeholder set to " + riggingMenuKey + ".";
   }

   public static String Ġ() {
      riggingOverlayKey = K(riggingOverlayKey);
      g();
      return "Overlay key placeholder set to " + riggingOverlayKey + ".";
   }

   public static String Ö() {
      riggingModeUpKey = K(riggingModeUpKey);
      g();
      return "Mode up key placeholder set to " + riggingModeUpKey + ".";
   }

   public static String ù() {
      riggingModeDownKey = K(riggingModeDownKey);
      g();
      return "Mode down key placeholder set to " + riggingModeDownKey + ".";
   }

   public static String getRiggingAllOffKey() {
      return riggingAllOffKey;
   }

   public static String Č() {
      riggingAllOffKey = K(riggingAllOffKey);
      g();
      return "All off key placeholder set to " + riggingAllOffKey + ".";
   }

   public static boolean isRigPaperWinnerHost() {
      return rigPaperWinnerHost;
   }

   public static String Ç() {
      rigPaperWinnerHost = !rigPaperWinnerHost;
      g();
      return "Paper winner set to " + (rigPaperWinnerHost ? "Host" : "Viewer") + ".";
   }

   public static boolean isRigPaperMultiItem() {
      return rigPaperMultiItem;
   }

   public static String ī() {
      rigPaperMultiItem = !rigPaperMultiItem;
      g();
      return "Paper mode set to " + (rigPaperMultiItem ? "Multi Item" : "Single Item") + ".";
   }

   public static boolean isRigPaperEditingHost() {
      return rigPaperEditingHost;
   }

   public static String Þ() {
      rigPaperEditingHost = !rigPaperEditingHost;
      g();
      return "Paper editing set to " + (rigPaperEditingHost ? "Host" : "Viewer") + ".";
   }

   public static String getRigPaperKey() {
      return rigPaperKey;
   }

   public static String ě() {
      rigPaperKey = K(rigPaperKey);
      g();
      return "Paper key placeholder set to " + rigPaperKey + ".";
   }

   public static String getRigPaperSideKey() {
      return rigPaperSideKey;
   }

   public static String Ħ() {
      rigPaperSideKey = K(rigPaperSideKey);
      g();
      return "Paper side key placeholder set to " + rigPaperSideKey + ".";
   }

   public static String getRigPaperHostSuffix() {
      return rigPaperHostSuffix;
   }

   public static String getRigPaperViewerSuffix() {
      return rigPaperViewerSuffix;
   }

   public static String A(String var0, String var1) {
      rigPaperHostSuffix = G(var0, "Host");
      rigPaperViewerSuffix = G(var1, "Viewer");
      g();
      return "Paper suffix placeholders saved.";
   }

   public static String A(boolean var0, int var1) {
      return var1 >= 0 && var1 < 9 ? (var0 ? d : x)[var1] : "-";
   }

   public static String A(boolean var0, int var1, String var2) {
      if (var1 >= 0 && var1 < 9) {
         (var0 ? d : x)[var1] = G(var2, "minecraft:paper");
         g();
         return "Paper slot " + (var1 + 1) + " saved.";
      } else {
         return "Invalid paper slot.";
      }
   }

   public static boolean isRigFiftyWinnerFirst() {
      return rigFiftyWinnerFirst;
   }

   public static String ą() {
      rigFiftyWinnerFirst = !rigFiftyWinnerFirst;
      g();
      return "50/50 winner set to " + (rigFiftyWinnerFirst ? "1st Item" : "2nd Item") + ".";
   }

   public static String getRigFiftyKey() {
      return rigFiftyKey;
   }

   public static String Ĥ() {
      rigFiftyKey = K(rigFiftyKey);
      g();
      return "50/50 key placeholder set to " + rigFiftyKey + ".";
   }

   public static String getRigFiftyWinnerKey() {
      return rigFiftyWinnerKey;
   }

   public static String Í() {
      rigFiftyWinnerKey = K(rigFiftyWinnerKey);
      g();
      return "50/50 winner key placeholder set to " + rigFiftyWinnerKey + ".";
   }

   public static String getRigFiftyQuickKey() {
      return rigFiftyQuickKey;
   }

   public static String B() {
      rigFiftyQuickKey = K(rigFiftyQuickKey);
      g();
      return "50/50 quick move key placeholder set to " + rigFiftyQuickKey + ".";
   }

   public static String getRigFiftyFirstItem() {
      return rigFiftyFirstItem;
   }

   public static String getRigFiftySecondItem() {
      return rigFiftySecondItem;
   }

   public static String C(String var0, String var1) {
      rigFiftyFirstItem = G(var0, "minecraft:paper");
      rigFiftySecondItem = G(var1, "minecraft:stone");
      g();
      return "50/50 item placeholders saved.";
   }

   public static boolean isRigRussianArmed() {
      return rigRussianArmed;
   }

   public static String setRigRussianArmed() {
      rigRussianArmed = true;
      g();
      return "Russian placeholder armed.";
   }

   public static String setRigRussianArmed2() {
      rigRussianArmed = false;
      g();
      return "Russian placeholder cleared.";
   }

   public static String getRigRussianArmKey() {
      return rigRussianArmKey;
   }

   public static String è() {
      rigRussianArmKey = K(rigRussianArmKey);
      g();
      return "Russian arm key placeholder set to " + rigRussianArmKey + ".";
   }

   public static String getRigRussianTriggerItem() {
      return rigRussianTriggerItem;
   }

   public static String getRigRussianNormalItem() {
      return rigRussianNormalItem;
   }

   public static String D(String var0, String var1) {
      rigRussianTriggerItem = G(var0, "minecraft:lever");
      rigRussianNormalItem = G(var1, "minecraft:paper");
      g();
      return "Russian item placeholders saved.";
   }

   public static int getRigFortyWinnerIndex() {
      return rigFortyWinnerIndex;
   }

   public static String Ğ() {
      return switch (rigFortyWinnerIndex) {
         case 1 -> "2nd (45%)";
         case 2 -> "Middle (10%)";
         default -> "1st (45%)";
      };
   }

   public static String ª() {
      rigFortyWinnerIndex = (rigFortyWinnerIndex + 1) % 3;
      g();
      return "45/45/10 winner set to " + Ğ() + ".";
   }

   public static String getRigFortyKey() {
      return rigFortyKey;
   }

   public static String Q() {
      rigFortyKey = K(rigFortyKey);
      g();
      return "45/45/10 key placeholder set to " + rigFortyKey + ".";
   }

   public static String getRigFortyWinnerKey() {
      return rigFortyWinnerKey;
   }

   public static String ü() {
      rigFortyWinnerKey = K(rigFortyWinnerKey);
      g();
      return "45/45/10 winner key placeholder set to " + rigFortyWinnerKey + ".";
   }

   public static String getRecoveredState() {
      return recoveredState;
   }

   public static String getRigFortySecondItem() {
      return rigFortySecondItem;
   }

   public static String getRigFortyMiddleItem() {
      return rigFortyMiddleItem;
   }

   public static String A(String var0, String var1, String var2) {
      recoveredState = G(var0, "minecraft:paper");
      rigFortySecondItem = G(var1, "minecraft:stone");
      rigFortyMiddleItem = G(var2, "minecraft:gold_nugget");
      g();
      return "45/45/10 item placeholders saved.";
   }

   public static int getRigBlackjackImportedCount() {
      return rigBlackjackImportedCount;
   }

   public static String getRigBlackjackPendingForce() {
      return rigBlackjackPendingForce;
   }

   public static String Ĭ() {
      rigBlackjackImportedCount = Math.min(10, rigBlackjackImportedCount + 1);
      g();
      return "Black jack hotbar placeholder import updated.";
   }

   public static String setRigBlackjackPendingForce() {
      rigBlackjackPendingForce = "None";
      g();
      return "Black jack pending force cleared.";
   }

   public static String getRigBlackjackKey() {
      return rigBlackjackKey;
   }

   public static String n() {
      rigBlackjackKey = K(rigBlackjackKey);
      g();
      return "Black jack key placeholder set to " + rigBlackjackKey + ".";
   }

   public static String getRigBlackjackClearKey() {
      return rigBlackjackClearKey;
   }

   public static String č() {
      rigBlackjackClearKey = K(rigBlackjackClearKey);
      g();
      return "Black jack clear key placeholder set to " + rigBlackjackClearKey + ".";
   }

   public static String D(int var0) {
      return var0 >= 0 && var0 < 10 ? y[var0] : "Unbound";
   }

   public static String C(int var0) {
      if (var0 >= 0 && var0 < 10) {
         y[var0] = K(y[var0]);
         g();
         return "Black jack force key " + (var0 + 1) + " placeholder saved.";
      } else {
         return "Invalid black jack force key.";
      }
   }

   public static String Å() {
      for (int var0 = 0; var0 < 10; var0++) {
         y[var0] = "Unbound";
      }

      g();
      return "Black jack force key placeholders reset.";
   }

   public static boolean æ() {
      return AuthenticationState.isAuthenticated() && balUpdaterEnabled;
   }

   public static int Ð() {
      return Â.size();
   }

   public static String Ċ() {
      Â.clear();
      v = null;
      ß = 0L;
      g();
      return "Cleared bal updater payments.";
   }

   public static void I(String var0, String var1) {
      if (balUpdaterEnabled && var0 != null && !var0.isBlank()) {
         String var2 = C(var0);
         BigDecimal var3 = B(Â.get(var2));
         BigDecimal var4 = B(var1);
         if (var4.signum() != 0) {
            Â.put(var2, D(var3.add(var4)));
            g();
         }
      }
   }

   public static boolean P(String var0) {
      if (!balUpdaterEnabled) {
         return false;
      }

      String var1 = G(var0);
      if (var1 == null) {
         return false;
      }

      String var2 = C(var1);
      if (!Â.containsKey(var2)) {
         return false;
      }

      v = var2;
      ß = System.currentTimeMillis() + 2500L;
      return true;
   }

   public static String A(String var0, Pattern var1) {
      if (balUpdaterEnabled && v != null) {
         if (System.currentTimeMillis() > ß) {
            v = null;
            ß = 0L;
            return null;
         }

         String var2 = Â.get(v);
         if (var2 != null && B(var2).signum() != 0) {
            Matcher var3 = var1.matcher(var0);
            if (!var3.find()) {
               return null;
            }

            String var4 = var0.toLowerCase(Locale.ROOT);
            if (!var4.contains("bal") && !var4.contains("balance") && !var4.contains("has") && !var4.contains(v)) {
               return null;
            }

            BigDecimal var5 = B(var3.group());
            BigDecimal var6 = B(var2);
            return "$" + D(var5.add(var6));
         } else {
            return null;
         }
      } else {
         return null;
      }
   }

   public static String A(String var0, String var1, String var2, String var3, String var4, String var5, String var6, String var7) {
      fakeStatsName = G(var0, "Nova");
      T(var1);
      fakeStatsShards = G(var2, "67");
      fakeStatsKills = G(var3, "67");
      fakeStatsDeaths = G(var4, "67");
      fakeStatsPlaytime = G(var5, "6h 7m");
      fakeStatsTeam = G(var6, "Nova");
      fakeStatsRegion = G(var7, "Nova");
      fakeStatsEnabled = true;
      g();
      return "Fake stats saved.";
   }

   public static String M() {
      fakeStatsShowMoney = !fakeStatsShowMoney;
      g();
      return fakeStatsShowMoney ? "Fake stats money line shown." : "Fake stats money line hidden.";
   }

   public static String ò() {
      fakeStatsShowShards = !fakeStatsShowShards;
      g();
      return fakeStatsShowShards ? "Fake stats shards line shown." : "Fake stats shards line hidden.";
   }

   public static String Ù() {
      fakeStatsShowKills = !fakeStatsShowKills;
      g();
      return fakeStatsShowKills ? "Fake stats kills line shown." : "Fake stats kills line hidden.";
   }

   public static String ô() {
      fakeStatsShowDeaths = !fakeStatsShowDeaths;
      g();
      return fakeStatsShowDeaths ? "Fake stats deaths line shown." : "Fake stats deaths line hidden.";
   }

   public static String Ą() {
      fakeStatsShowPlaytime = !fakeStatsShowPlaytime;
      g();
      return fakeStatsShowPlaytime ? "Fake stats playtime line shown." : "Fake stats playtime line hidden.";
   }

   public static String B(int var0) {
      themeIndex = Math.floorMod(var0, 7);
      g();
      return "Theme changed to " + Î() + ".";
   }

   public static String getThemeIndex() {
      return B(themeIndex + 1);
   }

   public static String Ď() {
      return s;
   }

   public static boolean U() {
      return AuthenticationState.isAuthenticated() && enabled;
   }

   public static boolean p() {
      return AuthenticationState.isAuthenticated() && overlayEnabled;
   }

   public static boolean ğ() {
      return AuthenticationState.isAuthenticated() && fakeBalanceOverlayEnabled;
   }

   public static boolean £() {
      return AuthenticationState.isAuthenticated() && fakeBalanceEnabled;
   }

   public static boolean u() {
      return AuthenticationState.isAuthenticated() && fakePayEnabled;
   }

   public static boolean isFakePayEnabled() {
      return fakePayEnabled;
   }

   public static boolean ê() {
      return AuthenticationState.isAuthenticated() && fakeStatsEnabled;
   }

   public static boolean Ã() {
      return AuthenticationState.isAuthenticated() && donutVisualStatsEnabled;
   }

   public static boolean ø() {
      return AuthenticationState.isAuthenticated() && fakeMediaEnabled;
   }

   public static boolean isFakeMediaMasterEnabled() {
      return fakeMediaMasterEnabled;
   }

   public static boolean isFakeMediaUseCustomName() {
      return fakeMediaUseCustomName;
   }

   public static boolean isFakeMediaBadgeEnabled() {
      return fakeMediaBadgeEnabled;
   }

   public static boolean isFakeMediaShowPluses() {
      return fakeMediaShowPluses;
   }

   public static boolean isFakeMediaGameProfileEnabled() {
      return fakeMediaGameProfileEnabled;
   }

   public static boolean isFakeMediaPlayerListEnabled() {
      return fakeMediaPlayerListEnabled;
   }

   public static boolean isFakeMediaChatReplacementEnabled() {
      return fakeMediaChatReplacementEnabled;
   }

   public static String getFakeMediaCustomName() {
      return fakeMediaCustomName;
   }

   public static boolean isProfileBlurEnabled() {
      return profileBlurEnabled;
   }

   public static boolean õ() {
      return AuthenticationState.isAuthenticated()
         && fakeMediaEnabled
         && fakeMediaMasterEnabled
         && fakeMediaChatReplacementEnabled
         && fakeMediaUseCustomName
         && !fakeMediaCustomName.isBlank();
   }

   public static String X() {
      String var0 = G(fakeMediaCustomName, "YourName");
      return fakeMediaBadgeEnabled ? "\ud83d\udcf9" + (fakeMediaShowPluses ? Æ() : "") + var0 : var0;
   }

   public static Text Ĕ() {
      String var0 = G(fakeMediaCustomName, "YourName");
      MutableText var1 = Text.empty();
      if (fakeMediaBadgeEnabled) {
         var1.append(Text.literal("\ud83d\udcf9").styled(var0x -> var0x.withColor(TextColor.fromRgb(16711808)).withItalic(false)));
         if (fakeMediaShowPluses) {
            var1.append(Text.literal(Æ()).styled(var0x -> var0x.withColor(TextColor.fromRgb(3974394)).withItalic(false)));
         }
      }

      var1.append(Text.literal(var0).styled(var0x -> var0x.withColor(TextColor.fromRgb(12105912)).withItalic(false)));
      return var1;
   }

   public static int getFakeMediaPlusCount() {
      return E(fakeMediaPlusCount);
   }

   public static String Æ() {
      return "+".repeat(getFakeMediaPlusCount());
   }

   public static boolean D() {
      return AuthenticationState.isAuthenticated() && fakeSkeletonSpawnerEnabled;
   }

   public static String getFakeSkeletonSpawnerItemName() {
      return fakeSkeletonSpawnerItemName;
   }

   public static String getFakeSkeletonSpawnerSourceId() {
      return fakeSkeletonSpawnerSourceId;
   }

   public static int getFakeSkeletonSpawnerCount() {
      return fakeSkeletonSpawnerCount;
   }

   public static boolean recoveredHelper() {
      return fakeSkeletonSpawnerEnchantGlint;
   }

   public static boolean Â() {
      return AuthenticationState.isAuthenticated() && riggingEnabled;
   }

   public static boolean È() {
      return AuthenticationState.isAuthenticated() && solidSchematicEnabled;
   }

   public static boolean Ĉ() {
      return AuthenticationState.isAuthenticated() && hideSnowLayer;
   }

   public static String getSchematicFilePath() {
      return schematicFilePath;
   }

   public static boolean ä() {
      return AuthenticationState.isAuthenticated() && paperRigEnabled;
   }

   public static boolean r() {
      return AuthenticationState.isAuthenticated() && fiftyRigEnabled;
   }

   public static boolean ß() {
      return AuthenticationState.isAuthenticated() && blackjackRigEnabled;
   }

   private static NovaSettings.RigMode F(String var0) {
      if (var0 != null && !var0.isBlank()) {
         try {
            return NovaSettings.RigMode.valueOf(var0.trim().toUpperCase(Locale.ROOT));
         } catch (IllegalArgumentException var1) {
            return NovaSettings.RigMode.OFF;
         }
      } else {
         return NovaSettings.RigMode.OFF;
      }
   }

   private static String L(String var0) {
      if (var0 != null && !var0.isBlank()) {
         String var1 = var0.trim().toUpperCase(Locale.ROOT);
         String[] var5;
         int var4 = (var5 = new String[]{"SETTINGS", "PAPER", "FIFTY", "RUSSIAN", "FORTY_FIVE_TEN", "BLACKJACK", "BACCARAT"}).length;

         for (int var3 = 0; var3 < var4; var3++) {
            String var2 = var5[var3];
            if (var2.equals(var1)) {
               return var2;
            }
         }

         return "SETTINGS";
      } else {
         return "SETTINGS";
      }
   }

   private static String V(String var0) {
      if (var0 != null && !var0.isBlank()) {
         String var1 = var0.trim();
         return var1.length() > 20 ? var1.substring(0, 20) : var1;
      } else {
         return "Unbound";
      }
   }

   private static String K(String var0) {
      String[] var1 = new String[]{"Unbound", "F6", "F7", "F8", "F9", "Right Alt"};
      String var2 = V(var0);

      for (int var3 = 0; var3 < var1.length; var3++) {
         if (var1[var3].equalsIgnoreCase(var2)) {
            return var1[(var3 + 1) % var1.length];
         }
      }

      return var1[0];
   }

   public static String getFakeStatsName() {
      return fakeStatsName;
   }

   public static String ģ() {
      String var0 = A();
      if (var0 != null && !var0.isBlank()) {
         return B(B(var0));
      }

      String var1 = Ģ();
      return var1 != null && !var1.isBlank() ? var1 : "12.5M";
   }

   public static boolean Ê() {
      return AuthenticationState.isAuthenticated() && fakeStatsShowMoney;
   }

   public static String getFakeStatsShards() {
      return fakeStatsShards;
   }

   public static boolean s() {
      return AuthenticationState.isAuthenticated() && fakeStatsShowShards;
   }

   public static String getFakeStatsKills() {
      return fakeStatsKills;
   }

   public static boolean I() {
      return AuthenticationState.isAuthenticated() && fakeStatsShowKills;
   }

   public static String getFakeStatsDeaths() {
      return fakeStatsDeaths;
   }

   public static boolean ó() {
      return AuthenticationState.isAuthenticated() && fakeStatsShowDeaths;
   }

   public static String getFakeStatsPlaytime() {
      return fakeStatsPlaytime;
   }

   public static boolean Ć() {
      return AuthenticationState.isAuthenticated() && fakeStatsShowPlaytime;
   }

   public static String getFakeStatsTeam() {
      return fakeStatsTeam;
   }

   public static String getFakeStatsRegion() {
      return fakeStatsRegion;
   }

   public static int getThemeIndex2() {
      return themeIndex;
   }

   public static String Î() {
      return switch (themeIndex) {
         case 1 -> "Amethyst";
         case 2 -> "Crimson";
         case 3 -> "Azure";
         case 4 -> "Rainbow";
         case 5 -> "Fall";
         case 6 -> "Winter";
         default -> "Nova Purple";
      };
   }

   public static int Ĳ() {
      return switch (themeIndex) {
         case 1 -> 11889919;
         case 2 -> 16731501;
         case 3 -> 3516415;
         case 4 -> ę();
         case 5 -> 14784058;
         case 6 -> 9361663;
         default -> 1697474;
      };
   }

   private static int ę() {
      long var0 = System.currentTimeMillis();
      float var2 = (float)(var0 % 6000L) / 6000.0F;
      return A(var2, 0.8F, 1.0F);
   }

   private static int A(float var0, float var1, float var2) {
      float var6 = (var0 - (float)Math.floor(var0)) * 6.0F;
      float var7 = var2 * var1;
      float var8 = var7 * (1.0F - Math.abs(var6 % 2.0F - 1.0F));
      float var9 = var2 - var7;
      float var3;
      float var4;
      float var5;
      if (var6 < 1.0F) {
         var5 = var7;
         var4 = var8;
         var3 = 0.0F;
      } else if (var6 < 2.0F) {
         var5 = var8;
         var4 = var7;
         var3 = 0.0F;
      } else if (var6 < 3.0F) {
         var5 = 0.0F;
         var4 = var7;
         var3 = var8;
      } else if (var6 < 4.0F) {
         var5 = 0.0F;
         var4 = var8;
         var3 = var7;
      } else if (var6 < 5.0F) {
         var5 = var8;
         var4 = 0.0F;
         var3 = var7;
      } else {
         var5 = var7;
         var4 = 0.0F;
         var3 = var8;
      }

      int var10 = Math.max(0, Math.min(255, Math.round((var5 + var9) * 255.0F)));
      int var11 = Math.max(0, Math.min(255, Math.round((var4 + var9) * 255.0F)));
      int var12 = Math.max(0, Math.min(255, Math.round((var3 + var9) * 255.0F)));
      return var10 << 16 | var11 << 8 | var12;
   }

   public static int d() {
      return U.size();
   }

   private static Identifier S(String var0) {
      return var0 != null && !var0.isBlank() ? Identifier.tryParse(var0.trim()) : null;
   }

   private static String N(String var0) {
      Identifier var1 = S(var0);
      if (var1 == null) {
         return var0 == null ? "" : var0.replace("minecraft:", "");
      } else if (Registries.BLOCK.containsId(var1)) {
         return ((Block)Registries.BLOCK.get(var1)).getName().getString();
      } else {
         return Registries.ITEM.containsId(var1)
            ? ((Item)Registries.ITEM.get(var1)).getName().getString()
            : var1.toString().replace("minecraft:", "").replace('_', ' ');
      }
   }

   private static Identifier Đ() {
      Identifier var0 = S(fakeSkeletonSpawnerSourceId);
      return var0 != null && Registries.ITEM.containsId(var0) ? var0 : null;
   }

   private static Item z() {
      Identifier var0 = Đ();
      return var0 == null ? null : (Item)Registries.ITEM.get(var0);
   }

   private static void B(Properties var0) {
      ù.clear();
      Ì.clear();
      h.clear();
      O.clear();
      G.clear();
      µ.clear();
      õ.clear();
      é.clear();
      X.clear();
      T.clear();
      Item var1 = z();
      long var2 = System.currentTimeMillis();

      for (String var4 : var0.stringPropertyNames()) {
         if (var4.startsWith("fake_spawner_state.") && var4.endsWith(".key")) {
            String var6 = var4.substring("fake_spawner_state.".length(), var4.length() - ".key".length());
            long var7 = A(var0.getProperty(var4), Long.MIN_VALUE);
            if (var7 != Long.MIN_VALUE) {
               long var9 = A(var0.getProperty("fake_spawner_state." + var6 + ".placed_at"), var2);
               int var11 = Math.max(1, A(var0.getProperty("fake_spawner_state." + var6 + ".count"), 1));
               int var12 = A(var0.getProperty("fake_spawner_state." + var6 + ".source_slot"), -1);
               int var13 = Math.max(0, A(var0.getProperty("fake_spawner_state." + var6 + ".hidden_count"), 0));
               int var14 = Math.max(0, A(var0.getProperty("fake_spawner_state." + var6 + ".collected_bones"), 0));
               int var15 = Math.max(0, A(var0.getProperty("fake_spawner_state." + var6 + ".collected_arrows"), 0));
               ù.put(var7, var9);
               Ì.put(var7, var11);
               if (var12 >= 0 && var12 < 36) {
                  O.put(var7, var12);
               }

               if (var13 > 0 && var1 != null) {
                  G.put(var7, new ItemStack(var1, var13));
               }

               if (var14 > 0) {
                  X.put(var7, var14);
               }

               if (var15 > 0) {
                  T.put(var7, var15);
               }
            }
         }
      }
   }

   private static void A(Properties var0) {
      HashSet var1 = new HashSet();
      var1.addAll(ù.keySet());
      var1.addAll(Ì.keySet());
      var1.addAll(G.keySet());
      var1.addAll(O.keySet());
      var1.addAll(X.keySet());
      var1.addAll(T.keySet());
      int var2 = 0;

      for (Long var3 : (Iterable<Long>)(Iterable<?>)(var1)) {
         long var5 = ù.getOrDefault(var3, System.currentTimeMillis());
         int var7 = Math.max(1, Ì.getOrDefault(var3, 1));
         Integer var8 = O.get(var3);
         ItemStack var9 = G.get(var3);
         int var10 = var9 != null && !var9.isEmpty() ? Math.max(0, var9.getCount()) : 0;
         int var11 = Math.max(0, X.getOrDefault(var3, 0));
         int var12 = Math.max(0, T.getOrDefault(var3, 0));
         String var13 = "fake_spawner_state." + var2 + ".";
         var0.setProperty(var13 + "key", Long.toString(var3));
         var0.setProperty(var13 + "placed_at", Long.toString(var5));
         var0.setProperty(var13 + "count", Integer.toString(var7));
         if (var8 != null && var8 >= 0 && var8 < 36) {
            var0.setProperty(var13 + "source_slot", Integer.toString(var8));
         }

         if (var10 > 0) {
            var0.setProperty(var13 + "hidden_count", Integer.toString(var10));
         }

         if (var11 > 0) {
            var0.setProperty(var13 + "collected_bones", Integer.toString(var11));
         }

         if (var12 > 0) {
            var0.setProperty(var13 + "collected_arrows", Integer.toString(var12));
         }

         var2++;
      }
   }

   private static void g() {
      Properties var1 = new Properties();
      var1.setProperty("source_id", sourceId);
      var1.setProperty("target_id", targetId);
      var1.setProperty("fake_balance", fakeBalance);
      var1.setProperty("fake_balance_exact", fakeBalanceExact);
      var1.setProperty("fake_stats_name", fakeStatsName);
      var1.setProperty("fake_stats_shards", fakeStatsShards);
      var1.setProperty("fake_stats_kills", fakeStatsKills);
      var1.setProperty("fake_stats_deaths", fakeStatsDeaths);
      var1.setProperty("fake_stats_playtime", fakeStatsPlaytime);
      var1.setProperty("fake_stats_team", fakeStatsTeam);
      var1.setProperty("fake_stats_region", fakeStatsRegion);
      var1.setProperty("fake_stats_show_money", Boolean.toString(fakeStatsShowMoney));
      var1.setProperty("fake_stats_show_shards", Boolean.toString(fakeStatsShowShards));
      var1.setProperty("fake_stats_show_kills", Boolean.toString(fakeStatsShowKills));
      var1.setProperty("fake_stats_show_deaths", Boolean.toString(fakeStatsShowDeaths));
      var1.setProperty("fake_stats_show_playtime", Boolean.toString(fakeStatsShowPlaytime));
      var1.setProperty("fake_media_custom_name", fakeMediaCustomName);
      var1.setProperty("fake_media_plus_count", Integer.toString(getFakeMediaPlusCount()));
      var1.setProperty("fake_skeleton_spawner_item_name", fakeSkeletonSpawnerItemName);
      var1.setProperty("fake_skeleton_spawner_source_id", fakeSkeletonSpawnerSourceId);
      var1.setProperty("fake_skeleton_spawner_count", Integer.toString(fakeSkeletonSpawnerCount));
      var1.setProperty("theme_index", Integer.toString(themeIndex));
      var1.setProperty("enabled", Boolean.toString(enabled));
      var1.setProperty("overlay_enabled", Boolean.toString(overlayEnabled));
      var1.setProperty("fake_balance_enabled", Boolean.toString(fakeBalanceEnabled));
      var1.setProperty("fake_balance_overlay_enabled", Boolean.toString(fakeBalanceOverlayEnabled));
      var1.setProperty("fake_pay_enabled", Boolean.toString(fakePayEnabled));
      var1.setProperty("fake_stats_enabled", Boolean.toString(fakeStatsEnabled));
      var1.setProperty("donut_visual_stats_enabled", Boolean.toString(donutVisualStatsEnabled));
      var1.setProperty("bal_updater_enabled", Boolean.toString(balUpdaterEnabled));
      var1.setProperty("fake_media_enabled", Boolean.toString(fakeMediaEnabled));
      var1.setProperty("fake_media_master_enabled", Boolean.toString(fakeMediaMasterEnabled));
      var1.setProperty("fake_media_use_custom_name", Boolean.toString(fakeMediaUseCustomName));
      var1.setProperty("fake_media_badge_enabled", Boolean.toString(fakeMediaBadgeEnabled));
      var1.setProperty("fake_media_show_pluses", Boolean.toString(fakeMediaShowPluses));
      var1.setProperty("fake_media_game_profile_enabled", Boolean.toString(fakeMediaGameProfileEnabled));
      var1.setProperty("fake_media_player_list_enabled", Boolean.toString(fakeMediaPlayerListEnabled));
      var1.setProperty("fake_media_chat_replacement_enabled", Boolean.toString(fakeMediaChatReplacementEnabled));
      var1.setProperty("profile_blur_enabled", Boolean.toString(profileBlurEnabled));
      var1.setProperty("fake_skeleton_spawner_enabled", Boolean.toString(fakeSkeletonSpawnerEnabled));
      var1.setProperty("fake_skeleton_spawner_enchant_glint", Boolean.toString(fakeSkeletonSpawnerEnchantGlint));
      var1.setProperty("solid_schematic_enabled", Boolean.toString(solidSchematicEnabled));
      var1.setProperty("hide_snow_layer", Boolean.toString(hideSnowLayer));
      var1.setProperty("schematic_file_path", schematicFilePath == null ? "" : schematicFilePath);
      var1.setProperty("rigging_enabled", Boolean.toString(riggingEnabled));
      var1.setProperty("paper_rig_enabled", Boolean.toString(paperRigEnabled));
      var1.setProperty("fifty_rig_enabled", Boolean.toString(fiftyRigEnabled));
      var1.setProperty("blackjack_rig_enabled", Boolean.toString(blackjackRigEnabled));
      var1.setProperty("rigging_mode", Ù.name());
      var1.setProperty("rigging_ui_section", riggingUiSection);
      var1.setProperty("rigging_menu_key", riggingMenuKey);
      var1.setProperty("rigging_overlay_key", riggingOverlayKey);
      var1.setProperty("rigging_mode_up_key", riggingModeUpKey);
      var1.setProperty("rigging_mode_down_key", riggingModeDownKey);
      var1.setProperty("rigging_all_off_key", riggingAllOffKey);
      var1.setProperty("rig_paper_winner_host", Boolean.toString(rigPaperWinnerHost));
      var1.setProperty("rig_paper_multi_item", Boolean.toString(rigPaperMultiItem));
      var1.setProperty("rig_paper_editing_host", Boolean.toString(rigPaperEditingHost));
      var1.setProperty("rig_paper_key", rigPaperKey);
      var1.setProperty("rig_paper_side_key", rigPaperSideKey);
      var1.setProperty("rig_paper_host_suffix", rigPaperHostSuffix);
      var1.setProperty("rig_paper_viewer_suffix", rigPaperViewerSuffix);
      var1.setProperty("rig_fifty_winner_first", Boolean.toString(rigFiftyWinnerFirst));
      var1.setProperty("rig_fifty_key", rigFiftyKey);
      var1.setProperty("rig_fifty_winner_key", rigFiftyWinnerKey);
      var1.setProperty("rig_fifty_quick_key", rigFiftyQuickKey);
      var1.setProperty("rig_fifty_first_item", rigFiftyFirstItem);
      var1.setProperty("rig_fifty_second_item", rigFiftySecondItem);
      var1.setProperty("rig_russian_armed", Boolean.toString(rigRussianArmed));
      var1.setProperty("rig_russian_arm_key", rigRussianArmKey);
      var1.setProperty("rig_russian_trigger_item", rigRussianTriggerItem);
      var1.setProperty("rig_russian_normal_item", rigRussianNormalItem);
      var1.setProperty("rig_forty_winner_index", Integer.toString(rigFortyWinnerIndex));
      var1.setProperty("rig_forty_key", rigFortyKey);
      var1.setProperty("rig_forty_winner_key", rigFortyWinnerKey);
      var1.setProperty("rig_forty_first_item", recoveredState);
      var1.setProperty("rig_forty_second_item", rigFortySecondItem);
      var1.setProperty("rig_forty_middle_item", rigFortyMiddleItem);
      var1.setProperty("rig_blackjack_imported_count", Integer.toString(rigBlackjackImportedCount));
      var1.setProperty("rig_blackjack_pending_force", rigBlackjackPendingForce);
      var1.setProperty("rig_blackjack_key", rigBlackjackKey);
      var1.setProperty("rig_blackjack_clear_key", rigBlackjackClearKey);

      for (int var0 = 0; var0 < 9; var0++) {
         var1.setProperty("rig_paper_host_slot_" + var0, d[var0]);
         var1.setProperty("rig_paper_viewer_slot_" + var0, x[var0]);
      }

      for (int var14 = 0; var14 < 10; var14++) {
         var1.setProperty("rig_blackjack_force_key_" + var14, y[var14]);
      }

      A(var1);
      int var15 = 0;

      for (Entry var2 : U.entrySet()) {
         var1.setProperty("swap." + var15 + ".source", ((Identifier)var2.getKey()).toString());
         var1.setProperty("swap." + var15 + ".target", ((Identifier)var2.getValue()).toString());
         var15++;
      }

      for (Entry var16 : f.entrySet()) {
         var1.setProperty("custom_worth." + (String)var16.getKey(), (String)var16.getValue());
      }

      try {
         Files.createDirectories(Î.getParent());
         Throwable var17 = null;
         Object var19 = null;

         try {
            BufferedWriter var4 = Files.newBufferedWriter(Î);

            try {
               var1.store(var4, "Larp Tabs client settings");
            } finally {
               if (var4 != null) {
                  var4.close();
               }
            }
         } catch (Throwable var12) {
            if (var17 == null) {
               var17 = var12;
            } else if (var17 != var12) {
               var17.addSuppressed(var12);
            }

            throw dev.nova.client.util.ReconstructedExceptions.<IOException>rethrow(var17);
         }
      } catch (IOException var13) {
         s = "Could not save config: " + var13.getMessage();
      }
   }

   private static int A(String var0, int var1) {
      if (var0 == null) {
         return var1;
      }

      try {
         return Integer.parseInt(var0.trim());
      } catch (NumberFormatException var2) {
         return var1;
      }
   }

   private static long A(String var0, long var1) {
      if (var0 == null) {
         return var1;
      }

      try {
         return Long.parseLong(var0.trim());
      } catch (NumberFormatException var3) {
         return var1;
      }
   }

   private static int E(int var0) {
      return Math.max(1, Math.min(3, var0));
   }

   private static void Z() {
      fakeMediaEnabled = true;
      fakeMediaMasterEnabled = true;
      fakeMediaUseCustomName = true;
      fakeMediaBadgeEnabled = true;
      fakeMediaShowPluses = true;
      fakeMediaGameProfileEnabled = true;
      fakeMediaPlayerListEnabled = true;
      fakeMediaChatReplacementEnabled = true;
   }

   private static String G(String var0, String var1) {
      return var0 != null && !var0.isBlank() ? var0.trim() : var1;
   }

   private static MutableText R(String var0) {
      if (var0 != null && !var0.isEmpty()) {
         MutableText var1 = Text.empty();
         Formatting var2 = null;
         StringBuilder var3 = new StringBuilder();

         for (int var4 = 0; var4 < var0.length(); var4++) {
            char var6 = var0.charAt(var4);
            Formatting var5;
            if ((var6 == 167 || var6 == '&') && var4 + 1 < var0.length() && (var5 = Formatting.byCode(var0.charAt(var4 + 1))) != null) {
               A(var1, var3, var2);
               var2 = var5 == Formatting.RESET ? null : var5;
               var4++;
            } else {
               var3.append(var6);
            }
         }

         A(var1, var3, var2);
         return var1;
      } else {
         return Text.empty();
      }
   }

   private static void A(MutableText var0, StringBuilder var1, Formatting var2) {
      if (!var1.isEmpty()) {
         MutableText var3 = Text.literal(var1.toString());
         if (var2 != null) {
            var3.formatted(var2);
         }

         var0.append(var3);
         var1.setLength(0);
      }
   }

   private static String A(String var0, boolean var1) {
      BigDecimal var2 = B(fakeBalanceExact);
      BigDecimal var3 = B(var0);
      if (var3.signum() == 0) {
         return fakeBalance;
      }

      BigDecimal var4 = var1 ? var2.add(var3) : var2.subtract(var3);
      if (var4.signum() < 0) {
         var4 = BigDecimal.ZERO;
      }

      fakeBalanceExact = C(var4);
      fakeBalance = D(var4);
      g();
      return fakeBalance;
   }

   private static void T(String var0) {
      if (X(var0)) {
         BigDecimal var1 = B(var0);
         fakeBalanceExact = C(var1);
         fakeBalance = D(var1);
         x();
      }
   }

   private static void T() {
      if (fakeBalanceExact == null || fakeBalanceExact.isBlank() || B(fakeBalanceExact).signum() == 0 && B(fakeBalance).signum() > 0) {
         fakeBalanceExact = C(B(fakeBalance));
      }

      if (fakeBalance == null || fakeBalance.isBlank()) {
         fakeBalance = D(B(fakeBalanceExact));
      }
   }

   private static boolean X(String var0) {
      return var0 != null && !var0.isBlank() ? var0.trim().matches("(?i)^\\$?\\s*[0-9][0-9,]*(?:\\.[0-9]+)?\\s*[KMBTQ]?$") : false;
   }

   private static void x() {
      if (X(fakeBalanceExact) || X(fakeBalance)) {
         BigDecimal var0 = X(fakeBalanceExact) ? B(fakeBalanceExact) : B(fakeBalance);
         ¢ = C(var0);
         Ê = D(var0);
      }
   }

   private static String A() {
      if (X(fakeBalanceExact) && B(fakeBalanceExact).signum() > 0) {
         x();
         return fakeBalanceExact;
      } else if (X(¢) && B(¢).signum() > 0) {
         return ¢;
      } else {
         return æ ? "0" : "";
      }
   }

   private static String Ģ() {
      if (X(fakeBalance) && B(fakeBalance).signum() > 0) {
         x();
         return fakeBalance;
      }

      if (X(Ê) && B(Ê).signum() > 0) {
         return Ê;
      }

      String var0 = A();
      return var0 != null && !var0.isBlank() ? D(B(var0)) : "";
   }

   private static String H(String var0) {
      if (var0 != null && !var0.isBlank()) {
         String var1 = var0.trim();
         return var1.startsWith("$") ? var1.substring(1).trim() : var1;
      } else {
         return "0";
      }
   }

   private static String G(String var0) {
      if (var0 == null) {
         return null;
      }

      String[] var1 = var0.trim().split("\\s+");
      if (var1.length < 2) {
         return null;
      }

      String var2 = var1[0].toLowerCase(Locale.ROOT);
      return !var2.equals("bal") && !var2.equals("balance") && !var2.equals("money") ? null : var1[1];
   }

   private static String C(String var0) {
      return var0.trim().toLowerCase(Locale.ROOT);
   }

   private static BigDecimal B(String var0) {
      BigDecimal var1 = BigDecimal.ONE;
      if (var0 != null && !var0.isBlank()) {
         String var2 = var0.trim().replace("$", "").replace(",", "").replace(" ", "");
         if (var2.isBlank()) {
            return BigDecimal.ZERO;
         }

         char var3 = var2.charAt(var2.length() - 1);
         switch (Character.toUpperCase(var3)) {
            case 'B':
               var1 = new BigDecimal("1000000000");
               break;
            case 'K':
               var1 = new BigDecimal("1000");
               break;
            case 'M':
               var1 = new BigDecimal("1000000");
               break;
            case 'Q':
               var1 = new BigDecimal("1000000000000000");
               break;
            case 'T':
               var1 = new BigDecimal("1000000000000");
         }

         if (var1.compareTo(BigDecimal.ONE) != 0) {
            var2 = var2.substring(0, var2.length() - 1);
         }

         try {
            return new BigDecimal(var2).multiply(var1);
         } catch (NumberFormatException var4) {
            return BigDecimal.ZERO;
         }
      } else {
         return BigDecimal.ZERO;
      }
   }

   private static String D(BigDecimal var0) {
      String[] var2 = new String[]{"", "K", "M", "B", "T", "Q"};
      BigDecimal var3 = new BigDecimal("1000");
      BigDecimal var4 = var0;

      int var1;
      for (var1 = 0; var4.compareTo(var3) >= 0 && var1 < var2.length - 1; var1++) {
         var4 = var4.divide(var3, 6, RoundingMode.HALF_UP);
      }

      return var4.setScale(2, RoundingMode.HALF_UP).stripTrailingZeros().toPlainString() + var2[var1];
   }

   private static String B(BigDecimal var0) {
      String[] var2 = new String[]{"", "K", "M", "B", "T", "Q"};
      BigDecimal var3 = new BigDecimal("1000");
      BigDecimal var4 = var0 == null ? BigDecimal.ZERO : var0;

      int var1;
      for (var1 = 0; var4.compareTo(var3) >= 0 && var1 < var2.length - 1; var1++) {
         var4 = var4.divide(var3, 6, RoundingMode.HALF_UP);
      }

      return var4.setScale(1, RoundingMode.DOWN).stripTrailingZeros().toPlainString() + var2[var1];
   }

   private static String C(BigDecimal var0) {
      BigDecimal var1 = var0 == null ? BigDecimal.ZERO : var0.max(BigDecimal.ZERO).setScale(2, RoundingMode.HALF_UP).stripTrailingZeros();
      String var2 = var1.toPlainString();
      int var3 = var2.indexOf(46);
      String var4 = var3 >= 0 ? var2.substring(0, var3) : var2;
      Serializable var5 = var3 >= 0 ? var2.substring(var3) : "";
      StringBuilder var6 = new StringBuilder(var4);

      for (int var7 = var6.length() - 3; var7 > 0; var7 -= 3) {
         var6.insert(var7, ',');
      }

      return var6.toString() + var5;
   }

   private static Style D(Style var0) {
      return var0.withColor(65280).withItalic(false);
   }

   private static Long A(Long var0) {
      return System.currentTimeMillis();
   }

   private static boolean B(long var0, Entry var2) {
      return var2.getValue() == null || (Long)var2.getValue() < var0;
   }

   public static String F(ItemStack var0) {
      if (!AuthenticationState.isAuthenticated()) {
         return null;
      }

      if (var0 != null && !var0.isEmpty() && enabled) {
         ItemStack var2 = M(var0);
         if (var2 == var0 && !ª.containsValue(var0.getItem())) {
            return null;
         }

         if (var2 == var0) {
            var2 = var0;
         }

         String var1;
         if ((var1 = A(var2.getItem())) == null) {
            return null;
         }

         BigDecimal var3 = B(var1);
         if (var3.signum() <= 0) {
            return null;
         }

         int var4 = Math.max(1, var0.getCount());
         BigDecimal var5 = var3.multiply(BigDecimal.valueOf(var4));
         return "$" + D(var5);
      } else {
         return null;
      }
   }

   public static String O(ItemStack var0) {
      if (AuthenticationState.isAuthenticated() && enabled && var0 != null && !var0.isEmpty()) {
         if (!ª.containsValue(var0.getItem())) {
            return null;
         } else {
            String var1 = A(var0.getItem());
            if (var1 != null && !var1.isBlank()) {
               BigDecimal var2 = B(var1);
               return var2.signum() <= 0 ? null : "$" + D(var2.multiply(BigDecimal.valueOf(Math.max(1, var0.getCount()))));
            } else {
               return null;
            }
         }
      } else {
         return null;
      }
   }

   public static String E(String var0) {
      if (AuthenticationState.isAuthenticated() && enabled && var0 != null && !var0.isBlank()) {
         String var1 = var0.trim();

         for (Entry var2 : ª.entrySet()) {
            String var4 = ((Item)var2.getKey()).getName().getString();
            if (var4.equalsIgnoreCase(var1)) {
               return ((Item)var2.getValue()).getName().getString();
            }
         }

         return null;
      } else {
         return null;
      }
   }

   public static String B(String var0, int var1) {
      if (AuthenticationState.isAuthenticated() && enabled && var0 != null && !var0.isBlank()) {
         String var2 = var0.trim();

         for (Entry var3 : ª.entrySet()) {
            if (((Item)var3.getKey()).getName().getString().equalsIgnoreCase(var2)) {
               ItemStack var5 = new ItemStack((ItemConvertible)var3.getKey(), Math.max(1, var1));
               return F(var5);
            }
         }

         return null;
      } else {
         return null;
      }
   }

   public static void ē() {
      if (balUpdaterEnabled && !Â.isEmpty()) {
         try {
            MinecraftClient var4 = MinecraftClient.getInstance();
            if (var4 != null) {
               ClientWorld var3 = var4.world;
               Collection var0;
               ScoreboardObjective var1;
               Scoreboard var2;
               if (var4.world != null
                  && (var2 = var3.getScoreboard()) != null
                  && (var1 = var2.getObjectiveForSlot(ScoreboardDisplaySlot.SIDEBAR)) != null
                  && (var0 = var2.getScoreboardEntries(var1)) != null) {
                  for (ScoreboardEntry var5 : (Iterable<ScoreboardEntry>)(Iterable<?>)(var0)) {
                     String var7;
                     Text var8;
                     String var9;
                     String var10;
                     String var11;
                     String var12;
                     if (var5 != null
                        && (var12 = var5.owner()) != null
                        && (var11 = Â.get(var10 = C(var12))) != null
                        && (var9 = (var8 = var5.display()) == null ? var5.name().getString() : var8.getString()) != null
                        && !var9.equals(Þ.get(var10))
                        && (var7 = J(var9, var11)) != null) {
                        MutableText var13 = Text.literal(var7);
                        Field var14 = dev.nova.client.loader.MappedReflection.getDeclaredField(var5.getClass(), "comp_2129");
                        var14.setAccessible(true);
                        var14.set(var5, var13);
                        Þ.put(var10, var7);
                     }
                  }

                  return;
               }
            }
         } catch (Exception var15) {
         }
      }
   }

   public static String J(String var0, String var1) {
      Matcher var2;
      if (var0 != null && var1 != null && (var2 = Pattern.compile("\\$\\s*\\d[\\d,.]*(?:\\.\\d+)?\\s*[KMBTkmbt]?").matcher(var0)).find()) {
         BigDecimal var3 = B(var2.group());
         BigDecimal var4 = B(var1);
         BigDecimal var5 = var3.add(var4);
         String var6 = D(var5);
         return var0.substring(0, var2.start()) + "$ " + var6 + var0.substring(var2.end());
      } else {
         return null;
      }
   }

   @Environment(EnvType.CLIENT)
   public static final class BlockSwap {
      private final String component1;
      private final String component2;

      public BlockSwap(String component1, String component2) {
         this.component1 = component1;
         this.component2 = component2;
      }

      public String component1() { return this.component1; }

      public String component2() { return this.component2; }

      @Override public final boolean equals(Object candidate) {
         if (this == candidate) return true;
         if (candidate == null || candidate.getClass() != BlockSwap.class) return false;
         BlockSwap other = (BlockSwap) candidate;
         return java.util.Objects.equals(this.component1, other.component1)
            && java.util.Objects.equals(this.component2, other.component2);
      }

      @Override public final int hashCode() {
         int hash = 0;
         hash = 31 * hash + java.util.Objects.hashCode(this.component1);
         hash = 31 * hash + java.util.Objects.hashCode(this.component2);
         return hash;
      }

      @Override public final String toString() {
         StringBuilder text = new StringBuilder("BlockSwap[");
         text.append("component1=").append((Object) this.component1);
         text.append(", component2=").append((Object) this.component2);
         return text.append(']').toString();
      }

      public String B() {
         return this.component1.replace("minecraft:", "") + " -> " + this.component2.replace("minecraft:", "");
      }

      public String A() {
         String var1 = NovaSettings.f.get(this.component2);
         if (var1 != null && !var1.isBlank()) {
            return var1;
         }

         String var2 = NovaSettings.Í.get(this.component2);
         return var2 != null && !var2.isBlank() ? var2 : NovaSettings.Ï.get(this.component2);
      }
   }

   @Environment(EnvType.CLIENT)
   private static final class LootdropSwap {
      private final SoundEvent component1;
      private final long component2;

      private LootdropSwap(SoundEvent component1, long component2) {
         this.component1 = component1;
         this.component2 = component2;
      }

      public SoundEvent component1() { return this.component1; }

      public long component2() { return this.component2; }

      @Override public final boolean equals(Object candidate) {
         if (this == candidate) return true;
         if (candidate == null || candidate.getClass() != LootdropSwap.class) return false;
         LootdropSwap other = (LootdropSwap) candidate;
         return java.util.Objects.equals(this.component1, other.component1)
            && this.component2 == other.component2;
      }

      @Override public final int hashCode() {
         int hash = 0;
         hash = 31 * hash + java.util.Objects.hashCode(this.component1);
         hash = 31 * hash + Long.hashCode(this.component2);
         return hash;
      }

      @Override public final String toString() {
         StringBuilder text = new StringBuilder("LootdropSwap[");
         text.append("component1=").append((Object) this.component1);
         text.append(", component2=").append((Object) this.component2);
         return text.append(']').toString();
      }

   }

   @Environment(EnvType.CLIENT)
   public enum RigMode {
      OFF("Off"),
      PAPER("Paper"),
      FIFTY_FIFTY("50/50"),
      RUSSIAN("Russian"),
      FORTY_FIVE_FORTY_FIVE_TEN("45/45/10"),
      BLACKJACK("Black jack"),
      BACCARAT("Baccarat");

      private final String C;

      RigMode(String var3) {
         this.C = var3;
      }

      public String A() {
         return this.C;
      }
   }
}
