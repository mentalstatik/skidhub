package dev.larp.addon.hud;

import dev.larp.addon.LarpAddon;
import dev.larp.addon.util.Quadrant;
import dev.larp.addon.util.SwitchMapPrecipitation;
import meteordevelopment.meteorclient.MeteorClient;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.settings.SettingGroup;
import meteordevelopment.meteorclient.settings.DoubleSetting.Builder;
import meteordevelopment.meteorclient.systems.hud.HudElement;
import meteordevelopment.meteorclient.systems.hud.HudElementInfo;
import meteordevelopment.meteorclient.systems.hud.HudGroup;
import meteordevelopment.meteorclient.systems.hud.HudRenderer;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;

public class RainBucket extends HudElement {
   public static final HudElementInfo<RainBucket> INFO;
   private final SettingGroup sgGeneral;
   private final Setting<Double> scale;
   private static final double BS = 3.0;

   public RainBucket() {
      super(INFO);
      SettingGroup var13 = this.settings.getDefaultGroup();
      this.sgGeneral = var13;
      Setting var16 = this.sgGeneral
         .add(
            new Builder()
               .name("scale")
               .description("scale")
               .defaultValue(1.5)
               .min(0.5)
               .max(8.0)
               .sliderRange(0.5, 4.0)
               .onChanged(var1x -> this.resize())
               .build()
         );
      this.scale = var16;
      this.setSize(24.0, 24.0);
   }

   private void resize() {
      double var16 = this.scale.get();
      double var8 = 48.0 * var16;
      this.setSize(var8, var8);
   }

   @Override
   public void tick(HudRenderer var1) {
      this.resize();
   }

   @Override
   public void render(HudRenderer var1) {
      ItemStack var10 = bk(wx());
      int var13 = Math.round((float)this.x);
      int var16 = Math.round((float)this.y);
      double var23 = this.scale.get();
      float var19 = (float)(3.0 * var23);
      var1.item(var10, var13, var16, var19, false);
   }

   private static Quadrant wx() {
      if (MeteorClient.mc.world == null || MeteorClient.mc.player == null) {
         return Quadrant.A;
      } else if (!MeteorClient.mc.world.isRaining()) {
         return Quadrant.A;
      } else {
         int var25 = MeteorClient.mc
            .world
            .getBiome(MeteorClient.mc.player.getBlockPos())
            .value()
            .getPrecipitation(MeteorClient.mc.player.getBlockPos(), MeteorClient.mc.world.getSeaLevel())
            .ordinal();
         switch (SwitchMapPrecipitation.$SwitchMap$net$minecraft$world$biome$Biome$Precipitation[var25]) {
            case 1:
               return Quadrant.B;
            case 2:
               return Quadrant.C;
            default:
               return Quadrant.D;
         }
      }
   }

   private static ItemStack bk(Quadrant var0) {
      switch (var0) {
         case A:
            return Items.BUCKET.getDefaultStack();
         case B:
            return Items.WATER_BUCKET.getDefaultStack();
         case C:
            return Items.POWDER_SNOW_BUCKET.getDefaultStack();
         case D:
            return Items.LAVA_BUCKET.getDefaultStack();
         default:
            throw new MatchException(null, null);
      }
   }

   static {
      HudGroup var47 = LarpAddon.HUD_GROUP;
      INFO = new HudElementInfo<>(
         var47, "rain-bucket", "shows the rain status and if its dry or cold where you are with a bucket, so its a rain bucket", RainBucket::new
      );
   }
}
