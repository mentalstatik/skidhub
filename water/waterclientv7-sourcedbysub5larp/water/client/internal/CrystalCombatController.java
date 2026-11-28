package water.client.internal;

import it.unimi.dsi.fastutil.ints.IntIterator;
import it.unimi.dsi.fastutil.longs.Long2IntOpenHashMap;
import it.unimi.dsi.fastutil.objects.Object2IntMap.Entry;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.block.Block;
import net.minecraft.block.BlockEntityProvider;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.ShapeContext;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayNetworkHandler;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.network.PlayerListEntry;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import net.minecraft.client.util.InputUtil.Key;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.EnchantmentEffectComponentTypes;
import net.minecraft.component.type.EquippableComponent;
import net.minecraft.enchantment.Enchantment;
import net.minecraft.enchantment.effect.EnchantmentEffectEntry;
import net.minecraft.enchantment.effect.value.AddEnchantmentEffect;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.attribute.EntityAttributeInstance;
import net.minecraft.entity.attribute.EntityAttributeModifier;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.decoration.EndCrystalEntity;
import net.minecraft.entity.effect.StatusEffect;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.item.Item;
import net.minecraft.item.ItemPlacementContext;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.registry.tag.BlockTags;
import net.minecraft.registry.tag.ItemTags;
import net.minecraft.util.ActionResult.Success;
import net.minecraft.util.ActionResult.SwingSource;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;
import org.lwjgl.glfw.GLFW;
import water.client.mixin.ClientPlayerEntityWasSprintingMixin;
import water.client.module.FeatureModule;

@Environment(EnvType.CLIENT)
public final class CrystalCombatController {
  private static final Set<Block> BLOCKS =
      Set.of(
          Blocks.RESPAWN_ANCHOR,
          Blocks.NOTE_BLOCK,
          Blocks.LEVER,
          Blocks.REPEATER,
          Blocks.REDSTONE_WIRE,
          Blocks.CAKE,
          Blocks.COMPOSTER,
          Blocks.DRAGON_EGG);
  private static final Long2IntOpenHashMap LONG2_INT_OPEN_HASH_MAP = new Long2IntOpenHashMap();
  private static float floatValue;

  private CrystalCombatController() {}

  public static boolean isOf(BlockState blockState) {
    return blockState.isOf(Blocks.OBSIDIAN) || blockState.isOf(Blocks.BEDROCK);
  }

  public static Vec3d ofBottomCenter(BlockPos blockPos) {
    return Vec3d.ofBottomCenter(blockPos.up());
  }

  public static Box getBoxAt(BlockPos blockPos) {
    return EntityType.END_CRYSTAL.getDimensions().getBoxAt(ofBottomCenter(blockPos));
  }

  public static boolean canNonSpectatingEntities(World world, BlockPos blockPos, Entity entity) {
    BlockPos pos = blockPos.up();
    for (EndCrystalEntity endCrystalEntity :
        world.getNonSpectatingEntities(EndCrystalEntity.class, new Box(pos))) {
      if (endCrystalEntity != entity && endCrystalEntity.getBlockPos().equals(pos)) {
        return true;
      }
    }
    return false;
  }

  public static boolean canX(World world, BlockPos blockPos, Entity except) {
    BlockPos pos = blockPos.up();
    if (!world.isAir(pos)) {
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
    for (Entity entity : world.getOtherEntities(except, box)) {
      if (entity.isAlive()) {
        return false;
      }
    }
    return true;
  }

  public static BlockPos canX(
      ClientWorld clientWorld,
      ClientPlayerEntity player,
      BlockHitResult hitResult,
      BlockState blockState) {
    BlockPos blockPos = getBlockPos(clientWorld, player, hitResult, blockState);
    return blockPos != null && canX(clientWorld, blockPos, null) ? blockPos : null;
  }

  public static BlockPos getBlockPos(
      ClientWorld clientWorld,
      ClientPlayerEntity player,
      BlockHitResult hitResult,
      BlockState blockState) {
    if (!player.shouldCancelInteraction()) {
      BlockPos blockPos = hitResult.getBlockPos();
      World world = clientWorld;
      BlockPos blockPos3 = blockPos;
      if (isIn(world, blockPos3, blockState)) {
        return null;
      }
    }
    ItemPlacementContext itemPlacementContext =
        new ItemPlacementContext(player, Hand.MAIN_HAND, new ItemStack(Items.OBSIDIAN), hitResult);
    if (!itemPlacementContext.canPlace()) {
      return null;
    } else {
      BlockPos blockPos4 = itemPlacementContext.getBlockPos();
      if (!clientWorld.isOutOfHeightLimit(blockPos4)
          && clientWorld.getWorldBorder().contains(blockPos4)) {
        return !clientWorld.canPlace(
                Blocks.OBSIDIAN.getDefaultState(), blockPos4, ShapeContext.ofPlacement(player))
            ? null
            : blockPos4;
      } else {
        return null;
      }
    }
  }

  private static boolean isIn(World world, BlockPos pos, BlockState blockState) {
    Block block = blockState.getBlock();
    return block instanceof BlockEntityProvider
        || BLOCKS.contains(block)
        || blockState.isIn(BlockTags.DOORS)
        || blockState.isIn(BlockTags.TRAPDOORS)
        || blockState.isIn(BlockTags.FENCE_GATES)
        || blockState.isIn(BlockTags.BUTTONS)
        || blockState.isIn(BlockTags.CAULDRONS)
        || blockState.isIn(BlockTags.CANDLE_CAKES)
        || blockState.isIn(BlockTags.FLOWER_POTS)
        || blockState.createScreenHandlerFactory(world, pos) != null;
  }

  public static int isOf(
      ClientPlayerEntity clientPlayerEntity, Item item, BlockState blockState, int slot) {
    ItemStack mainHandStack = clientPlayerEntity.getMainHandStack();
    if (mainHandStack.isOf(item)) {
      return -2;
    }
    boolean of = clientPlayerEntity.getOffHandStack().isOf(item);
    if (of && isOf(mainHandStack, blockState)) {
      return -2;
    }
    PlayerInventory inventory = clientPlayerEntity.getInventory();
    int intValue = getHotbarSize(inventory, item);
    if (intValue != -1) {
      return intValue;
    }
    if (!of) {
      return -1;
    }
    if (PlayerInventory.isValidHotbarIndex(slot) && isOf(inventory.getStack(slot), blockState)) {
      return slot;
    }
    for (int index = 0; index < PlayerInventory.getHotbarSize(); index++) {
      if (isOf(inventory.getStack(index), blockState)) {
        return index;
      }
    }
    return -1;
  }

  public static boolean isOf(ItemStack itemStack, BlockState blockState) {
    if (itemStack.isEmpty()) {
      return true;
    } else if (!itemStack.contains(DataComponentTypes.CONSUMABLE)
        && !itemStack.contains(DataComponentTypes.BLOCKS_ATTACKS)
        && !itemStack.contains(DataComponentTypes.KINETIC_WEAPON)) {
      EquippableComponent equippableComponent = itemStack.get(DataComponentTypes.EQUIPPABLE);
      return (equippableComponent == null || !equippableComponent.swappable())
          && (itemStack.isIn(ItemTags.SWORDS)
              || itemStack.isOf(Items.MACE)
              || itemStack.isOf(Items.TOTEM_OF_UNDYING)
              || itemStack.isIn(ItemTags.AXES) && isOf(blockState));
    } else {
      return false;
    }
  }

  public static boolean isIn(ItemStack itemStack) {
    return itemStack.isEmpty()
        || itemStack.isIn(ItemTags.SWORDS)
        || itemStack.isIn(ItemTags.AXES)
        || itemStack.isOf(Items.MACE)
        || itemStack.isOf(Items.TOTEM_OF_UNDYING);
  }

  public static int getHotbarSize(PlayerInventory playerInventory, Item item) {
    for (int index = 0; index < PlayerInventory.getHotbarSize(); index++) {
      if (playerInventory.getStack(index).isOf(item)) {
        return index;
      }
    }
    return -1;
  }

  public static boolean isRemoved(
      MinecraftClient minecraftClient, ClientPlayerEntity player, Entity target) {
    if (player != null
        && minecraftClient.interactionManager != null
        && target != null
        && !target.isRemoved()
        && !player.isSpectator()) {
      if (!CombatActionChecks.matchesPlayerEntity(player)
          && CombatActionChecks.isUsingItem(minecraftClient, player)
          && player.isSprinting()
              == ((ClientPlayerEntityWasSprintingMixin) player).water$wasSprinting()) {
        minecraftClient.interactionManager.attackEntity(player, target);
        player.swingHand(Hand.MAIN_HAND);
        return true;
      } else {
        return false;
      }
    } else {
      return false;
    }
  }

  public static boolean canCount(
      MinecraftClient minecraftClient, ClientPlayerEntity player, BlockHitResult hitResult) {
    if (!CombatActionChecks.matchesPlayerEntity(player)
        && CombatActionChecks.isUsingItem(minecraftClient, player)) {
      Hand hand =
          isOf(
                  player.getMainHandStack(),
                  minecraftClient.world.getBlockState(hitResult.getBlockPos()))
              ? Hand.OFF_HAND
              : Hand.MAIN_HAND;
      ItemStack stackInHand = player.getStackInHand(hand);
      if (!stackInHand.isItemEnabled(minecraftClient.world.getEnabledFeatures())) {
        return false;
      }
      int count = stackInHand.getCount();
      if (minecraftClient.interactionManager.interactBlock(player, hand, hitResult)
              instanceof Success success
          && success.swingSource() == SwingSource.CLIENT) {
        player.swingHand(hand);
        if (!stackInHand.isEmpty()
            && (stackInHand.getCount() != count || player.isInCreativeMode())) {
          minecraftClient.gameRenderer.firstPersonRenderer.resetEquipProgress(hand);
        }
      }
      return true;
    } else {
      return false;
    }
  }

  public static int getMainHandStack(ClientPlayerEntity clientPlayerEntity) {
    ItemStack mainHandStack = clientPlayerEntity.getMainHandStack();
    ClientPlayerEntity clientPlayerEntity2 = clientPlayerEntity;
    ClientPlayerEntity clientPlayerEntity3 = clientPlayerEntity;
    if (!isBelowMinimumAttackCharge(clientPlayerEntity3, mainHandStack)
        || !canEnchantments(mainHandStack) && !dealsDamage(clientPlayerEntity, mainHandStack)) {
      PlayerInventory inventory = clientPlayerEntity.getInventory();
      int intValue = -1;
      for (int index = 0; index < PlayerInventory.getHotbarSize(); index++) {
        ItemStack stack = inventory.getStack(index);
        clientPlayerEntity2 = clientPlayerEntity;
        ClientPlayerEntity clientPlayerEntity4 = clientPlayerEntity;
        if (isBelowMinimumAttackCharge(clientPlayerEntity4, stack)) {
          if (canEnchantments(stack)) {
            return index;
          }
          if (intValue == -1 && dealsDamage(clientPlayerEntity, stack)) {
            intValue = index;
          }
        }
      }
      return intValue;
    } else {
      return -2;
    }
  }

  private static boolean isBelowMinimumAttackCharge(
      ClientPlayerEntity clientPlayerEntity, ItemStack stack) {
    return !stack.contains(DataComponentTypes.PIERCING_WEAPON)
        && !clientPlayerEntity.isBelowMinimumAttackCharge(stack, 0);
  }

  public static boolean canEnchantments(ItemStack itemStack) {
    float floatValue2 = 0.0F;
    for (Entry entry : itemStack.getEnchantments().getEnchantmentEntries()) {
      Enchantment enchantment = (Enchantment) ((RegistryEntry) entry.getKey()).value();
      for (EnchantmentEffectEntry enchantmentEffectEntry :
          enchantment.getEffect(EnchantmentEffectComponentTypes.DAMAGE)) {
        if (enchantmentEffectEntry.requirements().isPresent()
            || !(enchantmentEffectEntry.effect()
                instanceof AddEnchantmentEffect addEnchantmentEffect)) {
          return false;
        }
        floatValue2 += addEnchantmentEffect.value().getValue(entry.getIntValue());
      }
    }
    return floatValue2 > 0.0F;
  }

  public static boolean dealsDamage(LivingEntity livingEntity, ItemStack icon) {
    EntityAttributeInstance entityAttributeInstance =
        new EntityAttributeInstance(EntityAttributes.ATTACK_DAMAGE, entityAttributeInstance2 -> {});
    entityAttributeInstance.setBaseValue(
        livingEntity.getAttributeBaseValue(EntityAttributes.ATTACK_DAMAGE));
    for (StatusEffectInstance statusEffectInstance : livingEntity.getStatusEffects()) {
      StatusEffect statusEffect = statusEffectInstance.getEffectType().value();
      int amplifier = statusEffectInstance.getAmplifier();
      statusEffect.forEachAttributeModifier(
          amplifier,
          (registryEntry, modifier) -> {
            RegistryEntry effect = registryEntry;
            removeModifier(entityAttributeInstance, effect, modifier);
          });
    }
    for (EquipmentSlot slot : EquipmentSlot.VALUES) {
      ItemStack itemStack =
          slot == EquipmentSlot.MAINHAND ? icon : livingEntity.getEquippedStack(slot);
      if (!itemStack.isEmpty() && !itemStack.shouldBreak()) {
        itemStack.applyAttributeModifiers(
            slot,
            (registryEntry2, modifier2) -> {
              RegistryEntry effect2 = registryEntry2;
              removeModifier(entityAttributeInstance, effect2, modifier2);
            });
      }
    }
    return (float) entityAttributeInstance.getValue() > 0.0F;
  }

  private static void removeModifier(
      EntityAttributeInstance entityAttributeInstance,
      RegistryEntry effect,
      EntityAttributeModifier modifier) {
    if (EntityAttributes.ATTACK_DAMAGE.equals(effect)) {
      entityAttributeInstance.removeModifier(modifier.id());
      entityAttributeInstance.addTemporaryModifier(modifier);
    }
  }

  public static int clamp(MinecraftClient minecraftClient, ClientPlayerEntity clientPlayerEntity) {
    return MathHelper.clamp(round(minecraftClient, clientPlayerEntity) + 2, 4, 20);
  }

  public static int round(MinecraftClient minecraftClient, ClientPlayerEntity clientPlayerEntity) {
    int intValue;
    if (floatValue > 0.0F) {
      intValue = Math.round(floatValue);
    } else {
      intValue = getNetworkHandler(minecraftClient, clientPlayerEntity) / 50 + 1;
    }
    return intValue;
  }

  public static void getIntValue(ClientPlayerEntity clientPlayerEntity, BlockPos blockPos) {
    var iterator = LONG2_INT_OPEN_HASH_MAP.long2IntEntrySet().iterator();
    while (iterator.hasNext()) {
      int intValue = clientPlayerEntity.age - iterator.next().getIntValue();
      if (intValue < 0 || intValue > 20) {
        iterator.remove();
      }
    }
    LONG2_INT_OPEN_HASH_MAP.put(blockPos.asLong(), clientPlayerEntity.age);
  }

  public static void containsKey(ClientPlayerEntity clientPlayerEntity, BlockPos blockPos) {
    long longValue = blockPos.asLong();
    if (LONG2_INT_OPEN_HASH_MAP.containsKey(longValue)) {
      int intValue = clientPlayerEntity.age - LONG2_INT_OPEN_HASH_MAP.remove(longValue);
      if (intValue > 0 && intValue <= 20) {
        floatValue = (floatValue > 0.0F ? floatValue + (intValue - floatValue) * 0.25F : intValue);
      }
    }
  }

  public static boolean containsKey(
      ClientPlayerEntity clientPlayerEntity, BlockPos blockPos, int intValue) {
    long longValue = blockPos.asLong();
    if (LONG2_INT_OPEN_HASH_MAP.containsKey(longValue)) {
      int intValue2 = LONG2_INT_OPEN_HASH_MAP.get(longValue);
      if (matchesClientPlayerEntity(clientPlayerEntity, intValue2, intValue)) {
        return true;
      }
    }
    return false;
  }

  public static boolean matchesClientPlayerEntity(
      ClientPlayerEntity clientPlayerEntity, int intValue) {
    IntIterator iterator = LONG2_INT_OPEN_HASH_MAP.values().iterator();
    while (iterator.hasNext()) {
      int intValue2 = iterator.next();
      if (matchesClientPlayerEntity(clientPlayerEntity, intValue2, intValue)) {
        return true;
      }
    }
    return false;
  }

  public static List<Box> getBoundingBox(ClientPlayerEntity clientPlayerEntity, int intValue) {
    ArrayList arrayList = new ArrayList();
    for (EndCrystalEntity endCrystalEntity :
        clientPlayerEntity
            .getEntityWorld()
            .getNonSpectatingEntities(
                EndCrystalEntity.class, clientPlayerEntity.getBoundingBox().expand(12.0))) {
      if (endCrystalEntity.isAlive()) {
        arrayList.add(endCrystalEntity.getBoundingBox());
      }
    }
    for (it.unimi.dsi.fastutil.longs.Long2IntMap.Entry entry :
        LONG2_INT_OPEN_HASH_MAP.long2IntEntrySet()) {
      int intValue2 = entry.getIntValue();
      if (matchesClientPlayerEntity(clientPlayerEntity, intValue2, intValue)) {
        arrayList.add(getBoxAt(BlockPos.fromLong(entry.getLongKey())));
      }
    }
    FeatureModule.ensureInitialized();
    return arrayList;
  }

  private static boolean matchesClientPlayerEntity(
      ClientPlayerEntity clientPlayerEntity, int intValue, int intValue2) {
    int intValue3 = clientPlayerEntity.age - intValue;
    return intValue3 >= 0 && intValue3 < intValue2;
  }

  public static void clear() {
    LONG2_INT_OPEN_HASH_MAP.clear();
    floatValue = 0.0F;
  }

  private static int getNetworkHandler(
      MinecraftClient minecraftClient, ClientPlayerEntity clientPlayerEntity) {
    ClientPlayNetworkHandler networkHandler = minecraftClient.getNetworkHandler();
    if (networkHandler == null) {
      return 0;
    }
    PlayerListEntry playerListEntry =
        networkHandler.getPlayerListEntry(clientPlayerEntity.getUuid());
    return playerListEntry == null ? 0 : Math.max(playerListEntry.getLatency(), 0);
  }

  public static boolean canWindow(MinecraftClient minecraftClient, KeyBinding keyBinding) {
    Key key;
    try {
      key = InputUtil.fromTranslationKey(keyBinding.getBoundKeyTranslationKey());
    } catch (IllegalArgumentException failure) {
      return false;
    }
    int code = key.getCode();
    if (code < 0) {
      return false;
    }
    boolean flag;
    switch (key.getCategory()) {
      case MOUSE:
        flag = GLFW.glfwGetMouseButton(minecraftClient.getWindow().getHandle(), code) == 1;
        break;
      case KEYSYM:
        flag = InputUtil.isKeyPressed(minecraftClient.getWindow(), code);
        break;
      default:
        flag = false;
    }
    return flag;
  }
}
