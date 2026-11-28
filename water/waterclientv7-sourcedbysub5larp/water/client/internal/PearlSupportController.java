package water.client.internal;

import java.util.List;
import java.util.function.Predicate;
import net.minecraft.block.BlockState;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.FallingBlockEntity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.hit.HitResult.Type;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.RaycastContext;
import net.minecraft.world.RaycastContext.FluidHandling;
import net.minecraft.world.RaycastContext.ShapeType;

public final class PearlSupportController {
  private final MinecraftClient instance = MinecraftClient.getInstance();
  private int count;
  private int primaryCount;
  private int selectedSlot;
  private int slotId;
  private int button;
  private boolean enabled;
  private boolean primaryEnabled;
  private boolean secondaryEnabled;
  private BlockPos blockPos;
  private float amount;
  private float primaryAmount;
  private final PearlSupportTask pearlSupportTask;
  private String string;

  public PearlSupportController() {
    this.selectedSlot = -1;
    this.slotId = -1;
    this.pearlSupportTask = new PearlSupportTask();
    this.string = "No safe pearl path to the upper layer";
  }

  public String getString() {
    return this.string;
  }

  public boolean isSecondaryEnabled() {
    return this.secondaryEnabled;
  }

  public boolean matchesState() {
    return this.count != 0;
  }

  public void setPressed() {
    if (this.instance.options != null) {
      this.instance.options.useKey.setPressed(false);
    }
  }

  public void setPressedForPearlSupportTask() {
    this.pearlSupportTask.resetPrimaryAmount();
    this.setPressed();
    this.getInventory();
    this.count = 0;
    this.primaryCount = 0;
    this.secondaryEnabled = false;
    Object value = null;
    this.blockPos = (BlockPos) value;
  }

  public void isAir(BlockPos blockPos2, BlockState blockState) {
    if (!this.enabled) {
      if (this.count != 0) {
        if (blockPos2.equals(this.blockPos)
            && !blockState.isAir()
            && blockState.getFluidState().isEmpty()) {
          this.primaryEnabled = true;
        }
      }
    }
  }

  public boolean canPressed() {
    if (this.count == 0) {
      return false;
    }
    if (this.instance.player != null) {
      if (this.instance.world != null) {
        this.instance.options.forwardKey.setPressed(false);
        this.instance.options.attackKey.setPressed(false);
        if (this.count == 1) {
          if (!this.enabled) {
            Vec3d eyePos = this.instance.player.getEyePos();
            BlockPos blockPos2 = this.blockPos;
            Vec3d opposite = this.getOpposite(blockPos2, eyePos);
            if (opposite == null) {
              this.string = "Support face changed; retrying placement";
              this.secondaryEnabled = true;
              this.setPressedAndInventory();
              return true;
            }
            Vec3d vec3d = opposite.subtract(eyePos);
            this.amount = ((float) Math.toDegrees(Math.atan2(vec3d.z, vec3d.x)) - 90.0F);
            this.primaryAmount =
                ((float) (-Math.toDegrees(Math.atan2(vec3d.y, Math.hypot(vec3d.x, vec3d.z)))));
          }
          PearlSupportTask pearlSupportTask2 = this.pearlSupportTask;
          float yaw = this.instance.player.getYaw();
          float pitch = this.instance.player.getPitch();
          float[] floatValues =
              pearlSupportTask2.copySignWithAmountAmountAmount(
                  yaw, pitch, this.amount, this.primaryAmount);
          this.instance.player.setYaw(floatValues[0]);
          this.instance.player.setPitch(floatValues[1]);
          if (!(Math.abs(MathHelper.wrapDegrees(this.amount - floatValues[0])) > 0.5F)) {
            if (!(Math.abs(this.primaryAmount - floatValues[1]) > 0.5F)) {
              int primaryCount2;
              int intValue = primaryCount2 = this.primaryCount + 1;
              this.primaryCount = primaryCount2;
              if (intValue < 3) {
                return true;
              }
              label66:
              {
                if (!this.enabled) {
                  HitResult hitResult =
                      this.instance.player.raycast(
                          this.instance.player.getBlockInteractionRange(), 1.0F, false);
                  if (!(hitResult instanceof BlockHitResult blockHitResult)
                      || hitResult.getType() != Type.BLOCK) {
                    break label66;
                  }
                  BlockPos blockPos3 =
                      blockHitResult.getBlockPos().offset(blockHitResult.getSide());
                  if (!blockPos3.equals(this.blockPos)) {
                    break label66;
                  }
                }
                this.instance.options.useKey.setPressed(true);
                this.count = 2;
                this.primaryCount = 0;
                return true;
              }
              this.string = "Support face is no longer reachable";
              this.secondaryEnabled = true;
              this.setPressedAndInventory();
              return true;
            }
          }
          this.primaryCount = 0;
          return true;
        }
        if (this.count == 2) {
          this.setPressed();
          this.count = 3;
          this.primaryCount = 0;
          return true;
        }
        label110:
        {
          if (this.count == 3) {
            boolean flag;
            label88:
            {
              this.primaryCount = (this.primaryCount + 1);
              if (this.enabled) {
                if (this.instance.player.isOnGround()) {
                  double y = this.instance.player.getY();
                  if (y >= this.blockPos.getY() + 0.8) {
                    if (this.instance.player.squaredDistanceTo(Vec3d.ofCenter(this.blockPos.up()))
                        < 16.0) {
                      flag = true;
                      break label88;
                    }
                  }
                }
              }
              flag = false;
            }
            boolean flag2 = flag;
            if (flag2) {
              break label110;
            }
            if (!this.enabled) {
              if (this.primaryEnabled) {
                break label110;
              }
            }
            if (this.primaryCount > (this.enabled ? 180 : 60)) {
              this.string =
                  (this.enabled
                      ? "Pearl did not return to the upper layer"
                      : "Server did not confirm the support block");
              this.secondaryEnabled = true;
              this.setPressedAndInventory();
            }
          }
          return true;
        }
        this.getInventory();
        this.count = 0;
        return true;
      }
    }
    return true;
  }

  private void setPressedAndInventory() {
    this.setPressed();
    this.getInventory();
    this.count = 0;
  }

  private boolean canInventory(Predicate predicate) {
    if (this.instance.player.currentScreenHandler != this.instance.player.playerScreenHandler) {
      return false;
    }
    this.selectedSlot = this.instance.player.getInventory().getSelectedSlot();
    for (int index = 0; index < 36; index++) {
      if (predicate.test(this.instance.player.getInventory().getStack(index))) {
        if (index < 9) {
          this.button = index;
        } else {
          this.button = 8;
          this.slotId = index;
          this.instance.interactionManager.clickSlot(
              this.instance.player.playerScreenHandler.syncId,
              index,
              this.button,
              SlotActionType.SWAP,
              this.instance.player);
        }
        PlayerInventory inventory = this.instance.player.getInventory();
        inventory.setSelectedSlot(this.button);
        return true;
      }
    }
    this.selectedSlot = -1;
    return false;
  }

  private void getInventory() {
    if (this.instance.player == null) {
      this.slotId = -1;
      this.selectedSlot = -1;
    } else {
      if (this.slotId >= 0) {
        if (this.instance.interactionManager != null) {
          if (this.instance.player.currentScreenHandler
              == this.instance.player.playerScreenHandler) {
            this.instance.interactionManager.clickSlot(
                this.instance.player.playerScreenHandler.syncId,
                this.slotId,
                this.button,
                SlotActionType.SWAP,
                this.instance.player);
            this.slotId = -1;
          }
        }
      }
      if (this.selectedSlot >= 0) {
        PlayerInventory inventory = this.instance.player.getInventory();
        inventory.setSelectedSlot(this.selectedSlot);
        this.selectedSlot = -1;
      }
    }
  }

  private boolean isOf(ItemStack itemStack) {
    return itemStack.isOf(Items.COBBLESTONE)
        || itemStack.isOf(Items.DIRT)
        || itemStack.isOf(Items.STONE)
        || itemStack.isOf(Items.DEEPSLATE)
        || itemStack.isOf(Items.COBBLED_DEEPSLATE)
        || itemStack.isOf(Items.NETHERRACK);
  }

  public boolean canInventory() {
    for (int index = 0; index < 36; index++) {
      ItemStack stack = this.instance.player.getInventory().getStack(index);
      if (this.isOf(stack)) {
        return true;
      }
    }
    return false;
  }

  public boolean placeSupport(BlockPos pos) {
    if (this.count != 0) {
      return true;
    }
    if (this.canBlockState(pos)) {
      if (this.instance
          .world
          .getOtherEntities(
              null,
              new Box(pos),
              entity -> entity instanceof LivingEntity || entity instanceof FallingBlockEntity)
          .isEmpty()) {
        Vec3d eyePos = this.instance.player.getEyePos();
        PearlSupportController pearlSupportController = this;
        Vec3d opposite = this.getOpposite(pos, eyePos);
        if (opposite == null) {
          return false;
        }
        Predicate<net.minecraft.item.ItemStack> predicate = this::isOf;
        pearlSupportController = this;
        if (!pearlSupportController.canInventory(predicate)) {
          this.string = "No solid support blocks in inventory";
          return false;
        }
        Vec3d vec3d = opposite.subtract(eyePos);
        this.amount = ((float) Math.toDegrees(Math.atan2(vec3d.z, vec3d.x)) - 90.0F);
        this.primaryAmount =
            ((float) (-Math.toDegrees(Math.atan2(vec3d.y, Math.hypot(vec3d.x, vec3d.z)))));
        this.blockPos = pos.toImmutable();
        this.enabled = false;
        this.primaryEnabled = false;
        this.count = 1;
        this.primaryCount = 0;
        this.pearlSupportTask.resetPrimaryAmount();
        return true;
      }
    }
    return false;
  }

  public boolean canBlockState(BlockPos blockPos2) {
    BlockState blockState = this.instance.world.getBlockState(blockPos2);
    return blockState.isAir()
        || blockState.isReplaceable() && !blockState.getFluidState().isEmpty();
  }

  public boolean canBlockState(BlockPos blockPos2, Vec3d vec3d) {
    if (this.canBlockState(blockPos2)) {
      if (this.getOpposite(blockPos2, vec3d) != null) {
        return true;
      }
    }
    return false;
  }

  private Vec3d getOpposite(BlockPos blockPos2, Vec3d vec) {
    for (Direction direction : Direction.values()) {
      BlockPos pos = blockPos2.offset(direction.getOpposite());
      BlockState blockState = this.instance.world.getBlockState(pos);
      if (!blockState.isAir() && !blockState.hasBlockEntity()) {
        if (blockState.isFullCube(this.instance.world, pos)) {
          Vec3d vec2 = Vec3d.ofCenter(pos).add(Vec3d.of(direction.getVector()).multiply(0.5));
          double doubleValue = vec.squaredDistanceTo(vec2);
          if (!(doubleValue > Math.pow(this.instance.player.getBlockInteractionRange(), 2.0))) {
            ClientWorld world = this.instance.world;
            Vec3d end = vec2.add(vec2.subtract(vec).normalize().multiply(0.01));
            BlockHitResult blockHitResult =
                world.raycast(
                    new RaycastContext(
                        vec, end, ShapeType.OUTLINE, FluidHandling.NONE, this.instance.player));
            if (blockHitResult.getType() == Type.BLOCK
                && blockHitResult.getBlockPos().equals(pos)
                && blockHitResult.getSide() == direction) {
              return vec2;
            }
          }
        }
      }
    }
    return null;
  }

  public boolean pearlTo(List<BlockPos> list) {
    if (this.count != 0) {
      return true;
    }
    if (this.instance.player.getVelocity().horizontalLengthSquared() > 0.01) {
      return true;
    }
    Vec3d vec = this.instance.player.getEyePos().add(0.0, -0.1, 0.0);
    for (BlockPos pos : list) {
      if (!this.instance.world.getBlockState(pos).isAir()) {
        Vec3d vec3d = Vec3d.ofCenter(pos).subtract(vec);
        float amount2 = (float) Math.toDegrees(Math.atan2(vec3d.z, vec3d.x)) - 90.0F;
        for (byte byteValue = -85; byteValue <= -5; byteValue += 2) {
          double doubleValue = Math.toRadians(amount2);
          double doubleValue2 = Math.toRadians(byteValue);
          Vec3d vec2 =
              new Vec3d(
                      -Math.sin(doubleValue) * Math.cos(doubleValue2),
                      -Math.sin(doubleValue2),
                      Math.cos(doubleValue) * Math.cos(doubleValue2))
                  .multiply(1.5);
          Vec3d start = vec;
          for (int index = 0; index < 160; index++) {
            Vec3d end = start.add(vec2);
            BlockHitResult blockHitResult =
                this.instance.world.raycast(
                    new RaycastContext(
                        start, end, ShapeType.COLLIDER, FluidHandling.NONE, this.instance.player));
            if (blockHitResult.getType() == Type.BLOCK) {
              if (blockHitResult.getBlockPos().equals(pos)
                  && blockHitResult.getSide() == Direction.UP) {
                Predicate predicate =
                    value -> ((net.minecraft.item.ItemStack) value).isOf(Items.ENDER_PEARL);
                if (!this.canInventory(predicate)) {
                  this.string = "No ender pearl in inventory";
                  return false;
                }
                this.blockPos = pos.toImmutable();
                this.enabled = true;
                this.primaryEnabled = false;
                this.amount = amount2;
                float primaryAmount2 = byteValue;
                this.primaryAmount = primaryAmount2;
                this.count = 1;
                this.primaryCount = 0;
                this.pearlSupportTask.resetPrimaryAmount();
                return true;
              }
              break;
            }
            start = end;
            vec2 = vec2.multiply(0.99).add(0.0, -0.03, 0.0);
          }
        }
      }
    }
    this.string = "No unobstructed pearl landing on the top layer";
    return false;
  }
}
