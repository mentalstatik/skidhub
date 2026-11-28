package water.client.module.features;

import dev.wateroffline.OfflineReflection;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.stream.Stream;
import net.minecraft.block.BlockState;
import net.minecraft.block.FluidBlock;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.Entity;
import net.minecraft.entity.FallingBlockEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.s2c.play.BlockUpdateS2CPacket;
import net.minecraft.network.packet.s2c.play.ChunkDeltaUpdateS2CPacket;
import net.minecraft.registry.Registries;
import net.minecraft.text.Text;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.hit.HitResult.Type;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Direction.Axis;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.Vec3i;
import net.minecraft.world.RaycastContext;
import net.minecraft.world.RaycastContext.FluidHandling;
import net.minecraft.world.RaycastContext.ShapeType;
import water.client.internal.MiningRegion;
import water.client.internal.PearlSupportController;
import water.client.internal.PearlSupportTask;
import water.client.internal.SettingValue;
import water.client.module.FeatureCategory;
import water.client.module.FeatureModule;

public final class AutoMineModule extends FeatureModule {
  private final SettingValue<Float> rangeSetting = new SettingValue<>("Range", 4.5F, 2.0F, 6.0F);
  private final SettingValue<Float> delaySetting = new SettingValue<>("Delay", 1.0F, 0.0F, 10.0F);
  private final SettingValue<Boolean> topDownSetting = new SettingValue<>("Top Down", true);
  private final SettingValue<Boolean> value3X3DrillSetting = new SettingValue<>("3x3 Drill", true);
  private final SettingValue<Boolean> autoWalkSetting = new SettingValue<>("Auto Walk", true);
  private final SettingValue<Boolean> pearlReturnSetting = new SettingValue<>("Pearl Return", true);
  private final SettingValue<Boolean> stabilizeGravelSetting =
      new SettingValue<>("Stabilize Gravel", true);
  private final PearlSupportController pearlSupportController = new PearlSupportController();
  private int count;
  private int primaryCount;
  private double y;
  private final SettingValue<Boolean> debugSetting;
  private int secondaryCount;
  private int tertiaryCount;
  private int quaternaryCount;
  private int quinaryCount;
  private int senaryCount;
  private int septenaryCount;
  private boolean enabled;
  private Object object;
  private int octonaryCount;
  private final List<AutoMineModule.Region> regions;
  private final Set<BlockPos> blockPoss;
  private final Set<BlockPos> blockPossSet;
  private final ConcurrentLinkedQueue<AutoMineModule.MiningTarget> miningTargets;
  private int nonaryCount;
  private final TreeMap<Integer, List<BlockPos>> blockPossByInteger;
  private boolean primaryEnabled;
  private MiningRegion miningRegion;
  private BlockPos vec;
  private BlockPos vecBlockPos;
  private BlockPos blockPos;
  private BlockPos primaryBlockPos;
  private BlockPos primaryVec;
  private int denaryCount;
  private int additionalCountCount;
  private BlockPos pos;
  private boolean secondaryEnabled;
  private final PearlSupportTask pearlSupportTask;
  private BlockPos secondaryBlockPos;
  private int jumpCooldownTicks;
  private int landingTargetY;
  private BlockPos secondaryVec;
  private final Map<Integer, List<BlockPos>> blockPossByIntegerMap;
  private int miningDelayTicks;
  private BlockPos tertiaryVec;
  private int miningAttempts;
  private int totalBlocksMined;
  private double x;
  private double yDistance;
  private double z;
  private int stationaryTicks;
  private static final long o = 12L;

  @Override
  public void onPacketReceive(Packet<?> packet) {
    if (packet instanceof BlockUpdateS2CPacket blockUpdateS2CPacket) {
      this.miningTargets.add(
          new AutoMineModule.MiningTarget(
              blockUpdateS2CPacket.getPos().toImmutable(), blockUpdateS2CPacket.getState()));
    } else if (packet instanceof ChunkDeltaUpdateS2CPacket chunkDeltaUpdateS2CPacket) {
      chunkDeltaUpdateS2CPacket.visitUpdates(
          (blockPos2, state2) -> {
            this.miningTargets.add(
                new AutoMineModule.MiningTarget(blockPos2.toImmutable(), state2));
          });
    }
  }

  public boolean canMainHandStack(BlockHitResult blockHitResult) {
    BlockPos blockPos2 = blockHitResult.getBlockPos();
    if (this.isEnabled()) {
      if (this.tertiaryVec != null) {
        if (this.tertiaryVec.equals(blockPos2)) {
          AutoMineModule autoMineModule = this;
          if (!autoMineModule.isInBounds(blockPos2)) {
            if (!blockPos2.equals(this.primaryVec)) {
              return false;
            }
          }
          if (instance.player != null) {
            double doubleValue =
                instance.player.getEyePos().squaredDistanceTo(Vec3d.ofCenter(blockPos2));
            if (doubleValue
                <= Math.pow(
                    Math.min(
                        this.rangeSetting.getValue().floatValue(),
                        instance.player.getBlockInteractionRange()),
                    2.0)) {
              autoMineModule = this;
              if (!autoMineModule.canBlockState(blockPos2)) {
                if (!blockPos2.equals(this.blockPos)) {
                  if (this.value3X3DrillSetting.getValue()) {
                    ItemStack mainHandStack = instance.player.getMainHandStack();
                    autoMineModule = this;
                    if (autoMineModule.canItemWithItemStack(mainHandStack)) {
                      autoMineModule = this;
                      if (autoMineModule.canBlockPos(blockHitResult)) {
                        return true;
                      }
                      return false;
                    }
                  } else {
                    ItemStack mainHandStack2 = instance.player.getMainHandStack();
                    autoMineModule = this;
                    if (!autoMineModule.canItem(mainHandStack2)) {
                      return true;
                    }
                  }
                  return false;
                }
              }
              ItemStack mainHandStack3 = instance.player.getMainHandStack();
              autoMineModule = this;
              if (autoMineModule.canItemForITEM(mainHandStack3)) {
                return true;
              }
            }
          }
        }
      }
    }
    return false;
  }

  private boolean canBlockState(BlockPos blockPos2) {
    BlockState blockState = instance.world.getBlockState(blockPos2);
    return !blockState.isAir()
        && !blockState.hasBlockEntity()
        && blockState.getFluidState().isEmpty()
        && blockState.getHardness(instance.world, blockPos2) >= 0.0F
        && !blockState.isFullCube(instance.world, blockPos2)
        && !blockState.getOutlineShape(instance.world, blockPos2).isEmpty();
  }

  private boolean canItem(ItemStack itemStack) {
    return Registries.ITEM.getId(itemStack.getItem()).getPath().contains("drill")
        || itemStack.getName().getString().toLowerCase(Locale.ROOT).contains("drill");
  }

  private boolean canItemForITEM(ItemStack itemStack) {
    if (!itemStack.isEmpty()
        && Registries.ITEM.getId(itemStack.getItem()).getPath().endsWith("_pickaxe")) {
      if (!this.canItem(itemStack)) {
        return true;
      }
    }
    return false;
  }

  private boolean canItemWithItemStack(ItemStack itemStack) {
    return this.canItem(itemStack)
        || Registries.ITEM.getId(itemStack.getItem()).getPath().contains("pickaxe");
  }

  private boolean isEnabled(BlockPos blockPos2) {
    boolean flag;
    if (blockPos2.equals(this.vec)) {
      flag = !this.miningRegion.isEnabled();
    } else {
      flag = this.miningRegion.isEnabled();
    }
    return flag;
  }

  private boolean canX(BlockPos blockPos2, Direction direction) {
    if (this.value3X3DrillSetting.getValue()) {
      if (this.miningRegion != null) {
        if (blockPos2.equals(this.primaryVec)) {
          AutoMineModule autoMineModule = this;
          boolean enabled2 = this.isEnabled(blockPos2);
          if (direction.getAxis() != (enabled2 ? Axis.X : Axis.Z)) {
            return false;
          }
          for (int index = -1; index <= 1; index++) {
            for (int index2 = -1; index2 <= 1; index2++) {
              BlockPos pos2 = blockPos2.add(enabled2 ? 0 : index, index2, enabled2 ? index : 0);
              autoMineModule = this;
              if (!autoMineModule.isInBounds(pos2)
                  && !pos2.equals(blockPos2)
                  && !instance.world.getBlockState(pos2).isAir()) {
                return false;
              }
            }
          }
          return true;
        }
        if (blockPos2.equals(this.primaryBlockPos)) {
          if (this.secondaryVec != null && direction == Direction.UP) {
            int x2 = blockPos2.getX();
            if (x2 == this.secondaryVec.getX()) {
              x2 = blockPos2.getZ();
              if (x2 == this.secondaryVec.getZ()) {
                for (int index3 = -1; index3 <= 1; index3++) {
                  for (int index4 = -1; index4 <= 1; index4++) {
                    BlockPos blockPos3 = blockPos2.add(index3, 0, index4);
                    if (!this.isInBounds(blockPos3)) {
                      return false;
                    }
                  }
                }
                return true;
              }
            }
          }
          return false;
        }
        boolean flag;
        label166:
        {
          boolean flag2 = blockPos2.equals(this.vec);
          label142:
          if (!blockPos2.equals(this.vecBlockPos)) {
            if (flag2) {
              if (this.miningRegion.canComputeCountWithCountCountCount(
                  blockPos2.getX(), blockPos2.getY(), blockPos2.getZ())) {
                break label142;
              }
            } else {
              if (this.miningRegion.canComputeCount(
                  blockPos2.getX(), blockPos2.getY(), blockPos2.getZ())) {
                break label142;
              }
            }
            flag = false;
            break label166;
          }
          flag = true;
        }
        boolean flag3 = flag;
        boolean enabled3 = this.isEnabled(blockPos2);
        if (flag3 && direction.getAxis() == (enabled3 ? Axis.X : Axis.Z)) {
          for (int index5 = -1; index5 <= 1; index5++) {
            for (int index6 = -1; index6 <= 1; index6++) {
              BlockPos blockPos4 =
                  blockPos2.add(enabled3 ? 0 : index5, index6, enabled3 ? index5 : 0);
              if (!this.isInBounds(blockPos4)) {
                return false;
              }
            }
          }
          return true;
        }
        return false;
      }
    }
    return false;
  }

  private BlockPos isEnabled(BlockPos blockPos2, BlockPos vec2) {
    BlockPos blockPos3 = null;
    double MAX_VALUE = Double.MAX_VALUE;
    for (int index = -1; index <= 1; index++) {
      for (int index2 = -1; index2 <= 1; index2++) {
        byte byteValue = (byte) (this.miningRegion.isEnabled() ? 0 : index);
        BlockPos blockPos4 =
            blockPos2.add(byteValue, index2, this.miningRegion.isEnabled() ? index : 0);
        boolean flag = true;
        for (int index3 = -1; index3 <= 1; index3++) {
          for (int index4 = -1; index4 <= 1; index4++) {
            byteValue = (byte) (this.miningRegion.isEnabled() ? 0 : index3);
            BlockPos pos2 =
                blockPos4.add(byteValue, index4, this.miningRegion.isEnabled() ? index3 : 0);
            if (this.isInBounds(pos2)) {
              if (this.miningRegion.canComputeCount(
                      blockPos2.getX(),
                      blockPos2.getY(),
                      blockPos2.getZ(),
                      pos2.getX(),
                      pos2.getY(),
                      pos2.getZ())
                  || instance.world.getBlockState(pos2).isAir()) {
                continue;
              }
            }
            flag = false;
          }
        }
        double squaredDistance = blockPos4.getSquaredDistance(vec2);
        if (flag && squaredDistance < MAX_VALUE) {
          blockPos3 = blockPos4;
          MAX_VALUE = squaredDistance;
        }
      }
    }
    return blockPos3;
  }

  private Vec3d copySign(BlockPos vec2, Vec3d vec3d) {
    Vec3d vec3d2 = Vec3d.ofCenter(vec2);
    if (vec2.equals(this.primaryBlockPos)) {
      return vec3d2.add(0.0, 0.499, 0.0);
    }
    AutoMineModule autoMineModule = this;
    if (!autoMineModule.canBlockState(vec2)) {
      if (!vec2.equals(this.blockPos)) {
        if (this.value3X3DrillSetting.getValue()) {
          if (this.miningRegion != null) {
            autoMineModule = this;
            boolean enabled2 = this.isEnabled(vec2);
            double doubleValue = enabled2 ? vec3d.x - vec3d2.x : vec3d.z - vec3d2.z;
            return vec3d2.add(
                enabled2 ? Math.copySign(0.499, doubleValue) : 0.0,
                0.0,
                enabled2 ? 0.0 : Math.copySign(0.499, doubleValue));
          }
        }
        return vec3d2;
      }
    }
    return instance
        .world
        .getBlockState(vec2)
        .getOutlineShape(instance.world, vec2)
        .getBoundingBox()
        .getCenter()
        .add(vec2.getX(), vec2.getY(), vec2.getZ());
  }

  private boolean canX(BlockPos blockPos2) {
    if (blockPos2.equals(this.primaryVec)) {
      double y2 = instance.player.getY();
      if (Math.abs(y2 - (this.additionalCountCount - 1)) > 0.12) {
        return false;
      }
    }
    double x2 = instance.player.getX();
    double z2 = instance.player.getZ();
    if (!(Math.abs(x2 - (Math.floor(x2) + 0.5)) > 0.12)
        && !(Math.abs(z2 - (Math.floor(z2) + 0.5)) > 0.12)) {
      if (this.value3X3DrillSetting.getValue()) {
        if (!blockPos2.equals(this.blockPos)) {
          if (Math.abs(
                  this.isEnabled(blockPos2)
                      ? z2 - blockPos2.getZ() - 0.5
                      : x2 - blockPos2.getX() - 0.5)
              > 0.12) {
            return false;
          }
        }
      }
      return instance.player.isOnGround()
          && instance.player.getVelocity().horizontalLengthSquared() < 4.0E-4;
    } else {
      return false;
    }
  }

  private boolean canBlockPos(BlockHitResult blockHitResult) {
    BlockPos blockPos2 = blockHitResult.getBlockPos();
    Direction side = blockHitResult.getSide();
    AutoMineModule autoMineModule = this;
    BlockPos blockPos4 = blockPos2;
    if (autoMineModule.canX(blockPos4, side)) {
      BlockPos blockPos5 = blockHitResult.getBlockPos();
      autoMineModule = this;
      if (autoMineModule.canX(blockPos5)) {
        blockPos2 = blockHitResult.getBlockPos();
        Vec3d eyePos = instance.player.getEyePos();
        autoMineModule = this;
        Vec3d vec3d = this.copySign(blockPos2, eyePos).subtract(instance.player.getEyePos());
        float floatValue = (float) (Math.toDegrees(Math.atan2(vec3d.z, vec3d.x)) - 90.0);
        float floatValue2 =
            (float) (-Math.toDegrees(Math.atan2(vec3d.y, Math.hypot(vec3d.x, vec3d.z))));
        return Math.abs(MathHelper.wrapDegrees(floatValue - instance.player.getYaw())) < 0.5F
            && Math.abs(floatValue2 - instance.player.getPitch()) < 0.5F;
      }
    }
    return false;
  }

  private boolean canEyePos(BlockPos vec2) {
    ClientWorld world = instance.world;
    Vec3d vec3d;
    Vec3d start = vec3d = instance.player.getEyePos();
    BlockHitResult blockHitResult =
        world.raycast(
            new RaycastContext(
                start,
                this.copySign(vec2, vec3d),
                ShapeType.OUTLINE,
                FluidHandling.NONE,
                instance.player));
    return blockHitResult.getType() == Type.BLOCK && blockHitResult.getBlockPos().equals(vec2);
  }

  public AutoMineModule() {
    super("Auto Mine", FeatureCategory.MISC);
    this.y = Double.NaN;
    this.debugSetting = new SettingValue<>("Debug", true);
    this.regions = new ArrayList<>();
    this.blockPoss = new HashSet<>();
    this.blockPossSet = new HashSet<>();
    this.miningTargets = new ConcurrentLinkedQueue<>();
    this.blockPossByInteger = new TreeMap<>();
    this.denaryCount = Integer.MIN_VALUE;
    this.pearlSupportTask = new PearlSupportTask();
    this.landingTargetY = Integer.MIN_VALUE;
    this.blockPossByIntegerMap = new HashMap<>();
    this.addSetting(this.rangeSetting);
    this.addSetting(this.delaySetting);
    this.addSetting(this.topDownSetting);
    this.addSetting(this.value3X3DrillSetting);
    this.addSetting(this.autoWalkSetting);
    this.addSetting(this.debugSetting);
    this.addSetting(this.pearlReturnSetting);
    this.addSetting(this.stabilizeGravelSetting);
  }

  @Override
  public void onEnable() {
    AutoFlyModule.isEnabledForAutoFlyModule();
    Object value = null;
    this.vec = (BlockPos) value;
    Object value2 = null;
    this.secondaryBlockPos = (BlockPos) value2;
    this.jumpCooldownTicks = 0;
    this.landingTargetY = Integer.MIN_VALUE;
    Object value3 = null;
    this.secondaryVec = (BlockPos) value3;
    Object value4 = null;
    this.primaryBlockPos = (BlockPos) value4;
    Object value5 = null;
    this.primaryVec = (BlockPos) value5;
    Object value6 = null;
    this.pos = (BlockPos) value6;
    this.denaryCount = Integer.MIN_VALUE;
    this.pearlSupportTask.resetPrimaryAmount();
    this.pearlSupportController.setPressedForPearlSupportTask();
    this.primaryCount = 0;
    this.count = 0;
    this.y = Double.NaN;
    this.enabled = false;
    this.primaryEnabled = false;
    this.blockPossByInteger.clear();
    this.miningDelayTicks = 0;
    Object value7 = null;
    this.tertiaryVec = (BlockPos) value7;
    this.miningAttempts = 0;
    this.totalBlocksMined = 0;
    this.stationaryTicks = 0;
    this.regions.clear();
    this.object = instance.world;
    this.blockPoss.clear();
    this.blockPossSet.clear();
    this.miningTargets.clear();
    this.nonaryCount = 0;
    if (instance.player != null && instance.world != null) {
      this.getMethod();
    }
  }

  @Override
  public void onDisable() {
    this.pearlSupportController.setPressedForPearlSupportTask();
    this.setPressedForAttackKey();
    this.blockPossByInteger.clear();
    this.primaryEnabled = false;
    this.enabled = false;
    Object value = null;
    this.tertiaryVec = (BlockPos) value;
    this.regions.clear();
    this.blockPoss.clear();
    this.blockPossSet.clear();
    this.miningTargets.clear();
    this.nonaryCount = 0;
    String text = "§7Mined " + this.totalBlocksMined + " blocks total";
    this.sendMessage(text);
  }

  private void sendMessage(String text) {
    if (instance.player != null) {
      instance.player.sendMessage(Text.literal("§6[AM]§f " + text), false);
    }
  }

  private void sendMessageForDebugSetting(String text) {
    if (this.debugSetting.getValue() && instance.player != null) {
      instance.player.sendMessage(Text.literal("§7[AM] " + text), true);
    }
  }

  @Override
  public void onTick() {
    if (this.isEnabled()) {
      if (this.jumpCooldownTicks > 0) {
        this.jumpCooldownTicks--;
      }
      if (instance.player != null
          && instance.world != null
          && instance.interactionManager != null
          && instance.currentScreen == null) {
        if (this.object != instance.world) {
          this.pearlSupportController.setPressedForPearlSupportTask();
          this.y = Double.NaN;
          this.landingTargetY = Integer.MIN_VALUE;
          this.setPressedForAttackKey();
          this.object = instance.world;
          this.enabled = false;
          this.primaryEnabled = false;
          this.regions.clear();
          this.blockPossByInteger.clear();
        }
        if (!this.enabled) {
          this.setPressedForAttackKey();
          this.getMethod();
        } else if (!this.primaryEnabled) {
          this.cacheNextLayer();
        } else {
          AutoMineModule.MiningTarget miningTarget;
          while ((miningTarget = this.miningTargets.poll()) != null) {
            this.pearlSupportController.isAir(miningTarget.pos(), miningTarget.state());
            if (this.blockPossSet.contains(miningTarget.pos())
                && (miningTarget.state().isAir()
                    || miningTarget.state().getBlock() instanceof FluidBlock)) {
              if (this.blockPoss.add(miningTarget.pos())) {
                this.totalBlocksMined++;
              }
              this.blockPossSet.remove(miningTarget.pos());
              if (miningTarget.pos().equals(this.tertiaryVec)) {
                this.tertiaryVec = null;
                this.nonaryCount = 0;
                this.miningDelayTicks = Math.max(1, Math.round(this.delaySetting.getValue()));
              }
            }
          }
          if (this.tertiaryVec != null && instance.world.getBlockState(this.tertiaryVec).isAir()) {
            instance.options.attackKey.setPressed(false);
            this.setPressed();
            if (++this.nonaryCount > 100) {
              this.sendMessage("Server did not confirm mining. Auto Mine stopped.");
              this.updateEnabled(false);
            }
          } else if (this.miningDelayTicks > 0) {
            this.setPressedForAttackKey();
            this.miningDelayTicks--;
          } else if (this.pearlSupportController.isSecondaryEnabled()) {
            String string = this.pearlSupportController.getString();
            this.sendMessageForDebugSetting(string);
            this.pearlSupportController.setPressedForPearlSupportTask();
            this.setPressedForAttackKey();
            this.miningDelayTicks = 20;
          } else if (this.pearlSupportController.canPressed()) {
            this.setPressedForAttackKey();
          } else {
            ClientWorld world = instance.world;
            ClientPlayerEntity player = instance.player;
            Box box = instance.player.getBoundingBox().expand(8.0);
            var otherEntities =
                world.getOtherEntities(
                    player,
                    box,
                    entity -> {
                      if (entity instanceof FallingBlockEntity) {
                        BlockPos blockPos2 = entity.getBlockPos();
                        AutoMineModule autoMineModule2 = this;
                        BlockPos blockPos4 = blockPos2;
                        if (autoMineModule2.isInBounds(blockPos4)) {
                          AutoMineModule autoMineModule3 = this;
                          if (autoMineModule3.tertiaryVec != null) {
                            AutoMineModule autoMineModule4 = this;
                            if (entity.squaredDistanceTo(
                                    Vec3d.ofCenter(autoMineModule4.tertiaryVec))
                                < 9.0) {
                              return true;
                            }
                          }
                        }
                      }
                      return false;
                    });
            if (!otherEntities.isEmpty()) {
              this.setPressedForAttackKey();
              this.count = 10;
              if (this.stabilizeGravelSetting.getValue()) {
                for (Entity entity2 :
                    (java.lang.Iterable<Entity>) (java.lang.Iterable<?>) otherEntities) {
                  BlockPos pos2 = entity2.getBlockPos().down();
                  if (this.isInBounds(pos2) && this.pearlSupportController.placeSupport(pos2)) {
                    break;
                  }
                }
              }
            } else if (this.count > 0) {
              this.setPressedForAttackKey();
              this.count--;
            } else if (this.pos == null || !this.canX()) {
              double x2 = instance.player.getX();
              double y2 = instance.player.getY();
              double z2 = instance.player.getZ();
              if (Math.abs(x2 - this.x) + Math.abs(y2 - this.yDistance) + Math.abs(z2 - this.z)
                  < 0.05) {
                this.stationaryTicks++;
              } else {
                this.stationaryTicks = 0;
              }
              this.x = x2;
              this.yDistance = y2;
              this.z = z2;
              Vec3d eyePos = instance.player.getEyePos();
              float floatValue =
                  (float)
                      Math.min(
                          this.rangeSetting.getValue().floatValue(),
                          instance.player.getBlockInteractionRange());
              double doubleValue = floatValue * floatValue;
              if (!this.handleFluids(false)) {
                int blockState = this.getBlockState();
                if (blockState == Integer.MAX_VALUE) {
                  this.setPressedForAttackKey();
                  if (this.blockPossByInteger.values().stream()
                      .flatMap(Collection::stream)
                      .anyMatch(pos3 -> !instance.world.isChunkLoaded(pos3))) {
                    this.primaryCount = 0;
                    this.sendMessageForDebugSetting("Waiting for remaining chunks to load");
                  } else if (this.handleFluids(true)) {
                    this.primaryCount = 0;
                  } else {
                    this.blockPossSet.removeIf(
                        pos4 -> {
                          if (!instance.world.getBlockState(pos4).isAir()) {
                            AutoMineModule autoMineModule5 = this;
                            if (!autoMineModule5.canBlockStateForWorld(pos4)) {
                              return true;
                            }
                          }
                          return false;
                        });
                    if (++this.primaryCount >= 40 && this.blockPossSet.isEmpty()) {
                      String text = "§a✓ Done! Mined " + this.totalBlocksMined + " blocks.";
                      this.sendMessage(text);
                      this.updateEnabled(false);
                    }
                  }
                } else {
                  this.primaryCount = 0;
                  var list =
                      this.blockPossByIntegerMap.get(
                          this.miningRegion.computeCountWithCount(blockState));
                  if (list == null) {
                    String text2 = "No layer Y=" + blockState;
                    this.sendMessageForDebugSetting(text2);
                  } else {
                    boolean flag = this.canY(list);
                    if (flag) {
                      this.landingTargetY = Integer.MIN_VALUE;
                      this.secondaryVec = null;
                      this.primaryBlockPos = null;
                      if (instance.player.isOnGround()) {
                        this.y = instance.player.getY();
                      }
                    } else {
                      if (this.canY(blockState)) {
                        return;
                      }
                    }
                    if (Double.isNaN(this.y)) {
                      this.y = instance.player.getY();
                    }
                    boolean flag2 = this.y - instance.player.getY() > 2.0;
                    if (!flag
                        && this.topDownSetting.getValue()
                        && flag2
                        && instance.player.getY() < blockState - 1.0) {
                      this.setPressedForAttackKey();
                      if (!this.pearlReturnSetting.getValue()) {
                        this.sendMessageForDebugSetting("Return to the top layer to continue");
                      } else {
                        if (instance.player.isOnGround()) {
                          var list2 =
                              list.stream()
                                  .filter(
                                      blockPos5 ->
                                          !instance.world.getBlockState(blockPos5).isAir()
                                              && instance
                                                  .world
                                                  .getBlockState(blockPos5.up())
                                                  .isAir()
                                              && instance
                                                  .world
                                                  .getBlockState(blockPos5.up(2))
                                                  .isAir())
                                  .sorted(
                                      Comparator.comparingDouble(
                                          blockPos6 ->
                                              instance.player.squaredDistanceTo(
                                                  Vec3d.ofCenter(
                                                      (net.minecraft.util.math.Vec3i) blockPos6))))
                                  .limit(o)
                                  .toList();
                          if (!this.pearlSupportController.pearlTo(list2)) {
                            String string2 = this.pearlSupportController.getString();
                            this.sendMessage(string2);
                            this.updateEnabled(false);
                          }
                        }
                      }
                    } else {
                      if (instance.player.isOnGround()) {
                        this.y = instance.player.getY();
                      }
                      var stream = list.stream();
                      BlockPos blockPos7 =
                          stream
                              .filter(
                                  blockPos8 -> {
                                    AutoMineModule autoMineModule6 = this;
                                    BlockPos blockPos10 = blockPos8;
                                    if (autoMineModule6.canBlockStateForWorld(blockPos10)) {
                                      AutoMineModule autoMineModule7 = this;
                                      if (!blockPos8.equals(autoMineModule7.primaryVec)) {
                                        return true;
                                      }
                                      int y3 = blockPos8.getY();
                                      AutoMineModule autoMineModule8 = this;
                                      if (y3 == autoMineModule8.denaryCount) {
                                        return true;
                                      }
                                    }
                                    return false;
                                  })
                              .findFirst()
                              .orElse(null);
                      if (blockPos7 != null) {
                        var stream2 = list.stream();
                        List list3 =
                            stream2
                                .filter(
                                    blockPos11 -> {
                                      return this.miningRegion.canComputeCount(
                                          blockPos7.getX(),
                                          blockPos7.getY(),
                                          blockPos7.getZ(),
                                          blockPos11.getX(),
                                          blockPos11.getY(),
                                          blockPos11.getZ());
                                    })
                                .toList();
                        Stream<BlockPos> stream3 = list3.stream();
                        Stream<BlockPos> stream4 = stream3.filter(this::canBlockState);
                        BlockPos tertiaryVec2 =
                            stream4
                                .filter(
                                    blockPos12 -> {
                                      if (eyePos.squaredDistanceTo(
                                              Vec3d.ofCenter(
                                                  (net.minecraft.util.math.Vec3i) blockPos12))
                                          <= doubleValue) {
                                        AutoMineModule autoMineModule10 = this;
                                        BlockPos vec2 = blockPos12;
                                        if (autoMineModule10.canEyePos(vec2)) {
                                          return true;
                                        }
                                      }
                                      return false;
                                    })
                                .findFirst()
                                .orElse(null);
                        if (tertiaryVec2 != null && instance.player.isOnGround()) {
                          if (!tertiaryVec2.equals(this.tertiaryVec)) {
                            this.miningAttempts = 0;
                            instance.interactionManager.cancelBlockBreaking();
                          }
                          this.tertiaryVec = tertiaryVec2;
                          this.setPressed();
                          this.canBlockStateForPlayer(tertiaryVec2);
                        } else {
                          this.vec = null;
                          this.vecBlockPos = null;
                          this.blockPos = null;
                          BlockPos pos5 = null;
                          if (this.value3X3DrillSetting.getValue() && !flag) {
                            pos5 =
                                new BlockPos(
                                    this.miningRegion.computeCountAndFloorDiv(
                                        blockPos7.getX(), blockPos7.getZ()),
                                    this.miningRegion.floorDiv(blockPos7.getY()),
                                    this.miningRegion.quaternaryComputeCount(
                                        blockPos7.getX(), blockPos7.getZ()));
                            if (this.miningRegion.secondaryComputeCount(
                                        blockPos7.getX(), blockPos7.getZ())
                                    > 0
                                && this.miningRegion.computeCount(
                                        blockPos7.getX(), blockPos7.getZ())
                                    < 3) {
                              int intValue =
                                  this.miningRegion.secondaryComputeCount(
                                      blockPos7.getX(), blockPos7.getZ());
                              var stream5 = list.stream();
                              Stream<BlockPos> stream6 =
                                  stream5.filter(
                                      blockPos14 -> {
                                        AutoMineModule autoMineModule11 = this;
                                        if (autoMineModule11.miningRegion.secondaryComputeCount(
                                                blockPos14.getX(), blockPos14.getZ())
                                            == intValue) {
                                          AutoMineModule autoMineModule12 = this;
                                          if (autoMineModule12.miningRegion.computeCount(
                                                  blockPos14.getX(), blockPos14.getZ())
                                              < 3) {
                                            AutoMineModule autoMineModule14 = this;
                                            BlockPos blockPos16 = blockPos14;
                                            if (autoMineModule14.canBlockStateForWorld(
                                                blockPos16)) {
                                              return true;
                                            }
                                          }
                                        }
                                        return false;
                                      });
                              BlockPos blockPos17 =
                                  stream6
                                      .min(
                                          Comparator.<BlockPos>comparingInt(
                                              blockPos18 -> {
                                                return this.miningRegion.tertiaryComputeCount(
                                                    blockPos18.getX(), blockPos18.getZ());
                                              }))
                                      .orElse(blockPos7);
                              this.vec =
                                  new BlockPos(
                                      this.miningRegion.computeCountAndComputeCountWithCountCount(
                                          blockPos17.getX(), blockPos17.getZ()),
                                      this.miningRegion.floorDiv(blockPos17.getY()),
                                      this.miningRegion.computeCountForMiningRegion(
                                          blockPos17.getX(), blockPos17.getZ()));
                              pos5 = this.vec;
                            }
                            Direction direction =
                                this.isEnabled(pos5) ? Direction.EAST : Direction.SOUTH;
                            BlockPos blockPos20 = pos5;
                            if (!this.canX(blockPos20, direction)) {
                              this.vec = null;
                              this.vecBlockPos = this.isEnabled(blockPos7, pos5);
                              if (this.vecBlockPos != null) {
                                pos5 = this.vecBlockPos;
                              } else {
                                this.blockPos = blockPos7;
                                pos5 = blockPos7;
                              }
                            }
                            list3 = List.of(pos5);
                            if (instance.world.getBlockState(pos5).isAir()
                                && eyePos.squaredDistanceTo(Vec3d.ofCenter(pos5)) <= doubleValue) {
                              this.setPressedForAttackKey();
                              this.tertiaryVec = null;
                              this.nonaryCount = 0;
                              if (this.pearlSupportController.placeSupport(pos5)) {
                                return;
                              }
                              this.sendMessageForDebugSetting(
                                  "Cannot place centre from here; approaching the front of the"
                                      + " 3x3");
                            }
                          }
                          if (flag && this.value3X3DrillSetting.getValue()) {
                            if (this.denaryCount != blockState) {
                              this.denaryCount = blockState;
                              this.additionalCountCount = MiningRegion.computeCount(blockState);
                            }
                            this.primaryVec =
                                new BlockPos(
                                    this.miningRegion.computeCountAndFloorDiv(
                                        blockPos7.getX(), blockPos7.getZ()),
                                    this.additionalCountCount,
                                    this.miningRegion.quaternaryComputeCount(
                                        blockPos7.getX(), blockPos7.getZ()));
                            if (this.miningRegion.secondaryComputeCount(
                                        blockPos7.getX(), blockPos7.getZ())
                                    > 0
                                && this.miningRegion.computeCount(
                                        blockPos7.getX(), blockPos7.getZ())
                                    < 3) {
                              int intValue2 =
                                  this.miningRegion.secondaryComputeCount(
                                      blockPos7.getX(), blockPos7.getZ());
                              var stream7 = list.stream();
                              Stream<BlockPos> stream8 =
                                  stream7.filter(
                                      blockPos22 -> {
                                        int y4 = blockPos22.getY();
                                        AutoMineModule autoMineModule16 = this;
                                        if (y4 == autoMineModule16.denaryCount) {
                                          AutoMineModule autoMineModule17 = this;
                                          if (autoMineModule17.miningRegion.secondaryComputeCount(
                                                  blockPos22.getX(), blockPos22.getZ())
                                              == intValue2) {
                                            AutoMineModule autoMineModule18 = this;
                                            if (autoMineModule18.miningRegion.computeCount(
                                                    blockPos22.getX(), blockPos22.getZ())
                                                < 3) {
                                              AutoMineModule autoMineModule19 = this;
                                              BlockPos blockPos24 = blockPos22;
                                              if (autoMineModule19.canBlockStateForWorld(
                                                  blockPos24)) {
                                                return true;
                                              }
                                            }
                                          }
                                        }
                                        return false;
                                      });
                              BlockPos blockPos25 =
                                  stream8
                                      .min(
                                          Comparator.<BlockPos>comparingInt(
                                              blockPos26 -> {
                                                return this.miningRegion.tertiaryComputeCount(
                                                    blockPos26.getX(), blockPos26.getZ());
                                              }))
                                      .orElse(blockPos7);
                              this.primaryVec =
                                  new BlockPos(
                                      this.miningRegion.computeCountAndComputeCountWithCountCount(
                                          blockPos25.getX(), blockPos25.getZ()),
                                      this.additionalCountCount,
                                      this.miningRegion.computeCountForMiningRegion(
                                          blockPos25.getX(), blockPos25.getZ()));
                              this.vec = this.primaryVec;
                            }
                            pos5 = this.primaryVec;
                            BlockPos primaryVec2 = this.primaryVec;
                            BlockPos primaryVec3 = this.primaryVec;
                            Direction direction2 =
                                this.isEnabled(primaryVec3) ? Direction.EAST : Direction.SOUTH;
                            if (!this.canX(primaryVec2, direction2)) {
                              this.setPressedForAttackKey();
                              this.sendMessageForDebugSetting(
                                  "Cannot fit the raised 3x3 without touching blocks outside the"
                                      + " area");
                              return;
                            }
                            list3 = List.of(this.primaryVec);
                            if (this.pearlSupportController.canBlockState(this.primaryVec)) {
                              this.setPressedForAttackKey();
                              this.tertiaryVec = null;
                              if (this.pearlSupportController.placeSupport(this.primaryVec)) {
                                return;
                              }
                            }
                          }
                          BlockPos tertiaryVec3 = null;
                          for (BlockPos blockPos27 :
                              (java.lang.Iterable<BlockPos>) (java.lang.Iterable<?>) list3) {
                            if (this.canBlockStateForWorld(blockPos27)
                                && eyePos.squaredDistanceTo(Vec3d.ofCenter(blockPos27))
                                    <= doubleValue) {
                              if (this.canEyePos(blockPos27)) {
                                if (this.getInventory(blockPos27) >= 0) {
                                  tertiaryVec3 = blockPos27;
                                  break;
                                }
                              }
                            }
                          }
                          if (tertiaryVec3 != null) {
                            BlockPos blockPos28 = tertiaryVec3;
                            if (this.canX(blockPos28)) {
                              if (!tertiaryVec3.equals(this.tertiaryVec)) {
                                this.miningAttempts = 0;
                                instance.interactionManager.cancelBlockBreaking();
                              }
                              this.tertiaryVec = tertiaryVec3;
                              this.setPressed();
                              this.canBlockStateForPlayer(tertiaryVec3);
                              return;
                            }
                          }
                          this.tertiaryVec = null;
                          instance.options.attackKey.setPressed(false);
                          instance.interactionManager.cancelBlockBreaking();
                          if (!this.autoWalkSetting.getValue()) {
                            this.setPressed();
                          } else {
                            BlockPos blockPos29 = pos5;
                            double doubleValue2 =
                                pos5 == null
                                    ? Double.MAX_VALUE
                                    : eyePos.squaredDistanceTo(Vec3d.ofCenter(pos5));
                            for (BlockPos pos6 :
                                (java.lang.Iterable<BlockPos>) (java.lang.Iterable<?>) list3) {
                              BlockState blockState2 = instance.world.getBlockState(pos6);
                              if (!blockState2.isAir()
                                  && !(blockState2.getHardness(instance.world, pos6) < 0.0F)
                                  && blockState2.getFluidState().isEmpty()) {
                                double doubleValue3 =
                                    eyePos.squaredDistanceTo(Vec3d.ofCenter(pos6));
                                if (doubleValue3 < doubleValue2) {
                                  doubleValue2 = doubleValue3;
                                  blockPos29 = pos6;
                                }
                              }
                            }
                            if (blockPos29 == null) {
                              this.count = 10;
                              String text3 = "§aLayer Y=" + blockState + " cleared!";
                              this.sendMessageForDebugSetting(text3);
                            } else {
                              BlockPos blockPos30 =
                                  new BlockPos(
                                      this.value3X3DrillSetting.getValue()
                                          ? this.miningRegion.floorDivWithCountCount(
                                              blockPos29.getX(), blockPos29.getZ())
                                          : this.miningRegion.computeCountAndFloorDiv(
                                              blockPos29.getX(), blockPos29.getZ()),
                                      instance.player.getBlockPos().getY(),
                                      this.value3X3DrillSetting.getValue()
                                          ? this.miningRegion.floorDivAndComputeCount(
                                              blockPos29.getX(), blockPos29.getZ())
                                          : this.miningRegion.quaternaryComputeCount(
                                              blockPos29.getX(), blockPos29.getZ()));
                              if (blockPos29.equals(this.vec)) {
                                MiningRegion miningRegion2 = this.miningRegion;
                                int x3 = blockPos29.getX();
                                blockPos29.getZ();
                                int countForMiningRegion =
                                    miningRegion2.computeCountForMiningRegion(x3);
                                x3 = instance.player.getBlockPos().getY();
                                MiningRegion miningRegion3 = this.miningRegion;
                                blockPos29.getX();
                                int z3 = blockPos29.getZ();
                                blockPos30 =
                                    new BlockPos(
                                        countForMiningRegion,
                                        x3,
                                        miningRegion3.primaryComputeCount(z3));
                              }
                              if (blockPos29.equals(this.primaryVec)) {
                                blockPos30 =
                                    new BlockPos(
                                        blockPos30.getX(),
                                        this.additionalCountCount - 1,
                                        blockPos30.getZ());
                              }
                              BlockPos y5 = this.getY(blockPos29, blockPos30);
                              if (y5 == null) {
                                if (flag && this.value3X3DrillSetting.getValue()) {
                                  BlockPos blockPos32 = blockPos30;
                                  if (this.canXForPlayer(blockPos32)) {
                                    return;
                                  }
                                }
                                this.setPressed();
                                this.sendMessageForDebugSetting(
                                    "No clear standing position for the 3x3 centre");
                              } else {
                                Box box2 =
                                    instance
                                        .player
                                        .getBoundingBox()
                                        .offset(
                                            y5.getX() + 0.5 - instance.player.getX(),
                                            y5.getY() - instance.player.getY(),
                                            y5.getZ() + 0.5 - instance.player.getZ());
                                if (instance.world.isSpaceEmpty(
                                    instance.player, box2.offset(0.0, -0.15, 0.0))) {
                                  this.getX(y5);
                                } else {
                                  this.getYForPlayer(y5, blockPos29);
                                }
                              }
                            }
                          }
                        }
                      }
                    }
                  }
                }
              }
            }
          }
        }
      } else {
        this.setPressedForAttackKey();
        this.pearlSupportController.setPressed();
      }
    }
  }

  private boolean canY(List list) {
    Integer intValue = null;
    for (BlockPos blockPos2 : (java.lang.Iterable<BlockPos>) (java.lang.Iterable<?>) list) {
      if (this.canBlockStateForWorld(blockPos2)) {
        if (blockPos2.equals(this.primaryVec)) {
          int y2 = blockPos2.getY();
          if (y2 != this.denaryCount) {
            continue;
          }
        }
        if (intValue == null) {
          intValue = blockPos2.getY();
        } else if (intValue != blockPos2.getY()) {
          return false;
        }
      }
    }
    return intValue != null;
  }

  private boolean handleFluids(boolean flag) {
    ArrayList arrayList = new ArrayList();
    if (flag) {
      for (List list : this.blockPossByInteger.values()) {
        for (BlockPos pos2 : (java.lang.Iterable<BlockPos>) (java.lang.Iterable<?>) list) {
          if (instance.world.getBlockState(pos2).getBlock() instanceof FluidBlock) {
            arrayList.add(pos2);
          }
        }
      }
    } else {
      BlockPos blockPos2 = instance.player.getBlockPos();
      for (BlockPos pos3 : BlockPos.iterate(blockPos2.add(-4, -2, -4), blockPos2.add(4, 3, 4))) {
        if (this.isInBounds(pos3)
            && instance.world.getBlockState(pos3).getBlock() instanceof FluidBlock) {
          arrayList.add(pos3.toImmutable());
        }
      }
    }
    if (arrayList.isEmpty()) {
      return false;
    }
    arrayList.sort(
        Comparator.comparingDouble(
            value ->
                instance
                    .player
                    .getEyePos()
                    .squaredDistanceTo(Vec3d.ofCenter((net.minecraft.util.math.Vec3i) value))));
    if (this.pearlSupportController.canInventory()) {
      for (BlockPos vec2 : (java.lang.Iterable<BlockPos>) (java.lang.Iterable<?>) arrayList) {
        if (instance.player.getEyePos().squaredDistanceTo(Vec3d.ofCenter(vec2)) > 25.0) {
          break;
        }
        if (this.pearlSupportController.placeSupport(vec2)) {
          this.setPressedForAttackKey();
          Object value2 = null;
          this.tertiaryVec = (BlockPos) value2;
          return true;
        }
      }
    }
    if (!flag) {
      return false;
    }
    AutoMineModule autoMineModule = this;
    this.sendMessageForDebugSetting("Fluids remain in the area; clearing is not finished");
    if (this.pearlSupportController.canInventory()) {
      if (this.autoWalkSetting.getValue()) {
        BlockPos vec3 = (BlockPos) arrayList.getFirst();
        BlockPos blockPos3 = instance.player.getBlockPos();
        autoMineModule = this;
        BlockPos blockPos4 = vec3;
        BlockPos y2 = this.getY(vec3, blockPos3);
        if (y2 != null) {
          autoMineModule = this;
          blockPos4 = y2;
          this.getYForPlayer(y2, vec3);
        }
      }
    }
    return true;
  }

  private boolean canY(int intValue) {
    if (!this.topDownSetting.getValue()) {
      return false;
    }
    if (this.landingTargetY == Integer.MIN_VALUE) {
      if (instance.player.getY() < intValue + 0.75) {
        return false;
      }
      this.landingTargetY = this.miningRegion.max(intValue);
      int intValue2 = this.miningRegion.max();
      this.secondaryVec = new BlockPos(intValue2, (intValue + 1), this.miningRegion.maxAndMin());
    }
    this.setPressed();
    double x2 = instance.player.getX();
    if (!(Math.abs(x2 - this.secondaryVec.getX() - 0.5) > 0.12)) {
      x2 = instance.player.getZ();
      if (!(Math.abs(x2 - this.secondaryVec.getZ() - 0.5) > 0.12)) {
        x2 = instance.player.getY();
        if (x2 <= this.landingTargetY + 0.1 && instance.player.isOnGround()) {
          this.landingTargetY = Integer.MIN_VALUE;
          Object value = null;
          this.secondaryVec = (BlockPos) value;
          Object value2 = null;
          this.primaryBlockPos = (BlockPos) value2;
          this.y = instance.player.getY();
          Object value3 = null;
          this.tertiaryVec = (BlockPos) value3;
          Object value4 = null;
          this.blockPos = (BlockPos) value4;
          return false;
        }
        if (!instance.player.isOnGround()) {
          instance.options.attackKey.setPressed(false);
          return true;
        }
        BlockPos blockPos2 = instance.player.getBlockPos().down();
        int x3 = blockPos2.getX();
        BlockPos pos2 = new BlockPos(x3, this.landingTargetY - 1, blockPos2.getZ());
        BlockState blockState = instance.world.getBlockState(pos2);
        if (!blockState.isAir()
            && blockState.getFluidState().isEmpty()
            && blockState.isFullCube(instance.world, pos2)) {
          int y3 = blockPos2.getY();
          if (y3 < this.landingTargetY) {
            this.setPressedForAttackKey();
            return true;
          }
          int x4 = this.secondaryVec.getX();
          int y4 = blockPos2.getY();
          this.primaryBlockPos = new BlockPos(x4, y4, this.secondaryVec.getZ());
          Object value5 = null;
          this.blockPos = (BlockPos) value5;
          Object value6 = null;
          this.vec = (BlockPos) value6;
          Object value7 = null;
          this.vecBlockPos = (BlockPos) value7;
          Direction UP = Direction.UP;
          BlockPos primaryBlockPos3 = this.primaryBlockPos;
          if (!this.canX(primaryBlockPos3, UP)) {
            this.setPressedForAttackKey();
            this.sendMessageForDebugSetting(
                "The corner entry needs a complete 3x3 inside the area");
            return true;
          }
          BlockPos primaryBlockPos4 = this.primaryBlockPos;
          if (!this.canBlockStateForWorld(primaryBlockPos4)) {
            this.setPressedForAttackKey();
            this.sendMessageForDebugSetting("Waiting for the centre of the corner entry");
            return true;
          }
          if (!this.primaryBlockPos.equals(this.tertiaryVec)) {
            this.miningAttempts = 0;
            instance.interactionManager.cancelBlockBreaking();
          }
          this.tertiaryVec = this.primaryBlockPos;
          BlockPos primaryBlockPos6 = this.primaryBlockPos;
          this.canBlockStateForPlayer(primaryBlockPos6);
          return true;
        }
        this.setPressedForAttackKey();
        if (blockState.isAir()) {
          if (this.pearlSupportController.canInventory()) {
            if (this.pearlSupportController.placeSupport(pos2)) {
              return true;
            }
          }
        }
        this.sendMessageForDebugSetting("Need a supported landing for the next layer");
        return true;
      }
    }
    Object value8 = null;
    this.tertiaryVec = (BlockPos) value8;
    Object value9 = null;
    this.blockPos = (BlockPos) value9;
    instance.options.attackKey.setPressed(false);
    if (instance.interactionManager.isBreakingBlock()) {
      instance.interactionManager.cancelBlockBreaking();
    }
    if (!this.autoWalkSetting.getValue()) {
      this.sendMessageForDebugSetting("Move to the layer entry corner");
      return true;
    }
    BlockPos secondaryVec3 = this.secondaryVec;
    BlockPos secondaryVec4 = this.secondaryVec;
    BlockPos y5 = this.getY(secondaryVec4, secondaryVec3, true);
    if (y5 == null) {
      this.sendMessageForDebugSetting("Finding a route to the entry corner");
      return true;
    }
    Box box =
        instance
            .player
            .getBoundingBox()
            .offset(
                y5.getX() + 0.5 - instance.player.getX(),
                y5.getY() - instance.player.getY(),
                y5.getZ() + 0.5 - instance.player.getZ());
    if (instance.world.isSpaceEmpty(instance.player, box.offset(0.0, -0.15, 0.0))) {
      this.getX(y5);
    } else {
      BlockPos secondaryVec5 = this.secondaryVec;
      this.getYForPlayer(y5, secondaryVec5);
    }
    return true;
  }

  private void canBlockStateForPlayer(BlockPos vec2) {
    int intValue;
    int intValue2;
    this.miningAttempts = (this.miningAttempts + 1);
    Vec3d eyePos = instance.player.getEyePos();
    AutoMineModule autoMineModule = this;
    Vec3d vec3d = this.copySign(vec2, eyePos);
    autoMineModule = this;
    if (autoMineModule.canSendMessage(vec2)) {
      double doubleValue = vec3d.x - eyePos.x;
      double doubleValue2 = vec3d.y - eyePos.y;
      double doubleValue3 = vec3d.z - eyePos.z;
      double doubleValue4 = Math.sqrt(doubleValue * doubleValue + doubleValue3 * doubleValue3);
      float floatValue = (float) (Math.toDegrees(Math.atan2(doubleValue3, doubleValue)) - 90.0);
      float floatValue2 = (float) (-Math.toDegrees(Math.atan2(doubleValue2, doubleValue4)));
      float floatValue3 = MathHelper.wrapDegrees(floatValue - instance.player.getYaw());
      float floatValue4 = MathHelper.wrapDegrees(floatValue2 - instance.player.getPitch());
      autoMineModule = this;
      this.getYaw(floatValue, floatValue2);
      boolean flag = Math.abs(floatValue3) < 0.5F && Math.abs(floatValue4) < 0.5F;
      if (flag) {
        boolean pressed;
        HitResult hitResult =
            instance.player.raycast(
                Math.min(
                    this.rangeSetting.getValue().floatValue(),
                    instance.player.getBlockInteractionRange()),
                1.0F,
                false);
        pressed =
            hitResult instanceof BlockHitResult blockHitResult
                && hitResult.getType() == Type.BLOCK
                && this.canMainHandStack(blockHitResult);
        label67:
        if (pressed) {
          if (this.value3X3DrillSetting.getValue()) {
            autoMineModule = this;
            if (!autoMineModule.canBlockState(vec2)) {
              if (!vec2.equals(this.blockPos)) {
                int index = -1;
                while (true) {
                  if (index > 1) {
                    break label67;
                  }
                  for (int index2 = -1; index2 <= 1; index2++) {
                    BlockPos blockPos2;
                    if (vec2.equals(this.primaryBlockPos)) {
                      blockPos2 = vec2.add(index, 0, index2);
                    } else {
                      int intValue3 = this.isEnabled(vec2) ? 0 : index;
                      blockPos2 = vec2.add(intValue3, index2, this.isEnabled(vec2) ? index : 0);
                    }
                    BlockPos pos2 = blockPos2;
                    if (!instance.world.getBlockState(pos2).isAir()) {
                      this.blockPossSet.add(pos2);
                    }
                  }
                  index++;
                }
              }
            }
          }
          this.blockPossSet.add(vec2);
        }
        instance.options.attackKey.setPressed(pressed);
      } else {
        instance.options.attackKey.setPressed(false);
      }
      label62:
      {
        intValue = this.miningAttempts;
        if (!vec2.equals(this.blockPos)) {
          if (!this.canBlockState(vec2)) {
            intValue2 = 100;
            break label62;
          }
        }
        intValue2 = 600;
      }
      if (intValue > intValue2) {
        this.miningAttempts = 0;
        Object value = null;
        this.tertiaryVec = (BlockPos) value;
        this.setPressedForAttackKey();
        String text = "§cRetry " + vec2.toShortString();
        autoMineModule = this;
        this.sendMessageForDebugSetting(text);
      }
    }
  }

  private boolean canSendMessage(BlockPos blockPos2) {
    AutoMineModule autoMineModule = this;
    int inventory = this.getInventory(blockPos2);
    if (inventory < 0) {
      this.setPressedForAttackKey();
      String text =
          this.value3X3DrillSetting.getValue()
              ? "Need drill and a reachable 3x3 centre"
              : "Need a normal pickaxe";
      autoMineModule = this;
      this.sendMessageForDebugSetting(text);
      return false;
    } else {
      instance.player.getInventory().setSelectedSlot(inventory);
      return true;
    }
  }

  private int getInventory(BlockPos blockPos2) {
    boolean flag;
    AutoMineModule autoMineModule = this;
    if (!autoMineModule.canBlockState(blockPos2)) {
      if (!blockPos2.equals(this.blockPos)) {
        label81:
        {
          ClientWorld world = instance.world;
          Vec3d vec3d;
          Vec3d start = vec3d = instance.player.getEyePos();
          BlockHitResult blockHitResult =
              world.raycast(
                  new RaycastContext(
                      start,
                      this.copySign(blockPos2, vec3d),
                      ShapeType.OUTLINE,
                      FluidHandling.NONE,
                      instance.player));
          if (blockHitResult.getType() == Type.BLOCK
              && blockHitResult.getBlockPos().equals(blockPos2)) {
            Direction side = blockHitResult.getSide();
            autoMineModule = this;
            if (autoMineModule.canX(blockPos2, side)) {
              flag = true;
              break label81;
            }
          }
          flag = false;
        }
        boolean flag2 = flag;
        int intValue = -1;
        float floatValue = -1.0F;
        for (int index = 0; index < 9; index++) {
          ItemStack stack = instance.player.getInventory().getStack(index);
          if (!stack.isEmpty()) {
            String path = Registries.ITEM.getId(stack.getItem()).getPath();
            autoMineModule = this;
            boolean flag3 = this.canItem(stack);
            if (flag3 && flag2) {
              return index;
            }
            if (!this.value3X3DrillSetting.getValue() && !flag3 && path.contains("pickaxe")) {
              float miningSpeedMultiplier =
                  stack.getMiningSpeedMultiplier(instance.world.getBlockState(blockPos2));
              if (miningSpeedMultiplier > floatValue) {
                floatValue = miningSpeedMultiplier;
                intValue = index;
              }
            }
          }
        }
        if (this.value3X3DrillSetting.getValue() && flag2) {
          int selectedSlot = instance.player.getInventory().getSelectedSlot();
          ItemStack stack2 = instance.player.getInventory().getStack(selectedSlot);
          ItemStack itemStack = stack2;
          autoMineModule = this;
          if (autoMineModule.canItemWithItemStack(itemStack)) {
            return selectedSlot;
          }
          for (int index2 = 0; index2 < 9; index2++) {
            stack2 = instance.player.getInventory().getStack(index2);
            ItemStack itemStack2 = stack2;
            autoMineModule = this;
            if (autoMineModule.canItemWithItemStack(itemStack2)) {
              return index2;
            }
          }
        }
        return intValue;
      }
    }
    int intValue2 = -1;
    float floatValue2 = -1.0F;
    for (int index3 = 0; index3 < 9; index3++) {
      ItemStack stack3 = instance.player.getInventory().getStack(index3);
      autoMineModule = this;
      if (autoMineModule.canItemForITEM(stack3)) {
        float miningSpeedMultiplier2 =
            stack3.getMiningSpeedMultiplier(instance.world.getBlockState(blockPos2));
        if (miningSpeedMultiplier2 > floatValue2) {
          intValue2 = index3;
          floatValue2 = miningSpeedMultiplier2;
        }
      }
    }
    return intValue2;
  }

  private BlockPos getY(BlockPos vec2, BlockPos blockPos2) {
    return this.getY(vec2, blockPos2, false);
  }

  private BlockPos getY(BlockPos vec2, BlockPos vec3, boolean flag) {
    boolean flag2 = vec2.equals(this.primaryVec) && !flag;
    if (!flag2) {
      if (this.secondaryBlockPos != null && !instance.player.isOnGround()) {
        if (this.jumpCooldownTicks > 0) {
          return this.secondaryBlockPos;
        }
      }
    }
    Object value = null;
    this.secondaryBlockPos = (BlockPos) value;
    BlockPos blockPos2 = instance.player.getBlockPos();
    ArrayDeque arrayDeque = new ArrayDeque();
    HashMap hashMap = new HashMap();
    arrayDeque.add(blockPos2);
    hashMap.put(blockPos2, blockPos2);
    double y2 = instance.player.getEyePos().y - instance.player.getY();
    double doubleValue =
        Math.min(
            this.rangeSetting.getValue().floatValue(), instance.player.getBlockInteractionRange());
    BlockPos blockPos3 = blockPos2;
    double squaredDistance = blockPos2.getSquaredDistance(vec3);
    double doubleValue2 = squaredDistance;
    boolean flag3 = this.pearlSupportController.canBlockState(vec2);
    while (!arrayDeque.isEmpty()) {
      BlockPos blockPos4 = (BlockPos) arrayDeque.removeFirst();
      double squaredDistance2 = blockPos4.getSquaredDistance(vec3);
      if (squaredDistance2 < doubleValue2) {
        doubleValue2 = squaredDistance2;
        blockPos3 = blockPos4;
      }
      Vec3d vec3d = new Vec3d(blockPos4.getX() + 0.5, blockPos4.getY(), blockPos4.getZ() + 0.5);
      Vec3d start = vec3d.add(0.0, y2, 0.0);
      boolean flag4 = false;
      if (start.squaredDistanceTo(Vec3d.ofCenter(vec2)) <= doubleValue * doubleValue) {
        if (flag3) {
          flag4 = this.pearlSupportController.canBlockState(vec2, start);
        } else {
          boolean flag5;
          label187:
          {
            label186:
            {
              BlockHitResult blockHitResult =
                  instance.world.raycast(
                      new RaycastContext(
                          start,
                          this.copySign(vec2, start),
                          ShapeType.OUTLINE,
                          FluidHandling.NONE,
                          instance.player));
              if (blockHitResult.getType() == Type.BLOCK
                  && blockHitResult.getBlockPos().equals(vec2)) {
                if (!this.value3X3DrillSetting.getValue()) {
                  break label186;
                }
                if (vec2.equals(this.blockPos)) {
                  break label186;
                }
                Direction side = blockHitResult.getSide();
                if (this.canX(vec2, side)) {
                  break label186;
                }
              }
              flag5 = false;
              break label187;
            }
            flag5 = true;
          }
          flag4 = flag5;
        }
      }
      if (flag4 && !flag) {
        if (this.value3X3DrillSetting.getValue() && !flag3) {
          if (!vec2.equals(this.blockPos)) {
            flag4 =
                this.isEnabled(vec2)
                    ? blockPos4.getZ() == vec2.getZ()
                    : blockPos4.getX() == vec2.getX();
          }
        }
      }
      if (flag2) {
        int y3 = blockPos4.getY();
        flag4 &= y3 == this.additionalCountCount - 1;
      }
      if (flag) {
        flag4 = blockPos4.equals(vec3);
      }
      if (flag4) {
        BlockPos blockPos5 = blockPos4;
        while (!((BlockPos) hashMap.get(blockPos5)).equals(blockPos2)
            && !blockPos5.equals(blockPos2)) {
          blockPos5 = (BlockPos) hashMap.get(blockPos5);
        }
        return blockPos5;
      }
      for (Direction direction :
          new Direction[] {Direction.NORTH, Direction.SOUTH, Direction.EAST, Direction.WEST}) {
        for (int distance : flag2 ? new int[] {0, -1, -2} : new int[] {0, 1, -1}) {
          BlockPos blockPos6 = blockPos4.offset(direction).up(distance);
          if (flag2) {
            int y4 = blockPos4.getY();
            int y5 = blockPos6.getY();
            if (!MiningRegion.matchesCount(y4, y5, this.additionalCountCount)) {
              continue;
            }
          }
          if (!hashMap.containsKey(blockPos6)
              && Math.abs(blockPos6.getX() - blockPos2.getX()) <= 24
              && Math.abs(blockPos6.getZ() - blockPos2.getZ()) <= 24
              && Math.abs(blockPos6.getY() - blockPos2.getY()) <= 3) {
            Vec3d vec4 =
                new Vec3d(
                    blockPos6.getX() + 0.5 - instance.player.getX(),
                    blockPos6.getY() - instance.player.getY(),
                    blockPos6.getZ() + 0.5 - instance.player.getZ());
            Box box = instance.player.getBoundingBox().offset(vec4);
            if (instance.world.isSpaceEmpty(instance.player, box)
                && (distance != -2
                    || instance.world.isSpaceEmpty(instance.player, box.offset(0.0, 1.0, 0.0)))) {
              boolean flag6 =
                  !instance.world.isSpaceEmpty(instance.player, box.offset(0.0, -0.15, 0.0));
              if (!flag6) {
                if (distance != 0) {
                  continue;
                }
                BlockPos blockPos7 = blockPos6.down();
                if (!this.bridgeFloor(blockPos7)) {
                  continue;
                }
                if (!this.pearlSupportController.canInventory()) {
                  continue;
                }
              }
              Vec3d vec5 =
                  new Vec3d(
                      blockPos4.getX() + 0.5 - instance.player.getX(),
                      Math.max(blockPos4.getY(), blockPos6.getY()) - instance.player.getY(),
                      blockPos4.getZ() + 0.5 - instance.player.getZ());
              if (instance.world.isSpaceEmpty(
                  instance.player, instance.player.getBoundingBox().offset(vec5))) {
                hashMap.put(blockPos6, blockPos4);
                arrayDeque.addLast(blockPos6);
                break;
              }
            }
          }
        }
      }
    }
    if (doubleValue2 < squaredDistance && !blockPos3.equals(blockPos2)) {
      BlockPos blockPos8 = blockPos3;
      while (!((BlockPos) hashMap.get(blockPos8)).equals(blockPos2)) {
        blockPos8 = (BlockPos) hashMap.get(blockPos8);
      }
      return blockPos8;
    } else {
      return null;
    }
  }

  private boolean canXForPlayer(BlockPos blockPos2) {
    BlockPos blockPos3 = instance.player.getBlockPos();
    int y2 = blockPos3.getY();
    if (y2 != this.additionalCountCount - 1) {
      return false;
    }
    int intValue = Integer.compare(blockPos2.getX(), blockPos3.getX());
    int intValue2 = Integer.compare(blockPos2.getZ(), blockPos3.getZ());
    boolean flag =
        Math.abs(blockPos2.getX() - blockPos3.getX())
            >= Math.abs(blockPos2.getZ() - blockPos3.getZ());
    BlockPos primaryVec2 = this.primaryVec;
    BlockPos vec2 = this.vec;
    for (boolean secondaryEnabled2 : new boolean[] {flag, !flag}) {
      int intValue3 = secondaryEnabled2 ? intValue : intValue2;
      if (intValue3 != 0) {
        BlockPos primaryVec3 =
            blockPos3.add(secondaryEnabled2 ? intValue3 : 0, 1, secondaryEnabled2 ? 0 : intValue3);
        this.primaryVec = primaryVec3;
        this.vec = (secondaryEnabled2 != this.miningRegion.isEnabled() ? primaryVec3 : null);
        BlockPos blockPos4 = primaryVec3.down();
        BlockPos blockPos5 = blockPos4;
        if (this.isInBounds(blockPos5)) {
          blockPos4 = primaryVec3.down();
          BlockPos blockPos6 = blockPos4;
          if (this.canBlockStateForWorld(blockPos6)) {
            Direction direction = secondaryEnabled2 ? Direction.EAST : Direction.SOUTH;
            if (this.canX(primaryVec3, direction)) {
              this.pos = primaryVec3;
              this.secondaryEnabled = secondaryEnabled2;
              return this.canX();
            }
          }
        }
      }
    }
    this.primaryVec = primaryVec2;
    this.vec = vec2;
    return false;
  }

  private boolean canX() {
    this.primaryVec = this.pos;
    BlockPos blockPos2;
    if (this.secondaryEnabled != this.miningRegion.isEnabled()) {
      blockPos2 = this.pos;
    } else {
      blockPos2 = null;
    }
    this.vec = blockPos2;
    BlockPos pos3 = this.pos;
    AutoMineModule autoMineModule = this;
    if (!autoMineModule.canBlockStateForWorld(pos3)) {
      BlockPos blockPos3 = this.pos.down();
      autoMineModule = this;
      if (!autoMineModule.canBlockStateForWorld(blockPos3)) {
        Object value = null;
        this.pos = (BlockPos) value;
        return false;
      }
    }
    this.setPressed();
    Direction direction = this.secondaryEnabled ? Direction.EAST : Direction.SOUTH;
    BlockPos pos4 = this.pos;
    autoMineModule = this;
    blockPos2 = pos4;
    BlockPos blockPos4 = pos4;
    if (!autoMineModule.canX(blockPos4, direction)) {
      Object value2 = null;
      this.pos = (BlockPos) value2;
      return false;
    }
    if (this.pearlSupportController.canBlockState(this.pos)) {
      this.setPressedForAttackKey();
      Object value3 = null;
      this.tertiaryVec = (BlockPos) value3;
      if (!this.pearlSupportController.placeSupport(this.pos)) {
        autoMineModule = this;
        this.sendMessageForDebugSetting(
            "Need a reachable support face and blocks for the next 3x3 passage");
      }
      return true;
    } else {
      BlockPos pos5 = this.pos;
      autoMineModule = this;
      if (!autoMineModule.canX(pos5)) {
        this.setPressedForAttackKey();
        BlockPos blockPos5 = instance.player.getBlockPos();
        BlockPos pos6 = this.pos;
        autoMineModule = this;
        blockPos2 = blockPos5;
        this.getYForPlayer(blockPos5, pos6);
        return true;
      }
      if (!this.pos.equals(this.tertiaryVec)) {
        this.miningAttempts = 0;
        instance.interactionManager.cancelBlockBreaking();
      }
      this.tertiaryVec = this.pos;
      BlockPos pos8 = this.pos;
      autoMineModule = this;
      this.canBlockStateForPlayer(pos8);
      return true;
    }
  }

  private boolean bridgeFloor(BlockPos blockPos2) {
    if (this.pearlSupportController.canBlockState(blockPos2)) {
      var stream = this.regions.stream();
      BlockPos blockPos3 = blockPos2;
      if (stream.anyMatch(
          region ->
              blockPos3.getX() >= region.min().getX()
                  && blockPos3.getX() <= region.max().getX()
                  && blockPos3.getZ() >= region.min().getZ()
                  && blockPos3.getZ() <= region.max().getZ()
                  && blockPos3.getY() >= region.min().getY() - 1
                  && blockPos3.getY() <= region.max().getY())) {
        return true;
      }
    }
    return false;
  }

  private void getX(BlockPos blockPos2) {
    this.setPressedForAttackKey();
    BlockPos blockPos3 = blockPos2.down();
    AutoMineModule autoMineModule = this;
    if (autoMineModule.bridgeFloor(blockPos3)) {
      if (this.pearlSupportController.canInventory()) {
        if (this.pearlSupportController.placeSupport(blockPos3)) {
          return;
        }
        if (!instance.player.isOnGround()) {
          return;
        }
        double doubleValue = blockPos2.getX() + 0.5 - instance.player.getX();
        double doubleValue2 = blockPos2.getZ() + 0.5 - instance.player.getZ();
        double doubleValue3 = Math.hypot(doubleValue, doubleValue2);
        if (doubleValue3 < 0.1) {
          return;
        }
        Vec3d vec3d = Vec3d.ofCenter(blockPos3).subtract(instance.player.getEyePos());
        float floatValue = (float) (Math.toDegrees(Math.atan2(vec3d.z, vec3d.x)) - 90.0);
        float floatValue2 =
            (float) (-Math.toDegrees(Math.atan2(vec3d.y, Math.hypot(vec3d.x, vec3d.z))));
        autoMineModule = this;
        this.getYaw(floatValue, floatValue2);
        autoMineModule = this;
        this.setPressed(doubleValue, doubleValue2, doubleValue3);
        instance.options.sneakKey.setPressed(true);
        return;
      }
    }
    autoMineModule = this;
    this.sendMessageForDebugSetting("Need solid blocks to bridge the gap");
  }

  private void getYForPlayer(BlockPos secondaryBlockPos2, BlockPos vec2) {
    this.setPressed();
    double doubleValue = secondaryBlockPos2.getX() + 0.5 - instance.player.getX();
    double doubleValue2 = secondaryBlockPos2.getZ() + 0.5 - instance.player.getZ();
    double doubleValue3 = Math.hypot(doubleValue, doubleValue2);
    Vec3d eyePos = instance.player.getEyePos();
    AutoMineModule autoMineModule = this;
    Vec3d vec3d = this.copySign(vec2, eyePos).subtract(instance.player.getEyePos());
    float floatValue = (float) (Math.toDegrees(Math.atan2(vec3d.z, vec3d.x)) - 90.0);
    float floatValue2 =
        (float) (-Math.toDegrees(Math.atan2(vec3d.y, Math.hypot(vec3d.x, vec3d.z))));
    autoMineModule = this;
    this.getYaw(floatValue, floatValue2);
    if (!(doubleValue3 < 0.08)) {
      if (secondaryBlockPos2.getY() > instance.player.getY() + 0.4
          && instance.player.isOnGround()) {
        if (this.jumpCooldownTicks <= 0
            && instance.world.isSpaceEmpty(
                instance.player, instance.player.getBoundingBox().offset(0.0, 1.0, 0.0))) {
          this.secondaryBlockPos = secondaryBlockPos2;
          this.jumpCooldownTicks = 15;
          instance.options.jumpKey.setPressed(true);
          autoMineModule = this;
          this.setPressed(doubleValue, doubleValue2, doubleValue3);
        }
      } else {
        if (this.secondaryBlockPos != null && !instance.player.isOnGround()) {
          if (this.jumpCooldownTicks > 0) {
            autoMineModule = this;
            this.setPressed(doubleValue, doubleValue2, doubleValue3);
            return;
          }
        }
        Vec3d vec3 =
            new Vec3d(doubleValue / doubleValue3 * 0.25, 0.0, doubleValue2 / doubleValue3 * 0.25);
        Box box = instance.player.getBoundingBox().offset(vec3);
        if (instance.world.isSpaceEmpty(instance.player, box)) {
          double doubleValue4 =
              secondaryBlockPos2.getY() < instance.player.getY() - 0.4
                  ? Math.min(2.15, instance.player.getY() - secondaryBlockPos2.getY() + 0.15)
                  : 0.15;
          if (!instance.world.isSpaceEmpty(instance.player, box.offset(0.0, -doubleValue4, 0.0))) {
            autoMineModule = this;
            this.setPressed(doubleValue, doubleValue2, doubleValue3);
          }
        }
      }
    }
  }

  private void setPressed(double doubleValue, double doubleValue2, double doubleValue3) {
    double doubleValue4 = Math.toRadians(instance.player.getYaw());
    double doubleValue5 =
        (-Math.sin(doubleValue4) * doubleValue + Math.cos(doubleValue4) * doubleValue2)
            / doubleValue3;
    double doubleValue6 =
        (Math.cos(doubleValue4) * doubleValue + Math.sin(doubleValue4) * doubleValue2)
            / doubleValue3;
    instance.options.forwardKey.setPressed(doubleValue5 > 0.35);
    instance.options.backKey.setPressed(doubleValue5 < -0.35);
    instance.options.leftKey.setPressed(doubleValue6 > 0.35);
    instance.options.rightKey.setPressed(doubleValue6 < -0.35);
  }

  private void getYaw(float floatValue, float floatValue2) {
    float[] floatValues =
        this.pearlSupportTask.copySignWithAmountAmountAmount(
            instance.player.getYaw(), instance.player.getPitch(), floatValue, floatValue2);
    instance.player.setYaw(floatValues[0]);
    instance.player.setPitch(floatValues[1]);
  }

  private void setPressed() {
    instance.options.backKey.setPressed(false);
    instance.options.leftKey.setPressed(false);
    instance.options.rightKey.setPressed(false);
    instance.options.sneakKey.setPressed(false);
    instance.options.forwardKey.setPressed(false);
    instance.options.sprintKey.setPressed(false);
    instance.options.jumpKey.setPressed(false);
  }

  private void setPressedForAttackKey() {
    instance.options.attackKey.setPressed(false);
    this.setPressed();
    if (instance.interactionManager != null && instance.interactionManager.isBreakingBlock()) {
      instance.interactionManager.cancelBlockBreaking();
    }
  }

  private int getBlockState() {
    if (this.topDownSetting.getValue()) {
      int senaryCount2 = this.senaryCount;
      while (true) {
        if (senaryCount2 < this.tertiaryCount) {
          break;
        }
        var list = this.blockPossByInteger.get(senaryCount2);
        if (list != null) {
          for (BlockPos pos2 : (java.lang.Iterable<BlockPos>) (java.lang.Iterable<?>) list) {
            instance.world.getBlockState(pos2);
            if (this.canBlockStateForWorld(pos2)) {
              if (!pos2.equals(this.primaryVec)) {
                return senaryCount2;
              }
              int y2 = pos2.getY();
              if (y2 == this.denaryCount) {
                return senaryCount2;
              }
            }
          }
        }
        senaryCount2--;
      }
    } else {
      int tertiaryCount2 = this.tertiaryCount;
      while (true) {
        if (tertiaryCount2 > this.senaryCount) {
          break;
        }
        var list2 = this.blockPossByInteger.get(tertiaryCount2);
        if (list2 != null) {
          for (BlockPos pos3 : (java.lang.Iterable<BlockPos>) (java.lang.Iterable<?>) list2) {
            instance.world.getBlockState(pos3);
            if (this.canBlockStateForWorld(pos3)) {
              if (!pos3.equals(this.primaryVec)) {
                return tertiaryCount2;
              }
              int y3 = pos3.getY();
              if (y3 == this.denaryCount) {
                return tertiaryCount2;
              }
            }
          }
        }
        tertiaryCount2++;
      }
    }
    return Integer.MAX_VALUE;
  }

  private void clear() {
    this.blockPossByInteger.clear();
    this.blockPossByIntegerMap.clear();
    this.octonaryCount = this.tertiaryCount;
    this.primaryEnabled = false;
    Direction horizontalFacing = instance.player.getHorizontalFacing();
    boolean flag = horizontalFacing.getAxis() == Axis.X;
    boolean flag2 = horizontalFacing == Direction.EAST || horizontalFacing == Direction.SOUTH;
    boolean flag3;
    if (flag) {
      double z2 = instance.player.getZ();
      flag3 = z2 > (this.quaternaryCount + this.septenaryCount + 1.0) / 2.0;
    } else {
      double x2 = instance.player.getX();
      flag3 = x2 > (this.secondaryCount + this.quinaryCount + 1.0) / 2.0;
    }
    int secondaryCount2 = this.secondaryCount;
    int tertiaryCount3 = this.tertiaryCount;
    int quaternaryCount2 = this.quaternaryCount;
    int quinaryCount2 = this.quinaryCount;
    int senaryCount2 = this.senaryCount;
    int septenaryCount2 = this.septenaryCount;
    boolean value = this.topDownSetting.getValue();
    this.miningRegion =
        new MiningRegion(
            secondaryCount2,
            tertiaryCount3,
            quaternaryCount2,
            quinaryCount2,
            senaryCount2,
            septenaryCount2,
            flag,
            flag2,
            flag3,
            value,
            this.value3X3DrillSetting.getValue() ? 3 : 1);
  }

  private void cacheNextLayer() {
    if (this.octonaryCount > this.senaryCount) {
      for (List list : this.blockPossByInteger.values()) {
        for (BlockPos blockPos2 : (java.lang.Iterable<BlockPos>) (java.lang.Iterable<?>) list) {
          this.blockPossByIntegerMap
              .computeIfAbsent(
                  this.miningRegion.computeCountWithCount(blockPos2.getY()),
                  intValue -> new ArrayList<>())
              .add(blockPos2);
        }
      }
      Comparator<BlockPos> comparator =
          Comparator.<BlockPos>comparingInt(
              blockPos3 -> {
                return this.miningRegion.secondaryComputeCount(blockPos3.getX(), blockPos3.getZ());
              });
      comparator =
          comparator.thenComparingInt(
              blockPos4 -> {
                return this.miningRegion.computeCount(blockPos4.getX(), blockPos4.getZ());
              });
      Comparator<BlockPos> comparator2 =
          comparator
              .thenComparingInt(
                  blockPos5 -> {
                    return this.miningRegion.computeCount(
                        blockPos5.getX(), blockPos5.getY(), blockPos5.getZ());
                  })
              .thenComparingInt(Vec3i::getY)
              .thenComparingInt(Vec3i::getX)
              .thenComparingInt(Vec3i::getZ);
      this.blockPossByIntegerMap.values().forEach(list2 -> list2.sort(comparator2));
      this.primaryEnabled = true;
      this.sendMessage("Area ready to mine");
    } else {
      ArrayList arrayList = new ArrayList();
      int secondaryCount2 = this.secondaryCount;
      while (true) {
        if (secondaryCount2 > this.quinaryCount) {
          var blockPossByInteger2 = this.blockPossByInteger;
          int octonaryCount2 = this.octonaryCount;
          this.octonaryCount = (this.octonaryCount + 1);
          blockPossByInteger2.put(octonaryCount2, arrayList);
          return;
        }
        int quaternaryCount2 = this.quaternaryCount;
        while (true) {
          if (quaternaryCount2 > this.septenaryCount) {
            secondaryCount2++;
            break;
          }
          BlockPos blockPos6 = new BlockPos(secondaryCount2, this.octonaryCount, quaternaryCount2);
          if (this.isInBounds(blockPos6)) {
            arrayList.add(new BlockPos(secondaryCount2, this.octonaryCount, quaternaryCount2));
          }
          quaternaryCount2++;
        }
      }
    }
  }

  private boolean canBlockStateForWorld(BlockPos blockPos2) {
    BlockState blockState = instance.world.getBlockState(blockPos2);
    return !blockState.isAir()
        && blockState.getHardness(instance.world, blockPos2) >= 0.0F
        && !(blockState.getBlock() instanceof FluidBlock);
  }

  private boolean isInBounds(BlockPos blockPos2) {
    return this.regions.stream().anyMatch(region -> region.contains(blockPos2));
  }

  private void getMethod() {
    this.regions.clear();
    this.enabled = false;
    try {
      Class type = OfflineReflection.forName("fi.dy.masa.litematica.data.DataManager");
      Object value =
          OfflineReflection.invoke(
              type.getMethod("getSchematicPlacementManager"), null, new Object[0]);
      Object value2 =
          OfflineReflection.invoke(
              value.getClass().getMethod("getSelectedSchematicPlacement"), value, new Object[0]);
      if (value2 == null) {
        List list =
            (List)
                OfflineReflection.invoke(
                    value.getClass().getMethod("getAllSchematicsPlacements"), value, new Object[0]);
        ArrayList arrayList = new ArrayList();
        for (Object value3 : list) {
          if (Boolean.TRUE.equals(
              OfflineReflection.invoke(
                  value3.getClass().getMethod("isEnabled"), value3, new Object[0]))) {
            arrayList.add(value3);
          }
        }
        if (arrayList.size() != 1) {
          String text =
              arrayList.isEmpty()
                  ? "No enabled Litematica placement found."
                  : "Select one placement in Litematica first.";
          this.sendMessage(text);
          this.updateEnabled(false);
          return;
        }
        value2 = arrayList.getFirst();
      }
      if (!Boolean.TRUE.equals(
          OfflineReflection.invoke(
              value2.getClass().getMethod("isEnabled"), value2, new Object[0]))) {
        this.sendMessage("Enable the selected Litematica placement first.");
        this.updateEnabled(false);
        return;
      }
      Class type2 =
          OfflineReflection.forName(
              "fi.dy.masa.litematica.schematic.placement.SubRegionPlacement$RequiredEnabled");
      Enum value4 = Enum.valueOf(type2, "PLACEMENT_ENABLED");
      Map map =
          (Map)
              OfflineReflection.invoke(
                  value2.getClass().getMethod("getSubRegionBoxes", type2),
                  value2,
                  new Object[] {value4});
      this.quaternaryCount = Integer.MAX_VALUE;
      int MAX_VALUE = Integer.MAX_VALUE;
      this.tertiaryCount = Integer.MAX_VALUE;
      this.secondaryCount = Integer.MAX_VALUE;
      this.septenaryCount = Integer.MIN_VALUE;
      MAX_VALUE = Integer.MIN_VALUE;
      this.senaryCount = Integer.MIN_VALUE;
      this.quinaryCount = Integer.MIN_VALUE;
      for (Object value5 : map.values()) {
        Object value6 =
            OfflineReflection.invoke(value5.getClass().getMethod("getPos1"), value5, new Object[0]);
        Object value7 =
            OfflineReflection.invoke(value5.getClass().getMethod("getPos2"), value5, new Object[0]);
        if (value6 instanceof BlockPos blockPos2 && value7 instanceof BlockPos blockPos3) {
          BlockPos min2 =
              new BlockPos(
                  Math.min(blockPos2.getX(), blockPos3.getX()),
                  Math.min(blockPos2.getY(), blockPos3.getY()),
                  Math.min(blockPos2.getZ(), blockPos3.getZ()));
          BlockPos max2 =
              new BlockPos(
                  Math.max(blockPos2.getX(), blockPos3.getX()),
                  Math.max(blockPos2.getY(), blockPos3.getY()),
                  Math.max(blockPos2.getZ(), blockPos3.getZ()));
          this.regions.add(new AutoMineModule.Region(min2, max2));
          this.secondaryCount = Math.min(this.secondaryCount, min2.getX());
          this.tertiaryCount = Math.min(this.tertiaryCount, min2.getY());
          this.quaternaryCount = Math.min(this.quaternaryCount, min2.getZ());
          this.quinaryCount = Math.max(this.quinaryCount, max2.getX());
          this.senaryCount = Math.max(this.senaryCount, max2.getY());
          this.septenaryCount = Math.max(this.septenaryCount, max2.getZ());
        }
      }
      if (this.regions.isEmpty()) {
        this.sendMessage("The placement has no enabled subregions.");
        this.updateEnabled(false);
        return;
      }
      this.enabled = true;
      this.clear();
      String text2 =
          String.valueOf(
              OfflineReflection.invoke(
                  value2.getClass().getMethod("getName"), value2, new Object[0]));
      String text3 = "Found " + text2 + " (" + this.regions.size() + " regions)";
      this.sendMessage(text3);
    } catch (ClassNotFoundException failure) {
      this.sendMessage("Litematica is not installed.");
      this.updateEnabled(false);
    } catch (ReflectiveOperationException | RuntimeException failure2) {
      System.err.println("[AutoMine] Litematica placement lookup failed: " + failure2);
      this.sendMessage("Cannot read Litematica placement; see latest.log.");
      this.updateEnabled(false);
    }
  }

  private record MiningTarget(BlockPos pos, BlockState state) {
    public BlockPos pos() {
      return this.pos;
    }

    public BlockState state() {
      return this.state;
    }
  }

  private record Region(BlockPos min, BlockPos max) {
    boolean contains(BlockPos blockPos2) {
      int x2 = blockPos2.getX();
      if (x2 >= this.min.getX()) {
        x2 = blockPos2.getX();
        if (x2 <= this.max.getX()) {
          x2 = blockPos2.getY();
          if (x2 >= this.min.getY()) {
            x2 = blockPos2.getY();
            if (x2 <= this.max.getY()) {
              x2 = blockPos2.getZ();
              if (x2 >= this.min.getZ()) {
                x2 = blockPos2.getZ();
                if (x2 <= this.max.getZ()) {
                  return true;
                }
              }
            }
          }
        }
      }
      return false;
    }

    public BlockPos min() {
      return this.min;
    }

    public BlockPos max() {
      return this.max;
    }
  }
}
