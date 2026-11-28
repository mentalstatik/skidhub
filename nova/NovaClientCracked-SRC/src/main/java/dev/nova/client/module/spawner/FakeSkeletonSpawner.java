package dev.nova.client.module.spawner;

import dev.nova.client.render.NovaHud;
import dev.nova.client.util.ItemStackLookup;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.ShulkerBoxBlock;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.block.entity.MobSpawnerBlockEntity;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.component.ComponentType;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.ContainerComponent;
import net.minecraft.component.type.LoreComponent;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.ItemEntity;
import net.minecraft.entity.Entity.RemovalReason;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.inventory.SimpleInventory;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.registry.Registries;
import net.minecraft.screen.GenericContainerScreenHandler;
import net.minecraft.screen.ScreenHandlerType;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;
import net.minecraft.text.MutableText;
import net.minecraft.text.Style;
import net.minecraft.text.Text;
import net.minecraft.text.TextColor;
import net.minecraft.util.Formatting;
import net.minecraft.util.Hand;
import net.minecraft.util.Identifier;
import net.minecraft.util.Rarity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.World;

public final class FakeSkeletonSpawner {
   private static final FakeSkeletonSpawner a;
   private static final int U = 45;
   private static final int P = 64;
   private static final long Y = 650L;
   private static final long S = 7500L;
   private static final long e = 500L;
   private static final long k = 3L;
   private static final double G = 0.45;
   private static final double g = 0.55;
   private static final double N = 35.2;
   private static final double E = 70.0;
   private static final double W = 0.271875;
   private static final TextColor C = TextColor.fromRgb(65408);
   private static final TextColor H = TextColor.fromRgb(7566195);
   private static final String b = "$82.5";
   private static final String B = "minecraft:cobblestone_slab";
   private static final String recoveredState = "cud2:no_legacy_source";
   private static final Pattern A = Pattern.compile("(?i)^/?(?:crsell|fakesell)\\s*$");
   private static final Pattern D = Pattern.compile("(?!)");
   private static final String Q = "ᴀʙᴄᴅᴇꜰɢʜɪᴊᴋʟᴍɴᴏᴘǫʀsᴛᴜᴠᴡxʏᴢ";
   private static final ThreadLocal<Boolean> O = ThreadLocal.withInitial(() -> Boolean.FALSE);
   private static final ThreadLocal<Boolean> i = ThreadLocal.withInitial(() -> Boolean.FALSE);
   private final Map<Long, FakeSkeletonSpawner.State2> f;
   private final Map<Long, FakeSkeletonSpawner.Snapshot2> c;
   private final Map<Long, MobSpawnerBlockEntity> h;
   private final Map<Long, BlockState> K;
   private final Set<BlockEntity> d;
   private final Set<ItemStack> L;
   private final List<FakeSkeletonSpawner.Snapshot3> M;
   private final List<FakeSkeletonSpawner.Snapshot> j;
   private final ArrayDeque<FakeSkeletonSpawner.State3> Z;
   private BlockPos X;
   private SimpleInventory I;
   private int J;
   private int T;
   private long F;
   private long V;
   private long R;

   private FakeSkeletonSpawner() {
      HashMap var1 = new HashMap();
      this.f = var1;
      HashMap var2 = new HashMap();
      this.c = var2;
      HashMap var3 = new HashMap();
      this.h = var3;
      HashMap var4 = new HashMap();
      this.K = var4;
      IdentityHashMap var5 = new IdentityHashMap();
      this.d = Collections.newSetFromMap(var5);
      IdentityHashMap var6 = new IdentityHashMap();
      this.L = Collections.newSetFromMap(var6);
      ArrayList var7 = new ArrayList();
      this.M = var7;
      ArrayList var8 = new ArrayList();
      this.j = var8;
      ArrayDeque var9 = new ArrayDeque();
      this.Z = var9;
      this.F = Long.MIN_VALUE;
   }

   public static FakeSkeletonSpawner D() {
      return a;
   }

   public boolean N() {
      ItemStackLookup var1 = ItemStackLookup.J();
      boolean var2;
      if (var1 != null && var1.H() && !Boolean.TRUE.equals(O.get())) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   public void A(Runnable var1) {
      if (var1 != null) {
         boolean var2 = Boolean.TRUE.equals(O.get());
         O.set(Boolean.TRUE);

         try {
            var1.run();
         } catch (Throwable var4) {
            O.set(var2);
            throw var4;
         }

         O.set(var2);
      }
   }

   public boolean A(String var1) {
      if (var1 != null && this.N()) {
         String var2 = var1.trim();
         Matcher var3 = D.matcher(var2);
         if (var3.matches()) {
            ItemStackLookup var4 = ItemStackLookup.J();
            if (var4 != null) {
               var4.A(var3.group(1));
               this.A(B("Fake skeleton spawner item set to " + var4.C(), Formatting.RED));
            }

            return true;
         } else if (A.matcher(var2).matches()) {
            this.A();
            return true;
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   public boolean F(ItemStack var1) {
      boolean var2;
      if (!this.N() || var1 == null || var1.isEmpty() || !var1.isOf(this.C()) && !this.C(var1)) {
         var2 = false;
      } else {
         var2 = true;
      }

      return var2;
   }

   public boolean B(ItemStack var1) {
      boolean var2;
      if (this.F(var1) && !this.D(var1)) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   public Item C() {
      ItemStackLookup var1 = ItemStackLookup.J();
      String var3;
      if (var1 == null) {
         var3 = "minecraft:cobblestone_slab";
      } else {
         var3 = var1.C();
      }

      String var4;
      if (var3 != null && !var3.isBlank()) {
         var4 = var3.trim();
      } else {
         var4 = "minecraft:cobblestone_slab";
      }

      Identifier var2 = Identifier.tryParse(var4);
      if (var2 == null) {
         return Items.IRON_CHAIN;
      }

      Item var5 = Items.IRON_CHAIN;
      return Registries.ITEM.getOptionalValue(var2).orElse(var5);
   }

   public boolean B(BlockState var1) {
      if (this.N() && var1 != null) {
         Item var2 = this.C();
         boolean var3;
         if ((!(var2 instanceof BlockItem) || !var1.isOf(((BlockItem)var2).getBlock())) && !this.C(var1)) {
            var3 = false;
         } else {
            var3 = true;
         }

         return var3;
      } else {
         return false;
      }
   }

   private boolean C(ItemStack var1) {
      boolean var2;
      if (this.P() && var1.isOf(Items.IRON_CHAIN)) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   private boolean C(BlockState var1) {
      boolean var2;
      if (this.P() && var1.isOf(Blocks.IRON_CHAIN)) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   private boolean P() {
      ItemStackLookup var1 = ItemStackLookup.J();
      boolean var2;
      if (var1 != null && "cud2:no_legacy_source".equals(var1.C())) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   public boolean A(BlockState var1) {
      return this.N() && var1 != null ? var1.isOf(Blocks.SPAWNER) : false;
   }

   public boolean A(BlockState var1, PlayerEntity var2) {
      if (this.N() && var1 != null && var2 != null && !var2.isSneaking()) {
         boolean var3;
         if (!var1.isOf(Blocks.ENDER_CHEST)
            && !var1.isOf(Blocks.CHEST)
            && !var1.isOf(Blocks.TRAPPED_CHEST)
            && !var1.isOf(Blocks.BARREL)
            && !(var1.getBlock() instanceof ShulkerBoxBlock)) {
            var3 = false;
         } else {
            var3 = true;
         }

         return var3;
      } else {
         return false;
      }
   }

   public void B(BlockPos var1, BlockState var2) {
      if (var1 != null) {
         if (!Boolean.TRUE.equals(i.get())) {
            long var4 = var1.asLong();
            if (var2 == null || var2.isAir()) {
               Object var16 = this.f.remove(var4);
               Object var17 = this.c.remove(var4);
               Object var18 = this.K.remove(var4);
               this.A(var4);
               if (var1.equals(this.X)) {
                  this.X = null;
               }
            } else if (this.N()) {
               Object var9 = this.c.remove(var4);
               Object var10 = this.f.get(var4);
               if ((FakeSkeletonSpawner.State2)var10 == null || !this.B(var2) && !var2.isOf(Blocks.SPAWNER)) {
                  if ((FakeSkeletonSpawner.Snapshot2)var9 == null || !this.B(var2) && !var2.isOf(Blocks.SPAWNER)) {
                     if ((FakeSkeletonSpawner.State2)var10 != null || (FakeSkeletonSpawner.Snapshot2)var9 != null) {
                        Object var11 = this.f.remove(var4);
                        Object var12 = this.c.remove(var4);
                        Object var13 = this.K.remove(var4);
                        this.A(var4);
                        this.A(var1);
                     }
                  } else {
                     long var6 = System.currentTimeMillis();
                     int var8 = Math.max(1, ((FakeSkeletonSpawner.Snapshot2)var9).component1);
                     Map var14 = this.f;
                     Long var19 = var4;
                     FakeSkeletonSpawner.State2 var3 = new FakeSkeletonSpawner.State2(var6, var8);
                     Object var15 = var14.put(var19, var3);
                     if (((FakeSkeletonSpawner.Snapshot2)var9).component1 > 1) {
                        this.A(((FakeSkeletonSpawner.Snapshot2)var9).component2, ((FakeSkeletonSpawner.Snapshot2)var9).component1);
                     }

                     this.E(var1);
                     this.A(var1);
                  }
               } else {
                  this.A(var1);
               }
            }
         }
      }
   }

   public boolean D(PlayerEntity var1, Hand var2) {
      return this.F(this.B(var1, var2));
   }

   public ItemStack C(PlayerEntity var1, Hand var2) {
      ItemStack var3 = this.B(var1, var2);
      if (!this.F(var3)) {
         return var3;
      }

      int var4 = this.D(this.A(var1, var2));
      if (var4 <= 0) {
         return var3;
      }

      if (var4 >= var3.getCount()) {
         return ItemStack.EMPTY;
      }

      ItemStack var5 = var3.copy();
      var5.setCount(var3.getCount() - var4);
      return var5;
   }

   private ItemStack B(PlayerEntity var1, Hand var2) {
      if (var1 != null && var2 != null) {
         if (var2 == Hand.MAIN_HAND) {
            PlayerInventory var3 = var1.getInventory();
            int var4 = var3.getSelectedSlot();
            if (var4 >= 0 && var4 < var3.getMainStacks().size()) {
               return (ItemStack)var3.getMainStacks().get(var4);
            }
         }

         return var1.getStackInHand(var2);
      } else {
         return ItemStack.EMPTY;
      }
   }

   public void A(BlockPos var1, ItemStack var2, Hand var3, boolean var4) {
      if (this.F(var2) && var1 != null) {
         int var10;
         if (var4) {
            var10 = var2.getCount();
         } else {
            var10 = 1;
         }

         int var6 = Math.max(1, var10);
         int var7 = this.A(var3);
         Map var8 = this.c;
         Long var11 = var1.asLong();
         FakeSkeletonSpawner.Snapshot2 var5 = new FakeSkeletonSpawner.Snapshot2(var6, var7);
         Object var9 = var8.put(var11, var5);
      }
   }

   public boolean B(BlockPos var1, ItemStack var2, Hand var3, boolean var4) {
      if (this.F(var2) && var1 != null && var2.getCount() > 0) {
         long var6 = var1.asLong();
         int var14;
         if (var4) {
            var14 = var2.getCount();
         } else {
            var14 = 1;
         }

         int var8 = Math.max(1, var14);
         Object var9 = this.f.get(var6);
         if ((FakeSkeletonSpawner.State2)var9 == null) {
            Map var10 = this.f;
            Long var13 = var6;
            FakeSkeletonSpawner.State2 var5 = new FakeSkeletonSpawner.State2(System.currentTimeMillis(), var8);
            Object var11 = var10.put(var13, var5);
         } else {
            ((FakeSkeletonSpawner.State2)var9).D += var8;
         }

         Object var12 = this.c.remove(var6);
         this.A(this.A(var3), var8);
         this.I(var1);
         this.E(var1);
         this.A(var1);
         return true;
      } else {
         return false;
      }
   }

   public boolean A(BlockPos var1, ItemStack var2, Hand var3) {
      if (this.F(var2) && var1 != null && var2.getCount() > 0) {
         Object var5 = this.f.get(var1.asLong());
         if ((FakeSkeletonSpawner.State2)var5 == null) {
            return false;
         }

         int var4 = Math.max(1, var2.getCount());
         ((FakeSkeletonSpawner.State2)var5).D += var4;
         this.A(this.A(var3), var4);
         this.I(var1);
         NovaHud.A(((FakeSkeletonSpawner.State2)var5).D);
         return true;
      } else {
         return false;
      }
   }

   public boolean F(BlockPos var1) {
      if (this.N() && var1 != null && this.L(var1)) {
         if (this.f.get(var1.asLong()) == null) {
            return false;
         }

         this.K(var1);
         this.G(var1);
         this.A(var1);
         return true;
      } else {
         return false;
      }
   }

   public boolean A(BlockPos var1, Direction var2) {
      if (this.N() && var1 != null && this.L(var1)) {
         Object var5 = this.f.get(var1.asLong());
         if ((FakeSkeletonSpawner.State2)var5 == null) {
            this.O();
            return false;
         }

         long var3 = System.currentTimeMillis();
         if (this.F != var1.asLong() || this.V <= 0L) {
            this.K(var1);
         }

         if (var3 - this.R >= 180L) {
            this.G(var1);
            this.B(var1, var2);
            this.R = var3;
         }

         if (var3 - this.V < 650L) {
            return true;
         }

         this.A(var1, (FakeSkeletonSpawner.State2)var5);
         return true;
      } else {
         this.O();
         return false;
      }
   }

   public void J(BlockPos var1) {
      if (this.N() && var1 != null && this.L(var1)) {
         if (this.f.get(var1.asLong()) != null) {
            this.B(var1);
         }
      }
   }

   public boolean L(BlockPos var1) {
      boolean var2;
      if (this.N() && var1 != null && this.f.containsKey(var1.asLong())) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   public boolean A(BlockPos var1, BlockState var2) {
      boolean var3;
      if (this.L(var1) && this.B(var2)) {
         var3 = true;
      } else {
         var3 = false;
      }

      return var3;
   }

   public BlockState C(BlockPos var1, BlockState var2) {
      if (this.L(var1)) {
         var2 = Blocks.SPAWNER.getDefaultState();
      }

      return var2;
   }

   public MobSpawnerBlockEntity A(World var1, BlockPos var2) {
      if (this.L(var2) && var1 != null) {
         long var3 = var2.asLong();
         Object var7 = this.h.computeIfAbsent(var3, var3x -> {
            MobSpawnerBlockEntity var4 = new MobSpawnerBlockEntity(var2, Blocks.SPAWNER.getDefaultState());
            var4.setWorld(var1);
            var4.setEntityType(EntityType.SKELETON, var1.getRandom());
            boolean var5x = this.d.add(var4);
            return var4;
         });
         ((MobSpawnerBlockEntity)var7).setWorld(var1);
         Object var8 = this.f.get(var3);
         long var5 = var1.getTime();
         if ((FakeSkeletonSpawner.State2)var8 != null && (((FakeSkeletonSpawner.State2)var8).A < 0L || var5 - ((FakeSkeletonSpawner.State2)var8).A >= 3L)) {
            ((FakeSkeletonSpawner.State2)var8).A = var5;
            MobSpawnerBlockEntity.clientTick(var1, var2, Blocks.SPAWNER.getDefaultState(), (MobSpawnerBlockEntity)var7);
         }

         return (MobSpawnerBlockEntity)var7;
      } else {
         return null;
      }
   }

   public List<BlockEntity> A(World var1) {
      ArrayList var2 = new ArrayList();
      if (this.N() && var1 != null) {
         Iterator var3 = this.f.keySet().iterator();

         while (true) {
            boolean var7 = var3.hasNext();
            if (!var7) {
               return var2;
            }

            Object var8 = var3.next();
            long var4 = (Long)var8;
            BlockPos var10 = BlockPos.fromLong(var4);
            MobSpawnerBlockEntity var6 = this.A(var1, var10);
            if (var6 != null) {
               boolean var9 = var2.add(var6);
            }
         }
      } else {
         return var2;
      }
   }

   public boolean A(BlockEntity var1) {
      boolean var2;
      if (var1 != null && this.d.contains(var1)) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   public void G() {
      MinecraftClient var1 = MinecraftClient.getInstance();
      if (var1 != null) {
         var1.execute(() -> {
            if (var1.world != null) {
               ArrayList var2 = new ArrayList<>(this.f.keySet());
               if (!this.N()) {
                  Iterator var3 = var2.iterator();

                  while (true) {
                     boolean var6 = var3.hasNext();
                     if (!var6) {
                        break;
                     }

                     Object var7 = var3.next();
                     long var4 = (Long)var7;
                     BlockPos var10 = BlockPos.fromLong(var4);
                     this.A(var10, true);
                  }
               } else {
                  Iterator var12 = var2.iterator();

                  while (true) {
                     boolean var8 = var12.hasNext();
                     if (!var8) {
                        break;
                     }

                     Object var9 = var12.next();
                     long var13 = (Long)var9;
                     BlockPos var11 = BlockPos.fromLong(var13);
                     this.E(var11);
                  }
               }
            }
         });
      }
   }

   public void J() {
      MinecraftClient var1 = MinecraftClient.getInstance();
      if (var1 != null && var1.world != null) {
         this.A(var1);
         if (this.N()) {
            ClientWorld var2 = var1.world;
            long var3 = var1.world.getTime();
            ArrayList var5 = new ArrayList<>(this.f.keySet());
            Iterator var6 = var5.iterator();

            while (true) {
               boolean var10 = var6.hasNext();
               if (!var10) {
                  return;
               }

               Object var11 = var6.next();
               long var7 = (Long)var11;
               BlockPos var9 = BlockPos.fromLong(var7);
               Map var12 = this.f;
               Long var17 = var7;
               boolean var13 = var12.containsKey(var17);
               if (var13) {
                  BlockState var14 = this.A(var2, var9);
                  Block var18 = Blocks.SPAWNER;
                  boolean var15 = var14.isOf(var18);
                  if (!var15) {
                     this.E(var9);
                  }

                  MobSpawnerBlockEntity var16 = this.A((World)var2, var9);
                  this.A(var2, var9, var7, var3);
               }
            }
         }
      }
   }

   private void A(long var1) {
      Object var3 = this.h.remove(var1);
      if ((MobSpawnerBlockEntity)var3 != null) {
         boolean var4 = this.d.remove((MobSpawnerBlockEntity)var3);
         ((MobSpawnerBlockEntity)var3).markRemoved();
      }
   }

   public boolean A(ItemEntity var1) {
      if (this.N() && var1 != null && this.F(var1.getStack())) {
         long var2 = System.currentTimeMillis();
         Iterator var4 = this.M.iterator();

         while (true) {
            boolean var11 = var4.hasNext();
            if (!var11) {
               return false;
            }

            Object var12 = var4.next();
            long var21 = ((FakeSkeletonSpawner.Snapshot3)var12).component2;
            if (var2 > var21) {
               var4.remove();
            } else {
               double var13 = var1.getX();
               BlockPos var23 = ((FakeSkeletonSpawner.Snapshot3)var12).component1;
               int var24 = var23.getX();
               double var25 = var24 + 0.5;
               double var9 = var13 - var25;
               double var15 = var9 * var9;
               double var27 = var1.getY();
               BlockPos var35 = ((FakeSkeletonSpawner.Snapshot3)var12).component1;
               int var36 = var35.getY();
               double var37 = var36 + 0.5;
               double var7 = var27 - var37;
               double var29 = var7 * var7;
               double var17 = var15 + var29;
               double var31 = var1.getZ();
               BlockPos var39 = ((FakeSkeletonSpawner.Snapshot3)var12).component1;
               int var40 = var39.getZ();
               double var41 = var40 + 0.5;
               double var5 = var31 - var41;
               double var33 = var5 * var5;
               double var19 = var17 + var33;
               if (var19 <= 9.0) {
                  return true;
               }
            }
         }
      } else {
         return false;
      }
   }

   public ItemStack A(PlayerInventory var1, int var2, ItemStack var3) {
      if (var1 == null || var3 == null) {
         return var3;
      }

      if (!var3.isEmpty() && this.F(var3)) {
         int var4 = this.D(var2);
         if (var4 <= 0) {
            return var3;
         }

         if (var4 >= var3.getCount()) {
            return ItemStack.EMPTY;
         }

         ItemStack var5 = var3.copy();
         var5.setCount(var3.getCount() - var4);
         return var5;
      } else {
         return var3;
      }
   }

   public ItemStack A(PlayerInventory var1, ItemStack var2) {
      return var1 == null ? var2 : this.A(var1, var1.getSelectedSlot(), var2);
   }

   public ItemStack G(ItemStack var1) {
      if (!this.B(var1)) {
         return var1;
      }

      ItemStack var2 = new ItemStack(Items.SPAWNER, Math.max(1, var1.getCount()));
      Object var4 = var2.set(DataComponentTypes.CUSTOM_NAME, this.M());
      List var3 = this.H(var1.getCount());
      if (!var3.isEmpty()) {
         ComponentType var7 = DataComponentTypes.LORE;
         LoreComponent var8 = new LoreComponent(var3);
         Object var5 = var2.set(var7, var8);
      }

      if (this.H()) {
         Object var6 = var2.set(DataComponentTypes.ENCHANTMENT_GLINT_OVERRIDE, true);
      }

      return var2;
   }

   public Text K() {
      return B("Spawner", Formatting.LIGHT_PURPLE);
   }

   public Text M() {
      return B("Spawner", Formatting.LIGHT_PURPLE);
   }

   public List<Text> L() {
      return this.H(1);
   }

   public List<Text> B() {
      ArrayList var1 = new ArrayList();
      boolean var2 = var1.add(this.K());
      boolean var3 = var1.addAll(this.L());
      return var1;
   }

   public List<Text> A(ItemStack var1, List<Text> var2) {
      if (this.A(var1) && var2 != null && !var2.isEmpty()) {
         ArrayList var3 = new ArrayList(var2.size());
         boolean var4 = false;
         Iterator var5 = var2.iterator();

         while (true) {
            boolean var6 = var5.hasNext();
            if (!var6) {
               return var3;
            }

            Object var7 = var5.next();
            if (!var4) {
               boolean var8 = B((Text)var7);
               if (var8) {
                  Formatting var13 = Formatting.GRAY;
                  MutableText var11 = B("Worth: ", var13);
                  String var14 = this.E(var1);
                  TextColor var16 = TextColor.fromRgb(65280);
                  MutableText var15 = B(var14, var16);
                  MutableText var12 = var11.append(var15);
                  boolean var9 = var3.add(var12);
                  var4 = true;
                  continue;
               }
            }

            boolean var10 = var3.add((Text)var7);
         }
      } else {
         return var2;
      }
   }

   private boolean A(ItemStack var1) {
      if (this.N() && var1 != null && !var1.isEmpty()) {
         Item var2 = var1.getItem();
         if (var2 instanceof BlockItem && ((BlockItem)var2).getBlock() instanceof ShulkerBoxBlock) {
            Object var4 = var1.get(DataComponentTypes.CONTAINER);
            if ((ContainerComponent)var4 == null) {
               return false;
            }

            Iterator var3 = ((ContainerComponent)var4).iterateNonEmpty().iterator();

            boolean var7;
            do {
               boolean var5 = var3.hasNext();
               if (!var5) {
                  return false;
               }

               Object var6 = var3.next();
               var7 = this.F((ItemStack)var6);
            } while (!var7);

            return true;
         }
      }

      return false;
   }

   private static boolean B(Text var0) {
      boolean var1;
      if (var0 != null && var0.getString().trim().toLowerCase(Locale.ROOT).startsWith("worth:")) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public boolean H() {
      return false;
   }

   public void E() {
      this.C(this.X);
   }

   public void C(BlockPos var1) {
      MinecraftClient var2 = MinecraftClient.getInstance();
      if (var2 != null && var2.player != null) {
         System.out.println("[FakeSkeletonTooltipPatch] active class=coremods.casinorigger.client.fake.spawner.FakeSkeletonSpawner method=openSpawnerGui");
         this.X = var1;
         long var3 = this.O(var1);
         int var5 = this.D(var1);
         FakeSkeletonSpawner.State var6 = this.A(var3, var5);
         String var12;
         if (var5 == 1) {
            var12 = "";
         } else {
            var12 = "s";
         }

         String var7 = var5 + " " + C("skeleton spawner" + var12);
         SimpleInventory var8 = new SimpleInventory(54);
         int var10 = A(var8, A(var8, 0, Items.BONE, var6.A, 45), Items.ARROW, var6.D, 45);
         var8.setStack(
            48,
            A(
               Items.GOLD_INGOT.getDefaultStack(),
               Text.literal("Sell All").setStyle(Style.EMPTY.withColor(Formatting.WHITE).withItalic(false).withBold(false)),
               List.of(Text.literal("Click to sell all loot").setStyle(Style.EMPTY.withColor(Formatting.GRAY).withItalic(true).withBold(false)))
            )
         );
         ItemStack var13 = Items.SKELETON_SKULL.getDefaultStack();
         String var15;
         if (var5 == 1) {
            var15 = "";
         } else {
            var15 = "S";
         }

         TextColor var14 = C;
         TextColor var16 = C;
         var8.setStack(49, A(var13, A(var5 + " SKELETON SPAWNER" + var15, var14), List.of(B("(" + this.A(var6) + "% filled)", var16))));
         var8.setStack(
            50,
            A(
               Items.DROPPER.getDefaultStack(),
               Text.literal("Drop Loot").setStyle(Style.EMPTY.withColor(Formatting.WHITE).withItalic(false).withBold(false)),
               List.of(Text.literal("Click to drop all loot on the page").setStyle(Style.EMPTY.withColor(Formatting.GRAY).withItalic(true).withBold(false)))
            )
         );
         GenericContainerScreenHandler var9 = new GenericContainerScreenHandler(ScreenHandlerType.GENERIC_9X6, 0, var2.player.getInventory(), var8, 6);
         this.I = var8;
         SpawnerInventoryScreen var11 = new SpawnerInventoryScreen(var9, var2.player.getInventory(), B(var7, H));
         var2.setScreen(var11);
      }
   }

   public void A() {
      MinecraftClient var1 = MinecraftClient.getInstance();
      if (var1 != null && var1.player != null) {
         SimpleInventory var2 = new SimpleInventory(54);
         var2.setStack(45, A(Items.HOPPER.getDefaultStack(), A("sell items", Formatting.GREEN), List.of(B("Place items above", Formatting.WHITE))));
         var2.setStack(
            49,
            A(
               Items.GOLD_INGOT.getDefaultStack(),
               A("sell all", Formatting.RED),
               List.of(B("Skeleton spawners are returned when this menu closes.", Formatting.WHITE))
            )
         );
         var2.setStack(53, A(Items.BARRIER.getDefaultStack(), A("close", Formatting.RED), List.of(B("Close", Formatting.WHITE))));
         GenericContainerScreenHandler var3 = new GenericContainerScreenHandler(ScreenHandlerType.GENERIC_9X6, 0, var1.player.getInventory(), var2, 6);
         SpawnerStorageScreen var4 = new SpawnerStorageScreen(var3, var1.player.getInventory(), A("sell", Formatting.DARK_GRAY), var2);
         var1.setScreen(var4);
      }
   }

   public void A(SimpleInventory var1) {
      MinecraftClient var3 = MinecraftClient.getInstance();
      if (var3 != null && var3.player != null && var1 != null) {
         PlayerInventory var4 = var3.player.getInventory();

         for (int var5 = 0; var5 < 45; var5++) {
            ItemStack var6 = var1.getStack(var5);
            boolean var7 = var6.isEmpty();
            if (!var7) {
               ItemStack var9 = var6.copy();
               boolean var8 = var4.insertStack(var9);
               ItemStack var2 = ItemStack.EMPTY;
               var1.setStack(var5, var2);
            }
         }
      }
   }

   public boolean F(int var1) {
      if (var1 >= 0 && var1 < 45) {
         this.C(var1);
         return true;
      }

      boolean var2;
      if (var1 != 48 && var1 != 50 && var1 != 49) {
         var2 = false;
      } else {
         var2 = true;
      }

      return var2;
   }

   public boolean G(int var1) {
      boolean var2;
      if (var1 >= 45 && var1 <= 53) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   private long O(BlockPos var1) {
      long var2 = System.currentTimeMillis();
      return var1 == null ? var2 : this.f.computeIfAbsent(var1.asLong(), var2x -> new FakeSkeletonSpawner.State2(var2, 1)).F;
   }

   private int D(BlockPos var1) {
      if (var1 == null) {
         return 1;
      }

      Object var2 = this.f.get(var1.asLong());
      int var3;
      if ((FakeSkeletonSpawner.State2)var2 == null) {
         var3 = 1;
      } else {
         var3 = Math.max(1, ((FakeSkeletonSpawner.State2)var2).D);
      }

      return var3;
   }

   private FakeSkeletonSpawner.State A(long var1, int var3) {
      double var4 = B(var3);
      FakeSkeletonSpawner.State2 var8;
      if (this.X == null) {
         var8 = null;
      } else {
         var8 = this.f.get(this.X.asLong());
      }

      int var10;
      if (var8 == null) {
         var10 = 0;
      } else {
         var10 = var8.E;
      }

      int var6 = Math.max(0, (int)Math.floor(Math.max(System.currentTimeMillis() - var1 - 30000L, 0L) / 60000.0 * var4) - var10);
      int var9;
      if (var8 == null) {
         var9 = 0;
      } else {
         var9 = var8.B;
      }

      return new FakeSkeletonSpawner.State(var6, Math.max(0, var6 - var9), var4);
   }

   private static double B(int var0) {
      return Math.max(1, var0) * 2.033333333333333;
   }

   private void C(int var1) {
      MinecraftClient var2 = MinecraftClient.getInstance();
      if (var2 != null && var2.player != null && this.I != null && var1 >= 0 && var1 < 45) {
         ItemStack var3 = this.I.getStack(var1);
         if (var3 != null && !var3.isEmpty()) {
            ItemStack var4 = var3.copy();
            int var5 = Math.max(0, Math.max(0, var4.getCount()) - B(var2.player.getInventory(), var4));
            if (var5 > 0) {
               this.A(var3, var5);
               int var6 = Math.max(0, var3.getCount() - var5);
               if (var6 <= 0) {
                  this.I.setStack(var1, ItemStack.EMPTY);
               } else {
                  var3.setCount(var6);
                  this.I.setStack(var1, var3);
               }

               this.I.markDirty();
            }
         }
      }
   }

   private static int A(SimpleInventory var0, int var1, Item var2, int var3, int var4) {
      int var7 = Math.max(0, var3);

      while (var7 > 0 && var1 < var4) {
         int var6 = Math.min(64, var7);
         ItemStack var5 = new ItemStack(var2, var6);
         var0.setStack(var1, var5);
         int var8 = var7 - var6;
         var7 = var8;
         var1++;
      }

      return var1;
   }

   private String I(int var1) {
      if (var1 >= 64) {
         int var2 = var1 / 64;
         int var3 = var1 % 64;
         String var4;
         if (var3 == 0) {
            var4 = var2 + " stacks";
         } else {
            var4 = var2 + " stacks " + var3;
         }

         return var4;
      } else {
         return Integer.toString(var1);
      }
   }

   private int A(FakeSkeletonSpawner.State var1) {
      return Math.max(0, Math.min(100, Math.round((Math.max(0, var1.A) + Math.max(0, var1.D)) * 100.0F / 2880)));
   }

   private void B(BlockPos var1) {
      List var3 = this.M;
      FakeSkeletonSpawner.Snapshot3 var2 = new FakeSkeletonSpawner.Snapshot3(var1.toImmutable(), System.currentTimeMillis() + 7500L);
      boolean var4 = var3.add(var2);
   }

   private void A(BlockPos var1, FakeSkeletonSpawner.State2 var2) {
      if (var1 != null && var2 != null) {
         int var3 = Math.min(64, Math.max(1, var2.D));
         this.B(var1);
         int var4 = this.E(var3);
         this.H(var1);
         if (var2.D > var3) {
            var2.D -= var3;
            this.A(var1);
            long var5 = System.currentTimeMillis();
            this.V = var5;
            this.R = var5;
         } else {
            this.M(var1);
            this.O();
         }
      } else {
         this.O();
      }
   }

   private void M(BlockPos var1) {
      if (var1 != null) {
         long var2 = var1.asLong();
         Object var4 = this.f.remove(var2);
         Object var5 = this.c.remove(var2);
         if (var1.equals(this.X)) {
            this.X = null;
         }

         this.A(var1, true);
      }
   }

   private void K(BlockPos var1) {
      long var2 = var1.asLong();
      if (this.F != var2 || this.V <= 0L) {
         this.F = var2;
         this.V = System.currentTimeMillis();
         this.R = 0L;
      }
   }

   private void O() {
      this.F = Long.MIN_VALUE;
      this.V = 0L;
      this.R = 0L;
   }

   private void I(BlockPos var1) {
      this.A(var1, SoundEvents.BLOCK_SPAWNER_PLACE, 1.0F, 0.8F);
   }

   private void G(BlockPos var1) {
      this.A(var1, SoundEvents.BLOCK_SPAWNER_HIT, 0.45F, 1.0F);
   }

   private void H(BlockPos var1) {
      this.A(var1, SoundEvents.BLOCK_SPAWNER_BREAK, 1.0F, 0.8F);
      MinecraftClient var2 = MinecraftClient.getInstance();
      if (var2 != null && var2.world != null && var1 != null) {
         var2.world.addBlockBreakParticles(var1, Blocks.SPAWNER.getDefaultState());
      }
   }

   private void B(BlockPos var1, Direction var2) {
      MinecraftClient var3 = MinecraftClient.getInstance();
      if (var3 != null && var3.world != null && var1 != null && var2 != null) {
         var3.world.spawnBlockBreakingParticle(var1, var2);
      }
   }

   private void N(BlockPos var1) {
      MinecraftClient var2 = MinecraftClient.getInstance();
      if (var2 != null && var2.world != null && var1 != null) {
         BlockState var3 = var2.world.getBlockState(var1);
         ClientWorld var8 = var2.world;
         int var11;
         if (var2.player == null) {
            var11 = -1;
         } else {
            var11 = var2.player.getId();
         }

         var8.setBlockBreakingInfo(var11, var1, -1);
         var2.world.updateListeners(var1, Blocks.SPAWNER.getDefaultState(), var3, 3);
         var2.world.scheduleBlockRerenderIfNeeded(var1, Blocks.SPAWNER.getDefaultState(), var3);
         var2.world.scheduleBlockRenders(var1.getX(), var1.getY(), var1.getZ());
         Direction[] var4 = Direction.values();

         for (int var5 = 0; var5 < var4.length; var5++) {
            Direction var9 = var4[var5];
            Direction var6 = var9;
            Direction var12 = var6;
            BlockPos var7 = var1.offset(var12);
            ClientWorld var10 = var2.world;
            int var13 = var7.getX();
            int var14 = var7.getY();
            int var15 = var7.getZ();
            var10.scheduleBlockRenders(var13, var14, var15);
         }
      }
   }

   private void E(BlockPos var1) {
      MinecraftClient var2 = MinecraftClient.getInstance();
      if (var2 != null && var2.world != null && var1 != null && this.f.containsKey(var1.asLong())) {
         ClientWorld var3 = var2.world;
         long var4 = var1.asLong();
         BlockState var6 = this.A(var3, var1);
         Object var9 = this.K.putIfAbsent(var4, var6);
         BlockState var7 = Blocks.SPAWNER.getDefaultState();
         this.A(var3, var1, var7);
         MobSpawnerBlockEntity var8 = this.A((World)var3, var1);
         if (var8 != null) {
            var8.setWorld(var3);
            var3.addBlockEntity(var8);
         }

         var3.updateListeners(var1, var6, var7, 3);
         var3.scheduleBlockRerenderIfNeeded(var1, var6, var7);
         this.A(var1);
      }
   }

   private void A(ClientWorld var1, BlockPos var2, long var3, long var5) {
      Object var18 = this.f.get(var3);
      if ((FakeSkeletonSpawner.State2)var18 != null && var5 - ((FakeSkeletonSpawner.State2)var18).C >= 4L) {
         ((FakeSkeletonSpawner.State2)var18).C = var5 + Math.floorMod(var3, 3L);
         Random var7 = var1.getRandom();
         double var8 = var2.getX() + 0.5 + (var7.nextDouble() - 0.5) * 0.46;
         double var10 = var2.getY() + 0.36 + var7.nextDouble() * 0.34;
         double var12 = var2.getZ() + 0.5 + (var7.nextDouble() - 0.5) * 0.46;
         double var14 = (var7.nextDouble() - 0.5) * 0.012;
         double var16 = (var7.nextDouble() - 0.5) * 0.012;
         var1.addParticleClient(ParticleTypes.SMALL_FLAME, var8, var10, var12, var14, 0.006 + var7.nextDouble() * 0.012, var16);
         if (var7.nextInt(5) == 0) {
            var1.addParticleClient(ParticleTypes.SMOKE, var8, var10 + 0.03, var12, var14 * 0.5, 0.006, var16 * 0.5);
         }
      }
   }

   private void A(BlockPos var1, boolean var2) {
      MinecraftClient var4 = MinecraftClient.getInstance();
      if (var4 != null && var4.world != null && var1 != null) {
         ClientWorld var5 = var4.world;
         long var6 = var1.asLong();
         Block var3 = Blocks.AIR;
         Object var9 = this.K.getOrDefault(var6, var3.getDefaultState());
         BlockState var8 = this.A(var5, var1);
         this.A(var6);
         var5.removeBlockEntity(var1);
         this.A(var5, var1, (BlockState)var9);
         var5.updateListeners(var1, var8, (BlockState)var9, 3);
         var5.scheduleBlockRerenderIfNeeded(var1, var8, (BlockState)var9);
         this.A(var1);
         if (var2) {
            Object var10 = this.K.remove(var6);
         }
      }
   }

   private BlockState A(ClientWorld var1, BlockPos var2) {
      boolean var3 = Boolean.TRUE.equals(O.get());
      O.set(Boolean.TRUE);

      BlockState var4;
      try {
         var4 = var1.getBlockState(var2);
      } catch (Throwable var6) {
         O.set(var3);
         throw var6;
      }

      O.set(var3);
      return var4;
   }

   private void A(ClientWorld var1, BlockPos var2, BlockState var3) {
      boolean var4 = Boolean.TRUE.equals(i.get());
      boolean var5 = Boolean.TRUE.equals(O.get());
      i.set(Boolean.TRUE);
      O.set(Boolean.TRUE);

      try {
         boolean var7 = var1.setBlockState(var2, var3, 3, 512);
      } catch (Throwable var8) {
         O.set(var5);
         i.set(var4);
         throw var8;
      }

      O.set(var5);
      i.set(var4);
   }

   private void A(BlockPos var1, SoundEvent var2, float var3, float var4) {
      MinecraftClient var5 = MinecraftClient.getInstance();
      if (var5 != null && var5.world != null && var1 != null && var2 != null) {
         var5.world.playSoundClient(var1.getX() + 0.5, var1.getY() + 0.5, var1.getZ() + 0.5, var2, SoundCategory.BLOCKS, var3, var4, false);
      }
   }

   private void A(BlockPos var1) {
      MinecraftClient var2 = MinecraftClient.getInstance();
      if (var2 != null && var2.world != null && var1 != null) {
         var2.world.scheduleBlockRenders(var1.getX(), var1.getY(), var1.getZ());
         Direction[] var3 = Direction.values();

         for (int var4 = 0; var4 < var3.length; var4++) {
            Direction var7 = var3[var4];
            Direction var5 = var7;
            Direction var9 = var5;
            BlockPos var6 = var1.offset(var9);
            ClientWorld var8 = var2.world;
            int var10 = var6.getX();
            int var11 = var6.getY();
            int var12 = var6.getZ();
            var8.scheduleBlockRenders(var10, var11, var12);
         }
      }
   }

   private int A(Hand var1) {
      MinecraftClient var2 = MinecraftClient.getInstance();
      return var2 != null && var2.player != null ? this.A(var2.player, var1) : 0;
   }

   private int A(PlayerEntity var1, Hand var2) {
      if (var1 == null) {
         return 0;
      } else {
         return var2 == Hand.OFF_HAND ? 40 : var1.getInventory().getSelectedSlot();
      }
   }

   private void A(int var1, int var2) {
      if (var1 >= 0 && var2 > 0) {
         ArrayDeque var4 = this.Z;
         FakeSkeletonSpawner.State3 var3 = new FakeSkeletonSpawner.State3(var1, var2);
         var4.addLast(var3);
      }
   }

   private int E(int var1) {
      int var2 = Math.max(0, var1);
      int var3 = 0;

      while (var2 > 0) {
         ArrayDeque var4 = this.Z;
         boolean var5 = var4.isEmpty();
         if (var5) {
            break;
         }

         ArrayDeque var6 = this.Z;
         Object var7 = var6.peekFirst();
         int var8 = ((FakeSkeletonSpawner.State3)var7).A;
         if (var8 <= var2) {
            int var14 = ((FakeSkeletonSpawner.State3)var7).A;
            int var9 = var2 - var14;
            var2 = var9;
            int var15 = ((FakeSkeletonSpawner.State3)var7).A;
            int var10 = var3 + var15;
            var3 = var10;
            ArrayDeque var11 = this.Z;
            Object var12 = var11.removeFirst();
         } else {
            int var13 = var3 + var2;
            var3 = var13;
            int var16 = ((FakeSkeletonSpawner.State3)var7).A;
            int var17 = var16 - var2;
            ((FakeSkeletonSpawner.State3)var7).A = var17;
            var2 = 0;
         }
      }

      return var3;
   }

   private int D(int var1) {
      int var2 = 0;
      Iterator var3 = this.Z.iterator();

      while (true) {
         boolean var4 = var3.hasNext();
         if (!var4) {
            return var2;
         }

         Object var5 = var3.next();
         int var6 = ((FakeSkeletonSpawner.State3)var5).B;
         if (var6 == var1) {
            int var8 = ((FakeSkeletonSpawner.State3)var5).A;
            int var7 = var2 + var8;
            var2 = var7;
         }
      }
   }

   private void A(Text var1) {
      MinecraftClient var2 = MinecraftClient.getInstance();
      if (var2 != null && var2.player != null) {
         var2.player.sendMessage(var1, false);
      }
   }

   public boolean A(boolean var1) {
      MinecraftClient var2 = MinecraftClient.getInstance();
      if (var2 != null && var2.player != null && var2.world != null) {
         PlayerInventory var3 = var2.player.getInventory();
         int var4 = var3.getSelectedSlot();
         ItemStack var5 = A(var3, var4);
         if (var5 != null && !var5.isEmpty()) {
            boolean var6 = var5.isOf(Items.BONE);
            boolean var7 = var5.isOf(Items.ARROW);
            if (!var6 && !var7) {
               return false;
            }

            int var12;
            if (var6) {
               var12 = this.J;
            } else {
               var12 = this.T;
            }

            if (var12 <= 0) {
               return false;
            }

            int var13;
            if (var1) {
               var13 = var5.getCount();
            } else {
               var13 = 1;
            }

            int var8 = Math.min(Math.max(1, var13), Math.min(var5.getCount(), var12));
            ItemStack var9 = var5.copy();
            var9.setCount(var8);
            int var10 = Math.max(0, var5.getCount() - var8);
            if (var10 <= 0) {
               var3.setStack(var4, ItemStack.EMPTY);
            } else {
               var5.setCount(var10);
               var3.setStack(var4, var5);
            }

            var3.markDirty();
            if (var6) {
               this.J = Math.max(0, this.J - var8);
            } else {
               this.T = Math.max(0, this.T - var8);
            }

            ItemEntity var11 = this.A(var9, var2.world);
            return true;
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   private void A(ItemStack var1, int var2) {
      if (var1 != null && !var1.isEmpty() && var2 > 0) {
         FakeSkeletonSpawner.State2 var3;
         if (this.X == null) {
            var3 = null;
         } else {
            var3 = this.f.get(this.X.asLong());
         }

         if (var1.isOf(Items.BONE)) {
            this.J += var2;
            if (var3 != null) {
               var3.E += var2;
            }
         } else {
            if (var1.isOf(Items.ARROW)) {
               this.T += var2;
               if (var3 != null) {
                  var3.B += var2;
               }
            }
         }
      }
   }

   private boolean D(ItemStack var1) {
      return var1 != null && !var1.isEmpty() ? this.L.contains(var1) : false;
   }

   private static int B(PlayerInventory var0, ItemStack var1) {
      if (var0 != null && var1 != null && !var1.isEmpty()) {
         int var3 = Math.max(0, var1.getCount());

         for (int var2 = 0; var2 < 36 && var3 > 0; var2++) {
            ItemStack var21 = A(var0, var2);
            if (var21 != null) {
               boolean var9 = var21.isEmpty();
               if (!var9) {
                  Item var12 = var1.getItem();
                  boolean var10 = var21.isOf(var12);
                  if (var10) {
                     int var16 = var21.getCount();
                     int var13 = 64 - var16;
                     int var19 = Math.max(0, var13);
                     if (var19 > 0) {
                        int var6 = Math.min(var19, var3);
                        int var14 = var21.getCount();
                        int var15 = var14 + var6;
                        var21.setCount(var15);
                        var0.setStack(var2, var21);
                        int var11 = var3 - var6;
                        var3 = var11;
                     }
                  }
               }
            }
         }

         while (var3 > 0) {
            int var17 = -1;
            int var5 = 0;

            while (var5 < 36) {
               ItemStack var4 = A(var0, var5);
               if (var4 != null) {
                  boolean var7 = var4.isEmpty();
                  if (!var7) {
                     var5++;
                     continue;
                  }
               }

               var17 = var5;
               break;
            }

            if (var17 < 0) {
               break;
            }

            int var20 = Math.min(64, var3);
            ItemStack var18 = var1.copy();
            var18.setCount(var20);
            var0.setStack(var17, var18);
            int var8 = var3 - var20;
            var3 = var8;
         }

         var0.markDirty();
         return Math.max(0, var3);
      } else {
         return 0;
      }
   }

   private static ItemStack A(PlayerInventory var0, int var1) {
      return var0 != null && var1 >= 0 && var1 < var0.getMainStacks().size() ? (ItemStack)var0.getMainStacks().get(var1) : ItemStack.EMPTY;
   }

   private ItemEntity A(ItemStack var1, ClientWorld var2) {
      MinecraftClient var3 = MinecraftClient.getInstance();
      if (var3 != null && var3.player != null && var2 != null && var1 != null && !var1.isEmpty()) {
         boolean var7 = this.L.add(var1);
         double var12 = var3.player.getX();
         double var14 = var3.player.getZ();
         ItemStack var16 = var1.copy();
         ItemEntity var4 = new ItemEntity(var2, var12, var3.player.getY() + 0.9, var14, var16);
         boolean var8 = this.L.add(var4.getStack());
         float var5 = var3.player.getPitch() * (float) (Math.PI / 180.0);
         float var6 = var3.player.getYaw() * (float) (Math.PI / 180.0);
         var4.setVelocity(
            MathHelper.sin(var6) * MathHelper.cos(var5) * 0.3F, MathHelper.sin(var5) * 0.3F + 0.1F, MathHelper.cos(var6) * MathHelper.cos(var5) * 0.3F
         );
         var2.addEntity(var4);
         List var9 = this.j;
         FakeSkeletonSpawner.Snapshot var11 = new FakeSkeletonSpawner.Snapshot(var4, System.currentTimeMillis() + 500L);
         boolean var10 = var9.add(var11);
         return var4;
      } else {
         return null;
      }
   }

   private void A(MinecraftClient var1) {
      if (var1 != null && var1.player != null && var1.world != null && !this.j.isEmpty()) {
         Iterator var2 = this.j.iterator();

         while (true) {
            boolean var9 = var2.hasNext();
            if (!var9) {
               return;
            }

            Object var10 = var2.next();
            ItemEntity var3 = ((FakeSkeletonSpawner.Snapshot)var10).component1();
            if (var3 != null) {
               boolean var11 = var3.isAlive();
               if (var11) {
                  long var12 = System.currentTimeMillis();
                  long var30 = ((FakeSkeletonSpawner.Snapshot)var10).component2();
                  if (var12 >= var30) {
                     ClientPlayerEntity var20 = var1.player;
                     float var14 = var3.distanceTo(var20);
                     if (!(var14 > 2.25)) {
                        ItemStack var4 = var3.getStack();
                        if (var4 != null) {
                           boolean var15 = var4.isEmpty();
                           if (!var15) {
                              int var5 = var4.getCount();
                              ItemStack var6 = var4.copy();
                              ClientPlayerEntity var16 = var1.player;
                              PlayerInventory var17 = var16.getInventory();
                              int var7 = B(var17, var6);
                              int var21 = var5 - var7;
                              int var8 = Math.max(0, var21);
                              if (var8 > 0) {
                                 Item var22 = Items.BONE;
                                 boolean var18 = var4.isOf(var22);
                                 if (var18) {
                                    int var23 = this.J;
                                    int var24 = var23 + var8;
                                    this.J = var24;
                                 } else {
                                    Item var26 = Items.ARROW;
                                    boolean var19 = var4.isOf(var26);
                                    if (var19) {
                                       int var27 = this.T;
                                       int var28 = var27 + var8;
                                       this.T = var28;
                                    }
                                 }
                              }

                              if (var7 <= 0) {
                                 RemovalReason var25 = RemovalReason.KILLED;
                                 var3.remove(var25);
                                 var2.remove();
                              } else {
                                 var4.setCount(var7);
                                 var3.setStack(var4);
                              }
                              continue;
                           }
                        }

                        RemovalReason var29 = RemovalReason.KILLED;
                        var3.remove(var29);
                        var2.remove();
                     }
                  }
                  continue;
               }
            }

            var2.remove();
         }
      }
   }

   private static ItemStack A(ItemStack var0, Text var1, List<Text> var2) {
      Object var3 = var0.set(DataComponentTypes.CUSTOM_NAME, var1);
      Object var4 = var0.set(DataComponentTypes.RARITY, Rarity.COMMON);
      if (var2 != null && !var2.isEmpty()) {
         ComponentType var6 = DataComponentTypes.LORE;
         LoreComponent var7 = new LoreComponent(var2);
         Object var5 = var0.set(var6, var7);
      }

      return var0;
   }

   private static Text A(String var0, Formatting var1) {
      return B(C(var0), var1);
   }

   private static Text A(String var0, TextColor var1) {
      return B(C(var0), var1);
   }

   private static MutableText B(String var0, Formatting var1) {
      return Text.literal(var0).setStyle(Style.EMPTY.withFormatting(var1).withItalic(false));
   }

   private static MutableText B(String var0, TextColor var1) {
      return Text.literal(var0).setStyle(Style.EMPTY.withColor(var1).withItalic(false));
   }

   private static String C(String var0) {
      StringBuilder var1 = new StringBuilder();
      int var2 = 0;

      while (true) {
         int var7 = var0.length();
         if (var2 >= var7) {
            return var1.toString();
         }

         char var3 = var0.charAt(var2);
         if (var3 >= 'A' && var3 <= 'Z') {
            int var10 = var3 - 'A';
            char var8 = "ᴀʙᴄᴅᴇꜰɢʜɪᴊᴋʟᴍɴᴏᴘǫʀsᴛᴜᴠᴡxʏᴢ".charAt(var10);
            StringBuilder var4 = var1.append(var8);
         } else if (var3 >= 'a' && var3 <= 'z') {
            int var11 = var3 - 'a';
            char var9 = "ᴀʙᴄᴅᴇꜰɢʜɪᴊᴋʟᴍɴᴏᴘǫʀsᴛᴜᴠᴡxʏᴢ".charAt(var11);
            StringBuilder var5 = var1.append(var9);
         } else {
            StringBuilder var6 = var1.append(var3);
         }

         var2++;
      }
   }

   private static Text D(String var0) {
      if (var0 != null && !var0.isEmpty()) {
         MutableText var1 = Text.empty();
         Style var2 = Style.EMPTY.withItalic(false);
         StringBuilder var3 = new StringBuilder();
         int var4 = 0;

         while (true) {
            int var22 = var0.length();
            if (var4 >= var22) {
               A(var1, var3, var2);
               return var1;
            }

            label64: {
               char var5 = var0.charAt(var4);
               if (var5 == 167 || var5 == '&') {
                  int var8 = var4 + 1;
                  int var23 = var0.length();
                  if (var8 < var23) {
                     if (var5 == '&') {
                        int var9 = var4 + 7;
                        int var24 = var0.length();
                        if (var9 < var24) {
                           int var25 = var4 + 1;
                           char var10 = var0.charAt(var25);
                           if (var10 == '#') {
                              int var26 = var4 + 2;
                              int var35 = var4 + 8;
                              String var11 = var0.substring(var26, var35);
                              Integer var6 = B(var11);
                              if (var6 != null) {
                                 A(var1, var3, var2);
                                 int var27 = var6;
                                 TextColor var28 = TextColor.fromRgb(var27);
                                 Style var12 = var2.withColor(var28);
                                 Boolean var29 = false;
                                 Style var13 = var12.withItalic(var29);
                                 var2 = var13;
                                 var4 += 7;
                                 break label64;
                              }
                           }
                        }
                     }

                     int var30 = var4 + 1;
                     char var14 = var0.charAt(var30);
                     Formatting var7 = Formatting.byCode(var14);
                     if (var7 != null) {
                        A(var1, var3, var2);
                        Formatting var31 = Formatting.RESET;
                        Style var19;
                        if (var7 == var31) {
                           Style var20 = Style.EMPTY;
                           Boolean var34 = false;
                           var19 = var20.withItalic(var34);
                        } else {
                           boolean var15 = var7.isColor();
                           if (var15) {
                              Style var16 = Style.EMPTY;
                              Style var17 = var16.withFormatting(var7);
                              Boolean var32 = false;
                              var19 = var17.withItalic(var32);
                           } else {
                              Style var18 = var2.withFormatting(var7);
                              Boolean var33 = false;
                              var19 = var18.withItalic(var33);
                           }
                        }

                        var2 = var19;
                        var4++;
                        break label64;
                     }
                  }
               }

               StringBuilder var21 = var3.append(var5);
            }

            var4++;
         }
      } else {
         return Text.empty();
      }
   }

   private static void A(MutableText var0, StringBuilder var1, Style var2) {
      if (var1.length() != 0) {
         MutableText var3 = var0.append(Text.literal(var1.toString()).setStyle(var2));
         var1.setLength(0);
      }
   }

   private static Integer B(String var0) {
      try {
         return Integer.parseInt(var0, 16);
      } catch (NumberFormatException var3) {
         return null;
      }
   }

   public List H(int var1) {
      Formatting var2 = Formatting.WHITE;
      return List.of(
         B("Skeleton", Formatting.YELLOW),
         B("~ ", TextColor.fromRgb(5592405)).append(B("$", TextColor.fromRgb(65280))).append(B(A(var1).substring(1), var2)),
         Text.empty(),
         B("Interact with Spawn Egg:", Formatting.GRAY),
         B(" Sets Mob Type", Formatting.BLUE)
      );
   }

   private String E(ItemStack var1) {
      int var2 = 0;
      Object var4 = var1.get(DataComponentTypes.CONTAINER);
      if ((ContainerComponent)var4 == null) {
         return "$0";
      }

      Iterator var3 = ((ContainerComponent)var4).iterateNonEmpty().iterator();

      while (true) {
         boolean var5 = var3.hasNext();
         if (!var5) {
            return A(var2);
         }

         Object var6 = var3.next();
         boolean var7 = this.F((ItemStack)var6);
         if (var7) {
            int var9 = ((ItemStack)var6).getCount();
            int var8 = var2 + var9;
            var2 = var8;
         }
      }
   }

   public List<Text> J(int var1) {
      ArrayList var2 = new ArrayList();
      boolean var3 = var2.add(this.K());
      boolean var4 = var2.addAll(this.H(var1));
      return var2;
   }

   private static String A(int var0) {
      int var1 = Math.max(0, var0);
      if (var1 < 1000) {
         return "$" + var1 + "K";
      } else {
         int var2 = var1 / 10;
         if (var2 % 100 != 0) {
            return var2 % 10 != 0 ? "$" + var2 / 100 + "." + var2 % 100 + "M" : "$" + var2 / 100 + "." + var2 / 10 % 10 + "M";
         } else {
            return "$" + var2 / 100 + "M";
         }
      }
   }

   static {
      FakeSkeletonSpawner var0 = new FakeSkeletonSpawner();
      a = var0;
   }

   private static final class Snapshot {
      private final ItemEntity component1;
      private final long component2;

      private Snapshot(ItemEntity component1, long component2) {
         this.component1 = component1;
         this.component2 = component2;
      }

      public ItemEntity component1() { return this.component1; }

      public long component2() { return this.component2; }

      @Override public final boolean equals(Object candidate) {
         if (this == candidate) return true;
         if (candidate == null || candidate.getClass() != Snapshot.class) return false;
         Snapshot other = (Snapshot) candidate;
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
         StringBuilder text = new StringBuilder("Snapshot[");
         text.append("component1=").append((Object) this.component1);
         text.append(", component2=").append((Object) this.component2);
         return text.append(']').toString();
      }

   }

   private static final class Snapshot2 {
      private final int component1;
      private final int component2;

      private Snapshot2(int component1, int component2) {
         this.component1 = component1;
         this.component2 = component2;
      }

      public int component1() { return this.component1; }

      public int component2() { return this.component2; }

      @Override public final boolean equals(Object candidate) {
         if (this == candidate) return true;
         if (candidate == null || candidate.getClass() != Snapshot2.class) return false;
         Snapshot2 other = (Snapshot2) candidate;
         return this.component1 == other.component1
            && this.component2 == other.component2;
      }

      @Override public final int hashCode() {
         int hash = 0;
         hash = 31 * hash + Integer.hashCode(this.component1);
         hash = 31 * hash + Integer.hashCode(this.component2);
         return hash;
      }

      @Override public final String toString() {
         StringBuilder text = new StringBuilder("Snapshot2[");
         text.append("component1=").append((Object) this.component1);
         text.append(", component2=").append((Object) this.component2);
         return text.append(']').toString();
      }

   }

   private static final class Snapshot3 {
      private final BlockPos component1;
      private final long component2;

      private Snapshot3(BlockPos component1, long component2) {
         this.component1 = component1;
         this.component2 = component2;
      }

      public BlockPos component1() { return this.component1; }

      public long component2() { return this.component2; }

      @Override public final boolean equals(Object candidate) {
         if (this == candidate) return true;
         if (candidate == null || candidate.getClass() != Snapshot3.class) return false;
         Snapshot3 other = (Snapshot3) candidate;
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
         StringBuilder text = new StringBuilder("Snapshot3[");
         text.append("component1=").append((Object) this.component1);
         text.append(", component2=").append((Object) this.component2);
         return text.append(']').toString();
      }

   }

   public static final class State {
      public final int A;
      public final int D;
      public final int C;
      public final double B;

      public State(int var1, int var2, double var3) {
         this.A = var1;
         this.D = var2;
         this.C = (int)Math.ceil(var1 / 64.0);
         this.B = var3;
      }
   }

   private static final class State2 {
      private final long F;
      private int D;
      private int E;
      private int B;
      private long A = -1L;
      private long C = -1L;

      private State2(long var1, int var3) {
         this.F = var1;
         this.D = var3;
      }
   }

   private static final class State3 {
      private final int B;
      private int A;

      private State3(int var1, int var2) {
         this.B = var1;
         this.A = var2;
      }
   }
}
