package dev.larp.addon.hook;

import com.mojang.authlib.GameProfile;
import dev.larp.addon.mixin.CameraAccess;
import dev.larp.addon.mixin.InGameHudInvoker;
import dev.larp.addon.mixin.LivingEntityAccess;
import dev.larp.addon.modules.AmethystChunkFinder;
import dev.larp.addon.modules.AutoSneak;
import dev.larp.addon.modules.AutoTrident;
import dev.larp.addon.modules.FakeRoles;
import dev.larp.addon.modules.LarpFreecam;
import dev.larp.addon.modules.Protect;
import dev.larp.addon.modules.StatsChanger;
import dev.larp.addon.modules.SwingSpeed;
import dev.larp.addon.util.NameMode;
import java.util.Iterator;
import java.util.Optional;
import java.util.concurrent.CompletableFuture;
import java.util.function.Supplier;
import meteordevelopment.meteorclient.MeteorClient;
import meteordevelopment.meteorclient.systems.modules.Modules;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.hud.InGameHud;
import net.minecraft.client.input.KeyboardInput;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.network.PlayerListEntry;
import net.minecraft.client.render.Camera;
import net.minecraft.client.render.RenderTickCounter;
import net.minecraft.client.util.DefaultSkinHelper;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.entity.player.SkinTextures;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.scoreboard.ScoreboardObjective;
import net.minecraft.screen.slot.Slot;
import net.minecraft.text.MutableText;
import net.minecraft.text.Text;
import net.minecraft.util.PlayerInput;
import net.minecraft.world.chunk.WorldChunk;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

public final class MixinHooks {
   private MixinHooks() {
   }

   public static void e(InGameHud var0, DrawContext var1, int var2, int var3, RenderTickCounter var4, PlayerEntity var5, ItemStack var6, int var7) {
      Protect var33;
      if (Modules.get() == null) {
         var33 = null;
      } else {
         var33 = Modules.get().get(Protect.class);
      }

      NameMode var21;
      if (var33 == null) {
         var21 = NameMode.None;
      } else {
         var21 = var33.inv();
      }

      if (var21 == NameMode.None) {
         ((InGameHudInvoker)var0).larp$renderHotbarItem(var1, var2, var3, var4, var5, var6, var7);
      } else {
         boolean var32;
         label31: {
            if (!var6.isEmpty()) {
               ItemStack var37 = var5.getInventory().getSelectedStack();
               if (var6 == var37) {
                  var32 = true;
                  break label31;
               }
            }

            var32 = false;
         }

         if (var21 == NameMode.Scramble) {
            ItemStack var42;
            if (var32) {
               var42 = var6;
            } else {
               var42 = new ItemStack(Items.TOTEM_OF_UNDYING);
            }

            var1.drawItem(var5, var42, var2, var3, var7);
            return;
         }
      }
   }

   public static void i(float var0, CallbackInfoReturnable<Float> var1) {
      if (freecam() != null) {
         var1.setReturnValue(var0);
      }
   }

   public static void b(KeyboardInput var0) {
      if (Modules.get() != null) {
         AutoSneak var15 = Modules.get().get(AutoSneak.class);
         if (var15 != null) {
            if (!var15.shouldSneak()) {
               return;
            }

            PlayerInput var12 = var0.playerInput;
            boolean var24 = var12.forward();
            boolean var25 = var12.backward();
            boolean var26 = var12.left();
            boolean var27 = var12.right();
            boolean var28 = var12.jump();
            boolean var29 = var12.sprint();
            PlayerInput var23 = new PlayerInput(var24, var25, var26, var27, var28, true, var29);
            var0.playerInput = var23;
            return;
         }
      }
   }

   public static void s(GameProfile var0, CallbackInfoReturnable<CompletableFuture<Optional<SkinTextures>>> var1) {
      SkinTextures var5 = fake(var0);
      if (var5 != null) {
         CompletableFuture var9 = CompletableFuture.completedFuture(Optional.of(var5));
         var1.setReturnValue(var9);
      }
   }

   public static void c(CallbackInfoReturnable<WorldChunk> var0) {
      WorldChunk var6 = var0.getReturnValue();
      if (var6 != null && Modules.get() != null) {
         AmethystChunkFinder var11 = Modules.get().get(AmethystChunkFinder.class);
         if (var11 != null && var11.isActive()) {
            var11.scanChunk(var6);
            return;
         }
      }
   }

   public static void n(LivingEntity var0, CallbackInfo var1) {
      MinecraftClient var3 = MinecraftClient.getInstance();
      if (var0 == var3.player) {
         if (Modules.get() == null) {
            return;
         }

         SwingSpeed var8 = Modules.get().get(SwingSpeed.class);
         if (var8 != null && var8.isActive()) {
            if (!var8.smoothMining.get()) {
               return;
            }

            if (var0.handSwinging && var0.handSwingTicks >= 0 && var0.handSwingTicks < ((LivingEntityAccess)var0).larp$getHandSwingDuration()) {
               var1.cancel();
               return;
            }
         }
      }
   }

   public static void h(Camera var0, float var1) {
      LarpFreecam var2 = freecam();
      if (var2 != null) {
         ((CameraAccess)var0).larp$setThirdPerson(true);
         ((CameraAccess)var0).larp$setRotation((float)var2.getYaw(var1), (float)var2.getPitch(var1));
         ((CameraAccess)var0).larp$setPos(var2.getX(var1), var2.getY(var1), var2.getZ(var1));
      }
   }

   public static Text f(ScoreboardObjective var0) {
      Text var6 = var0.getDisplayName();
      FakeRoles var14;
      if (Modules.get() == null) {
         var14 = null;
      } else {
         var14 = Modules.get().get(FakeRoles.class);
      }

      return var14 != null && var14.isActive() ? var14.decorate(var6, "") : var6;
   }

   public static void l(Entity var0, CallbackInfoReturnable<Boolean> var1) {
      if (!var1.getReturnValue()) {
         MinecraftClient var3 = MeteorClient.mc;
         if (var0 != var3.player) {
            return;
         }

         if (Modules.get() == null) {
            return;
         }

         AutoTrident var13 = Modules.get().get(AutoTrident.class);
         if (var13 != null) {
            if (!var13.rainAnywhere()) {
               return;
            }

            ClientWorld var5 = MeteorClient.mc.world;
            if (var5 != null) {
               if (!var5.isRaining()) {
                  return;
               }

               if (!var5.isSkyVisible(MeteorClient.mc.player.getBlockPos())) {
                  return;
               }

               var1.setReturnValue(true);
               return;
            }
         }
      }
   }

   public static void d(DrawContext var0, Slot var1, CallbackInfo var2) {
      if (Modules.get() != null) {
         Protect var13 = Modules.get().get(Protect.class);
         if (var13 == null) {
            return;
         }

         NameMode var16 = var13.inv();
         if (var16 == NameMode.None) {
            return;
         }

         if (!(var1.inventory instanceof PlayerInventory)) {
            return;
         }

         if (var1.getIndex() == 40) {
            return;
         }

         ItemStack var24 = var1.getStack();
         ClientPlayerEntity var9 = MinecraftClient.getInstance().player;
         boolean var36;
         if (var9 != null && var1.getIndex() == var9.getInventory().getSelectedSlot()) {
            var36 = true;
         } else {
            var36 = false;
         }

         if (var16 == NameMode.Scramble) {
            ItemStack var46;
            if (var36 && !var24.isEmpty()) {
               var46 = var24;
            } else {
               var46 = new ItemStack(Items.TOTEM_OF_UNDYING);
            }

            int var48 = var1.x;
            int var50 = var1.y;
            var0.drawItem(var46, var48, var50);
            var2.cancel();
            return;
         }

         if (!var24.isEmpty()) {
            var2.cancel();
            return;
         }
      }
   }

   public static void m(LivingEntity var0, CallbackInfoReturnable<Integer> var1) {
      MinecraftClient var3 = MinecraftClient.getInstance();
      if (var0 == var3.player) {
         if (Modules.get() == null) {
            return;
         }

         SwingSpeed var8 = Modules.get().get(SwingSpeed.class);
         if (var8 != null && var8.isActive()) {
            Integer var18 = var8.duration.get();
            var1.setReturnValue(var18);
            return;
         }
      }
   }

   public static void o(PlayerListEntry var0, CallbackInfoReturnable<SkinTextures> var1) {
      MinecraftClient var2 = MinecraftClient.getInstance();
      if (var2.getSession() != null && var2.getSession().getUsername().equals(var0.getProfile().name())) {
         if (Modules.get() == null) {
            return;
         }

         Protect var16 = Modules.get().get(Protect.class);
         if (var16 != null) {
            if (!var16.skin()) {
               return;
            }

            SkinTextures var21 = var16.tex();
            SkinTextures var27;
            if (var21 != null) {
               var27 = var21;
            } else {
               var27 = DefaultSkinHelper.getSkinTextures(var0.getProfile());
            }

            var1.setReturnValue(var27);
            return;
         }
      }
   }

   public static void p(PlayerListEntry var0, CallbackInfoReturnable<Text> var1) {
      MinecraftClient var2 = MinecraftClient.getInstance();
      if (var2.getSession() != null && var2.getSession().getUsername().equals(var0.getProfile().name())) {
         if (Modules.get() == null) {
            return;
         }

         FakeRoles var17 = Modules.get().get(FakeRoles.class);
         if (var17 != null) {
            if (!var17.isActive()) {
               return;
            }

            Text var26 = var17.decorate(var1.getReturnValue(), var0.getProfile().name());
            var1.setReturnValue(var26);
            return;
         }
      }
   }

   public static void k(Entity var0, double var1, double var3, CallbackInfo var5) {
      MinecraftClient var7 = MeteorClient.mc;
      if (var0 == var7.player) {
         if (Modules.get() == null) {
            return;
         }

         LarpFreecam var16 = Modules.get().get(LarpFreecam.class);
         if (var16 != null) {
            if (!var16.isActive()) {
               return;
            }

            var16.rotate(var1 * 0.15, var3 * 0.15);
            var5.cancel();
            return;
         }
      }
   }

   public static String t(String var0) {
      if (Modules.get() == null) {
         return var0;
      } else {
         Protect var7 = Modules.get().get(Protect.class);
         if (var7 != null) {
            var0 = var7.replace(var0);
         }

         StatsChanger var13 = Modules.get().get(StatsChanger.class);
         if (var13 != null) {
            var0 = var13.replace(var0);
         }

         return var0;
      }
   }

   public static void g(ItemStack var0, CallbackInfoReturnable<Text> var1) {
      if (Modules.get() != null) {
         Protect var10 = Modules.get().get(Protect.class);
         if (var10 != null) {
            if (var10.inv() != NameMode.Hide) {
               return;
            }

            ClientPlayerEntity var5 = MinecraftClient.getInstance().player;
            if (var5 == null) {
               return;
            }

            Iterator var20 = var5.getInventory().getMainStacks().iterator();

            while (var20.hasNext()) {
               if ((ItemStack)var20.next() == var0) {
                  MutableText var30 = Text.empty();
                  var1.setReturnValue(var30);
                  return;
               }
            }
         }
      }
   }

   public static boolean j(boolean var0) {
      return var0 || LarpFreecam.cullingDisabled();
   }

   public static void r(GameProfile var0, boolean var1, CallbackInfoReturnable<Supplier<SkinTextures>> var2) {
      SkinTextures var6 = fake(var0);
      if (var6 != null) {
         var2.setReturnValue(() -> var6);
      }
   }

   private static SkinTextures fake(GameProfile var0) {
      MinecraftClient var1 = MinecraftClient.getInstance();
      if (var1.getSession() == null || !var1.getSession().getUsername().equals(var0.name())) {
         return null;
      } else if (Modules.get() == null) {
         return null;
      } else {
         Protect var14 = Modules.get().get(Protect.class);
         return var14 != null && var14.skin() ? var14.tex() : null;
      }
   }

   private static LarpFreecam freecam() {
      if (Modules.get() == null) {
         return null;
      } else {
         LarpFreecam var6 = Modules.get().get(LarpFreecam.class);
         return var6 != null && var6.isActive() ? var6 : null;
      }
   }
}
