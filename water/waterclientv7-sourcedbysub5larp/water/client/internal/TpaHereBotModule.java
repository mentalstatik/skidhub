package water.client.internal;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Queue;
import java.util.Set;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.ThreadLocalRandom;
import java.util.function.BiPredicate;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.DeathScreen;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.client.network.ClientPlayNetworkHandler;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.network.PlayerListEntry;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.network.packet.s2c.play.GameMessageS2CPacket;
import net.minecraft.registry.Registries;
import net.minecraft.util.Hand;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import org.lwjgl.glfw.GLFW;
import water.client.module.FeatureModule;
import water.client.module.ModuleManager;

@Environment(EnvType.CLIENT)
public final class TpaHereBotModule extends CombatNotificationModule {
  private static final Pattern PATTERN = Pattern.compile("[A-Za-z0-9._]{1,32}");
  private static final Pattern primaryPATTERN = Pattern.compile("§.");
  private static final Pattern secondaryPATTERN =
      Pattern.compile("you need to wait another ([\\d.]+) seconds? to execute a command");
  private static final Pattern tertiaryPATTERN =
      Pattern.compile("(that|this) (user|player) is not online|player is not online");
  private static final Pattern quaternaryPATTERN =
      Pattern.compile("^you sent (\\S+) (a )?teleport( here)? request");
  private static final String[] STRING_ARRAY =
      new String[] {"netherite", "diamond", "iron", "stone", "golden", "wooden"};
  final CombatModeSetting weaponSetting;
  private final CombatBooleanSetting attackSetting;
  final CombatBooleanSetting shieldBreakerSetting;
  final CombatModeSetting placementSetting;
  final CombatStringListSetting customBlocksSetting;
  final CombatNumberSetting blockSlotSetting;
  final CombatModeSetting blockPositionSetting;
  final CombatNumberSetting attackRadiusSetting;
  private final CombatNumberSetting swordSlotSetting;
  final CombatNumberSetting swordHitsSetting;
  final CombatNumberSetting bowSlotSetting;
  final CombatNumberSetting bowRangeSetting;
  private final CombatModeSetting commandSetting;
  private final CombatModeSetting orderSetting;
  private final CombatStringSetting lettersSetting;
  private final CombatStringSetting startLetterSetting;
  private final CombatBooleanSetting numbersSetting;
  private final CombatBooleanSetting bedrockSetting;
  private final CombatBooleanSetting repeatSetting;
  private final CombatNumberSetting delaySetting;
  private final CombatBooleanSetting skipOfflineSetting;
  private final CombatBooleanSetting joinersFirstSetting;
  private final CombatStringListSetting neverRequestSetting;
  private final CombatNumberSetting sendMinutesSetting;
  private final CombatNumberSetting restMinutesSetting;
  private final CombatNumberSetting pauseRadiusSetting;
  private final CombatNumberSetting resumeAfterSetting;
  private final CombatNumberSetting eatBelowSetting;
  private final CombatNumberSetting appleSlotSetting;
  private final CombatNumberSetting eatCooldownSetting;
  private final CombatBooleanSetting enchantedFirstSetting;
  private final CombatBooleanSetting autoRespawnSetting;
  private final CombatStringSetting respawnCommandSetting;
  private final CombatBooleanSetting autoSellSetting;
  private final CombatStringListSetting neverSellSetting;
  private final AutoSellController autoSellController;
  final CombatStringListSetting friendsSetting;
  final TeleportTrapController teleportTrapController;
  private final TeleportConfirmation teleportConfirmation;
  private final PlayerNameCompleter playerNameCompleter;
  private final Queue<String> strings;
  private boolean enabled;
  private String string;
  private final Set<String> stringsSet;
  private final Map<String, Long> longValuesByString;
  private final Map<String, Long> longValuesByStringMap;
  private final Set<String> primaryStrings;
  private final ArrayDeque<String> stringsArrayDeque;
  private TpaHereBotModule.ScanPhase scanPhase;
  private int primaryCount;
  private int secondaryCount;
  private long timestamp;
  private TpaHereBotModule.SplitRequestTask splitRequestTask;
  private List<String> stringsList;
  private int commandSuggestionScroll;
  private TpaHereBotModule.RequestTask requestTask;
  private final Map<String, TpaHereBotModule.CandidateNames> candidateNamessByString;
  private String primaryString;
  private boolean primaryEnabled;
  private List<String> secondaryStrings;
  private List<String> tertiaryStrings;
  private int commandSuggestionScrollCount;
  private final List<TpaHereBotModule.CompletionRequest> completionRequests;
  private long at;
  private int tertiaryCount;
  private long atTimestamp;
  private final Map<String, Set<String>> stringsByString;
  private final ArrayDeque<String> quaternaryStrings;
  private final Set<String> quinaryStrings;
  private String secondaryString;
  private boolean secondaryEnabled;
  private int quaternaryCount;
  private long updatedAtMillis;
  private long primaryTimestamp;
  private String tertiaryString;
  private long secondaryUpdatedAtMillis;
  private boolean tertiaryEnabled;
  private long updatedAtMillisTimestamp;
  private final List<TpaHereBotModule.NearbyPlayer> nearbyPlayers;
  private long secondaryTimestamp;
  private boolean quaternaryEnabled;
  private long primaryUpdatedAtMillis;
  private boolean quinaryEnabled;
  private boolean senaryEnabled;
  private int slot;
  private int count;
  private int selectedSlot;
  private int quinaryCount;
  private boolean septenaryEnabled;
  private float health;
  private long tertiaryTimestamp;
  private boolean octonaryEnabled;
  private boolean nonaryEnabled;
  private boolean denaryEnabled;
  private long quaternaryTimestamp;
  private long quinaryTimestamp;
  private int senaryCount;
  private int septenaryCount;
  private int octonaryCount;
  private int nonaryCount;
  private int denaryCount;
  private int additionalCountCount;
  private int hitCount;
  private int applesConsumed;
  private int deathCount;

  public TpaHereBotModule() {
    CombatServer.ensureInitialized();
    super("TPAhere Bot");
    this.weaponSetting =
        this.getApplyCombatModule("weapon", new CombatModeSetting("Weapon", "Bow", "Bow", "Sword"));
    this.attackSetting =
        this.getApplyCombatModule("attack", new CombatBooleanSetting("Attack", true));
    this.shieldBreakerSetting =
        this.getApplyCombatModule(
            "shield-breaker", new CombatBooleanSetting("Shield Breaker", true));
    this.placementSetting =
        this.getApplyCombatModule(
            "placement",
            new CombatModeSetting(
                "Placement block",
                "Cobweb",
                "None",
                "Cobweb",
                "Slime Block",
                "Honey Block",
                "Stone",
                "Obsidian",
                "Oak Planks",
                "Custom"));
    this.customBlocksSetting =
        this.getApplyCombatModule(
            "custom-blocks", new CombatStringListSetting("Custom blocks", "minecraft:cobweb"));
    this.blockSlotSetting =
        this.getApplyCombatModule(
            "block-slot",
            new CombatNumberSetting("Block Slot (0 = auto)", 0.0F, 0.0F, 9.0F).isInfinite(1.0F));
    this.blockPositionSetting =
        this.getApplyCombatModule(
            "block-position",
            new CombatModeSetting(
                "Block position", "Feet", "Feet", "Below", "Adjacent", "Target feet"));
    this.attackRadiusSetting =
        this.getApplyCombatModule(
            "attack-radius",
            new CombatNumberSetting("Attack Radius", 1.5F, 0.5F, 6.0F).isInfinite(0.1F));
    this.swordSlotSetting =
        this.getApplyCombatModule(
            "sword-slot",
            new CombatNumberSetting("Sword Slot (0 = auto)", 0.0F, 0.0F, 9.0F).isInfinite(1.0F));
    this.swordHitsSetting =
        this.getApplyCombatModule(
            "sword-hits",
            new CombatNumberSetting("Sword hits before bow", 3.0F, 0.0F, 8.0F).isInfinite(1.0F));
    this.bowSlotSetting =
        this.getApplyCombatModule(
            "bow-slot",
            new CombatNumberSetting("Bow Slot (0 = auto)", 0.0F, 0.0F, 9.0F).isInfinite(1.0F));
    this.bowRangeSetting =
        this.getApplyCombatModule(
            "bow-range", new CombatNumberSetting("Bow Range", 12.0F, 2.0F, 32.0F).isInfinite(1.0F));
    this.commandSetting =
        this.getApplyCombatModule(
            "command", new CombatModeSetting("Command", "tpahere", "tpahere", "tpa"));
    this.orderSetting =
        this.getApplyCombatModule(
            "order", new CombatModeSetting("Order", "A to Z", "A to Z", "Z to A", "Random"));
    this.lettersSetting =
        this.getApplyCombatModule(
            "letters", new CombatStringSetting("Letters", "").getCombatStringSetting());
    this.startLetterSetting =
        this.getApplyCombatModule(
            "start-letter", new CombatStringSetting("Start Letter", "").getCombatStringSetting());
    this.numbersSetting =
        this.getApplyCombatModule("numbers", new CombatBooleanSetting("Include 0-9 and _", false));
    this.bedrockSetting =
        this.getApplyCombatModule(
            "bedrock", new CombatBooleanSetting("Bedrock Players Only", false));
    this.repeatSetting =
        this.getApplyCombatModule("repeat", new CombatBooleanSetting("Repeat Forever", true));
    this.delaySetting =
        this.getApplyCombatModule(
            "delay", new CombatNumberSetting("Delay (s)", 1.0F, 0.25F, 30.0F).isInfinite(0.25F));
    this.skipOfflineSetting =
        this.getApplyCombatModule(
            "skip-offline", new CombatBooleanSetting("Skip Offline Players", true));
    this.joinersFirstSetting =
        this.getApplyCombatModule(
            "joiners-first", new CombatBooleanSetting("New Players First", false));
    this.neverRequestSetting =
        this.getApplyCombatModule("never-request", new CombatStringListSetting("Never Request"));
    this.sendMinutesSetting =
        this.getApplyCombatModule(
            "send-minutes",
            new CombatNumberSetting("Send For (min, 0 = always)", 0.0F, 0.0F, 240.0F)
                .isInfinite(1.0F));
    this.restMinutesSetting =
        this.getApplyCombatModule(
            "rest-minutes",
            new CombatNumberSetting("Then Rest (min)", 0.0F, 0.0F, 240.0F).isInfinite(1.0F));
    this.pauseRadiusSetting =
        this.getApplyCombatModule(
            "pause-radius",
            new CombatNumberSetting("Pause Radius", 6.0F, 1.0F, 64.0F).isInfinite(0.5F));
    this.resumeAfterSetting =
        this.getApplyCombatModule(
            "resume-after",
            new CombatNumberSetting("Resume After (s)", 2.5F, 0.0F, 60.0F).isInfinite(0.5F));
    this.eatBelowSetting =
        this.getApplyCombatModule(
            "eat-below",
            new CombatNumberSetting("Eat Below (hearts, 0 = never)", 5.0F, 0.0F, 10.0F)
                .isInfinite(0.5F));
    this.appleSlotSetting =
        this.getApplyCombatModule(
            "apple-slot",
            new CombatNumberSetting("Apple Slot (0 = auto)", 0.0F, 0.0F, 9.0F).isInfinite(1.0F));
    this.eatCooldownSetting =
        this.getApplyCombatModule(
            "eat-cooldown",
            new CombatNumberSetting("Eat Cooldown (s)", 2.5F, 0.5F, 30.0F).isInfinite(0.5F));
    this.enchantedFirstSetting =
        this.getApplyCombatModule(
            "enchanted-first", new CombatBooleanSetting("Enchanted Apples First", false));
    this.autoRespawnSetting =
        this.getApplyCombatModule("auto-respawn", new CombatBooleanSetting("Auto Respawn", true));
    this.respawnCommandSetting =
        this.getApplyCombatModule(
            "respawn-command",
            new CombatStringSetting("Respawn Command", "").getCombatStringSetting());
    this.autoSellSetting =
        this.getApplyCombatModule("auto-sell", new CombatBooleanSetting("Auto Sell", true));
    this.neverSellSetting =
        this.getApplyCombatModule(
            "never-sell",
            new CombatStringListSetting(
                    "Never Sell", "diamond_sword", "golden_apple", "totem_of_undying")
                .getCombatStringListSetting());
    CombatStringListSetting neverSellSetting2 = this.neverSellSetting;
    BiPredicate<Integer, net.minecraft.item.ItemStack> biPredicate = this::isOf;
    this.autoSellController =
        new AutoSellController(this, neverSellSetting2, biPredicate, this::resetUpdatedAtMillis);
    this.friendsSetting =
        this.getApplyCombatModule("friends", new CombatStringListSetting("Friends"));
    this.teleportTrapController = new TeleportTrapController();
    this.teleportConfirmation = new TeleportConfirmation(this);
    this.playerNameCompleter = new PlayerNameCompleter();
    this.strings = new ConcurrentLinkedQueue<>();
    this.enabled = true;
    this.string = "";
    this.stringsSet = new HashSet<>();
    this.longValuesByString = new HashMap<>();
    this.longValuesByStringMap = new HashMap<>();
    this.primaryStrings = new HashSet<>();
    this.stringsArrayDeque = new ArrayDeque<>();
    this.scanPhase = TpaHereBotModule.ScanPhase.DETECT;
    this.primaryCount = -1;
    this.secondaryCount = -1;
    this.stringsList = List.of();
    this.candidateNamessByString = new HashMap<>();
    this.primaryString = "";
    this.secondaryStrings = List.of();
    this.tertiaryStrings = List.of();
    this.completionRequests = new ArrayList<>();
    this.stringsByString = new HashMap<>();
    this.quaternaryStrings = new ArrayDeque<>();
    this.quinaryStrings = new HashSet<>();
    this.secondaryString = "";
    this.tertiaryString = "";
    this.tertiaryEnabled = true;
    this.nearbyPlayers = new ArrayList<>();
    this.slot = -1;
    this.selectedSlot = -1;
    this.getCombatBooleanSetting();
    this.customBlocksSetting.getApplyCombatSettingRegistry(
        () -> this.placementSetting.canKrispy("Custom"));
    this.placementSetting.computeCombatSetting(
        () -> this.teleportTrapController.getNetworkHandler(MinecraftClient.getInstance()));
    this.blockPositionSetting.computeCombatSetting(
        () -> this.teleportTrapController.getNetworkHandler(MinecraftClient.getInstance()));
    this.weaponSetting.computeCombatSetting(
        () -> this.teleportTrapController.getNetworkHandler(MinecraftClient.getInstance()));
    this.lettersSetting.computeCombatSetting(this::isEnabledForStringsSet);
    this.startLetterSetting.computeCombatSetting(this::isEnabledForStringsSet);
    this.orderSetting.computeCombatSetting(this::isEnabledForStringsSet);
    this.numbersSetting.computeCombatSetting(this::isEnabledForStringsSet);
    this.bedrockSetting.computeCombatSetting(this::isEnabledForStringsSet);
    this.startLetterSetting.getApplyCombatSettingRegistry(
        () -> {
          return !this.orderSetting.canKrispy("Random");
        });
    this.restMinutesSetting.getApplyCombatSettingRegistry(
        () -> {
          return this.sendMinutesSetting.getSecondaryDistance() > 0.0F;
        });
    this.attackRadiusSetting.getApplyCombatSettingRegistry(
        () -> {
          return this.attackSetting.isKrispy() && !this.isWeapon();
        });
    this.swordHitsSetting.getApplyCombatSettingRegistry(this::isWeapon);
    this.bowSlotSetting.getApplyCombatSettingRegistry(this::isWeapon);
    this.bowRangeSetting.getApplyCombatSettingRegistry(this::isWeapon);
    this.swordSlotSetting.getApplyCombatSettingRegistry(
        () -> {
          return this.attackSetting.isKrispy() || this.isWeapon();
        });
    CombatSetting[] combatSettingArray = new CombatSetting[3];
    combatSettingArray[0] = this.appleSlotSetting;
    combatSettingArray[1] = this.eatCooldownSetting;
    combatSettingArray[2] = this.enchantedFirstSetting;
    for (int index = 0; index < 3; index++) {
      CombatSetting combatSetting = combatSettingArray[index];
      combatSetting.getApplyCombatSettingRegistry(
          () -> {
            return this.eatBelowSetting.getSecondaryDistance() > 0.0F;
          });
    }
    this.respawnCommandSetting.getApplyCombatSettingRegistry(this.autoRespawnSetting::isKrispy);
    this.neverSellSetting.getApplyCombatSettingRegistry(this.autoSellSetting::isKrispy);
    this.autoSellSetting.computeCombatSetting(
        () -> {
          TpaHereBotModule tpaHereBotModule6 = this;
          if (!tpaHereBotModule6.autoSellSetting.isKrispy()) {
            this.autoSellController.clear(MinecraftClient.getInstance());
          }
        });
    this.neverRequestSetting.getCombatStringListSettingForCombatStringListSetting();
    this.respawnCommandSetting.getCombatStringSettingForCombatStringSetting();
  }

  @Override
  public boolean persistEnabled() {
    return false;
  }

  @Override
  public void onEnable() {
    label21:
    {
      this.teleportTrapController.getNetworkHandler(MinecraftClient.getInstance());
      this.clear();
      if (!this.enabled) {
        List krispy = this.getKrispy();
        if (krispy.contains(this.string)) {
          break label21;
        }
      }
      this.string = this.getStartLetter();
      this.stringsSet.clear();
      this.enabled = false;
    }
    DeferredActionQueue.ActionKey actionKey = DeferredActionQueue.getActionKey().getActionKey();
    var unusedResult1 = "/" + this.commandSetting.getKrispy();
    actionKey = actionKey.quaternaryGetActionKey().getActionKey();
    this.canKrispy();
    actionKey = actionKey.quaternaryGetActionKey();
    if (this.orderSetting.canKrispy("Random")) {
    } else {
      var unusedResult2 = " from " + this.string.toUpperCase(Locale.ROOT);
    }
    actionKey = actionKey.getActionKey().getActionKey();
    long amount = this.getAmount();
    format(amount);
    actionKey = actionKey.quaternaryGetActionKey();
    if (this.attackSetting.isKrispy()) {
    } else {
    }
    DeferredActionQueue.ActionKey actionKey2 = actionKey.getActionKey();
    this.initialize();
    FeatureModule.ensureInitialized();
  }

  @Override
  public void onDisable() {
    this.teleportTrapController.getNetworkHandler(MinecraftClient.getInstance());
    this.autoSellController.clear(MinecraftClient.getInstance());
    MinecraftClient instance = MinecraftClient.getInstance();
    this.getActiveItem(instance);
    this.playerNameCompleter.clear();
    this.strings.clear();
    Object value2 = null;
    this.requestTask = (TpaHereBotModule.RequestTask) value2;
    Object value3 = null;
    this.splitRequestTask = (TpaHereBotModule.SplitRequestTask) value3;
    if (this.septenaryCount <= 0) {
      if (this.additionalCountCount <= 0) {
        return;
      }
    }
    DeferredActionQueue.ActionKey actionKey = DeferredActionQueue.getActionKey();
    this.getAppend();
    DeferredActionQueue.ActionKey actionKey2 = actionKey.getActionKey();
    this.initialize();
  }

  private void isEnabledForStringsSet() {
    this.enabled = true;
    if (this.isEnabled()) {
      this.clear();
      this.string = this.getStartLetter();
      this.stringsSet.clear();
      this.enabled = false;
    }
  }

  private void clear() {
    long updatedAtMillisTimestamp2 = System.currentTimeMillis();
    this.playerNameCompleter.clear();
    this.strings.clear();
    this.longValuesByString.clear();
    this.longValuesByStringMap.clear();
    this.primaryStrings.clear();
    this.stringsArrayDeque.clear();
    this.scanPhase = TpaHereBotModule.ScanPhase.DETECT;
    this.primaryCount = -1;
    this.secondaryCount = -1;
    Object value2 = null;
    this.splitRequestTask = (TpaHereBotModule.SplitRequestTask) value2;
    this.stringsList = List.of();
    this.commandSuggestionScroll = 0;
    Object value3 = null;
    this.requestTask = (TpaHereBotModule.RequestTask) value3;
    this.candidateNamessByString.clear();
    this.primaryString = "";
    this.primaryEnabled = false;
    this.completionRequests.clear();
    this.tertiaryStrings = List.of();
    this.commandSuggestionScrollCount = 0;
    this.tertiaryCount = 0;
    this.stringsByString.clear();
    this.quaternaryStrings.clear();
    this.quinaryStrings.clear();
    MinecraftClient instance = MinecraftClient.getInstance();
    String text;
    if (instance.getSession() == null) {
      text = "";
    } else {
      String username = instance.getSession().getUsername();
      text = computeString(username);
    }
    this.secondaryString = text;
    this.secondaryEnabled = false;
    this.quaternaryCount = 0;
    this.updatedAtMillis = 0L;
    this.primaryTimestamp = 0L;
    this.tertiaryString = "";
    this.tertiaryEnabled = true;
    this.updatedAtMillisTimestamp = updatedAtMillisTimestamp2;
    this.nearbyPlayers.clear();
    this.secondaryTimestamp = 0L;
    this.quaternaryEnabled = false;
    this.primaryUpdatedAtMillis = updatedAtMillisTimestamp2;
    this.quinaryEnabled = false;
    this.senaryEnabled = false;
    this.tertiaryTimestamp = 0L;
    this.octonaryEnabled = false;
    this.nonaryEnabled = false;
    this.denaryEnabled = false;
    this.senaryCount = 0;
    this.autoSellController.clear();
    this.teleportConfirmation.resetObject();
    this.denaryCount = 0;
    this.nonaryCount = 0;
    this.octonaryCount = 0;
    this.septenaryCount = 0;
    this.deathCount = 0;
    this.applesConsumed = 0;
    this.hitCount = 0;
    this.additionalCountCount = 0;
  }

  @CombatServerRestriction
  public void onPacket(CombatPacketEvent combatPacketEvent) {
    if (this.playerNameCompleter.canSuggestions(combatPacketEvent.packet)) {
      combatPacketEvent.resetEnabledForCombatCancellableEvent();
    } else if (combatPacketEvent.packet instanceof GameMessageS2CPacket gameMessageS2CPacket
        && gameMessageS2CPacket.content() != null) {
      if (this.strings.size() < 256) {
        this.strings.offer(gameMessageS2CPacket.content().getString());
      }
    }
  }

  @CombatServerRestriction
  public void onTick(CombatClientTickEvent combatClientTickEvent) {
    MinecraftClient instance = MinecraftClient.getInstance();
    ClientPlayerEntity player2 = instance.player;
    ClientPlayNetworkHandler networkHandler = instance.getNetworkHandler();
    if (player2 != null
        && instance.world != null
        && networkHandler != null
        && instance.interactionManager != null) {
      this.teleportConfirmation.canActionKey(instance);
      long updatedAtMillis2 = System.currentTimeMillis();
      this.find(updatedAtMillis2);
      if (updatedAtMillis2 - this.updatedAtMillisTimestamp > 60000L) {
        this.prune(updatedAtMillis2);
      }
      if (this.isDead(instance, player2, updatedAtMillis2)) {
        this.teleportTrapController.getNetworkHandler(instance);
        this.autoSellController.clear(instance);
        this.resetPrimaryEnabled();
      } else {
        this.getKrispy(networkHandler);
        this.scanNear(instance, player2);
        label59:
        if (this.autoSellController.matchesState()) {
          if (this.nearbyPlayers.isEmpty()) {
            if (!this.canAmount(player2, updatedAtMillis2)) {
              break label59;
            }
          }
          this.autoSellController.clear(instance);
        }
        if (!this.canInventoryForUseKey(instance, player2, updatedAtMillis2)) {
          if (!this.canInventory(instance, player2, updatedAtMillis2)) {
            this.isKrispy(instance);
            if (this.teleportTrapController.isEnabled()) {
              this.resetPrimaryEnabled();
              return;
            }
            this.pumpSweep(updatedAtMillis2);
            if (this.canAmount(updatedAtMillis2)) {
              this.resetPrimaryEnabled();
              return;
            }
            if (this.autoSellSetting.isKrispy()
                && this.autoSellController.matchesMinecraftClient(
                    instance,
                    player2,
                    networkHandler,
                    updatedAtMillis2,
                    updatedAtMillis2 >= this.primaryTimestamp
                        && updatedAtMillis2 - this.updatedAtMillis >= 400L)) {
              this.resetPrimaryEnabled();
            } else {
              if (!this.canAmountForSendMinutesSetting(updatedAtMillis2)
                  && updatedAtMillis2 >= this.primaryTimestamp) {
                this.canKrispy(networkHandler, updatedAtMillis2);
                return;
              }
            }
            return;
          }
        }
        this.teleportTrapController.isUsingItem(instance);
        this.resetPrimaryEnabled();
      }
    } else {
      this.teleportTrapController.getNetworkHandler(instance);
      this.autoSellController.clear(instance);
      this.getActiveItem(instance);
      this.resetPrimaryEnabled();
    }
  }

  public BlockPos getBlockInteractionRange() {
    return this.teleportTrapController.getBlockInteractionRange();
  }

  public void updateSecondaryEnabled(Entity entity) {
    this.teleportTrapController.updateSecondaryEnabled(entity);
  }

  boolean isWeapon() {
    return this.weaponSetting.canKrispy("Bow");
  }

  boolean canComputeString(String text) {
    return this.canComputeStringWithString(text);
  }

  boolean isCommand() {
    return this.commandSetting.canKrispy("tpahere");
  }

  private void resetPrimaryEnabled() {
    if (this.requestTask != null) {
      this.requestTask.primaryEnabled = true;
    }
  }

  private void canKrispy(ClientPlayNetworkHandler clientPlayNetworkHandler, long updatedAtMillis2) {
    switch (this.scanPhase) {
      case DETECT:
        long longValue = updatedAtMillis2;
        this.canKrispy(longValue);
        break;
      case COLLECT:
        long at2 = updatedAtMillis2;
        ClientPlayNetworkHandler clientPlayNetworkHandler2 = clientPlayNetworkHandler;
        this.canKrispyForSplitRequestTask(clientPlayNetworkHandler2, at2);
        break;
      case SEND:
        long updatedAtMillis3 = updatedAtMillis2;
        ClientPlayNetworkHandler clientPlayNetworkHandler3 = clientPlayNetworkHandler;
        this.getRemove(clientPlayNetworkHandler3, updatedAtMillis3);
        break;
      case PICK:
        long updatedAtMillis4 = updatedAtMillis2;
        ClientPlayNetworkHandler clientPlayNetworkHandler4 = clientPlayNetworkHandler;
        this.isKrispy(clientPlayNetworkHandler4, updatedAtMillis4);
    }
  }

  private void canKrispy(long longValue) {
    String text;
    if (this.orderSetting.canKrispy("Random")) {
      text = "a";
    } else {
      text = this.string;
    }
    String text2 = text;
    if (this.primaryCount < 0) {
      if (this.secondaryCount < 0) {
        TpaHereBotModule tpaHereBotModule = this;
        this.primaryCount =
            this.playerNameCompleter.getSendPacket(
                this.getKrispy(text2), PlayerNameCompleter.RequestStyle.SLASH);
        tpaHereBotModule = this;
        this.secondaryCount =
            this.playerNameCompleter.getSendPacket(
                this.getKrispy(text2), PlayerNameCompleter.RequestStyle.BARE);
        this.timestamp = (longValue + 5000L);
        return;
      }
    }
    if (this.playerNameCompleter.computeList(this.primaryCount) != null) {
      this.playerNameCompleter.setRequestStyle(PlayerNameCompleter.RequestStyle.SLASH);
    } else {
      if (this.playerNameCompleter.computeList(this.secondaryCount) != null) {
        this.playerNameCompleter.setRequestStyle(PlayerNameCompleter.RequestStyle.BARE);
      } else {
        if (longValue < this.timestamp) {
          return;
        }
      }
    }
    this.playerNameCompleter.updateEnabled(this.primaryCount);
    this.playerNameCompleter.updateEnabled(this.secondaryCount);
    if (this.joinersFirstSetting.isKrispy()) {
      this.clearForCompletionRequests();
    }
    if (this.orderSetting.canKrispy("Random")) {
      DeferredActionQueue.ActionKey actionKey = DeferredActionQueue.getActionKey().getActionKey();
      String.join("", this.getKrispy()).toUpperCase(Locale.ROOT);
      DeferredActionQueue.ActionKey actionKey2 = actionKey.quaternaryGetActionKey();
      this.initialize();
      this.scanPhase = TpaHereBotModule.ScanPhase.PICK;
    } else {
      this.resetSplitRequestTask();
    }
  }

  private void resetSplitRequestTask() {
    this.splitRequestTask = new TpaHereBotModule.SplitRequestTask(this.string);
    this.scanPhase = TpaHereBotModule.ScanPhase.COLLECT;
  }

  private void canKrispyForSplitRequestTask(
      ClientPlayNetworkHandler clientPlayNetworkHandler, long at2) {
    if (this.splitRequestTask.canProfile(clientPlayNetworkHandler, at2)) {
      TpaHereBotModule.SplitRequestTask splitRequestTask2 = this.splitRequestTask;
      Object value2 = null;
      this.splitRequestTask = (TpaHereBotModule.SplitRequestTask) value2;
      if (this.orderSetting.canKrispy("Random")) {
        String string2 = splitRequestTask2.string;
        TpaHereBotModule.CandidateNames candidateNames = this.bucket(string2);
        candidateNames.enabled = true;
        candidateNames.at = at2;
        candidateNames.strings = splitRequestTask2.strings;
        var strings2 = splitRequestTask2.strings;
        candidateNames.stringsList = this.matchesString(strings2);
        if (splitRequestTask2.strings.isEmpty()) {
          DeferredActionQueue.ActionKey actionKey = DeferredActionQueue.getActionKey();
          if (splitRequestTask2.primaryEnabled) {
          } else {
          }
          DeferredActionQueue.ActionKey actionKey2 = actionKey.getActionKey();
          splitRequestTask2.string.toUpperCase(Locale.ROOT);
          DeferredActionQueue.ActionKey actionKey3 = actionKey2.quaternaryGetActionKey();
          this.initialize();
        }
        this.scanPhase = TpaHereBotModule.ScanPhase.PICK;
      } else {
        var strings3 = splitRequestTask2.strings;
        this.stringsList = this.matchesString(strings3);
        this.commandSuggestionScroll = 0;
        if (this.stringsList.isEmpty()) {
          DeferredActionQueue.ActionKey actionKey4 = DeferredActionQueue.getActionKey();
          if (splitRequestTask2.primaryEnabled) {
          } else {
          }
          DeferredActionQueue.ActionKey actionKey5 = actionKey4.getActionKey();
          splitRequestTask2.string.toUpperCase(Locale.ROOT);
          DeferredActionQueue.ActionKey actionKey6 = actionKey5.quaternaryGetActionKey();
          if (splitRequestTask2.primaryEnabled) {
          } else {
          }
          DeferredActionQueue.ActionKey actionKey7 = actionKey6.getActionKey();
          this.initialize();
        } else {
          DeferredActionQueue.ActionKey actionKey8 = DeferredActionQueue.getActionKey();
          String string3 = splitRequestTask2.string;
          if (matchesCharacterWithString(string3)) {
          } else {
          }
          DeferredActionQueue.ActionKey actionKey9 = actionKey8.getActionKey();
          splitRequestTask2.string.toUpperCase(Locale.ROOT);
          DeferredActionQueue.ActionKey actionKey10 =
              actionKey9.quaternaryGetActionKey().getActionKey();
          Integer.valueOf(this.stringsList.size());
          DeferredActionQueue.ActionKey actionKey11 = actionKey10.quaternaryGetActionKey();
          if (this.stringsList.size() == 1) {
          } else {
          }
          DeferredActionQueue.ActionKey actionKey12 = actionKey11.getActionKey();
          if (splitRequestTask2.enabled) {
          } else {
          }
          DeferredActionQueue.ActionKey actionKey13 = actionKey12.getActionKey();
          this.initialize();
        }
        this.scanPhase = TpaHereBotModule.ScanPhase.SEND;
      }
    }
  }

  private void getRemove(ClientPlayNetworkHandler clientPlayNetworkHandler, long updatedAtMillis2) {
    if (this.requestTask == null) {
      this.requestTask = this.getRemove();
    }
    while (true) {
      if (this.requestTask != null) {
        break;
      }
      if (this.commandSuggestionScroll >= this.stringsList.size()) {
        break;
      }
      var stringsList2 = this.stringsList;
      int commandSuggestionScroll2 = this.commandSuggestionScroll;
      this.commandSuggestionScroll = (this.commandSuggestionScroll + 1);
      String text = stringsList2.get(commandSuggestionScroll2);
      String text2 = computeStringWithString(text);
      if (!this.stringsSet.contains(text2)) {
        if (!this.matchesString(text2, updatedAtMillis2)) {
          if (!this.canComputeStringWithString(text)) {
            this.requestTask = new TpaHereBotModule.RequestTask(text, false);
          }
        }
      }
    }
    if (this.requestTask == null) {
      this.clearForStringsSet();
    } else {
      if (this.requestTask.getKrispy(clientPlayNetworkHandler, updatedAtMillis2)
          != TpaHereBotModule.RequestPhase.WAIT) {
        Object value2 = null;
        this.requestTask = (TpaHereBotModule.RequestTask) value2;
      }
    }
  }

  private void isKrispy(ClientPlayNetworkHandler clientPlayNetworkHandler, long updatedAtMillis2) {
    if (this.requestTask == null) {
      this.requestTask = this.getRemove();
    }
    if (this.requestTask == null) {
      List krispy = this.getKrispy();
      int index = 0;
      while (index < krispy.size() + 4) {
        if (this.requestTask != null) {
          break;
        }
        TpaHereBotModule tpaHereBotModule = this;
        List list = krispy;
        String krispy2 = this.isKrispy(krispy, updatedAtMillis2);
        if (krispy2 == null) {
          if (!this.repeatSetting.isKrispy()) {
            this.getActionKey();
            return;
          }
          tpaHereBotModule = this;
          this.clear(krispy);
          tpaHereBotModule = this;
          list = krispy;
          krispy2 = this.isKrispy(krispy, updatedAtMillis2);
          if (krispy2 == null) {
            this.getActionKey();
            return;
          }
          DeferredActionQueue.ActionKey actionKey =
              DeferredActionQueue.getActionKey().getActionKey();
          this.initialize();
        }
        tpaHereBotModule = this;
        TpaHereBotModule.CandidateNames candidateNames = this.bucket(krispy2);
        if (candidateNames.enabled) {
          if (!matchesCandidateNames(candidateNames, updatedAtMillis2)) {
            if (!candidateNames.stringsList.isEmpty()) {
              var stringsList2 = candidateNames.stringsList;
              int intValue = ThreadLocalRandom.current().nextInt(stringsList2.size());
              String text2 = stringsList2.get(intValue);
              stringsList2.set(intValue, stringsList2.get(stringsList2.size() - 1));
              stringsList2.remove(stringsList2.size() - 1);
              this.primaryString = krispy2;
              tpaHereBotModule = this;
              if (!tpaHereBotModule.canComputeStringWithString(text2)) {
                if (!this.stringsSet.contains(computeStringWithString(text2))) {
                  this.requestTask = new TpaHereBotModule.RequestTask(text2, false);
                }
              }
            }
            index++;
            continue;
          }
        }
        this.splitRequestTask = new TpaHereBotModule.SplitRequestTask(krispy2);
        this.scanPhase = TpaHereBotModule.ScanPhase.COLLECT;
        return;
      }
      if (this.requestTask == null) {
        return;
      }
    }
    if (this.requestTask.getKrispy(clientPlayNetworkHandler, updatedAtMillis2)
        != TpaHereBotModule.RequestPhase.WAIT) {
      Object value2 = null;
      this.requestTask = (TpaHereBotModule.RequestTask) value2;
    }
  }

  private String isKrispy(List list, long longValue) {
    ArrayList arrayList = new ArrayList();
    for (String text : (java.lang.Iterable<String>) (java.lang.Iterable<?>) list) {
      TpaHereBotModule.CandidateNames candidateNames = this.candidateNamessByString.get(text);
      if (candidateNames != null
          && candidateNames.enabled
          && candidateNames.stringsList.isEmpty()) {
        if (!this.repeatSetting.isKrispy()) {
          continue;
        }
        if (!matchesCandidateNames(candidateNames, longValue)) {
          continue;
        }
      }
      arrayList.add(text);
    }
    if (arrayList.size() > 1) {
      if (!this.primaryString.isEmpty()) {
        ArrayList arrayList2 = new ArrayList(arrayList);
        arrayList2.remove(this.primaryString);
        if (!arrayList2.isEmpty()) {
          arrayList = arrayList2;
        }
      }
    }
    return arrayList.isEmpty()
        ? null
        : (String) arrayList.get(ThreadLocalRandom.current().nextInt(arrayList.size()));
  }

  private void clear(List list) {
    this.stringsSet.clear();
    for (String text : (java.lang.Iterable<String>) (java.lang.Iterable<?>) list) {
      TpaHereBotModule.CandidateNames candidateNames = this.candidateNamessByString.get(text);
      if (candidateNames != null && candidateNames.enabled) {
        var strings2 = candidateNames.strings;
        candidateNames.stringsList = this.matchesString(strings2);
      }
    }
  }

  private TpaHereBotModule.CandidateNames bucket(String text) {
    return this.candidateNamessByString.computeIfAbsent(
        text, text2 -> new TpaHereBotModule.CandidateNames());
  }

  private static boolean matchesCandidateNames(
      TpaHereBotModule.CandidateNames candidateNames, long longValue) {
    return longValue - candidateNames.at > 180000L;
  }

  private void clearForStringsSet() {
    List krispy = this.getKrispy();
    int intValue = krispy.indexOf(this.string);
    boolean flag = intValue >= 0 && intValue >= krispy.size() - 1;
    this.string =
        (intValue >= 0 && !flag ? (String) krispy.get(intValue + 1) : (String) krispy.get(0));
    this.stringsSet.clear();
    if (flag) {
      if (!this.repeatSetting.isKrispy()) {
        this.enabled = true;
        var unusedResult3 = "Finished " + this.canKrispy() + ".";
        this.getActionKey();
        return;
      }
    }
    this.resetSplitRequestTask();
  }

  private void getActionKey() {
    DeferredActionQueue.ActionKey actionKey = DeferredActionQueue.getActionKey().getActionKey();
    this.initialize();
    this.onEnable(false);
  }

  private TpaHereBotModule.RequestTask getRemove() {
    while (true) {
      if (!this.stringsArrayDeque.isEmpty()) {
        String text = this.stringsArrayDeque.poll();
        if (this.canComputeStringWithString(text)) {
          continue;
        }
        return new TpaHereBotModule.RequestTask(text, false);
      }
      if (!this.primaryEnabled) {
        return null;
      }
      long longValue = System.currentTimeMillis();
      String text2;
      String text3;
      long longValue2;
      TpaHereBotModule tpaHereBotModule;
      do {
        if (this.quaternaryStrings.isEmpty()) {
          return null;
        }
        text2 = this.quaternaryStrings.poll();
        this.quinaryStrings.remove(computeStringWithString(text2));
        tpaHereBotModule = this;
        longValue2 = longValue;
        text3 = text2;
      } while (!tpaHereBotModule.canComputeString(text3, longValue2));
      return new TpaHereBotModule.RequestTask(text2, true);
    }
  }

  private void canKrispy(
      ClientPlayNetworkHandler clientPlayNetworkHandler,
      String tertiaryString2,
      boolean flag,
      long updatedAtMillis2) {
    if (this.commandSetting.canKrispy("tpahere")) {
      this.teleportTrapController.requested(tertiaryString2);
    }
    this.tertiaryString = tertiaryString2;
    this.secondaryUpdatedAtMillis = updatedAtMillis2;
    this.tertiaryEnabled = false;
    clientPlayNetworkHandler.sendChatCommand(
        this.commandSetting.getKrispy() + " " + tertiaryString2);
    this.updatedAtMillis = updatedAtMillis2;
    this.septenaryCount = (this.septenaryCount + 1);
    if (flag) {
      this.denaryCount = (this.denaryCount + 1);
    }
    String text = computeStringWithString(tertiaryString2);
    this.longValuesByString.put(text, updatedAtMillis2);
    if (flag) {
      this.longValuesByStringMap.put(text, updatedAtMillis2);
    }
    this.stringsSet.add(text);
  }

  private Boolean canComputeString(List list, String text) {
    if (list == null) {
      return null;
    }
    for (String text2 : (java.lang.Iterable<String>) (java.lang.Iterable<?>) list) {
      String text3 = this.replaceAll(text2);
      if (canComputeString(text3, text)) {
        return Boolean.TRUE;
      }
    }
    return Boolean.FALSE;
  }

  private void getActionKey(Boolean flag) {
    if (!Boolean.FALSE.equals(flag)) {
      this.quaternaryCount = 0;
    } else {
      int quaternaryCount2;
      int intValue = quaternaryCount2 = this.quaternaryCount + 1;
      this.quaternaryCount = quaternaryCount2;
      if (intValue >= 25) {
        if (!this.secondaryEnabled) {
          this.secondaryEnabled = true;
          DeferredActionQueue.ActionKey actionKey =
              DeferredActionQueue.getActionKey().tertiaryGetActionKey().getActionKey();
          this.initialize();
        }
      }
    }
  }

  private List getProfile(ClientPlayNetworkHandler clientPlayNetworkHandler, String text) {
    ArrayList arrayList = new ArrayList();
    for (PlayerListEntry playerListEntry : clientPlayNetworkHandler.getPlayerList()) {
      String text2 =
          playerListEntry.getProfile() == null ? null : playerListEntry.getProfile().name();
      if (text2 != null) {
        if (matches(text2)) {
          if (this.isKrispy(text2, text)) {
            arrayList.add(text2);
          }
        }
      }
    }
    return arrayList;
  }

  private void clearForCompletionRequests() {
    this.secondaryStrings = this.getKrispy();
    this.tertiaryStrings = List.of();
    this.commandSuggestionScrollCount = 0;
    this.tertiaryCount = 0;
    this.completionRequests.clear();
    this.primaryEnabled = (!this.secondaryStrings.isEmpty());
  }

  private void pumpSweep(long at2) {
    if (this.primaryEnabled) {
      long longValue = at2;
      this.completionRequests.removeIf(
          completionRequest -> {
            var list = this.playerNameCompleter.computeList(completionRequest.id());
            if (list != null) {
              String val$block = completionRequest.prefix();
              this.remove(val$block, list, longValue);
            } else if (longValue - completionRequest.at() <= 4000L) {
              return false;
            }
            this.playerNameCompleter.updateEnabled(completionRequest.id());
            return true;
          });
      if (this.completionRequests.size() < 4) {
        if (at2 - this.at >= 200L) {
          if (this.commandSuggestionScrollCount >= this.tertiaryStrings.size()) {
            if (this.tertiaryCount > 0) {
              if (at2 - this.atTimestamp < 45000L) {
                return;
              }
            }
            ArrayList tertiaryStrings2 = new ArrayList();
            for (String text : this.secondaryStrings) {
              if (this.primaryStrings.contains(text)) {
                tertiaryStrings2.addAll(computeList(text));
              } else {
                tertiaryStrings2.add(text);
              }
            }
            this.tertiaryStrings = tertiaryStrings2;
            this.commandSuggestionScrollCount = 0;
            this.tertiaryCount = (this.tertiaryCount + 1);
            this.atTimestamp = at2;
          }
          if (!this.tertiaryStrings.isEmpty()) {
            var tertiaryStrings3 = this.tertiaryStrings;
            int commandSuggestionScrollCount2 = this.commandSuggestionScrollCount;
            this.commandSuggestionScrollCount = (this.commandSuggestionScrollCount + 1);
            String prefix2 = tertiaryStrings3.get(commandSuggestionScrollCount2);
            int sendPacket = this.playerNameCompleter.getSendPacket(this.getKrispy(prefix2));
            this.at = at2;
            if (sendPacket >= 0) {
              this.completionRequests.add(
                  new TpaHereBotModule.CompletionRequest(sendPacket, prefix2, at2));
            }
          }
        }
      }
    }
  }

  private void remove(String val$block, List list, long longValue) {
    String text = val$block.substring(0, 1);
    if (list.size() >= 990) {
      if (val$block.length() == 1) {
        if (this.primaryStrings.add(text)) {
          this.stringsByString.remove(val$block);
        }
      }
    } else {
      HashMap hashMap = new HashMap();
      TpaHereBotModule tpaHereBotModule = this;
      for (String text2 :
          (java.lang.Iterable<String>)
              (java.lang.Iterable<?>) tpaHereBotModule.getStartsWith(list, val$block)) {
        tpaHereBotModule = this;
        String text3 = this.replaceAll(text2);
        String text4 = trim(text3);
        if (matches(text4)) {
          hashMap.put(computeStringWithString(text4), text4);
        }
      }
      var set = this.stringsByString.get(val$block);
      if (set == null || set.isEmpty() || !hashMap.isEmpty()) {
        this.stringsByString.put(val$block, new HashSet<>(hashMap.keySet()));
        if (set != null) {
          ArrayList arrayList = new ArrayList();
          for (Entry entry :
              (java.lang.Iterable<Entry>) (java.lang.Iterable<?>) hashMap.entrySet()) {
            if (!set.contains(entry.getKey())) {
              arrayList.add((String) entry.getValue());
            }
          }
          if (arrayList.size() <= 15 || !(arrayList.size() > set.size() * 0.3)) {
            for (String text5 : (java.lang.Iterable<String>) (java.lang.Iterable<?>) arrayList) {
              tpaHereBotModule = this;
              this.remove(text5, longValue);
            }
          }
        }
      }
    }
  }

  private void remove(String text, long longValue) {
    String text2 = computeStringWithString(text);
    if (!text2.isEmpty()) {
      if (!this.quinaryStrings.contains(text2)) {
        if (this.canComputeString(text, longValue)) {
          if (this.quaternaryStrings.size() >= 300) {
            var quinaryStrings2 = this.quinaryStrings;
            Object value2 = this.quaternaryStrings.poll();
            String text3 = (String) value2;
            quinaryStrings2.remove(computeStringWithString(text3));
          }
          this.quaternaryStrings.add(text);
          this.quinaryStrings.add(text2);
        }
      }
    }
  }

  private boolean canComputeString(String text, long longValue) {
    String text2 = computeStringWithString(text);
    if (!text2.isEmpty()) {
      if (!this.canComputeStringWithString(text)) {
        if (!this.stringsSet.contains(text2)) {
          Long longValue2 = this.longValuesByString.get(text2);
          return longValue2 == null || longValue - longValue2 >= 3600000L;
        }
      }
    }
    return false;
  }

  private boolean matchesString(String text, long longValue) {
    Long longValue2 = this.longValuesByStringMap.get(text);
    return longValue2 != null && longValue - longValue2 < 3600000L;
  }

  private List matchesString(List list) {
    long longValue = System.currentTimeMillis();
    ArrayList arrayList = new ArrayList();
    for (String text : (java.lang.Iterable<String>) (java.lang.Iterable<?>) list) {
      String text2 = computeStringWithString(text);
      if (!text2.isEmpty()) {
        TpaHereBotModule tpaHereBotModule = this;
        if (!tpaHereBotModule.canComputeStringWithString(text)) {
          if (!this.stringsSet.contains(text2)) {
            tpaHereBotModule = this;
            if (!tpaHereBotModule.matchesString(text2, longValue)) {
              arrayList.add(text);
            }
          }
        }
      }
    }
    return arrayList;
  }

  private void find(long longValue) {
    while (true) {
      String text;
      if ((text = this.strings.poll()) == null) {
        return;
      }
      this.teleportTrapController.isCommand(text, this);
      String text2 = primaryPATTERN.matcher(text).replaceAll("").trim().toLowerCase(Locale.ROOT);
      if (!text2.isEmpty()) {
        if (text2.contains("disabled tpahere")) {
          if (this.matchesTimestamp(longValue)) {
            this.nonaryCount = (this.nonaryCount + 1);
          }
        } else if (tertiaryPATTERN.matcher(text2).find()) {
          if (this.matchesTimestamp(longValue)) {
            this.octonaryCount = (this.octonaryCount + 1);
          }
        } else {
          Matcher matcher = secondaryPATTERN.matcher(text2);
          if (matcher.find()) {
            try {
              this.primaryTimestamp =
                  (longValue
                      + (long) Math.ceil(Double.parseDouble(matcher.group(1)) * 1000.0)
                      + 80L);
            } catch (NumberFormatException failure) {
            }
            this.autoSellController.updateEnabled(this.primaryTimestamp);
            if (this.matchesTimestamp(longValue)) {
              this.septenaryCount = Math.max(0, this.septenaryCount - 1);
              if (!this.stringsArrayDeque.contains(this.tertiaryString)) {
                this.stringsArrayDeque.add(this.tertiaryString);
              }
            }
          } else {
            Matcher matcher2 = quaternaryPATTERN.matcher(text2);
            if (matcher2.find()) {
              String tertiaryString2 = this.tertiaryString;
              String text3 = matcher2.group(1);
              String text5 = tertiaryString2;
              if (canComputeString(text5, text3)) {
                this.tertiaryEnabled = true;
              }
            }
          }
        }
      }
    }
  }

  private boolean matchesTimestamp(long longValue) {
    if (!this.tertiaryString.isEmpty()) {
      if (!this.tertiaryEnabled) {
        if (longValue - this.secondaryUpdatedAtMillis <= 2500L) {
          this.tertiaryEnabled = true;
          return true;
        }
      }
    }
    return false;
  }

  private void prune(long updatedAtMillis2) {
    this.updatedAtMillisTimestamp = updatedAtMillis2;
    Collection<Long> collection = this.longValuesByString.values();
    long longValue = updatedAtMillis2;
    collection.removeIf(longValue2 -> longValue - longValue2 > 3600000L);
    collection = this.longValuesByStringMap.values();
    long longValue3 = updatedAtMillis2;
    collection.removeIf(longValue4 -> longValue3 - longValue4 > 3600000L);
    this.playerNameCompleter.prune(updatedAtMillis2);
  }

  private boolean isDead(
      MinecraftClient minecraftClient,
      ClientPlayerEntity clientPlayerEntity,
      long quaternaryTimestamp2) {
    if (clientPlayerEntity.isDead()) {
      if (!this.denaryEnabled) {
        this.denaryEnabled = true;
        this.quaternaryTimestamp = quaternaryTimestamp2;
        this.quinaryTimestamp = 0L;
        this.deathCount = (this.deathCount + 1);
        this.getActiveItem(minecraftClient);
        DeferredActionQueue.ActionKey actionKey =
            DeferredActionQueue.getActionKey().primaryGetActionKey();
        this.initialize();
      }
      if (this.autoRespawnSetting.isKrispy()) {
        if (quaternaryTimestamp2 - this.quaternaryTimestamp >= 700L) {
          if (quaternaryTimestamp2 - this.quinaryTimestamp >= 600L) {
            this.quinaryTimestamp = quaternaryTimestamp2;
            clientPlayerEntity.requestRespawn();
          }
        }
      }
      return true;
    } else {
      if (this.denaryEnabled) {
        this.denaryEnabled = false;
        this.nearbyPlayers.clear();
        this.secondaryTimestamp = 0L;
        if (minecraftClient.currentScreen instanceof DeathScreen) {
          minecraftClient.setScreen(null);
        }
        DeferredActionQueue.ActionKey actionKey2 =
            DeferredActionQueue.getActionKey().secondaryGetActionKey();
        this.initialize();
        if (!this.respawnCommandSetting.getKrispy().isBlank()) {
          this.senaryCount = 20;
        }
      }
      return false;
    }
  }

  private void getKrispy(ClientPlayNetworkHandler clientPlayNetworkHandler) {
    if (this.senaryCount > 0) {
      int senaryCount2;
      int intValue = senaryCount2 = this.senaryCount - 1;
      this.senaryCount = senaryCount2;
      if (intValue <= 0) {
        String command = this.respawnCommandSetting.getKrispy().trim();
        while (command.startsWith("/")) {
          command = command.substring(1);
        }
        if (!command.isEmpty()) {
          clientPlayNetworkHandler.sendChatCommand(command);
        }
      }
    }
  }

  private void scanNear(MinecraftClient minecraftClient, ClientPlayerEntity clientPlayerEntity) {
    this.nearbyPlayers.clear();
    double secondaryDistance = this.pauseRadiusSetting.getSecondaryDistance();
    for (AbstractClientPlayerEntity player2 : minecraftClient.world.getPlayers()) {
      if (player2 != clientPlayerEntity
          && !player2.getUuid().equals(clientPlayerEntity.getUuid())) {
        String name2 = player2.getGameProfile().name();
        if (name2 != null) {
          TpaHereBotModule tpaHereBotModule = this;
          if (!tpaHereBotModule.canComputeStringForSecondaryString(name2)) {
            tpaHereBotModule = this;
            if (!tpaHereBotModule.canComputeStringForFriendsSetting(name2)) {
              double distance2 =
                  clientPlayerEntity.getEntityPos().distanceTo(player2.getEntityPos());
              if (distance2 <= secondaryDistance) {
                this.nearbyPlayers.add(
                    new TpaHereBotModule.NearbyPlayer(player2, name2, distance2));
              }
            }
          }
        }
      }
    }
    this.nearbyPlayers.sort(
        (nearbyPlayer, nearbyPlayer2) ->
            Double.compare(nearbyPlayer.getDistance(), nearbyPlayer2.getDistance()));
  }

  private boolean canAmount(long secondaryTimestamp2) {
    if (!this.nearbyPlayers.isEmpty()) {
      this.secondaryTimestamp = secondaryTimestamp2;
    }
    boolean flag;
    label41:
    {
      label33:
      if (this.nearbyPlayers.isEmpty()) {
        if (this.secondaryTimestamp > 0L) {
          long longValue = secondaryTimestamp2 - this.secondaryTimestamp;
          if (longValue < (long) (this.resumeAfterSetting.getSecondaryDistance() * 1000.0F)) {
            break label33;
          }
        }
        flag = false;
        break label41;
      }
      flag = true;
    }
    boolean flag2;
    label26:
    {
      flag2 = flag;
      if (flag2) {
        if (!this.quaternaryEnabled) {
          if (!this.nearbyPlayers.isEmpty()) {
            TpaHereBotModule.NearbyPlayer nearbyPlayer = this.nearbyPlayers.get(0);
            this.additionalCountCount = (this.additionalCountCount + 1);
            DeferredActionQueue.ActionKey actionKey = DeferredActionQueue.getActionKey();
            nearbyPlayer.name();
            actionKey = actionKey.getActionKeyForActionKey().getActionKey();
            String.format(Locale.ROOT, "%.1f", nearbyPlayer.getDistance());
            DeferredActionQueue.ActionKey actionKey2 =
                actionKey.quaternaryGetActionKey().getActionKey();
            this.initialize();
            break label26;
          }
        }
      }
      if (!flag2) {
        if (this.quaternaryEnabled) {
          DeferredActionQueue.ActionKey actionKey3 =
              DeferredActionQueue.getActionKey().getActionKey();
          this.initialize();
        }
      }
    }
    this.quaternaryEnabled = flag2;
    return flag2;
  }

  private boolean canAmountForSendMinutesSetting(long longValue) {
    boolean flag;
    label23:
    {
      long longValue2 = (long) (this.sendMinutesSetting.getSecondaryDistance() * 60000.0F);
      long longValue3 = (long) (this.restMinutesSetting.getSecondaryDistance() * 60000.0F);
      if (longValue2 > 0L && longValue3 > 0L) {
        if ((longValue - this.primaryUpdatedAtMillis) % (longValue2 + longValue3) >= longValue2) {
          flag = true;
          break label23;
        }
      }
      flag = false;
    }
    boolean quinaryEnabled2 = flag;
    if (quinaryEnabled2 != this.quinaryEnabled) {
      this.quinaryEnabled = quinaryEnabled2;
      if (quinaryEnabled2) {
        DeferredActionQueue.ActionKey actionKey = DeferredActionQueue.getActionKey().getActionKey();
        var unusedResult4 = this.restMinutesSetting.round() + " min";
        actionKey.quaternaryGetActionKey();
      } else {
        DeferredActionQueue.getActionKey().getActionKey();
      }
      this.initialize();
    }
    return quinaryEnabled2;
  }

  private void isKrispy(MinecraftClient minecraftClient) {
    if (!this.attackSetting.isKrispy() && !this.teleportTrapController.isEnabled()) {
      this.teleportTrapController.isUsingItem(minecraftClient);
    } else {
      this.teleportTrapController.tick(this, minecraftClient);
    }
  }

  static void getEyePos(ClientPlayerEntity clientPlayerEntity, Vec3d vec3d) {
    Vec3d vec3d2 = vec3d.subtract(clientPlayerEntity.getEyePos());
    clientPlayerEntity.setYaw((float) Math.toDegrees(Math.atan2(vec3d2.z, vec3d2.x)) - 90.0F);
    clientPlayerEntity.setPitch(
        (float)
            (-Math.toDegrees(
                Math.atan2(vec3d2.y, Math.sqrt(vec3d2.x * vec3d2.x + vec3d2.z * vec3d2.z)))));
  }

  int getHotbarSize(PlayerInventory playerInventory) {
    if (this.swordSlotSetting.round() >= 1) {
      return this.swordSlotSetting.round() - 1;
    }
    int intValue = -1;
    int MAX_VALUE = Integer.MAX_VALUE;
    for (int index = 0; index < PlayerInventory.getHotbarSize(); index++) {
      ItemStack stack = playerInventory.getStack(index);
      String text = getItem(stack);
      if (text.endsWith("_sword")) {
        int length = STRING_ARRAY.length;
        for (int index2 = 0; index2 < STRING_ARRAY.length; index2++) {
          if (text.startsWith(STRING_ARRAY[index2])) {
            length = index2;
            break;
          }
        }
        if (length < MAX_VALUE) {
          MAX_VALUE = length;
          intValue = index;
        }
      }
    }
    return intValue;
  }

  private int isOf(PlayerInventory playerInventory) {
    if (this.appleSlotSetting.round() >= 1) {
      return this.appleSlotSetting.round() - 1;
    }
    int intValue = -1;
    int intValue2 = -1;
    for (int index = 0; index < PlayerInventory.getHotbarSize(); index++) {
      ItemStack stack = playerInventory.getStack(index);
      if (stack.isOf(Items.ENCHANTED_GOLDEN_APPLE) && intValue2 < 0) {
        intValue2 = index;
      } else if (stack.isOf(Items.GOLDEN_APPLE) && intValue < 0) {
        intValue = index;
      }
    }
    if (this.enchantedFirstSetting.isKrispy()) {
      return intValue2 >= 0 ? intValue2 : intValue;
    } else {
      return intValue >= 0 ? intValue : intValue2;
    }
  }

  private static String getItem(ItemStack itemStack) {
    return itemStack.isEmpty() ? "" : Registries.ITEM.getId(itemStack.getItem()).getPath();
  }

  private boolean canAmount(ClientPlayerEntity clientPlayerEntity, long longValue) {
    float health2 = clientPlayerEntity.getHealth();
    if (this.eatBelowSetting.getSecondaryDistance() > 0.0F && health2 > 0.0F) {
      if (health2 < this.eatBelowSetting.getSecondaryDistance() * 2.0F) {
        long longValue2 = longValue - this.tertiaryTimestamp;
        if (longValue2 >= (long) (this.eatCooldownSetting.getSecondaryDistance() * 1000.0F)) {
          PlayerInventory inventory = clientPlayerEntity.getInventory();
          if (this.isOf(inventory) >= 0) {
            return true;
          }
        }
      }
    }
    return false;
  }

  private boolean isOf(int intValue, ItemStack itemStack) {
    if (TeleportTrapController.canId(this, itemStack.getItem())) {
      return true;
    }
    if (this.shieldBreakerSetting.isKrispy()
        && Registries.ITEM.getId(itemStack.getItem()).getPath().endsWith("_axe")) {
      return true;
    }
    if (!this.isWeapon()
        || !itemStack.isOf(Items.BOW)
            && !itemStack.isOf(Items.COBWEB)
            && !itemStack.isOf(Items.ARROW)
            && !itemStack.isOf(Items.TIPPED_ARROW)
            && !itemStack.isOf(Items.SPECTRAL_ARROW)) {
      ClientPlayerEntity player2 = MinecraftClient.getInstance().player;
      boolean flag;
      if (this.attackSetting.isKrispy()
          && player2 != null
          && intValue == this.getHotbarSize(player2.getInventory())) {
        flag = true;
      } else {
        flag =
            this.eatBelowSetting.getSecondaryDistance() > 0.0F
                && (itemStack.isOf(Items.GOLDEN_APPLE)
                    || itemStack.isOf(Items.ENCHANTED_GOLDEN_APPLE));
      }
      return flag;
    } else {
      return true;
    }
  }

  private void resetUpdatedAtMillis() {
    this.updatedAtMillis = System.currentTimeMillis();
    this.tertiaryEnabled = true;
  }

  private boolean canInventory(
      MinecraftClient minecraftClient, ClientPlayerEntity player2, long tertiaryTimestamp2) {
    if (!this.senaryEnabled) {
      if (!(this.eatBelowSetting.getSecondaryDistance() <= 0.0F)
          && minecraftClient.currentScreen == null) {
        float health2 = player2.getHealth();
        if (!(health2 <= 0.0F)) {
          if (!(health2 >= this.eatBelowSetting.getSecondaryDistance() * 2.0F)) {
            long longValue = tertiaryTimestamp2 - this.tertiaryTimestamp;
            if (longValue >= (long) (this.eatCooldownSetting.getSecondaryDistance() * 1000.0F)) {
              this.tertiaryTimestamp = tertiaryTimestamp2;
              PlayerInventory inventory = player2.getInventory();
              int of = this.isOf(inventory);
              if (of < 0) {
                if (!this.nonaryEnabled) {
                  this.nonaryEnabled = true;
                  DeferredActionQueue.ActionKey actionKey =
                      DeferredActionQueue.getActionKey().tertiaryGetActionKey();
                  this.initialize();
                }
                return false;
              }
              this.teleportTrapController.isUsingItem(minecraftClient);
              this.selectedSlot = player2.getInventory().getSelectedSlot();
              this.slot = of;
              this.count = player2.getInventory().getStack(of).getCount();
              player2.getInventory().setSelectedSlot(of);
              this.senaryEnabled = true;
              this.quinaryCount = 0;
              this.septenaryEnabled = false;
              this.health = health2;
              minecraftClient.options.useKey.setPressed(true);
              minecraftClient.interactionManager.interactItem(player2, Hand.MAIN_HAND);
              return true;
            }
          }
        }
        return false;
      }
    }
    return false;
  }

  private boolean canInventoryForUseKey(
      MinecraftClient minecraftClient, ClientPlayerEntity player2, long tertiaryTimestamp2) {
    if (!this.senaryEnabled) {
      return false;
    }
    int intValue;
    label40:
    {
      this.quinaryCount = (this.quinaryCount + 1);
      if (this.slot >= 0) {
        PlayerInventory inventory = player2.getInventory();
        intValue = inventory.getStack(this.slot).getCount();
        if (intValue < this.count) {
          intValue = 1;
          break label40;
        }
      }
      intValue = 0;
    }
    boolean flag = (intValue != 0);
    if (!flag && !player2.isDead() && minecraftClient.currentScreen == null) {
      if (this.quinaryCount < 120) {
        PlayerInventory inventory2 = player2.getInventory();
        inventory2.setSelectedSlot(this.slot);
        minecraftClient.options.useKey.setPressed(true);
        if (!player2.isUsingItem()) {
          minecraftClient.interactionManager.interactItem(player2, Hand.MAIN_HAND);
        } else if (player2.getActiveItem().isOf(Items.GOLDEN_APPLE)
            || player2.getActiveItem().isOf(Items.ENCHANTED_GOLDEN_APPLE)) {
          this.septenaryEnabled = true;
        }
        return true;
      }
    }
    this.getActiveItem(minecraftClient);
    this.tertiaryTimestamp = tertiaryTimestamp2;
    if (flag) {
      this.applesConsumed = (this.applesConsumed + 1);
      DeferredActionQueue.ActionKey actionKey = DeferredActionQueue.getActionKey().getActionKey();
      this.initialize();
    }
    return false;
  }

  private void getActiveItem(MinecraftClient minecraftClient) {
    if (this.senaryEnabled) {
      this.senaryEnabled = false;
      if (minecraftClient.player != null
          && minecraftClient.interactionManager != null
          && minecraftClient.player.isUsingItem()
          && (minecraftClient.player.getActiveItem().isOf(Items.GOLDEN_APPLE)
              || minecraftClient.player.getActiveItem().isOf(Items.ENCHANTED_GOLDEN_APPLE))) {
        minecraftClient.interactionManager.stopUsingItem(minecraftClient.player);
      }
      minecraftClient.options.useKey.setPressed(
          GLFW.glfwGetMouseButton(minecraftClient.getWindow().getHandle(), 1) == 1);
      if (minecraftClient.player != null) {
        if (this.selectedSlot >= 0) {
          PlayerInventory inventory = minecraftClient.player.getInventory();
          inventory.setSelectedSlot(this.selectedSlot);
        }
      }
      this.slot = -1;
      this.selectedSlot = -1;
    }
  }

  public List<String> getCustomBlocks() {
    return this.customBlocksSetting.get();
  }

  public void remove(String text) {
    ArrayList arrayList = new ArrayList();
    for (String text2 : this.customBlocksSetting.get()) {
      String text3 = text2.contains(":") ? text2 : "minecraft:" + text2;
      if (!arrayList.contains(text3)) {
        arrayList.add(text3);
      }
    }
    if (!arrayList.remove(text)) {
      arrayList.add(text);
    }
    this.customBlocksSetting.krispy().updateString(String.join(",", arrayList));
    this.placementSetting.getKrispy("Custom");
    ModuleManager.INSTANCE.writeForFeatureModules();
  }

  private List getKrispy() {
    var list = matchesCharacter(this.lettersSetting.getKrispy());
    if (this.orderSetting.canKrispy("Z to A")) {
      Collections.reverse(list);
    }
    if (!this.numbersSetting.isKrispy()) {
      return list;
    }
    ArrayList arrayList = new ArrayList();
    for (int index = 0; index < "0123456789_".length(); index++) {
      arrayList.add(String.valueOf("0123456789_".charAt(index)));
    }
    arrayList.addAll(list);
    return arrayList;
  }

  static List<String> matchesCharacter(String text) {
    String text2 = text == null ? "" : text.toLowerCase(Locale.ROOT).replaceAll("\\s+", "");
    LinkedHashSet linkedHashSet = new LinkedHashSet();
    for (String text3 : text2.split(",")) {
      if (text3.length() == 3 && text3.charAt(1) == '-') {
        char character = text3.charAt(0);
        char character2 = character;
        if (matchesCharacter(character2)) {
          character = text3.charAt(2);
          char character3 = character;
          if (matchesCharacter(character3)) {
            char character4 = text3.charAt(0);
            char character5 = text3.charAt(2);
            for (char character6 = character4;
                character6 != character5 + (character4 <= character5 ? 1 : -1);
                character6 = (char) (character6 + (character4 <= character5 ? 1 : -1))) {
              linkedHashSet.add(String.valueOf(character6));
            }
            continue;
          }
        }
      }
      for (int index = 0; index < text3.length(); index++) {
        char character7 = text3.charAt(index);
        if (matchesCharacter(character7)) {
          linkedHashSet.add(String.valueOf(text3.charAt(index)));
        }
      }
    }
    if (linkedHashSet.isEmpty()) {
      for (char index2 = 'a'; index2 <= 'z'; index2++) {
        linkedHashSet.add(String.valueOf(index2));
      }
    }
    return new ArrayList<>(linkedHashSet);
  }

  private static boolean matchesCharacter(char character) {
    return character >= 'a' && character <= 'z';
  }

  private String getStartLetter() {
    List krispy = this.getKrispy();
    String text = this.startLetterSetting.getKrispy().trim().toLowerCase(Locale.ROOT);
    if (!text.isEmpty()) {
      String text2 = text.substring(0, 1);
      if (krispy.contains(text2)) {
        return text2;
      }
    }
    return (String) krispy.get(0);
  }

  private static List computeList(String text) {
    ArrayList arrayList = new ArrayList("abcdefghijklmnopqrstuvwxyz0123456789_".length());
    for (int index = 0; index < "abcdefghijklmnopqrstuvwxyz0123456789_".length(); index++) {
      arrayList.add(text + "abcdefghijklmnopqrstuvwxyz0123456789_".charAt(index));
    }
    return arrayList;
  }

  private String getKrispy(String text) {
    String krispy = this.commandSetting.getKrispy();
    return krispy + " " + (this.bedrockSetting.isKrispy() ? "." : "") + text;
  }

  private List getStartsWith(List list, String text) {
    String text2 = substring(text).toLowerCase(Locale.ROOT);
    ArrayList arrayList = new ArrayList();
    for (String text3 : (java.lang.Iterable<String>) (java.lang.Iterable<?>) list) {
      String text4 = this.replaceAll(text3);
      String text5 = trim(text4);
      if (matches(text5)) {
        if (substring(text5).toLowerCase(Locale.ROOT).startsWith(text2)) {
          arrayList.add(text5);
        }
      }
    }
    return arrayList;
  }

  private boolean isKrispy(String text, String text2) {
    String text3;
    if (this.bedrockSetting.isKrispy()) {
      text3 = substring(text);
    } else {
      text3 = text;
    }
    return this.bedrockSetting.isKrispy() && text3.length() == text.length()
        ? false
        : !text3.isEmpty()
            && text3.toLowerCase(Locale.ROOT).startsWith(text2.toLowerCase(Locale.ROOT));
  }

  private String replaceAll(String text) {
    String text2 = text == null ? "" : text.trim();
    String text3 = text2.toLowerCase(Locale.ROOT);
    String krispy = this.commandSetting.getKrispy();
    for (String text4 :
        new String[] {"/" + krispy + " ", krispy + " ", "/tpahere ", "tpahere ", "/tpa ", "tpa "}) {
      if (text3.startsWith(text4)) {
        text2 = text2.substring(text4.length()).trim();
        break;
      }
    }
    int intValue = text2.indexOf(32);
    if (intValue > 0) {
      text2 = text2.substring(0, intValue);
    }
    return text2.replaceAll("^[\"']|[\"']$", "");
  }

  private static String trim(String text) {
    return primaryPATTERN.matcher(text == null ? "" : text).replaceAll("").trim();
  }

  private static boolean matches(String text) {
    if (text != null && PATTERN.matcher(text).matches()) {
      if (!substring(text).isEmpty()) {
        return true;
      }
    }
    return false;
  }

  private static boolean matchesCharacterWithString(String text) {
    if (!text.isEmpty()) {
      char character = text.charAt(0);
      if (matchesCharacter(character)) {
        return true;
      }
    }
    return false;
  }

  private static String substring(String text) {
    int index = 0;
    while (index < text.length() && text.charAt(index) == '.') {
      index++;
    }
    return text.substring(index);
  }

  private static String computeString(String text) {
    String text2;
    if (text == null) {
      text2 = "";
    } else {
      String text3 = trim(text);
      text2 = substring(text3).toLowerCase(Locale.ROOT);
    }
    return text2;
  }

  private static String computeStringWithString(String text) {
    return text == null ? "" : text.trim().toLowerCase(Locale.ROOT);
  }

  private static boolean canComputeString(String text, String text2) {
    String text3 = computeString(text);
    if (!text3.isEmpty()) {
      if (text3.equals(computeString(text2))) {
        return true;
      }
    }
    return false;
  }

  private boolean canComputeStringForSecondaryString(String text) {
    if (!this.secondaryString.isEmpty()) {
      if (this.secondaryString.equals(computeString(text))) {
        return true;
      }
    }
    return false;
  }

  private boolean canComputeStringForFriendsSetting(String text) {
    for (String text2 : this.friendsSetting.get()) {
      String text3 = computeString(text);
      if (text3.equals(computeString(text2))) {
        return true;
      }
    }
    return false;
  }

  private boolean canComputeStringForNeverRequestSetting(String text) {
    String text2 = computeString(text);
    if (text2.isEmpty()) {
      return false;
    }
    for (String text3 : this.neverRequestSetting.get()) {
      if (text2.equals(computeString(text3))) {
        return true;
      }
    }
    return false;
  }

  private boolean canComputeStringWithString(String text) {
    if (text != null) {
      TpaHereBotModule tpaHereBotModule = this;
      if (!tpaHereBotModule.canComputeStringForSecondaryString(text)) {
        tpaHereBotModule = this;
        if (!tpaHereBotModule.canComputeStringForFriendsSetting(text)) {
          tpaHereBotModule = this;
          if (!tpaHereBotModule.canComputeStringForNeverRequestSetting(text)) {
            return false;
          }
        }
      }
    }
    return true;
  }

  private long getAmount() {
    return (long) (this.delaySetting.getSecondaryDistance() * 1000.0F);
  }

  private String canKrispy() {
    var list = matchesCharacter(this.lettersSetting.getKrispy());
    String text = this.numbersSetting.isKrispy() ? "0-9_ " : "";
    if (this.orderSetting.canKrispy("Random")) {
      String text2 = list.size() < 26 ? String.join("", list).toUpperCase(Locale.ROOT) : "A-Z";
      return "random " + text + text2;
    }
    if (list.size() < 26) {
      if (this.orderSetting.canKrispy("Z to A")) {
        Collections.reverse(list);
      }
      return text + String.join("", list).toUpperCase(Locale.ROOT);
    } else {
      return text + (this.orderSetting.canKrispy("Z to A") ? "Z to A" : "A to Z");
    }
  }

  private static String format(long longValue) {
    return longValue % 1000L == 0L
        ? longValue / 1000L + "s"
        : String.format(Locale.ROOT, "%.2fs", longValue / 1000.0);
  }

  private String getAppend() {
    StringBuilder builder = new StringBuilder("Sent ");
    builder = builder.append(this.septenaryCount).append(", offline ");
    builder = builder.append(this.octonaryCount).append(", disabled ");
    StringBuilder builder2 = builder.append(this.nonaryCount);
    if (this.denaryCount > 0) {
      builder = builder2.append(", new players ");
      builder.append(this.denaryCount);
    }
    if (this.additionalCountCount > 0) {
      builder = builder2.append(", arrivals ");
      builder.append(this.additionalCountCount);
    }
    if (this.hitCount > 0) {
      builder = builder2.append(", hits ");
      builder.append(this.hitCount);
    }
    if (this.applesConsumed > 0) {
      builder = builder2.append(", apples ");
      builder.append(this.applesConsumed);
    }
    if (this.deathCount > 0) {
      builder = builder2.append(", deaths ");
      builder.append(this.deathCount);
    }
    return builder2.append('.').toString();
  }

  private void initialize() {}

  public static void ensureInitialized() {}

  @Environment(EnvType.CLIENT)
  private static final class CandidateNames {
    List<String> strings = List.of();
    List<String> stringsList = new ArrayList<>();
    boolean enabled;
    long at;
  }

  @Environment(EnvType.CLIENT)
  private record CompletionRequest(int id, String prefix, long at) {
    public int id() {
      return this.id;
    }

    public String prefix() {
      return this.prefix;
    }

    public long at() {
      return this.at;
    }
  }

  @Environment(EnvType.CLIENT)
  private record NearbyPlayer(AbstractClientPlayerEntity player, String name, double distance) {
    public AbstractClientPlayerEntity player() {
      return this.player;
    }

    public String name() {
      return this.name;
    }

    public double getDistance() {
      return this.distance;
    }
  }

  @Environment(EnvType.CLIENT)
  private enum RequestPhase {
    WAIT,
    SENT,
    SKIPPED;
  }

  @Environment(EnvType.CLIENT)
  private final class RequestTask {
    final String string;
    final boolean enabled;
    boolean primaryEnabled;
    int count = -1;
    long updatedAtMillis;
    boolean secondaryEnabled;
    long timestamp;

    RequestTask(String string2, boolean enabled2) {
      this.string = string2;
      this.enabled = enabled2;
    }

    TpaHereBotModule.RequestPhase getKrispy(
        ClientPlayNetworkHandler clientPlayNetworkHandler, long updatedAtMillis2) {
      TpaHereBotModule.ensureInitialized();
      if (this.primaryEnabled) {
        this.primaryEnabled = false;
        TpaHereBotModule value2 = TpaHereBotModule.this;
        value2.playerNameCompleter.updateEnabled(this.count);
        this.count = -1;
        this.secondaryEnabled = false;
      }
      String string2 = this.string;
      TpaHereBotModule value3 = TpaHereBotModule.this;
      TpaHereBotModule tpaHereBotModule = value3;
      if (tpaHereBotModule.canComputeStringWithString(string2)) {
        return TpaHereBotModule.RequestPhase.SKIPPED;
      }
      TpaHereBotModule value4 = TpaHereBotModule.this;
      if (value4.skipOfflineSetting.isKrispy()) {
        TpaHereBotModule value5 = TpaHereBotModule.this;
        if (!value5.secondaryEnabled && this.count < 0 && !this.secondaryEnabled) {
          TpaHereBotModule value6 = TpaHereBotModule.this;
          TpaHereBotModule value7 = TpaHereBotModule.this;
          this.count =
              value6.playerNameCompleter.getSendPacket(
                  value7.commandSetting.getKrispy() + " " + this.string);
          this.updatedAtMillis = updatedAtMillis2;
        }
      }
      TpaHereBotModule value8 = TpaHereBotModule.this;
      TpaHereBotModule value9 = TpaHereBotModule.this;
      if (updatedAtMillis2 < value8.updatedAtMillis + value9.getAmount()) {
        if (this.count >= 0) {
          Boolean FALSE = Boolean.FALSE;
          TpaHereBotModule tpaHereBotModule2;
          TpaHereBotModule tpaHereBotModule3 = tpaHereBotModule2 = TpaHereBotModule.this;
          var list = tpaHereBotModule2.playerNameCompleter.computeList(this.count);
          String string3 = this.string;
          if (FALSE.equals(tpaHereBotModule3.canComputeString(list, string3))) {
            TpaHereBotModule value10 = TpaHereBotModule.this;
            value10.playerNameCompleter.updateEnabled(this.count);
            TpaHereBotModule value11 = TpaHereBotModule.this;
            int octonaryCount2 = value11.octonaryCount + 1;
            TpaHereBotModule value12 = TpaHereBotModule.this;
            value12.octonaryCount = octonaryCount2;
            tpaHereBotModule = TpaHereBotModule.this;
            Boolean flag = false;
            tpaHereBotModule.getActionKey(flag);
            return TpaHereBotModule.RequestPhase.SKIPPED;
          }
        }
        return TpaHereBotModule.RequestPhase.WAIT;
      } else {
        if (this.count >= 0) {
          if (!this.secondaryEnabled) {
            this.secondaryEnabled = true;
            if (updatedAtMillis2 - this.updatedAtMillis > 4000L) {
              TpaHereBotModule value13 = TpaHereBotModule.this;
              value13.playerNameCompleter.updateEnabled(this.count);
              TpaHereBotModule value14 = TpaHereBotModule.this;
              TpaHereBotModule value15 = TpaHereBotModule.this;
              this.count =
                  value14.playerNameCompleter.getSendPacket(
                      value15.commandSetting.getKrispy() + " " + this.string);
              this.updatedAtMillis = updatedAtMillis2;
              this.timestamp = updatedAtMillis2 + 700L;
            } else {
              this.timestamp =
                  updatedAtMillis2
                      + Math.max(100L, 700L - (updatedAtMillis2 - this.updatedAtMillis));
            }
          }
          TpaHereBotModule value16 = TpaHereBotModule.this;
          var list2 = value16.playerNameCompleter.computeList(this.count);
          if (list2 == null && updatedAtMillis2 < this.timestamp) {
            return TpaHereBotModule.RequestPhase.WAIT;
          }
          TpaHereBotModule value17 = TpaHereBotModule.this;
          value17.playerNameCompleter.updateEnabled(this.count);
          this.count = -1;
          String string4 = this.string;
          tpaHereBotModule = TpaHereBotModule.this;
          Boolean flag2 = tpaHereBotModule.canComputeString(list2, string4);
          tpaHereBotModule = TpaHereBotModule.this;
          tpaHereBotModule.getActionKey(flag2);
          if (Boolean.FALSE.equals(flag2)) {
            TpaHereBotModule value20 = TpaHereBotModule.this;
            int octonaryCount3 = value20.octonaryCount + 1;
            TpaHereBotModule value21 = TpaHereBotModule.this;
            value21.octonaryCount = octonaryCount3;
            return TpaHereBotModule.RequestPhase.SKIPPED;
          }
        }
        boolean enabled2 = this.enabled;
        String string5 = this.string;
        tpaHereBotModule = TpaHereBotModule.this;
        tpaHereBotModule.canKrispy(clientPlayNetworkHandler, string5, enabled2, updatedAtMillis2);
        return TpaHereBotModule.RequestPhase.SENT;
      }
    }
  }

  @Environment(EnvType.CLIENT)
  private enum ScanPhase {
    DETECT,
    COLLECT,
    SEND,
    PICK;
  }

  @Environment(EnvType.CLIENT)
  private final class SplitRequestTask {
    final String string;
    boolean enabled;
    boolean primaryEnabled;
    List<String> strings = List.of();
    private boolean secondaryEnabled;
    private int count;
    private long timestamp;
    private final List<String> stringsList;
    private List<String> primaryStrings;
    private int commandSuggestionScroll;
    private final List<TpaHereBotModule.CompletionRequest> completionRequests;

    SplitRequestTask(String string2) {
      this.count = -1;
      this.stringsList = new ArrayList<>();
      this.completionRequests = new ArrayList<>();
      this.string = string2;
    }

    boolean canProfile(ClientPlayNetworkHandler clientPlayNetworkHandler, long at2) {
      TpaHereBotModule.ensureInitialized();
      if (!this.secondaryEnabled) {
        this.secondaryEnabled = true;
        TpaHereBotModule value2 = TpaHereBotModule.this;
        this.enabled = value2.primaryStrings.contains(this.string);
        if (!this.enabled) {
          TpaHereBotModule value3 = TpaHereBotModule.this;
          String string2 = this.string;
          TpaHereBotModule value4 = TpaHereBotModule.this;
          TpaHereBotModule tpaHereBotModule = value4;
          this.count = value3.playerNameCompleter.getSendPacket(value4.getKrispy(string2));
          String string3 = this.string;
          tpaHereBotModule = TpaHereBotModule.this;
          this.timestamp =
              (at2
                  + (tpaHereBotModule.getProfile(clientPlayNetworkHandler, string3).isEmpty()
                      ? 5000L
                      : 1500L));
          if (this.count < 0) {
            this.primaryEnabled = true;
          }
        }
      }
      if (this.count >= 0) {
        TpaHereBotModule value6 = TpaHereBotModule.this;
        var list = value6.playerNameCompleter.computeList(this.count);
        if (list == null) {
          if (at2 < this.timestamp) {
            return false;
          }
        }
        TpaHereBotModule value7 = TpaHereBotModule.this;
        value7.playerNameCompleter.updateEnabled(this.count);
        this.count = -1;
        if (list == null) {
          this.primaryEnabled = true;
        } else {
          String string4 = this.string;
          TpaHereBotModule value8 = TpaHereBotModule.this;
          this.stringsList.addAll(value8.getStartsWith(list, string4));
          if (list.size() >= 990) {
            this.enabled = true;
            TpaHereBotModule value9 = TpaHereBotModule.this;
            value9.primaryStrings.add(this.string);
          }
        }
      }
      if (this.enabled) {
        if (this.primaryStrings == null) {
          String string5 = this.string;
          this.primaryStrings = TpaHereBotModule.computeList(string5);
        }
        if (!this.stepSplit(at2)) {
          return false;
        }
        boolean primaryEnabled2;
        label58:
        {
          if (this.primaryEnabled) {
            if (this.stringsList.isEmpty()) {
              primaryEnabled2 = true;
              break label58;
            }
          }
          primaryEnabled2 = false;
        }
        this.primaryEnabled = primaryEnabled2;
      }
      String string6 = this.string;
      TpaHereBotModule value10 = TpaHereBotModule.this;
      this.stringsList.addAll(value10.getProfile(clientPlayNetworkHandler, string6));
      HashSet hashSet = new HashSet();
      ArrayList strings2 = new ArrayList();
      for (String text : this.stringsList) {
        TpaHereBotModule value11 = TpaHereBotModule.this;
        TpaHereBotModule tpaHereBotModule2 = value11;
        String text2 = value11.replaceAll(text);
        String text3 = TpaHereBotModule.trim(text2);
        if (TpaHereBotModule.matches(text3)) {
          String string7 = this.string;
          tpaHereBotModule2 = TpaHereBotModule.this;
          if (tpaHereBotModule2.isKrispy(text3, string7)) {
            if (hashSet.add(TpaHereBotModule.computeStringWithString(text3))) {
              strings2.add(text3);
            }
          }
        }
      }
      this.strings = strings2;
      return true;
    }

    private boolean stepSplit(long at2) {
      TpaHereBotModule.ensureInitialized();
      while (true) {
        if (this.commandSuggestionScroll >= this.primaryStrings.size()) {
          break;
        }
        if (this.completionRequests.size() >= 6) {
          break;
        }
        var primaryStrings2 = this.primaryStrings;
        int commandSuggestionScroll2 = this.commandSuggestionScroll;
        this.commandSuggestionScroll = (this.commandSuggestionScroll + 1);
        String prefix2 = primaryStrings2.get(commandSuggestionScroll2);
        TpaHereBotModule value2 = TpaHereBotModule.this;
        TpaHereBotModule value3 = TpaHereBotModule.this;
        int sendPacket = value2.playerNameCompleter.getSendPacket(value3.getKrispy(prefix2));
        if (sendPacket >= 0) {
          this.completionRequests.add(
              new TpaHereBotModule.CompletionRequest(sendPacket, prefix2, at2));
        }
      }
      long longValue = at2;
      this.completionRequests.removeIf(
          completionRequest -> {
            TpaHereBotModule.ensureInitialized();
            TpaHereBotModule value4 = TpaHereBotModule.this;
            var list = value4.playerNameCompleter.computeList(completionRequest.id());
            if (list != null) {
              var stringsList2 = this.stringsList;
              TpaHereBotModule value5 = TpaHereBotModule.this;
              String text = completionRequest.prefix();
              stringsList2.addAll(value5.getStartsWith(list, text));
            } else if (longValue - completionRequest.at() <= 4000L) {
              return false;
            }
            TpaHereBotModule value6 = TpaHereBotModule.this;
            value6.playerNameCompleter.updateEnabled(completionRequest.id());
            return true;
          });
      if (this.commandSuggestionScroll >= this.primaryStrings.size()) {
        if (this.completionRequests.isEmpty()) {
          return true;
        }
      }
      return false;
    }
  }
}
