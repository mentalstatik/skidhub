package water.client.internal;

import java.util.HashSet;
import java.util.Set;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.Entity;
import net.minecraft.entity.decoration.EndCrystalEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.item.Item;
import net.minecraft.item.Items;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.s2c.play.EntityStatusS2CPacket;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.EntityHitResult;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.hit.HitResult.Type;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.world.World;
import org.jetbrains.annotations.Nullable;
import water.client.module.FeatureCategory;

public final class InstantAutoCrystalModule extends KeyActivatedModule {
  private final SettingValue<Boolean> instantSetting = new SettingValue<>("Instant", true);
  private final SettingValue<Integer> breakDelaySetting =
      new SettingValue<>("Break Delay", 1, 0, 20);
  private final SettingValue<Integer> placeDelaySetting =
      new SettingValue<>("Place Delay", 1, 0, 20);
  private final SettingValue<Boolean> autoObsidianSetting =
      new SettingValue<>("Auto Obsidian", true);
  private final SettingValue<Integer> obsidianDelaySetting =
      new SettingValue<>("Obsidian Delay", 2, 0, 20);
  private final SettingValue<Double> breakRangeSetting =
      new SettingValue<>("Break Range", 3.0, 1.0, 6.0);
  private final SettingValue<Boolean> switchBackSetting = new SettingValue<>("Switch Back", true);
  private int count;
  private int primaryCount;
  private int secondaryCount;
  private int selectedSlot;
  private int id;
  private BlockPos blockPos;
  private int tertiaryCount;
  private boolean enabled;
  private long timestamp;
  private long updatedAtNanos;
  private final Set<Integer> integers;
  private ClientWorld clientWorld;
  private volatile boolean primaryEnabled;

  public InstantAutoCrystalModule() {
    super("Auto Crystal", FeatureCategory.COMBAT);
    this.selectedSlot = -1;
    this.id = -1;
    this.integers = new HashSet<>();
    this.addSetting(this.instantSetting);
    this.addSetting(
        this.breakDelaySetting.visibleWhen(
            () -> {
              return !this.instantSetting.getValue();
            }));
    this.addSetting(
        this.placeDelaySetting.visibleWhen(
            () -> {
              return !this.instantSetting.getValue();
            }));
    this.addSetting(this.autoObsidianSetting);
    this.addSetting(
        this.obsidianDelaySetting.visibleWhen(
            () -> {
              return !this.instantSetting.getValue();
            }));
    this.addSetting(this.breakRangeSetting);
    this.addSetting(this.switchBackSetting);
  }

  @Override
  public void onEnable() {
    this.clear();
  }

  @Override
  public void onDisable() {
    this.getInventoryForSwitchBackSetting();
    this.clear();
  }

  @Override
  public void onActivationKeyPressed() {
    if (!this.isEnabled()) {
      this.updateEnabled(true);
    }
  }

  public boolean isInstant() {
    return this.instantSetting.getValue();
  }

  public void updateTertiaryCount(boolean flag) {
    if (flag) {
      if (this.blockPos != null && instance.player != null) {
        this.tertiaryCount = (instance.player.age + 40);
      }
    } else {
      Object value = null;
      this.blockPos = (BlockPos) value;
      this.id = -1;
      this.secondaryCount = 0;
      this.primaryCount = 0;
      this.count = 0;
    }
  }

  public boolean matchesState() {
    if (this.clientWorld == instance.world) {
      long longValue = System.nanoTime();
      if (longValue < this.timestamp) {
        return true;
      }
    }
    return false;
  }

  public void clear(EndCrystalEntity entity) {
    if (instance.world != null && instance.player != null) {
      this.clientWorld = instance.world;
      this.updatedAtNanos = System.nanoTime();
      this.integers.clear();
      for (AbstractClientPlayerEntity abstractClientPlayerEntity : instance.world.getPlayers()) {
        if (abstractClientPlayerEntity != instance.player
            && abstractClientPlayerEntity.isAlive()
            && abstractClientPlayerEntity.squaredDistanceTo(entity) <= 144.0) {
          this.integers.add(abstractClientPlayerEntity.getId());
        }
      }
    }
  }

  @Override
  public void onPacketReceive(Packet<?> packet) {
    if (packet instanceof EntityStatusS2CPacket entityStatusS2CPacket
        && entityStatusS2CPacket.getStatus() == 3) {
      ClientWorld world = instance.world;
      instance.execute(
          () -> {
            if (this.isEnabled() && instance.world != null && instance.world == world) {
              if (this.clientWorld == instance.world) {
                Entity entity = entityStatusS2CPacket.getEntity(instance.world);
                long longValue = System.nanoTime();
                if (entity instanceof PlayerEntity && entity != instance.player) {
                  if (longValue - this.updatedAtNanos <= 5000000000L) {
                    if (this.integers.remove(entity.getId())) {
                      this.timestamp = (longValue + 5000000000L);
                      DeferredCombatAction.updatePendingAction(this);
                      this.getInventory();
                      Object value = null;
                      this.blockPos = (BlockPos) value;
                      this.primaryEnabled = false;
                      return;
                    }
                  }
                }
                return;
              }
            }
          });
    }
  }

  @Override
  public void onTick() {
    MinecraftClient instance2 = MinecraftClient.getInstance();
    if (this.clientWorld != instance2.world) {
      this.clientWorld = instance2.world;
      this.integers.clear();
      this.timestamp = 0L;
      this.updatedAtNanos = 0L;
    }
    if (this.matchesState()) {
      this.getInventory();
    } else {
      if (instance2.player != null
          && instance2.interactionManager != null
          && instance2.world != null
          && instance2.currentScreen == null) {
        if (this.canWindow(instance2)) {
          this.enabled = true;
          this.resetCount();
          if (this.blockPos != null) {
            if (crystalOn(instance2.world, this.blockPos) == null) {
              if (instance2.player.age >= this.tertiaryCount) {
                this.blockPos = null;
                this.primaryEnabled = true;
                this.getInventory();
              }
              return;
            }
            this.blockPos = null;
          }
          HitResult crosshairTarget = instance2.crosshairTarget;
          if (crosshairTarget instanceof EntityHitResult entityHitResult
              && entityHitResult.getEntity() instanceof EndCrystalEntity endCrystalEntity) {
            if (this.canId(instance2, endCrystalEntity)) {
              this.id = endCrystalEntity.getId();
            }
            return;
          }
          if (crosshairTarget instanceof BlockHitResult blockHitResult
              && blockHitResult.getType() == Type.BLOCK) {
            BlockPos blockPos2 = blockHitResult.getBlockPos();
            ClientWorld world = instance2.world;
            if (isOf(world, blockPos2)) {
              this.getId(instance2, blockPos2);
            } else if (this.autoObsidianSetting.getValue()) {
              this.getBlockState(instance2, blockHitResult, blockPos2);
              return;
            }
            return;
          }
          return;
        }
      }
      this.getInventory();
    }
  }

  private void getId(MinecraftClient minecraftClient, BlockPos blockPos2) {
    ClientWorld world = minecraftClient.world;
    EndCrystalEntity endCrystalEntity = crystalOn(world, blockPos2);
    if (endCrystalEntity != null) {
      if (this.canId(minecraftClient, endCrystalEntity)) {
        this.id = endCrystalEntity.getId();
      }
    } else {
      this.id = -1;
      if (this.primaryCount == 0) {
        ClientWorld world2 = minecraftClient.world;
        World world3 = world2;
        if (canX(world3, blockPos2)) {
          Item END_CRYSTAL = Items.END_CRYSTAL;
          Hand hand = this.equip(minecraftClient, END_CRYSTAL);
          if (hand != null && DeferredCombatAction.matchesState(minecraftClient, this)) {
            int intValue;
            if (this.instantSetting.getValue()) {
              intValue = 0;
            } else {
              intValue = this.placeDelaySetting.getValue();
            }
            this.primaryCount = intValue;
            this.blockPos = blockPos2.toImmutable();
            this.tertiaryCount = (minecraftClient.player.age + 40);
          }
        }
      }
    }
  }

  private void getBlockState(
      MinecraftClient minecraftClient, BlockHitResult blockHitResult, BlockPos blockPos2) {
    if (this.secondaryCount == 0) {
      BlockPos pos =
          minecraftClient.world.getBlockState(blockPos2).isReplaceable()
              ? blockPos2
              : blockPos2.offset(blockHitResult.getSide());
      if (minecraftClient.world.getBlockState(pos).isReplaceable()) {
        ClientWorld world = minecraftClient.world;
        World world2 = world;
        if (canX(world2, pos)) {
          Item OBSIDIAN = Items.OBSIDIAN;
          Hand hand = this.equip(minecraftClient, OBSIDIAN);
          if (hand != null && DeferredCombatAction.matchesState(minecraftClient, this)) {
            int intValue;
            if (this.instantSetting.getValue()) {
              intValue = 0;
            } else {
              intValue = Math.max(1, this.obsidianDelaySetting.getValue());
            }
            this.secondaryCount = intValue;
          }
          return;
        }
      }
    }
  }

  private boolean canId(MinecraftClient minecraftClient, EndCrystalEntity endCrystalEntity) {
    if (this.count == 0) {
      int id2 = endCrystalEntity.getId();
      if (id2 != this.id) {
        double doubleValue =
            minecraftClient.player.getEyePos().distanceTo(endCrystalEntity.getEntityPos());
        if (!(doubleValue > this.breakRangeSetting.getValue())) {
          if (!DeferredCombatAction.matchesState(minecraftClient, endCrystalEntity, this)) {
            return false;
          }
          int intValue;
          if (this.instantSetting.getValue()) {
            intValue = 0;
          } else {
            intValue = this.breakDelaySetting.getValue();
          }
          this.count = intValue;
          return true;
        }
      }
    }
    return false;
  }

  @Nullable
  private Hand equip(MinecraftClient minecraftClient, Item item) {
    ClientPlayerEntity player = minecraftClient.player;
    if (player.getMainHandStack().isOf(item)) {
      return Hand.MAIN_HAND;
    }
    if (player.getOffHandStack().isOf(item)) {
      return Hand.OFF_HAND;
    }
    int slot = getInventory(player, item);
    if (slot < 0) {
      return null;
    }
    if (this.selectedSlot < 0) {
      this.selectedSlot = player.getInventory().getSelectedSlot();
    }
    player.getInventory().setSelectedSlot(slot);
    return Hand.MAIN_HAND;
  }

  private static int getInventory(ClientPlayerEntity clientPlayerEntity, Item item) {
    for (int index = 0; index < 9; index++) {
      if (clientPlayerEntity.getInventory().getStack(index).isOf(item)) {
        return index;
      }
    }
    return -1;
  }

  private static boolean isOf(World world, BlockPos pos) {
    BlockState blockState = world.getBlockState(pos);
    return blockState.isOf(Blocks.OBSIDIAN) || blockState.isOf(Blocks.BEDROCK);
  }

  @Nullable
  private static EndCrystalEntity crystalOn(World world, BlockPos blockPos2) {
    BlockPos blockPos3 = blockPos2.up();
    Box box =
        new Box(
            blockPos3.getX() + 0.125,
            blockPos3.getY() - 0.1,
            blockPos3.getZ() + 0.125,
            blockPos3.getX() + 0.875,
            blockPos3.getY() + 2.5,
            blockPos3.getZ() + 0.875);
    var entitiesByClass =
        world.getEntitiesByClass(EndCrystalEntity.class, box, endCrystalEntity -> true);
    return entitiesByClass.isEmpty() ? null : entitiesByClass.getFirst();
  }

  private static boolean canX(World world, BlockPos blockPos2) {
    BlockPos pos = blockPos2.up();
    if (!world.getBlockState(pos).isAir()) {
      return false;
    }
    Box box =
        new Box(
            pos.getX(),
            pos.getY(),
            pos.getZ(),
            pos.getX() + 1.0,
            pos.getY() + 2.0,
            pos.getZ() + 1.0);
    return world.getNonSpectatingEntities(Entity.class, box).isEmpty();
  }

  private void resetCount() {
    if (this.count > 0) {
      this.count = (this.count - 1);
    }
    if (this.primaryCount > 0) {
      this.primaryCount = (this.primaryCount - 1);
    }
    if (this.secondaryCount > 0) {
      this.secondaryCount = (this.secondaryCount - 1);
    }
  }

  private boolean canWindow(MinecraftClient minecraftClient) {
    this.getCount();
    boolean flag = this.canCount(minecraftClient.getWindow().getHandle());
    if (!flag) {
      this.primaryEnabled = false;
    }
    if (flag) {
      if (!this.primaryEnabled) {
        return true;
      }
    }
    return false;
  }

  private void getInventory() {
    if (this.enabled) {
      this.getInventoryForSwitchBackSetting();
      this.secondaryCount = 0;
      this.primaryCount = 0;
      this.count = 0;
      this.id = -1;
      this.enabled = false;
      Object value = null;
      this.blockPos = (BlockPos) value;
    }
  }

  private void getInventoryForSwitchBackSetting() {
    if (this.switchBackSetting.getValue()) {
      if (this.selectedSlot >= 0 && instance.player != null) {
        PlayerInventory inventory = instance.player.getInventory();
        inventory.setSelectedSlot(this.selectedSlot);
      }
    }
    this.selectedSlot = -1;
  }

  private void clear() {
    DeferredCombatAction.updatePendingAction(this);
    this.integers.clear();
    Object value = null;
    this.blockPos = (BlockPos) value;
    this.secondaryCount = 0;
    this.primaryCount = 0;
    this.count = 0;
    this.selectedSlot = -1;
    this.id = -1;
    this.enabled = false;
    this.primaryEnabled = false;
  }
}
