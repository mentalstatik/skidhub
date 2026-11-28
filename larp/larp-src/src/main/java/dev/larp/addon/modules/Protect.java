package dev.larp.addon.modules;

import dev.larp.addon.LarpAddon;
import dev.larp.addon.util.NameMode;
import java.util.Iterator;
import java.util.Random;
import meteordevelopment.meteorclient.events.world.TickEvent.Post;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.settings.SettingGroup;
import meteordevelopment.meteorclient.settings.BoolSetting.Builder;
import meteordevelopment.meteorclient.systems.friends.Friend;
import meteordevelopment.meteorclient.systems.friends.Friends;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.component.type.ProfileComponent;
import net.minecraft.entity.player.SkinTextures;
import net.minecraft.scoreboard.ScoreboardDisplaySlot;
import net.minecraft.scoreboard.ScoreboardObjective;

public class Protect extends Module {
   private final SettingGroup sgGeneral;
   private final Setting<Boolean> nameProtect;
   private final Setting<Boolean> nameScramble;
   private final Setting<Boolean> friendProtect;
   private final Setting<Boolean> skinProtect;
   private final Setting<NameMode> inventoryProtect;
   private volatile SkinTextures tex;
   private final Random rng;
   private String scrambled;
   private int scrambleTick;

   public Protect() {
      super(LarpAddon.MISC, "protect", "protects you from various things that might get you banned");
      SettingGroup var17 = this.settings.getDefaultGroup();
      this.sgGeneral = var17;
      Setting var20 = this.sgGeneral.add(new Builder().name("name-protect").description("changes name").defaultValue(true).build());
      this.nameProtect = var20;
      SettingGroup var10000 = this.sgGeneral;
      Builder var10001 = new Builder().name("name-scramble").description("holy aura").defaultValue(false);
      Setting<Boolean> var96 = this.nameProtect;
      Setting var23 = var10000.add(var10001.visible(var96::get).build());
      this.nameScramble = var23;
      Setting var26 = this.sgGeneral
         .add(
            new Builder()
               .name("friend-protect")
               .description("changes every friend's name to 'friend' everywhere, the way the name protect changes yours")
               .defaultValue(false)
               .build()
         );
      this.friendProtect = var26;
      Setting var29 = this.sgGeneral.add(new Builder().name("skin-protect").description("changes skin").defaultValue(false).build());
      this.skinProtect = var29;
      Setting var32 = this.sgGeneral
         .add(
            ((meteordevelopment.meteorclient.settings.EnumSetting.Builder)((meteordevelopment.meteorclient.settings.EnumSetting.Builder)((meteordevelopment.meteorclient.settings.EnumSetting.Builder)new meteordevelopment.meteorclient.settings.EnumSetting.Builder()
                        .name("inventory-protect"))
                     .description("changes inv"))
                  .defaultValue(NameMode.None))
               .build()
         );
      this.inventoryProtect = var32;
      Random var33 = new Random();
      this.rng = var33;
      this.scrambled = "sub5larp";
   }

   public String replace(String var1) {
      if (!this.isActive()) {
         return var1;
      } else {
         if (this.nameProtect.get() && this.mc.getSession() != null) {
            String var41 = this.mc.getSession().getUsername();
            String var53;
            if (this.nameScramble.get()) {
               var53 = this.scrambled;
            } else {
               var53 = "sub5larp";
            }

            var1 = var1.replace(var41, var53);
         }

         if (this.friendProtect.get()) {
            Friends var27 = Friends.get();
            if (var27 != null) {
               Iterator var30 = var27.iterator();

               while (var30.hasNext()) {
                  String var43 = ((Friend)var30.next()).getName();
                  var1 = var1.replace(var43, "friend");
               }
            }
         }

         return var1;
      }
   }

   public NameMode inv() {
      return this.isActive() ? this.inventoryProtect.get() : NameMode.None;
   }

   public SkinTextures tex() {
      return this.tex;
   }

   public boolean skin() {
      return this.isActive() && this.skinProtect.get();
   }

   private void refreshScoreboardTitle() {
      if (this.mc.world != null) {
         ScoreboardObjective var10 = this.mc.world.getScoreboard().getObjectiveForSlot(ScoreboardDisplaySlot.SIDEBAR);
         if (var10 != null) {
            var10.setDisplayName(var10.getDisplayName().copy());
            return;
         }
      }
   }

   @EventHandler
   private void onTick(Post var1) {
      if (this.isActive() && this.nameProtect.get() && this.nameScramble.get()) {
         int var43 = this.scrambleTick + 1;
         this.scrambleTick = var43;
         if (var43 >= 2) {
            this.scrambleTick = 0;
            StringBuilder var22 = new StringBuilder();

            for (int var6 = 0; var6 < 10; var6++) {
               int var59 = this.rng.nextInt("ABCDEFGHJKLMNOPQRSTUVWXYZabcdeghjmnopqrsuvwxyz0123456789".length());
               var22.append("ABCDEFGHJKLMNOPQRSTUVWXYZabcdeghjmnopqrsuvwxyz0123456789".charAt(var59));
            }

            int var33;
            if (this.mc.getSession() == null) {
               var33 = 0;
            } else {
               var33 = this.mc.getSession().getUsername().length() - 10;
            }

            int var63 = var33;

            for (int var7 = 0; var7 < var63; var7++) {
               var22.append(' ');
            }

            String var51 = var22.toString();
            this.scrambled = var51;
            this.refreshScoreboardTitle();
         }
      }
   }

   @Override
   public void onActivate() {
      if (this.tex == null) {
         ProfileComponent.ofDynamic("sub5larp")
            .resolve(this.mc.getApiServices().profileResolver())
            .thenCompose(var1 -> this.mc.getSkinProvider().fetchSkinTextures(var1))
            .thenAccept(var1 -> var1.ifPresent(var1x -> this.tex = var1x));
      }
   }
}
