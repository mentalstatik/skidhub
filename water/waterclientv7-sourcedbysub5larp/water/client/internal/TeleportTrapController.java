package water.client.internal;

import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.regex.Pattern;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.client.network.ClientPlayNetworkHandler;
import net.minecraft.client.util.InputUtil.Key;
import net.minecraft.client.util.InputUtil.Type;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.network.packet.c2s.play.UpdateSelectedSlotC2SPacket;
import net.minecraft.registry.Registries;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3d;
import org.lwjgl.glfw.GLFW;

final class TeleportTrapController {
  private final Map<String, Long> longValuesByString = new LinkedHashMap<>();
  private String headAccessory;
  private String val$block;
  private PlayerEntity playerEntity;
  private BlockPos vec;
  private Block block;
  private boolean enabled;
  private boolean primaryEnabled;
  private boolean secondaryEnabled;
  private int count;
  private int primaryCount;
  private int secondaryCount;
  private int tertiaryCount;
  private boolean tertiaryEnabled;
  private int quaternaryCount;
  private int itemUseTime;
  private int quinaryCount;
  private int senaryCount;
  private int selectedSlot;
  private boolean quaternaryEnabled;
  private boolean quinaryEnabled;
  private boolean senaryEnabled;

  TeleportTrapController() {
    this.selectedSlot = -1;
  }

  void requested(String text) {
    long longValue = System.currentTimeMillis();
    var set = this.longValuesByString.entrySet();
    set.removeIf(
        entry -> {
          TpaHereBotModule.ensureInitialized();
          return longValue - (Long) ((java.util.Map.Entry) entry).getValue() > 120000L;
        });
    this.longValuesByString.put(text.toLowerCase(Locale.ROOT), longValue);
    this.val$block = text.toLowerCase(Locale.ROOT);
  }

  void isCommand(String text, TpaHereBotModule tpaHereBotModule) {
    TpaHereBotModule.ensureInitialized();
    if (tpaHereBotModule.isCommand()) {
      String text2 = text.replaceAll("§.", "").toLowerCase(Locale.ROOT);
      if ((text2.contains("accept") || text2.contains("angenommen"))
          && (text2.contains("teleport") || text2.contains("tpa"))) {
        for (String headAccessory2 : this.longValuesByString.keySet()) {
          long longValue = System.currentTimeMillis();
          if (longValue - this.longValuesByString.get(headAccessory2) < 120000L
              && Pattern.compile(
                      "(?<![a-z0-9_.])" + Pattern.quote(headAccessory2) + "(?![a-z0-9_.])")
                  .matcher(text2)
                  .find()) {
            this.isUsingItem(headAccessory2);
            return;
          }
        }
        if (text2.contains("your")) {
          if (this.val$block != null) {
            if (this.longValuesByString.containsKey(this.val$block)) {
              String val$block2 = this.val$block;
              this.isUsingItem(val$block2);
            }
          }
        }
      }
    }
  }

  private void isUsingItem(String headAccessory2) {
    TpaHereBotModule.ensureInitialized();
    if (!Objects.equals(this.headAccessory, headAccessory2)) {
      this.isUsingItem(MinecraftClient.getInstance());
      this.headAccessory = headAccessory2;
      Object value = null;
      this.playerEntity = (PlayerEntity) value;
      this.secondaryEnabled = false;
      this.enabled = false;
      this.primaryEnabled = false;
      this.quaternaryCount = 600;
      this.tertiaryEnabled = false;
      this.secondaryCount = 0;
      this.tertiaryCount = 0;
      this.quaternaryEnabled = false;
      this.senaryCount = 0;
      this.quinaryCount = 0;
      this.senaryEnabled = false;
    }
  }

  static boolean matchesCount(int itemUseTime2) {
    TpaHereBotModule.ensureInitialized();
    return itemUseTime2 >= 4;
  }

  private void getInventory(MinecraftClient minecraftClient, int slot) {
    TpaHereBotModule.ensureInitialized();
    if (this.selectedSlot < 0) {
      this.selectedSlot = minecraftClient.player.getInventory().getSelectedSlot();
    }
    if (minecraftClient.player.getInventory().getSelectedSlot() != slot) {
      minecraftClient.player.getInventory().setSelectedSlot(slot);
      minecraftClient.getNetworkHandler().sendPacket(new UpdateSelectedSlotC2SPacket(slot));
    }
  }

  private int getInventoryForPlayer(MinecraftClient minecraftClient, int intValue) {
    TpaHereBotModule.ensureInitialized();
    if (intValue > 0) {
      return minecraftClient.player.getInventory().getStack(intValue - 1).isOf(Items.BOW)
          ? intValue - 1
          : -1;
    }
    for (int index = 0; index < 9; index++) {
      if (minecraftClient.player.getInventory().getStack(index).isOf(Items.BOW)) {
        return index;
      }
    }
    return -1;
  }

  private boolean isOf(MinecraftClient minecraftClient) {
    TpaHereBotModule.ensureInitialized();
    if (minecraftClient.player.getAbilities().creativeMode) {
      return true;
    }
    for (int index = 0; index < minecraftClient.player.getInventory().size(); index++) {
      ItemStack stack = minecraftClient.player.getInventory().getStack(index);
      if (stack.isOf(Items.ARROW)
          || stack.isOf(Items.TIPPED_ARROW)
          || stack.isOf(Items.SPECTRAL_ARROW)) {
        return true;
      }
    }
    return false;
  }

  private void resetSenaryEnabled() {
    TpaHereBotModule.ensureInitialized();
    if (!this.senaryEnabled) {
      this.senaryEnabled = true;
    }
  }

  void tick(TpaHereBotModule tpaHereBotModule, MinecraftClient minecraftClient) {
    net.minecraft.util.math.BlockPos blockPos;
    TpaHereBotModule.ensureInitialized();
    if (minecraftClient.player != null
        && minecraftClient.world != null
        && minecraftClient.interactionManager != null
        && !minecraftClient.player.isDead()
        && !minecraftClient.player.isSpectator()) {
      if (this.enabled) {
        this.resetSenaryEnabled(tpaHereBotModule, minecraftClient);
      } else {
        if (this.headAccessory == null) {
          var stream = minecraftClient.world.getPlayers().stream();
          TpaHereBotModule tpaHereBotModule2 = tpaHereBotModule;
          MinecraftClient minecraftClient2 = minecraftClient;
          AbstractClientPlayerEntity abstractClientPlayerEntity =
              stream
                  .filter(
                      abstractClientPlayerEntity2 -> {
                        TpaHereBotModule.ensureInitialized();
                        if (abstractClientPlayerEntity2 != minecraftClient2.player
                            && abstractClientPlayerEntity2.isAlive()
                            && !abstractClientPlayerEntity2.isSpectator()
                            && !tpaHereBotModule2.canComputeString(
                                ((com.mojang.authlib.GameProfile)
                                        abstractClientPlayerEntity2.getGameProfile())
                                    .name())) {
                          if (((net.minecraft.util.math.Box)
                                  abstractClientPlayerEntity2.getBoundingBox())
                              .intersects(minecraftClient2.player.getBoundingBox())) {
                            return true;
                          }
                          if (this.longValuesByString.containsKey(
                              ((com.mojang.authlib.GameProfile)
                                      abstractClientPlayerEntity2.getGameProfile())
                                  .name()
                                  .toLowerCase(Locale.ROOT))) {
                            long longValue = System.currentTimeMillis();
                            if (longValue
                                        - this.longValuesByString.get(
                                            ((com.mojang.authlib.GameProfile)
                                                    abstractClientPlayerEntity2.getGameProfile())
                                                .name()
                                                .toLowerCase(Locale.ROOT))
                                    < 120000L
                                && abstractClientPlayerEntity2.squaredDistanceTo(
                                        minecraftClient2.player)
                                    <= tpaHereBotModule2.bowRangeSetting.getSecondaryDistance()
                                        * tpaHereBotModule2.bowRangeSetting
                                            .getSecondaryDistance()) {
                              return true;
                            }
                          }
                        }
                        return false;
                      })
                  .min(
                      Comparator.comparingDouble(
                          abstractClientPlayerEntity3 ->
                              abstractClientPlayerEntity3.squaredDistanceTo(
                                  minecraftClient.player)))
                  .orElse(null);
          if (abstractClientPlayerEntity == null) {
            return;
          }
          String headAccessory2 =
              abstractClientPlayerEntity.getGameProfile().name().toLowerCase(Locale.ROOT);
          this.isUsingItem(headAccessory2);
        }
        label286:
        if (!this.secondaryEnabled) {
          if (this.playerEntity != null) {
            if (this.playerEntity.getHealth() <= 0.0F) {
              break label286;
            }
          }
          int quaternaryCount2;
          int intValue = quaternaryCount2 = this.quaternaryCount - 1;
          this.quaternaryCount = quaternaryCount2;
          if (intValue <= 0) {
            this.getNetworkHandler(minecraftClient);
            return;
          }
          if (minecraftClient.currentScreen != null) {
            this.isUsingItem(minecraftClient);
            return;
          }
          var stream2 = minecraftClient.world.getPlayers().stream();
          MinecraftClient minecraftClient3 = minecraftClient;
          PlayerEntity playerEntity2 =
              (net.minecraft.entity.player.PlayerEntity)
                  stream2
                      .filter(
                          abstractClientPlayerEntity4 -> {
                            TpaHereBotModule.ensureInitialized();
                            if (abstractClientPlayerEntity4 != minecraftClient3.player) {
                              String text =
                                  ((com.mojang.authlib.GameProfile)
                                          abstractClientPlayerEntity4.getGameProfile())
                                      .name();
                              if (text.equalsIgnoreCase(this.headAccessory)
                                  && abstractClientPlayerEntity4.isAlive()
                                  && !abstractClientPlayerEntity4.isSpectator()) {
                                return true;
                              }
                            }
                            return false;
                          })
                      .findFirst()
                      .orElse(null);
          if (playerEntity2 != null) {
            double doubleValue = playerEntity2.squaredDistanceTo(minecraftClient.player);
            double doubleValue2 = getAmount(tpaHereBotModule);
            if (!(doubleValue > doubleValue2 * getAmount(tpaHereBotModule))) {
              this.playerEntity = playerEntity2;
              this.quaternaryCount = 600;
              if (tpaHereBotModule.friendsSetting.get().stream()
                  .anyMatch(
                      text2 -> text2.equalsIgnoreCase(playerEntity2.getGameProfile().name()))) {
                this.getNetworkHandler(minecraftClient);
                return;
              }
              if (this.quaternaryEnabled) {
                if (this.vec != null) {
                  if (this.block == Blocks.COBWEB) {
                    if (!minecraftClient.world.getBlockState(this.vec).isOf(Blocks.COBWEB)) {
                      this.isUsingItem(minecraftClient);
                      this.quaternaryEnabled = false;
                      this.senaryCount = 0;
                      this.quinaryCount = 0;
                      this.senaryEnabled = false;
                    }
                  }
                }
              }
              if (!this.quaternaryEnabled) {
                if (tpaHereBotModule.placementSetting.canKrispy("None")) {
                  this.quaternaryEnabled = true;
                } else {
                  String text3;
                  label267:
                  {
                    text3 = tpaHereBotModule.blockPositionSetting.getKrispy();
                    if (this.vec != null) {
                      if (this.block == Blocks.COBWEB) {
                        blockPos = this.vec;
                        break label267;
                      }
                    }
                    blockPos =
                        text3.equals("Target feet")
                            ? playerEntity2.getBlockPos()
                            : minecraftClient.player.getBlockPos();
                  }
                  BlockPos pos;
                  label302:
                  {
                    pos = blockPos;
                    if (this.vec != null) {
                      if (this.block == Blocks.COBWEB) {
                        break label302;
                      }
                    }
                    if (text3.equals("Below")) {
                      pos = pos.down();
                    }
                    if (text3.equals("Adjacent")) {
                      pos = pos.offset(minecraftClient.player.getHorizontalFacing());
                    }
                  }
                  BlockState blockState = minecraftClient.world.getBlockState(pos);
                  if (!canId(tpaHereBotModule, blockState.getBlock().asItem())) {
                    if (this.quinaryCount > 0) {
                      this.quinaryCount = (this.quinaryCount - 1);
                      return;
                    }
                    if (this.senaryCount >= 3) {
                      this.resetSenaryEnabled();
                      this.getNetworkHandler(minecraftClient);
                      return;
                    }
                    int intValue2 = -1;
                    for (int index = 0; index < 9; index++) {
                      if ((tpaHereBotModule.blockSlotSetting.round() == 0
                              || index == tpaHereBotModule.blockSlotSetting.round() - 1)
                          && canId(
                              tpaHereBotModule,
                              minecraftClient.player.getInventory().getStack(index).getItem())) {
                        intValue2 = index;
                        break;
                      }
                    }
                    if (intValue2 < 0) {
                      this.resetSenaryEnabled();
                      return;
                    }
                    if (!blockState.isReplaceable()) {
                      this.resetSenaryEnabled();
                      return;
                    }
                    Direction side = null;
                    BlockPos vec2 = null;
                    for (Direction direction : Direction.values()) {
                      BlockPos pos2 = pos.offset(direction);
                      if (minecraftClient
                          .world
                          .getBlockState(pos2)
                          .isSideSolidFullSquare(
                              minecraftClient.world, pos2, direction.getOpposite())) {
                        vec2 = pos2;
                        side = direction.getOpposite();
                        break;
                      }
                    }
                    if (vec2 == null) {
                      this.resetSenaryEnabled();
                      return;
                    }
                    this.getInventory(minecraftClient, intValue2);
                    Vec3d pos3 = Vec3d.ofCenter(vec2).add(Vec3d.of(side.getVector()).multiply(0.5));
                    minecraftClient.interactionManager.interactBlock(
                        minecraftClient.player,
                        Hand.MAIN_HAND,
                        new BlockHitResult(pos3, side, vec2, false));
                    minecraftClient.player.swingHand(Hand.MAIN_HAND);
                    this.senaryCount = (this.senaryCount + 1);
                    this.quinaryCount = 5;
                    return;
                  }
                  this.quaternaryEnabled = true;
                  this.vec = pos.toImmutable();
                  this.block = blockState.getBlock();
                }
              }
              boolean flag =
                  playerEntity2
                      .getBoundingBox()
                      .intersects(minecraftClient.player.getBoundingBox());
              if (tpaHereBotModule.shieldBreakerSetting.isKrispy() && playerEntity2.isBlocking()) {
                int intValue4 = -1;
                for (int index2 = 0; index2 < 9; index2++) {
                  if (Registries.ITEM
                      .getId(minecraftClient.player.getInventory().getStack(index2).getItem())
                      .getPath()
                      .endsWith("_axe")) {
                    intValue4 = index2;
                    break;
                  }
                }
                if (intValue4 >= 0) {
                  this.isUsingItem(minecraftClient);
                  this.getInventory(minecraftClient, intValue4);
                  TpaHereBotModule.getEyePos(
                      minecraftClient.player, playerEntity2.getBoundingBox().getCenter());
                  double entityInteractionRange =
                      minecraftClient.player.getEntityInteractionRange();
                  if (playerEntity2.squaredDistanceTo(minecraftClient.player)
                          <= entityInteractionRange * entityInteractionRange
                      && (flag || minecraftClient.player.canSee(playerEntity2))
                      && minecraftClient.player.getAttackCooldownProgress(0.5F) >= 1.0F) {
                    minecraftClient.interactionManager.attackEntity(
                        minecraftClient.player, playerEntity2);
                    minecraftClient.player.swingHand(Hand.MAIN_HAND);
                  }
                  return;
                }
              }
              if (!tpaHereBotModule.isWeapon()) {
                this.isUsingItem(minecraftClient);
                int hotbarSize =
                    tpaHereBotModule.getHotbarSize(minecraftClient.player.getInventory());
                if (hotbarSize < 0) {
                  this.resetSenaryEnabled();
                  return;
                }
                this.getInventory(minecraftClient, hotbarSize);
                if (!flag && !minecraftClient.player.canSee(playerEntity2)) {
                  return;
                }
                TpaHereBotModule.getEyePos(
                    minecraftClient.player, playerEntity2.getBoundingBox().getCenter());
                if (minecraftClient.player.getAttackCooldownProgress(0.5F) >= 1.0F) {
                  minecraftClient.interactionManager.attackEntity(
                      minecraftClient.player, playerEntity2);
                  minecraftClient.player.swingHand(Hand.MAIN_HAND);
                }
                return;
              }
              double doubleValue3 = playerEntity2.getX() - minecraftClient.player.getX();
              double doubleValue4 = playerEntity2.getZ() - minecraftClient.player.getZ();
              double doubleValue5 =
                  Math.sqrt(doubleValue3 * doubleValue3 + doubleValue4 * doubleValue4);
              double doubleValue6 = Math.toRadians(minecraftClient.player.getYaw());
              double doubleValue7 =
                  (-Math.sin(doubleValue6) * doubleValue3 + Math.cos(doubleValue6) * doubleValue4)
                      / Math.max(doubleValue5, 0.001);
              if (doubleValue5 >= 0.5 && doubleValue7 >= 0.65) {
                this.tertiaryEnabled = false;
                this.secondaryCount = tpaHereBotModule.swordHitsSetting.round();
              } else {
                this.tertiaryEnabled = true;
              }
              if (!this.tertiaryEnabled) {
                if (this.secondaryCount >= tpaHereBotModule.swordHitsSetting.round()) {
                  int intValue6 = tpaHereBotModule.bowSlotSetting.round();
                  int inventoryForPlayer = this.getInventoryForPlayer(minecraftClient, intValue6);
                  if (inventoryForPlayer < 0) {
                    this.isUsingItem(minecraftClient);
                    this.resetSenaryEnabled();
                    return;
                  }
                  if (!this.isOf(minecraftClient)) {
                    this.isUsingItem(minecraftClient);
                    this.resetSenaryEnabled();
                    return;
                  }
                  if (!flag && !minecraftClient.player.canSee(playerEntity2)) {
                    this.isUsingItem(minecraftClient);
                    return;
                  }
                  TpaHereBotModule.getEyePos(
                      minecraftClient.player, playerEntity2.getBoundingBox().getCenter());
                  this.getInventory(minecraftClient, inventoryForPlayer);
                  if (minecraftClient.player.isUsingItem()
                      && minecraftClient.player.getActiveItem().isOf(Items.BOW)) {
                    this.quinaryEnabled = true;
                    this.itemUseTime = minecraftClient.player.getItemUseTime();
                    minecraftClient.options.useKey.setPressed(true);
                    if (matchesCount(this.itemUseTime)) {
                      this.isUsingItem(minecraftClient);
                    }
                  } else {
                    if (this.quinaryEnabled) {
                      this.isUsingItem(minecraftClient);
                    }
                    if (!minecraftClient.player.isUsingItem()) {
                      minecraftClient.options.useKey.setPressed(true);
                      minecraftClient.interactionManager.interactItem(
                          minecraftClient.player, Hand.MAIN_HAND);
                      this.quinaryEnabled =
                          (minecraftClient.player.isUsingItem()
                              && minecraftClient.player.getActiveItem().isOf(Items.BOW));
                      this.itemUseTime = 0;
                      if (!this.quinaryEnabled) {
                        this.getCodeForUseKey(minecraftClient);
                      }
                    }
                  }
                  return;
                }
              }
              this.isUsingItem(minecraftClient);
              int hotbarSize2 =
                  tpaHereBotModule.getHotbarSize(minecraftClient.player.getInventory());
              if (hotbarSize2 < 0) {
                this.resetSenaryEnabled();
                return;
              }
              this.getInventory(minecraftClient, hotbarSize2);
              TpaHereBotModule.getEyePos(
                  minecraftClient.player, playerEntity2.getBoundingBox().getCenter());
              double entityInteractionRange2 = minecraftClient.player.getEntityInteractionRange();
              if (playerEntity2.squaredDistanceTo(minecraftClient.player)
                  > entityInteractionRange2 * entityInteractionRange2) {
                if (!this.tertiaryEnabled) {
                  this.secondaryCount = tpaHereBotModule.swordHitsSetting.round();
                }
              } else if ((flag || minecraftClient.player.canSee(playerEntity2))
                  && minecraftClient.player.getAttackCooldownProgress(0.5F) >= 1.0F) {
                minecraftClient.interactionManager.attackEntity(
                    minecraftClient.player, playerEntity2);
                minecraftClient.player.swingHand(Hand.MAIN_HAND);
                this.secondaryCount = (this.secondaryCount + 1);
              }
              if (!this.tertiaryEnabled) {
                int tertiaryCount2;
                intValue = tertiaryCount2 = this.tertiaryCount + 1;
                this.tertiaryCount = tertiaryCount2;
                if (intValue > 100) {
                  this.secondaryCount = tpaHereBotModule.swordHitsSetting.round();
                }
              }
              return;
            }
          }
          this.isUsingItem(minecraftClient);
          if (this.vec != null) {
            this.enabled = true;
            this.count = 0;
            this.primaryCount = 0;
            this.resetSenaryEnabled(tpaHereBotModule, minecraftClient);
          } else {
            if (this.playerEntity != null) {
              this.getNetworkHandler(minecraftClient);
            }
          }
          return;
        }
        this.isUsingItem(minecraftClient);
        this.enabled = true;
        this.count = 0;
        this.primaryCount = 0;
      }
    } else {
      this.getNetworkHandler(minecraftClient);
    }
  }

  private static double getAmount(TpaHereBotModule tpaHereBotModule) {
    TpaHereBotModule.ensureInitialized();
    return tpaHereBotModule.isWeapon()
        ? tpaHereBotModule.bowRangeSetting.getSecondaryDistance()
        : tpaHereBotModule.attackRadiusSetting.getSecondaryDistance();
  }

  static boolean canId(TpaHereBotModule tpaHereBotModule, Item value) {
    TpaHereBotModule.ensureInitialized();
    if (!(value instanceof BlockItem)) {
      return false;
    }
    String text = Registries.ITEM.getId(value).toString();
    if (tpaHereBotModule.placementSetting.canKrispy("Custom")) {
      for (String text2 : tpaHereBotModule.customBlocksSetting.get()) {
        String text3 = text2.contains(":") ? text2 : "minecraft:" + text2;
        if (text.equals(text3)) {
          return true;
        }
      }
      return false;
    } else {
      String text4;
      switch (tpaHereBotModule.placementSetting.getKrispy()) {
        case "Cobweb":
          text4 = "cobweb";
          break;
        case "Powder Snow":
          text4 = "powder_snow";
          break;
        case "Slime Block":
          text4 = "slime_block";
          break;
        case "Honey Block":
          text4 = "honey_block";
          break;
        case "Obsidian":
          text4 = "obsidian";
          break;
        case "Stone":
          text4 = "stone";
          break;
        case "Oak Planks":
          text4 = "oak_planks";
          break;
        default:
          text4 = "";
      }
      return text.equals("minecraft:" + text4);
    }
  }

  BlockPos getBlockInteractionRange() {
    TpaHereBotModule.ensureInitialized();
    MinecraftClient instance = MinecraftClient.getInstance();
    if (this.enabled) {
      if (this.vec != null
          && instance.world != null
          && instance.player != null
          && instance.currentScreen == null) {
        BlockState blockState = instance.world.getBlockState(this.vec);
        if (blockState.isOf(this.block)) {
          Vec3d eyePos = instance.player.getEyePos();
          if (eyePos.squaredDistanceTo(Vec3d.ofCenter(this.vec))
              <= instance.player.getBlockInteractionRange()
                  * instance.player.getBlockInteractionRange()) {
            return this.vec;
          }
        }
      }
    }
    return null;
  }

  void updateSecondaryEnabled(Entity entity) {
    TpaHereBotModule.ensureInitialized();
    if (this.playerEntity != null) {
      if (entity == this.playerEntity) {
        this.secondaryEnabled = true;
      }
    }
  }

  boolean isEnabled() {
    return this.enabled;
  }

  private void resetSenaryEnabled(
      TpaHereBotModule tpaHereBotModule, MinecraftClient minecraftClient) {
    TpaHereBotModule.ensureInitialized();
    if (this.vec == null) {
      this.getNetworkHandler(minecraftClient);
    } else {
      BlockState blockState = minecraftClient.world.getBlockState(this.vec);
      if (!blockState.isOf(this.block)) {
        if (this.primaryEnabled) {
          minecraftClient.interactionManager.cancelBlockBreaking();
          this.getCode(minecraftClient);
          this.primaryEnabled = false;
        }
        int primaryCount2;
        int intValue = primaryCount2 = this.primaryCount + 1;
        this.primaryCount = primaryCount2;
        if (intValue >= 6) {
          this.getNetworkHandler(minecraftClient);
        }
      } else {
        this.primaryCount = 0;
        if (minecraftClient.currentScreen != null) {
          minecraftClient.interactionManager.cancelBlockBreaking();
          this.getCode(minecraftClient);
          this.primaryEnabled = false;
        } else {
          int count2;
          int intValue2 = count2 = this.count + 1;
          this.count = count2;
          if (intValue2 > 200) {
            this.resetSenaryEnabled();
            this.getNetworkHandler(minecraftClient);
          } else {
            Vec3d eyePos = minecraftClient.player.getEyePos();
            if (eyePos.squaredDistanceTo(Vec3d.ofCenter(this.vec))
                > minecraftClient.player.getBlockInteractionRange()
                    * minecraftClient.player.getBlockInteractionRange()) {
              this.resetSenaryEnabled();
              this.getNetworkHandler(minecraftClient);
            } else {
              int hotbarSize =
                  tpaHereBotModule.getHotbarSize(minecraftClient.player.getInventory());
              if (this.block != Blocks.COBWEB) {
                float floatValue = 0.0F;
                for (int index = 0; index < 9; index++) {
                  ItemStack stack = minecraftClient.player.getInventory().getStack(index);
                  float miningSpeedMultiplier =
                      stack.getMiningSpeedMultiplier(minecraftClient.world.getBlockState(this.vec));
                  if (miningSpeedMultiplier > floatValue) {
                    floatValue = miningSpeedMultiplier;
                    hotbarSize = index;
                  }
                }
              }
              if (hotbarSize < 0) {
                this.resetSenaryEnabled();
              } else {
                this.getInventory(minecraftClient, hotbarSize);
                TpaHereBotModule.getEyePos(minecraftClient.player, Vec3d.ofCenter(this.vec));
                minecraftClient.options.attackKey.setPressed(true);
                if (!this.primaryEnabled) {
                  minecraftClient.interactionManager.attackBlock(this.vec, Direction.UP);
                  this.primaryEnabled = true;
                }
                minecraftClient.player.swingHand(Hand.MAIN_HAND);
              }
            }
          }
        }
      }
    }
  }

  private void getCode(MinecraftClient minecraftClient) {
    TpaHereBotModule.ensureInitialized();
    Key defaultKey = minecraftClient.options.attackKey.getDefaultKey();
    boolean pressed =
        defaultKey.getCategory() == Type.MOUSE
            ? GLFW.glfwGetMouseButton(minecraftClient.getWindow().getHandle(), defaultKey.getCode())
                == 1
            : defaultKey.getCode() >= 0
                && GLFW.glfwGetKey(minecraftClient.getWindow().getHandle(), defaultKey.getCode())
                    == 1;
    minecraftClient.options.attackKey.setPressed(pressed);
  }

  private void getCodeForUseKey(MinecraftClient minecraftClient) {
    TpaHereBotModule.ensureInitialized();
    Key defaultKey = minecraftClient.options.useKey.getDefaultKey();
    boolean pressed =
        defaultKey.getCategory() == Type.MOUSE
            ? GLFW.glfwGetMouseButton(minecraftClient.getWindow().getHandle(), defaultKey.getCode())
                == 1
            : defaultKey.getCode() >= 0
                && GLFW.glfwGetKey(minecraftClient.getWindow().getHandle(), defaultKey.getCode())
                    == 1;
    minecraftClient.options.useKey.setPressed(pressed);
  }

  void isUsingItem(MinecraftClient minecraftClient) {
    TpaHereBotModule.ensureInitialized();
    boolean quinaryEnabled2 = this.quinaryEnabled;
    if (quinaryEnabled2
        && minecraftClient.player != null
        && minecraftClient.interactionManager != null
        && minecraftClient.player.isUsingItem()
        && minecraftClient.player.getActiveItem().isOf(Items.BOW)) {
      minecraftClient.interactionManager.stopUsingItem(minecraftClient.player);
    }
    if (quinaryEnabled2) {
      this.getCodeForUseKey(minecraftClient);
    }
    this.quinaryEnabled = false;
    this.itemUseTime = 0;
  }

  void getNetworkHandler(MinecraftClient minecraftClient) {
    TpaHereBotModule.ensureInitialized();
    this.isUsingItem(minecraftClient);
    if (this.primaryEnabled && minecraftClient.interactionManager != null) {
      minecraftClient.interactionManager.cancelBlockBreaking();
      this.getCode(minecraftClient);
    }
    this.enabled = false;
    this.primaryEnabled = false;
    this.secondaryEnabled = false;
    Object value = null;
    this.playerEntity = (PlayerEntity) value;
    Object value2 = null;
    this.vec = (BlockPos) value2;
    Object value3 = null;
    this.block = (Block) value3;
    if (this.selectedSlot >= 0
        && minecraftClient.player != null
        && minecraftClient.getNetworkHandler() != null) {
      PlayerInventory inventory = minecraftClient.player.getInventory();
      inventory.setSelectedSlot(this.selectedSlot);
      ClientPlayNetworkHandler networkHandler = minecraftClient.getNetworkHandler();
      networkHandler.sendPacket(new UpdateSelectedSlotC2SPacket(this.selectedSlot));
    }
    this.selectedSlot = -1;
    Object value4 = null;
    this.headAccessory = (String) value4;
    Object value5 = null;
    this.val$block = (String) value5;
    this.longValuesByString.clear();
    this.quaternaryEnabled = false;
    this.quaternaryCount = 0;
    this.senaryEnabled = false;
  }
}
