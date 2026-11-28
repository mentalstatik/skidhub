package water.client.module.features;

import dev.wateroffline.OfflineSupport;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpClient.Redirect;
import java.time.Duration;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.CompletableFuture;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.client.gui.screen.ingame.GenericContainerScreen;
import net.minecraft.client.input.Input;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.network.ServerInfo;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.enchantment.Enchantments;
import net.minecraft.entity.Entity;
import net.minecraft.entity.ItemEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.Registries;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.screen.GenericContainerScreenHandler;
import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.text.Text;
import net.minecraft.util.Hand;
import net.minecraft.util.PlayerInput;
import net.minecraft.util.Util;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.hit.HitResult.Type;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec2f;
import net.minecraft.util.math.Vec3d;
import water.client.internal.SettingValue;
import water.client.mixin.InputMixin;
import water.client.module.FeatureCategory;
import water.client.module.FeatureModule;

public final class SpawnerProtectModule extends FeatureModule {
  private int quinaryCount;

  private int quaternaryCount;

  private static SpawnerProtectModule INSTANCE;
  private boolean enabled;
  private ClientPlayerEntity clientPlayerEntity;
  private static final Duration DURATION = Duration.ofSeconds(8L);
  private static final DateTimeFormatter DATE_TIME_FORMATTER =
      DateTimeFormatter.ofPattern("HH:mm:ss", Locale.ROOT);
  private static final HttpClient HTTP_CLIENT =
      HttpClient.newBuilder().connectTimeout(DURATION).followRedirects(Redirect.NORMAL).build();
  private final SettingValue<Integer> criticalDistanceSetting =
      new SettingValue<>("Critical Distance", 5, 1, 20);
  private final SettingValue<String> webhookSetting =
      new SettingValue<String>("Webhook", "") {
        private static final String c = "Webhook URL";

        @Override
        public boolean matchesName(String headAccessory) {
          SpawnerProtectModule.ensureInitialized();
          return super.matchesName(headAccessory) || c.equalsIgnoreCase(headAccessory);
        }
      };
  private final SettingValue<Boolean> mineAllSpawnersSetting =
      new SettingValue<>("Mine All Spawners", false);
  private final SettingValue<Boolean> triggerBlockBreakSetting =
      new SettingValue<>("Trigger Block Break", true);
  private final SettingValue<Boolean> storeInEnderchestSetting =
      new SettingValue<>("Store In Enderchest", true);
  private final SettingValue<Boolean> sellBonesSetting = new SettingValue<>("Sell Bones", true);
  private final SettingValue<Float> sellWaitMinSetting =
      new SettingValue<>("Sell Wait (min)", 5.0F, 0.0F, 120.0F);
  private final SettingValue<String> sellCommandSetting =
      new SettingValue<>("Sell Command", "/sell");
  private BlockPos get;
  private boolean primaryEnabled;
  private int count;
  private boolean secondaryEnabled;
  private final List<BlockPos> blockPoss = new ArrayList<>();
  private int primaryCount;
  private int secondaryCount;
  private final HashMap<Long, Integer> integersByLong = new HashMap<>();
  private boolean tertiaryEnabled;
  private int tertiaryCount;

  private SpawnerProtectModule.StoragePhase storagePhase;
  private BlockPos vec;
  private int senaryCount;
  private SpawnerProtectModule.SellPhase sellPhase;
  private int septenaryCount;
  private int octonaryCount;
  private int nonaryCount;

  public static boolean isEnabledForINSTANCE() {
    if (INSTANCE != null
        && INSTANCE.isEnabled()
        && instance.player != null
        && instance.world != null) {
      SpawnerProtectModule spawnerProtectModule = INSTANCE;
      if (spawnerProtectModule.clientPlayerEntity == instance.player
          && instance.player.isAlive()
          && !instance.player.isSpectator()) {
        SpawnerProtectModule spawnerProtectModule2 = INSTANCE;
        if (spawnerProtectModule2.secondaryEnabled) {
          SpawnerProtectModule spawnerProtectModule3 = INSTANCE;
          if (!spawnerProtectModule3.primaryEnabled) {
            SpawnerProtectModule spawnerProtectModule4 = INSTANCE;
            if (spawnerProtectModule4.storagePhase == SpawnerProtectModule.StoragePhase.NONE) {
              SpawnerProtectModule spawnerProtectModule5 = INSTANCE;
              if (spawnerProtectModule5.sellPhase == SpawnerProtectModule.SellPhase.NONE) {
                return true;
              }
            }
          }
        }
      }
    }
    return false;
  }

  public static boolean isEnabledAndEnabledForINSTANCE() {
    if (isEnabledForINSTANCE()) {
      SpawnerProtectModule spawnerProtectModule = INSTANCE;
      if (spawnerProtectModule.enabled) {
        SpawnerProtectModule spawnerProtectModule2 = INSTANCE;
        if (spawnerProtectModule2.get != null) {
          SpawnerProtectModule spawnerProtectModule3 = INSTANCE;
          BlockPos get2 = spawnerProtectModule3.get;
          SpawnerProtectModule spawnerProtectModule4 = INSTANCE;
          if (spawnerProtectModule4.canBlockState(get2)) {
            return true;
          }
        }
      }
    }
    return false;
  }

  public static void isPressed(Input input) {
    if (isEnabledForINSTANCE()) {
      PlayerInput playerInput = input.playerInput;
      boolean forward = playerInput.forward() || instance.options.forwardKey.isPressed();
      boolean backward = playerInput.backward();
      boolean left = playerInput.left();
      boolean right = playerInput.right();
      input.playerInput =
          new PlayerInput(
              forward,
              backward,
              left,
              right,
              playerInput.jump() || instance.options.jumpKey.isPressed(),
              true,
              false);
      ((InputMixin) input)
          .water$setMovementVector(
              new Vec2f((left ? 1 : 0) - (right ? 1 : 0), (forward ? 1 : 0) - (backward ? 1 : 0))
                  .normalize());
    }
  }

  public SpawnerProtectModule() {
    super("SpawnerProtect", FeatureCategory.DONUT);
    this.storagePhase = SpawnerProtectModule.StoragePhase.NONE;
    this.sellPhase = SpawnerProtectModule.SellPhase.NONE;
    INSTANCE = this;
    this.addSetting(this.criticalDistanceSetting);
    this.addSetting(this.webhookSetting);
    this.addSetting(this.mineAllSpawnersSetting);
    this.addSetting(this.triggerBlockBreakSetting);
    this.addSetting(this.storeInEnderchestSetting);
    this.addSetting(this.sellBonesSetting);
    this.addSetting(this.sellWaitMinSetting);
  }

  @Override
  public void onEnable() {
    OfflineSupport.notifyUnavailable(this.getName());
  }

  @Override
  public void onDisable() {
    this.setPressedForInteractionManager();
    this.blockPoss.clear();
    this.integersByLong.clear();
    this.tertiaryEnabled = false;
    this.storagePhase = SpawnerProtectModule.StoragePhase.NONE;
  }

  private void sendMessage(String text) {
    if (instance.player != null) {
      instance.player.sendMessage(Text.literal("§b[SP]§f " + text), false);
    }
  }

  @Override
  public void onTick() {
    if (instance.player != this.clientPlayerEntity) {
      this.setPressedForInteractionManager();
      this.clientPlayerEntity = instance.player;
      this.secondaryEnabled = false;
      this.blockPoss.clear();
      this.integersByLong.clear();
      this.tertiaryEnabled = false;
      this.storagePhase = SpawnerProtectModule.StoragePhase.NONE;
      this.sellPhase = SpawnerProtectModule.SellPhase.NONE;
      this.primaryCount = 10;
    }
    this.enabled = false;
    if (instance.player != null && instance.world != null && instance.interactionManager != null) {
      if (!instance.player.isAlive() || instance.player.isSpectator()) {
        this.setPressedForInteractionManager();
      } else if (!this.primaryEnabled) {
        if (this.secondaryEnabled
            && this.storagePhase == SpawnerProtectModule.StoragePhase.NONE
            && this.sellPhase == SpawnerProtectModule.SellPhase.NONE) {
          instance.options.sneakKey.setPressed(true);
          instance.player.setSneaking(true);
        }
        if (this.sellPhase != SpawnerProtectModule.SellPhase.NONE) {
          instance.options.sneakKey.setPressed(false);
          instance.player.setSneaking(false);
          this.getStack();
        } else if (this.storagePhase != SpawnerProtectModule.StoragePhase.NONE) {
          instance.options.sneakKey.setPressed(false);
          instance.player.setSneaking(false);
          this.sendMessage();
        } else {
          if (++this.primaryCount > 10) {
            this.clear();
            this.primaryCount = 0;
          }
          if (this.secondaryCount < 999) {
            this.secondaryCount++;
          }
          if (this.mineAllSpawnersSetting.getValue() && !this.secondaryEnabled) {
            this.secondaryEnabled = true;
          }
          SpawnerProtectModule.Threat players = this.getPlayers();
          if (players.hasAnyEnemy() && !this.secondaryEnabled) {
            this.secondaryEnabled = true;
            this.sendMessage("§c⚠ Enemy detected! Mining spawners!");
          }
          if (this.triggerBlockBreakSetting.getValue()
              && !this.secondaryEnabled
              && this.tertiaryEnabled
              && this.canY()) {
            this.secondaryEnabled = true;
            this.sendMessage("§c⚠ Block broken nearby! Mining all spawners!");
          }
          if (!this.secondaryEnabled) {
            if (this.sellBonesSetting.getValue() && this.sellWaitMinSetting.getValue() > 0.0F) {
              this.octonaryCount--;
              if (this.octonaryCount <= 0) {
                this.octonaryCount = Math.round(this.sellWaitMinSetting.getValue() * 20.0F * 60.0F);
                if (this.canInventory()) {
                  this.sellPhase = SpawnerProtectModule.SellPhase.USE_SPAWNER;
                  this.septenaryCount = 0;
                  this.nonaryCount = 0;
                  this.sendMessage("§eSell timer triggered! Selling bones...");
                }
              }
            }
          } else {
            instance.options.sneakKey.setPressed(true);
            instance.player.setSneaking(true);
            if (!this.canInventoryAndInventory()) {
              this.sendMessage("§cNeed Silk Touch pickaxe in hotbar!");
            } else {
              label164:
              {
                int inventoryForPlayer = this.getInventoryForPlayer();
                this.getInventory(inventoryForPlayer);
                if (this.get != null) {
                  BlockPos get2 = this.get;
                  if (this.canBlockState(get2)) {
                    break label164;
                  }
                }
                if (this.get != null) {
                  BlockPos get3 = this.get;
                  if (this.canBlockState(get3)) {
                    break label164;
                  }
                }
                this.get = null;
                ArrayList arrayList = new ArrayList();
                for (BlockPos get4 : this.blockPoss) {
                  if (this.canBlockState(get4)) {
                    double doubleValue = instance.player.squaredDistanceTo(Vec3d.ofCenter(get4));
                    if (doubleValue <= 25.0) {
                      arrayList.add(get4);
                    }
                  }
                }
                ((java.util.List) arrayList)
                    .sort(
                        (value, value2) -> {
                          if (((net.minecraft.util.math.BlockPos) value).getY()
                              != ((net.minecraft.util.math.BlockPos) value2).getY()) {
                            return Integer.compare(
                                ((net.minecraft.util.math.BlockPos) value).getY(),
                                ((net.minecraft.util.math.BlockPos) value2).getY());
                          } else {
                            return ((net.minecraft.util.math.BlockPos) value).getX()
                                    != ((net.minecraft.util.math.BlockPos) value2).getX()
                                ? Integer.compare(
                                    ((net.minecraft.util.math.BlockPos) value).getX(),
                                    ((net.minecraft.util.math.BlockPos) value2).getX())
                                : Integer.compare(
                                    ((net.minecraft.util.math.BlockPos) value).getZ(),
                                    ((net.minecraft.util.math.BlockPos) value2).getZ());
                          }
                        });
                if (!arrayList.isEmpty()) {
                  this.get = (BlockPos) arrayList.get(0);
                } else {
                  this.get = this.findNextSpawner();
                  if (this.get == null) {
                    String text = "§a✓ All " + this.count + " spawners mined!";
                    this.sendMessage(text);
                    instance.options.sneakKey.setPressed(false);
                    instance.player.setSneaking(false);
                    this.secondaryEnabled = false;
                    if (this.storeInEnderchestSetting.getValue()) {
                      this.storagePhase = SpawnerProtectModule.StoragePhase.FIND;
                      this.sendMessage("§eStoring spawners in ender chest...");
                      return;
                    }
                    SpawnerProtectModule.WebhookSnapshot name = this.createWebhookSnapshot();
                    this.fireWebhookThenDisconnect(name);
                    return;
                  }
                }
              }
              double doubleValue2 = instance.player.squaredDistanceTo(Vec3d.ofCenter(this.get));
              if (doubleValue2 > 25.0) {
                BlockPos get5 = this.get;
                this.setPressed(get5);
              } else {
                this.setPressed();
                this.getFacing(this.get);
                BlockPos get6 = this.get;
                this.canYaw(get6);
                HitResult hitResult =
                    instance.player.raycast(
                        instance.player.getBlockInteractionRange(), 1.0F, false);
                if (hitResult instanceof BlockHitResult blockHitResult
                    && hitResult.getType() == Type.BLOCK
                    && blockHitResult.getBlockPos().equals(this.get)
                    && !instance.player.isUsingItem()) {
                  this.enabled = true;
                  if (!instance.interactionManager.isBreakingBlock()) {
                    instance.interactionManager.attackBlock(
                        blockHitResult.getBlockPos(), blockHitResult.getSide());
                  }
                  if (instance.interactionManager.updateBlockBreakingProgress(
                      blockHitResult.getBlockPos(), blockHitResult.getSide())) {
                    instance.player.swingHand(Hand.MAIN_HAND);
                  }
                } else if (instance.interactionManager.isBreakingBlock()) {
                  instance.interactionManager.cancelBlockBreaking();
                }
                BlockPos get7 = this.get;
                if (!this.canBlockState(get7)) {
                  this.count++;
                  this.secondaryCount = 0;
                  BlockPos get8 = this.get;
                  String text2 = "§aMined #" + this.count;
                  this.sendMessage(text2);
                  if (this.canBlockState(get8)) {
                    this.get = get8;
                  } else {
                    this.get = null;
                  }
                }
              }
            }
          }
        }
      }
    }
  }

  private static long computeTimestamp(int intValue, int intValue2, int intValue3) {
    return (long) (intValue & 67108863) << 38
        | (long) (intValue3 & 67108863) << 12
        | intValue2 & 4095;
  }

  private boolean canY() {
    if (instance.player != null && instance.world != null) {
      BlockPos blockPos;
      int intValue;
      int intValue2;
      label49:
      {
        blockPos = instance.player.getBlockPos();
        intValue = blockPos.getY() - 100;
        intValue2 = blockPos.getY() + 100;
        if (this.tertiaryCount >= intValue) {
          if (this.tertiaryCount <= intValue2) {
            break label49;
          }
        }
        this.tertiaryCount = intValue;
      }
      for (int index = 0; index < 16; index++) {
        if (this.tertiaryCount > intValue2) {
          this.tertiaryCount = intValue;
          return false;
        }
        for (int index2 = -30; index2 <= 30; index2++) {
          for (int index3 = -30; index3 <= 30; index3++) {
            int intValue3 = blockPos.getX() + index2;
            int intValue4 = blockPos.getZ() + index3;
            int tertiaryCount4 = this.tertiaryCount;
            long longValue = computeTimestamp(intValue3, tertiaryCount4, intValue4);
            Integer intValue5 = this.integersByLong.get(longValue);
            if (intValue5 != null) {
              BlockState blockState =
                  instance.world.getBlockState(
                      new BlockPos(intValue3, this.tertiaryCount, intValue4));
              if (blockState.isAir()) {
                return true;
              }
            }
          }
        }
        this.tertiaryCount = (this.tertiaryCount + 1);
      }
      return false;
    } else {
      return false;
    }
  }

  private void sendMessage() {
    if (instance.player != null && instance.world != null) {
      this.senaryCount = (this.senaryCount + 1);
      switch (this.storagePhase) {
        case FIND:
          BlockPos blockPos = this.getBlockPos();
          this.vec = blockPos;
          if (this.vec != null) {
            this.storagePhase = SpawnerProtectModule.StoragePhase.WALK;
            String text = "§eFound ender chest at " + this.vec.toShortString();
            this.sendMessage(text);
          } else {
            if (this.senaryCount > 100) {
              SpawnerProtectModule spawnerProtectModule = this;
              this.sendMessage("§cNo ender chest found after 5s. Disconnecting...");
              SpawnerProtectModule.WebhookSnapshot name = this.createWebhookSnapshot();
              spawnerProtectModule = this;
              this.fireWebhookThenDisconnect(name);
              this.storagePhase = SpawnerProtectModule.StoragePhase.NONE;
            }
          }
          break;
        case WALK:
          double doubleValue = instance.player.squaredDistanceTo(Vec3d.ofCenter(this.vec));
          if (doubleValue <= 25.0) {
            this.setPressed();
            this.storagePhase = SpawnerProtectModule.StoragePhase.OPEN;
            this.senaryCount = 0;
          } else {
            BlockPos vec2 = this.vec;
            this.setPressed(vec2);
          }
          if (this.senaryCount > 200) {
            SpawnerProtectModule spawnerProtectModule2 = this;
            this.sendMessage("§cCan't reach ender chest! Disconnecting...");
            SpawnerProtectModule.WebhookSnapshot name2 = this.createWebhookSnapshot();
            spawnerProtectModule2 = this;
            this.fireWebhookThenDisconnect(name2);
            this.storagePhase = SpawnerProtectModule.StoragePhase.NONE;
          }
          break;
        case OPEN:
          instance.options.sneakKey.setPressed(false);
          instance.player.setSneaking(false);
          BlockPos vec3 = this.vec;
          Direction facing = this.getFacing(vec3);
          BlockPos vec4 = this.vec;
          this.canYaw(vec4);
          if (this.senaryCount >= 2) {
            Vec3d pos = Vec3d.ofCenter(this.vec);
            BlockHitResult hitResult = new BlockHitResult(pos, facing, this.vec, false);
            instance.interactionManager.interactBlock(instance.player, Hand.MAIN_HAND, hitResult);
            this.storagePhase = SpawnerProtectModule.StoragePhase.WAIT_GUI;
            this.senaryCount = 0;
          }
          break;
        case WAIT_GUI:
          if (instance.currentScreen instanceof GenericContainerScreen) {
            this.storagePhase = SpawnerProtectModule.StoragePhase.STORE;
            this.senaryCount = 0;
          }
          if (this.senaryCount > 20) {
            this.storagePhase = SpawnerProtectModule.StoragePhase.OPEN;
            this.senaryCount = 0;
          }
          break;
        case STORE:
          if (!(instance.currentScreen instanceof GenericContainerScreen)) {
            this.storagePhase = SpawnerProtectModule.StoragePhase.OPEN;
            this.senaryCount = 0;
            return;
          }
          GenericContainerScreenHandler screenHandler =
              ((GenericContainerScreen) instance.currentScreen).getScreenHandler();
          int intValue = screenHandler.getRows() * 9;
          int index = 0;
          for (int index2 = intValue; index2 < screenHandler.slots.size(); index2++) {
            ItemStack stack = screenHandler.getSlot(index2).getStack();
            if (!stack.isEmpty() && stack.isOf(Blocks.SPAWNER.asItem())) {
              instance.interactionManager.clickSlot(
                  screenHandler.syncId, index2, 0, SlotActionType.QUICK_MOVE, instance.player);
              index++;
            }
          }
          String text2 = "§a✓ " + index + " stacks stored!";
          this.sendMessage(text2);
          SpawnerProtectModule.StoragePhase CLOSE2 = SpawnerProtectModule.StoragePhase.CLOSE;
          this.storagePhase = CLOSE2;
          this.senaryCount = 0;
          break;
        case CLOSE:
          if (instance.currentScreen != null) {
            instance.player.closeHandledScreen();
            instance.setScreen(null);
          }
          instance.options.sneakKey.setPressed(false);
          instance.player.setSneaking(false);
          if (this.senaryCount < 5) {
            return;
          }
          if (this.senaryCount < 65) {
            this.getEntities();
            return;
          }
          this.setPressed();
          int inventoryForSPAWNER = this.getInventoryForSPAWNER();
          if (inventoryForSPAWNER > 0) {
            String text3 = "§ePicked up " + inventoryForSPAWNER + " spawners, storing again...";
            this.sendMessage(text3);
            this.storagePhase = SpawnerProtectModule.StoragePhase.OPEN;
            this.senaryCount = 0;
            return;
          }
          if (this.senaryCount > 200) {
            SpawnerProtectModule spawnerProtectModule3 = this;
            this.sendMessage("§a✓ Done! Disconnecting...");
            this.storagePhase = SpawnerProtectModule.StoragePhase.NONE;
            this.setPressedForInteractionManager();
            SpawnerProtectModule.WebhookSnapshot name3 = this.createWebhookSnapshot();
            spawnerProtectModule3 = this;
            this.fireWebhookThenDisconnect(name3);
            return;
          }
          String text4 = "§a✓ All spawners stored!";
          SpawnerProtectModule spawnerProtectModule4 = this;
          spawnerProtectModule4.sendMessage(text4);
          SpawnerProtectModule.StoragePhase NONE5 = SpawnerProtectModule.StoragePhase.NONE;
          this.storagePhase = NONE5;
          if (this.sellBonesSetting.getValue()) {
            if (this.canInventory()) {
              spawnerProtectModule4 = this;
              this.sendMessage("§eSelling bones before disconnect...");
              this.sellPhase = SpawnerProtectModule.SellPhase.USE_SPAWNER;
              this.septenaryCount = 0;
              this.nonaryCount = 0;
              return;
            }
          }
          this.setPressedForInteractionManager();
          SpawnerProtectModule.WebhookSnapshot name4 = this.createWebhookSnapshot();
          spawnerProtectModule4 = this;
          spawnerProtectModule4.fireWebhookThenDisconnect(name4);
      }
    }
  }

  private BlockPos getBlockPos() {
    BlockPos blockPos = instance.player.getBlockPos();
    BlockPos blockPos2 = null;
    double MAX_VALUE = Double.MAX_VALUE;
    for (int index = -64; index <= 64; index++) {
      for (int index2 = -10; index2 <= 10; index2++) {
        for (int index3 = -64; index3 <= 64; index3++) {
          BlockPos pos = blockPos.add(index, index2, index3);
          if (instance.world.getBlockState(pos).isOf(Blocks.ENDER_CHEST)) {
            double doubleValue = instance.player.squaredDistanceTo(Vec3d.ofCenter(pos));
            if (doubleValue < MAX_VALUE) {
              MAX_VALUE = doubleValue;
              blockPos2 = pos;
            }
          }
        }
      }
    }
    return blockPos2;
  }

  private void getStack() {
    if (instance.player != null && instance.world != null) {
      this.septenaryCount = (this.septenaryCount + 1);
      switch (this.sellPhase) {
        case USE_SPAWNER:
          int inventory = this.getInventory();
          if (inventory == -1) {
            for (int index = 9; index < 36; index++) {
              ItemStack stack = instance.player.getInventory().getStack(index);
              if (!stack.isEmpty() && stack.isOf(Blocks.SPAWNER.asItem())) {
                instance.interactionManager.clickSlot(
                    instance.player.currentScreenHandler.syncId,
                    index,
                    0,
                    SlotActionType.SWAP,
                    instance.player);
                this.septenaryCount = 0;
                return;
              }
            }
            SpawnerProtectModule spawnerProtectModule = this;
            this.sendMessage("§aNo more spawners to sell!");
            this.sellPhase = SpawnerProtectModule.SellPhase.NONE;
            if (this.count > 0) {
              this.setPressedForInteractionManager();
              SpawnerProtectModule.WebhookSnapshot name = this.createWebhookSnapshot();
              spawnerProtectModule = this;
              this.fireWebhookThenDisconnect(name);
            }
            return;
          }
          if (this.septenaryCount == 1) {
            this.getInventory(inventory);
            return;
          }
          if (this.septenaryCount < 4) {
            return;
          }
          instance.interactionManager.interactItem(instance.player, Hand.MAIN_HAND);
          instance.player.swingHand(Hand.MAIN_HAND);
          SpawnerProtectModule.SellPhase WAIT_SELL_GUI2 =
              SpawnerProtectModule.SellPhase.WAIT_SELL_GUI;
          this.sellPhase = WAIT_SELL_GUI2;
          this.septenaryCount = 0;
          break;
        case WAIT_SELL_GUI:
          if (instance.currentScreen instanceof GenericContainerScreen) {
            this.sellPhase = SpawnerProtectModule.SellPhase.CLICK_SELL_ALL;
            this.septenaryCount = 0;
          }
          if (this.septenaryCount > 40) {
            this.sendMessage("§cSell GUI didn't open");
            this.sellPhase = SpawnerProtectModule.SellPhase.NONE;
          }
          break;
        case CLICK_SELL_ALL:
          if (!(instance.currentScreen instanceof GenericContainerScreen)) {
            this.sellPhase = SpawnerProtectModule.SellPhase.USE_SPAWNER;
            this.septenaryCount = 0;
            return;
          }
          if (this.septenaryCount < 3) {
            return;
          }
          GenericContainerScreenHandler screenHandler =
              ((GenericContainerScreen) instance.currentScreen).getScreenHandler();
          int intValue = screenHandler.getRows() * 9;
          for (int index2 = 0; index2 < intValue; index2++) {
            ItemStack stack2 = screenHandler.getSlot(index2).getStack();
            if (!stack2.isEmpty()) {
              String text = stack2.getName().getString().toLowerCase();
              if (text.contains("sell all") || text.contains("click to sell")) {
                instance.interactionManager.clickSlot(
                    screenHandler.syncId, index2, 0, SlotActionType.PICKUP, instance.player);
                this.sellPhase = SpawnerProtectModule.SellPhase.WAIT_CONFIRM_GUI;
                this.septenaryCount = 0;
                return;
              }
            }
          }
          if (this.septenaryCount > 20) {
            instance.player.closeHandledScreen();
            this.sellPhase = SpawnerProtectModule.SellPhase.USE_SPAWNER;
            this.septenaryCount = 0;
          }
          break;
        case WAIT_CONFIRM_GUI:
          if (instance.currentScreen instanceof GenericContainerScreen) {
            GenericContainerScreenHandler screenHandler2 =
                ((GenericContainerScreen) instance.currentScreen).getScreenHandler();
            boolean flag = false;
            int intValue2 = screenHandler2.getRows() * 9;
            for (int index3 = 0; index3 < intValue2; index3++) {
              ItemStack stack3 = screenHandler2.getSlot(index3).getStack();
              if (!stack3.isEmpty()) {
                String text2 = stack3.getName().getString().toLowerCase();
                if (text2.contains("confirm")
                    || text2.contains("click to sell")
                    || text2.contains("44.")) {
                  flag = true;
                  break;
                }
              }
            }
            if (flag) {
              this.sellPhase = SpawnerProtectModule.SellPhase.CLICK_CONFIRM;
              this.septenaryCount = 0;
            }
          }
          if (this.septenaryCount > 40) {
            this.sellPhase = SpawnerProtectModule.SellPhase.NONE;
          }
          break;
        case CLICK_CONFIRM:
          if (!(instance.currentScreen instanceof GenericContainerScreen)) {
            this.sellPhase = SpawnerProtectModule.SellPhase.DONE;
            this.septenaryCount = 0;
            return;
          }
          if (this.septenaryCount < 3) {
            return;
          }
          GenericContainerScreenHandler screenHandler3 =
              ((GenericContainerScreen) instance.currentScreen).getScreenHandler();
          int intValue3 = screenHandler3.getRows() * 9;
          for (int index4 = 0; index4 < intValue3; index4++) {
            ItemStack stack4 = screenHandler3.getSlot(index4).getStack();
            if (!stack4.isEmpty()) {
              String text3 = stack4.getName().getString().toLowerCase();
              String path = Registries.ITEM.getId(stack4.getItem()).getPath();
              if (text3.contains("click to sell")
                  || text3.contains("confirm")
                  || (path.contains("green") || path.contains("lime"))
                      && (path.contains("dye")
                          || path.contains("wool")
                          || path.contains("stained_glass_pane"))) {
                instance.interactionManager.clickSlot(
                    screenHandler3.syncId, index4, 0, SlotActionType.PICKUP, instance.player);
                this.nonaryCount = (this.nonaryCount + 1);
                String text4 = "§aSold! (cycle #" + this.nonaryCount + ")";
                this.sendMessage(text4);
                this.sellPhase = SpawnerProtectModule.SellPhase.DONE;
                this.septenaryCount = 0;
                return;
              }
            }
          }
          if (this.septenaryCount > 20) {
            instance.player.closeHandledScreen();
            this.sellPhase = SpawnerProtectModule.SellPhase.NONE;
          }
          break;
        case DONE:
          if (instance.currentScreen != null) {
            instance.player.closeHandledScreen();
            instance.setScreen(null);
          }
          if (this.septenaryCount >= 5) {
            if (this.canInventory()) {
              this.sellPhase = SpawnerProtectModule.SellPhase.USE_SPAWNER;
              this.septenaryCount = 0;
            } else {
              boolean flag2 = false;
              for (int index5 = 9; index5 < 36; index5++) {
                ItemStack stack5 = instance.player.getInventory().getStack(index5);
                if (!stack5.isEmpty() && stack5.isOf(Blocks.SPAWNER.asItem())) {
                  instance.interactionManager.clickSlot(
                      instance.player.currentScreenHandler.syncId,
                      index5,
                      0,
                      SlotActionType.SWAP,
                      instance.player);
                  flag2 = true;
                  this.sellPhase = SpawnerProtectModule.SellPhase.USE_SPAWNER;
                  this.septenaryCount = 0;
                  break;
                }
              }
              if (!flag2) {
                String text5 = "§aAll spawners sold! (" + this.nonaryCount + " cycles)";
                SpawnerProtectModule spawnerProtectModule2 = this;
                this.sendMessage(text5);
                this.sellPhase = SpawnerProtectModule.SellPhase.NONE;
                if (this.count > 0) {
                  this.setPressedForInteractionManager();
                  SpawnerProtectModule.WebhookSnapshot name2 = this.createWebhookSnapshot();
                  spawnerProtectModule2 = this;
                  this.fireWebhookThenDisconnect(name2);
                }
              }
            }
          }
      }
    }
  }

  private boolean canInventory() {
    if (instance.player == null) {
      return false;
    }
    for (int index = 0; index < 9; index++) {
      ItemStack stack = instance.player.getInventory().getStack(index);
      if (!stack.isEmpty() && stack.isOf(Blocks.SPAWNER.asItem())) {
        return true;
      }
    }
    return false;
  }

  private int getInventory() {
    if (instance.player == null) {
      return -1;
    }
    for (int index = 0; index < 9; index++) {
      ItemStack stack = instance.player.getInventory().getStack(index);
      if (!stack.isEmpty() && stack.isOf(Blocks.SPAWNER.asItem())) {
        return index;
      }
    }
    return -1;
  }

  private void clear() {
    this.blockPoss.clear();
    if (instance.player != null && instance.world != null) {
      BlockPos blockPos = instance.player.getBlockPos();
      for (int index = -64; index <= 64; index++) {
        for (int index2 = -64; index2 <= 64; index2++) {
          for (int index3 = -64; index3 <= 64; index3++) {
            BlockPos get2 = blockPos.add(index, index2, index3);
            if (this.canBlockState(get2)) {
              this.blockPoss.add(get2.toImmutable());
            }
          }
        }
      }
      this.blockPoss.sort(Comparator.comparingDouble(this::squaredDistanceTo));
    }
  }

  private BlockPos findNextSpawner() {
    this.blockPoss.removeIf(
        vec2 -> {
          double doubleValue = this.squaredDistanceTo(vec2);
          if (doubleValue < 2304.0) {
            if (!this.canBlockState(vec2)) {
              return true;
            }
          }
          return false;
        });
    if (!this.blockPoss.isEmpty()) {
      this.blockPoss.sort(Comparator.comparingDouble(this::squaredDistanceTo));
      return this.blockPoss.get(0);
    } else {
      this.clear();
      if (!this.blockPoss.isEmpty()) {
        this.blockPoss.sort(Comparator.comparingDouble(this::squaredDistanceTo));
        return this.blockPoss.get(0);
      } else {
        return null;
      }
    }
  }

  private void setPressed(BlockPos get2) {
    double x = get2.getX() + 0.5 - instance.player.getX();
    double y = get2.getZ() + 0.5 - instance.player.getZ();
    double doubleValue = Math.sqrt(x * x + y * y);
    float floatValue = (float) (MathHelper.atan2(y, x) * 180.0F / 3.1415927F) - 90.0F;
    float floatValue2 = MathHelper.wrapDegrees(floatValue - instance.player.getYaw());
    float floatValue3 = (float) (Math.random() - 0.5) * 1.0F;
    instance.player.setYaw(
        instance.player.getYaw() + MathHelper.clamp(floatValue2 + floatValue3, -8.0F, 8.0F));
    instance.options.forwardKey.setPressed(Math.abs(floatValue2) < 40.0F);
    instance.options.sprintKey.setPressed(doubleValue > 5.0 && Math.abs(floatValue2) < 20.0F);
    if (!instance.player.isOnGround()
        || !instance.player.horizontalCollision
            && get2.getY() <= instance.player.getBlockPos().getY()) {
      instance.options.jumpKey.setPressed(false);
    } else {
      instance.options.jumpKey.setPressed(true);
    }
  }

  private void setPressed() {
    instance.options.forwardKey.setPressed(false);
    instance.options.sprintKey.setPressed(false);
    instance.options.jumpKey.setPressed(false);
  }

  private void setPressedForInteractionManager() {
    this.enabled = false;
    Object value = null;
    this.get = (BlockPos) value;
    if (instance.interactionManager != null && instance.interactionManager.isBreakingBlock()) {
      instance.interactionManager.cancelBlockBreaking();
    }
    if (instance.player != null) {
      instance.options.sneakKey.setPressed(false);
      instance.player.setSneaking(false);
      this.setPressed();
    }
  }

  private SpawnerProtectModule.Threat getPlayers() {
    int value = this.criticalDistanceSetting.getValue();
    double doubleValue = computeDistance(value);
    boolean hasAnyEnemy2 = false;
    boolean hasCriticalThreat2 = false;
    PlayerEntity threat2 = null;
    double distance2 = -1.0;
    for (PlayerEntity entity : instance.world.getPlayers()) {
      if (entity != instance.player
          && !entity.isSpectator()
          && !entity.isTeammate(instance.player)
          && (!FriendsModule.matchesStateForSpawnerProtectSetting()
              || !FriendsModule.isEnabledForINSTANCE(entity.getName().getString()))) {
        hasAnyEnemy2 = true;
        double doubleValue2 = instance.player.squaredDistanceTo(entity);
        if (doubleValue2 <= doubleValue) {
          hasCriticalThreat2 = true;
          double doubleValue3 = Math.sqrt(doubleValue2);
          threat2 = entity;
          distance2 = doubleValue3;
          break;
        }
      }
    }
    return new SpawnerProtectModule.Threat(hasAnyEnemy2, hasCriticalThreat2, threat2, distance2);
  }

  private boolean canInventoryAndInventory() {
    return this.getInventoryForPlayer() != -1;
  }

  private int getInventoryForPlayer() {
    for (int index = 0; index < 9; index++) {
      ItemStack stack = instance.player.getInventory().getStack(index);
      if (this.canRegistryManager(stack)) {
        return index;
      }
    }
    return -1;
  }

  private boolean canRegistryManager(ItemStack stack) {
    if (stack != null && !stack.isEmpty()) {
      if (!Registries.ITEM.getId(stack.getItem()).getPath().endsWith("_pickaxe")) {
        return false;
      }
      var entry =
          instance
              .world
              .getRegistryManager()
              .getOrThrow(RegistryKeys.ENCHANTMENT)
              .getEntry(
                  instance
                      .world
                      .getRegistryManager()
                      .getOrThrow(RegistryKeys.ENCHANTMENT)
                      .get(Enchantments.SILK_TOUCH));
      return entry != null && EnchantmentHelper.getLevel(entry, stack) > 0;
    } else {
      return false;
    }
  }

  private boolean canBlockState(BlockPos get2) {
    return instance.world != null && instance.world.getBlockState(get2).isOf(Blocks.SPAWNER);
  }

  private void getEntities() {
    ItemEntity itemEntity = null;
    double MAX_VALUE = Double.MAX_VALUE;
    for (Entity entity : instance.world.getEntities()) {
      if (entity instanceof ItemEntity entity2
          && entity2.getStack().isOf(Blocks.SPAWNER.asItem())) {
        double doubleValue = instance.player.squaredDistanceTo(entity2);
        if (doubleValue < MAX_VALUE) {
          MAX_VALUE = doubleValue;
          itemEntity = entity2;
        }
      }
    }
    if (itemEntity != null && MAX_VALUE > 2.0) {
      BlockPos blockPos = itemEntity.getBlockPos();
      this.setPressed(blockPos);
    }
  }

  private Direction getFacing(BlockPos vec2) {
    Vec3d vec3d = instance.player.getEyePos().subtract(Vec3d.ofCenter(vec2));
    return Direction.getFacing(vec3d.x, vec3d.y, vec3d.z);
  }

  private boolean canYaw(BlockPos vec2) {
    Vec3d eyePos = instance.player.getEyePos();
    Vec3d vec3d = Vec3d.ofCenter(vec2);
    double doubleValue = vec3d.x - eyePos.x;
    double doubleValue2 = vec3d.y - eyePos.y;
    double doubleValue3 = vec3d.z - eyePos.z;
    double doubleValue4 = Math.sqrt(doubleValue * doubleValue + doubleValue3 * doubleValue3);
    float floatValue = (float) (Math.toDegrees(Math.atan2(doubleValue3, doubleValue)) - 90.0);
    float floatValue2 = (float) (-Math.toDegrees(Math.atan2(doubleValue2, doubleValue4)));
    float floatValue3 = MathHelper.wrapDegrees(floatValue - instance.player.getYaw());
    float floatValue4 = MathHelper.wrapDegrees(floatValue2 - instance.player.getPitch());
    boolean flag = Math.abs(floatValue3) < 3.0F && Math.abs(floatValue4) < 3.0F;
    instance.player.setYaw(instance.player.getYaw() + floatValue3 * 0.9F);
    instance.player.setPitch(
        MathHelper.clamp(instance.player.getPitch() + floatValue4 * 0.9F, -90.0F, 90.0F));
    return flag;
  }

  private void getInventory(int slot) {
    if (slot >= 0 && slot < 9 && instance.player.getInventory().getSelectedSlot() != slot) {
      instance.player.getInventory().setSelectedSlot(slot);
    }
  }

  private int getInventoryForSPAWNER() {
    int intValue = 0;
    for (int index = 0; index < instance.player.getInventory().size(); index++) {
      ItemStack stack = instance.player.getInventory().getStack(index);
      if (!stack.isEmpty() && stack.isOf(Blocks.SPAWNER.asItem())) {
        intValue += stack.getCount();
      }
    }
    return intValue;
  }

  private void getNetworkHandler(String string) {
    if (instance.getNetworkHandler() != null
        && instance.getNetworkHandler().getConnection() != null) {
      instance.getNetworkHandler().getConnection().disconnect(Text.literal(string));
    }
    this.updateEnabled(false);
  }

  private double squaredDistanceTo(BlockPos vec2) {
    return instance.player.squaredDistanceTo(Vec3d.ofCenter(vec2));
  }

  private static double computeDistance(int intValue) {
    return (double) intValue * intValue;
  }

  private void fireWebhookThenDisconnect(SpawnerProtectModule.WebhookSnapshot webhookSnapshot) {
    this.setPressedForInteractionManager();
    Object value = this.webhookSetting.getValue();
    String text = (String) value;
    SpawnerProtectModule spawnerProtectModule = this;
    String string = this.computeString(text);
    spawnerProtectModule = this;
    if (!spawnerProtectModule.canPath(string)) {
      this.primaryEnabled = false;
      String string2 = webhookSnapshot.reason();
      spawnerProtectModule = this;
      this.getNetworkHandler(string2);
    } else {
      this.primaryEnabled = true;
      var completableFuture =
          CompletableFuture.runAsync(
              () -> {
                this.initialize();
              },
              Util.getIoWorkerExecutor().named("sp-wh"));
      SpawnerProtectModule.WebhookSnapshot webhookSnapshot3 = webhookSnapshot;
      completableFuture.whenComplete(
          (value2, throwable) -> {
            instance.execute(
                () -> {
                  this.primaryEnabled = false;
                  String string3 = webhookSnapshot3.reason();
                  this.getNetworkHandler(string3);
                });
          });
    }
  }

  private SpawnerProtectModule.WebhookSnapshot createWebhookSnapshot() {
    Object value = this.webhookSetting.getValue();
    String text = (String) value;
    String string = this.computeString(text);
    String string2 = instance.player.getName().getString();
    int inventoryForSPAWNER = this.getInventoryForSPAWNER();
    return new SpawnerProtectModule.WebhookSnapshot(
        string,
        "[SpawnerProtect]",
        "All spawners collected.",
        5624994,
        string2,
        "",
        "",
        inventoryForSPAWNER,
        true,
        this.getCurrentServerEntry(),
        DATE_TIME_FORMATTER.format(LocalTime.now()),
        "https://mc-heads.net/body/" + instance.player.getName().getString(),
        "SpawnerProtect finished");
  }

  private void initialize() {}

  private String computeString(String text) {
    return text == null ? "" : text.trim();
  }

  private boolean canPath(String text) {
    if (text.isEmpty()) {
      return false;
    }
    try {
      URI uri = URI.create(text);
      return "https".equalsIgnoreCase(uri.getScheme())
          && uri.getPath() != null
          && uri.getPath().contains("/api/webhooks/");
    } catch (Exception failure) {
      return false;
    }
  }

  private String getCurrentServerEntry() {
    ServerInfo currentServerEntry = instance.getCurrentServerEntry();
    if (currentServerEntry != null && currentServerEntry.address != null) {
      String text = currentServerEntry.address.trim().toLowerCase(Locale.ROOT);
      int intValue = text.indexOf(47);
      if (intValue >= 0) {
        text = text.substring(0, intValue);
      }
      int intValue2 = text.indexOf(58);
      if (intValue2 >= 0) {
        text = text.substring(0, intValue2);
      }
      return text.isEmpty() ? "SP" : text;
    } else {
      return "SP";
    }
  }

  public static void ensureInitialized() {}

  private enum SellPhase {
    NONE,
    USE_SPAWNER,
    WAIT_SELL_GUI,
    CLICK_SELL_ALL,
    WAIT_CONFIRM_GUI,
    CLICK_CONFIRM,
    DONE;
  }

  private enum StoragePhase {
    NONE,
    FIND,
    WALK,
    OPEN,
    WAIT_GUI,
    STORE,
    CLOSE;
  }

  private record Threat(
      boolean hasAnyEnemy, boolean hasCriticalThreat, PlayerEntity threat, double distance) {
    public boolean hasAnyEnemy() {
      return this.hasAnyEnemy;
    }

    public boolean hasCriticalThreat() {
      return this.hasCriticalThreat;
    }

    public PlayerEntity threat() {
      return this.threat;
    }

    public double getDistance() {
      return this.distance;
    }
  }

  private record WebhookSnapshot(
      String wh,
      String title,
      String desc,
      int color,
      String player,
      String threatName,
      String dist,
      int spawners,
      boolean allMined,
      String server,
      String time,
      String skin,
      String reason) {
    public String wh() {
      return this.wh;
    }

    public String title() {
      return this.title;
    }

    public String desc() {
      return this.desc;
    }

    public int color() {
      return this.color;
    }

    public String player() {
      return this.player;
    }

    public String threatName() {
      return this.threatName;
    }

    public String dist() {
      return this.dist;
    }

    public int spawners() {
      return this.spawners;
    }

    public boolean allMined() {
      return this.allMined;
    }

    public String server() {
      return this.server;
    }

    public String time() {
      return this.time;
    }

    public String skin() {
      return this.skin;
    }

    public String reason() {
      return this.reason;
    }
  }
}
