package water.client.module.features;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.Entity;
import net.minecraft.entity.decoration.EndCrystalEntity;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.registry.tag.ItemTags;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.EntityHitResult;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.hit.HitResult.Type;
import net.minecraft.util.math.BlockPos;
import water.client.internal.CombatActionChecks;
import water.client.internal.CrystalCombatController;
import water.client.internal.ExplosionDamage;
import water.client.internal.ModuleActionLock;
import water.client.internal.SettingValue;
import water.client.module.FeatureCategory;
import water.client.module.FeatureModule;

@Environment(EnvType.CLIENT)
public final class CrystalMacroModule extends FeatureModule {
  private final SettingValue<Integer> breakDelaySetting =
      new SettingValue<>("Break Delay", 0, 0, 10);
  private final SettingValue<Integer> placeDelaySetting =
      new SettingValue<>("Place Delay", 0, 0, 10);
  private final SettingValue<Boolean> autoObsidianSetting =
      new SettingValue<>("Auto Obsidian", true);
  private final SettingValue<Integer> obsidianDelaySetting =
      new SettingValue<>("Obsidian Delay", 2, 0, 10);
  private final SettingValue<Boolean> switchBackSetting = new SettingValue<>("Switch Back", true);
  private static CrystalMacroModule INSTANCE;
  private boolean enabled;
  private int selectedSlot;
  private int slot;
  private int count;
  private ItemStack mainHandStack;
  private int primaryCount;
  private int id;
  private int secondaryCount;
  private BlockPos blockPos;
  private int tertiaryCount;
  private BlockPos primaryBlockPos;
  private int quaternaryCount;

  public void updateObject() {
    MinecraftClient instance2 = instance;
    CrystalMacroModule crystalMacroModule = this;
    this.updateObject(instance2);
    if (instance.player != null && !isEnabledForPlayer()) {
      ClientPlayerEntity player = instance.player;
      crystalMacroModule = this;
      this.getInventory(player);
    }
  }

  public CrystalMacroModule() {
    super("Crystal Macro", FeatureCategory.COMBAT);
    this.selectedSlot = -1;
    this.slot = -1;
    this.count = 1000;
    this.primaryCount = 1000;
    this.id = -1;
    this.secondaryCount = 1000;
    this.tertiaryCount = 1000;
    this.quaternaryCount = 1000;
    INSTANCE = this;
    this.addSetting(this.breakDelaySetting);
    this.addSetting(this.placeDelaySetting);
    this.addSetting(this.autoObsidianSetting);
    this.addSetting(this.obsidianDelaySetting);
    this.addSetting(this.switchBackSetting);
    this.obsidianDelaySetting.visibleWhen(this.autoObsidianSetting::getValue);
  }

  @Override
  public void onEnable() {
    this.resetSelectedSlot();
  }

  @Override
  public void onDisable() {
    MinecraftClient instance2 = MinecraftClient.getInstance();
    CrystalMacroModule crystalMacroModule = this;
    this.updateObject(instance2);
    ClientPlayerEntity player = instance2.player;
    if (player != null && !isEnabledForPlayer()) {
      crystalMacroModule = this;
      this.getInventory(player);
    }
    this.resetSelectedSlot();
  }

  @Override
  public void onTick() {
    MinecraftClient instance2 = MinecraftClient.getInstance();
    this.resetCount();
    ClientPlayerEntity player = instance2.player;
    if (player != null
        && instance2.world != null
        && instance2.interactionManager != null
        && !player.isDead()) {
      ItemStack mainHandStack2 = player.getMainHandStack();
      if (mainHandStack2 != this.mainHandStack) {
        this.mainHandStack = mainHandStack2;
        this.primaryCount = 0;
      }
      if (!this.canAct(instance2, player)) {
        this.updateObject(instance2);
        if (instance2.currentScreen == null
            && !isEnabledForPlayer()
            && !CombatActionChecks.matchesPlayerEntity(player)) {
          this.getInventory(player);
        }
      } else if (!AutoInvTotemModule.isEnabledForINSTANCE()
          && !AutoTotemModule.isEnabledForPlayer()
          && !ModuleActionLock.isEnabledForObject(this)) {
        if (this.enabled) {
          if (!this.canInventory(player)) {
            this.updateObject(instance2);
            return;
          }
        } else {
          if (player.isUsingItem()) {
            return;
          }
          if (!this.canInventoryWithClientPlayerEntity(player)) {
            if (!isOf(player)) {
              return;
            }
          }
        }
        CrystalMacroModule.PlannedAction of = this.isOf(instance2, player);
        if (!this.enabled && of == null) {
          if (!this.canInventoryWithClientPlayerEntity(player)) {
            return;
          }
        }
        this.enabled = true;
        ModuleActionLock.isEnabled(this);
        setPressed(instance2);
        if (of != null
            && CombatActionChecks.isUsingItem(instance2, player)
            && !CombatActionChecks.matchesPlayerEntity(player)
            && !isEnabledForPlayer()) {
          switch (of.step()) {
            case BREAK:
              this.getMainHandStack(instance2, player, of);
              break;
            case CRYSTAL:
              SettingValue placeDelaySetting2 = this.placeDelaySetting;
              if (this.canCount(instance2, player, placeDelaySetting2, of)) {
                this.blockPos = of.target();
                this.tertiaryCount = 0;
              }
              break;
            case OBSIDIAN:
              SettingValue obsidianDelaySetting2 = this.obsidianDelaySetting;
              if (this.canCount(instance2, player, obsidianDelaySetting2, of)) {
                this.primaryBlockPos = of.target();
                this.quaternaryCount = 0;
              }
          }
        }
      } else {
        ModuleActionLock.updateObject(this);
        if (this.enabled) {
          setPressed(instance2);
        }
      }
    } else {
      this.updateObject(instance2);
      this.resetSelectedSlotForCrystalMacroModule();
    }
  }

  public static void isEnabled(Entity entity) {
    if (INSTANCE != null
        && INSTANCE.isEnabled()
        && entity instanceof EndCrystalEntity endCrystalEntity
        && endCrystalEntity.getEntityWorld().isClient()) {
      CrystalMacroModule crystalMacroModule = INSTANCE;
      crystalMacroModule.getId(endCrystalEntity);
    }
  }

  private boolean canAct(MinecraftClient minecraftClient, ClientPlayerEntity clientPlayerEntity) {
    return CombatActionChecks.canAct(minecraftClient)
        && minecraftClient.isWindowFocused()
        && !clientPlayerEntity.isSpectator()
        && CrystalCombatController.canWindow(minecraftClient, minecraftClient.options.useKey);
  }

  private static boolean isEnabledForPlayer() {
    return instance.player != null && instance.player.isUsingItem()
        || AutoInvTotemModule.isEnabledForINSTANCE()
        || AutoTotemModule.isEnabledForPlayer();
  }

  private boolean canInventory(ClientPlayerEntity clientPlayerEntity) {
    if (this.canInventoryWithClientPlayerEntity(clientPlayerEntity)) {
      return true;
    }
    this.resetSelectedSlotForCrystalMacroModule();
    return isOf(clientPlayerEntity);
  }

  private boolean canInventoryWithClientPlayerEntity(ClientPlayerEntity clientPlayerEntity) {
    if (this.slot != -1) {
      int selectedSlot2 = clientPlayerEntity.getInventory().getSelectedSlot();
      if (selectedSlot2 == this.slot) {
        return true;
      }
    }
    return false;
  }

  private static boolean isOf(ClientPlayerEntity clientPlayerEntity) {
    ItemStack mainHandStack2 = clientPlayerEntity.getMainHandStack();
    ItemStack offHandStack = clientPlayerEntity.getOffHandStack();
    return mainHandStack2.isOf(Items.END_CRYSTAL)
        || offHandStack.isOf(Items.END_CRYSTAL) && CrystalCombatController.isIn(mainHandStack2)
        || (mainHandStack2.isIn(ItemTags.SWORDS)
                || mainHandStack2.isIn(ItemTags.AXES)
                || mainHandStack2.isOf(Items.MACE))
            && (offHandStack.isEmpty() || offHandStack.isOf(Items.TOTEM_OF_UNDYING))
            && CrystalCombatController.getHotbarSize(
                    clientPlayerEntity.getInventory(), Items.END_CRYSTAL)
                != -1;
  }

  private void updateObject(MinecraftClient instance2) {
    ModuleActionLock.updateObject(this);
    if (this.enabled) {
      this.enabled = false;
      instance2.options.useKey.setPressed(
          instance2.currentScreen == null
              && CrystalCombatController.canWindow(instance2, instance2.options.useKey));
    }
  }

  private void getInventory(ClientPlayerEntity clientPlayerEntity) {
    if (this.slot != -1) {
      PlayerInventory inventory = clientPlayerEntity.getInventory();
      if (this.switchBackSetting.getValue()) {
        if (PlayerInventory.isValidHotbarIndex(this.selectedSlot)) {
          if (this.selectedSlot != this.slot) {
            int selectedSlot2 = inventory.getSelectedSlot();
            if (selectedSlot2 == this.slot) {
              inventory.setSelectedSlot(this.selectedSlot);
            }
          }
        }
      }
      this.resetSelectedSlotForCrystalMacroModule();
    }
  }

  private void resetSelectedSlotForCrystalMacroModule() {
    this.selectedSlot = -1;
    this.slot = -1;
  }

  private void resetSelectedSlot() {
    this.enabled = false;
    this.resetSelectedSlotForCrystalMacroModule();
    this.count = 1000;
    Object value2 = null;
    this.mainHandStack = (ItemStack) value2;
    this.primaryCount = 1000;
    this.id = -1;
    this.secondaryCount = 1000;
    Object value3 = null;
    this.blockPos = (BlockPos) value3;
    this.tertiaryCount = 1000;
    Object value4 = null;
    this.primaryBlockPos = (BlockPos) value4;
    this.quaternaryCount = 1000;
    ModuleActionLock.updateObject(this);
  }

  private static void setPressed(MinecraftClient minecraftClient) {
    KeyBinding useKey = minecraftClient.options.useKey;
    useKey.setPressed(false);
    while (useKey.wasPressed()) {}
  }

  private CrystalMacroModule.PlannedAction isOf(
      MinecraftClient minecraftClient, ClientPlayerEntity cameraEntity) {
    HitResult crosshairTarget = cameraEntity.getCrosshairTarget(1.0F, cameraEntity);
    int intValue = CrystalCombatController.clamp(minecraftClient, cameraEntity);
    if (this.blockPos != null) {
      if (CrystalCombatController.canNonSpectatingEntities(
          minecraftClient.world, this.blockPos, null)) {
        Object value2 = null;
        this.blockPos = (BlockPos) value2;
      }
    }
    if (crosshairTarget instanceof EntityHitResult entityHitResult) {
      if (entityHitResult.getEntity() instanceof EndCrystalEntity crystal2 && crystal2.isAlive()) {
        int id2 = crystal2.getId();
        if (id2 == this.id) {
          if (this.secondaryCount < intValue) {
            return null;
          }
        }
        if (ExplosionDamage.isCreative(
            cameraEntity, ExplosionDamage.computeAmount(crystal2.getEntityPos(), cameraEntity))) {
          return null;
        }
        int mainHandStack2 = CrystalCombatController.getMainHandStack(cameraEntity);
        return mainHandStack2 == -1
            ? null
            : CrystalMacroModule.PlannedAction.computePlannedAction(crystal2, mainHandStack2);
      } else {
        return null;
      }
    } else if (crosshairTarget instanceof BlockHitResult blockHit2
        && blockHit2.getType() == Type.BLOCK) {
      ClientWorld world = minecraftClient.world;
      BlockPos blockPos2 = blockHit2.getBlockPos();
      if (!world.getWorldBorder().contains(blockPos2)) {
        return null;
      }
      BlockState blockState = world.getBlockState(blockPos2);
      if (CrystalCombatController.isOf(blockState)) {
        if (blockPos2.equals(this.blockPos)) {
          if (this.tertiaryCount < intValue) {
            return null;
          }
        }
        if (!CrystalCombatController.canX(world, blockPos2, null)) {
          return null;
        }
        int of =
            CrystalCombatController.isOf(
                cameraEntity, Items.END_CRYSTAL, blockState, this.selectedSlot);
        return of == -1
            ? null
            : CrystalMacroModule.PlannedAction.computePlannedAction(
                CrystalMacroModule.Step.CRYSTAL, blockHit2, blockPos2, of);
      } else {
        if (!this.autoObsidianSetting.getValue()) {
          return null;
        }
        Item END_CRYSTAL = Items.END_CRYSTAL;
        BlockState defaultState = Blocks.OBSIDIAN.getDefaultState();
        if (CrystalCombatController.isOf(cameraEntity, END_CRYSTAL, defaultState, this.selectedSlot)
            == -1) {
          return null;
        }
        int of2 =
            CrystalCombatController.isOf(
                cameraEntity, Items.OBSIDIAN, blockState, this.selectedSlot);
        if (of2 == -1) {
          return null;
        }
        BlockPos target2 = CrystalCombatController.canX(world, cameraEntity, blockHit2, blockState);
        if (target2 != null) {
          if (!target2.equals(this.primaryBlockPos)) {
            return CrystalMacroModule.PlannedAction.computePlannedAction(
                CrystalMacroModule.Step.OBSIDIAN, blockHit2, target2, of2);
          }
          if (this.quaternaryCount >= intValue) {
            return CrystalMacroModule.PlannedAction.computePlannedAction(
                CrystalMacroModule.Step.OBSIDIAN, blockHit2, target2, of2);
          }
        }
        return null;
      }
    } else {
      return null;
    }
  }

  private void getMainHandStack(
      MinecraftClient minecraftClient,
      ClientPlayerEntity player,
      CrystalMacroModule.PlannedAction plannedAction) {
    if (this.count > this.breakDelaySetting.getValue()) {
      if (plannedAction.route() != -2) {
        int slot2 = plannedAction.route();
        this.getInventory(player, slot2);
      }
      if ((this.primaryCount >= 2
              || CrystalCombatController.canEnchantments(player.getMainHandStack())
              || CrystalCombatController.dealsDamage(player, ItemStack.EMPTY))
          && CrystalCombatController.isRemoved(minecraftClient, player, plannedAction.crystal())) {
        CombatActionChecks.applyInputSuppression(minecraftClient);
        EndCrystalEntity endCrystalEntity = plannedAction.crystal();
        this.getId(endCrystalEntity);
        this.count = 0;
      }
    }
  }

  private boolean canCount(
      MinecraftClient minecraftClient,
      ClientPlayerEntity player,
      SettingValue settingValue,
      CrystalMacroModule.PlannedAction plannedAction) {
    if (this.count <= (Integer) settingValue.getValue()) {
      return false;
    }
    if (plannedAction.route() != -2) {
      int slot2 = plannedAction.route();
      this.getInventory(player, slot2);
    }
    if (!CrystalCombatController.canCount(minecraftClient, player, plannedAction.blockHit())) {
      return false;
    }
    CombatActionChecks.applyInputSuppression(minecraftClient);
    this.count = 0;
    return true;
  }

  private void getInventory(ClientPlayerEntity clientPlayerEntity, int slot2) {
    PlayerInventory inventory = clientPlayerEntity.getInventory();
    if (this.selectedSlot == -1) {
      this.selectedSlot = inventory.getSelectedSlot();
    }
    inventory.setSelectedSlot(slot2);
    this.slot = slot2;
    this.mainHandStack = clientPlayerEntity.getMainHandStack();
    this.primaryCount = 0;
  }

  private void getId(EndCrystalEntity endCrystalEntity) {
    this.id = endCrystalEntity.getId();
    this.secondaryCount = 0;
  }

  private void resetCount() {
    this.count = Math.min(this.count + 1, 1000);
    this.primaryCount = Math.min(this.primaryCount + 1, 1000);
    this.secondaryCount = Math.min(this.secondaryCount + 1, 1000);
    this.tertiaryCount = Math.min(this.tertiaryCount + 1, 1000);
    this.quaternaryCount = Math.min(this.quaternaryCount + 1, 1000);
  }

  @Environment(EnvType.CLIENT)
  private record PlannedAction(
      CrystalMacroModule.Step step,
      EndCrystalEntity crystal,
      BlockHitResult blockHit,
      BlockPos target,
      int route) {
    static CrystalMacroModule.PlannedAction computePlannedAction(
        EndCrystalEntity crystal2, int route2) {
      return new CrystalMacroModule.PlannedAction(
          CrystalMacroModule.Step.BREAK, crystal2, null, null, route2);
    }

    static CrystalMacroModule.PlannedAction computePlannedAction(
        CrystalMacroModule.Step step2, BlockHitResult blockHit2, BlockPos target2, int route2) {
      return new CrystalMacroModule.PlannedAction(step2, null, blockHit2, target2, route2);
    }

    public CrystalMacroModule.Step step() {
      return this.step;
    }

    public EndCrystalEntity crystal() {
      return this.crystal;
    }

    public BlockHitResult blockHit() {
      return this.blockHit;
    }

    public BlockPos target() {
      return this.target;
    }

    public int route() {
      return this.route;
    }
  }

  @Environment(EnvType.CLIENT)
  private enum Step {
    BREAK,
    CRYSTAL,
    OBSIDIAN;
  }
}
